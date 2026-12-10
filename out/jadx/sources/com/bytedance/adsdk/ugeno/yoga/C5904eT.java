package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.yoga.eT */
/* JADX INFO: loaded from: classes10.dex */
public class C5904eT {
    public static long YFl(float f3, float f4) {
        return ((long) Float.floatToRawIntBits(f4)) | (((long) Float.floatToRawIntBits(f3)) << 32);
    }

    public static long YFl(int i3, int i4) {
        return YFl(i3, i4);
    }
}
