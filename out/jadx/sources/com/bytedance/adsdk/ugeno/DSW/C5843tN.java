package com.bytedance.adsdk.ugeno.DSW;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.DSW.tN */
/* JADX INFO: loaded from: classes12.dex */
public final class C5843tN {
    public static float YFl(String str, float f3) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException unused) {
            return f3;
        }
    }

    public static int YFl(String str, int i3) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i3;
        }
    }

    public static long YFl(String str, long j3) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j3;
        }
    }

    public static boolean YFl(String str, boolean z2) {
        try {
            return Boolean.parseBoolean(str);
        } catch (NumberFormatException unused) {
            return z2;
        }
    }
}
