@tool
extends "res://src/scenes/SceneSpecV2Base.gd"

const ROUTE: String = "social_room_20"
const TEX_MARBLE_DIFF := "res://assets/third_party/polyhaven/marble_01/marble_01_diff_1k.jpg"
const TEX_MARBLE_NORM := "res://assets/third_party/polyhaven/marble_01/marble_01_nor_gl_1k.jpg"
const TEX_MARBLE_ROUGH := "res://assets/third_party/polyhaven/marble_01/marble_01_rough_1k.jpg"
const TEX_METAL_DIFF := "res://assets/third_party/polyhaven/metal_plate/metal_plate_diff_4k.jpg"
const TEX_METAL_NORM := "res://assets/third_party/polyhaven/metal_plate/metal_plate_nor_gl_4k.jpg"
const TEX_METAL_ROUGH := "res://assets/third_party/polyhaven/metal_plate/metal_plate_rough_4k.jpg"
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
	_relax_overhead_blockers()
	_apply_scene_atmosphere()
	_apply_material_overrides()
	apply_v2_spec()
	_apply_scene_camera()

func get_camera_frame() -> Dictionary:
	return {
		"position": Vector3(0.0, 8.0, 14.9),
		"focus_node": "StageInner",
		"look_at": Vector3(0.0, 2.2, -1.1),
		"fov": 52.0
	}

func get_material_overrides() -> Array[Dictionary]:
	return [
		{
			"material_key": "social_stage_metal",
			"match": {"prefixes": ["Stage", "MicStand", "GiftDisplay", "GuildWall", "TrophyStand"]},
			"material": {
				"albedo": TEX_METAL_DIFF,
				"normal": TEX_METAL_NORM,
				"roughness_texture": TEX_METAL_ROUGH,
				"roughness": 0.26,
				"metallic": 0.86,
				"metallic_specular": 0.88,
				"uv1_scale": Vector3(1.5, 1.5, 1.5),
				"albedo_color": Color(0.92, 0.72, 0.58, 1.0),
				"emission": Color(0.16, 0.08, 0.14, 1.0),
				"emission_energy": 0.22
			}
		},
		{
			"material_key": "social_lux_leather",
			"match": {
				"prefixes": ["Sofa", "VipBooth"],
				"path_contains": ["SeatingRing/Sofa", "LuxuryPass/VipBooth"]
			},
			"material": {
				"albedo": TEX_VELVET_DIFF,
				"normal": TEX_VELVET_NORM,
				"roughness_texture": TEX_VELVET_ROUGH,
				"roughness": 0.46,
				"metallic": 0.02,
				"uv1_scale": Vector3(1.2, 1.2, 1.2),
				"albedo_color": Color(0.66, 0.48, 0.56, 1.0)
			}
		},
		{
			"material_key": "social_marble_shell",
			"match": {"prefixes": ["RoomShell", "BackScreen", "Speaker", "Jukebox", "GameDesk", "Portal"]},
			"material": {
				"albedo": TEX_MARBLE_DIFF,
				"normal": TEX_MARBLE_NORM,
				"roughness_texture": TEX_MARBLE_ROUGH,
				"roughness": 0.34,
				"metallic": 0.08,
				"uv1_scale": Vector3(2.2, 2.2, 2.2),
				"albedo_color": Color(0.84, 0.82, 0.9, 1.0)
			}
		}
	]

