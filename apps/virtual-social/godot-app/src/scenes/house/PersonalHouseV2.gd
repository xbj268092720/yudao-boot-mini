@tool
extends "res://src/scenes/SceneSpecV2Base.gd"

const ROUTE: String = "personal_house"
const INDOOR_ROOF_TRANSPARENCY: float = 0.82
const TEX_WOOD_DIFF := "res://assets/third_party/polyhaven/wood_floor/wood_floor_diff_4k.jpg"
const TEX_WOOD_NORM := "res://assets/third_party/polyhaven/wood_floor/wood_floor_nor_gl_4k.jpg"
const TEX_WOOD_ROUGH := "res://assets/third_party/polyhaven/wood_floor/wood_floor_rough_4k.jpg"
const TEX_MARBLE_DIFF := "res://assets/third_party/polyhaven/marble_01/marble_01_diff_1k.jpg"
const TEX_MARBLE_NORM := "res://assets/third_party/polyhaven/marble_01/marble_01_nor_gl_1k.jpg"
const TEX_MARBLE_ROUGH := "res://assets/third_party/polyhaven/marble_01/marble_01_rough_1k.jpg"
const TEX_LEATHER_DIFF := "res://assets/third_party/polyhaven/leather_white/leather_white_diff_1k.jpg"
const TEX_LEATHER_NORM := "res://assets/third_party/polyhaven/leather_white/leather_white_nor_gl_1k.jpg"
const TEX_LEATHER_ROUGH := "res://assets/third_party/polyhaven/leather_white/leather_white_rough_1k.jpg"
const TEX_ROOF_DIFF := "res://assets/third_party/polyhaven/roof_tiles/roof_tiles_diff_1k.jpg"
const TEX_ROOF_NORM := "res://assets/third_party/polyhaven/roof_tiles/roof_tiles_nor_gl_1k.jpg"
const TEX_ROOF_ROUGH := "res://assets/third_party/polyhaven/roof_tiles/roof_tiles_rough_1k.jpg"
const TEX_GRASS_DIFF := "res://assets/third_party/polyhaven/grass_concrete_pavement/grass_concrete_pavement_diff_1k.jpg"
const TEX_GRASS_NORM := "res://assets/third_party/polyhaven/grass_concrete_pavement/grass_concrete_pavement_nor_gl_1k.jpg"
const TEX_GRASS_ROUGH := "res://assets/third_party/polyhaven/grass_concrete_pavement/grass_concrete_pavement_rough_1k.jpg"
const TEX_VELVET_DIFF := "res://assets/third_party/polyhaven/velour_velvet/velour_velvet_diff_1k.jpg"
const TEX_VELVET_NORM := "res://assets/third_party/polyhaven/velour_velvet/velour_velvet_nor_gl_1k.jpg"
const TEX_VELVET_ROUGH := "res://assets/third_party/polyhaven/velour_velvet/velour_velvet_rough_1k.jpg"
const HDR_WARM_BAR := "res://assets/third_party/polyhaven/warm_bar/warm_bar_1k.hdr"
const MODEL_DISPLAY_SHELVES := "res://assets/third_party/polyhaven/wooden_display_shelves_01/wooden_display_shelves_01_1k.gltf"

@export var preview_indoor_mode: bool = false

func get_route() -> String:
	return ROUTE

func _ready() -> void:
	super._ready()
	_build_luxury_pass()
	_reshape_existing_core()
	_apply_third_party_props()
	_apply_scene_atmosphere()
	_apply_material_overrides()
	apply_v2_spec()
	_apply_scene_camera()
	_apply_roof_preview()

func get_camera_frame() -> Dictionary:
	return {
		"position": Vector3(18.4, 12.8, 20.8),
		"look_at": Vector3(2.0, 1.8, 1.4),
		"fov": 50.0
	}

