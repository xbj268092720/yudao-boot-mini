@tool
extends "res://src/scenes/SceneSpecV2Base.gd"

const ROUTE: String = "login"
const TEX_MARBLE_DIFF := "res://assets/third_party/polyhaven/marble_01/marble_01_diff_1k.jpg"
const TEX_MARBLE_NORM := "res://assets/third_party/polyhaven/marble_01/marble_01_nor_gl_1k.jpg"
const TEX_MARBLE_ROUGH := "res://assets/third_party/polyhaven/marble_01/marble_01_rough_1k.jpg"
const TEX_METAL_DIFF := "res://assets/third_party/polyhaven/metal_plate/metal_plate_diff_4k.jpg"
const TEX_METAL_NORM := "res://assets/third_party/polyhaven/metal_plate/metal_plate_nor_gl_4k.jpg"
const TEX_METAL_ROUGH := "res://assets/third_party/polyhaven/metal_plate/metal_plate_rough_4k.jpg"
const TEX_WOOD_DIFF := "res://assets/third_party/polyhaven/wood_floor/wood_floor_diff_4k.jpg"
const TEX_WOOD_NORM := "res://assets/third_party/polyhaven/wood_floor/wood_floor_nor_gl_4k.jpg"
const TEX_WOOD_ROUGH := "res://assets/third_party/polyhaven/wood_floor/wood_floor_rough_4k.jpg"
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
		"position": Vector3(0.0, 8.8, 13.4),
		"focus_node": "PortalOpening",
		"look_at": Vector3(0.0, 1.2, 1.8),
		"fov": 50.0
	}

func get_material_overrides() -> Array[Dictionary]:
	return [
		{
			"material_key": "login_marble",
			"match": {
				"prefixes": ["Island", "MainPlatform", "UpperPlatform", "MainStairs", "ShrineInlay", "PortalPedestal", "Arch", "WelcomeFrame", "GuideMonolith"]
			},
			"material": {
				"albedo": TEX_MARBLE_DIFF,
				"normal": TEX_MARBLE_NORM,
				"roughness_texture": TEX_MARBLE_ROUGH,
				"roughness": 0.32,
				"metallic": 0.08,
				"uv1_scale": Vector3(2.0, 2.0, 2.0),
				"albedo_color": Color(0.92, 0.9, 0.86, 1.0)
			}
		},
		{
			"material_key": "login_metal",
			"match": {
				"prefixes": ["StairRail", "PortalCrystal", "SideCrystal", "LoginSigil", "LightRibbon", "CrystalSpire", "LanternCrown", "WelcomeBeam"],
				"path_contains": ["ThirdPartyChandelierRig"]
			},
			"material": {
				"albedo": TEX_METAL_DIFF,
				"normal": TEX_METAL_NORM,
				"roughness_texture": TEX_METAL_ROUGH,
				"roughness": 0.24,
				"metallic": 0.88,
				"metallic_specular": 0.9,
				"uv1_scale": Vector3(1.5, 1.5, 1.5),
				"albedo_color": Color(0.88, 0.74, 0.62, 1.0),
				"emission": Color(0.14, 0.1, 0.18, 1.0),
				"emission_energy": 0.18
			}
		},
		{
			"material_key": "login_velvet",
			"match": {
				"prefixes": ["LoginOttoman", "WelcomeBench", "WelcomePouf"],
				"path_contains": ["LuxuryPass/WelcomeSeating"]
			},
			"material": {
				"albedo": TEX_VELVET_DIFF,
				"normal": TEX_VELVET_NORM,
				"roughness_texture": TEX_VELVET_ROUGH,
				"roughness": 0.46,
				"metallic": 0.02,
				"uv1_scale": Vector3(1.0, 1.0, 1.0),
				"albedo_color": Color(0.82, 0.68, 0.74, 1.0)
			}
		}
	]

func get_scene_spec() -> Dictionary:
	return {
		"required_groups": [
			"Ground",
			"PortalZone",
			"GuideProps",
			"WelcomeDecor",
			"Seating",
			"Lighting"
		],
		"group_rules": {
			"Ground": {"prefixes": ["Island", "MainPlatform", "UpperPlatform", "MainStairs", "ShrineInlay", "StairRail", "LoginSigil"]},
			"PortalZone": {"prefixes": ["Arch", "PortalOpening", "PortalCrystal", "PortalPedestal", "SideCrystal"]},
			"GuideProps": {"prefixes": ["ShrineScreen", "LanternSet"]},
			"WelcomeDecor": {"prefixes": ["Planter", "Tree", "CloudRock"]},
			"Seating": {"prefixes": ["LoginOttoman"]},
			"Lighting": {"prefixes": ["SunLight", "WarmFillLight", "RimFillLight", "BounceFillLight", "StepGlow", "PortalGlow", "LanternSet", "ShrineFloat"]}
		},
		"required_checks": [
			{"label": "central portal", "prefixes": ["PortalOpening", "PortalCrystal"]},
			{"label": "guide landing", "prefixes": ["ShrineInlay", "LoginSigil"]},
			{"label": "welcome columns", "prefixes": ["PortalPedestal", "SideCrystal"]},
			{"label": "planters and trees", "prefixes": ["Planter", "Tree"]},
			{"label": "waiting seats", "prefixes": ["LoginOttoman"]}
		]
	}

