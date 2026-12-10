package com.iab.omid.library.bytedance2.devicevolume;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.devicevolume.a */
/* JADX INFO: loaded from: classes8.dex */
public class C12676a {
    /* JADX INFO: renamed from: a */
    public float m89475a(int i3, int i4) {
        if (i4 <= 0 || i3 <= 0) {
            return 0.0f;
        }
        float f3 = i3 / i4;
        if (f3 > 1.0f) {
            return 1.0f;
        }
        return f3;
    }
}
