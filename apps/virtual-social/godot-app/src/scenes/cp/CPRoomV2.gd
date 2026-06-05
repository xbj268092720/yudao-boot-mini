@tool
extends "res://src/scenes/SceneSpecV2Base.gd"

const ROUTE: String = "cp_room"
const TEX_MARBLE_DIFF := "res://assets/third_party/polyhaven/marble_01/marble_01_diff_1k.jpg"
const TEX_MARBLE_NORM := "res://assets/third_party/polyhaven/marble_01/marble_01_nor_gl_1k.jpg"
const TEX_MARBLE_ROUGH := "res://assets/third_party/polyhaven/marble_01/marble_01_rough_1k.jpg"
const TEX_LEATHER_DIFF := "res://assets/third_party/polyhaven/leather_white/leather_white_diff_1k.jpg"
const TEX_LEATHER_NORM := "res://assets/third_party/polyhaven/leather_white/leather_white_nor_gl_1k.jpg"
const TEX_LEATHER_ROUGH := "res://assets/third_party/polyhaven/leather_white/leather_white_rough_1k.jpg"
const TEX_METAL_DIFF := "res://assets/third_party/polyhaven/metal_plate/metal_plate_diff_4k.jpg"
const TEX_METAL_NORM := "res://assets/third_party/polyhaven/metal_plate/metal_plate_nor_gl_4k.jpg"
const TEX_METAL_ROUGH := "res://assets/third_party/polyhaven/metal_plate/metal_plate_rough_4k.jpg"
const TEX_VELVET_DIFF := "res://assets/third_party/polyhaven/velour_velvet/velour_velvet_diff_1k.jpg"
const TEX_VELVET_NORM := "res://assets/third_party/polyhaven/velour_velvet/velour_velvet_nor_gl_1k.jpg"
const TEX_VELVET_ROUGH := "res://assets/third_party/polyhaven/velour_velvet/velour_velvet_rough_1k.jpg"

func get_route() -> String:
	return ROUTE

func _ready() -> void:
	super._ready()
	_build_luxury_pass()
	_apply_material_overrides()
	apply_v2_spec()
	_apply_scene_camera()

func get_camera_frame() -> Dictionary:
	return {
		"position": Vector3(0.0, 12.6, 20.8),
		"look_at": Vector3(0.0, 1.95, -0.8),
		"fov": 56.0
	}

func get_material_overrides() -> Array[Dictionary]:
	return [
		{
			"material_key": "cp_velvet_lounge",
			"match": {
				"prefixes": ["BenchLeft", "BenchRight", "CpFloorPoufs", "LuxuryLoveseat", "LuxuryChaise"],
				"path_contains": ["LuxuryPass/LoungeLeft", "LuxuryPass/LoungeRight", "LuxuryPass/PhotoBanquette"]
			},
			"material": {
				"albedo": TEX_VELVET_DIFF,
				"normal": TEX_VELVET_NORM,
				"roughness_texture": TEX_VELVET_ROUGH,
				"roughness": 0.44,
				"metallic": 0.02,
				"uv1_scale": Vector3(1.15, 1.15, 1.15),
				"albedo_color": Color(0.9, 0.7, 0.82, 1.0)
			}
		},
		{
			"material_key": "cp_memory_marble",
			"match": {
				"prefixes": ["GiftBase", "GiftTop", "CpTable", "WallBack", "HeartPanel", "MemoryPedestal", "PhotoDeck", "PhotoArch", "CpAisle", "FlowerPedestal"],
				"path_contains": ["LuxuryPass/Memory", "LuxuryPass/Photo", "LuxuryPass/Tea"]
			},
			"material": {
				"albedo": TEX_MARBLE_DIFF,
				"normal": TEX_MARBLE_NORM,
				"roughness_texture": TEX_MARBLE_ROUGH,
				"roughness": 0.3,
				"metallic": 0.12,
				"uv1_scale": Vector3(1.8, 1.8, 1.8),
				"albedo_color": Color(0.96, 0.82, 0.88, 1.0)
			}
		},
		{
			"material_key": "cp_warm_metal",
			"match": {
				"prefixes": ["BackWallTrim", "LightStrip", "CpSconce", "CpScreen", "MemoryArch", "PhotoLantern", "PrivacyFrame", "DisplayColumn"],
				"path_contains": ["LuxuryPass/Privacy", "LuxuryPass/Candle", "LuxuryPass/MemoryArch"]
			},
			"material": {
				"albedo": TEX_METAL_DIFF,
				"normal": TEX_METAL_NORM,
				"roughness_texture": TEX_METAL_ROUGH,
				"roughness": 0.24,
				"metallic": 0.82,
				"metallic_specular": 0.84,
				"uv1_scale": Vector3(1.7, 1.7, 1.7),
				"albedo_color": Color(0.9, 0.72, 0.62, 1.0),
				"emission": Color(0.14, 0.08, 0.1, 1.0),
				"emission_energy": 0.16
			}
		}
	]

