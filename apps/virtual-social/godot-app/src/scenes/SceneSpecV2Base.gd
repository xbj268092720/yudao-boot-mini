@tool
extends Node3D

const SCENE_VERSION: String = "V2"

var _material_cache: Dictionary = {}

func _ready() -> void:
	_apply_scene_camera()
	_apply_material_overrides()
	apply_v2_spec()

func get_route() -> String:
	return ""

func get_scene_spec() -> Dictionary:
	return {
		"required_groups": [],
		"group_rules": {},
		"required_checks": []
	}

func get_camera_frame() -> Dictionary:
	return {}

func get_material_overrides() -> Array[Dictionary]:
	return []

func apply_v2_spec() -> Dictionary:
	var spec: Dictionary = get_scene_spec()
	var nodes: Array[Node] = _collect_nodes(self)
	var required_groups: Array[String] = _to_string_array(spec.get("required_groups", []))
	var group_rules: Dictionary = spec.get("group_rules", {})
	var assignments: Dictionary = {}

	for group_name: String in required_groups:
		assignments[group_name] = []

	_clear_required_groups(nodes, required_groups)

	for node: Node in nodes:
		if node == self:
			continue
		for group_name: String in required_groups:
			var rule: Dictionary = group_rules.get(group_name, {})
			if _matches_rule(node, rule):
				node.add_to_group(group_name, true)
				assignments[group_name].append(String(node.get_path()))

	var missing: Array[String] = _collect_missing_checks(nodes, spec.get("required_checks", []))
	return {
		"route": get_route(),
		"version": SCENE_VERSION,
		"assignments": assignments,
		"missing": missing
	}

func _collect_nodes(root: Node) -> Array[Node]:
	var result: Array[Node] = []
	var stack: Array[Node] = [root]
	while not stack.is_empty():
		var current: Node = stack.pop_back()
		result.append(current)
		for child: Node in current.get_children():
			stack.append(child)
	return result

func _clear_required_groups(nodes: Array[Node], required_groups: Array[String]) -> void:
	for node: Node in nodes:
		for group_name: String in required_groups:
			if node.is_in_group(group_name):
				node.remove_from_group(group_name)

func _collect_missing_checks(nodes: Array[Node], raw_checks: Array) -> Array[String]:
	var missing: Array[String] = []
	for raw_check: Variant in raw_checks:
		var check: Dictionary = raw_check
		var found: bool = false
		for node: Node in nodes:
			if node == self:
				continue
			if _matches_rule(node, check):
				found = true
				break
		if not found:
			missing.append(String(check.get("label", "unknown")))
	return missing

func _matches_rule(node: Node, rule: Dictionary) -> bool:
	var node_name: String = String(node.name)
	var node_path: String = String(node.get_path())

	var exact: Array[String] = _to_string_array(rule.get("exact", []))
	if exact.has(node_name):
		return true

	var prefixes: Array[String] = _to_string_array(rule.get("prefixes", []))
	for prefix: String in prefixes:
		if node_name.begins_with(prefix):
			return true

	var contains: Array[String] = _to_string_array(rule.get("contains", []))
	for token: String in contains:
		if node_name.contains(token):
			return true

	var suffixes: Array[String] = _to_string_array(rule.get("suffixes", []))
	for suffix: String in suffixes:
		if node_name.ends_with(suffix):
			return true

	var path_contains: Array[String] = _to_string_array(rule.get("path_contains", []))
	for token: String in path_contains:
		if node_path.contains(token):
			return true

	var path_prefixes: Array[String] = _to_string_array(rule.get("path_prefixes", []))
	for prefix: String in path_prefixes:
		if node_path.begins_with(prefix):
			return true

	return false

func _to_string_array(values: Array) -> Array[String]:
	var result: Array[String] = []
	for value: Variant in values:
		result.append(String(value))
	return result

func _apply_scene_camera() -> void:
	var frame: Dictionary = get_camera_frame()
	if frame.is_empty():
		return

	var camera_path: String = String(frame.get("camera_path", "Camera3D"))
	var camera: Camera3D = get_node_or_null(camera_path) as Camera3D
	if camera == null:
		return

	if frame.has("position"):
		camera.position = frame["position"]

	if frame.has("fov"):
		camera.fov = float(frame["fov"])

	if frame.has("focus_node"):
		var focus_node: Node3D = get_node_or_null(String(frame["focus_node"])) as Node3D
		if focus_node != null:
			camera.look_at(focus_node.global_position, Vector3.UP)
			return

	if frame.has("look_at"):
		camera.look_at(frame["look_at"], Vector3.UP)
		return

	if frame.has("rotation_degrees"):
		camera.rotation_degrees = frame["rotation_degrees"]

func _apply_material_overrides() -> void:
	var overrides: Array[Dictionary] = get_material_overrides()
	if overrides.is_empty():
		return

	var nodes: Array[Node] = _collect_nodes(self)
	for node: Node in nodes:
		var mesh_instance: MeshInstance3D = node as MeshInstance3D
		if mesh_instance == null:
			continue

		var node_name: String = String(node.name)
		for override_rule: Dictionary in overrides:
			var match_rule: Dictionary = override_rule.get("match", {})
			if not _matches_rule(node, match_rule):
				continue

			var material_key: String = String(override_rule.get("material_key", ""))
			if material_key == "":
				continue

			var material_spec: Dictionary = override_rule.get("material", {})
			var material: Material = _get_or_build_material(material_key, material_spec)
			if material != null:
				mesh_instance.material_override = material
			break

func _get_or_build_material(material_key: String, spec: Dictionary) -> Material:
	if _material_cache.has(material_key):
		return _material_cache[material_key]

	var material := StandardMaterial3D.new()
	material.resource_local_to_scene = true

	var albedo_path: String = String(spec.get("albedo", ""))
	if albedo_path != "":
		var albedo_texture: Texture2D = load(albedo_path) as Texture2D
		if albedo_texture != null:
			material.albedo_texture = albedo_texture

	var normal_path: String = String(spec.get("normal", ""))
	if normal_path != "":
		var normal_texture: Texture2D = load(normal_path) as Texture2D
		if normal_texture != null:
			material.normal_enabled = true
			material.normal_texture = normal_texture

	var roughness_path: String = String(spec.get("roughness_texture", ""))
	if roughness_path != "":
		var roughness_texture: Texture2D = load(roughness_path) as Texture2D
		if roughness_texture != null:
			material.roughness_texture = roughness_texture

	material.roughness = float(spec.get("roughness", 1.0))
	material.metallic = float(spec.get("metallic", 0.0))
	material.metallic_specular = float(spec.get("metallic_specular", 0.5))
	material.uv1_scale = spec.get("uv1_scale", Vector3.ONE)

	if spec.has("albedo_color"):
		material.albedo_color = spec["albedo_color"]

	if spec.has("emission"):
		material.emission_enabled = true
		material.emission = spec["emission"]
		material.emission_energy_multiplier = float(spec.get("emission_energy", 1.0))

	_material_cache[material_key] = material
	return material
