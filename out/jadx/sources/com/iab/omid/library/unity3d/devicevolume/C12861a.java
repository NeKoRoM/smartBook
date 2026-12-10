package com.iab.omid.library.unity3d.devicevolume;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.devicevolume.a */
/* JADX INFO: loaded from: classes2.dex */
public class C12861a {
    /* JADX INFO: renamed from: a */
    public float m90407a(int i3, int i4) {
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
