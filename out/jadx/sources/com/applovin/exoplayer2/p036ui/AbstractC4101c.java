package com.applovin.exoplayer2.p036ui;

import android.graphics.Color;
import com.applovin.impl.AbstractC5288xp;

/* JADX INFO: renamed from: com.applovin.exoplayer2.ui.c */
/* JADX INFO: loaded from: classes12.dex */
abstract class AbstractC4101c {
    /* JADX INFO: renamed from: a */
    public static String m45578a(int i3) {
        return AbstractC5288xp.m53934a("rgba(%d,%d,%d,%.3f)", Integer.valueOf(Color.red(i3)), Integer.valueOf(Color.green(i3)), Integer.valueOf(Color.blue(i3)), Double.valueOf(((double) Color.alpha(i3)) / 255.0d));
    }

    /* JADX INFO: renamed from: a */
    public static String m45579a(String str) {
        return "." + str + ",." + str + " *";
    }
}
