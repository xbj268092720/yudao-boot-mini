@tool
extends "res://src/scenes/SceneSpecV2Base.gd"

const ROUTE: String = "fate_square"
const TEX_MARBLE_DIFF := "res://assets/third_party/polyhaven/marble_01/marble_01_diff_1k.jpg"
const TEX_MARBLE_NORM := "res://assets/third_party/polyhaven/marble_01/marble_01_nor_gl_1k.jpg"
const TEX_MARBLE_ROUGH := "res://assets/third_party/polyhaven/marble_01/marble_01_rough_1k.jpg"
const TEX_METAL_DIFF := "res://assets/third_party/polyhaven/metal_plate/metal_plate_diff_4k.jpg"
const TEX_METAL_NORM := "res://assets/third_party/polyhaven/metal_plate/metal_plate_nor_gl_4k.jpg"
const TEX_METAL_ROUGH := "res://assets/third_party/polyhaven/metal_plate/metal_plate_rough_4k.jpg"
const TEX_VELVET_DIFF := "res://assets/third_party/polyhaven/velour_velvet/velour_velvet_diff_1k.jpg"
const TEX_VELVET_NORM := "res://assets/third_party/polyhaven/velour_velvet/velour_velvet_nor_gl_1k.jpg"
const TEX_VELVET_ROUGH := "res://assets/third_party/polyhaven/velour_velvet/velour_velvet_rough_1k.jpg"
const HDR_WARM_BAR := "res://assets/third_party/polyhaven/warm_bar/warm_bar_1k.hdr"
const MODEL_CHANDELIER := "res://assets/third_party/polyhaven/Chandelier_03/Chandelier_03_1k.gltf"
const MODEL_DISPLAY_SHELVES := "res://assets/third_party/polyhaven/wooden_display_shelves_01/wooden_display_shelves_01_1k.gltf"

func get_route() -> String:
	return ROUTE

func _ready() -> void:
	super._ready()
	_build_luxury_pass()
	_reshape_existing_core()
	_apply_scene_atmosphere()
	_apply_third_party_props()
	_apply_material_overrides()
	apply_v2_spec()
	_apply_scene_camera()

func get_camera_frame() -> Dictionary:
	return {
		"position": Vector3(0.0, 10.4, 15.8),
		"focus_node": "CenterStage",
		"look_at": Vector3(0.0, 1.0, 2.2),
		"fov": 54.0
	}

func get_material_overrides() -> Array[Dictionary]:
	return [
		{
			"material_key": "fate_marble",
			"match": {
				"prefixes": ["Platform", "MainWalkway", "CenterStage", "PhotoBooth", "BoothTable", "PhotoWall", "BackdropWall", "DessertDeck", "DessertStand"]
			},
			"material": {
				"albedo": TEX_MARBLE_DIFF,
				"normal": TEX_MARBLE_NORM,
				"roughness_texture": TEX_MARBLE_ROUGH,
				"roughness": 0.3,
				"metallic": 0.08,
				"uv1_scale": Vector3(1.8, 1.8, 1.8),
				"albedo_color": Color(0.92, 0.88, 0.9, 1.0)
			}
		},
		{
			"material_key": "fate_velvet",
			"match": {
				"prefixes": ["Lounge", "FatePoufs", "DateSeat", "DateBack", "VeilBench"],
				"path_contains": ["LuxuryPass/CoupleSuite", "LuxuryPass/PhotoSuite", "LuxuryPass/VeilSuite"]
			},
			"material": {
				"albedo": TEX_VELVET_DIFF,
				"normal": TEX_VELVET_NORM,
				"roughness_texture": TEX_VELVET_ROUGH,
				"roughness": 0.46,
				"metallic": 0.02,
				"uv1_scale": Vector3(1.0, 1.0, 1.0),
				"albedo_color": Color(0.74, 0.6, 0.7, 1.0)
			}
		},
		{
			"material_key": "fate_metal",
			"match": {
				"prefixes": ["CenterHalo", "OrbPod", "Scanner", "FateSconce", "FateSideTable", "HeartFrame", "DessertGlow", "LoveLantern", "PhotoArch"]
			},
			"material": {
				"albedo": TEX_METAL_DIFF,
				"normal": TEX_METAL_NORM,
				"roughness_texture": TEX_METAL_ROUGH,
				"roughness": 0.24,
				"metallic": 0.88,
				"metallic_specular": 0.9,
				"uv1_scale": Vector3(1.5, 1.5, 1.5),
				"albedo_color": Color(0.9, 0.74, 0.68, 1.0),
				"emission": Color(0.14, 0.08, 0.12, 1.0),
				"emission_energy": 0.16
			}
		}
	]