func get_scene_spec() -> Dictionary:
	return {
		"required_groups": [
			"StageZone",
			"SofaRing",
			"BackDisplay",
			"GiftShowcase",
			"MusicCorner",
			"GameCorner",
			"EntryPortal",
			"AmbientDecor"
		],
		"group_rules": {
			"StageZone": {"prefixes": ["Stage", "MicStand"]},
			"SofaRing": {"prefixes": ["SeatingRing", "Sofa"]},
			"BackDisplay": {"prefixes": ["BackScreen", "Speaker"]},
			"GiftShowcase": {"prefixes": ["GiftDisplay", "GuildWall", "TrophyStand"]},
			"MusicCorner": {"prefixes": ["Jukebox"]},
			"GameCorner": {"prefixes": ["GameDesk"]},
			"EntryPortal": {"prefixes": ["Portal", "DoorGlow"]},
			"AmbientDecor": {"prefixes": ["RoomShell", "Decor", "Lamp", "CenterGlow", "MoonLight", "FeaturePods"]}
		},
		"required_checks": [
			{"label": "center stage", "prefixes": ["StageOuter", "StageInner", "MicStand"]},
			{"label": "sofa ring", "prefixes": ["SeatingRing", "SofaNorth", "SofaSouth"]},
			{"label": "back display", "prefixes": ["BackScreen", "SpeakerLeft", "SpeakerRight"]},
			{"label": "gift showcase", "prefixes": ["GiftDisplay", "GuildWall"]},
			{"label": "music and game corners", "prefixes": ["Jukebox", "GameDesk"]}
		]
	}

