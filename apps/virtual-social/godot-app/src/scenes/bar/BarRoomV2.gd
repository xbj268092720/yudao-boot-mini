@tool
extends "res://src/scenes/SceneSpecV2Base.gd"

const ROUTE: String = "bar_room"
const TEX_WOOD_DIFF := "res://assets/third_party/polyhaven/wood_floor/wood_floor_diff_4k.jpg"
const TEX_WOOD_NORM := "res://assets/third_party/polyhaven/wood_floor/wood_floor_nor_gl_4k.jpg"
const TEX_WOOD_ROUGH := "res://assets/third_party/polyhaven/wood_floor/wood_floor_rough_4k.jpg"
const TEX_METAL_DIFF := "res://assets/third_party/polyhaven/metal_plate/metal_plate_diff_4k.jpg"
const TEX_METAL_NORM := "res://assets/third_party/polyhaven/metal_plate/metal_plate_nor_gl_4k.jpg"
const TEX_METAL_ROUGH := "res://assets/third_party/polyhaven/metal_plate/metal_plate_rough_4k.jpg"
const TEX_MARBLE_DIFF := "res://assets/third_party/polyhaven/marble_01/marble_01_diff_1k.jpg"
const TEX_MARBLE_NORM := "res://assets/third_party/polyhaven/marble_01/marble_01_nor_gl_1k.jpg"
const TEX_MARBLE_ROUGH := "res://assets/third_party/polyhaven/marble_01/marble_01_rough_1k.jpg"
const TEX_LEATHER_DIFF := "res://assets/third_party/polyhaven/leather_white/leather_white_diff_1k.jpg"
const TEX_LEATHER_NORM := "res://assets/third_party/polyhaven/leather_white/leather_white_nor_gl_1k.jpg"
const TEX_LEATHER_ROUGH := "res://assets/third_party/polyhaven/leather_white/leather_white_rough_1k.jpg"
const TEX_VELVET_DIFF := "res://assets/third_party/polyhaven/velour_velvet/velour_velvet_diff_1k.jpg"
const TEX_VELVET_NORM := "res://assets/third_party/polyhaven/velour_velvet/velour_velvet_nor_gl_1k.jpg"
const TEX_VELVET_ROUGH := "res://assets/third_party/polyhaven/velour_velvet/velour_velvet_rough_1k.jpg"
const HDR_WARM_BAR := "res://assets/third_party/polyhaven/warm_bar/warm_bar_1k.hdr"
const MODEL_CHANDELIER := "res://assets/third_party/polyhaven/Chandelier_03/Chandelier_03_1k.gltf"

func get_route() -> String:
	return ROUTE

func _ready() -> void:
	super._ready()
	_build_luxury_pass()
	_reshape_existing_core()
	_apply_scene_atmosphere()
	_apply_material_overrides()
	apply_v2_spec()
	_apply_scene_camera()

func get_camera_frame() -> Dictionary:
	return {
		"position": Vector3(0.0, 8.4, 15.8),
		"look_at": Vector3(0.0, 2.2, -2.6),
		"fov": 50.0
	}

func get_material_overrides() -> Array[Dictionary]:
	return [
		{
			"material_key": "bar_wood_floor",
			"match": {"prefixes": ["Floor", "LoungeRug", "BarRunner"]},
			"material": {
				"albedo": TEX_WOOD_DIFF,
				"normal": TEX_WOOD_NORM,
				"roughness_texture": TEX_WOOD_ROUGH,
				"roughness": 0.58,
				"metallic": 0.04,
				"uv1_scale": Vector3(3.2, 3.2, 3.2),
				"albedo_color": Color(0.72, 0.64, 0.56, 1.0)
			}
		},
		{
			"material_key": "bar_lux_leather",
			"match": {"prefixes": ["SofaLeft", "SofaRight", "Stool_", "BarPoufs"]},
			"material": {
				"albedo": TEX_VELVET_DIFF,
				"normal": TEX_VELVET_NORM,
				"roughness_texture": TEX_VELVET_ROUGH,
				"roughness": 0.48,
				"metallic": 0.02,
				"uv1_scale": Vector3(1.4, 1.4, 1.4),
				"albedo_color": Color(0.58, 0.36, 0.3, 1.0)
			}
		},
		{
			"material_key": "bar_metal_plate",
			"match": {"prefixes": ["BarCounter", "InnerCore", "BottleShelf", "BackBarGlowShelf", "CenterTable", "Pendant", "BarSconce"]},
			"material": {
				"albedo": TEX_METAL_DIFF,
				"normal": TEX_METAL_NORM,
				"roughness_texture": TEX_METAL_ROUGH,
				"roughness": 0.3,
				"metallic": 0.82,
				"metallic_specular": 0.86,
				"uv1_scale": Vector3(1.8, 1.8, 1.8),
				"albedo_color": Color(0.82, 0.66, 0.52, 1.0),
				"emission": Color(0.18, 0.08, 0.04, 1.0),
				"emission_energy": 0.18
			}
		}
	]

