package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes8.dex */
public final class NavUtils {
    /* JADX INFO: renamed from: a */
    public static Intent m26456a(Activity activity) {
        Intent parentActivityIntent = activity.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        String strM26458c = m26458c(activity);
        if (strM26458c == null) {
            return null;
        }
        ComponentName componentName = new ComponentName(activity, strM26458c);
        try {
            return m26459d(activity, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("NavUtils", "getParentActivityIntent: bad parentActivityName '" + strM26458c + "' in manifest");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Intent m26457b(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String strM26459d = m26459d(context, componentName);
        if (strM26459d == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strM26459d);
        return m26459d(context, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    /* JADX INFO: renamed from: c */
    public static String m26458c(Activity activity) {
        try {
            return m26459d(activity, activity.getComponentName());
        } catch (PackageManager.NameNotFoundException e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m26459d(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        int i3;
        String string;
        PackageManager packageManager = context.getPackageManager();
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 29) {
            i3 = 269222528;
        } else {
            i3 = i4 >= 24 ? 787072 : 640;
        }
        ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, i3);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    /* JADX INFO: renamed from: e */
    public static void m26460e(Activity activity, Intent intent) {
        activity.navigateUpTo(intent);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m26461f(Activity activity, Intent intent) {
        return activity.shouldUpRecreateTask(intent);
    }
}
