extends RefCounted
class_name PlatformBridge

const PROTOCOL_VERSION: String = "1.0"
const OK: int = 0
const ERR_NATIVE_UNAVAILABLE: int = 90001

static var _callbacks: Dictionary = {}

static func dispatch(func_tag: String, params: Dictionary = {}, callback: Callable = Callable()) -> String:
	var request_id: String = _make_request_id(func_tag)
	var payload: Dictionary = {
		"requestId": request_id,
		"funcTag": func_tag,
		"version": PROTOCOL_VERSION,
		"params": params,
		"timestamp": Time.get_unix_time_from_system()
	}
	if callback.is_valid():
		_callbacks[request_id] = callback

	if OS.get_name() != "Android":
		_complete_locally(request_id, func_tag, ERR_NATIVE_UNAVAILABLE, "Native bridge is only available on Android.", {})
		return request_id

	var json: String = JSON.stringify(payload)
	_call_android_dispatch(func_tag, json, request_id)
	return request_id

static func on_native_callback(callback_json: String) -> void:
	var parsed: Variant = JSON.parse_string(callback_json)
	if typeof(parsed) != TYPE_DICTIONARY:
		return

	var result: Dictionary = parsed
	var request_id: String = str(result.get("requestId", ""))
	var callback: Callable = _callbacks.get(request_id, Callable())
	if callback.is_valid():
		_callbacks.erase(request_id)
		callback.call(result)

static func _call_android_dispatch(func_tag: String, payload_json: String, request_id: String) -> void:
	# Android AAR should expose a static dispatchNative(String funcTag, String paramsJson).
	var android_class: Variant = JavaClassWrapper.wrap("com.virtualsocial.bridge.NativeBridge")
	if android_class == null:
		_complete_locally(request_id, func_tag, ERR_NATIVE_UNAVAILABLE, "NativeBridge class not found.", {})
		return
	android_class.dispatchNative(func_tag, payload_json)

static func _complete_locally(request_id: String, func_tag: String, code: int, message: String, data: Dictionary) -> void:
	on_native_callback(JSON.stringify({
		"requestId": request_id,
		"funcTag": func_tag,
		"code": code,
		"msg": message,
		"data": data,
		"raw": {}
	}))

static func _make_request_id(func_tag: String) -> String:
	var ticks: int = Time.get_ticks_usec()
	var safe_tag: String = func_tag.replace(".", "_")
	return "%s_%s_%s" % [safe_tag, str(ticks), str(randi())]