func get_scene_spec() -> Dictionary:
	return {
		"required_groups": [
			"MainBarCounter",
			"HighStools",
			"BoothSeating",
			"BackBarShelves",
			"PerformanceCorner",
			"DrinkDisplay",
			"AmbientPlants",
			"EntrySide"
		],
		"group_rules": {
			"MainBarCounter": {"prefixes": ["BarCounter", "InnerCore", "BarRunner"]},
			"HighStools": {"prefixes": ["Stool_"]},
			"BoothSeating": {"prefixes": ["SofaLeft", "SofaRight", "CenterTable", "LoungeRug", "BarPoufs", "TableCups"]},
			"BackBarShelves": {"prefixes": ["BottleShelf", "BackBarBottles", "BarShelfCenter", "BackBarGlowShelf"]},
			"PerformanceCorner": {"prefixes": ["BarCornerScreen", "NeonBoard", "BarPoster"]},
			"DrinkDisplay": {"prefixes": ["CounterCups", "TableCups", "BackBarBottles"]},
			"AmbientPlants": {"prefixes": ["BarPlant"]},
			"EntrySide": {"prefixes": ["Floor", "BackWall", "LeftWall", "RightWall", "BarSconce", "Pendant"]}
		},
		"required_checks": [
			{"label": "main bar counter", "prefixes": ["BarCounterOuter", "BarCounterTop"]},
			{"label": "high stools", "prefixes": ["Stool_"]},
			{"label": "booth sofas", "prefixes": ["SofaLeft", "SofaRight"]},
			{"label": "back bar shelves", "prefixes": ["BottleShelf", "BarShelfCenter"]},
			{"label": "drink display", "prefixes": ["CounterCups", "BackBarBottles"]}
		]
	}

