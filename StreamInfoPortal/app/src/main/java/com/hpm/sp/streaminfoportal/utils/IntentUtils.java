package com.hpm.sp.streaminfoportal.utils;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/**
 * Utility class for common Intent operations.
 */
public class IntentUtils {

    /**
     * Opens a URL in Chrome if available, otherwise falls back to the default browser.
     *
     * @param context the context to use for starting the activity
     * @param url     the URL to open
     */
    public static void openUrlInBrowser(Context context, String url) {
        try {
            Intent i = new Intent("android.intent.action.MAIN");
            i.setComponent(ComponentName.unflattenFromString("com.android.chrome/com.android.chrome.Main"));
            i.addCategory("android.intent.category.LAUNCHER");
            i.setData(Uri.parse(url));
            context.startActivity(i);
        } catch (ActivityNotFoundException e) {
            Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            context.startActivity(i);
        }
    }
}
