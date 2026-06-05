@tool
extends RefCounted

const SCENE_ROOTS := [
	{"path": "res://scenes/app/AppRoot.tscn", "builder": "build_app_root"},
	{"path": "res://scenes/login/LoginView.tscn", "builder": "build_login_scene"},
	{"path": "res://scenes/world/MainPlaza.tscn", "builder": "build_world_scene"},
	{"path": "res://scenes/fate/FateSquare.tscn", "builder": "build_fate_scene"},
	{"path": "res://scenes/cp/CPRoom.tscn", "builder": "build_cp_scene"},
	{"path": "res://scenes/bar/BarRoom.tscn", "builder": "build_bar_scene"},
	{"path": "res://scenes/house/PersonalHouse.tscn", "builder": "build_house_scene"}
]

func run() -> Dictionary:
	var generated: Array[String] = []
	for entry: Dictionary in SCENE_ROOTS:
		_ensure_dir(str(entry.path).get_base_dir())
		call(str(entry.builder))
		generated.append(str(entry.path))
	return {
		"status": "ok",
		"generated": generated
	}

func build_app_root() -> void:
	var root := Node.new()
	root.name = "AppRoot"
	root.set_script(load("res://src/core/app/AppRoot.gd"))

	var world_container := Node3D.new()
	world_container.name = "WorldContainer"
	root.add_child(world_container)

	var canvas := CanvasLayer.new()
	canvas.name = "CanvasLayer"
	root.add_child(canvas)

	var root_container := Control.new()
	root_container.name = "RootContainer"
	root_container.set_anchors_preset(Control.PRESET_FULL_RECT)
	root_container.mouse_filter = Control.MOUSE_FILTER_IGNORE
	canvas.add_child(root_container)

	var route_label := Label.new()
	route_label.name = "RouteLabel"
	route_label.text = "Current: login"
	route_label.position = Vector2(40, 48)
	route_label.size = Vector2(460, 64)
	route_label.add_theme_font_size_override("font_size", 28)
	route_label.modulate = Color(0.93, 0.92, 1.0, 0.95)
	canvas.add_child(route_label)

	var nav := HBoxContainer.new()
	nav.name = "Nav"
	nav.anchor_left = 0.5
	nav.anchor_top = 1.0
	nav.anchor_right = 0.5
	nav.anchor_bottom = 1.0
	nav.offset_left = -320
	nav.offset_top = -164
	nav.offset_right = 320
	nav.offset_bottom = -52
	nav.alignment = BoxContainer.ALIGNMENT_CENTER
	nav.add_theme_constant_override("separation", 26)
	canvas.add_child(nav)

	for button_info: Dictionary in [
		{"name": "Back", "text": "Back"},
		{"name": "Home", "text": "Home"},
		{"name": "Next", "text": "Next"}
	]:
		var button := Button.new()
		button.name = str(button_info.name)
		button.text = str(button_info.text)
		button.custom_minimum_size = Vector2(190, 84)
		button.add_theme_font_size_override("font_size", 26)
		nav.add_child(button)

	_save_scene(root, "res://scenes/app/AppRoot.tscn")

func build_login_scene() -> void:
	var root := _create_scene_shell("LoginView", "res://src/scenes/login/LoginView.gd", Color(0.24, 0.16, 0.4, 1.0), Color(0.82, 0.72, 1.0, 1.0), Vector3(0, 10.9, 14.1), Vector3(-29, 0, 0))
	_add_floating_island(root, Vector3(0, -1.9, 0), Vector3(10.5, 4.8, 10.5), _make_material(Color(0.44, 0.34, 0.68, 1.0), 0.95))
	_add_box(root, "MainPlatform", Vector3(0, 0.0, 0), Vector3(10.0, 0.6, 8.2), _make_material(Color(0.96, 0.86, 1.0, 1.0), 0.35, Color(0.82, 0.62, 0.98, 1.0), 0.22))
	_add_box(root, "UpperPlatform", Vector3(0, 0.6, -1.1), Vector3(6.4, 0.42, 4.6), _make_material(Color(0.99, 0.93, 1.0, 1.0), 0.22, Color(0.62, 0.78, 1.0, 1.0), 0.18))
	_add_edge_trim(root, "MainPlatformTrim", Vector3(0, 0.12, 0), Vector3(10.1, 0.08, 8.3), Color(0.98, 0.74, 0.94, 1.0), 0.42)
	_add_edge_trim(root, "UpperPlatformTrim", Vector3(0, 0.73, -1.1), Vector3(6.45, 0.08, 4.65), Color(0.76, 0.88, 1.0, 1.0), 0.35)
	_add_stairs(root, "MainStairs", Vector3(0, 0.15, 3.0), 5, Vector3(4.6, 0.22, 0.72), Vector3(0, 0.2, -0.56), _make_material(Color(0.9, 0.82, 1.0, 1.0), 0.28))
	_add_arch(root, Vector3(0, 2.25, -1.8), Vector3(2.8, 3.7, 0.48), Vector3(1.0, 1.25, 0.46), _make_material(Color(0.82, 0.71, 0.98, 1.0), 0.22, Color(0.64, 0.94, 1.0, 1.0), 0.24))
	_add_crystal(root, "PortalCrystal", Vector3(0, 4.7, -1.95), Vector3(1.4, 2.4, 1.4), Color(0.42, 0.9, 1.0, 0.82))
	_add_crystal(root, "SideCrystalLeft", Vector3(-2.7, 2.5, -0.6), Vector3(0.55, 1.3, 0.55), Color(0.42, 0.9, 1.0, 0.78))
	_add_crystal(root, "SideCrystalRight", Vector3(2.7, 2.5, -0.6), Vector3(0.55, 1.3, 0.55), Color(0.42, 0.9, 1.0, 0.78))
	_add_tree(root, "TreeLeft", Vector3(-3.9, 0.55, -0.8), 1.8, Color(0.86, 0.55, 0.92, 1.0))
	_add_tree(root, "TreeRight", Vector3(4.0, 0.55, -0.6), 1.7, Color(0.87, 0.58, 0.92, 1.0))
	_add_tree(root, "TreeFrontLeft", Vector3(-4.6, 0.5, 1.9), 1.4, Color(0.84, 0.56, 0.9, 1.0))
	_add_tree(root, "TreeFrontRight", Vector3(4.7, 0.5, 1.8), 1.4, Color(0.84, 0.56, 0.9, 1.0))
	_add_orb_light(root, "StepGlowLeft", Vector3(-2.8, 0.9, 2.0), 0.34, Color(1.0, 0.78, 0.9, 1.0), 1.8, 6.0)
	_add_orb_light(root, "StepGlowRight", Vector3(2.8, 0.9, 2.0), 0.34, Color(1.0, 0.78, 0.9, 1.0), 1.8, 6.0)
	_add_orb_light(root, "PortalGlow", Vector3(0, 1.8, -1.2), 0.45, Color(1.0, 0.86, 0.72, 1.0), 2.6, 7.5)
	_add_planter(root, "PlanterLeft", Vector3(-3.2, 0.5, 0.9), 0.42, Color(0.78, 0.64, 0.92, 1.0), Color(0.88, 0.56, 0.94, 1.0))
	_add_planter(root, "PlanterRight", Vector3(3.2, 0.5, 0.9), 0.42, Color(0.78, 0.64, 0.92, 1.0), Color(0.88, 0.56, 0.94, 1.0))
	_add_art_panel(root, "LoginSigil", Vector3(0, 1.8, -1.52), Vector2(1.6, 2.2), Color(0.9, 0.78, 1.0, 1.0), Color(0.62, 0.9, 1.0, 1.0))
	_add_crystal_pedestal(root, "PortalPedestalLeft", Vector3(-1.9, 0.95, -1.2), 0.4, Color(0.92, 0.82, 1.0, 1.0), Color(0.66, 0.96, 1.0, 0.82))
	_add_crystal_pedestal(root, "PortalPedestalRight", Vector3(1.9, 0.95, -1.2), 0.4, Color(0.92, 0.82, 1.0, 1.0), Color(0.66, 0.96, 1.0, 0.82))
	_add_floor_inlay(root, "ShrineInlay", Vector3(0, 0.05, 1.1), Vector3(4.8, 0.02, 2.8), Color(0.98, 0.9, 0.98, 1.0), Color(1.0, 0.76, 0.92, 1.0))
	_add_rail_pair(root, "StairRail", Vector3(0, 0.82, 1.9), 5.0, 2.5, Color(0.9, 0.78, 0.98, 1.0), Color(0.66, 0.92, 1.0, 1.0))
	_add_cylinder_cluster(root, "LanternSetLeft", Vector3(-4.2, 0.32, 2.6), [0.12, 0.18, 0.14], Color(1.0, 0.78, 0.96, 1.0), Color(0.98, 0.82, 0.72, 1.0))
	_add_cylinder_cluster(root, "LanternSetRight", Vector3(4.2, 0.32, 2.6), [0.12, 0.18, 0.14], Color(1.0, 0.78, 0.96, 1.0), Color(0.98, 0.82, 0.72, 1.0))
	_add_orb_light(root, "ShrineFloatLeft", Vector3(-4.6, 2.4, 0.6), 0.18, Color(1.0, 0.82, 0.92, 1.0), 0.9, 3.6)
	_add_orb_light(root, "ShrineFloatRight", Vector3(4.6, 2.4, 0.6), 0.18, Color(1.0, 0.82, 0.92, 1.0), 0.9, 3.6)
	_add_soft_partition(root, "ShrineScreenLeft", Vector3(-4.9, 1.45, -0.4), Vector2(1.2, 2.3), Color(0.92, 0.78, 1.0, 1.0), Color(0.78, 0.92, 1.0, 1.0), 8.0)
	_add_soft_partition(root, "ShrineScreenRight", Vector3(4.9, 1.45, -0.4), Vector2(1.2, 2.3), Color(0.92, 0.78, 1.0, 1.0), Color(0.78, 0.92, 1.0, 1.0), -8.0)
	_add_ottoman_cluster(root, "LoginOttoman", Vector3(0.0, 0.22, 2.2), 3, 0.3, Color(0.96, 0.76, 0.92, 1.0), Color(1.0, 0.84, 0.72, 1.0))
	_add_cloud_rocks(root, [
		Vector3(-6.6, 6.2, -6.4),
		Vector3(6.4, 6.0, -6.6),
		Vector3(-7.4, 5.2, 3.8),
		Vector3(7.2, 5.4, 3.5),
		Vector3(-3.2, 6.8, -8.2),
		Vector3(3.6, 6.9, -8.0)
	], Color(0.7, 0.61, 0.9, 0.92))
	_save_scene(root, "res://scenes/login/LoginView.tscn")