func _build_luxury_pass() -> void:
	if has_node("LuxuryPass"):
		return

	var root := Node3D.new()
	root.name = "LuxuryPass"
	add_child(root)

	var marble := _get_or_build_material("login_marble", {
		"albedo": TEX_MARBLE_DIFF,
		"normal": TEX_MARBLE_NORM,
		"roughness_texture": TEX_MARBLE_ROUGH,
		"roughness": 0.3,
		"metallic": 0.08,
		"uv1_scale": Vector3(1.8, 1.8, 1.8),
		"albedo_color": Color(0.94, 0.9, 0.86, 1.0)
	})
	var metal := _get_or_build_material("login_metal", {
		"albedo": TEX_METAL_DIFF,
		"normal": TEX_METAL_NORM,
		"roughness_texture": TEX_METAL_ROUGH,
		"roughness": 0.22,
		"metallic": 0.9,
		"metallic_specular": 0.92,
		"uv1_scale": Vector3(1.4, 1.4, 1.4),
		"albedo_color": Color(0.88, 0.74, 0.62, 1.0),
		"emission": Color(0.12, 0.1, 0.18, 1.0),
		"emission_energy": 0.16
	})
	var wood := _get_or_build_material("login_wood", {
		"albedo": TEX_WOOD_DIFF,
		"normal": TEX_WOOD_NORM,
		"roughness_texture": TEX_WOOD_ROUGH,
		"roughness": 0.52,
		"metallic": 0.04,
		"uv1_scale": Vector3(2.2, 2.2, 2.2),
		"albedo_color": Color(0.72, 0.64, 0.56, 1.0)
	})
	var velvet := _get_or_build_material("login_velvet", {
		"albedo": TEX_VELVET_DIFF,
		"normal": TEX_VELVET_NORM,
		"roughness_texture": TEX_VELVET_ROUGH,
		"roughness": 0.44,
		"metallic": 0.02,
		"uv1_scale": Vector3(1.0, 1.0, 1.0),
		"albedo_color": Color(0.82, 0.68, 0.74, 1.0)
	})
	var pearl_glow := _make_unshaded_material(Color(0.96, 0.92, 1.0, 0.38), Color(0.96, 0.92, 1.0, 1.0), 0.65, true)
	var cyan_glow := _make_unshaded_material(Color(0.48, 0.88, 1.0, 0.48), Color(0.48, 0.88, 1.0, 1.0), 0.95, true)
	var rose_glow := _make_unshaded_material(Color(0.98, 0.62, 0.84, 0.48), Color(0.98, 0.62, 0.84, 1.0), 0.95, true)
	var amber_glow := _make_unshaded_material(Color(1.0, 0.82, 0.58, 0.52), Color(1.0, 0.82, 0.58, 1.0), 0.82, true)

	_add_box(root, "ArrivalDeck", Vector3(16.0, 0.12, 14.0), Vector3(0, 0.08, 1.2), marble, ["Ground"])
	_add_box(root, "ArrivalGlow", Vector3(9.0, 0.03, 10.2), Vector3(0, 0.12, 1.0), pearl_glow, ["Ground", "Lighting"])
	_add_box(root, "GuideRunway", Vector3(2.4, 0.04, 8.2), Vector3(0, 0.14, 1.3), cyan_glow, ["Ground", "Lighting"])
	_add_box(root, "GuideLanding", Vector3(4.8, 0.04, 1.2), Vector3(0, 0.14, 4.45), amber_glow, ["Ground", "Lighting"])
	_add_box(root, "PortalThreshold", Vector3(4.6, 0.08, 1.2), Vector3(0, 0.18, -1.55), pearl_glow, ["PortalZone", "Lighting"])

	for frame_spec: Dictionary in [
		{"name": "WelcomeFrameLeft", "pos": Vector3(-5.6, 1.8, 0.6)},
		{"name": "WelcomeFrameRight", "pos": Vector3(5.6, 1.8, 0.6)}
	]:
		_add_box(root, "%sStem" % frame_spec["name"], Vector3(0.28, 3.4, 0.28), frame_spec["pos"], marble, ["GuideProps", "WelcomeDecor"])
		_add_box(root, "%sHalo" % frame_spec["name"], Vector3(0.82, 1.9, 0.08), frame_spec["pos"] + Vector3(0, 0.5, 0.12), cyan_glow, ["GuideProps", "Lighting"])
		_add_sphere(root, "%sCrown" % frame_spec["name"], 0.42, frame_spec["pos"] + Vector3(0, 2.0, 0), rose_glow, ["GuideProps", "WelcomeDecor"])

	var seating := Node3D.new()
	seating.name = "WelcomeSeating"
	root.add_child(seating)
	for seat_spec: Dictionary in [
		{"name": "WelcomeBenchLeft", "pos": Vector3(-4.6, 0.0, 4.1), "rot": 20.0},
		{"name": "WelcomeBenchRight", "pos": Vector3(4.6, 0.0, 4.1), "rot": -20.0}
	]:
		var bench := Node3D.new()
		bench.name = String(seat_spec["name"])
		bench.position = seat_spec["pos"]
		bench.rotation_degrees.y = float(seat_spec["rot"])
		bench.add_to_group("Seating", true)
		seating.add_child(bench)
		_add_box(bench, "Seat", Vector3(2.3, 0.42, 0.86), Vector3(0, 0.3, 0), velvet, ["Seating"])
		_add_box(bench, "Back", Vector3(2.3, 0.82, 0.16), Vector3(0, 0.7, -0.32), velvet, ["Seating"])
		_add_box(bench, "Base", Vector3(2.46, 0.12, 0.98), Vector3(0, 0.06, 0), marble, ["Seating"])
		_add_cylinder(bench, "SideTableTop", 0.32, 0.32, 0.06, Vector3(1.42, 0.42, -0.78), marble, ["Seating"])
		_add_cylinder(bench, "SideTableLeg", 0.06, 0.06, 0.34, Vector3(1.42, 0.22, -0.78), metal, ["Seating"])
		_add_cylinder(bench, "SideTableBase", 0.18, 0.18, 0.05, Vector3(1.42, 0.04, -0.78), metal, ["Seating"])

	for planter_spec: Dictionary in [
		{"name": "ArrivalPlanterLeft", "pos": Vector3(-6.4, 0.72, 3.8)},
		{"name": "ArrivalPlanterRight", "pos": Vector3(6.4, 0.72, 3.8)},
		{"name": "PortalPlanterLeft", "pos": Vector3(-3.8, 0.72, -2.2)},
		{"name": "PortalPlanterRight", "pos": Vector3(3.8, 0.72, -2.2)}
	]:
		_add_box(root, "%sPot" % planter_spec["name"], Vector3(1.12, 0.72, 1.12), planter_spec["pos"], marble, ["WelcomeDecor"])
		_add_sphere(root, "%sCrown" % planter_spec["name"], 0.72, planter_spec["pos"] + Vector3(0, 0.96, 0), velvet, ["WelcomeDecor"])

	for ribbon_spec: Dictionary in [
		{"name": "LightRibbonLeft", "pos": Vector3(-2.8, 1.2, -0.2), "rot": 18.0},
		{"name": "LightRibbonRight", "pos": Vector3(2.8, 1.2, -0.2), "rot": -18.0}
	]:
		var ribbon := _add_box(root, ribbon_spec["name"], Vector3(0.12, 1.8, 0.82), ribbon_spec["pos"], cyan_glow, ["PortalZone", "Lighting"])
		ribbon.rotation_degrees.z = float(ribbon_spec["rot"])

	_add_box(root, "CrystalSpireCenter", Vector3(0.16, 3.4, 0.16), Vector3(0, 2.4, -0.2), metal, ["PortalZone"])
	_add_sphere(root, "CrystalSpireBloom", 0.58, Vector3(0, 3.6, -0.2), cyan_glow, ["PortalZone", "Lighting"])
	_add_box(root, "WelcomeBeamTop", Vector3(8.6, 0.14, 0.16), Vector3(0, 4.8, 0.55), metal, ["GuideProps", "Lighting"])
	_add_box(root, "WelcomeBeamGlow", Vector3(7.6, 0.05, 0.08), Vector3(0, 4.72, 0.6), amber_glow, ["GuideProps", "Lighting"])
	_add_omni(root, "PortalAura", Vector3(0, 2.8, -0.4), Color(0.76, 0.88, 1.0, 1.0), 1.1, 8.0, ["Lighting", "PortalZone"])
	_add_omni(root, "ArrivalAura", Vector3(0, 2.2, 3.6), Color(1.0, 0.82, 0.68, 1.0), 0.9, 7.0, ["Lighting", "Ground"])

func _reshape_existing_core() -> void:
	for node_name: String in [
		"LoginSigilArt",
		"PortalCrystal",
		"SideCrystalLeft",
		"SideCrystalRight"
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
		environment.tonemap_exposure = 1.02
		environment.glow_enabled = true
		environment.glow_intensity = 0.1

	if has_node("ThirdPartyChandelierRig"):
		return
	var packed := load(MODEL_CHANDELIER) as PackedScene
	if packed == null:
		return

	var rig := Node3D.new()
	rig.name = "ThirdPartyChandelierRig"
	add_child(rig)
	for spec: Dictionary in [
		{"name": "EntryChandelierLeft", "pos": Vector3(-2.8, 4.6, 2.0), "scale": Vector3(0.82, 0.82, 0.82)},
		{"name": "EntryChandelierRight", "pos": Vector3(2.8, 4.6, 2.0), "scale": Vector3(0.82, 0.82, 0.82)}
	]:
		var instance := packed.instantiate() as Node3D
		if instance == null:
			continue
		instance.name = String(spec["name"])
		instance.position = spec["pos"]
		instance.scale = spec["scale"]
		rig.add_child(instance)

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
