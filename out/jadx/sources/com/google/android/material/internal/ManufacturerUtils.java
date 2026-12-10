package com.google.android.material.internal;

import android.os.Build;
import androidx.annotation.RestrictTo;
import java.util.Locale;

/* JADX INFO: loaded from: classes13.dex */
@RestrictTo
public class ManufacturerUtils {
    /* JADX INFO: renamed from: a */
    private static String m76892a() {
        String str = Build.MANUFACTURER;
        return str != null ? str.toLowerCase(Locale.ENGLISH) : "";
    }

    /* JADX INFO: renamed from: b */
    public static boolean m76893b() {
        return m76894c() || m76896e();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m76894c() {
        return m76892a().equals("lge");
    }

    /* JADX INFO: renamed from: d */
    public static boolean m76895d() {
        return m76892a().equals("meizu");
    }

    /* JADX INFO: renamed from: e */
    public static boolean m76896e() {
        return m76892a().equals("samsung");
    }
}