func build_world_scene() -> void:
	var root := _create_scene_shell("MainPlaza", "res://src/scenes/world/MainPlaza.gd", Color(0.08, 0.09, 0.16, 1.0), Color(0.74, 0.82, 1.0, 1.0), Vector3(0, 11.5, 14.8), Vector3(-28, 0, 0))
	_add_box(root, "PlazaBase", Vector3(0, -0.25, 0), Vector3(16.5, 0.55, 16.5), _make_material(Color(0.22, 0.22, 0.42, 1.0), 0.82))
	_add_box(root, "CenterPlate", Vector3(0, 0.02, 0), Vector3(9.0, 0.16, 9.0), _make_material(Color(0.31, 0.32, 0.6, 1.0), 0.5, Color(0.2, 0.65, 1.0, 1.0), 0.26))
	_add_disc(root, "CenterRing", Vector3(0, 0.08, 0), 4.8, 0.08, _make_material(Color(0.46, 0.28, 0.58, 1.0), 0.18, Color(0.46, 0.82, 1.0, 1.0), 0.95))
	_add_rug(root, "CenterRug", Vector3(0, 0.09, 0), Vector3(5.6, 0.03, 5.6), Color(0.36, 0.24, 0.52, 1.0), Color(0.42, 0.82, 1.0, 1.0), 0.5)
	_add_box(root, "BillboardBase", Vector3(0, 0.7, 0), Vector3(2.5, 0.4, 1.4), _make_material(Color(0.92, 0.48, 0.78, 1.0), 0.34))
	_add_box(root, "BillboardScreen", Vector3(0, 2.65, 0), Vector3(2.2, 3.8, 0.45), _make_material(Color(0.18, 0.14, 0.35, 1.0), 0.35, Color(0.34, 0.72, 1.0, 1.0), 0.65))
	_add_stairs(root, "NorthStairs", Vector3(3.8, 0.1, -5.7), 6, Vector3(2.8, 0.22, 0.85), Vector3(0, 0.2, -0.72), _make_material(Color(0.5, 0.62, 0.95, 1.0), 0.28, Color(0.32, 0.88, 1.0, 1.0), 0.14))
	_add_box(root, "PortalLeftFrame", Vector3(-5.7, 2.0, -2.2), Vector3(2.6, 4.3, 0.8), _make_material(Color(0.78, 0.46, 0.84, 1.0), 0.32))
	_add_box(root, "PortalLeftGlow", Vector3(-5.7, 1.8, -2.0), Vector3(1.5, 2.8, 0.22), _make_material(Color(0.95, 0.62, 0.85, 0.86), 0.08, Color(0.98, 0.42, 0.88, 1.0), 0.92))
	_add_box(root, "PortalRightFrame", Vector3(5.8, 2.0, -1.8), Vector3(2.6, 4.3, 0.8), _make_material(Color(0.44, 0.66, 0.96, 1.0), 0.32))
	_add_box(root, "PortalRightGlow", Vector3(5.8, 1.8, -1.6), Vector3(1.5, 2.8, 0.22), _make_material(Color(0.62, 0.95, 1.0, 0.86), 0.08, Color(0.42, 0.84, 1.0, 1.0), 0.92))
	_add_column(root, "ColumnA", Vector3(-6.6, 1.5, 4.7), 3.0, Color(0.32, 0.28, 0.54, 1.0))
	_add_column(root, "ColumnB", Vector3(6.5, 1.5, 4.8), 3.0, Color(0.32, 0.28, 0.54, 1.0))
	_add_column(root, "ColumnC", Vector3(-6.6, 1.5, -5.2), 3.0, Color(0.32, 0.28, 0.54, 1.0))
	_add_column(root, "ColumnD", Vector3(6.5, 1.5, -5.0), 3.0, Color(0.32, 0.28, 0.54, 1.0))
	_add_orb_light(root, "PlazaWarmA", Vector3(-3.0, 1.2, 3.4), 0.26, Color(1.0, 0.72, 0.62, 1.0), 1.4, 5.4)
	_add_orb_light(root, "PlazaWarmB", Vector3(3.0, 1.2, 3.2), 0.26, Color(1.0, 0.72, 0.62, 1.0), 1.4, 5.4)
	_add_floor_inlay(root, "NorthPath", Vector3(0, 0.04, -4.3), Vector3(10.8, 0.02, 2.6), Color(0.26, 0.24, 0.48, 1.0), Color(0.44, 0.84, 1.0, 1.0))
	_add_floor_inlay(root, "SouthPath", Vector3(0, 0.04, 4.8), Vector3(9.6, 0.02, 2.2), Color(0.34, 0.24, 0.5, 1.0), Color(1.0, 0.64, 0.82, 1.0))
	_add_planter(root, "PlazaPlanterLeft", Vector3(-5.0, 0.45, 2.2), 0.55, Color(0.42, 0.34, 0.62, 1.0), Color(0.38, 0.84, 0.88, 1.0))
	_add_planter(root, "PlazaPlanterRight", Vector3(5.0, 0.45, 2.0), 0.55, Color(0.42, 0.34, 0.62, 1.0), Color(0.38, 0.84, 0.88, 1.0))
	_add_simple_bench(root, "LobbyBenchLeft", Vector3(-3.8, 0.22, 5.7), Vector3(2.4, 0.62, 0.72), Color(0.54, 0.4, 0.6, 1.0))
	_add_simple_bench(root, "LobbyBenchRight", Vector3(3.8, 0.22, 5.5), Vector3(2.4, 0.62, 0.72), Color(0.54, 0.4, 0.6, 1.0))
	_add_sign_totem(root, "PortalSignLeft", Vector3(-7.0, 1.2, -2.1), Vector2(0.9, 1.9), Color(0.86, 0.54, 0.88, 1.0), Color(1.0, 0.72, 0.9, 1.0))
	_add_sign_totem(root, "PortalSignRight", Vector3(7.0, 1.2, -1.7), Vector2(0.9, 1.9), Color(0.46, 0.74, 1.0, 1.0), Color(0.72, 0.92, 1.0, 1.0))
	_add_shelf_stack(root, "LobbyKioskLeft", Vector3(-6.0, 0.86, 1.1), Vector3(1.6, 1.6, 0.52), 3, Color(0.38, 0.3, 0.56, 1.0), Color(0.94, 0.6, 0.88, 1.0))
	_add_shelf_stack(root, "LobbyKioskRight", Vector3(6.0, 0.86, 0.9), Vector3(1.6, 1.6, 0.52), 3, Color(0.28, 0.38, 0.6, 1.0), Color(0.54, 0.88, 1.0, 1.0))
	_add_ottoman_cluster(root, "PlazaPodsLeft", Vector3(-2.6, 0.22, 3.2), 3, 0.28, Color(0.86, 0.54, 0.8, 1.0), Color(1.0, 0.72, 0.84, 1.0))
	_add_ottoman_cluster(root, "PlazaPodsRight", Vector3(2.6, 0.22, 3.0), 3, 0.28, Color(0.48, 0.72, 0.98, 1.0), Color(0.72, 0.92, 1.0, 1.0))
	_add_glow_shelf(root, "LobbyHaloShelfLeft", Vector3(-6.0, 2.2, 1.05), Vector3(1.5, 0.08, 0.38), Color(0.92, 0.6, 0.9, 1.0), 0.34)
	_add_glow_shelf(root, "LobbyHaloShelfRight", Vector3(6.0, 2.2, 0.85), Vector3(1.5, 0.08, 0.38), Color(0.54, 0.86, 1.0, 1.0), 0.34)
	_add_art_panel(root, "LobbyBannerLeft", Vector3(-5.5, 2.4, -3.6), Vector2(1.1, 2.2), Color(0.84, 0.54, 0.88, 1.0), Color(0.94, 0.78, 1.0, 1.0))
	_add_art_panel(root, "LobbyBannerRight", Vector3(5.5, 2.4, -3.2), Vector2(1.1, 2.2), Color(0.42, 0.74, 1.0, 1.0), Color(0.72, 0.9, 1.0, 1.0))
	_save_scene(root, "res://scenes/world/MainPlaza.tscn")