func get_material_overrides() -> Array[Dictionary]:
	return [
		{
			"material_key": "house_wood",
			"match": {
				"prefixes": ["GroundPlate", "YardPath", "KitchenIsland", "Desk", "PantryShelf", "GardenBed", "TerraceDeck", "GardenPergola", "OutdoorBench"],
				"path_contains": ["LuxuryPass/OutdoorLounge", "LuxuryPass/Terrace", "LuxuryPass/Garden"]
			},
			"material": {
				"albedo": TEX_WOOD_DIFF,
				"normal": TEX_WOOD_NORM,
				"roughness_texture": TEX_WOOD_ROUGH,
				"roughness": 0.54,
				"metallic": 0.04,
				"uv1_scale": Vector3(2.6, 2.6, 2.6),
				"albedo_color": Color(0.8, 0.72, 0.62, 1.0)
			}
		},
		{
			"material_key": "house_soft_velvet",
			"match": {
				"prefixes": ["Bed", "PorchPoufs", "PetMat", "LivingSofa", "BedroomBench", "OutdoorPouf"],
				"path_contains": ["LuxuryPass/IndoorLounge", "LuxuryPass/BedroomSuite", "LuxuryPass/PetRetreat"]
			},
			"material": {
				"albedo": TEX_VELVET_DIFF,
				"normal": TEX_VELVET_NORM,
				"roughness_texture": TEX_VELVET_ROUGH,
				"roughness": 0.48,
				"metallic": 0.02,
				"uv1_scale": Vector3(1.05, 1.05, 1.05),
				"albedo_color": Color(0.9, 0.82, 0.74, 1.0)
			}
		},
		{
			"material_key": "house_marble_shell",
			"match": {
				"prefixes": ["Island", "BedroomBackWall", "BedroomSideWall", "KitchenWall", "BedroomCanopy", "BedroomRail", "GardenVeil", "KitchenTower", "FireplaceWall", "DisplayWall"],
				"path_contains": ["LuxuryPass/HouseShell", "LuxuryPass/IndoorLounge", "LuxuryPass/BedroomSuite"]
			},
			"material": {
				"albedo": TEX_MARBLE_DIFF,
				"normal": TEX_MARBLE_NORM,
				"roughness_texture": TEX_MARBLE_ROUGH,
				"roughness": 0.34,
				"metallic": 0.08,
				"uv1_scale": Vector3(1.8, 1.8, 1.8),
				"albedo_color": Color(0.92, 0.9, 0.84, 1.0)
			}
		},
		{
			"material_key": "house_roof_tiles",
			"match": {
				"prefixes": ["RoofWing", "RoofBridge", "RoofGable"],
				"path_contains": ["LuxuryPass/RoofMass"]
			},
			"material": {
				"albedo": TEX_ROOF_DIFF,
				"normal": TEX_ROOF_NORM,
				"roughness_texture": TEX_ROOF_ROUGH,
				"roughness": 0.52,
				"metallic": 0.04,
				"uv1_scale": Vector3(2.8, 2.8, 2.8),
				"albedo_color": Color(0.62, 0.46, 0.38, 1.0)
			}
		},
		{
			"material_key": "house_landscape_paver",
			"match": {
				"prefixes": ["Lawn", "GardenCourt", "GardenWalk", "StepPlate"],
				"path_contains": ["LuxuryPass/Landscape", "LuxuryPass/Courtyard"]
			},
			"material": {
				"albedo": TEX_GRASS_DIFF,
				"normal": TEX_GRASS_NORM,
				"roughness_texture": TEX_GRASS_ROUGH,
				"roughness": 0.72,
				"metallic": 0.02,
				"uv1_scale": Vector3(2.4, 2.4, 2.4),
				"albedo_color": Color(0.86, 0.84, 0.78, 1.0)
			}
		}
	]

