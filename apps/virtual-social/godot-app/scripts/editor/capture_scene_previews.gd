extends SceneTree

const PREVIEW_SIZE := Vector2i(1280, 720)
const PREVIEW_DIR := "user://scene_previews"
const SCENES := [
	{"path": "res://scenes/login/LoginView.tscn", "name": "login"},
	{"path": "res://scenes/world/MainPlaza.tscn", "name": "world"},
	{"path": "res://scenes/fate/FateSquare.tscn", "name": "fate"},
	{"path": "res://scenes/cp/CPRoom.tscn", "name": "cp"},
	{"path": "res://scenes/bar/BarRoom.tscn", "name": "bar"},
	{"path": "res://scenes/house/PersonalHouse.tscn", "name": "house"}
]

func _init() -> void:
	call_deferred("_run")

func _run() -> void:
	get_root().size = PREVIEW_SIZE
	DisplayServer.window_set_size(PREVIEW_SIZE)
	_ensure_preview_dir()

	for entry: Dictionary in SCENES:
		await _capture_scene(str(entry.path), str(entry.name))

	quit()

func _capture_scene(scene_path: String, scene_name: String) -> void:
	var packed := load(scene_path) as PackedScene
	if packed == null:
		push_error("Unable to load scene: %s" % scene_path)
		return

	var instance := packed.instantiate()
	get_root().add_child(instance)
	current_scene = instance

	for _i: int in range(5):
		await process_frame

	RenderingServer.force_draw(false)
	await process_frame

	var image := get_root().get_texture().get_image()
	if image == null:
		push_error("Unable to capture image for scene: %s" % scene_path)
	else:
		var output_path := "%s/%s.png" % [PREVIEW_DIR, scene_name]
		var save_err := image.save_png(output_path)
		if save_err != OK:
			push_error("Unable to save preview %s: %s" % [output_path, save_err])
		else:
			print({
				"scene": scene_path,
				"preview": ProjectSettings.globalize_path(output_path)
			})

	current_scene = null
	instance.queue_free()
	await process_frame

func _ensure_preview_dir() -> void:
	var abs_path := ProjectSettings.globalize_path(PREVIEW_DIR)
	DirAccess.make_dir_recursive_absolute(abs_path)