func get_scene_spec() -> Dictionary:
	return {
		"required_groups": [
			"CenterMemoryStand",
			"CoupleSofaLeft",
			"CoupleSofaRight",
			"TeaTableZone",
			"HeartBackdrop",
			"CandleDecor",
			"PrivacyScreen",
			"PhotoCorner"
		],
		"group_rules": {
			"CenterMemoryStand": {"prefixes": ["GiftBase", "GiftTop", "CenterLovePanel"]},
			"CoupleSofaLeft": {"prefixes": ["BenchLeft"]},
			"CoupleSofaRight": {"prefixes": ["BenchRight"]},
			"TeaTableZone": {"prefixes": ["CpTable", "CpTea"]},
			"HeartBackdrop": {"prefixes": ["WallBack", "HeartPanel", "BackWallTrim", "LightStrip"]},
			"CandleDecor": {"prefixes": ["GiftCandles", "CpSconce"]},
			"PrivacyScreen": {"prefixes": ["CpScreen"]},
			"PhotoCorner": {"prefixes": ["BenchRug", "CpFloorPoufs"]}
		},
		"required_checks": [
			{"label": "memory stand", "prefixes": ["GiftBase", "GiftTop"]},
			{"label": "couple sofas", "prefixes": ["BenchLeft", "BenchRight"]},
			{"label": "tea tables", "prefixes": ["CpTableLeft", "CpTableRight"]},
			{"label": "heart backdrop", "prefixes": ["HeartPanelLeft", "HeartPanelRight"]},
			{"label": "privacy screens", "prefixes": ["CpScreenLeft", "CpScreenRight"]}
		]
	}

