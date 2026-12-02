# ShivamAppsHelper

A lightweight Android utility library written in Java.

## Features

- Simple SharedPreferences operations for String, integer, and boolean values.
- Prime-user status helpers.
- Centralized Great4You application profile links.
- Uses the application context to avoid holding an Activity context.
- AndroidX annotations for clearer nullability contracts.

## Installation

Add JitPack to your root settings repositories:

```groovy
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven { url 'https://jitpack.io' }
    }
}
```

After creating and pushing the Git tag `1.0.0` on this repository, add the library dependency to your app module:

```groovy
dependencies {
    implementation 'com.github.Itscrazyshivam:ShivamAppsHelper:1.0.0'
}
```

## Usage

### Create PrefManager

```java
import in.great4you.shivamappshelper.PrefManager;

public class MainActivity extends AppCompatActivity {

    private PrefManager prefManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        prefManager = new PrefManager(getApplicationContext());

        prefManager.setString("user_name", "Shivam");
        String name = prefManager.getString("user_name", "Guest");

        prefManager.setInteger("launch_count", 1);
        int launches = prefManager.getInteger("launch_count", 0);

        prefManager.setBoolean("welcome_shown", true);
        boolean shown = prefManager.getBoolean("welcome_shown", false);

        prefManager.setPrimeUser(true);
        boolean isPrime = prefManager.isPrimeUser();
    }
}
```

### Application profile constants

```java
String privacyUrl = PrefManager.PRIVACY_POLICY_URL;
String instagram = PrefManager.INSTAGRAM_URL;
String email = PrefManager.EMAIL;
String website = PrefManager.WEBSITE_URL;
String developerPage = PrefManager.DEVELOPER_PAGE_URL;
```

### Clear preferences

```java
prefManager.clearAll();
```

> `clearAll()` clears only the preferences owned by this library, including the Prime-user flag.

## Requirements

- Android minSdk: 21
- Compile SDK: 36
- Java: 11
- AndroidX

## Notes

- The class name is **PrefManager** (corrected spelling).
- The preference file is private to the application.
- Values are persisted with `apply()`, which writes to disk asynchronously.
- Keep entitlement or purchase verification on a trusted backend. The Prime-user preference is only a local flag and must not be treated as secure proof of purchase.

## License

Add a license before distributing this library publicly.
