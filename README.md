# Nobel Prize Winners Android Application

A comprehensive Android application built with Kotlin and Jetpack Compose that fetches Nobel Prize laureate data from the Nobel Prize API, stores it locally for offline access, and presents it through a premium golden-themed UI.

## Features

### 1. Application Setup and Theme Management ✅
- **Multiple Themes**: Light, Dark, and Premium Golden themes
- **Runtime Theme Switching**: Switch themes via Options Menu
- **Theme Persistence**: Selected theme saved using SharedPreferences
- **Lifecycle Handling**: Theme applied correctly on app restart and configuration changes

### 2. User State and Authentication ✅
- **Login/Welcome Screen**: Simple authentication interface
- **Authentication Flag**: `isLoggedIn` stored in SharedPreferences
- **Intent Navigation**: Automatic redirection based on login state
- **Configuration Change Handling**: State maintained during device rotation

### 3. Web Services / API Integration ✅
- **REST API Integration**: Fetches data from `https://api.nobelprize.org/2.1/laureates`
- **Retrofit Client**: Type-safe HTTP client with Gson converter
- **JSON Parsing**: Comprehensive data models for API response
- **Error Handling**: Network failures and empty responses handled gracefully
- **Pagination Support**: Fetches all laureates across multiple API pages

### 4. Local Data Persistence (SQLite with Room) ✅
- **Room Database**: Modern SQLite wrapper for Android
- **Database Schema**: Designed for Nobel laureate data
- **Offline Access**: Data stored locally and accessible without network
- **CRUD Operations**:
  - Create: Insert laureates from API
  - Read: Query all laureates or search by name
  - Update: Update laureate information
  - Delete: Remove individual laureates
- **Type Converters**: Complex objects serialized/deserialized with Gson

### 5. Adapter Implementation ✅
- **LazyColumn**: Efficient list rendering with Compose
- **Custom UI Components**: Premium card-based laureate items
- **Data Binding**: Room Flow seamlessly bound to UI
- **Click Handling**: Navigation to detail screen on item click
- **Context Menu**: Long-press actions (view, delete) for each item

### 6. Menu Implementation and Navigation ✅
- **Options Menu**: Global actions (theme change, refresh, logout)
- **Context Menu**: Item-specific actions (view details, delete)
- **Popup Menu**: Quick actions within list items
- **Navigation Component**: Type-safe navigation with Jetpack Compose Navigation
- **Intent-based Navigation**: Proper activity and screen transitions

### 7. WebView Integration ✅
- **In-App Browser**: WebView for Wikipedia pages
- **JavaScript Enabled**: Full web functionality
- **Loading States**: Progress indicator during page load
- **Native Integration**: Seamlessly embedded in Compose UI
- **Navigation Controls**: Back button to return to app

### 8. Input Controls and UI Interaction ✅
- **Material Design 3**: Modern UI components
- **Input Controls**: 
  - OutlinedTextField for search and login
  - Buttons for actions
  - RadioButtons for theme selection
  - IconButtons for navigation
- **Input Validation**: Username required for login
- **Real-time Search**: Instant filtering as user types
- **UI Updates**: Reactive updates with Kotlin Flow

### 9. Activity Lifecycle and State Management ✅
- **Configuration Changes**: Handles device rotation seamlessly
- **ViewModel**: Survives configuration changes
- **State Preservation**: Data persisted via Room and SharedPreferences
- **Memory Management**: Proper lifecycle-aware components
- **No Memory Leaks**: Coroutines scoped to ViewModel lifecycle

## Technical Architecture

### Data Layer
```
data/
├── local/          # Room database, DAOs, Type Converters
├── model/          # Data models with Gson annotations
├── network/        # Retrofit API service and client
├── preferences/    # SharedPreferences wrapper
└── repository/     # Data repository (single source of truth)
```

### UI Layer
```
ui/
├── navigation/     # Navigation graph and screen routes
├── screens/        # Composable screens (Login, List, Detail, WebView)
├── theme/          # Material Design 3 theme (colors, typography)
└── viewmodel/      # ViewModel with UI state management
```

### Key Technologies
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM (Model-View-ViewModel)
- **Database**: Room (SQLite)
- **Networking**: Retrofit + Gson
- **Async**: Kotlin Coroutines + Flow
- **Navigation**: Jetpack Navigation Compose
- **Dependency Injection**: Manual injection via Application class
- **State Management**: StateFlow, SharedPreferences

## Premium Golden Theme

The application features a luxurious golden color scheme:

