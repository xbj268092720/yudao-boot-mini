@tool
extends "res://src/scenes/SceneSpecV2Base.gd"

const ROUTE: String = "world_lobby"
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
		"position": Vector3(0.0, 12.0, 18.0),
		"focus_node": "CenterRing",
		"look_at": Vector3(0.0, 1.0, 2.2),
		"fov": 56.0
	}

func get_material_overrides() -> Array[Dictionary]:
	return [
		{
			"material_key": "plaza_marble",
			"match": {
				"prefixes": ["PlazaBase", "CenterPlate", "NorthPath", "SouthPath", "Portal", "Column", "LobbyHaloShelf", "NorthStairs", "GuideCanopy", "PlazaMirror"]
			},
			"material": {
				"albedo": TEX_MARBLE_DIFF,
				"normal": TEX_MARBLE_NORM,
				"roughness_texture": TEX_MARBLE_ROUGH,
				"roughness": 0.3,
				"metallic": 0.08,
				"uv1_scale": Vector3(2.0, 2.0, 2.0),
				"albedo_color": Color(0.88, 0.86, 0.84, 1.0)
			}
		},
		{
			"material_key": "plaza_velvet",
			"match": {
				"prefixes": ["LobbyBench", "PlazaPods", "LuxurySeat", "PodSeat"],
				"path_contains": ["LuxuryPass/LoungeSuite"]
			},
			"material": {
				"albedo": TEX_VELVET_DIFF,
				"normal": TEX_VELVET_NORM,
				"roughness_texture": TEX_VELVET_ROUGH,
				"roughness": 0.46,
				"metallic": 0.02,
				"uv1_scale": Vector3(1.0, 1.0, 1.0),
				"albedo_color": Color(0.62, 0.56, 0.68, 1.0)
			}
		},
		{
			"material_key": "plaza_metal",
			"match": {
				"prefixes": ["CenterRing", "Billboard", "LobbyKiosk", "PortalSign", "GuideFin", "GuideScreen", "ArrivalArch", "GuideBeacon", "Lantern", "Fountain"]
			},
			"material": {
				"albedo": TEX_METAL_DIFF,
				"normal": TEX_METAL_NORM,
				"roughness_texture": TEX_METAL_ROUGH,
				"roughness": 0.24,
				"metallic": 0.88,
				"metallic_specular": 0.9,
				"uv1_scale": Vector3(1.5, 1.5, 1.5),
				"albedo_color": Color(0.86, 0.72, 0.58, 1.0),
				"emission": Color(0.12, 0.1, 0.18, 1.0),
				"emission_energy": 0.18
			}
		}
	]

func get_scene_spec() -> Dictionary:
	return {
		"required_groups": [
			"CenterLandmark",
			"EntranceNodes",
			"LoungeIslands",
			"GuideKiosks",
			"DecorPlanters",
			"PathSystem",
			"Lighting"
		],
		"group_rules": {
			"CenterLandmark": {"prefixes": ["CenterPlate", "CenterRing", "CenterRug", "Column", "BillboardBase", "BillboardScreen"]},
			"EntranceNodes": {"prefixes": ["PortalLeft", "PortalRight", "PortalSign"]},
			"LoungeIslands": {"prefixes": ["LobbyBench", "PlazaPods"]},
			"GuideKiosks": {"prefixes": ["LobbyKiosk", "Billboard"]},
			"DecorPlanters": {"prefixes": ["PlazaPlanter", "LobbyHaloShelf", "LobbyBanner"]},
			"PathSystem": {"prefixes": ["PlazaBase", "NorthPath", "SouthPath", "NorthStairs"]},
			"Lighting": {"prefixes": ["SunLight", "WarmFillLight", "RimFillLight", "BounceFillLight", "PlazaWarm"]}
		},
		"required_checks": [
			{"label": "central landmark", "prefixes": ["CenterPlate", "CenterRing"]},
			{"label": "functional entrances", "prefixes": ["PortalLeft", "PortalRight", "PortalSign"]},
			{"label": "lounge islands", "prefixes": ["LobbyBench", "PlazaPods"]},
			{"label": "guide kiosks", "prefixes": ["LobbyKiosk", "BillboardScreen"]},
			{"label": "main paths", "prefixes": ["NorthPath", "SouthPath"]}
		]
	}

