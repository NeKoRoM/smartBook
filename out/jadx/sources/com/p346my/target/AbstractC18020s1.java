package com.p346my.target;

/* JADX INFO: renamed from: com.my.target.s1 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC18020s1 {
    /* JADX INFO: renamed from: a */
    public static int m117868a(float f3, float f4) {
        float f5 = f3 - f4;
        if (f5 > 1.0E-6f) {
            return 1;
        }
        return f5 < -1.0E-6f ? -1 : 0;
    }
}