func get_scene_spec() -> Dictionary:
	return {
		"required_groups": [
			"HouseShell",
			"RoofLayer",
			"BedroomZone",
			"LivingZone",
			"KitchenZone",
			"StorageZone",
			"GardenPlots",
			"YardDecor",
			"PetZone"
		],
		"group_rules": {
			"HouseShell": {"prefixes": ["Island", "GroundPlate", "Lawn", "BedroomBackWall", "BedroomSideWall", "KitchenWall", "Fence", "FrontFacade", "RearFacade", "WestFacade", "EastFacade", "FireplaceWall", "DisplayWall"]},
			"RoofLayer": {"prefixes": ["BedroomCanopy", "BedroomRail", "RoofWing", "RoofBridge", "RoofGable", "PetHouseRoof"]},
			"BedroomZone": {"prefixes": ["Bed", "Bedroom", "Desk"]},
			"LivingZone": {"prefixes": ["PorchPoufs", "LivingSofa", "LivingCoffee", "GardenPergola", "OutdoorBench", "OutdoorTable"]},
			"KitchenZone": {"prefixes": ["KitchenIsland", "KitchenBowls", "KitchenPlant", "KitchenTower", "KitchenShelf"]},
			"StorageZone": {"prefixes": ["PantryShelf", "DisplayWall", "BedroomWardrobe"]},
			"GardenPlots": {"prefixes": ["GardenBed", "GardenA", "GardenB", "GardenC", "GardenD"]},
			"YardDecor": {"prefixes": ["YardPath", "PalmTree", "GardenLamp", "GardenVeil", "GardenCourt", "GardenWalk", "StepPlate", "TerraceDeck", "Lantern"]},
			"PetZone": {"prefixes": ["PetMat", "PetToyGlow", "PetHouse", "PetBowl"]}
		},
		"required_checks": [
			{"label": "house shell", "prefixes": ["GroundPlate", "BedroomBackWall", "KitchenWall"]},
			{"label": "roof layer", "prefixes": ["BedroomCanopy", "BedroomRail"]},
			{"label": "bedroom furniture", "prefixes": ["Bed", "BedroomRug"]},
			{"label": "kitchen assets", "prefixes": ["KitchenIsland", "PantryShelf"]},
			{"label": "garden plots", "prefixes": ["GardenBedA", "GardenBedB", "GardenBedC", "GardenBedD"]},
			{"label": "pet corner", "prefixes": ["PetMat", "PetToyGlow"]}
		]
	}

func set_indoor_preview(enabled: bool) -> void:
	preview_indoor_mode = enabled
	_apply_roof_preview()

