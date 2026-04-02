# Event Management – Android App

Complete Android application for Event Management System

## Quick Start

1. Open project in Android Studio
2. Update backend URL in `Constants.kt`:
   ```kotlin
   const val BASE_URL = "http://192.168.1.100:5000"
   ```
3. Build and run on emulator/device

## Key Features

✅ User Authentication (Login/Register)
✅ Browse & Register Events
✅ View Event Details
✅ Admin Dashboard with Statistics
✅ Create/Edit/Delete Events
✅ User Profile Management
✅ Secure Data Storage
✅ Retrofit API Integration

## Tech Stack

- **Language**: Kotlin
- **Architecture**: MVVM
- **Networking**: Retrofit2 + OkHttp
- **UI**: AndroidX + Material Design
- **Async**: Coroutines
- **Encryption**: Encrypted SharedPreferences

## Project Structure

```
app/
├── java/com/eventmanagement/
│   ├── ui/
│   │   ├── activities/          # 8 Activities
│   │   ├── fragments/           # 4 Fragments
│   │   └── adapters/            # RecyclerView Adapters
│   ├── api/                     # Retrofit Service
│   ├── models/                  # Data Models
│   ├── viewmodels/              # MVVM ViewModels
│   └── utils/                   # Utilities & Constants
└── res/
    ├── layout/                  # 13+ XML Layout Files
    ├── values/                  # Colors, Strings, Themes, Dimens
    ├── menu/                    # Navigation & Menu
    └── drawable/                # Vector Icons & Drawables
```

## Activities

1. **SplashActivity** - App splash screen
2. **LoginActivity** - User login
3. **RegisterActivity** - User registration
4. **MainActivity** - Home with bottom navigation
5. **EventDetailActivity** - Event details & registration
6. **AdminDashboardActivity** - Admin statistics
7. **CreateEventActivity** - Create new events
8. **UserProfileActivity** - User profile

## Fragments

1. **HomeFragment** - Home page with statistics
2. **EventsFragment** - List of all events
3. **RegistrationsFragment** - User registrations
4. **ProfileFragment** - User profile info

## Installation

### Prerequisites
- Android Studio 2023.1+
- Android SDK 24+
- Gradle 8.1.0

### Setup
1. Clone the repository
2. Update `BASE_URL` in `Constants.kt` to point to your Flask server
3. Sync Gradle and build the project
4. Run on emulator or physical device

## Configuration

### Update Backend URL
```kotlin
// app/src/main/java/com/eventmanagement/utils/Constants.kt
const val BASE_URL = "http://192.168.1.100:5000"  // Change to your IP
```

## API Endpoints

| Method | Endpoint | Purpose |
|--------|----------|---------|
| POST | `/login` | User login |
| POST | `/register` | User registration |
| GET | `/events` | Get all events |
| GET | `/event/{id}` | Get event details |
| POST | `/create_event` | Create event (Admin) |
| POST | `/register_event` | Register for event |
| GET | `/my_registrations` | Get user registrations |
| GET | `/admin/stats` | Admin dashboard stats |

## Dependencies

- AndroidX Core & AppCompat
- Material Design Components
- Retrofit2 & OkHttp
- Lifecycle & ViewModel
- Coroutines
- SecurityCrypto (Encrypted SharedPreferences)

## Build APK

```bash
./gradlew assembleRelease
```

APK location: `app/build/outputs/apk/release/app-release.apk`

## Testing

```bash
# Unit tests
./gradlew test

# Instrumented tests
./gradlew connectedAndroidTest
```

## Performance Tips

- Update `BASE_URL` for your network
- Enable ProGuard in release builds
- Use emulator with hardware acceleration
- Check network permissions granted

## Troubleshooting

| Issue | Solution |
|-------|----------|
| Connection error | Verify backend URL and server running |
| API not responding | Check firewall, CORS settings |
| Emulator network issues | Use `10.0.2.2` for localhost |
| Login fails | Check credentials, server logs |

## Future Enhancements

- [ ] Offline support (Room Database)
- [ ] Event categories & filtering
- [ ] Event search functionality
- [ ] Image gallery for events
- [ ] Payment integration
- [ ] Email notifications
- [ ] Dark mode theme
- [ ] Unit & Integration tests

## File Structure

```
AndroidEventApp/
├── app/
│   ├── src/main/java/com/eventmanagement/
│   │   ├── ui/
│   │   │   ├── activities/
│   │   │   ├── fragments/
│   │   │   └── adapters/
│   │   ├── api/
│   │   ├── models/
│   │   ├── viewmodels/
│   │   └── utils/
│   ├── src/main/res/
│   │   ├── layout/
│   │   ├── values/
│   │   ├── menu/
│   │   └── drawable/
│   ├── build.gradle
│   └── proguard-rules.pro
├── build.gradle
├── settings.gradle
└── README.md
```

## License

MIT License - Feel free to use this project as a template

## Support

For issues or help:
1. Check the detailed README.md
2. Review example code in each class
3. Check Android logcat for error messages

---

**Made with ❤️ for Android developers**