func build_fate_scene() -> void:
	var root := _create_scene_shell("FateSquare", "res://src/scenes/fate/FateSquare.gd", Color(0.84, 0.74, 0.86, 1.0), Color(0.98, 0.86, 0.9, 1.0), Vector3(0.4, 9.8, 13.6), Vector3(-27, 0, 0))
	_set_scene_mood(root, 0.78, 0.42, 0.28, 0.58)
	_add_box(root, "BackdropWall", Vector3(0, 2.9, -4.9), Vector3(16.8, 5.8, 0.36), _make_material(Color(0.42, 0.33, 0.4, 1.0), 0.74))
	_add_box(root, "Platform", Vector3(0, -0.2, 0), Vector3(18.0, 0.4, 10.5), _make_material(Color(0.56, 0.5, 0.58, 1.0), 0.95))
	_add_box(root, "MainWalkway", Vector3(0, 0.01, 0), Vector3(11.5, 0.08, 4.4), _make_material(Color(0.68, 0.6, 0.68, 1.0), 0.5))
	_add_cylinder(root, "CenterStage", Vector3(0.2, 0.7, -1.2), 1.85, 0.6, _make_material(Color(0.74, 0.42, 0.56, 1.0), 0.32, Color(0.84, 0.36, 0.62, 1.0), 0.08))
	_add_cylinder(root, "CenterHalo", Vector3(0.2, 1.55, -1.2), 1.2, 0.18, _make_material(Color(0.68, 0.76, 0.84, 0.36), 0.1, Color(0.9, 0.54, 0.78, 1.0), 0.14))
	_add_sculpted_sofa(root, "LoungeNorth", Vector3(2.8, 0.28, 3.05), Vector3(2.9, 0.8, 1.05), Color(0.92, 0.56, 0.76, 1.0), Color(1.0, 0.78, 0.84, 1.0), 0.0)
	_add_sculpted_sofa(root, "LoungeSouth", Vector3(-1.6, 0.28, 3.05), Vector3(2.9, 0.8, 1.05), Color(0.9, 0.48, 0.7, 1.0), Color(1.0, 0.74, 0.82, 1.0), 0.0)
	_add_round_table(root, "Table", Vector3(0.6, 0.38, 3.0), 0.72, 0.08, Color(0.86, 0.68, 0.78, 1.0), Color(1.0, 0.82, 0.88, 1.0))
	_add_rug(root, "LoungeRug", Vector3(0.6, 0.04, 3.0), Vector3(6.2, 0.03, 2.5), Color(0.88, 0.74, 0.84, 1.0), Color(0.98, 0.64, 0.8, 1.0), 0.1)
	_add_pillows_on_sofa(root, "LoungeNorth", [Color(1.0, 0.82, 0.88, 1.0), Color(0.98, 0.7, 0.8, 1.0), Color(0.84, 0.94, 1.0, 1.0)])
	_add_pillows_on_sofa(root, "LoungeSouth", [Color(1.0, 0.76, 0.84, 1.0), Color(0.96, 0.68, 0.8, 1.0), Color(0.92, 0.88, 1.0, 1.0)])
	_add_cylinder(root, "OrbPod", Vector3(-5.6, 0.75, -0.4), 1.25, 1.0, _make_material(Color(0.42, 0.85, 0.9, 1.0), 0.22, Color(0.29, 0.86, 1.0, 1.0), 0.4))
	_add_box(root, "PhotoBooth", Vector3(6.2, 1.0, -0.2), Vector3(3.6, 2.0, 3.0), _make_material(Color(0.8, 0.56, 0.44, 1.0), 0.34, Color(0.94, 0.62, 0.46, 1.0), 0.06))
	_add_box(root, "PhotoBoothSign", Vector3(6.2, 2.35, -1.25), Vector3(3.0, 0.35, 0.28), _make_material(Color(0.94, 0.72, 0.7, 1.0), 0.18, Color(0.98, 0.54, 0.72, 1.0), 0.38))
	_add_edge_trim(root, "PhotoBoothTrim", Vector3(6.2, 1.02, -0.2), Vector3(3.68, 1.96, 3.08), Color(1.0, 0.8, 0.72, 1.0), 0.26)
	_add_column(root, "ScannerA", Vector3(-2.2, 1.05, -1.1), 2.0, Color(0.86, 0.46, 0.78, 1.0))
	_add_column(root, "ScannerB", Vector3(-1.0, 1.2, -2.3), 2.3, Color(0.4, 0.82, 1.0, 1.0))
	_add_orb_light(root, "CenterWarmGlow", Vector3(0.2, 2.3, -1.1), 0.24, Color(1.0, 0.8, 0.72, 1.0), 0.64, 4.4)
	_add_planter(root, "LoungePlant", Vector3(4.7, 0.45, 2.2), 0.45, Color(0.92, 0.72, 0.82, 1.0), Color(0.58, 0.86, 0.68, 1.0))
	_add_art_panel(root, "PhotoWallLeft", Vector3(7.25, 1.9, -1.5), Vector2(1.0, 1.5), Color(1.0, 0.72, 0.82, 1.0), Color(1.0, 0.92, 0.98, 1.0))
	_add_art_panel(root, "PhotoWallRight", Vector3(5.2, 1.9, -1.5), Vector2(1.0, 1.5), Color(1.0, 0.64, 0.76, 1.0), Color(1.0, 0.9, 0.98, 1.0))
	_add_side_table(root, "FateSideTable", Vector3(3.9, 0.28, 3.2), 0.42, Color(0.9, 0.74, 0.82, 1.0))
	_add_floor_inlay(root, "FateWalkGlow", Vector3(0.2, 0.04, 0.8), Vector3(9.6, 0.02, 1.8), Color(0.82, 0.72, 0.8, 1.0), Color(0.94, 0.54, 0.72, 1.0))
	_add_round_table(root, "BoothTable", Vector3(6.15, 0.36, 0.6), 0.4, 0.05, Color(1.0, 0.8, 0.74, 1.0), Color(1.0, 0.62, 0.74, 1.0))
	_add_cup_cluster(root, "BoothDrinks", Vector3(5.98, 0.68, 0.56), 3, Color(1.0, 0.76, 0.86, 1.0), Color(1.0, 0.62, 0.72, 1.0))
	_add_cup_cluster(root, "LoungeDessert", Vector3(0.35, 0.72, 3.0), 3, Color(1.0, 0.84, 0.9, 1.0), Color(0.98, 0.68, 0.82, 1.0))
	_add_wall_sconce(root, "FateSconceLeft", Vector3(-7.2, 2.7, -0.8), Color(1.0, 0.8, 0.76, 1.0), 0.64, 4.2)
	_add_wall_sconce(root, "FateSconceRight", Vector3(7.2, 2.7, -0.8), Color(1.0, 0.8, 0.76, 1.0), 0.64, 4.2)
	_add_soft_partition(root, "FateLoungeVeil", Vector3(-4.2, 1.35, 2.1), Vector2(1.8, 2.0), Color(1.0, 0.82, 0.9, 1.0), Color(1.0, 0.94, 0.98, 1.0), 14.0)
	_add_ottoman_cluster(root, "FatePoufs", Vector3(1.0, 0.18, 4.2), 4, 0.26, Color(0.98, 0.72, 0.84, 1.0), Color(1.0, 0.86, 0.92, 1.0))
	_add_glow_shelf(root, "BoothGlowShelf", Vector3(6.2, 1.5, 1.15), Vector3(2.2, 0.08, 0.32), Color(1.0, 0.7, 0.78, 1.0), 0.2)
	_save_scene(root, "res://scenes/fate/FateSquare.tscn")

func build_cp_scene() -> void:
	var root := _create_scene_shell("CPRoom", "res://src/scenes/cp/CPRoom.gd", Color(0.15, 0.08, 0.18, 1.0), Color(0.98, 0.55, 0.86, 1.0), Vector3(0, 10.8, 14.6), Vector3(-29, 0, 0))
	_set_scene_mood(root, 0.72, 0.36, 0.22, 0.42)
	_add_box(root, "Floor", Vector3(0, -0.26, 0), Vector3(16.0, 0.5, 16.0), _make_material(Color(0.1, 0.07, 0.14, 1.0), 0.9))
	_add_tier(root, "Tier1", Vector3(0, 0.12, 0), Vector3(8.6, 0.24, 8.6), Color(0.5, 0.14, 0.36, 1.0), 0.08)
	_add_tier(root, "Tier2", Vector3(0, 0.42, 0), Vector3(6.2, 0.22, 6.2), Color(0.64, 0.2, 0.44, 1.0), 0.12)
	_add_tier(root, "Tier3", Vector3(0, 0.7, 0), Vector3(4.2, 0.2, 4.2), Color(0.76, 0.3, 0.54, 1.0), 0.16)
	_add_box(root, "GiftBase", Vector3(0, 1.18, 0), Vector3(2.0, 1.1, 2.0), _make_material(Color(0.64, 0.22, 0.46, 1.0), 0.34))
	_add_box(root, "GiftTop", Vector3(0, 1.95, 0), Vector3(1.3, 0.85, 1.3), _make_material(Color(0.8, 0.3, 0.6, 1.0), 0.28, Color(0.94, 0.42, 0.74, 1.0), 0.1))
	_add_sculpted_sofa(root, "BenchLeft", Vector3(-1.9, 0.58, 2.7), Vector3(1.8, 0.82, 0.86), Color(0.58, 0.24, 0.56, 1.0), Color(0.78, 0.42, 0.72, 1.0), -10.0)
	_add_sculpted_sofa(root, "BenchRight", Vector3(1.9, 0.58, 2.7), Vector3(1.8, 0.82, 0.86), Color(0.58, 0.24, 0.56, 1.0), Color(0.78, 0.42, 0.72, 1.0), 10.0)
	_add_rug(root, "BenchRug", Vector3(0, 0.02, 2.8), Vector3(5.6, 0.03, 2.2), Color(0.36, 0.16, 0.36, 1.0), Color(1.0, 0.48, 0.78, 1.0), 0.28)
	_add_pillows_on_sofa(root, "BenchLeft", [Color(0.9, 0.72, 0.98, 1.0), Color(0.98, 0.8, 0.92, 1.0), Color(0.86, 0.58, 0.82, 1.0)])
	_add_pillows_on_sofa(root, "BenchRight", [Color(0.9, 0.72, 0.98, 1.0), Color(0.98, 0.8, 0.92, 1.0), Color(0.86, 0.58, 0.82, 1.0)])
	_add_box(root, "WallBack", Vector3(0, 3.4, -5.8), Vector3(12.5, 6.6, 0.45), _make_material(Color(0.12, 0.07, 0.16, 1.0), 0.74))
	_add_box(root, "HeartPanelLeft", Vector3(-4.2, 2.95, -5.45), Vector3(2.4, 3.3, 0.18), _make_material(Color(0.72, 0.22, 0.48, 1.0), 0.22, Color(0.94, 0.34, 0.68, 1.0), 0.14))
	_add_box(root, "HeartPanelRight", Vector3(4.2, 2.95, -5.45), Vector3(2.4, 3.3, 0.18), _make_material(Color(0.72, 0.22, 0.48, 1.0), 0.22, Color(0.94, 0.34, 0.68, 1.0), 0.14))
	_add_box(root, "HeartPanelLeftInner", Vector3(-4.2, 2.95, -5.34), Vector3(1.5, 2.4, 0.08), _make_material(Color(0.96, 0.8, 0.88, 1.0), 0.3, Color(1.0, 0.72, 0.84, 1.0), 0.06))
	_add_box(root, "HeartPanelRightInner", Vector3(4.2, 2.95, -5.34), Vector3(1.5, 2.4, 0.08), _make_material(Color(0.96, 0.8, 0.88, 1.0), 0.3, Color(1.0, 0.72, 0.84, 1.0), 0.06))
	_add_column(root, "LightStripLeft", Vector3(-6.1, 3.0, -5.4), 5.8, Color(0.78, 0.32, 0.88, 1.0))
	_add_column(root, "LightStripRight", Vector3(6.1, 3.0, -5.4), 5.8, Color(0.78, 0.32, 0.88, 1.0))
	_add_orb_light(root, "GiftWarmGlow", Vector3(0, 2.8, 0), 0.28, Color(1.0, 0.78, 0.76, 1.0), 1.0, 5.8)
	_add_wall_sconce(root, "CpSconceLeft", Vector3(-5.5, 2.8, -4.7), Color(1.0, 0.76, 0.72, 1.0), 0.8, 4.8)
	_add_wall_sconce(root, "CpSconceRight", Vector3(5.5, 2.8, -4.7), Color(1.0, 0.76, 0.72, 1.0), 0.8, 4.8)
	_add_side_table(root, "CpTableLeft", Vector3(-3.2, 0.22, 2.85), 0.36, Color(0.72, 0.38, 0.62, 1.0))
	_add_side_table(root, "CpTableRight", Vector3(3.2, 0.22, 2.85), 0.36, Color(0.72, 0.38, 0.62, 1.0))
	_add_cylinder_cluster(root, "GiftCandles", Vector3(0.2, 1.62, 1.0), [0.14, 0.12, 0.1], Color(0.96, 0.62, 0.82, 1.0), Color(1.0, 0.84, 0.68, 1.0))
	_add_floor_inlay(root, "CpAisle", Vector3(0, 0.04, 3.1), Vector3(5.8, 0.02, 2.0), Color(0.22, 0.1, 0.24, 1.0), Color(0.82, 0.34, 0.62, 1.0))
	_add_edge_trim(root, "BackWallTrim", Vector3(0, 3.36, -5.55), Vector3(12.0, 0.08, 0.16), Color(0.94, 0.36, 0.74, 1.0), 0.24)
	_add_art_panel(root, "CenterLovePanel", Vector3(0, 3.0, -5.42), Vector2(2.2, 2.6), Color(0.92, 0.52, 0.76, 1.0), Color(1.0, 0.8, 0.88, 1.0))
	_add_cup_cluster(root, "CpTeaLeft", Vector3(-3.1, 0.58, 2.88), 2, Color(0.94, 0.76, 0.88, 1.0), Color(1.0, 0.84, 0.72, 1.0))
	_add_cup_cluster(root, "CpTeaRight", Vector3(3.1, 0.58, 2.88), 2, Color(0.94, 0.76, 0.88, 1.0), Color(1.0, 0.84, 0.72, 1.0))
	_add_ottoman_cluster(root, "CpFloorPoufs", Vector3(0.0, 0.16, 4.2), 3, 0.28, Color(0.96, 0.62, 0.84, 1.0), Color(1.0, 0.82, 0.88, 1.0))
	_add_soft_partition(root, "CpScreenLeft", Vector3(-5.0, 1.6, -2.0), Vector2(1.2, 2.4), Color(0.92, 0.42, 0.82, 1.0), Color(1.0, 0.76, 0.88, 1.0), 10.0)
	_add_soft_partition(root, "CpScreenRight", Vector3(5.0, 1.6, -2.0), Vector2(1.2, 2.4), Color(0.92, 0.42, 0.82, 1.0), Color(1.0, 0.76, 0.88, 1.0), -10.0)
	_save_scene(root, "res://scenes/cp/CPRoom.tscn")

