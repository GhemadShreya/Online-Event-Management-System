## Project structure

The Event Management Android application is built using:
- **Language**: Kotlin
- **Architecture**: MVVM (Model-View-ViewModel)
- **Networking**: Retrofit2 + OkHttp
- **UI Framework**: AndroidX + Material Design
- **Database**: Room (optional for offline support)
- **Async**: Coroutines

## Directory Structure

```
AndroidEventApp/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/eventmanagement/
│   │   │   │   ├── ui/
│   │   │   │   │   ├── activities/          # All Activities
│   │   │   │   │   │   ├── SplashActivity.kt
│   │   │   │   │   │   ├── LoginActivity.kt
│   │   │   │   │   │   ├── RegisterActivity.kt
│   │   │   │   │   │   ├── MainActivity.kt
│   │   │   │   │   │   ├── EventDetailActivity.kt
│   │   │   │   │   │   ├── AdminDashboardActivity.kt
│   │   │   │   │   │   ├── CreateEventActivity.kt
│   │   │   │   │   │   └── UserProfileActivity.kt
│   │   │   │   │   ├── fragments/           # All Fragments
│   │   │   │   │   │   ├── HomeFragment.kt
│   │   │   │   │   │   ├── EventsFragment.kt
│   │   │   │   │   │   ├── RegistrationsFragment.kt
│   │   │   │   │   │   └── ProfileFragment.kt
│   │   │   │   │   └── adapters/            # RecyclerView Adapters
│   │   │   │   │       └── EventsAdapter.kt
│   │   │   │   ├── api/                     # API & Networking
│   │   │   │   │   ├── ApiService.kt        # Retrofit Interface
│   │   │   │   │   └── RetrofitClient.kt    # Retrofit Configuration
│   │   │   │   ├── models/                  # Data Models
│   │   │   │   │   ├── User.kt
│   │   │   │   │   ├── Event.kt
│   │   │   │   │   └── Registration.kt
│   │   │   │   ├── viewmodels/              # ViewModels
│   │   │   │   │   ├── AuthViewModel.kt
│   │   │   │   │   ├── EventViewModel.kt
│   │   │   │   │   └── AdminViewModel.kt
│   │   │   │   └── utils/                   # Utilities
│   │   │   │       ├── Constants.kt
│   │   │   │       └── SharedPreferencesManager.kt
│   │   │   ├── res/
│   │   │   │   ├── layout/                  # XML Layouts
│   │   │   │   │   ├── activity_*.xml
│   │   │   │   │   ├── fragment_*.xml
│   │   │   │   │   └── item_event.xml
│   │   │   │   ├── values/                  # Resources
│   │   │   │   │   ├── colors.xml
│   │   │   │   │   ├── dimens.xml
│   │   │   │   │   ├── strings.xml
│   │   │   │   │   └── themes.xml
│   │   │   │   ├── menu/                    # Menu Resources
│   │   │   │   │   ├── menu_main.xml
│   │   │   │   │   └── menu_bottom_navigation.xml
│   │   │   │   └── drawable/                # Vector Drawables & Icons
│   │   │   │       ├── ic_home.xml
│   │   │   │       ├── ic_events.xml
│   │   │   │       ├── ic_registrations.xml
│   │   │   │       ├── ic_profile.xml
│   │   │   │       ├── ic_launcher.xml
│   │   │   │       ├── ic_launcher_round.xml
│   │   │   │       ├── ic_edit_text_background.xml
│   │   │   │       └── ic_splash_background.xml
│   │   │   └── AndroidManifest.xml
│   │   └── test/
│   ├── build.gradle                         # App-level Gradle configuration
│   └── proguard-rules.pro
├── build.gradle                             # Project-level Gradle configuration
├── settings.gradle                          # Gradle Settings
└── README.md                                # This file
```

## Features

### User Authentication
- Login with email and password
- User registration
- Secure credential storage using encrypted SharedPreferences
- Auto-session persistence

### Event Management
- Browse all events
- View detailed event information
- Register for events
- View your registrations

### Admin Panel
- Dashboard with statistics:
  - Total events count
  - Total users count
  - Total registrations count
  - Total revenue
- Create new events
- Edit existing events
- Delete events
- Manage users
- View event attendees

### User Profile
- View user information
- Update profile
- Logout

### Bottom Navigation
- Home
- Events
- My Registrations
- Profile

