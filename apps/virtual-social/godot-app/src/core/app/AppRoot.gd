extends Node

const RouterScript := preload("res://src/core/app/Router.gd")
const ACTION_BACK: String = "route_back"
const ACTION_HOME: String = "route_home"
const ACTION_NEXT: String = "route_next"
const DIRECT_ROUTE_KEYS := [KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7]
const INPUT_COOLDOWN_SEC: float = 0.18
const ROUTE_TITLES := {
	"login": "登录入口",
	"world_lobby": "主世界",
	"fate_square": "缘分广场",
	"social_room_20": "20人房",
	"cp_room": "CP 双人房",
	"bar_room": "酒吧房",
	"personal_house": "个人小屋"
}

@onready var world_container: Node = $WorldContainer
@onready var container: Control = $CanvasLayer/RootContainer
@onready var route_label: Label = $CanvasLayer/RouteLabel

var router: RefCounted
var _route_buttons: Dictionary = {}
var _last_hotkey_at: float = -1.0
var _direct_key_latch: Dictionary = {}
var _action_latch: Dictionary = {}

func _ready() -> void:
	_ensure_route_input_actions()
	set_process_input(true)
	set_process(true)
	set_process_unhandled_input(true)
	set_process_shortcut_input(true)
	router = RouterScript.new()
	router.route_changed.connect(_on_route_changed)
	_bind_buttons()
	_build_route_jump_panel()
	_build_route_feedback()
	_on_route_changed(router.current_route, router.get_spec(router.current_route))

func _bind_buttons() -> void:
	$CanvasLayer/Nav/Back.pressed.connect(_handle_back)
	$CanvasLayer/Nav/Next.pressed.connect(_handle_next)
	$CanvasLayer/Nav/Home.pressed.connect(_handle_home)

func _input(event: InputEvent) -> void:
	_handle_route_input_event(event)

func _shortcut_input(event: InputEvent) -> void:
	_handle_route_input_event(event)

func _unhandled_input(event: InputEvent) -> void:
	_handle_route_input_event(event)

func _process(_delta: float) -> void:
	_poll_route_hotkeys()

func _handle_route_input_event(event: InputEvent) -> void:
	if _is_hotkey_cooldown_active():
		return

	var key_event := event as InputEventKey
	if key_event != null and key_event.pressed and not key_event.echo:
		var direct_index := DIRECT_ROUTE_KEYS.find(key_event.keycode)
		if direct_index == -1:
			direct_index = DIRECT_ROUTE_KEYS.find(key_event.physical_keycode)
		if direct_index >= 0 and direct_index < RouterScript.ORDER.size():
			_route_to_index(direct_index)
			get_viewport().set_input_as_handled()
			return

	if event.is_action_pressed(ACTION_BACK):
		_handle_back()
		get_viewport().set_input_as_handled()
	elif event.is_action_pressed(ACTION_HOME):
		_handle_home()
		get_viewport().set_input_as_handled()
	elif event.is_action_pressed(ACTION_NEXT):
		_handle_next()
		get_viewport().set_input_as_handled()

func _poll_route_hotkeys() -> void:
	for keycode: int in DIRECT_ROUTE_KEYS:
		var is_pressed := Input.is_physical_key_pressed(keycode) or Input.is_key_pressed(keycode)
		var was_pressed: bool = bool(_direct_key_latch.get(keycode, false))
		if is_pressed and not was_pressed and not _is_hotkey_cooldown_active():
			var route_index := DIRECT_ROUTE_KEYS.find(keycode)
			_route_to_index(route_index)
		_direct_key_latch[keycode] = is_pressed

	_poll_action_latch(ACTION_BACK, Callable(self, "_handle_back"))
	_poll_action_latch(ACTION_HOME, Callable(self, "_handle_home"))
	_poll_action_latch(ACTION_NEXT, Callable(self, "_handle_next"))

func _poll_action_latch(action_name: String, callback: Callable) -> void:
	var is_pressed := Input.is_action_pressed(action_name)
	var was_pressed: bool = bool(_action_latch.get(action_name, false))
	if is_pressed and not was_pressed and not _is_hotkey_cooldown_active():
		callback.call()
	_action_latch[action_name] = is_pressed

func _route_to_index(route_index: int) -> void:
	if route_index < 0 or route_index >= RouterScript.ORDER.size():
		return
	_mark_hotkey_triggered()
	if router != null:
		router.go(RouterScript.ORDER[route_index])

func _handle_back() -> void:
	_mark_hotkey_triggered()
	if router != null:
		router.back()

func _handle_home() -> void:
	_mark_hotkey_triggered()
	if router != null:
		router.home()

func _handle_next() -> void:
	_mark_hotkey_triggered()
	if router != null:
		router.next()

func _mark_hotkey_triggered() -> void:
	_last_hotkey_at = Time.get_ticks_msec() / 1000.0

func _is_hotkey_cooldown_active() -> bool:
	if _last_hotkey_at < 0.0:
		return false
	return (Time.get_ticks_msec() / 1000.0) - _last_hotkey_at < INPUT_COOLDOWN_SEC

func _ensure_route_input_actions() -> void:
	_ensure_key_action(ACTION_BACK, [KEY_LEFT, KEY_A, KEY_PAGEUP])
	_ensure_key_action(ACTION_HOME, [KEY_HOME, KEY_H])
	_ensure_key_action(ACTION_NEXT, [KEY_RIGHT, KEY_D, KEY_PAGEDOWN])