func _build_luxury_pass() -> void:
	if has_node("LuxuryPass"):
		return

	var root := Node3D.new()
	root.name = "LuxuryPass"
	add_child(root)

	var wood := _get_or_build_material("bar_wood_floor", {
		"albedo": TEX_WOOD_DIFF,
		"normal": TEX_WOOD_NORM,
		"roughness_texture": TEX_WOOD_ROUGH,
		"roughness": 0.52,
		"metallic": 0.03,
		"uv1_scale": Vector3(2.4, 2.4, 2.4),
		"albedo_color": Color(0.7, 0.58, 0.46, 1.0)
	})
	var leather := _get_or_build_material("bar_lux_leather", {
		"albedo": TEX_VELVET_DIFF,
		"normal": TEX_VELVET_NORM,
		"roughness_texture": TEX_VELVET_ROUGH,
		"roughness": 0.44,
		"metallic": 0.02,
		"uv1_scale": Vector3(1.1, 1.1, 1.1),
		"albedo_color": Color(0.74, 0.5, 0.44, 1.0)
	})
	var metal := _get_or_build_material("bar_metal_plate", {
		"albedo": TEX_METAL_DIFF,
		"normal": TEX_METAL_NORM,
		"roughness_texture": TEX_METAL_ROUGH,
		"roughness": 0.24,
		"metallic": 0.88,
		"metallic_specular": 0.9,
		"uv1_scale": Vector3(1.3, 1.3, 1.3),
		"albedo_color": Color(0.84, 0.68, 0.5, 1.0),
		"emission": Color(0.16, 0.08, 0.04, 1.0),
		"emission_energy": 0.16
	})
	var marble := _get_or_build_material("bar_marble_trim", {
		"albedo": TEX_MARBLE_DIFF,
		"normal": TEX_MARBLE_NORM,
		"roughness_texture": TEX_MARBLE_ROUGH,
		"roughness": 0.28,
		"metallic": 0.08,
		"uv1_scale": Vector3(1.4, 1.4, 1.4),
		"albedo_color": Color(0.86, 0.82, 0.76, 1.0)
	})
	var amber_glow := _make_unshaded_material(Color(1.0, 0.72, 0.42, 0.84), Color(1.0, 0.72, 0.42, 1.0), 1.2, true)
	var pink_glow := _make_unshaded_material(Color(0.78, 0.3, 0.48, 0.54), Color(0.92, 0.46, 0.62, 1.0), 0.9, true)
	var cyan_glow := _make_unshaded_material(Color(0.38, 0.82, 1.0, 0.82), Color(0.38, 0.82, 1.0, 1.0), 1.4, true)
	var warm_panel := _make_unshaded_material(Color(0.9, 0.56, 0.34, 0.48), Color(1.0, 0.74, 0.44, 1.0), 0.75, true)

	_add_box(root, "BackBarFeatureWall", Vector3(12.8, 4.2, 0.3), Vector3(0, 2.5, -6.22), metal, ["BackBarShelves"])
	_add_box(root, "BackBarGlowPanel", Vector3(7.6, 2.2, 0.08), Vector3(0, 2.55, -6.03), warm_panel, ["BackBarShelves"])
	_add_box(root, "BackBarCenterArch", Vector3(3.8, 2.9, 0.18), Vector3(0, 2.2, -5.9), marble, ["BackBarShelves"])
	_add_box(root, "BackBarHeader", Vector3(9.4, 0.24, 0.26), Vector3(0, 4.25, -6.02), amber_glow, ["BackBarShelves"])
	_add_box(root, "BackBarUpperWall", Vector3(12.2, 3.2, 0.18), Vector3(0, 5.6, -6.34), wood, ["BackBarShelves"])
	_add_box(root, "BackBarUpperGlow", Vector3(7.2, 0.72, 0.06), Vector3(0, 6.02, -6.16), warm_panel, ["BackBarShelves"])
	_add_box(root, "BackBarCornice", Vector3(9.4, 0.16, 0.22), Vector3(0, 7.2, -6.16), amber_glow, ["BackBarShelves"])
	_add_box(root, "RearBarCounterBase", Vector3(8.6, 1.12, 1.7), Vector3(0, 0.8, -3.5), metal, ["MainBarCounter"])
	_add_box(root, "RearBarCounterTop", Vector3(8.9, 0.14, 1.95), Vector3(0, 1.42, -3.5), marble, ["MainBarCounter"])
	_add_box(root, "RearBarFootRail", Vector3(7.6, 0.08, 0.18), Vector3(0, 0.28, -2.54), amber_glow, ["MainBarCounter"])
	_add_box(root, "RearBarSideLeft", Vector3(0.18, 1.12, 1.5), Vector3(-4.28, 0.8, -3.55), metal, ["MainBarCounter"])
	_add_box(root, "RearBarSideRight", Vector3(0.18, 1.12, 1.5), Vector3(4.28, 0.8, -3.55), metal, ["MainBarCounter"])
	_add_box(root, "RearBarFrontGlow", Vector3(6.8, 0.08, 0.14), Vector3(0, 0.95, -2.67), cyan_glow, ["MainBarCounter"])

	for shelf_y: float in [1.25, 1.85, 2.45, 3.05]:
		_add_box(root, "LuxuryShelf_%s" % str(shelf_y), Vector3(5.8, 0.08, 0.42), Vector3(0, shelf_y, -5.92), metal, ["BackBarShelves"])

	for shelf_x: float in [-2.2, -1.1, 0.0, 1.1, 2.2]:
		for bottle_index: int in range(3):
			var bottle_height := 0.42 + bottle_index * 0.08
			var bottle_y := 1.48 + bottle_index * 0.6
			_add_cylinder(root, "BackBarBottle_%s_%d" % [str(shelf_x), bottle_index], 0.1, 0.1, bottle_height, Vector3(shelf_x, bottle_y, -5.82), amber_glow if bottle_index == 1 else cyan_glow, ["DrinkDisplay", "BackBarShelves"])

	for column_pos: Vector3 in [
		Vector3(-5.9, 2.2, -5.92),
		Vector3(-2.95, 2.2, -5.92),
		Vector3(2.95, 2.2, -5.92),
		Vector3(5.9, 2.2, -5.92)
	]:
		_add_box(root, "ShelfColumn_%s" % str(column_pos), Vector3(0.2, 3.4, 0.34), column_pos, metal, ["BackBarShelves"])

	for wing_pos: Vector3 in [Vector3(-5.1, 2.6, -5.76), Vector3(5.1, 2.6, -5.76)]:
		_add_box(root, "BackBarMarbleWing_%s" % str(wing_pos), Vector3(1.05, 3.6, 0.28), wing_pos, marble, ["BackBarShelves"])
		_add_box(root, "BackBarWingGlow_%s" % str(wing_pos), Vector3(0.62, 2.2, 0.08), wing_pos + Vector3(0, 0, 0.14), warm_panel, ["BackBarShelves"])

	var vip_left := Node3D.new()
	vip_left.name = "LuxuryBoothLeft"
	vip_left.position = Vector3(-4.6, 0.0, 4.8)
	vip_left.rotation_degrees.y = 16.0
	vip_left.add_to_group("BoothSeating", true)
	root.add_child(vip_left)
	_build_booth(vip_left, leather, wood, metal)

	var vip_right := Node3D.new()
	vip_right.name = "LuxuryBoothRight"
	vip_right.position = Vector3(4.6, 0.0, 4.8)
	vip_right.rotation_degrees.y = -16.0
	vip_right.add_to_group("BoothSeating", true)
	root.add_child(vip_right)
	_build_booth(vip_right, leather, wood, metal)

	_add_box(root, "DjBackdrop", Vector3(2.8, 3.6, 0.22), Vector3(-5.9, 2.2, 4.9), pink_glow, ["PerformanceCorner"])
	_add_box(root, "DjConsole", Vector3(1.8, 1.0, 0.9), Vector3(-5.2, 0.78, 5.2), metal, ["PerformanceCorner"])
	_add_box(root, "StageEdgeGlow", Vector3(2.8, 0.08, 0.22), Vector3(-5.6, 0.18, 5.55), amber_glow, ["PerformanceCorner"])
	_add_box(root, "DjSideLight", Vector3(0.12, 2.9, 1.2), Vector3(-6.35, 1.8, 4.9), cyan_glow, ["PerformanceCorner"])

	_add_box(root, "CounterFrontGlow", Vector3(6.4, 0.12, 0.18), Vector3(0, 1.18, -1.08), amber_glow, ["MainBarCounter"])
	_add_box(root, "CounterTopGlow", Vector3(5.2, 0.05, 1.8), Vector3(0, 1.84, -2.2), warm_panel, ["MainBarCounter"])
	_add_box(root, "CounterBackGlow", Vector3(4.2, 0.04, 1.2), Vector3(0, 1.9, -3.25), warm_panel, ["MainBarCounter"])
	_add_box(root, "CeilingSoffit", Vector3(12.4, 0.16, 2.6), Vector3(0, 5.8, -2.7), metal, ["EntrySide", "BackBarShelves"])
	_add_box(root, "CeilingSoffitGlow", Vector3(9.8, 0.03, 1.6), Vector3(0, 5.72, -2.7), warm_panel, ["BackBarShelves"])

	for stool_pos: Vector3 in [
		Vector3(-2.4, 0.42, 0.2),
		Vector3(-1.2, 0.42, 0.45),
		Vector3(0.0, 0.42, 0.5),
		Vector3(1.2, 0.42, 0.45),
		Vector3(2.4, 0.42, 0.2)
	]:
		_add_cylinder(root, "LuxuryStool_%s" % str(stool_pos), 0.42, 0.42, 0.14, stool_pos, leather, ["HighStools"])

	_add_box(root, "EntryCarpet", Vector3(8.6, 0.04, 2.4), Vector3(0, 0.05, 6.3), wood, ["EntrySide"])
	_add_box(root, "EntryCarpetGlow", Vector3(8.4, 0.03, 2.2), Vector3(0, 0.08, 6.3), pink_glow, ["EntrySide"])
	_add_box(root, "BoothDividerLeft", Vector3(0.18, 2.2, 1.8), Vector3(-2.4, 1.15, 5.2), metal, ["BoothSeating"])
	_add_box(root, "BoothDividerRight", Vector3(0.18, 2.2, 1.8), Vector3(2.4, 1.15, 5.2), metal, ["BoothSeating"])
	_add_box(root, "FrontBanquetteLeft", Vector3(2.4, 0.46, 1.0), Vector3(-3.6, 0.34, 6.55), leather, ["BoothSeating", "EntrySide"])
	_add_box(root, "FrontBanquetteRight", Vector3(2.4, 0.46, 1.0), Vector3(3.6, 0.34, 6.55), leather, ["BoothSeating", "EntrySide"])
	_add_box(root, "FrontBanquetteBackLeft", Vector3(2.4, 0.84, 0.18), Vector3(-3.6, 0.74, 6.12), leather, ["BoothSeating", "EntrySide"])
	_add_box(root, "FrontBanquetteBackRight", Vector3(2.4, 0.84, 0.18), Vector3(3.6, 0.74, 6.12), leather, ["BoothSeating", "EntrySide"])
	_add_cylinder(root, "FrontCocktailLeft", 0.34, 0.34, 0.08, Vector3(-2.4, 0.48, 5.85), metal, ["DrinkDisplay", "BoothSeating"])
	_add_cylinder(root, "FrontCocktailRight", 0.34, 0.34, 0.08, Vector3(2.4, 0.48, 5.85), metal, ["DrinkDisplay", "BoothSeating"])
	_add_box(root, "CenterLoungeDeck", Vector3(5.2, 0.08, 2.2), Vector3(0, 0.14, 3.2), wood, ["BoothSeating"])
	_add_box(root, "CenterLoungeGlow", Vector3(4.8, 0.03, 1.9), Vector3(0, 0.18, 3.2), warm_panel, ["BoothSeating"])
	_add_cylinder(root, "CenterLoungeTableTop", 0.92, 0.92, 0.08, Vector3(0, 0.52, 3.35), metal, ["BoothSeating", "DrinkDisplay"])
	_add_cylinder(root, "CenterLoungeTableLeg", 0.1, 0.1, 0.52, Vector3(0, 0.28, 3.35), metal, ["BoothSeating"])
	_add_box(root, "CenterLoungeBenchNorth", Vector3(2.8, 0.44, 0.86), Vector3(0, 0.34, 2.1), leather, ["BoothSeating"])
	_add_box(root, "CenterLoungeBenchSouth", Vector3(2.8, 0.44, 0.86), Vector3(0, 0.34, 4.55), leather, ["BoothSeating"])
	_add_box(root, "CenterLoungeBackNorth", Vector3(2.8, 0.82, 0.18), Vector3(0, 0.72, 1.74), leather, ["BoothSeating"])
	_add_box(root, "CenterLoungeBackSouth", Vector3(2.8, 0.82, 0.18), Vector3(0, 0.72, 4.92), leather, ["BoothSeating"])
	_add_box(root, "FrontFrameLeft", Vector3(0.18, 2.4, 0.18), Vector3(-4.25, 1.25, 6.8), metal, ["EntrySide"])
	_add_box(root, "FrontFrameRight", Vector3(0.18, 2.4, 0.18), Vector3(4.25, 1.25, 6.8), metal, ["EntrySide"])
	_add_box(root, "FrontFrameLintel", Vector3(8.1, 0.12, 0.18), Vector3(0, 2.4, 6.8), amber_glow, ["EntrySide"])
	_add_box(root, "BottleDisplayLeft", Vector3(0.8, 2.6, 0.32), Vector3(-6.45, 1.6, -1.6), marble, ["DrinkDisplay", "AmbientPlants"])
	_add_box(root, "BottleDisplayRight", Vector3(0.8, 2.6, 0.32), Vector3(6.45, 1.6, -1.6), marble, ["DrinkDisplay", "AmbientPlants"])
	_add_box(root, "BottleDisplayTopLeft", Vector3(0.96, 0.12, 0.42), Vector3(-6.45, 2.92, -1.6), amber_glow, ["DrinkDisplay"])
	_add_box(root, "BottleDisplayTopRight", Vector3(0.96, 0.12, 0.42), Vector3(6.45, 2.92, -1.6), amber_glow, ["DrinkDisplay"])

	for planter_spec: Dictionary in [
		{"name": "BarPlantLeft", "pos": Vector3(-6.3, 0.72, 6.1)},
		{"name": "BarPlantRight", "pos": Vector3(6.3, 0.72, 6.1)}
	]:
		_add_box(root, "%sPot" % planter_spec["name"], Vector3(0.82, 0.72, 0.82), planter_spec["pos"], marble, ["AmbientPlants", "EntrySide"])
		_add_sphere(root, "%sCrown" % planter_spec["name"], 0.7, planter_spec["pos"] + Vector3(0, 1.0, 0), leather, ["AmbientPlants"])

	_add_omni(root, "BackBarAura", Vector3(0, 3.2, -4.6), Color(1.0, 0.74, 0.46, 1.0), 1.0, 9.0, ["BackBarShelves"])
	_add_omni(root, "BoothAuraLeft", Vector3(-4.0, 1.8, 4.8), Color(0.98, 0.48, 0.72, 1.0), 0.8, 5.2, ["BoothSeating"])
	_add_omni(root, "BoothAuraRight", Vector3(4.0, 1.8, 4.8), Color(0.98, 0.48, 0.72, 1.0), 0.8, 5.2, ["BoothSeating"])
	_add_omni(root, "DjAura", Vector3(-5.4, 2.5, 4.8), Color(0.42, 0.8, 1.0, 1.0), 0.9, 5.5, ["PerformanceCorner"])
	_add_omni(root, "FrontLoungeAura", Vector3(0, 1.8, 6.0), Color(1.0, 0.6, 0.76, 1.0), 0.65, 5.5, ["EntrySide", "BoothSeating"])