func _build_luxury_pass() -> void:
	if has_node("LuxuryPass"):
		return

	var root := Node3D.new()
	root.name = "LuxuryPass"
	add_child(root)

	var wood := _get_or_build_material("house_wood", {
		"albedo": TEX_WOOD_DIFF,
		"normal": TEX_WOOD_NORM,
		"roughness_texture": TEX_WOOD_ROUGH,
		"roughness": 0.5,
		"metallic": 0.04,
		"uv1_scale": Vector3(2.2, 2.2, 2.2),
		"albedo_color": Color(0.8, 0.7, 0.58, 1.0)
	})
	var velvet := _get_or_build_material("house_soft_velvet", {
		"albedo": TEX_VELVET_DIFF,
		"normal": TEX_VELVET_NORM,
		"roughness_texture": TEX_VELVET_ROUGH,
		"roughness": 0.5,
		"metallic": 0.02,
		"uv1_scale": Vector3(1.0, 1.0, 1.0),
		"albedo_color": Color(0.92, 0.82, 0.72, 1.0)
	})
	var marble := _get_or_build_material("house_marble_shell", {
		"albedo": TEX_MARBLE_DIFF,
		"normal": TEX_MARBLE_NORM,
		"roughness_texture": TEX_MARBLE_ROUGH,
		"roughness": 0.3,
		"metallic": 0.1,
		"uv1_scale": Vector3(1.6, 1.6, 1.6),
		"albedo_color": Color(0.93, 0.9, 0.84, 1.0)
	})
	var roof := _get_or_build_material("house_roof_tiles", {
		"albedo": TEX_ROOF_DIFF,
		"normal": TEX_ROOF_NORM,
		"roughness_texture": TEX_ROOF_ROUGH,
		"roughness": 0.54,
		"metallic": 0.04,
		"uv1_scale": Vector3(2.6, 2.6, 2.6),
		"albedo_color": Color(0.6, 0.45, 0.38, 1.0)
	})
	var garden := _get_or_build_material("house_landscape_paver", {
		"albedo": TEX_GRASS_DIFF,
		"normal": TEX_GRASS_NORM,
		"roughness_texture": TEX_GRASS_ROUGH,
		"roughness": 0.76,
		"metallic": 0.02,
		"uv1_scale": Vector3(2.2, 2.2, 2.2),
		"albedo_color": Color(0.84, 0.82, 0.76, 1.0)
	})
	var warm_glow := _make_unshaded_material(Color(1.0, 0.82, 0.62, 0.88), Color(1.0, 0.82, 0.62, 1.0), 1.0, true)
	var soft_glass := _make_unshaded_material(Color(0.98, 0.92, 0.82, 0.42), Color(1.0, 0.86, 0.72, 1.0), 0.55, true)

	var landscape := Node3D.new()
	landscape.name = "LandscapeSuite"
	root.add_child(landscape)
	_add_box(landscape, "GardenCourt", Vector3(17.8, 0.18, 14.8), Vector3(1.8, -0.06, 1.5), garden, ["HouseShell", "YardDecor"])
	_add_box(landscape, "TerraceDeck", Vector3(13.6, 0.2, 9.8), Vector3(1.6, 0.08, 0.55), wood, ["HouseShell", "LivingZone"])
	_add_box(landscape, "StepPlateNorth", Vector3(7.2, 0.08, 1.2), Vector3(1.5, 0.02, 5.45), marble, ["YardDecor"])
	_add_box(landscape, "StepPlateSouth", Vector3(7.2, 0.08, 1.0), Vector3(1.5, 0.02, -4.35), marble, ["YardDecor"])
	_add_box(landscape, "GardenWalkMain", Vector3(2.4, 0.06, 6.2), Vector3(-3.6, 0.04, 2.2), garden, ["YardDecor"])
	_add_box(landscape, "GardenWalkSide", Vector3(6.6, 0.06, 1.8), Vector3(5.9, 0.04, 2.25), garden, ["YardDecor"])
	_add_box(landscape, "GardenParterreNorth", Vector3(3.6, 0.12, 2.2), Vector3(6.2, 0.08, 4.6), marble, ["GardenPlots", "YardDecor"])
	_add_box(landscape, "GardenParterreSouth", Vector3(3.6, 0.12, 2.2), Vector3(6.2, 0.08, -2.2), marble, ["GardenPlots", "YardDecor"])

	var roof_mass := Node3D.new()
	roof_mass.name = "RoofMass"
	root.add_child(roof_mass)
	var roof_left := _add_box(roof_mass, "RoofWingLeft", Vector3(3.5, 0.22, 6.9), Vector3(-2.9, 5.0, -1.15), roof, ["RoofLayer", "HouseShell"])
	roof_left.rotation_degrees.z = -24.0
	var roof_right := _add_box(roof_mass, "RoofWingRight", Vector3(3.5, 0.22, 6.9), Vector3(6.5, 5.0, -1.15), roof, ["RoofLayer", "HouseShell"])
	roof_right.rotation_degrees.z = 24.0
	var roof_bridge := _add_box(roof_mass, "RoofBridge", Vector3(0.72, 0.16, 6.5), Vector3(1.8, 6.15, -1.05), roof, ["RoofLayer", "HouseShell"])
	roof_bridge.rotation_degrees.x = 2.0
	var roof_gable_front := _add_box(roof_mass, "RoofGableFront", Vector3(3.8, 0.58, 0.18), Vector3(1.8, 4.92, 2.8), marble, ["RoofLayer", "HouseShell"])
	roof_gable_front.rotation_degrees.x = 16.0
	var roof_gable_back := _add_box(roof_mass, "RoofGableBack", Vector3(3.8, 0.58, 0.18), Vector3(1.8, 4.92, -4.32), marble, ["RoofLayer", "HouseShell"])
	roof_gable_back.rotation_degrees.x = -16.0

	var house_shell := Node3D.new()
	house_shell.name = "HouseShellSuite"
	root.add_child(house_shell)
	_add_box(house_shell, "FrontFacadeFrame", Vector3(11.6, 4.2, 0.28), Vector3(1.8, 2.2, 4.55), marble, ["HouseShell"])
	_add_box(house_shell, "RearFacadeFrame", Vector3(11.6, 4.2, 0.28), Vector3(1.8, 2.2, -4.65), marble, ["HouseShell"])
	_add_box(house_shell, "WestFacadeFrame", Vector3(0.28, 4.2, 8.7), Vector3(-3.95, 2.2, -0.05), marble, ["HouseShell"])
	_add_box(house_shell, "EastFacadeFrame", Vector3(0.28, 4.2, 8.7), Vector3(7.55, 2.2, -0.05), marble, ["HouseShell"])
	_add_box(house_shell, "GalleryScreenWest", Vector3(0.12, 2.6, 5.8), Vector3(-3.72, 1.65, -0.4), soft_glass, ["HouseShell", "StorageZone"])
	_add_box(house_shell, "GalleryScreenEast", Vector3(0.12, 2.6, 5.8), Vector3(7.32, 1.65, -0.4), soft_glass, ["HouseShell", "StorageZone"])
	_add_box(house_shell, "DisplayWall", Vector3(2.0, 2.6, 0.18), Vector3(6.5, 1.7, 2.7), marble, ["StorageZone", "HouseShell"])
	_add_box(house_shell, "FireplaceWall", Vector3(2.6, 2.2, 0.26), Vector3(-2.4, 1.6, 1.0), marble, ["LivingZone", "HouseShell"])
	_add_box(house_shell, "EntryFrameTop", Vector3(3.6, 0.18, 0.22), Vector3(1.8, 2.7, 4.44), marble, ["HouseShell"])
	_add_box(house_shell, "EntryFrameLeft", Vector3(0.22, 2.6, 0.22), Vector3(0.02, 1.36, 4.44), marble, ["HouseShell"])
	_add_box(house_shell, "EntryFrameRight", Vector3(0.22, 2.6, 0.22), Vector3(3.58, 1.36, 4.44), marble, ["HouseShell"])

	var outdoor := Node3D.new()
	outdoor.name = "OutdoorLounge"
	root.add_child(outdoor)
	_add_box(outdoor, "GardenPergolaLeft", Vector3(0.18, 3.2, 0.18), Vector3(-2.8, 1.6, 5.1), wood, ["YardDecor", "LivingZone"])
	_add_box(outdoor, "GardenPergolaRight", Vector3(0.18, 3.2, 0.18), Vector3(1.2, 1.6, 5.1), wood, ["YardDecor", "LivingZone"])
	_add_box(outdoor, "GardenPergolaBackLeft", Vector3(0.18, 3.2, 0.18), Vector3(-2.8, 1.6, 2.9), wood, ["YardDecor", "LivingZone"])
	_add_box(outdoor, "GardenPergolaBackRight", Vector3(0.18, 3.2, 0.18), Vector3(1.2, 1.6, 2.9), wood, ["YardDecor", "LivingZone"])
	_add_box(outdoor, "GardenPergolaBeam", Vector3(4.2, 0.18, 2.5), Vector3(-0.8, 3.18, 4.0), wood, ["YardDecor", "LivingZone"])
	_add_box(outdoor, "GardenPergolaCanopy", Vector3(3.8, 0.06, 2.2), Vector3(-0.8, 3.08, 4.0), soft_glass, ["YardDecor", "LivingZone"])
	_build_house_sofa(outdoor, "OutdoorBench", Vector3(-0.75, 0.0, 4.1), velvet, marble, true, ["LivingZone", "YardDecor"])
	_add_cylinder(outdoor, "OutdoorTableTop", 0.7, 0.7, 0.08, Vector3(0.4, 0.58, 4.15), marble, ["LivingZone", "YardDecor"])
	_add_cylinder(outdoor, "OutdoorTableLeg", 0.08, 0.08, 0.52, Vector3(0.4, 0.32, 4.15), wood, ["LivingZone", "YardDecor"])
	_add_cylinder(outdoor, "OutdoorTableBase", 0.26, 0.26, 0.06, Vector3(0.4, 0.06, 4.15), wood, ["LivingZone", "YardDecor"])
	_add_box(outdoor, "OutdoorChaiseSeat", Vector3(2.1, 0.34, 0.86), Vector3(5.35, 0.28, 4.2), velvet, ["LivingZone", "YardDecor"])
	_add_box(outdoor, "OutdoorChaiseBack", Vector3(2.1, 0.68, 0.18), Vector3(5.35, 0.62, 3.9), velvet, ["LivingZone", "YardDecor"])
	_add_cylinder(outdoor, "OutdoorChaiseTableTop", 0.38, 0.38, 0.06, Vector3(6.7, 0.46, 4.25), marble, ["LivingZone", "YardDecor"])
	_add_box(outdoor, "EntryWaterMirror", Vector3(5.4, 0.04, 1.8), Vector3(1.8, 0.06, 5.35), soft_glass, ["YardDecor"])
	_add_box(outdoor, "EntryWaterGlow", Vector3(4.8, 0.03, 1.3), Vector3(1.8, 0.08, 5.35), warm_glow, ["YardDecor"])

	var indoor := Node3D.new()
	indoor.name = "IndoorLounge"
	root.add_child(indoor)
	_build_house_sofa(indoor, "LivingSofa", Vector3(-0.55, 0.0, 0.85), velvet, marble, false, ["LivingZone"])
	_add_box(indoor, "LivingCoffeeTop", Vector3(1.8, 0.08, 0.92), Vector3(1.65, 0.54, 0.88), marble, ["LivingZone"])
	_add_box(indoor, "LivingCoffeeBase", Vector3(1.9, 0.12, 1.0), Vector3(1.65, 0.08, 0.88), wood, ["LivingZone"])
	_add_box(indoor, "LivingConsole", Vector3(2.4, 0.72, 0.52), Vector3(-2.55, 0.42, 1.72), wood, ["LivingZone", "StorageZone"])
	_add_box(indoor, "LivingConsoleTop", Vector3(2.46, 0.08, 0.58), Vector3(-2.55, 0.78, 1.72), marble, ["LivingZone", "StorageZone"])
	_add_box(indoor, "KitchenTower", Vector3(1.2, 2.5, 1.1), Vector3(5.65, 1.28, -0.8), marble, ["KitchenZone", "StorageZone"])
	_add_box(indoor, "KitchenShelfBridge", Vector3(2.1, 0.12, 0.6), Vector3(4.9, 2.15, -2.35), wood, ["KitchenZone", "StorageZone"])
	_add_box(indoor, "KitchenShelfGlow", Vector3(1.92, 0.04, 0.48), Vector3(4.9, 2.18, -2.35), warm_glow, ["KitchenZone", "StorageZone"])
	_add_box(indoor, "KitchenBackSplash", Vector3(2.8, 1.2, 0.08), Vector3(4.85, 1.45, -2.6), marble, ["KitchenZone"])

	var bedroom := Node3D.new()
	bedroom.name = "BedroomSuite"
	root.add_child(bedroom)
	_add_box(bedroom, "BedroomBenchSeat", Vector3(1.8, 0.42, 0.7), Vector3(-0.7, 0.34, -1.55), velvet, ["BedroomZone"])
	_add_box(bedroom, "BedroomBenchBase", Vector3(1.95, 0.1, 0.82), Vector3(-0.7, 0.06, -1.55), marble, ["BedroomZone"])
	_add_box(bedroom, "BedroomWardrobe", Vector3(1.8, 2.6, 0.7), Vector3(-3.2, 1.3, -1.5), marble, ["BedroomZone", "StorageZone"])
	_add_box(bedroom, "BedroomWardrobeGlow", Vector3(1.6, 0.04, 0.42), Vector3(-3.2, 1.98, -1.18), warm_glow, ["BedroomZone", "StorageZone"])
	_add_box(bedroom, "BedroomHeadboardFrame", Vector3(3.0, 1.8, 0.16), Vector3(0.1, 1.46, -3.18), marble, ["BedroomZone"])
	_add_box(bedroom, "BedroomHeadboardGlow", Vector3(2.46, 1.1, 0.06), Vector3(0.1, 1.42, -3.06), warm_glow, ["BedroomZone"])

	var pet := Node3D.new()
	pet.name = "PetRetreat"
	root.add_child(pet)
	_add_box(pet, "PetHouseBase", Vector3(1.6, 0.2, 1.3), Vector3(4.5, 0.12, 4.6), wood, ["PetZone"])
	_add_box(pet, "PetHouseBack", Vector3(1.6, 1.05, 0.14), Vector3(4.5, 0.62, 4.05), wood, ["PetZone"])
	_add_box(pet, "PetHouseRoof", Vector3(1.85, 0.12, 1.45), Vector3(4.5, 1.12, 4.6), roof, ["PetZone", "RoofLayer"])
	_add_cylinder(pet, "PetBowl", 0.22, 0.22, 0.08, Vector3(5.35, 0.12, 4.55), marble, ["PetZone"])

	for lamp_pos: Vector3 in [
		Vector3(-3.2, 1.9, 4.2),
		Vector3(6.6, 1.9, 4.2),
		Vector3(-3.2, 1.9, -3.2),
		Vector3(6.6, 1.9, -3.2)
	]:
		_add_sphere(root, "LanternBulb_%s" % str(lamp_pos), 0.14, lamp_pos, warm_glow, ["YardDecor"])
		_add_omni(root, "LanternLight_%s" % str(lamp_pos), lamp_pos, Color(1.0, 0.82, 0.66, 1.0), 0.75, 4.8, ["YardDecor"])

	_add_omni(root, "LivingAura", Vector3(1.2, 2.35, 0.9), Color(1.0, 0.84, 0.72, 1.0), 1.1, 7.2, ["LivingZone"])
	_add_omni(root, "BedroomAura", Vector3(-1.2, 2.1, -1.6), Color(1.0, 0.78, 0.68, 1.0), 0.9, 6.0, ["BedroomZone"])
	_add_omni(root, "KitchenAura", Vector3(4.6, 2.1, -0.9), Color(1.0, 0.86, 0.74, 1.0), 0.85, 5.8, ["KitchenZone"])

