package in.great4you.shivamappshelper;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/**
 * SharedPreferences helper and application profile constants.
 *
 * <p>Use one instance per application context. Writes are applied asynchronously
 * using SharedPreferences.Editor.apply().</p>
 */
public final class PrefManager {

    private static final String PREF_NAME = "app_preferences";
    private static final String KEY_IS_PRIME_USER = "is_prime_user";

    // Application profile URLs and contact information.
    public static String PRIVACY_POLICY_URL = "https://great4you.in/privacy";
    public static final boolean PRIVACY_OPEN_FROM_LINK = true;
    public static final String INSTAGRAM_URL = "https://www.instagram.com/great4you.in";
    public static final String EMAIL = "mail@great4you.in";
    public static final String TWITTER_URL = "https://x.com/Great4You_in";
    public static final String WEBSITE_URL = "https://great4you.in";

    // Google Play developer page.
    public static final String DEVELOPER_PAGE_URL =
            "https://play.google.com/store/apps/dev?id=7552527712570455954";

    private final SharedPreferences sharedPreferences;

    public PrefManager(@NonNull Context context) {
        Context appContext = context.getApplicationContext();
        sharedPreferences = appContext.getSharedPreferences(
                PREF_NAME, Context.MODE_PRIVATE);
    }

    /** Stores a String value. */
    public void setString(@NonNull String key, @Nullable String value) {
        sharedPreferences.edit().putString(key, value).apply();
    }

    /** Returns a String value or the supplied default. */
    @Nullable
    public String getString(@NonNull String key, @Nullable String defaultValue) {
        return sharedPreferences.getString(key, defaultValue);
    }

    /** Stores an integer value. */
    public void setInteger(@NonNull String key, int value) {
        sharedPreferences.edit().putInt(key, value).apply();
    }

    /** Returns an integer value or the supplied default. */
    public int getInteger(@NonNull String key, int defaultValue) {
        return sharedPreferences.getInt(key, defaultValue);
    }

    /** Stores a boolean value. */
    public void setBoolean(@NonNull String key, boolean value) {
        sharedPreferences.edit().putBoolean(key, value).apply();
    }

    /** Returns a boolean value or the supplied default. */
    public boolean getBoolean(@NonNull String key, boolean defaultValue) {
        return sharedPreferences.getBoolean(key, defaultValue);
    }

    /** Stores whether the current user has Prime status. */
    public void setPrimeUser(boolean isPrime) {
        setBoolean(KEY_IS_PRIME_USER, isPrime);
    }

    /** Returns whether the current user has Prime status. Defaults to false. */
    public boolean isPrimeUser() {
        return getBoolean(KEY_IS_PRIME_USER, false);
    }

    /** Removes all values stored in this SDK preference file. */
    public void clearAll() {
        sharedPreferences.edit().clear().apply();
    }
}