func get_scene_spec() -> Dictionary:
	return {
		"required_groups": [
			"CenterThemeNode",
			"CoupleLounge",
			"PhotoBooth",
			"DessertZone",
			"VeilCorners",
			"DisplayWall",
			"PathAndRugs"
		],
		"group_rules": {
			"CenterThemeNode": {"prefixes": ["CenterStage", "CenterHalo", "OrbPod", "CenterWarmGlow"]},
			"CoupleLounge": {"prefixes": ["LoungeNorth", "LoungeSouth", "FatePoufs"]},
			"PhotoBooth": {"prefixes": ["PhotoBooth", "ScannerA", "ScannerB"]},
			"DessertZone": {"prefixes": ["BoothTable", "BoothDrinks", "LoungeDessert", "FateSideTable"]},
			"VeilCorners": {"prefixes": ["FateLoungeVeil"]},
			"DisplayWall": {"prefixes": ["PhotoWall", "BackdropWall", "BoothGlowShelf"]},
			"PathAndRugs": {"prefixes": ["Platform", "MainWalkway", "LoungeRug", "FateWalkGlow"]}
		},
		"required_checks": [
			{"label": "center theme installation", "prefixes": ["CenterStage", "CenterHalo"]},
			{"label": "couple lounge", "prefixes": ["LoungeNorth", "LoungeSouth"]},
			{"label": "photo booth", "prefixes": ["PhotoBooth"]},
			{"label": "dessert service", "prefixes": ["BoothDrinks", "LoungeDessert"]},
			{"label": "veil privacy corner", "prefixes": ["FateLoungeVeil"]}
		]
	}

