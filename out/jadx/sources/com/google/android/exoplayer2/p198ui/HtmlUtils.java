package com.google.android.exoplayer2.p198ui;

import android.graphics.Color;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
final class HtmlUtils {
    /* JADX INFO: renamed from: a */
    public static String m72894a(String str) {
        return "." + str + ",." + str + " *";
    }

    /* JADX INFO: renamed from: b */
    public static String m72895b(int i3) {
        return Util.m73963D("rgba(%d,%d,%d,%.3f)", Integer.valueOf(Color.red(i3)), Integer.valueOf(Color.green(i3)), Integer.valueOf(Color.blue(i3)), Double.valueOf(((double) Color.alpha(i3)) / 255.0d));
    }
}
