package com.yandex.metrica.impl.p356ob;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.properties.MadeWithUnityDetector;
import com.yandex.metrica.YandexMetrica;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.B2 */
/* JADX INFO: loaded from: classes9.dex */
public class C19871B2 {

    /* JADX INFO: renamed from: a */
    private static final Pattern f144873a = Pattern.compile(".*at com\\.yandex\\.metrica\\.push\\.*");

    /* JADX INFO: renamed from: b */
    private static final Pattern f144874b = Pattern.compile(".*at com\\.yandex\\.metrica\\.(?!push)");

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.B2$a */
    /* JADX INFO: loaded from: classes8.dex */
    @VisibleForTesting
    static class a {

        /* JADX INFO: renamed from: a */
        @NonNull
        static final String f144875a;

        static {
            String str;
            if (C19871B2.m130085a(MadeWithUnityDetector.UNITY_PLAYER_CLASS_NAME)) {
                str = "unity";
            } else if (C19871B2.m130085a("mono.MonoPackageManager")) {
                str = "xamarin";
            } else if (C19871B2.m130085a("org.apache.cordova.CordovaPlugin")) {
                str = "cordova";
            } else if (C19871B2.m130085a("com.facebook.react.ReactRootView")) {
                str = "react";
            } else {
                str = C19871B2.m130085a("io.flutter.embedding.engine.FlutterEngine") ? "flutter" : "native";
            }
            f144875a = str;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static String m130082a() {
        return a.f144875a;
    }

    /* JADX INFO: renamed from: a */
    public static void m130083a(@NonNull String str, Object... objArr) {
        Log.i("AppMetrica-Attribution", String.format(str, objArr));
    }

    /* JADX INFO: renamed from: a */
    public static void m130084a(@NonNull Throwable th, @NonNull String str, Object... objArr) {
        Log.e("AppMetrica-Attribution", String.format(str, objArr), th);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m130085a(String str) {
        return m130087b(str) != null;
    }

    /* JADX INFO: renamed from: a */
    static boolean m130086a(@Nullable Throwable th) {
        String string;
        if (th != null) {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th.printStackTrace(printWriter);
            string = stringWriter.toString();
            printWriter.close();
        } else {
            string = "";
        }
        return !TextUtils.isEmpty(string) && f144874b.matcher(string).find();
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static Class m130087b(@NonNull String str) {
        try {
            return Class.forName(str, false, C19871B2.class.getClassLoader());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    static void m130088b() {
        Log.i(MBridgeRevenueParamsEntity.ATTRIBUTION_PLATFORM_APP_METRICA, "Initializing of Metrica, " + C20196O2.m130860a("release") + " type, Version 5.0.0, API Level " + YandexMetrica.getLibraryApiLevel() + ", Dated 18.05.2022.");
    }

    /* JADX INFO: renamed from: b */
    public static void m130089b(@NonNull String str, Object... objArr) {
        Log.w("AppMetrica-Attribution", String.format(str, objArr));
    }

    /* JADX INFO: renamed from: b */
    static boolean m130090b(@Nullable Throwable th) {
        String string;
        if (th != null) {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th.printStackTrace(printWriter);
            string = stringWriter.toString();
            printWriter.close();
        } else {
            string = "";
        }
        return !TextUtils.isEmpty(string) && f144873a.matcher(string).find();
    }

    /* JADX INFO: renamed from: c */
    public static String m130091c(String str) {
        String strM130860a;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
        sb.append("5.0.0");
        sb.append(".");
        sb.append("45001354");
        sb.append(" (");
        String str2 = Build.MODEL;
        String str3 = Build.MANUFACTURER;
        if (str2.startsWith(str3)) {
            strM130860a = C20196O2.m130860a(str2);
        } else {
            strM130860a = C20196O2.m130860a(str3) + " " + str2;
        }
        sb.append(strM130860a);
        sb.append("; Android ");
        sb.append(Build.VERSION.RELEASE);
        sb.append(")");
        return sb.toString();
    }
}