func build_bar_scene() -> void:
	var root := _create_scene_shell("BarRoom", "res://src/scenes/bar/BarRoom.gd", Color(0.07, 0.04, 0.08, 1.0), Color(0.98, 0.68, 0.74, 1.0), Vector3(0, 10.0, 13.7), Vector3(-27, 0, 0))
	_add_box(root, "Floor", Vector3(0, -0.22, 0), Vector3(15.0, 0.45, 15.0), _make_material(Color(0.12, 0.1, 0.16, 1.0), 0.88))
	_add_box(root, "BackWall", Vector3(0, 3.0, -6.8), Vector3(14.6, 6.0, 0.42), _make_material(Color(0.18, 0.1, 0.16, 1.0), 0.72))
	_add_box(root, "LeftWall", Vector3(-7.1, 3.0, 0), Vector3(0.42, 6.0, 14.6), _make_material(Color(0.16, 0.08, 0.14, 1.0), 0.72))
	_add_box(root, "RightWall", Vector3(7.1, 3.0, 0), Vector3(0.42, 6.0, 14.6), _make_material(Color(0.16, 0.08, 0.14, 1.0), 0.72))
	_add_cylinder(root, "BarCounterOuter", Vector3(0, 1.0, 0.2), 3.6, 1.1, _make_material(Color(0.88, 0.58, 0.34, 1.0), 0.28, Color(0.94, 0.48, 0.76, 1.0), 0.42))
	_add_disc(root, "BarCounterTop", Vector3(0, 1.58, 0.2), 3.62, 0.12, _make_material(Color(0.96, 0.8, 0.62, 1.0), 0.18, Color(1.0, 0.72, 0.58, 1.0), 0.2))
	_add_cylinder(root, "BarCounterInner", Vector3(0, 1.12, 0.2), 2.2, 0.92, _make_material(Color(0.14, 0.1, 0.16, 1.0), 0.5))
	_add_cylinder(root, "InnerCore", Vector3(0, 0.58, 0.2), 1.55, 0.86, _make_material(Color(0.12, 0.08, 0.14, 1.0), 0.64))
	_add_disc(root, "BarCounterAccent", Vector3(0, 1.24, 0.2), 3.1, 0.1, _make_material(Color(0.96, 0.46, 0.62, 1.0), 0.16, Color(1.0, 0.7, 0.52, 1.0), 0.36))
	_add_box(root, "BottleShelfLeft", Vector3(-3.8, 3.1, -6.2), Vector3(4.8, 3.2, 0.34), _make_material(Color(0.84, 0.48, 0.3, 1.0), 0.26, Color(0.94, 0.64, 0.28, 1.0), 0.26))
	_add_box(root, "BottleShelfRight", Vector3(0.8, 3.1, -6.2), Vector3(4.4, 3.2, 0.34), _make_material(Color(0.84, 0.48, 0.3, 1.0), 0.26, Color(0.94, 0.64, 0.28, 1.0), 0.26))
	_add_box(root, "NeonBoard", Vector3(4.5, 3.6, -6.3), Vector3(3.2, 1.6, 0.2), _make_material(Color(0.28, 0.64, 0.96, 1.0), 0.08, Color(0.38, 0.78, 1.0, 1.0), 1.0))
	_add_sculpted_sofa(root, "SofaLeft", Vector3(-5.0, 0.45, 5.0), Vector3(3.0, 0.95, 1.28), Color(0.58, 0.26, 0.4, 1.0), Color(0.84, 0.56, 0.66, 1.0), 18.0)
	_add_sculpted_sofa(root, "SofaRight", Vector3(5.0, 0.45, 4.8), Vector3(3.0, 0.95, 1.28), Color(0.58, 0.26, 0.4, 1.0), Color(0.84, 0.56, 0.66, 1.0), -18.0)
	_add_round_table(root, "CenterTable", Vector3(0, 0.42, 4.6), 0.82, 0.1, Color(0.3, 0.18, 0.24, 1.0), Color(0.96, 0.72, 0.58, 1.0))
	_add_rug(root, "LoungeRug", Vector3(0, 0.02, 4.8), Vector3(8.6, 0.03, 3.0), Color(0.24, 0.14, 0.18, 1.0), Color(1.0, 0.64, 0.52, 1.0), 0.18)
	_add_pillows_on_sofa(root, "SofaLeft", [Color(0.94, 0.72, 0.78, 1.0), Color(0.86, 0.46, 0.5, 1.0), Color(0.98, 0.82, 0.66, 1.0)])
	_add_pillows_on_sofa(root, "SofaRight", [Color(0.94, 0.72, 0.78, 1.0), Color(0.86, 0.46, 0.5, 1.0), Color(0.98, 0.82, 0.66, 1.0)])
	_add_stool_ring(root, 10, 4.5, 0.62, Color(0.42, 0.22, 0.24, 1.0))
	_add_hanging_light(root, "PendantA", Vector3(-4.8, 5.0, -0.8), Color(1.0, 0.82, 0.62, 1.0), 2.2, 7.2)
	_add_hanging_light(root, "PendantB", Vector3(0, 5.1, -0.4), Color(1.0, 0.82, 0.62, 1.0), 2.6, 7.6)
	_add_hanging_light(root, "PendantC", Vector3(4.8, 5.0, -0.8), Color(1.0, 0.82, 0.62, 1.0), 2.2, 7.2)
	_add_planter(root, "BarPlantLeft", Vector3(-6.0, 0.5, -3.8), 0.42, Color(0.38, 0.22, 0.26, 1.0), Color(0.56, 0.88, 0.62, 1.0))
	_add_planter(root, "BarPlantRight", Vector3(6.0, 0.5, -3.8), 0.42, Color(0.38, 0.22, 0.26, 1.0), Color(0.56, 0.88, 0.62, 1.0))
	_add_bottle_cluster(root, "BackBarBottlesLeft", Vector3(-4.8, 2.15, -6.0), 6, Color(0.84, 0.56, 0.34, 1.0), Color(0.56, 0.82, 1.0, 1.0))
	_add_bottle_cluster(root, "BackBarBottlesRight", Vector3(1.2, 2.15, -6.0), 6, Color(0.84, 0.56, 0.34, 1.0), Color(0.96, 0.74, 0.42, 1.0))
	_add_art_panel(root, "BarPoster", Vector3(-5.9, 2.5, -6.35), Vector2(1.5, 1.9), Color(0.86, 0.46, 0.62, 1.0), Color(0.98, 0.78, 0.7, 1.0))
	_add_shelf_stack(root, "BarShelfCenter", Vector3(4.6, 2.2, -6.15), Vector3(2.6, 2.2, 0.48), 4, Color(0.42, 0.24, 0.2, 1.0), Color(1.0, 0.62, 0.48, 1.0))
	_add_cup_cluster(root, "CounterCups", Vector3(-0.6, 1.74, -2.1), 4, Color(0.96, 0.78, 0.62, 1.0), Color(0.96, 0.56, 0.48, 1.0))
	_add_cup_cluster(root, "TableCups", Vector3(0.1, 0.78, 4.6), 3, Color(0.98, 0.76, 0.66, 1.0), Color(0.98, 0.54, 0.44, 1.0))
	_add_rug(root, "BarRunner", Vector3(0, 0.02, -2.4), Vector3(4.2, 0.03, 2.4), Color(0.2, 0.12, 0.14, 1.0), Color(1.0, 0.54, 0.46, 1.0), 0.22)
	_add_wall_sconce(root, "BarSconceLeft", Vector3(-6.8, 2.8, 2.2), Color(1.0, 0.76, 0.62, 1.0), 1.0, 5.0)
	_add_wall_sconce(root, "BarSconceRight", Vector3(6.8, 2.8, 2.2), Color(1.0, 0.76, 0.62, 1.0), 1.0, 5.0)
	_add_ottoman_cluster(root, "BarPoufs", Vector3(0.0, 0.18, 6.1), 4, 0.26, Color(0.78, 0.34, 0.42, 1.0), Color(0.98, 0.72, 0.58, 1.0))
	_add_glow_shelf(root, "BackBarGlowShelf", Vector3(-1.4, 2.45, -6.08), Vector3(7.2, 0.08, 0.32), Color(1.0, 0.6, 0.48, 1.0), 0.42)
	_add_soft_partition(root, "BarCornerScreen", Vector3(-6.0, 1.4, 5.6), Vector2(1.4, 2.2), Color(0.54, 0.24, 0.3, 1.0), Color(0.94, 0.62, 0.52, 1.0), 18.0)
	_save_scene(root, "res://scenes/bar/BarRoom.tscn")