### Light Golden Theme (Default)
- Primary: Luxury Gold (#FFD700)
- Surface: Champagne (#FFF8E1)
- Background: Warm White (#FFFBF0)
- Accents: Metallic Gold, Rose Gold

### Dark Golden Theme
- Primary: Dark Golden (#B8860B)
- Surface: Dark Brown (#2D2620)
- Background: Rich Black (#1A1614)
- Accents: Accent Gold

### Light Theme
- Standard Material Design with golden accents
- Clean and professional appearance

### Dark Theme
- Dark background with golden highlights
- Reduced eye strain in low light

## Database Schema

### Laureates Table
```sql
CREATE TABLE laureates (
    id TEXT PRIMARY KEY,
    knownName TEXT,     -- JSON: {en: string}
    fullName TEXT,      -- JSON: {en: string}
    gender TEXT,
    birth TEXT,         -- JSON: {date, place{city, country, continent}}
    death TEXT,         -- JSON: {date, place{city, country}}
    wikipedia TEXT,     -- JSON: {english: url}
    nobelPrizes TEXT    -- JSON: [{year, category, motivation, amount}]
)
```

## API Integration

### Endpoint
```
GET https://api.nobelprize.org/2.1/laureates
Parameters:
  - offset: Starting position (default: 0)
  - limit: Number of results (default: 50)
```

### Response Structure
```json
{
  "laureates": [
    {
      "id": "745",
      "knownName": {"en": "A. Michael Spence"},
      "nobelPrizes": [
        {
          "awardYear": "2001",
          "category": {"en": "Economic Sciences"},
          "motivation": {"en": "..."}
        }
      ]
    }
  ],
  "meta": {
    "count": 1018,
    "offset": 0,
    "limit": 50
  }
}
```

## Setup and Installation

### Prerequisites
- Android Studio Hedgehog or later
- Minimum SDK: 24 (Android 7.0)
- Target SDK: 36
- Kotlin 2.0.21
- Gradle 8.13.2

### Build Instructions
1. Clone the repository
2. Open in Android Studio
3. Sync Gradle files
4. Run on emulator or physical device

### First Launch
1. App opens to login screen
2. Enter any name to continue
3. App fetches laureate data from API
4. Data saved locally for offline access
5. Browse laureates, search, and view details

## Key Features Demonstration

### Offline Mode
- Works without internet after initial data fetch
- All laureate information available offline
- Search functionality works offline

### Theme Switching
1. Tap menu icon (⋮) in top right
2. Select "Change Theme"
3. Choose: Golden, Light, or Dark
4. Theme persists across app restarts

### Search
- Type in search bar to filter laureates
- Searches name fields in real-time
- Clear button to reset search

### Detail View
- Tap any laureate to view full details
- Information includes:
  - Personal information (birth, death)
  - Nobel Prize details (year, category, motivation)
  - Prize amount
- "View Wikipedia Page" button opens in-app browser

### Data Management
- Pull-to-refresh to update from API
- Context menu (⋮) on each card for delete option
- Logout clears all data and returns to login

## Non-Functional Requirements ✅

✅ **Offline Mode**: Fully functional with SQLite data  
✅ **Material Design**: Clean, modern UI following Material Design 3  
✅ **Separation of Concerns**: Clear architecture layers  
✅ **Code Quality**: Well-commented, readable Kotlin code  
✅ **Premium Design**: Golden theme with polished appearance  

## Code Quality

### Comments
- Clear, concise comments where needed
- No obvious code over-commented
- Complex logic explained
- Public APIs documented

### Architecture Benefits
- **Testability**: Clear separation of concerns
- **Maintainability**: Modular structure
- **Scalability**: Easy to add features
- **Performance**: Efficient database queries and UI rendering

## Future Enhancements

Potential improvements:
- Add favorites/bookmarks functionality
- Filter by category, year, or country
- Statistical visualizations
- Share laureate information
- Export data functionality
- Advanced search with filters
- Biometric authentication

## License

This application uses data from the Nobel Prize API (https://www.nobelprize.org/about/developer-zone-2/).

## Author

Created as a comprehensive demonstration of Android development best practices using Kotlin and Jetpack Compose.

---

**Note**: This application demonstrates all required sections:
1. ✅ Application Setup and Theme Management
2. ✅ User State and Authentication Flag
3. ✅ Web Services / API Integration
4. ✅ Local Data Persistence (SQLite)
5. ✅ Adapter Implementation
6. ✅ Menu Implementation and Navigation
7. ✅ WebView Integration
8. ✅ Input Controls and UI Interaction
9. ✅ Activity Lifecycle and State Management
