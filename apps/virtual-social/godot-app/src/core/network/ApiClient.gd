extends RefCounted
class_name ApiClient

var base_url: String = ""
var default_headers: PackedStringArray = []

func _init(api_base_url: String = "") -> void:
	base_url = api_base_url

func build_url(path: String) -> String:
	if path.begins_with("http://") or path.begins_with("https://"):
		return path
	return base_url.rstrip("/") + "/" + path.lstrip("/")
