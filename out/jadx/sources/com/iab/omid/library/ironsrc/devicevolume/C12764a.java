package com.iab.omid.library.ironsrc.devicevolume;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.devicevolume.a */
/* JADX INFO: loaded from: classes5.dex */
public class C12764a {
    /* JADX INFO: renamed from: a */
    public float m89919a(int i3, int i4) {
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