func build_house_scene() -> void:
	var root := _create_scene_shell("PersonalHouse", "res://src/scenes/house/PersonalHouse.gd", Color(0.46, 0.38, 0.62, 1.0), Color(1.0, 0.82, 0.68, 1.0), Vector3(0.8, 5.9, 9.7), Vector3(-26, 12, 0))
	_set_scene_mood(root, 0.84, 0.56, 0.34, 0.62)
	_set_camera_pose(root, Vector3(0.8, 5.9, 9.7), Vector3(-26, 12, 0), 50.0)
	_add_floating_island(root, Vector3(0, -2.1, 0), Vector3(11.5, 4.6, 9.5), _make_material(Color(0.68, 0.4, 0.3, 1.0), 0.95))
	_add_box(root, "GroundPlate", Vector3(0, -0.05, 0), Vector3(10.8, 0.35, 8.8), _make_material(Color(0.86, 0.7, 0.38, 1.0), 0.85))
	_add_box(root, "Lawn", Vector3(1.2, 0.08, 2.4), Vector3(5.2, 0.14, 3.2), _make_material(Color(0.48, 0.75, 0.42, 1.0), 0.95))
	_add_box(root, "BedroomBackWall", Vector3(-2.7, 1.15, -2.95), Vector3(4.4, 2.3, 0.22), _make_material(Color(0.7, 0.56, 0.46, 1.0), 0.58))
	_add_box(root, "BedroomSideWall", Vector3(-4.8, 1.15, -1.25), Vector3(0.22, 2.3, 3.4), _make_material(Color(0.64, 0.5, 0.4, 1.0), 0.58))
	_add_box(root, "BedroomCanopy", Vector3(-2.7, 2.32, -1.25), Vector3(4.4, 0.18, 3.4), _make_material(Color(0.82, 0.7, 0.58, 1.0), 0.42))
	_add_box(root, "BedroomRail", Vector3(-2.0, 0.74, 0.38), Vector3(2.7, 0.58, 0.16), _make_material(Color(0.96, 0.88, 0.8, 0.34), 0.12, Color(1.0, 0.76, 0.64, 1.0), 0.04))
	_add_box(root, "BedroomHeadboard", Vector3(-2.7, 1.0, -2.32), Vector3(2.3, 1.0, 0.16), _make_material(Color(0.84, 0.68, 0.56, 1.0), 0.34))
	_add_round_bed(root, "Bed", Vector3(-2.7, 0.34, -1.2), Vector3(2.2, 0.62, 1.45), Color(0.94, 0.86, 0.8, 1.0), Color(0.88, 0.68, 0.58, 1.0))
	_add_round_table(root, "Desk", Vector3(-4.1, 0.46, -0.1), 0.68, 0.08, Color(0.78, 0.58, 0.4, 1.0), Color(1.0, 0.86, 0.72, 1.0))
	_add_rug(root, "BedroomRug", Vector3(-2.8, 0.02, -0.1), Vector3(4.0, 0.03, 2.3), Color(0.94, 0.82, 0.7, 1.0), Color(1.0, 0.74, 0.62, 1.0), 0.16)
	_add_pillows_on_bed(root, "Bed", [Color(1.0, 0.9, 0.82, 1.0), Color(0.96, 0.8, 0.72, 1.0), Color(0.92, 0.72, 0.64, 1.0)])
	_add_box(root, "KitchenWall", Vector3(2.4, 1.0, -1.8), Vector3(2.6, 2.0, 0.42), _make_material(Color(0.94, 0.84, 0.72, 1.0), 0.48))
	_add_box(root, "GardenBedA", Vector3(3.0, 0.25, 0.5), Vector3(2.1, 0.42, 1.8), _make_material(Color(0.8, 0.65, 0.42, 1.0), 0.72))
	_add_box(root, "GardenBedB", Vector3(5.2, 0.25, 0.5), Vector3(2.1, 0.42, 1.8), _make_material(Color(0.82, 0.68, 0.45, 1.0), 0.72))
	_add_box(root, "GardenBedC", Vector3(3.0, 0.25, 2.7), Vector3(2.1, 0.42, 1.8), _make_material(Color(0.8, 0.65, 0.42, 1.0), 0.72))
	_add_box(root, "GardenBedD", Vector3(5.2, 0.25, 2.7), Vector3(2.1, 0.42, 1.8), _make_material(Color(0.82, 0.68, 0.45, 1.0), 0.72))
	_add_crop_rows(root, "GardenA", Vector3(3.0, 0.42, 0.5), Vector2(1.4, 1.2), 3, 3, Color(0.62, 0.84, 0.34, 1.0))
	_add_crop_rows(root, "GardenB", Vector3(5.2, 0.42, 0.5), Vector2(1.4, 1.2), 3, 3, Color(0.88, 0.76, 0.28, 1.0))
	_add_crop_rows(root, "GardenC", Vector3(3.0, 0.42, 2.7), Vector2(1.4, 1.2), 3, 3, Color(0.54, 0.8, 0.42, 1.0))
	_add_crop_rows(root, "GardenD", Vector3(5.2, 0.42, 2.7), Vector2(1.4, 1.2), 3, 3, Color(0.96, 0.82, 0.34, 1.0))
	_add_tree(root, "PalmTree", Vector3(-0.2, 0.2, -2.4), 1.8, Color(0.64, 0.8, 0.35, 1.0))
	_add_fence_ring(root, Vector3(1.2, 0.4, 2.4), Vector3(5.4, 0.7, 3.4), Color(0.84, 0.76, 0.68, 1.0))
	_add_orb_light(root, "BedroomLamp", Vector3(-1.8, 1.4, -0.5), 0.22, Color(1.0, 0.82, 0.68, 1.0), 1.7, 5.6)
	_add_orb_light(root, "GardenLamp", Vector3(0.8, 1.1, 2.2), 0.2, Color(1.0, 0.84, 0.7, 1.0), 1.2, 4.8)
	_add_planter(root, "KitchenPlant", Vector3(1.5, 0.45, -2.0), 0.36, Color(0.86, 0.76, 0.64, 1.0), Color(0.58, 0.86, 0.62, 1.0))
	_add_art_panel(root, "BedroomFrame", Vector3(-1.2, 1.8, -3.18), Vector2(0.92, 0.82), Color(0.96, 0.82, 0.68, 1.0), Color(1.0, 0.94, 0.84, 1.0))
	_add_shelf_stack(root, "PantryShelf", Vector3(4.8, 1.2, -1.4), Vector3(1.6, 2.2, 0.56), 4, Color(0.84, 0.68, 0.46, 1.0), Color(1.0, 0.88, 0.68, 1.0))
	_add_box(root, "KitchenIsland", Vector3(2.6, 0.5, 0.0), Vector3(1.8, 1.0, 1.0), _make_material(Color(0.92, 0.8, 0.62, 1.0), 0.36))
	_add_cup_cluster(root, "KitchenBowls", Vector3(2.4, 1.04, 0.0), 3, Color(1.0, 0.88, 0.72, 1.0), Color(0.88, 0.68, 0.42, 1.0))
	_add_floor_inlay(root, "YardPath", Vector3(-1.1, 0.04, 2.2), Vector3(3.2, 0.02, 1.4), Color(0.9, 0.8, 0.62, 1.0), Color(1.0, 0.86, 0.7, 1.0))
	_add_rug(root, "PetMat", Vector3(-0.6, 0.02, 3.9), Vector3(1.8, 0.03, 1.2), Color(0.98, 0.84, 0.66, 1.0), Color(0.94, 0.68, 0.46, 1.0), 0.08)
	_add_orb_light(root, "PetToyGlow", Vector3(-0.6, 0.26, 3.9), 0.12, Color(1.0, 0.74, 0.46, 1.0), 0.5, 2.2)
	_add_ottoman_cluster(root, "PorchPoufs", Vector3(-0.8, 0.18, 1.2), 3, 0.24, Color(0.96, 0.8, 0.62, 1.0), Color(0.84, 0.68, 0.42, 1.0))
	_add_glow_shelf(root, "BedroomGlowShelf", Vector3(-2.7, 1.5, -3.0), Vector3(2.4, 0.08, 0.3), Color(1.0, 0.82, 0.68, 1.0), 0.18)
	_add_soft_partition(root, "GardenVeil", Vector3(0.6, 1.2, 4.3), Vector2(1.6, 1.8), Color(0.94, 0.84, 0.72, 1.0), Color(1.0, 0.92, 0.8, 1.0), -12.0)
	_save_scene(root, "res://scenes/house/PersonalHouse.tscn")

func _create_scene_shell(scene_name: String, script_path: String, bg_color: Color, light_color: Color, camera_pos: Vector3 = Vector3(0, 10.5, 14.5), camera_rotation: Vector3 = Vector3(-32, 0, 0)) -> Node3D:
	var root := Node3D.new()
	root.name = scene_name
	root.set_script(load(script_path))

	var environment := WorldEnvironment.new()
	environment.name = "WorldEnvironment"
	environment.environment = _make_environment(bg_color)
	root.add_child(environment)

	var camera := Camera3D.new()
	camera.name = "Camera3D"
	camera.position = camera_pos
	camera.rotation_degrees = camera_rotation
	camera.fov = 39.0
	camera.current = true
	root.add_child(camera)

	var light := DirectionalLight3D.new()
	light.name = "SunLight"
	light.rotation_degrees = Vector3(-48, 32, 0)
	light.light_color = light_color
	light.light_energy = 0.92
	light.shadow_enabled = true
	light.light_angular_distance = 9.0
	root.add_child(light)

	var warm_fill := OmniLight3D.new()
	warm_fill.name = "WarmFillLight"
	warm_fill.position = Vector3(0, 4.4, 4.8)
	warm_fill.light_color = Color(1.0, 0.8, 0.7, 1.0)
	warm_fill.light_energy = 0.96
	warm_fill.omni_range = 17.0
	root.add_child(warm_fill)

	var rim_fill := OmniLight3D.new()
	rim_fill.name = "RimFillLight"
	rim_fill.position = Vector3(-4.8, 3.6, -4.8)
	rim_fill.light_color = Color(0.84, 0.88, 1.0, 1.0)
	rim_fill.light_energy = 0.62
	rim_fill.omni_range = 15.0
	root.add_child(rim_fill)

	var bounce_fill := OmniLight3D.new()
	bounce_fill.name = "BounceFillLight"
	bounce_fill.position = Vector3(4.6, 2.9, 2.8)
	bounce_fill.light_color = Color(1.0, 0.74, 0.66, 1.0)
	bounce_fill.light_energy = 0.55
	bounce_fill.omni_range = 12.0
	root.add_child(bounce_fill)

	return root