func _reshape_existing_core() -> void:
	for node_name: String in [
		"CenterTableTop",
		"CenterTableLeg",
		"CenterTableBase",
		"BarCounterOuter",
		"BarCounterTop",
		"BarCounterInner",
		"InnerCore",
		"BarCounterAccent",
		"Stool_0",
		"Stool_1",
		"Stool_2",
		"Stool_3",
		"Stool_4",
		"Stool_5",
		"Stool_6",
		"Stool_7",
		"Stool_8",
		"Stool_9",
		"TableCupsCup0",
		"TableCupsDrink0",
		"TableCupsCup1",
		"TableCupsDrink1",
		"TableCupsCup2",
		"TableCupsDrink2",
		"LuxuryPass/BackBarUpperGlow"
	]:
		var node := get_node_or_null(node_name) as Node3D
		if node != null:
			node.visible = false

	for node_name: String in [
		"LuxuryPass/BackBarGlowPanel",
		"LuxuryPass/CounterTopGlow",
		"LuxuryPass/CounterBackGlow",
		"LuxuryPass/EntryCarpetGlow"
	]:
		var luxury_node := get_node_or_null(node_name) as Node3D
		if luxury_node != null:
			luxury_node.visible = false

func _apply_scene_atmosphere() -> void:
	var world_environment := get_node_or_null("WorldEnvironment") as WorldEnvironment
	if world_environment == null:
		return

	if world_environment.environment == null:
		world_environment.environment = Environment.new()

	var environment := world_environment.environment
	var hdr_texture := load(HDR_WARM_BAR) as Texture2D
	if hdr_texture != null:
		var sky := Sky.new()
		var sky_material := PanoramaSkyMaterial.new()
		sky_material.panorama = hdr_texture
		sky.sky_material = sky_material
		environment.background_mode = Environment.BG_SKY
		environment.sky = sky
		environment.ambient_light_source = Environment.AMBIENT_SOURCE_SKY
		environment.tonemap_exposure = 0.95
		environment.glow_enabled = true
		environment.glow_intensity = 0.08

	if has_node("ThirdPartyChandeliers"):
		return

	var chandeliers := Node3D.new()
	chandeliers.name = "ThirdPartyChandeliers"
	add_child(chandeliers)

	for spec: Dictionary in [
		{"name": "BarChandelierMain", "pos": Vector3(0.0, 4.6, 1.8), "scale": Vector3(1.3, 1.3, 1.3)},
		{"name": "BarChandelierRear", "pos": Vector3(0.0, 4.9, -3.2), "scale": Vector3(1.0, 1.0, 1.0)}
	]:
		var packed := load(MODEL_CHANDELIER) as PackedScene
		if packed == null:
			continue
		var instance := packed.instantiate() as Node3D
		if instance == null:
			continue
		instance.name = String(spec["name"])
		instance.position = spec["pos"]
		instance.scale = spec["scale"]
		chandeliers.add_child(instance)