func _build_luxury_pass() -> void:
	if has_node("LuxuryPass"):
		return

	var root := Node3D.new()
	root.name = "LuxuryPass"
	add_child(root)

	var marble := _get_or_build_material("fate_marble", {
		"albedo": TEX_MARBLE_DIFF,
		"normal": TEX_MARBLE_NORM,
		"roughness_texture": TEX_MARBLE_ROUGH,
		"roughness": 0.28,
		"metallic": 0.08,
		"uv1_scale": Vector3(1.8, 1.8, 1.8),
		"albedo_color": Color(0.94, 0.9, 0.92, 1.0)
	})
	var velvet := _get_or_build_material("fate_velvet", {
		"albedo": TEX_VELVET_DIFF,
		"normal": TEX_VELVET_NORM,
		"roughness_texture": TEX_VELVET_ROUGH,
		"roughness": 0.44,
		"metallic": 0.02,
		"uv1_scale": Vector3(1.0, 1.0, 1.0),
		"albedo_color": Color(0.76, 0.6, 0.72, 1.0)
	})
	var metal := _get_or_build_material("fate_metal", {
		"albedo": TEX_METAL_DIFF,
		"normal": TEX_METAL_NORM,
		"roughness_texture": TEX_METAL_ROUGH,
		"roughness": 0.22,
		"metallic": 0.9,
		"metallic_specular": 0.92,
		"uv1_scale": Vector3(1.4, 1.4, 1.4),
		"albedo_color": Color(0.92, 0.74, 0.68, 1.0),
		"emission": Color(0.12, 0.08, 0.12, 1.0),
		"emission_energy": 0.18
	})
	var rose_glow := _make_unshaded_material(Color(0.98, 0.6, 0.8, 0.48), Color(0.98, 0.6, 0.8, 1.0), 0.95, true)
	var pearl_glow := _make_unshaded_material(Color(0.96, 0.92, 1.0, 0.4), Color(0.98, 0.88, 1.0, 1.0), 0.7, true)
	var cyan_glow := _make_unshaded_material(Color(0.48, 0.88, 1.0, 0.44), Color(0.48, 0.88, 1.0, 1.0), 0.78, true)
	var amber_glow := _make_unshaded_material(Color(1.0, 0.8, 0.56, 0.52), Color(1.0, 0.8, 0.56, 1.0), 0.85, true)

	_add_box(root, "CenterLoveDeck", Vector3(7.4, 0.14, 7.4), Vector3(0, 0.1, 0), marble, ["CenterThemeNode", "PathAndRugs"])
	_add_box(root, "CenterLoveGlow", Vector3(6.0, 0.04, 6.0), Vector3(0, 0.14, 0), pearl_glow, ["CenterThemeNode"])
	_add_cylinder(root, "HeartRingBase", 2.5, 2.5, 0.12, Vector3(0, 0.3, 0), marble, ["CenterThemeNode"])
	_add_box(root, "HeartFrameLeft", Vector3(0.22, 3.0, 0.22), Vector3(-1.2, 1.7, 0), metal, ["CenterThemeNode"])
	_add_box(root, "HeartFrameRight", Vector3(0.22, 3.0, 0.22), Vector3(1.2, 1.7, 0), metal, ["CenterThemeNode"])
	_add_box(root, "HeartFrameTop", Vector3(2.7, 0.18, 0.18), Vector3(0, 3.2, 0), metal, ["CenterThemeNode"])
	_add_box(root, "HeartFrameGlowA", Vector3(1.8, 0.12, 0.12), Vector3(-0.56, 2.58, 0), rose_glow, ["CenterThemeNode"])
	_add_box(root, "HeartFrameGlowB", Vector3(1.8, 0.12, 0.12), Vector3(0.56, 2.58, 0), rose_glow, ["CenterThemeNode"])
	_add_sphere(root, "LoveOrb", 0.48, Vector3(0, 2.2, 0), cyan_glow, ["CenterThemeNode"])

	var couple_suite := Node3D.new()
	couple_suite.name = "CoupleSuite"
	root.add_child(couple_suite)
	for couple_spec: Dictionary in [
		{"name": "DateLoungeLeft", "pos": Vector3(-5.2, 0.0, 2.2), "rot": 28.0},
		{"name": "DateLoungeRight", "pos": Vector3(5.2, 0.0, 2.2), "rot": -28.0}
	]:
		var lounge := Node3D.new()
		lounge.name = String(couple_spec["name"])
		lounge.position = couple_spec["pos"]
		lounge.rotation_degrees.y = float(couple_spec["rot"])
		lounge.add_to_group("CoupleLounge", true)
		couple_suite.add_child(lounge)
		_build_date_lounge(lounge, velvet, marble, metal)

	var photo_suite := Node3D.new()
	photo_suite.name = "PhotoSuite"
	root.add_child(photo_suite)
	_add_box(photo_suite, "PhotoDeck", Vector3(4.6, 0.12, 3.0), Vector3(0, 0.1, 5.3), marble, ["PhotoBooth"])
	_add_box(photo_suite, "PhotoDeckGlow", Vector3(3.8, 0.03, 2.2), Vector3(0, 0.14, 5.3), pearl_glow, ["PhotoBooth"])
	_add_box(photo_suite, "PhotoArchTop", Vector3(3.6, 0.2, 0.2), Vector3(0, 2.7, 5.75), metal, ["PhotoBooth"])
	_add_box(photo_suite, "PhotoArchLeft", Vector3(0.2, 2.6, 0.2), Vector3(-1.7, 1.35, 5.75), metal, ["PhotoBooth"])
	_add_box(photo_suite, "PhotoArchRight", Vector3(0.2, 2.6, 0.2), Vector3(1.7, 1.35, 5.75), metal, ["PhotoBooth"])
	_add_box(photo_suite, "PhotoBackdrop", Vector3(3.0, 1.7, 0.08), Vector3(0, 1.85, 5.5), rose_glow, ["PhotoBooth"])

	var dessert := Node3D.new()
	dessert.name = "DessertSuite"
	root.add_child(dessert)
	_add_box(dessert, "DessertDeck", Vector3(3.4, 0.12, 1.6), Vector3(0, 0.08, -5.0), marble, ["DessertZone"])
	_add_box(dessert, "DessertGlow", Vector3(2.6, 0.03, 1.1), Vector3(0, 0.12, -5.0), amber_glow, ["DessertZone"])
	for dessert_pos: Vector3 in [Vector3(-0.8, 0.5, -5.0), Vector3(0.0, 0.62, -5.0), Vector3(0.8, 0.54, -5.0)]:
		_add_cylinder(dessert, "DessertStand_%s" % str(dessert_pos), 0.18, 0.18, 0.44, dessert_pos, metal, ["DessertZone"])
		_add_sphere(dessert, "DessertCover_%s" % str(dessert_pos), 0.22, dessert_pos + Vector3(0, 0.28, 0), pearl_glow, ["DessertZone"])

	var veil_suite := Node3D.new()
	veil_suite.name = "VeilSuite"
	root.add_child(veil_suite)
	_add_box(veil_suite, "VeilBenchSeat", Vector3(2.3, 0.38, 0.84), Vector3(6.1, 0.28, -2.2), velvet, ["VeilCorners", "CoupleLounge"])
	_add_box(veil_suite, "VeilBenchBack", Vector3(2.3, 0.78, 0.16), Vector3(6.1, 0.64, -2.52), velvet, ["VeilCorners", "CoupleLounge"])
	_add_box(veil_suite, "VeilFrameLeft", Vector3(0.12, 2.8, 0.12), Vector3(4.95, 1.4, -2.2), metal, ["VeilCorners"])
	_add_box(veil_suite, "VeilFrameRight", Vector3(0.12, 2.8, 0.12), Vector3(7.25, 1.4, -2.2), metal, ["VeilCorners"])
	_add_box(veil_suite, "VeilFrameTop", Vector3(2.42, 0.12, 0.12), Vector3(6.1, 2.78, -2.2), metal, ["VeilCorners"])
	_add_box(veil_suite, "VeilPanel", Vector3(2.1, 2.3, 0.04), Vector3(6.1, 1.22, -2.08), pearl_glow, ["VeilCorners"])

	for lantern_pos: Vector3 in [Vector3(-6.6, 2.6, 4.6), Vector3(6.6, 2.6, 4.6), Vector3(-6.2, 2.3, -4.6), Vector3(6.2, 2.3, -4.6)]:
		_add_sphere(root, "LoveLantern_%s" % str(lantern_pos), 0.18, lantern_pos, amber_glow, ["DisplayWall", "VeilCorners"])
		_add_omni(root, "LoveLanternLight_%s" % str(lantern_pos), lantern_pos, Color(1.0, 0.8, 0.66, 1.0), 0.55, 4.8, ["DisplayWall"])

	_add_omni(root, "LoveAura", Vector3(0, 3.8, 0), Color(0.96, 0.62, 0.82, 1.0), 1.0, 10.0, ["CenterThemeNode"])
	_add_omni(root, "DessertAura", Vector3(0, 2.4, -5.0), Color(1.0, 0.82, 0.64, 1.0), 0.7, 5.6, ["DessertZone"])
	_add_omni(root, "PhotoAura", Vector3(0, 2.8, 5.3), Color(0.78, 0.86, 1.0, 1.0), 0.8, 6.0, ["PhotoBooth"])