func _make_environment(bg_color: Color) -> Environment:
	var environment := Environment.new()
	environment.background_mode = Environment.BG_COLOR
	environment.background_color = bg_color
	environment.ambient_light_source = Environment.AMBIENT_SOURCE_COLOR
	environment.ambient_light_color = bg_color.lerp(Color(1.0, 0.92, 0.84, 1.0), 0.64)
	environment.ambient_light_energy = 0.74
	environment.glow_enabled = true
	environment.glow_intensity = 0.2
	environment.glow_bloom = 0.08
	environment.tonemap_mode = Environment.TONE_MAPPER_ACES
	environment.adjustment_enabled = true
	environment.adjustment_brightness = 0.9
	environment.adjustment_contrast = 1.08
	environment.adjustment_saturation = 1.1
	environment.fog_enabled = true
	environment.fog_light_color = bg_color.lerp(Color(1.0, 0.84, 0.76, 1.0), 0.52)
	environment.fog_light_energy = 0.36
	environment.fog_density = 0.008
	environment.fog_aerial_perspective = 0.18
	return environment

func _make_material(albedo: Color, roughness: float, emission: Color = Color(0, 0, 0, 1), emission_energy: float = 0.0) -> StandardMaterial3D:
	var material := StandardMaterial3D.new()
	material.albedo_color = albedo
	material.roughness = roughness
	material.specular_mode = BaseMaterial3D.SPECULAR_SCHLICK_GGX
	material.metallic_specular = 0.52
	material.clearcoat_enabled = true
	material.clearcoat = 0.26
	material.clearcoat_roughness = clamp(roughness * 0.86, 0.06, 0.84)
	material.rim_enabled = true
	material.rim = clamp(0.08 + (1.0 - roughness) * 0.14, 0.08, 0.22)
	material.rim_tint = 0.3
	if emission_energy > 0.0:
		material.emission_enabled = true
		material.emission = emission
		material.emission_energy_multiplier = emission_energy * 0.42
	if albedo.a < 0.999:
		material.transparency = BaseMaterial3D.TRANSPARENCY_ALPHA
	return material

func _add_box(parent: Node3D, name: String, pos: Vector3, size: Vector3, material: Material, rotation_degrees: Vector3 = Vector3.ZERO) -> MeshInstance3D:
	var mesh := BoxMesh.new()
	mesh.size = size
	mesh.material = material
	var node := MeshInstance3D.new()
	node.name = name
	node.position = pos
	node.rotation_degrees = rotation_degrees
	node.mesh = mesh
	parent.add_child(node)
	return node

func _make_leather_material(albedo: Color, sheen: Color) -> StandardMaterial3D:
	return _make_material(albedo, 0.44, sheen, 0.08)

func _add_cylinder(parent: Node3D, name: String, pos: Vector3, radius: float, height: float, material: Material) -> MeshInstance3D:
	var mesh := CylinderMesh.new()
	mesh.top_radius = radius
	mesh.bottom_radius = radius
	mesh.height = height
	mesh.material = material
	var node := MeshInstance3D.new()
	node.name = name
	node.position = pos
	node.mesh = mesh
	parent.add_child(node)
	return node

func _add_disc(parent: Node3D, name: String, pos: Vector3, radius: float, height: float, material: Material) -> MeshInstance3D:
	var node := _add_cylinder(parent, name, pos, radius, height, material)
	return node

func _add_capsule(parent: Node3D, name: String, pos: Vector3, radius: float, height: float, material: Material, rotation: Vector3 = Vector3.ZERO) -> MeshInstance3D:
	var mesh := CapsuleMesh.new()
	mesh.radius = radius
	mesh.height = height
	mesh.material = material
	var node := MeshInstance3D.new()
	node.name = name
	node.position = pos
	node.rotation_degrees = rotation
	node.mesh = mesh
	parent.add_child(node)
	return node

func _add_round_table(parent: Node3D, name: String, pos: Vector3, radius: float, top_height: float, top_color: Color, accent_color: Color) -> void:
	_add_disc(parent, "%sTop" % name, pos + Vector3(0, 0.32, 0), radius, top_height, _make_material(top_color, 0.24, accent_color, 0.08))
	_add_cylinder(parent, "%sLeg" % name, pos + Vector3(0, 0.1, 0), radius * 0.12, 0.42, _make_material(top_color.darkened(0.25), 0.36))
	_add_disc(parent, "%sBase" % name, pos + Vector3(0, -0.08, 0), radius * 0.38, 0.08, _make_material(top_color.darkened(0.18), 0.42))

func _add_sculpted_sofa(parent: Node3D, name: String, pos: Vector3, size: Vector3, base_color: Color, accent_color: Color, yaw: float) -> void:
	var sofa := Node3D.new()
	sofa.name = name
	sofa.position = pos
	sofa.rotation_degrees = Vector3(0, yaw, 0)
	parent.add_child(sofa)

	var leather := _make_leather_material(base_color, accent_color)
	var accent := _make_material(accent_color, 0.36, accent_color.lightened(0.08), 0.04)
	var highlight := _make_material(base_color.lightened(0.12), 0.28, accent_color.lightened(0.08), 0.06)

	_add_capsule(sofa, "Seat", Vector3(0, 0.18, 0), size.z * 0.34, size.x - size.z * 0.8, leather, Vector3(0, 0, 90))
	_add_capsule(sofa, "Back", Vector3(0, size.y * 0.55, -size.z * 0.28), size.z * 0.28, size.x - size.z * 0.7, accent, Vector3(0, 0, 90))
	_add_capsule(sofa, "ArmLeft", Vector3(-size.x * 0.46, size.y * 0.36, 0), size.z * 0.16, size.z * 0.44, leather)
	_add_capsule(sofa, "ArmRight", Vector3(size.x * 0.46, size.y * 0.36, 0), size.z * 0.16, size.z * 0.44, leather)
	_add_capsule(sofa, "FrontRoll", Vector3(0, 0.16, size.z * 0.16), size.z * 0.09, size.x - size.z * 0.92, highlight, Vector3(0, 0, 90))
	_add_capsule(sofa, "Lumbar", Vector3(0, size.y * 0.46, -size.z * 0.02), size.z * 0.12, size.x - size.z * 0.98, highlight, Vector3(0, 0, 90))
	_add_disc(sofa, "Base", Vector3(0, -0.02, 0), size.x * 0.28, 0.08, _make_material(base_color.darkened(0.24), 0.52))

func _add_round_bed(parent: Node3D, name: String, pos: Vector3, size: Vector3, mattress_color: Color, accent_color: Color) -> void:
	var bed := Node3D.new()
	bed.name = name
	bed.position = pos
	parent.add_child(bed)
	_add_capsule(bed, "Mattress", Vector3(0, 0.22, 0), size.z * 0.34, size.x - size.z * 0.78, _make_material(mattress_color, 0.52, accent_color, 0.04), Vector3(0, 0, 90))
	_add_capsule(bed, "Headboard", Vector3(0, 0.68, -size.z * 0.42), size.z * 0.24, size.x - size.z * 0.66, _make_leather_material(accent_color, accent_color.lightened(0.14)), Vector3(0, 0, 90))
	_add_capsule(bed, "Coverlet", Vector3(0, 0.3, size.z * 0.02), size.z * 0.22, size.x - size.z * 0.92, _make_material(mattress_color.lightened(0.06), 0.42, accent_color.lightened(0.08), 0.04), Vector3(0, 0, 90))
	_add_capsule(bed, "FootRoll", Vector3(0, 0.34, size.z * 0.3), size.z * 0.08, size.x - size.z * 1.04, _make_material(accent_color.lightened(0.04), 0.34, accent_color.lightened(0.08), 0.05), Vector3(0, 0, 90))
	_add_disc(bed, "Platform", Vector3(0, 0.02, 0), size.x * 0.34, 0.08, _make_material(accent_color.darkened(0.18), 0.48))

func _add_rug(parent: Node3D, name: String, pos: Vector3, size: Vector3, base_color: Color, edge_color: Color, emission_energy: float = 0.0) -> void:
	_add_box(parent, "%sBase" % name, pos, size, _make_material(base_color, 0.88, edge_color, emission_energy))
	_add_edge_trim(parent, "%sTrim" % name, pos + Vector3(0, size.y * 0.5, 0), size + Vector3(0.06, 0.0, 0.06), edge_color, emission_energy * 0.65)

func _add_edge_trim(parent: Node3D, name: String, pos: Vector3, size: Vector3, glow_color: Color, emission_energy: float) -> void:
	var mat := _make_material(glow_color, 0.12, glow_color, emission_energy)
	_add_box(parent, "%sNorth" % name, pos + Vector3(0, 0, -size.z * 0.5), Vector3(size.x, size.y, 0.08), mat)
	_add_box(parent, "%sSouth" % name, pos + Vector3(0, 0, size.z * 0.5), Vector3(size.x, size.y, 0.08), mat)
	_add_box(parent, "%sWest" % name, pos + Vector3(-size.x * 0.5, 0, 0), Vector3(0.08, size.y, size.z), mat)
	_add_box(parent, "%sEast" % name, pos + Vector3(size.x * 0.5, 0, 0), Vector3(0.08, size.y, size.z), mat)

func _add_planter(parent: Node3D, name: String, pos: Vector3, radius: float, pot_color: Color, leaf_color: Color) -> void:
	_add_disc(parent, "%sPot" % name, pos, radius, 0.34, _make_material(pot_color, 0.36))
	_add_disc(parent, "%sSoil" % name, pos + Vector3(0, 0.18, 0), radius * 0.72, 0.04, _make_material(Color(0.26, 0.18, 0.12, 1.0), 0.92))
	_add_capsule(parent, "%sLeafA" % name, pos + Vector3(-radius * 0.2, 0.78, 0), radius * 0.18, radius * 1.05, _make_material(leaf_color, 0.68, leaf_color.lightened(0.08), 0.05), Vector3(0, 0, 28))
	_add_capsule(parent, "%sLeafB" % name, pos + Vector3(radius * 0.18, 0.84, 0.06), radius * 0.16, radius * 0.92, _make_material(leaf_color, 0.68, leaf_color.lightened(0.08), 0.05), Vector3(0, 0, -34))
	_add_capsule(parent, "%sLeafC" % name, pos + Vector3(0, 0.92, -0.05), radius * 0.14, radius * 0.82, _make_material(leaf_color.lightened(0.06), 0.66, leaf_color.lightened(0.12), 0.05), Vector3(0, 0, 6))