func _build_luxury_pass() -> void:
	if has_node("LuxuryPass"):
		return

	var root := Node3D.new()
	root.name = "LuxuryPass"
	add_child(root)

	var metal := _get_or_build_material("social_stage_metal", {
		"albedo": TEX_METAL_DIFF,
		"normal": TEX_METAL_NORM,
		"roughness_texture": TEX_METAL_ROUGH,
		"roughness": 0.24,
		"metallic": 0.88,
		"metallic_specular": 0.9,
		"uv1_scale": Vector3(1.25, 1.25, 1.25),
		"albedo_color": Color(0.92, 0.73, 0.58, 1.0),
		"emission": Color(0.12, 0.06, 0.12, 1.0),
		"emission_energy": 0.18
	})
	var leather := _get_or_build_material("social_lux_leather", {
		"albedo": TEX_VELVET_DIFF,
		"normal": TEX_VELVET_NORM,
		"roughness_texture": TEX_VELVET_ROUGH,
		"roughness": 0.42,
		"metallic": 0.02,
		"uv1_scale": Vector3(1.0, 1.0, 1.0),
		"albedo_color": Color(0.68, 0.5, 0.58, 1.0)
	})
	var marble := _get_or_build_material("social_marble_shell", {
		"albedo": TEX_MARBLE_DIFF,
		"normal": TEX_MARBLE_NORM,
		"roughness_texture": TEX_MARBLE_ROUGH,
		"roughness": 0.3,
		"metallic": 0.06,
		"uv1_scale": Vector3(1.8, 1.8, 1.8),
		"albedo_color": Color(0.9, 0.88, 0.94, 1.0)
	})
	var glow_panel := _make_unshaded_material(Color(0.26, 0.22, 0.52, 0.48), Color(0.78, 0.48, 1.0, 1.0), 0.9, true)
	var cyan_glow := _make_unshaded_material(Color(0.42, 0.86, 1.0, 0.54), Color(0.42, 0.86, 1.0, 1.0), 1.1, true)
	var amber_glow := _make_unshaded_material(Color(1.0, 0.76, 0.38, 0.85), Color(1.0, 0.76, 0.38, 1.0), 1.2, true)
	var plum_glow := _make_unshaded_material(Color(0.52, 0.22, 0.66, 0.44), Color(0.8, 0.42, 1.0, 1.0), 0.82, true)

	_add_box(root, "BackDisplayFrame", Vector3(9.8, 4.8, 0.42), Vector3(0, 2.5, -4.9), metal, ["BackDisplay"])
	_add_box(root, "BackDisplayPanel", Vector3(8.6, 2.9, 0.16), Vector3(0, 2.7, -4.62), marble, ["BackDisplay"])
	_add_box(root, "BackDisplaySubPanel", Vector3(5.0, 0.42, 0.12), Vector3(0, 1.1, -4.58), cyan_glow, ["BackDisplay"])
	_add_box(root, "StageBackdropCrown", Vector3(10.6, 3.6, 0.22), Vector3(0, 5.0, -4.86), marble, ["BackDisplay", "AmbientDecor"])
	_add_box(root, "StageBackdropWingLeft", Vector3(2.2, 3.4, 0.18), Vector3(-4.6, 3.7, -4.74), marble, ["BackDisplay"])
	_add_box(root, "StageBackdropWingRight", Vector3(2.2, 3.4, 0.18), Vector3(4.6, 3.7, -4.74), marble, ["BackDisplay"])
	_add_box(root, "StageBackdropUpperWall", Vector3(10.6, 3.0, 0.14), Vector3(0, 6.0, -5.02), marble, ["BackDisplay", "AmbientDecor"])
	_add_box(root, "StageBackdropUpperGlow", Vector3(6.0, 0.68, 0.08), Vector3(0, 6.1, -4.86), glow_panel, ["BackDisplay"])
	_add_box(root, "StageBackdropHeader", Vector3(8.2, 0.18, 0.22), Vector3(0, 7.45, -4.82), amber_glow, ["BackDisplay"])
	_add_box(root, "GiftDisplayMarquee", Vector3(1.0, 3.8, 0.22), Vector3(5.0, 2.2, -1.9), amber_glow, ["GiftShowcase"])
	_add_box(root, "GameCornerTotem", Vector3(0.9, 2.9, 0.18), Vector3(5.55, 1.75, 0.8), cyan_glow, ["GameCorner"])
	_add_box(root, "MusicCornerTotem", Vector3(0.9, 2.9, 0.18), Vector3(-5.55, 1.75, 0.8), cyan_glow, ["MusicCorner"])

	_add_box(root, "EntryPortalFrameTop", Vector3(0.32, 0.28, 3.0), Vector3(-5.55, 2.55, 3.3), metal, ["EntryPortal"])
	_add_box(root, "EntryPortalFrameFront", Vector3(0.32, 2.8, 0.28), Vector3(-5.55, 1.2, 1.92), metal, ["EntryPortal"])
	_add_box(root, "EntryPortalFrameBack", Vector3(0.32, 2.8, 0.28), Vector3(-5.55, 1.2, 4.68), metal, ["EntryPortal"])
	_add_box(root, "EntryPortalGlowBand", Vector3(0.08, 2.2, 2.45), Vector3(-5.38, 1.35, 3.3), cyan_glow, ["EntryPortal"])
	_add_box(root, "CeilingCanopy", Vector3(9.2, 0.12, 2.2), Vector3(0, 8.9, -4.2), metal, ["AmbientDecor"])
	_add_box(root, "CeilingGlow", Vector3(7.2, 0.03, 1.2), Vector3(0, 8.84, -4.2), plum_glow, ["AmbientDecor"])
	_add_box(root, "CenterChandelierStem", Vector3(0.08, 2.2, 0.08), Vector3(0, 5.0, -1.0), metal, ["AmbientDecor"])
	_add_box(root, "CenterChandelierRing", Vector3(1.8, 0.06, 0.14), Vector3(0, 3.9, -1.0), amber_glow, ["AmbientDecor"])
	_add_box(root, "CenterChandelierRingB", Vector3(0.14, 0.06, 1.8), Vector3(0, 3.9, -1.0), amber_glow, ["AmbientDecor"])
	_add_box(root, "StageApronGlow", Vector3(4.8, 0.06, 0.24), Vector3(0, 0.14, 1.7), amber_glow, ["StageZone", "AmbientDecor"])
	_add_box(root, "FrontLoungeDeck", Vector3(7.8, 0.08, 1.8), Vector3(0, 0.12, 4.15), marble, ["SofaRing"])
	_add_box(root, "FrontLoungeGlow", Vector3(7.2, 0.03, 1.5), Vector3(0, 0.16, 4.15), plum_glow, ["AmbientDecor"])

	for column_pos: Vector3 in [
		Vector3(-4.85, 2.2, -2.6),
		Vector3(-4.85, 2.2, 2.4),
		Vector3(4.85, 2.2, -2.6),
		Vector3(4.85, 2.2, 2.4)
	]:
		_add_box(root, "AmbientDecorColumn_%s" % str(column_pos), Vector3(0.48, 4.4, 0.48), column_pos, metal, ["AmbientDecor"])
		_add_box(root, "AmbientDecorGlow_%s" % str(column_pos), Vector3(0.18, 3.9, 0.14), column_pos + Vector3(0, 0.0, 0.26), glow_panel, ["AmbientDecor"])

	for balcony_pos: Dictionary in [
		{"name": "BalconyLeft", "pos": Vector3(-6.7, 1.9, -0.2)},
		{"name": "BalconyRight", "pos": Vector3(6.7, 1.9, -0.2)}
	]:
		_add_box(root, "%sDeck" % balcony_pos["name"], Vector3(1.2, 0.18, 8.4), balcony_pos["pos"], marble, ["AmbientDecor", "SofaRing"])
		_add_box(root, "%sRail" % balcony_pos["name"], Vector3(0.14, 0.96, 8.1), balcony_pos["pos"] + Vector3(0.46 if balcony_pos["name"].contains("Left") else -0.46, 0.56, 0), metal, ["AmbientDecor"])

	for booth_pos: Dictionary in [
		{"name": "VipBoothLeft", "pos": Vector3(-4.35, 0.0, 2.6), "rot": 26.0},
		{"name": "VipBoothRight", "pos": Vector3(4.35, 0.0, 2.6), "rot": -26.0},
		{"name": "RearBoothLeft", "pos": Vector3(-3.8, 0.0, -0.85), "rot": 46.0},
		{"name": "RearBoothRight", "pos": Vector3(3.8, 0.0, -0.85), "rot": -46.0}
	]:
		var booth := Node3D.new()
		booth.name = String(booth_pos["name"])
		booth.position = booth_pos["pos"]
		booth.rotation_degrees.y = float(booth_pos["rot"])
		booth.add_to_group("SofaRing", true)
		root.add_child(booth)
		_add_box(booth, "SofaSeat", Vector3(2.4, 0.48, 1.1), Vector3(0, 0.34, 0), leather, ["SofaRing"])
		_add_box(booth, "SofaBack", Vector3(2.4, 0.9, 0.22), Vector3(0, 0.84, -0.46), leather, ["SofaRing"])
		_add_box(booth, "SofaBase", Vector3(2.6, 0.14, 1.3), Vector3(0, 0.05, 0), marble, ["SofaRing"])
		_add_cylinder(booth, "BoothTable", 0.56, 0.56, 0.1, Vector3(0, 0.48, -1.2), metal, ["SofaRing"])
		_add_omni(root, "VipBoothGlow_%s" % String(booth_pos["name"]), booth.position + Vector3(0, 1.4, -0.2), Color(0.96, 0.42, 0.84, 1.0), 0.7, 4.8, ["AmbientDecor"])

	for lounge_pos: Dictionary in [
		{"name": "FrontLoungeLeft", "pos": Vector3(-5.2, 0.0, 4.55), "rot": 18.0},
		{"name": "FrontLoungeRight", "pos": Vector3(5.2, 0.0, 4.55), "rot": -18.0}
	]:
		var lounge := Node3D.new()
		lounge.name = String(lounge_pos["name"])
		lounge.position = lounge_pos["pos"]
		lounge.rotation_degrees.y = float(lounge_pos["rot"])
		lounge.add_to_group("SofaRing", true)
		root.add_child(lounge)
		_add_box(lounge, "Seat", Vector3(2.0, 0.42, 0.92), Vector3(0, 0.3, 0), leather, ["SofaRing"])
		_add_box(lounge, "Back", Vector3(2.0, 0.82, 0.18), Vector3(0, 0.72, -0.36), leather, ["SofaRing"])
		_add_cylinder(lounge, "Table", 0.42, 0.42, 0.08, Vector3(0, 0.42, -1.02), metal, ["SofaRing"])

	for audience_pos: Dictionary in [
		{"name": "AudienceNorthLeft", "pos": Vector3(-2.15, 0.0, -3.4), "rot": 180.0},
		{"name": "AudienceNorthRight", "pos": Vector3(2.15, 0.0, -3.4), "rot": 180.0}
	]:
		var audience := Node3D.new()
		audience.name = String(audience_pos["name"])
		audience.position = audience_pos["pos"]
		audience.rotation_degrees.y = float(audience_pos["rot"])
		audience.add_to_group("SofaRing", true)
		root.add_child(audience)
		_add_box(audience, "Seat", Vector3(2.2, 0.42, 0.98), Vector3(0, 0.3, 0), leather, ["SofaRing"])
		_add_box(audience, "Back", Vector3(2.2, 0.84, 0.18), Vector3(0, 0.72, -0.38), leather, ["SofaRing"])
		_add_cylinder(audience, "Table", 0.36, 0.36, 0.08, Vector3(0, 0.4, -1.02), metal, ["SofaRing"])

	for y_pos: float in [1.35, 1.95, 2.55]:
		_add_box(root, "GiftShelf_%s" % str(y_pos), Vector3(1.55, 0.08, 0.32), Vector3(4.95, y_pos, -2.38), metal, ["GiftShowcase"])
		_add_box(root, "MusicShelf_%s" % str(y_pos), Vector3(1.55, 0.08, 0.32), Vector3(-4.95, y_pos, -2.38), metal, ["MusicCorner"])

	for item_pos: Vector3 in [
		Vector3(4.55, 1.52, -2.26),
		Vector3(5.25, 1.52, -2.26),
		Vector3(4.55, 2.12, -2.26),
		Vector3(5.25, 2.12, -2.26),
		Vector3(-4.55, 1.52, -2.26),
		Vector3(-5.25, 1.52, -2.26),
		Vector3(-4.55, 2.12, -2.26),
		Vector3(-5.25, 2.12, -2.26)
	]:
		_add_cylinder(root, "ShowcaseBottle_%s" % str(item_pos), 0.09, 0.09, 0.44, item_pos, amber_glow if item_pos.x > 0.0 else cyan_glow, ["GiftShowcase", "MusicCorner"])

	for arch_pos: Dictionary in [
		{"name": "StageFrameLeft", "pos": Vector3(-3.8, 2.5, -4.55)},
		{"name": "StageFrameRight", "pos": Vector3(3.8, 2.5, -4.55)}
	]:
		_add_box(root, "%sColumn" % arch_pos["name"], Vector3(0.28, 3.6, 0.24), arch_pos["pos"], metal, ["BackDisplay"])
		_add_box(root, "%sGlow" % arch_pos["name"], Vector3(0.12, 2.8, 0.08), arch_pos["pos"] + Vector3(0, 0, 0.14), amber_glow, ["BackDisplay"])

	for trim_name: Dictionary in [
		{"name": "StageNeonNorth", "size": Vector3(5.8, 0.05, 0.18), "pos": Vector3(0, 0.12, -3.4)},
		{"name": "StageNeonSouth", "size": Vector3(5.8, 0.05, 0.18), "pos": Vector3(0, 0.12, 3.55)},
		{"name": "StageNeonWest", "size": Vector3(0.18, 0.05, 6.8), "pos": Vector3(-5.6, 0.12, 0.1)},
		{"name": "StageNeonEast", "size": Vector3(0.18, 0.05, 6.8), "pos": Vector3(5.6, 0.12, 0.1)}
	]:
		_add_box(root, trim_name["name"], trim_name["size"], trim_name["pos"], amber_glow, ["AmbientDecor"])

	_add_omni(root, "StageAura", Vector3(0, 2.0, 0.1), Color(0.92, 0.44, 1.0, 1.0), 1.4, 10.0, ["AmbientDecor"])
	_add_omni(root, "BackDisplayAura", Vector3(0, 3.2, -4.0), Color(0.58, 0.76, 1.0, 1.0), 1.1, 9.0, ["BackDisplay"])
	_add_omni(root, "EntryAura", Vector3(0, 2.1, 4.0), Color(0.36, 0.88, 1.0, 1.0), 1.0, 7.5, ["EntryPortal"])
	_add_omni(root, "AudienceAuraLeft", Vector3(-4.2, 1.5, 2.8), Color(1.0, 0.52, 0.86, 1.0), 0.7, 5.2, ["AmbientDecor"])
	_add_omni(root, "AudienceAuraRight", Vector3(4.2, 1.5, 2.8), Color(1.0, 0.52, 0.86, 1.0), 0.7, 5.2, ["AmbientDecor"])
	_add_omni(root, "CeilingAura", Vector3(0, 4.4, -0.4), Color(0.86, 0.56, 1.0, 1.0), 1.0, 9.4, ["AmbientDecor"])

