package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: classes.dex */
public final class n30 extends RuntimeException {
    public n30(int i3) {
        super(m139015a(i3));
    }

    /* JADX INFO: renamed from: a */
    private static String m139015a(int i3) {
        if (i3 == 1) {
            return "Player release timed out.";
        }
        if (i3 != 2) {
            return i3 != 3 ? "Undefined timeout." : "Detaching surface timed out.";
        }
        return "Setting foreground mode timed out.";
    }
}