func _build_luxury_pass() -> void:
	if has_node("LuxuryPass"):
		return

	var root := Node3D.new()
	root.name = "LuxuryPass"
	add_child(root)

	var marble := _get_or_build_material("plaza_marble", {
		"albedo": TEX_MARBLE_DIFF,
		"normal": TEX_MARBLE_NORM,
		"roughness_texture": TEX_MARBLE_ROUGH,
		"roughness": 0.28,
		"metallic": 0.08,
		"uv1_scale": Vector3(1.8, 1.8, 1.8),
		"albedo_color": Color(0.9, 0.88, 0.84, 1.0)
	})
	var metal := _get_or_build_material("plaza_metal", {
		"albedo": TEX_METAL_DIFF,
		"normal": TEX_METAL_NORM,
		"roughness_texture": TEX_METAL_ROUGH,
		"roughness": 0.22,
		"metallic": 0.9,
		"metallic_specular": 0.92,
		"uv1_scale": Vector3(1.4, 1.4, 1.4),
		"albedo_color": Color(0.84, 0.72, 0.6, 1.0),
		"emission": Color(0.1, 0.12, 0.22, 1.0),
		"emission_energy": 0.16
	})
	var wood := _get_or_build_material("plaza_wood", {
		"albedo": TEX_WOOD_DIFF,
		"normal": TEX_WOOD_NORM,
		"roughness_texture": TEX_WOOD_ROUGH,
		"roughness": 0.5,
		"metallic": 0.04,
		"uv1_scale": Vector3(2.2, 2.2, 2.2),
		"albedo_color": Color(0.7, 0.62, 0.54, 1.0)
	})
	var velvet := _get_or_build_material("plaza_velvet", {
		"albedo": TEX_VELVET_DIFF,
		"normal": TEX_VELVET_NORM,
		"roughness_texture": TEX_VELVET_ROUGH,
		"roughness": 0.44,
		"metallic": 0.02,
		"uv1_scale": Vector3(1.0, 1.0, 1.0),
		"albedo_color": Color(0.62, 0.54, 0.66, 1.0)
	})
	var cyan_glow := _make_unshaded_material(Color(0.48, 0.86, 1.0, 0.5), Color(0.48, 0.86, 1.0, 1.0), 1.0, true)
	var amber_glow := _make_unshaded_material(Color(1.0, 0.76, 0.42, 0.56), Color(1.0, 0.76, 0.42, 1.0), 0.95, true)
	var violet_glow := _make_unshaded_material(Color(0.62, 0.44, 1.0, 0.5), Color(0.74, 0.56, 1.0, 1.0), 0.95, true)
	var mirror_glow := _make_unshaded_material(Color(0.86, 0.94, 1.0, 0.32), Color(0.72, 0.86, 1.0, 1.0), 0.4, true)

	_add_box(root, "PlazaMirrorDeck", Vector3(22.0, 0.08, 22.0), Vector3(0, 0.02, 0), marble, ["PathSystem"])
	_add_box(root, "PlazaMirrorGlow", Vector3(15.0, 0.03, 15.0), Vector3(0, 0.05, 0), mirror_glow, ["PathSystem"])
	_add_box(root, "CenterGatheringDeck", Vector3(9.0, 0.18, 9.0), Vector3(0, 0.12, 0), marble, ["CenterLandmark", "PathSystem"])
	_add_cylinder(root, "FountainBasin", 3.3, 3.3, 0.34, Vector3(0, 0.22, 0), marble, ["CenterLandmark"])
	_add_cylinder(root, "FountainRingTrim", 3.0, 3.0, 0.08, Vector3(0, 0.38, 0), metal, ["CenterLandmark"])
	_add_cylinder(root, "FountainWater", 2.7, 2.7, 0.06, Vector3(0, 0.42, 0), mirror_glow, ["CenterLandmark"])
	_add_box(root, "FountainCoreColumn", Vector3(0.48, 3.8, 0.48), Vector3(0, 2.12, 0), metal, ["CenterLandmark"])
	_add_box(root, "FountainHaloNorth", Vector3(0.14, 0.14, 4.8), Vector3(0, 2.65, 0), amber_glow, ["CenterLandmark"])
	_add_box(root, "FountainHaloEast", Vector3(4.8, 0.14, 0.14), Vector3(0, 2.65, 0), cyan_glow, ["CenterLandmark"])
	_add_sphere(root, "FountainCrown", 0.52, Vector3(0, 4.0, 0), violet_glow, ["CenterLandmark"])

	for fin_spec: Dictionary in [
		{"name": "GuideFinNorth", "pos": Vector3(0, 1.6, -1.5), "rot": Vector3(-12, 0, 0)},
		{"name": "GuideFinSouth", "pos": Vector3(0, 1.6, 1.5), "rot": Vector3(12, 180, 0)},
		{"name": "GuideFinWest", "pos": Vector3(-1.5, 1.6, 0), "rot": Vector3(0, -90, 12)},
		{"name": "GuideFinEast", "pos": Vector3(1.5, 1.6, 0), "rot": Vector3(0, 90, -12)}
	]:
		var fin := _add_box(root, fin_spec["name"], Vector3(0.12, 2.4, 1.2), fin_spec["pos"], cyan_glow, ["CenterLandmark"])
		fin.rotation_degrees = fin_spec["rot"]

	for arch_spec: Dictionary in [
		{"name": "ArrivalArchNorth", "pos": Vector3(0, 1.65, -8.8), "width": 7.6, "depth": 0.38},
		{"name": "ArrivalArchSouth", "pos": Vector3(0, 1.65, 8.8), "width": 7.6, "depth": 0.38}
	]:
		_add_box(root, "%sTop" % arch_spec["name"], Vector3(arch_spec["width"], 0.22, arch_spec["depth"]), arch_spec["pos"] + Vector3(0, 1.35, 0), metal, ["EntranceNodes"])
		_add_box(root, "%sLeft" % arch_spec["name"], Vector3(0.28, 2.8, arch_spec["depth"]), arch_spec["pos"] + Vector3(-arch_spec["width"] * 0.5 + 0.14, 0, 0), marble, ["EntranceNodes"])
		_add_box(root, "%sRight" % arch_spec["name"], Vector3(0.28, 2.8, arch_spec["depth"]), arch_spec["pos"] + Vector3(arch_spec["width"] * 0.5 - 0.14, 0, 0), marble, ["EntranceNodes"])
		_add_box(root, "%sGlow" % arch_spec["name"], Vector3(arch_spec["width"] - 0.8, 0.08, 0.12), arch_spec["pos"] + Vector3(0, 1.2, 0.14), amber_glow, ["EntranceNodes"])

	for portal_spec: Dictionary in [
		{"name": "EventPortalLeft", "pos": Vector3(-9.0, 1.35, -1.6), "rot": 90.0},
		{"name": "EventPortalRight", "pos": Vector3(9.0, 1.35, -1.6), "rot": -90.0}
	]:
		var portal := Node3D.new()
		portal.name = String(portal_spec["name"])
		portal.position = portal_spec["pos"]
		portal.rotation_degrees.y = float(portal_spec["rot"])
		portal.add_to_group("EntranceNodes", true)
		root.add_child(portal)
		_add_box(portal, "FrameTop", Vector3(3.2, 0.18, 0.18), Vector3(0, 1.6, 0), metal, ["EntranceNodes"])
		_add_box(portal, "FrameLeft", Vector3(0.18, 3.2, 0.18), Vector3(-1.5, 0, 0), marble, ["EntranceNodes"])
		_add_box(portal, "FrameRight", Vector3(0.18, 3.2, 0.18), Vector3(1.5, 0, 0), marble, ["EntranceNodes"])
		_add_box(portal, "EnergyPanel", Vector3(2.5, 2.4, 0.06), Vector3(0, 0.25, -0.03), violet_glow, ["EntranceNodes"])
		_add_box(portal, "Threshold", Vector3(2.8, 0.08, 1.1), Vector3(0, -1.35, 0.35), amber_glow, ["EntranceNodes", "PathSystem"])

	var lounge_suite := Node3D.new()
	lounge_suite.name = "LoungeSuite"
	root.add_child(lounge_suite)
	for lounge_spec: Dictionary in [
		{"name": "LoungeLeft", "pos": Vector3(-6.6, 0.0, 4.9), "rot": 26.0},
		{"name": "LoungeRight", "pos": Vector3(6.6, 0.0, 4.9), "rot": -26.0}
	]:
		var lounge := Node3D.new()
		lounge.name = String(lounge_spec["name"])
		lounge.position = lounge_spec["pos"]
		lounge.rotation_degrees.y = float(lounge_spec["rot"])
		lounge.add_to_group("LoungeIslands", true)
		lounge_suite.add_child(lounge)
		_build_lounge_island(lounge, velvet, marble, metal)

	for kiosk_spec: Dictionary in [
		{"name": "GuideBeaconLeft", "pos": Vector3(-8.2, 0.0, -6.4)},
		{"name": "GuideBeaconRight", "pos": Vector3(8.2, 0.0, -6.4)}
	]:
		var kiosk := Node3D.new()
		kiosk.name = String(kiosk_spec["name"])
		kiosk.position = kiosk_spec["pos"]
		kiosk.add_to_group("GuideKiosks", true)
		root.add_child(kiosk)
		_add_box(kiosk, "Canopy", Vector3(2.4, 0.18, 1.2), Vector3(0, 2.25, 0), marble, ["GuideKiosks"])
		_add_box(kiosk, "Screen", Vector3(1.1, 1.7, 0.12), Vector3(0, 1.2, 0.24), cyan_glow, ["GuideKiosks"])
		_add_box(kiosk, "Stem", Vector3(0.24, 2.0, 0.24), Vector3(0, 1.0, 0), metal, ["GuideKiosks"])
		_add_box(kiosk, "Desk", Vector3(1.5, 0.14, 0.8), Vector3(0, 0.62, 0.24), wood, ["GuideKiosks"])

	for planter_pos: Vector3 in [Vector3(-10.4, 0.7, 5.8), Vector3(10.4, 0.7, 5.8), Vector3(-10.4, 0.7, -8.2), Vector3(10.4, 0.7, -8.2)]:
		_add_box(root, "PlazaPlanter_%s" % str(planter_pos), Vector3(1.4, 0.72, 1.4), planter_pos, marble, ["DecorPlanters"])
		_add_sphere(root, "PlazaPlanterCrown_%s" % str(planter_pos), 0.86, planter_pos + Vector3(0, 1.0, 0), velvet, ["DecorPlanters"])

	for path_pos: Dictionary in [
		{"name": "PathGlowNorth", "size": Vector3(2.2, 0.03, 7.8), "pos": Vector3(0, 0.06, -5.2)},
		{"name": "PathGlowSouth", "size": Vector3(2.2, 0.03, 7.2), "pos": Vector3(0, 0.06, 5.6)},
		{"name": "PathGlowWest", "size": Vector3(7.6, 0.03, 2.2), "pos": Vector3(-5.1, 0.06, 0)},
		{"name": "PathGlowEast", "size": Vector3(7.6, 0.03, 2.2), "pos": Vector3(5.1, 0.06, 0)}
	]:
		_add_box(root, path_pos["name"], path_pos["size"], path_pos["pos"], mirror_glow, ["PathSystem"])

	_add_omni(root, "CenterAura", Vector3(0, 4.2, 0), Color(0.66, 0.82, 1.0, 1.0), 1.2, 12.0, ["CenterLandmark", "Lighting"])
	_add_omni(root, "PortalAuraNorth", Vector3(0, 3.0, -8.8), Color(1.0, 0.72, 0.42, 1.0), 0.9, 8.0, ["EntranceNodes", "Lighting"])
	_add_omni(root, "PortalAuraSouth", Vector3(0, 3.0, 8.8), Color(0.66, 0.58, 1.0, 1.0), 0.9, 8.0, ["EntranceNodes", "Lighting"])