func _build_booth(parent: Node3D, seat_material: Material, table_material: Material, trim_material: Material) -> void:
	_add_box(parent, "BoothSeat", Vector3(3.2, 0.52, 1.3), Vector3(0, 0.36, 0), seat_material, ["BoothSeating"])
	_add_box(parent, "BoothBack", Vector3(3.2, 1.1, 0.24), Vector3(0, 0.92, -0.54), seat_material, ["BoothSeating"])
	_add_box(parent, "BoothBase", Vector3(3.45, 0.12, 1.5), Vector3(0, 0.06, 0), trim_material, ["BoothSeating"])
	_add_cylinder(parent, "BoothTableTop", 0.72, 0.72, 0.1, Vector3(0, 0.58, -1.55), table_material, ["BoothSeating"])
	_add_cylinder(parent, "BoothTableLeg", 0.08, 0.08, 0.62, Vector3(0, 0.28, -1.55), trim_material, ["BoothSeating"])
	_add_cylinder(parent, "BoothTableBase", 0.32, 0.32, 0.08, Vector3(0, 0.04, -1.55), trim_material, ["BoothSeating"])

func _add_box(parent: Node3D, name: String, size: Vector3, pos: Vector3, material: Material, groups: Array[String]) -> MeshInstance3D:
	var mesh := BoxMesh.new()
	mesh.size = size
	var node := MeshInstance3D.new()
	node.name = name
	node.mesh = mesh
	node.material_override = material
	node.position = pos
	for group_name: String in groups:
		node.add_to_group(group_name, true)
	parent.add_child(node)
	return node

