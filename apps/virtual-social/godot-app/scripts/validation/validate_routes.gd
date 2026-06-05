extends SceneTree

const RouterScript := preload("res://src/core/app/Router.gd")

func _initialize() -> void:
	var router: RefCounted = RouterScript.new()
	var failures: Array[String] = []
	var core_scripts := [
		"res://src/core/bridge/PlatformBridge.gd",
		"res://src/core/network/ApiClient.gd",
		"res://src/core/storage/SessionStore.gd",
		"res://src/ui/RouteSceneBase.gd"
	]

	for script_path: String in core_scripts:
		var script := load(script_path) as Script
		if script == null:
			failures.append("Cannot load core script %s" % script_path)

	for route: String in router.ORDER:
		var scene_path: String = router.scene_path(route)
		if scene_path.is_empty():
			failures.append("%s has no scene path" % route)
			continue

		var packed := load(scene_path) as PackedScene
		if packed == null:
			failures.append("%s cannot load %s" % [route, scene_path])
			continue

		var instance := packed.instantiate()
		if instance == null:
			failures.append("%s cannot instantiate %s" % [route, scene_path])
			continue
		instance.free()

	if failures.is_empty():
		print("Route validation passed: %s route scenes loaded." % router.ORDER.size())
		quit(0)
		return

	for failure: String in failures:
		push_error(failure)
	quit(1)