func _build_luxury_pass() -> void:
	if has_node("LuxuryPass"):
		return

	var root := Node3D.new()
	root.name = "LuxuryPass"
	add_child(root)

	var velvet := _get_or_build_material("cp_velvet_lounge", {
		"albedo": TEX_VELVET_DIFF,
		"normal": TEX_VELVET_NORM,
		"roughness_texture": TEX_VELVET_ROUGH,
		"roughness": 0.46,
		"metallic": 0.02,
		"uv1_scale": Vector3(1.0, 1.0, 1.0),
		"albedo_color": Color(0.88, 0.68, 0.8, 1.0)
	})
	var marble := _get_or_build_material("cp_memory_marble", {
		"albedo": TEX_MARBLE_DIFF,
		"normal": TEX_MARBLE_NORM,
		"roughness_texture": TEX_MARBLE_ROUGH,
		"roughness": 0.28,
		"metallic": 0.14,
		"uv1_scale": Vector3(1.6, 1.6, 1.6),
		"albedo_color": Color(0.96, 0.86, 0.9, 1.0)
	})
	var metal := _get_or_build_material("cp_warm_metal", {
		"albedo": TEX_METAL_DIFF,
		"normal": TEX_METAL_NORM,
		"roughness_texture": TEX_METAL_ROUGH,
		"roughness": 0.22,
		"metallic": 0.88,
		"metallic_specular": 0.9,
		"uv1_scale": Vector3(1.25, 1.25, 1.25),
		"albedo_color": Color(0.92, 0.74, 0.64, 1.0),
		"emission": Color(0.16, 0.08, 0.1, 1.0),
		"emission_energy": 0.18
	})
	var rose_glow := _make_unshaded_material(Color(0.98, 0.52, 0.72, 0.84), Color(0.98, 0.52, 0.72, 1.0), 1.25, true)
	var amber_glow := _make_unshaded_material(Color(1.0, 0.8, 0.54, 0.84), Color(1.0, 0.8, 0.54, 1.0), 1.1, true)
	var pearl_glow := _make_unshaded_material(Color(0.96, 0.92, 1.0, 0.56), Color(0.98, 0.84, 0.9, 1.0), 0.8, true)

	var memory := Node3D.new()
	memory.name = "MemorySuite"
	root.add_child(memory)
	_add_box(memory, "MemoryDeck", Vector3(7.8, 0.12, 4.6), Vector3(0, 0.08, -0.25), marble, ["CenterMemoryStand", "TeaTableZone"])
	_add_box(memory, "MemoryDeckGlow", Vector3(6.9, 0.04, 3.7), Vector3(0, 0.13, -0.25), rose_glow, ["CenterMemoryStand"])
	_add_box(memory, "MemoryPedestal", Vector3(3.1, 1.22, 1.8), Vector3(0, 0.66, -0.15), marble, ["CenterMemoryStand"])
	_add_box(memory, "MemoryTopHalo", Vector3(2.5, 0.08, 1.2), Vector3(0, 1.34, -0.15), amber_glow, ["CenterMemoryStand"])
	_add_box(memory, "MemoryArchBeam", Vector3(4.6, 0.24, 0.24), Vector3(0, 3.3, -1.58), metal, ["HeartBackdrop", "CenterMemoryStand"])
	_add_box(memory, "MemoryArchLeft", Vector3(0.24, 3.2, 0.24), Vector3(-2.18, 1.72, -1.58), metal, ["HeartBackdrop", "CenterMemoryStand"])
	_add_box(memory, "MemoryArchRight", Vector3(0.24, 3.2, 0.24), Vector3(2.18, 1.72, -1.58), metal, ["HeartBackdrop", "CenterMemoryStand"])
	_add_box(memory, "MemoryArchGlow", Vector3(3.8, 2.2, 0.1), Vector3(0, 2.1, -1.42), pearl_glow, ["HeartBackdrop"])

	for column_pos: Vector3 in [
		Vector3(-4.8, 1.65, -2.5),
		Vector3(4.8, 1.65, -2.5),
		Vector3(-4.8, 1.65, 3.7),
		Vector3(4.8, 1.65, 3.7)
	]:
		_add_box(root, "DisplayColumn_%s" % str(column_pos), Vector3(0.32, 3.3, 0.32), column_pos, metal, ["HeartBackdrop", "PrivacyScreen"])
		_add_box(root, "DisplayColumnGlow_%s" % str(column_pos), Vector3(0.16, 2.7, 0.08), column_pos + Vector3(0, 0, 0.18), pearl_glow, ["HeartBackdrop", "PrivacyScreen"])

	for pedestal_pos: Vector3 in [Vector3(-5.0, 0.62, 1.0), Vector3(5.0, 0.62, 1.0)]:
		_add_box(root, "FlowerPedestal_%s" % str(pedestal_pos), Vector3(0.92, 1.18, 0.92), pedestal_pos, marble, ["CandleDecor", "PhotoCorner"])
		_add_box(root, "FlowerPedestalGlow_%s" % str(pedestal_pos), Vector3(0.62, 0.04, 0.62), pedestal_pos + Vector3(0, 0.62, 0), amber_glow, ["CandleDecor"])

	var lounge_left := Node3D.new()
	lounge_left.name = "LoungeLeft"
	lounge_left.position = Vector3(-4.0, 0.0, 3.55)
	lounge_left.rotation_degrees.y = 24.0
	lounge_left.add_to_group("CoupleSofaLeft", true)
	root.add_child(lounge_left)
	_build_cp_lounge(lounge_left, velvet, marble, metal, true)

	var lounge_right := Node3D.new()
	lounge_right.name = "LoungeRight"
	lounge_right.position = Vector3(4.0, 0.0, 3.55)
	lounge_right.rotation_degrees.y = -24.0
	lounge_right.add_to_group("CoupleSofaRight", true)
	root.add_child(lounge_right)
	_build_cp_lounge(lounge_right, velvet, marble, metal, false)

	var photo := Node3D.new()
	photo.name = "PhotoSuite"
	root.add_child(photo)
	_add_box(photo, "PhotoDeck", Vector3(5.4, 0.08, 2.6), Vector3(0, 0.06, 5.45), marble, ["PhotoCorner"])
	_add_box(photo, "PhotoDeckGlow", Vector3(4.8, 0.03, 2.0), Vector3(0, 0.1, 5.45), rose_glow, ["PhotoCorner"])
	_add_box(photo, "PhotoArchTop", Vector3(3.6, 0.2, 0.2), Vector3(0, 2.9, 6.15), metal, ["PhotoCorner"])
	_add_box(photo, "PhotoArchLeft", Vector3(0.2, 2.8, 0.2), Vector3(-1.7, 1.5, 6.15), metal, ["PhotoCorner"])
	_add_box(photo, "PhotoArchRight", Vector3(0.2, 2.8, 0.2), Vector3(1.7, 1.5, 6.15), metal, ["PhotoCorner"])
	_add_box(photo, "PhotoBackdrop", Vector3(3.0, 1.8, 0.08), Vector3(0, 1.95, 5.9), pearl_glow, ["PhotoCorner"])
	_add_box(photo, "PhotoBanquetteSeat", Vector3(2.3, 0.44, 0.92), Vector3(0, 0.34, 5.7), velvet, ["PhotoCorner"])
	_add_box(photo, "PhotoBanquetteBack", Vector3(2.3, 0.86, 0.18), Vector3(0, 0.78, 5.34), velvet, ["PhotoCorner"])

	for privacy_pos: Dictionary in [
		{"name": "PrivacyLeft", "pos": Vector3(-6.1, 1.45, 1.2), "rot": 12.0},
		{"name": "PrivacyRight", "pos": Vector3(6.1, 1.45, 1.2), "rot": -12.0}
	]:
		var privacy := Node3D.new()
		privacy.name = String(privacy_pos["name"])
		privacy.position = privacy_pos["pos"]
		privacy.rotation_degrees.y = float(privacy_pos["rot"])
		privacy.add_to_group("PrivacyScreen", true)
		root.add_child(privacy)
		_add_box(privacy, "PrivacyFrameLeft", Vector3(0.12, 2.9, 0.12), Vector3(-0.92, 0, 0), metal, ["PrivacyScreen"])
		_add_box(privacy, "PrivacyFrameRight", Vector3(0.12, 2.9, 0.12), Vector3(0.92, 0, 0), metal, ["PrivacyScreen"])
		_add_box(privacy, "PrivacyFrameTop", Vector3(1.96, 0.12, 0.12), Vector3(0, 1.42, 0), metal, ["PrivacyScreen"])
		_add_box(privacy, "PrivacyVeil", Vector3(1.7, 2.4, 0.04), Vector3(0, 0.15, 0), pearl_glow, ["PrivacyScreen"])

	for tea_pos: Vector3 in [Vector3(-2.1, 0.52, 1.3), Vector3(2.1, 0.52, 1.3)]:
		_add_cylinder(root, "LuxuryTeaTop_%s" % str(tea_pos), 0.68, 0.68, 0.08, tea_pos, marble, ["TeaTableZone"])
		_add_cylinder(root, "LuxuryTeaLeg_%s" % str(tea_pos), 0.08, 0.08, 0.48, tea_pos - Vector3(0, 0.22, 0), metal, ["TeaTableZone"])
		_add_cylinder(root, "LuxuryTeaBase_%s" % str(tea_pos), 0.26, 0.26, 0.06, tea_pos - Vector3(0, 0.45, 0), metal, ["TeaTableZone"])

	for candle_pos: Vector3 in [
		Vector3(-5.1, 0.86, 0.9),
		Vector3(-5.25, 1.02, 1.15),
		Vector3(5.1, 0.86, 0.9),
		Vector3(5.25, 1.02, 1.15)
	]:
		_add_cylinder(root, "CandleBase_%s" % str(candle_pos), 0.08, 0.08, 0.34, candle_pos, metal, ["CandleDecor"])
		_add_sphere(root, "CandleGlow_%s" % str(candle_pos), 0.1, candle_pos + Vector3(0, 0.24, 0), amber_glow, ["CandleDecor"])

	_add_omni(root, "MemoryAura", Vector3(0, 2.8, -0.3), Color(1.0, 0.78, 0.7, 1.0), 1.15, 8.6, ["CenterMemoryStand"])
	_add_omni(root, "LoungeAuraLeft", Vector3(-3.6, 1.8, 3.4), Color(0.98, 0.5, 0.76, 1.0), 0.85, 5.2, ["CoupleSofaLeft"])
	_add_omni(root, "LoungeAuraRight", Vector3(3.6, 1.8, 3.4), Color(0.98, 0.5, 0.76, 1.0), 0.85, 5.2, ["CoupleSofaRight"])
	_add_omni(root, "PhotoAura", Vector3(0, 2.3, 5.4), Color(1.0, 0.72, 0.84, 1.0), 0.9, 5.8, ["PhotoCorner"])