func _relax_overhead_blockers() -> void:
	var canopy := get_node_or_null("LuxuryPass/CeilingCanopy") as Node3D
	if canopy != null:
		canopy.visible = false

	var glow := get_node_or_null("LuxuryPass/CeilingGlow") as Node3D
	if glow != null:
		glow.visible = false

func _reshape_existing_core() -> void:
	for node_name: String in [
		"RoomShell/FrontLeftWall",
		"RoomShell/FrontRightWall",
		"FeaturePods/Portal",
		"Decor/TrophyStandA",
		"Decor/TrophyStandB",
		"LuxuryPass/StageBackdropUpperGlow"
	]:
		var node := get_node_or_null(node_name) as Node3D
		if node != null:
			node.visible = false

	for node_name: String in [
		"LuxuryPass/BackDisplaySubPanel",
		"LuxuryPass/FrontLoungeGlow",
		"LuxuryPass/GameCornerTotem",
		"LuxuryPass/MusicCornerTotem"
	]:
		var luxury_node := get_node_or_null(node_name) as Node3D
		if luxury_node != null:
			luxury_node.visible = false

	var jukebox := get_node_or_null("FeaturePods/Jukebox") as Node3D
	if jukebox != null:
		jukebox.position = Vector3(-5.35, 0.8, -1.9)
		jukebox.rotation_degrees.y = 28.0

	var game_desk := get_node_or_null("FeaturePods/GameDesk") as Node3D
	if game_desk != null:
		game_desk.position = Vector3(5.35, 0.8, -1.9)
		game_desk.rotation_degrees.y = -28.0

	var gift_display := get_node_or_null("FeaturePods/GiftDisplay") as Node3D
	if gift_display != null:
		gift_display.position = Vector3(4.4, 1.2, -3.45)

	var guild_wall := get_node_or_null("FeaturePods/GuildWall") as Node3D
	if guild_wall != null:
		guild_wall.position = Vector3(0.0, 2.05, -4.2)
		guild_wall.scale = Vector3(1.4, 1.3, 1.0)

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
			environment.tonemap_exposure = 1.05
			environment.glow_enabled = true
			environment.glow_intensity = 0.12

	if has_node("ThirdPartyLuxuryRig"):
		return

	var rig := Node3D.new()
	rig.name = "ThirdPartyLuxuryRig"
	add_child(rig)

	var packed := load(MODEL_CHANDELIER) as PackedScene
	if packed != null:
		for spec: Dictionary in [
			{"name": "StageChandelierLeft", "pos": Vector3(-2.85, 4.4, 0.8), "scale": Vector3(1.0, 1.0, 1.0)},
			{"name": "StageChandelierRight", "pos": Vector3(2.85, 4.4, 0.8), "scale": Vector3(1.0, 1.0, 1.0)}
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