func _reshape_existing_core() -> void:
	for node_name: String in [
		"PhotoBoothSign",
		"FateWalkGlowPlate",
		"FateWalkGlowTrimNorth",
		"FateWalkGlowTrimSouth",
		"FateWalkGlowTrimWest",
		"FateWalkGlowTrimEast",
		"CenterWarmGlowBulb"
	]:
		var node := get_node_or_null(node_name) as Node3D
		if node != null:
			node.visible = false

func _apply_scene_atmosphere() -> void:
	var world_environment := get_node_or_null("WorldEnvironment") as WorldEnvironment
	if world_environment != null:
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
		environment.tonemap_exposure = 1.0
		environment.glow_enabled = true
		environment.glow_intensity = 0.1

	if has_node("ThirdPartyCeilingRig"):
		return
	var packed := load(MODEL_CHANDELIER) as PackedScene
	if packed == null:
		return

	var rig := Node3D.new()
	rig.name = "ThirdPartyCeilingRig"
	add_child(rig)
	for spec: Dictionary in [
		{"name": "LoveChandelierA", "pos": Vector3(-3.8, 4.3, 0.8), "scale": Vector3(0.9, 0.9, 0.9)},
		{"name": "LoveChandelierB", "pos": Vector3(3.8, 4.3, 0.8), "scale": Vector3(0.9, 0.9, 0.9)}
	]:
		var instance := packed.instantiate() as Node3D
		if instance == null:
			continue
		instance.name = String(spec["name"])
		instance.position = spec["pos"]
		instance.scale = spec["scale"]
		rig.add_child(instance)

