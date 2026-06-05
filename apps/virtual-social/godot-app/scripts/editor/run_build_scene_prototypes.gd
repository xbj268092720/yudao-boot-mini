extends SceneTree

func _init() -> void:
	var file := FileAccess.open("res://scripts/editor/build_scene_prototypes.gd", FileAccess.READ)
	if file == null:
		push_error("Unable to read build_scene_prototypes.gd")
		quit(1)
		return

	var script := GDScript.new()
	script.source_code = file.get_as_text()
	var reload_err := script.reload()
	if reload_err != OK:
		push_error("Failed to compile build_scene_prototypes.gd: %s" % reload_err)
		quit(reload_err)
		return

	var builder = script.new()
	var result: Dictionary = builder.run()
	print(result)
	quit()