func _reshape_existing_core() -> void:
	for node_name: String in [
		"BillboardScreen",
		"CenterRugBase",
		"CenterRugTrimNorth",
		"CenterRugTrimSouth",
		"CenterRugTrimWest",
		"CenterRugTrimEast",
		"PortalLeftGlow",
		"PortalRightGlow"
	]:
		var node := get_node_or_null(node_name) as Node3D
		if node != null:
			node.visible = false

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
	environment.tonemap_exposure = 0.98
	environment.glow_enabled = true
	environment.glow_intensity = 0.08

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
		{"name": "GuideShelvesLeft", "pos": Vector3(-10.15, 0.0, -6.1), "rot": 90.0, "scale": Vector3(0.0034, 0.0034, 0.0034)},
		{"name": "GuideShelvesRight", "pos": Vector3(10.15, 0.0, -6.1), "rot": -90.0, "scale": Vector3(0.0034, 0.0034, 0.0034)}
	]:
		var instance := packed.instantiate() as Node3D
		if instance == null:
			continue
		instance.name = String(spec["name"])
		instance.position = spec["pos"]
		instance.rotation_degrees.y = float(spec["rot"])
		instance.scale = spec["scale"]
		root.add_child(instance)

func _build_lounge_island(parent: Node3D, seat_material: Material, base_material: Material, trim_material: Material) -> void:
	_add_box(parent, "LuxurySeat", Vector3(2.8, 0.46, 1.0), Vector3(0, 0.34, 0), seat_material, ["LoungeIslands"])
	_add_box(parent, "LuxuryBack", Vector3(2.8, 0.9, 0.2), Vector3(0, 0.8, -0.38), seat_material, ["LoungeIslands"])
	_add_box(parent, "LuxuryBase", Vector3(3.0, 0.12, 1.2), Vector3(0, 0.06, 0), base_material, ["LoungeIslands"])
	_add_cylinder(parent, "LuxuryTableTop", 0.58, 0.58, 0.08, Vector3(0, 0.48, -1.16), base_material, ["LoungeIslands"])
	_add_cylinder(parent, "LuxuryTableLeg", 0.08, 0.08, 0.44, Vector3(0, 0.24, -1.16), trim_material, ["LoungeIslands"])
	_add_cylinder(parent, "LuxuryTableBase", 0.24, 0.24, 0.06, Vector3(0, 0.04, -1.16), trim_material, ["LoungeIslands"])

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