func _apply_roof_preview() -> void:
	var roof_nodes: Array[Node] = get_tree().get_nodes_in_group("RoofLayer")
	for roof_node: Node in roof_nodes:
		var visual: GeometryInstance3D = roof_node as GeometryInstance3D
		if visual != null:
			visual.visible = not preview_indoor_mode
			visual.transparency = 0.0

	for node_path: String in [
		"LuxuryPass/HouseShellSuite/FrontFacadeFrame",
		"LuxuryPass/HouseShellSuite/EastFacadeFrame",
		"LuxuryPass/HouseShellSuite/GalleryScreenEast",
		"LuxuryPass/HouseShellSuite/EntryFrameTop",
		"LuxuryPass/HouseShellSuite/EntryFrameRight",
		"FenceSouth",
		"FenceEast",
		"BedroomSideWall",
		"KitchenWall"
	]:
		var node := get_node_or_null(node_path) as Node3D
		if node != null:
			node.visible = not preview_indoor_mode

	for node_path: String in [
		"LuxuryPass/HouseShellSuite/WestFacadeFrame",
		"LuxuryPass/HouseShellSuite/GalleryScreenWest",
		"LuxuryPass/HouseShellSuite/EntryFrameLeft",
		"FenceWest"
	]:
		var node := get_node_or_null(node_path) as Node3D
		if node != null:
			node.visible = true

