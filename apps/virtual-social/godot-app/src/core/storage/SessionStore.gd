extends RefCounted
class_name SessionStore

const SESSION_FILE: String = "user://session.json"

static func save_session(session: Dictionary) -> void:
	var file: FileAccess = FileAccess.open(SESSION_FILE, FileAccess.WRITE)
	if file == null:
		push_error("Unable to save session: %s" % error_string(FileAccess.get_open_error()))
		return
	file.store_string(JSON.stringify(session))

static func load_session() -> Dictionary:
	if not FileAccess.file_exists(SESSION_FILE):
		return {}
	var file: FileAccess = FileAccess.open(SESSION_FILE, FileAccess.READ)
	if file == null:
		push_error("Unable to load session: %s" % error_string(FileAccess.get_open_error()))
		return {}
	var parsed: Variant = JSON.parse_string(file.get_as_text())
	if typeof(parsed) != TYPE_DICTIONARY:
		return {}
	return parsed

static func clear_session() -> void:
	if FileAccess.file_exists(SESSION_FILE):
		DirAccess.remove_absolute(ProjectSettings.globalize_path(SESSION_FILE))
