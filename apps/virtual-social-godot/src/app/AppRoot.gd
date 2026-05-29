extends Node

@onready var container: Control = $CanvasLayer/RootContainer
@onready var route_label: Label = $CanvasLayer/RouteLabel

var router: Router

func _ready() -> void:
	router = Router.new()
	router.route_changed.connect(_on_route_changed)
	_bind_buttons()
	_on_route_changed(router.current_route)

func _bind_buttons() -> void:
	$CanvasLayer/Nav/Back.pressed.connect(func() -> void: router.back())
	$CanvasLayer/Nav/Next.pressed.connect(func() -> void: router.next())
	$CanvasLayer/Nav/Home.pressed.connect(func() -> void: router.home())

func _on_route_changed(route: String) -> void:
	_clear_scene()
	var path := router.scene_path(route)
	if path == "":
		push_error("Missing route scene: %s" % route)
		return
	var packed := load(path) as PackedScene
	if packed == null:
		push_error("Invalid packed scene: %s" % path)
		return
	var scene := packed.instantiate()
	container.add_child(scene)
	route_label.text = "Current: %s" % route

func _clear_scene() -> void:
	for child in container.get_children():
		child.queue_free()