func _ensure_key_action(action_name: String, keys: Array[int]) -> void:
	if not InputMap.has_action(action_name):
		InputMap.add_action(action_name)

	var existing: Array[InputEvent] = InputMap.action_get_events(action_name)
	var existing_keys: Dictionary = {}
	for event: InputEvent in existing:
		var key_event := event as InputEventKey
		if key_event != null:
			existing_keys[key_event.keycode] = true
			existing_keys[key_event.physical_keycode] = true

	for keycode: int in keys:
		if existing_keys.has(keycode):
			continue
		var input_event := InputEventKey.new()
		input_event.keycode = keycode
		input_event.physical_keycode = keycode
		InputMap.action_add_event(action_name, input_event)

func _on_route_changed(route: String, spec: Dictionary = {}) -> void:
	_clear_scene()
	var path: String = router.scene_path(route)
	if path == "":
		push_error("Missing route scene: %s" % route)
		return
	var packed := load(path) as PackedScene
	if packed == null:
		push_error("Invalid packed scene: %s" % path)
		return
	var scene := packed.instantiate()
	if scene is Node3D:
		world_container.add_child(scene)
	else:
		container.add_child(scene)
	var goal: String = String(spec.get("goal", ""))
	var stage: String = String(spec.get("stage", ""))
	route_label.text = "Current: %s | %s | %s" % [route, stage, goal]
	_update_route_button_states(route)
	_show_route_feedback(route, goal)

func _clear_scene() -> void:
	for child in world_container.get_children():
		child.queue_free()
	for child in container.get_children():
		child.queue_free()

func _build_route_jump_panel() -> void:
	var panel := PanelContainer.new()
	panel.name = "RouteJumpPanel"
	panel.set_anchors_preset(Control.PRESET_TOP_RIGHT)
	panel.offset_left = -316.0
	panel.offset_top = 40.0
	panel.offset_right = -40.0
	panel.offset_bottom = 578.0
	panel.mouse_filter = Control.MOUSE_FILTER_STOP
	panel.self_modulate = Color(1, 1, 1, 0.92)
	$CanvasLayer.add_child(panel)

	var margin := MarginContainer.new()
	margin.add_theme_constant_override("margin_left", 20)
	margin.add_theme_constant_override("margin_top", 18)
	margin.add_theme_constant_override("margin_right", 20)
	margin.add_theme_constant_override("margin_bottom", 18)
	panel.add_child(margin)

	var layout := VBoxContainer.new()
	layout.add_theme_constant_override("separation", 12)
	margin.add_child(layout)

	var title := Label.new()
	title.text = "Scene Jump"
	title.add_theme_font_size_override("font_size", 26)
	title.modulate = Color(0.95, 0.95, 1.0, 0.96)
	layout.add_child(title)

	var hint := Label.new()
	hint.text = "A/Left Back  D/Right Next  H/Home  1-7 Direct Jump"
	hint.add_theme_font_size_override("font_size", 16)
	hint.modulate = Color(0.82, 0.84, 0.94, 0.92)
	layout.add_child(hint)

	for index: int in range(RouterScript.ORDER.size()):
		var route: String = RouterScript.ORDER[index]
		var button := Button.new()
		button.custom_minimum_size = Vector2(0, 54)
		button.text = "%d. %s" % [index + 1, String(ROUTE_TITLES.get(route, route))]
		button.alignment = HORIZONTAL_ALIGNMENT_LEFT
		button.add_theme_font_size_override("font_size", 20)
		button.pressed.connect(func(selected_route: String = route) -> void:
			if router != null:
				router.go(selected_route)
		)
		layout.add_child(button)
		_route_buttons[route] = button

func _update_route_button_states(active_route: String) -> void:
	for route: String in _route_buttons.keys():
		var button: Button = _route_buttons[route]
		button.disabled = route == active_route

func _build_route_feedback() -> void:
	if has_node("CanvasLayer/RouteFeedback"):
		return

	var panel := PanelContainer.new()
	panel.name = "RouteFeedback"
	panel.visible = false
	panel.modulate = Color(1, 1, 1, 0)
	panel.set_anchors_preset(Control.PRESET_TOP_LEFT)
	panel.offset_left = 40.0
	panel.offset_top = 118.0
	panel.offset_right = 520.0
	panel.offset_bottom = 250.0
	panel.mouse_filter = Control.MOUSE_FILTER_IGNORE
	$CanvasLayer.add_child(panel)

	var margin := MarginContainer.new()
	margin.add_theme_constant_override("margin_left", 18)
	margin.add_theme_constant_override("margin_top", 14)
	margin.add_theme_constant_override("margin_right", 18)
	margin.add_theme_constant_override("margin_bottom", 14)
	panel.add_child(margin)

	var label := Label.new()
	label.name = "Label"
	label.add_theme_font_size_override("font_size", 30)
	label.modulate = Color(0.98, 0.96, 1.0, 0.98)
	margin.add_child(label)

func _show_route_feedback(route: String, goal: String) -> void:
	var panel := get_node_or_null("CanvasLayer/RouteFeedback") as PanelContainer
	if panel == null:
		return
	var label := panel.get_node_or_null("MarginContainer/Label") as Label
	if label == null:
		return

	var route_title: String = String(ROUTE_TITLES.get(route, route))
	label.text = "Switched: %s\n%s\nHotkeys: A Back | D Next | H Home | 1-7 Jump" % [route_title, goal]
	panel.visible = true
	panel.modulate = Color(1, 1, 1, 0)

	var tween := create_tween()
	tween.set_parallel(false)
	tween.tween_property(panel, "modulate", Color(1, 1, 1, 0.96), 0.18)
	tween.tween_interval(0.55)
	tween.tween_property(panel, "modulate", Color(1, 1, 1, 0), 0.35)
	tween.finished.connect(func() -> void:
		panel.visible = false
	)