func _build_cp_lounge(parent: Node3D, seat_material: Material, base_material: Material, trim_material: Material, is_left: bool) -> void:
	_add_box(parent, "LuxuryLoveseatSeat", Vector3(2.5, 0.48, 1.0), Vector3(0, 0.35, 0), seat_material, ["CoupleSofaLeft" if is_left else "CoupleSofaRight"])
	_add_box(parent, "LuxuryLoveseatBack", Vector3(2.5, 0.94, 0.18), Vector3(0, 0.82, -0.4), seat_material, ["CoupleSofaLeft" if is_left else "CoupleSofaRight"])
	_add_box(parent, "LuxuryLoveseatBase", Vector3(2.7, 0.12, 1.2), Vector3(0, 0.06, 0), base_material, ["CoupleSofaLeft" if is_left else "CoupleSofaRight"])
	_add_box(parent, "LuxuryChaiseSeat", Vector3(1.1, 0.4, 1.7), Vector3(1.22 if is_left else -1.22, 0.28, 0.42), seat_material, ["CoupleSofaLeft" if is_left else "CoupleSofaRight"])
	_add_box(parent, "LuxuryChaiseBack", Vector3(0.18, 0.78, 1.55), Vector3(1.65 if is_left else -1.65, 0.64, 0.42), seat_material, ["CoupleSofaLeft" if is_left else "CoupleSofaRight"])
	_add_cylinder(parent, "LuxurySideTableTop", 0.42, 0.42, 0.08, Vector3(-1.12 if is_left else 1.12, 0.54, -1.1), base_material, ["TeaTableZone"])
	_add_cylinder(parent, "LuxurySideTableLeg", 0.06, 0.06, 0.46, Vector3(-1.12 if is_left else 1.12, 0.3, -1.1), trim_material, ["TeaTableZone"])
	_add_cylinder(parent, "LuxurySideTableBase", 0.2, 0.2, 0.05, Vector3(-1.12 if is_left else 1.12, 0.05, -1.1), trim_material, ["TeaTableZone"])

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
