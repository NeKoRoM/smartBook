package com.google.android.material.color;

import android.os.Build;

/* JADX INFO: renamed from: com.google.android.material.color.i */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC10503i {
    /* JADX INFO: renamed from: a */
    public static ColorResourcesOverride m75926a() {
        int i3 = Build.VERSION.SDK_INT;
        if ((30 > i3 || i3 > 33) && i3 < 34) {
            return null;
        }
        return ResourcesLoaderColorResourcesOverride.m75913b();
    }
}
