extends Control
class_name RouteSceneBase

var route_key: String = ""
var route_spec: Dictionary = {}

func apply_route_context(key: String, spec: Dictionary) -> void:
	route_key = key
	route_spec = spec
	on_route_ready()

func on_route_ready() -> void:
	# Override in concrete scene scripts when gameplay logic is ready.
	pass
