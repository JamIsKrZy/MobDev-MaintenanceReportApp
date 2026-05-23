# MobDevFinal - TaraTeknoy

TaraTeknoy is a mobile application designed for community maintenance reporting. It allows users to report issues, track their own submissions, and stay updated with maintenance activities in their area.

## Features

- **User Authentication**: Secure login and registration interface.
- **Maintenance Dashboard**: A central feed to view all maintenance reports and community updates.
- **My Posts**: A dedicated section for users to manage and track the status of their reported issues.
- **Profile Management**: View account details, reset passwords, and manage sessions (logout).
- **Responsive UI**: Built with modern Android components like Material Design, Flexbox, and Bottom Navigation for a seamless user experience.

## Getting Started

### Prerequisites

- Android Studio Iguana or newer.
- Android SDK 34.
- Emulator or Physical Device running Android 7.0 (API 24) or higher.

### Installation Steps

1.  **Clone the Repository**:
    ```bash
    git clone https://github.com/your-username/tarateknoy.git
    ```
2.  **Open in Android Studio**:
    - Launch Android Studio and select **Open**.
    - Navigate to the `tarateknoy` folder.
3.  **Sync Gradle**:
    - Android Studio should automatically prompt for a Gradle sync. If not, go to `File > Sync Project with Gradle Files`.
4.  **Run the App**:
    - Select the `app` configuration in the toolbar.
    - Click the green **Run** button.

## Credentials

The application uses an in-memory database for authentication. 

### Default User
- **Email**: `johndoe@cit.edu`
- **Password**: `password123`

### Admin User
- **Email**: `admin@cit.edu`
- **Password**: `admin123`

### Registration
You can also create a new account using the **Registration** page.
1. Click on "Register" on the Login screen.
2. Fill in your Name, Email, and Password.
3. Once registered, you will be automatically logged in, and you can use those credentials for future logins during the current app session.

*Note: Since the data is stored in memory, all created accounts and modified data will be reset when the app process is killed.*

## Sample End-to-End Flow

1.  **Splash & Login**: Upon launching, the app redirects to the Login screen. Enter any username and password to proceed.
2.  **Dashboard**: After logging in, you will see the **Dashboard** displaying various reports. You can scroll through the feed to see maintenance issues reported by others.
3.  **View My Posts**: Tap on the "My Posts" icon in the bottom navigation bar to see a list of reports you have personally submitted.
4.  **Manage Profile**: Tap on the "Profile" icon to view your user information. From here, you can trigger a password reset (mock) or log out of the application.
5.  **Logout**: Clicking "Logout" will clear the session and return you to the Login screen.

## Project Structure

- `screens/`: Contains the MVP (Model-View-Presenter) implementation for each feature (Login, Dashboard, MyPosts, Profile).
- `data/`: Repositories and data models.
- `utils/`: Extension functions and navigation helpers.
- `res/`: Layouts, drawables (including custom icons), and values.
