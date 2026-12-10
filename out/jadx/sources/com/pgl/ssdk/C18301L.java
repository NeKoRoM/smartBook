package com.pgl.ssdk;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.pgl.ssdk.L */
/* JADX INFO: loaded from: classes11.dex */
public class C18301L {

    /* JADX INFO: renamed from: a */
    private static SharedPreferences f130465a;

    /* JADX INFO: renamed from: a */
    public static SharedPreferences m119229a(Context context) {
        if (f130465a == null) {
            f130465a = context.getSharedPreferences("ss_config", 0);
        }
        return f130465a;
    }

    /* JADX INFO: renamed from: a */
    public static String m119230a(Context context, String str, String str2) {
        SharedPreferences sharedPreferencesM119229a = m119229a(context);
        return sharedPreferencesM119229a != null ? sharedPreferencesM119229a.getString(str, str2) : str2;
    }

    /* JADX INFO: renamed from: b */
    public static void m119231b(Context context, String str, String str2) {
        SharedPreferences sharedPreferencesM119229a = m119229a(context);
        if (sharedPreferencesM119229a != null) {
            sharedPreferencesM119229a.edit().putString(str, str2).apply();
        }
    }
}