## API Integration

The app communicates with your Flask backend server. Update the base URL in `Constants.kt`:

```kotlin
const val BASE_URL = "http://192.168.1.100:5000"  // Change to your server IP/URL
```

### API Endpoints

**Auth**
- `POST /login` - User login
- `POST /register` - User registration

**Events**
- `GET /events` - Get all events
- `GET /event/{id}` - Get event details
- `POST /create_event` - Create new event (Admin)
- `PUT /edit_event/{id}` - Edit event (Admin)
- `DELETE /event/{id}` - Delete event (Admin)

**Registrations**
- `POST /register_event` - Register for event
- `GET /my_registrations` - Get user registrations
- `GET /event/{id}/attendees` - Get event attendees (Admin)

**Admin**
- `GET /admin/stats` - Get dashboard statistics

## Setup & Installation

### Prerequisites
- Android Studio 2023.1+
- Android SDK 24+ (API Level 24)
- Kotlin 1.9.0+
- Gradle 8.1.0

### Steps

1. **Clone/Download the Project**
   ```bash
   git clone <project-url>
   cd AndroidEventApp
   ```

2. **Open in Android Studio**
   - Click "File" > "Open"
   - Select the project directory

3. **Configure the Backend URL**
   - Edit `Constants.kt` and update `BASE_URL` with your Flask server URL

4. **Build the Project**
   ```bash
   ./gradlew build
   ```

5. **Run on Emulator or Device**
   ```bash
   ./gradlew installDebug
   ```

## Dependencies

### Core Android
- androidx.appcompat:appcompat
- androidx.constraintlayout:constraintlayout
- com.google.android.material:material

### Networking
- retrofit2:retrofit
- retrofit2:converter-gson
- okhttp3:okhttp
- okhttp3:logging-interceptor

### Architecture
- androidx.lifecycle:lifecycle-viewmodel-ktx
- androidx.lifecycle:lifecycle-livedata-ktx

### UI Components
- androidx.recyclerview:recyclerview
- androidx.cardview:cardview
- com.github.bumptech.glide:glide (for images)

### Security
- androidx.security:security-crypto (encrypted SharedPreferences)

### Async
- org.jetbrains.kotlinx:kotlinx-coroutines-android

## Usage Examples

### Login User
```kotlin
authViewModel.login("user@example.com", "password123")
```

### Get All Events
```kotlin
eventViewModel.getEvents()
```

### Get Dashboard Stats (Admin)
```kotlin
adminViewModel.getDashboardStats()
```

## Configuration

### Update Backend URL
Edit `app/src/main/java/com/eventmanagement/utils/Constants.kt`:

```kotlin
object Constants {
    const val BASE_URL = "http://your-server-ip:5000"  // Your Flask server URL
}
```

### Change App Name
Edit `app/src/main/res/values/strings.xml`:

```xml
<string name="app_name">Your App Name</string>
```

### Change Theme Colors
Edit `app/src/main/res/values/colors.xml`:

```xml
<color name="primary">#6200EE</color>
<color name="primary_variant">#3700B3</color>
```

## Testing

Run unit tests:
```bash
./gradlew test
```

Run instrumented tests (on device/emulator):
```bash
./gradlew connectedAndroidTest
```

## Building APK for Distribution

Create a signed APK:
```bash
./gradlew assembleRelease
```

The APK will be generated at: `app/build/outputs/apk/release/`

## Troubleshooting

### Connection Error to Backend
- Check if Flask server is running
- Verify the BASE_URL in Constants.kt
- Check network permissions in AndroidManifest.xml
- For emulator, use `10.0.2.2` instead of `localhost`

### Login Fails
- Verify credentials are correct
- Check if backend is running
- Check logcat for error messages

### RecyclerView Not Showing Items
- Verify API is returning data
- Check if adapter is set properly
- Verify network permissions

## Future Enhancements

- [ ] Offline support with Room Database
- [ ] Image upload for event posters
- [ ] Push notifications
- [ ] Event search and filtering
- [ ] Payment integration
- [ ] Event cancellation
- [ ] Email verification
- [ ] Dark mode support

## License

This project is open source and available under the MIT License.

## Support

For issues or questions:
1. Check existing issues on GitHub
2. Create a new issue with detailed description
3. Include logcat output if available

---

**Built with ❤️ using Kotlin and AndroidX**
