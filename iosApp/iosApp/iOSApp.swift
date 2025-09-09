import SwiftUI

@main
struct iOSApp: App {
    init() {
        GMSServices.provideAPIKey("AIzaSyAZUqYV_8WWwW3FiQ3yPQKDotKMuZFbXug")
    }
    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}