func _add_art_panel(parent: Node3D, name: String, pos: Vector3, size: Vector2, frame_color: Color, art_color: Color) -> void:
	_add_box(parent, "%sFrame" % name, pos, Vector3(size.x, size.y, 0.08), _make_material(frame_color, 0.22))
	_add_box(parent, "%sArt" % name, pos + Vector3(0, 0, 0.05), Vector3(size.x * 0.78, size.y * 0.74, 0.03), _make_material(art_color, 0.1, art_color, 0.25))

func _add_cylinder_cluster(parent: Node3D, name: String, pos: Vector3, radii: Array[float], base_color: Color, glow_color: Color) -> void:
	for index: int in range(radii.size()):
		var offset := float(index) * 0.22
		_add_disc(parent, "%sBase%d" % [name, index], pos + Vector3(offset - 0.22, 0, 0), radii[index], 0.28 + index * 0.05, _make_material(base_color, 0.32, glow_color, 0.12))
		_add_orb_light(parent, "%sGlow%d" % [name, index], pos + Vector3(offset - 0.22, 0.26 + index * 0.08, 0), radii[index] * 0.35, glow_color, 0.8 + index * 0.15, 2.6 + index * 0.4)

func _add_simple_bench(parent: Node3D, name: String, pos: Vector3, size: Vector3, color: Color) -> void:
	_add_box(parent, "%sSeat" % name, pos + Vector3(0, 0.26, 0), Vector3(size.x, 0.12, size.z), _make_material(color, 0.48))
	_add_box(parent, "%sBack" % name, pos + Vector3(0, 0.58, -size.z * 0.28), Vector3(size.x, 0.18, 0.12), _make_material(color.lightened(0.08), 0.42))
	_add_box(parent, "%sLegL" % name, pos + Vector3(-size.x * 0.36, 0.12, 0), Vector3(0.1, 0.24, 0.1), _make_material(color.darkened(0.18), 0.62))
	_add_box(parent, "%sLegR" % name, pos + Vector3(size.x * 0.36, 0.12, 0), Vector3(0.1, 0.24, 0.1), _make_material(color.darkened(0.18), 0.62))

func _add_side_table(parent: Node3D, name: String, pos: Vector3, radius: float, color: Color) -> void:
	_add_round_table(parent, name, pos, radius, 0.06, color, color.lightened(0.18))
	_add_orb_light(parent, "%sTea" % name, pos + Vector3(0.08, 0.44, 0), 0.06, Color(1.0, 0.86, 0.72, 1.0), 0.35, 1.6)

func _add_ottoman_cluster(parent: Node3D, name: String, center: Vector3, count: int, radius: float, base_color: Color, accent_color: Color) -> void:
	for index: int in range(count):
		var spread := (float(index) - float(count - 1) * 0.5) * radius * 1.8
		_add_capsule(parent, "%sSeat%d" % [name, index], center + Vector3(spread, 0.1, sin(float(index)) * radius * 0.35), radius, radius * 0.4, _make_leather_material(base_color.lightened(index * 0.03), accent_color), Vector3(0, 0, 90))
		_add_disc(parent, "%sBase%d" % [name, index], center + Vector3(spread, -0.02, sin(float(index)) * radius * 0.35), radius * 0.72, 0.06, _make_material(base_color.darkened(0.16), 0.58))

func _add_bottle_cluster(parent: Node3D, name: String, pos: Vector3, count: int, glass_color: Color, liquid_color: Color) -> void:
	for index: int in range(count):
		var x := float(index) * 0.38
		_add_capsule(parent, "%sBottle%d" % [name, index], pos + Vector3(x, 0.0, 0), 0.06 + float(index % 2) * 0.01, 0.32 + float(index % 3) * 0.06, _make_material(glass_color, 0.08, liquid_color, 0.08))

func _add_cup_cluster(parent: Node3D, name: String, pos: Vector3, count: int, cup_color: Color, drink_color: Color) -> void:
	for index: int in range(count):
		var offset := (float(index) - float(count - 1) * 0.5) * 0.18
		_add_cylinder(parent, "%sCup%d" % [name, index], pos + Vector3(offset, 0.0, 0), 0.055, 0.12, _make_material(cup_color, 0.28))
		_add_disc(parent, "%sDrink%d" % [name, index], pos + Vector3(offset, 0.05, 0), 0.04, 0.02, _make_material(drink_color, 0.08, drink_color, 0.18))

func _add_crop_rows(parent: Node3D, name: String, center: Vector3, area: Vector2, rows: int, cols: int, crop_color: Color) -> void:
	for row: int in range(rows):
		for col: int in range(cols):
			var x: float = (float(col) / max(1.0, float(cols - 1)) - 0.5) * area.x
			var z: float = (float(row) / max(1.0, float(rows - 1)) - 0.5) * area.y
			_add_capsule(parent, "%sCrop_%d_%d" % [name, row, col], center + Vector3(x, 0.12, z), 0.06, 0.22, _make_material(crop_color, 0.72, crop_color.lightened(0.08), 0.04), Vector3(0, 0, 18 - row * 8 + col * 5))

func _add_wall_sconce(parent: Node3D, name: String, pos: Vector3, color: Color, energy: float, light_range: float) -> void:
	_add_box(parent, "%sMount" % name, pos, Vector3(0.26, 0.42, 0.14), _make_material(Color(0.28, 0.2, 0.24, 1.0), 0.42))
	_add_orb_light(parent, name, pos + Vector3(0, 0.05, 0.16), 0.12, color, energy, light_range)

func _add_pillows_on_sofa(parent: Node3D, sofa_name: String, colors: Array[Color]) -> void:
	var sofa := parent.get_node_or_null(sofa_name) as Node3D
	if sofa == null:
		return
	var x_positions := [-0.48, 0.0, 0.46]
	for index: int in range(min(colors.size(), x_positions.size())):
		var size := Vector3(0.34, 0.16, 0.2)
		if index == 1:
			size = Vector3(0.3, 0.14, 0.18)
		_add_box(sofa, "Pillow%d" % index, Vector3(x_positions[index], 0.48, -0.05 - abs(x_positions[index]) * 0.04), size, _make_material(colors[index], 0.62))

func _add_pillows_on_bed(parent: Node3D, bed_name: String, colors: Array[Color]) -> void:
	var bed := parent.get_node_or_null(bed_name) as Node3D
	if bed == null:
		return
	var x_positions := [-0.42, 0.0, 0.42]
	for index: int in range(min(colors.size(), x_positions.size())):
		var size := Vector3(0.4, 0.15, 0.22)
		if index == 1:
			size = Vector3(0.3, 0.13, 0.18)
		_add_box(bed, "Pillow%d" % index, Vector3(x_positions[index], 0.48, -0.2 - abs(x_positions[index]) * 0.04), size, _make_material(colors[index], 0.66))

func _add_orb_light(parent: Node3D, name: String, pos: Vector3, radius: float, color: Color, energy: float, light_range: float) -> void:
	var bulb := SphereMesh.new()
	bulb.radius = radius
	bulb.height = radius * 2.0
	bulb.material = _make_material(color, 0.08, color, 1.0)
	var orb := MeshInstance3D.new()
	orb.name = "%sBulb" % name
	orb.position = pos
	orb.mesh = bulb
	parent.add_child(orb)

	var light := OmniLight3D.new()
	light.name = name
	light.position = pos
	light.light_color = color
	light.light_energy = energy
	light.omni_range = light_range
	parent.add_child(light)

func _add_hanging_light(parent: Node3D, name: String, pos: Vector3, color: Color, energy: float, light_range: float) -> void:
	_add_capsule(parent, "%sCord" % name, pos + Vector3(0, -0.6, 0), 0.03, 0.9, _make_material(Color(0.18, 0.14, 0.16, 1.0), 0.85))
	_add_orb_light(parent, name, pos + Vector3(0, -1.15, 0), 0.18, color, energy, light_range)

func _add_column(parent: Node3D, name: String, pos: Vector3, height: float, color: Color) -> void:
	_add_box(parent, "%sBase" % name, pos + Vector3(0, -height * 0.5 + 0.16, 0), Vector3(0.75, 0.32, 0.75), _make_material(color.darkened(0.15), 0.55))
	_add_box(parent, "%sShaft" % name, pos, Vector3(0.42, height, 0.42), _make_material(color, 0.35, color.lightened(0.15), 0.18))
	_add_box(parent, "%sCap" % name, pos + Vector3(0, height * 0.5 - 0.12, 0), Vector3(0.9, 0.24, 0.9), _make_material(color.lightened(0.08), 0.28))

func _add_crystal_pedestal(parent: Node3D, name: String, pos: Vector3, radius: float, pedestal_color: Color, crystal_color: Color) -> void:
	_add_disc(parent, "%sBase" % name, pos, radius, 0.24, _make_material(pedestal_color, 0.24, pedestal_color.lightened(0.08), 0.08))
	_add_disc(parent, "%sTop" % name, pos + Vector3(0, 0.18, 0), radius * 0.78, 0.08, _make_material(pedestal_color.lightened(0.06), 0.18))
	_add_crystal(parent, "%sCrystal" % name, pos + Vector3(0, 0.62, 0), Vector3(0.34, 0.82, 0.34), crystal_color)

func _add_floor_inlay(parent: Node3D, name: String, pos: Vector3, size: Vector3, base_color: Color, accent_color: Color) -> void:
	_add_box(parent, "%sPlate" % name, pos, size, _make_material(base_color, 0.14))
	_add_edge_trim(parent, "%sTrim" % name, pos + Vector3(0, size.y * 0.5, 0), size + Vector3(0.04, 0.0, 0.04), accent_color, 0.22)

func _add_rail_pair(parent: Node3D, name: String, center: Vector3, width: float, depth: float, rail_color: Color, glow_color: Color) -> void:
	for side: int in [-1, 1]:
		var x := side * width * 0.5
		_add_box(parent, "%sPostA_%d" % [name, side], center + Vector3(x, 0.0, depth * 0.5), Vector3(0.12, 0.82, 0.12), _make_material(rail_color, 0.3))
		_add_box(parent, "%sPostB_%d" % [name, side], center + Vector3(x, 0.0, -depth * 0.5), Vector3(0.12, 0.82, 0.12), _make_material(rail_color, 0.3))
		_add_box(parent, "%sBar_%d" % [name, side], center + Vector3(x, 0.3, 0), Vector3(0.08, 0.08, depth), _make_material(rail_color.lightened(0.08), 0.22, glow_color, 0.14))

