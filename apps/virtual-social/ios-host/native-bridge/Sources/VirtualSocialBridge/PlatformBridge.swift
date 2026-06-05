import Foundation

public final class PlatformBridge {
    public static func dispatch(funcTag: String, paramsJSON: String) {
        // TODO: Route iOS native capability and commercial SDK calls here.
    }

    public static func emitToGodot(callbackJSON: String) {
        // TODO: Send async callbacks back into the Godot app.
    }
}