func _add_cylinder(parent: Node3D, name: String, top_radius: float, bottom_radius: float, height: float, pos: Vector3, material: Material, groups: Array[String]) -> MeshInstance3D:
	var mesh := CylinderMesh.new()
	mesh.top_radius = top_radius
	mesh.bottom_radius = bottom_radius
	mesh.height = height
	var node := MeshInstance3D.new()
	node.name = name
	node.mesh = mesh
	node.material_override = material
	node.position = pos
	for group_name: String in groups:
		node.add_to_group(group_name, true)
	parent.add_child(node)
	return node

func _add_sphere(parent: Node3D, name: String, radius: float, pos: Vector3, material: Material, groups: Array[String]) -> MeshInstance3D:
	var mesh := SphereMesh.new()
	mesh.radius = radius
	mesh.height = radius * 2.0
	var node := MeshInstance3D.new()
	node.name = name
	node.mesh = mesh
	node.material_override = material
	node.position = pos
	for group_name: String in groups:
		node.add_to_group(group_name, true)
	parent.add_child(node)
	return node

func _add_omni(parent: Node3D, name: String, pos: Vector3, color: Color, energy: float, omni_range: float, groups: Array[String]) -> OmniLight3D:
	var light := OmniLight3D.new()
	light.name = name
	light.position = pos
	light.light_color = color
	light.light_energy = energy
	light.omni_range = omni_range
	for group_name: String in groups:
		light.add_to_group(group_name, true)
	parent.add_child(light)
	return light

func _make_unshaded_material(albedo: Color, emission: Color, emission_energy: float, transparent: bool = false) -> StandardMaterial3D:
	var material := StandardMaterial3D.new()
	material.resource_local_to_scene = true
	material.shading_mode = BaseMaterial3D.SHADING_MODE_UNSHADED
	material.albedo_color = albedo
	material.emission_enabled = true
	material.emission = emission
	material.emission_energy_multiplier = emission_energy
	if transparent:
		material.transparency = BaseMaterial3D.TRANSPARENCY_ALPHA
	return material