func _add_sign_totem(parent: Node3D, name: String, pos: Vector3, size: Vector2, frame_color: Color, glow_color: Color) -> void:
	_add_box(parent, "%sPole" % name, pos + Vector3(0, -0.45, 0), Vector3(0.18, 0.9, 0.18), _make_material(frame_color.darkened(0.2), 0.54))
	_add_box(parent, "%sPanel" % name, pos + Vector3(0, 0.45, 0), Vector3(size.x, size.y, 0.14), _make_material(frame_color, 0.18, glow_color, 0.34))
	_add_box(parent, "%sInset" % name, pos + Vector3(0, 0.45, 0.09), Vector3(size.x * 0.72, size.y * 0.68, 0.04), _make_material(glow_color, 0.08, glow_color, 0.42))

func _add_shelf_stack(parent: Node3D, name: String, pos: Vector3, size: Vector3, levels: int, body_color: Color, accent_color: Color) -> void:
	_add_box(parent, "%sBack" % name, pos, Vector3(size.x, size.y, 0.12), _make_material(body_color.darkened(0.12), 0.62))
	_add_box(parent, "%sSideL" % name, pos + Vector3(-size.x * 0.46, 0, 0), Vector3(0.12, size.y, size.z), _make_material(body_color, 0.44))
	_add_box(parent, "%sSideR" % name, pos + Vector3(size.x * 0.46, 0, 0), Vector3(0.12, size.y, size.z), _make_material(body_color, 0.44))
	for level: int in range(levels):
		var y: float = -size.y * 0.36 + float(level) * (size.y * 0.72 / float(max(1, levels - 1)))
		_add_box(parent, "%sShelf%d" % [name, level], pos + Vector3(0, y, 0), Vector3(size.x * 0.88, 0.08, size.z), _make_material(body_color.lightened(0.06), 0.34))
		if level < levels - 1:
			_add_bottle_cluster(parent, "%sProps%d" % [name, level], pos + Vector3(-size.x * 0.24, y + 0.11, 0.0), 3, accent_color, accent_color.lightened(0.12))

func _add_glow_shelf(parent: Node3D, name: String, pos: Vector3, size: Vector3, glow_color: Color, emission_energy: float) -> void:
	_add_box(parent, "%sBoard" % name, pos, size, _make_material(glow_color.lightened(0.06), 0.2, glow_color, emission_energy))
	_add_edge_trim(parent, "%sTrim" % name, pos + Vector3(0, size.y * 0.5, 0), size + Vector3(0.04, 0.0, 0.04), glow_color, emission_energy * 0.8)

func _add_soft_partition(parent: Node3D, name: String, pos: Vector3, size: Vector2, frame_color: Color, panel_color: Color, yaw: float) -> void:
	var partition := Node3D.new()
	partition.name = name
	partition.position = pos
	partition.rotation_degrees = Vector3(0, yaw, 0)
	parent.add_child(partition)
	_add_capsule(partition, "FrameLeft", Vector3(-size.x * 0.42, 0.0, 0), 0.06, size.y, _make_material(frame_color, 0.24), Vector3(0, 0, 0))
	_add_capsule(partition, "FrameRight", Vector3(size.x * 0.42, 0.0, 0), 0.06, size.y, _make_material(frame_color, 0.24), Vector3(0, 0, 0))
	_add_capsule(partition, "FrameTop", Vector3(0, size.y * 0.42, 0), 0.06, size.x * 0.78, _make_material(frame_color.lightened(0.06), 0.2), Vector3(0, 0, 90))
	_add_box(partition, "Panel", Vector3(0, 0, 0), Vector3(size.x * 0.72, size.y * 0.78, 0.04), _make_material(panel_color, 0.08, panel_color, 0.18))

func _set_scene_mood(root: Node3D, sun_energy: float, warm_fill_energy: float, bounce_fill_energy: float, ambient_energy: float) -> void:
	var sun := root.get_node_or_null("SunLight") as DirectionalLight3D
	if sun != null:
		sun.light_energy = sun_energy
	var warm_fill := root.get_node_or_null("WarmFillLight") as OmniLight3D
	if warm_fill != null:
		warm_fill.light_energy = warm_fill_energy
	var bounce_fill := root.get_node_or_null("BounceFillLight") as OmniLight3D
	if bounce_fill != null:
		bounce_fill.light_energy = bounce_fill_energy
	var environment_node := root.get_node_or_null("WorldEnvironment") as WorldEnvironment
	if environment_node != null and environment_node.environment != null:
		environment_node.environment.ambient_light_energy = ambient_energy

func _set_camera_pose(root: Node3D, pos: Vector3, rotation_deg: Vector3, fov: float) -> void:
	var camera := root.get_node_or_null("Camera3D") as Camera3D
	if camera != null:
		camera.position = pos
		camera.rotation_degrees = rotation_deg
		camera.fov = fov

func _add_stairs(parent: Node3D, prefix: String, start_pos: Vector3, count: int, step_size: Vector3, delta: Vector3, material: Material) -> void:
	for index: int in range(count):
		_add_box(parent, "%s_%d" % [prefix, index], start_pos + delta * index, step_size, material)

func _add_arch(parent: Node3D, pos: Vector3, frame_size: Vector3, opening_size: Vector3, material: Material) -> void:
	_add_box(parent, "ArchLeft", pos + Vector3(-frame_size.x * 0.36, 0, 0), Vector3(frame_size.x * 0.22, frame_size.y, frame_size.z), material)
	_add_box(parent, "ArchRight", pos + Vector3(frame_size.x * 0.36, 0, 0), Vector3(frame_size.x * 0.22, frame_size.y, frame_size.z), material)
	_add_box(parent, "ArchTop", pos + Vector3(0, frame_size.y * 0.42, 0), Vector3(frame_size.x, frame_size.y * 0.16, frame_size.z), material)
	_add_box(parent, "PortalOpening", pos + Vector3(0, opening_size.y * 0.1, -0.02), opening_size, _make_material(Color(0.92, 0.82, 1.0, 0.36), 0.02, Color(0.68, 0.95, 1.0, 1.0), 0.95))

func _add_crystal(parent: Node3D, name: String, pos: Vector3, scale_vec: Vector3, color: Color) -> void:
	var mesh := PrismMesh.new()
	mesh.left_to_right = 0.55
	mesh.size = Vector3.ONE
	mesh.material = _make_material(color, 0.08, color.lightened(0.1), 0.85)
	var node := MeshInstance3D.new()
	node.name = name
	node.position = pos
	node.scale = scale_vec
	node.mesh = mesh
	parent.add_child(node)

func _add_tree(parent: Node3D, name: String, pos: Vector3, crown_scale: float, crown_color: Color) -> void:
	_add_box(parent, "%sTrunk" % name, pos + Vector3(0, 0.75, 0), Vector3(0.38, 1.5, 0.38), _make_material(Color(0.42, 0.26, 0.18, 1.0), 0.92))
	var mesh := SphereMesh.new()
	mesh.radius = crown_scale * 0.55
	mesh.height = crown_scale * 1.1
	mesh.material = _make_material(crown_color, 0.78, crown_color.lightened(0.08), 0.12)
	var crown := MeshInstance3D.new()
	crown.name = "%sCrown" % name
	crown.position = pos + Vector3(0, 1.85, 0)
	crown.mesh = mesh
	parent.add_child(crown)

func _add_cloud_rocks(parent: Node3D, positions: Array[Vector3], color: Color) -> void:
	for index: int in range(positions.size()):
		var mesh := SphereMesh.new()
		mesh.radius = 0.55 + float(index % 2) * 0.18
		mesh.height = 1.15 + float(index % 2) * 0.25
		mesh.material = _make_material(color, 0.96)
		var node := MeshInstance3D.new()
		node.name = "CloudRock_%d" % index
		node.position = positions[index]
		node.mesh = mesh
		parent.add_child(node)

func _add_floating_island(parent: Node3D, pos: Vector3, size: Vector3, material: Material) -> void:
	_add_box(parent, "IslandTop", pos + Vector3(0, 1.8, 0), Vector3(size.x, 0.55, size.z), material)
	_add_box(parent, "IslandBodyA", pos + Vector3(0, 0.8, 0), Vector3(size.x * 0.8, 1.6, size.z * 0.8), material)
	_add_box(parent, "IslandBodyB", pos + Vector3(0, -0.5, 0), Vector3(size.x * 0.42, 1.4, size.z * 0.42), material)

func _add_tier(parent: Node3D, name: String, pos: Vector3, size: Vector3, color: Color, emission_energy: float) -> void:
	_add_box(parent, name, pos, size, _make_material(color, 0.22, color.lightened(0.14), emission_energy))

func _add_stool_ring(parent: Node3D, count: int, radius: float, seat_height: float, color: Color) -> void:
	var material := _make_material(color, 0.56)
	for index: int in range(count):
		var angle := TAU * float(index) / float(count)
		var pos := Vector3(cos(angle) * radius, seat_height, sin(angle) * radius + 0.2)
		_add_box(parent, "Stool_%d" % index, pos, Vector3(0.45, 0.18, 0.45), material)

func _add_fence_ring(parent: Node3D, center: Vector3, area_size: Vector3, color: Color) -> void:
	var material := _make_material(color, 0.72)
	_add_box(parent, "FenceNorth", center + Vector3(0, 0, -area_size.z * 0.5), Vector3(area_size.x, 0.24, 0.18), material)
	_add_box(parent, "FenceSouth", center + Vector3(0, 0, area_size.z * 0.5), Vector3(area_size.x, 0.24, 0.18), material)
	_add_box(parent, "FenceWest", center + Vector3(-area_size.x * 0.5, 0, 0), Vector3(0.18, 0.24, area_size.z), material)
	_add_box(parent, "FenceEast", center + Vector3(area_size.x * 0.5, 0, 0), Vector3(0.18, 0.24, area_size.z), material)

func _save_scene(root: Node, path: String) -> void:
	_assign_owner_recursive(root, root)
	var packed := PackedScene.new()
	var pack_result := packed.pack(root)
	if pack_result != OK:
		push_error("Failed to pack scene %s: %s" % [path, pack_result])
		return
	var save_result := ResourceSaver.save(packed, path)
	if save_result != OK:
		push_error("Failed to save scene %s: %s" % [path, save_result])

func _assign_owner_recursive(node: Node, owner: Node) -> void:
	for child: Node in node.get_children():
		child.owner = owner
		_assign_owner_recursive(child, owner)

func _ensure_dir(res_path: String) -> void:
	var abs_path := ProjectSettings.globalize_path(res_path)
	DirAccess.make_dir_recursive_absolute(abs_path)