func _reshape_existing_core() -> void:
	for node_name: String in [
		"BedroomCanopy",
		"BedroomRail",
		"FenceSouth",
		"FenceEast"
	]:
		var node := get_node_or_null(node_name) as Node3D
		if node != null:
			node.visible = false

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
		{"name": "BedroomDisplayShelves", "pos": Vector3(-2.55, 0.0, -2.65), "rot": 180.0, "scale": Vector3(0.0038, 0.0038, 0.0038)},
		{"name": "LivingDisplayShelves", "pos": Vector3(5.28, 0.0, 2.18), "rot": -90.0, "scale": Vector3(0.0033, 0.0033, 0.0033)}
	]:
		var instance := packed.instantiate() as Node3D
		if instance == null:
			continue
		instance.name = String(spec["name"])
		instance.position = spec["pos"]
		instance.rotation_degrees.y = float(spec["rot"])
		instance.scale = spec["scale"]
		root.add_child(instance)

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
	else:
		environment.background_mode = Environment.BG_COLOR
		environment.background_color = Color(0.86, 0.8, 0.74, 1.0)

	environment.ambient_light_source = Environment.AMBIENT_SOURCE_SKY
	environment.tonemap_exposure = 1.0
	environment.glow_enabled = true
	environment.glow_intensity = 0.06

func _build_house_sofa(parent: Node3D, node_name: String, origin: Vector3, seat_material: Material, base_material: Material, outdoor_mode: bool, groups: Array[String]) -> void:
	var sofa := Node3D.new()
	sofa.name = node_name
	sofa.position = origin
	parent.add_child(sofa)
	_add_box(sofa, "Seat", Vector3(2.9, 0.48, 1.0), Vector3(0, 0.35, 0), seat_material, groups)
	_add_box(sofa, "Back", Vector3(2.9, 0.9, 0.2), Vector3(0, 0.8, -0.38), seat_material, groups)
	_add_box(sofa, "Base", Vector3(3.1, 0.12, 1.2), Vector3(0, 0.06, 0), base_material, groups)
	_add_box(sofa, "SideLeft", Vector3(0.2, 0.62, 1.0), Vector3(-1.35, 0.52, 0), seat_material, groups)
	_add_box(sofa, "SideRight", Vector3(0.2, 0.62, 1.0), Vector3(1.35, 0.52, 0), seat_material, groups)
	if outdoor_mode:
		_add_box(sofa, "OutdoorPouf", Vector3(0.82, 0.34, 0.82), Vector3(-1.9, 0.24, 0.48), seat_material, groups)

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