func _apply_third_party_props() -> void:
	if has_node("ThirdPartyProps"):
		return

	var packed := load(MODEL_DISPLAY_SHELVES) as PackedScene
	if packed == null:
		return

	var root := Node3D.new()
	root.name = "ThirdPartyProps"
	add_child(root)

	for spec: Dictionary in [
		{"name": "DessertShelvesLeft", "pos": Vector3(-5.95, 0.0, -4.65), "rot": 0.0, "scale": Vector3(0.0031, 0.0031, 0.0031)},
		{"name": "DessertShelvesRight", "pos": Vector3(5.95, 0.0, -4.65), "rot": 180.0, "scale": Vector3(0.0031, 0.0031, 0.0031)}
	]:
		var instance := packed.instantiate() as Node3D
		if instance == null:
			continue
		instance.name = String(spec["name"])
		instance.position = spec["pos"]
		instance.rotation_degrees.y = float(spec["rot"])
		instance.scale = spec["scale"]
		root.add_child(instance)

func _build_date_lounge(parent: Node3D, seat_material: Material, base_material: Material, trim_material: Material) -> void:
	_add_box(parent, "DateSeat", Vector3(2.4, 0.42, 0.92), Vector3(0, 0.3, 0), seat_material, ["CoupleLounge"])
	_add_box(parent, "DateBack", Vector3(2.4, 0.84, 0.18), Vector3(0, 0.72, -0.36), seat_material, ["CoupleLounge"])
	_add_box(parent, "DateBase", Vector3(2.56, 0.12, 1.06), Vector3(0, 0.06, 0), base_material, ["CoupleLounge"])
	_add_cylinder(parent, "DateTableTop", 0.42, 0.42, 0.08, Vector3(0, 0.4, -1.0), base_material, ["DessertZone"])
	_add_cylinder(parent, "DateTableLeg", 0.06, 0.06, 0.38, Vector3(0, 0.2, -1.0), trim_material, ["DessertZone"])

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
