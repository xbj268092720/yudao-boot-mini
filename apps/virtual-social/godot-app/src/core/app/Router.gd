extends RefCounted

signal route_changed(route: String, spec: Dictionary)

const ORDER := [
	"login",
	"world_lobby",
	"fate_square",
	"social_room_20",
	"cp_room",
	"bar_room",
	"personal_house"
]

const ROUTE_SPECS := {
	"login": {
		"scene": "res://scenes/login/LoginView.tscn",
		"stage": "seed",
		"goal": "账号登录入口和初始化"
	},
	"world_lobby": {
		"scene": "res://scenes/world/MainPlaza.tscn",
		"stage": "prototype",
		"goal": "大厅动线和主入口"
	},
	"fate_square": {
		"scene": "res://scenes/fate/FateSquare.tscn",
		"stage": "prototype",
		"goal": "缘分广场社交流"
	},
	"social_room_20": {
		"scene": "res://scenes/rooms/social_room20/SocialRoom20.tscn",
		"stage": "prototype",
		"goal": "20人房互动"
	},
	"cp_room": {
		"scene": "res://scenes/cp/CPRoom.tscn",
		"stage": "prototype",
		"goal": "双人空间"
	},
	"bar_room": {
		"scene": "res://scenes/bar/BarRoom.tscn",
		"stage": "prototype",
		"goal": "酒吧房玩法"
	},
	"personal_house": {
		"scene": "res://scenes/house/PersonalHouse.tscn",
		"stage": "seed",
		"goal": "个人小屋归档和扩展"
	}
}

var current_route: String = ORDER[0]
var _history: Array[String] = []

func go(route: String) -> void:
	if not ROUTE_SPECS.has(route):
		push_warning("Unknown route: %s" % route)
		return
	if route == current_route:
		route_changed.emit(current_route, get_spec(current_route))
		return
	if current_route != "":
		if _history.is_empty() or _history[_history.size() - 1] != current_route:
			_history.append(current_route)
	current_route = route
	route_changed.emit(current_route, get_spec(current_route))

func next() -> void:
	var index := ORDER.find(current_route)
	if index == -1:
		go(ORDER[0])
		return
	go(ORDER[(index + 1) % ORDER.size()])

func back() -> void:
	if _history.is_empty():
		var index := ORDER.find(current_route)
		if index == -1:
			go(ORDER[0])
			return
		current_route = ORDER[(index - 1 + ORDER.size()) % ORDER.size()]
		route_changed.emit(current_route, get_spec(current_route))
		return
	current_route = _history.pop_back()
	route_changed.emit(current_route, get_spec(current_route))

func home() -> void:
	if current_route == ORDER[0]:
		route_changed.emit(current_route, get_spec(current_route))
		return
	go(ORDER[0])

func get_spec(route: String) -> Dictionary:
	return ROUTE_SPECS.get(route, {}).duplicate(true)

func scene_path(route: String) -> String:
	return str(ROUTE_SPECS.get(route, {}).get("scene", ""))
