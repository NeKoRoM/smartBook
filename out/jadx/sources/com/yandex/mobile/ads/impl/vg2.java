package com.yandex.mobile.ads.impl;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class vg2 {
    /* JADX INFO: renamed from: a */
    public static float m141998a(View view) {
        return view.getZ();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m141999b(View view) {
        if (!view.isAttachedToWindow() || !view.isShown()) {
            return false;
        }
        while (view != null) {
            if (view.getAlpha() == 0.0f) {
                return false;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static String m142000c(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        int visibility = view.getVisibility();
        if (visibility != 0) {
            if (visibility != 4) {
                return visibility != 8 ? "viewNotVisible" : "viewGone";
            }
            return "viewInvisible";
        }
        if (view.getAlpha() == 0.0f) {
            return "viewAlphaZero";
        }
        return null;
    }
}
