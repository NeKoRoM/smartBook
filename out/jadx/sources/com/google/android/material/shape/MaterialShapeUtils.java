package com.google.android.material.shape;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.internal.ViewUtils;

/* JADX INFO: loaded from: classes12.dex */
public class MaterialShapeUtils {
    /* JADX INFO: renamed from: a */
    static CornerTreatment m77586a(int i3) {
        if (i3 != 0) {
            return i3 != 1 ? m77587b() : new CutCornerTreatment();
        }
        return new RoundedCornerTreatment();
    }

    /* JADX INFO: renamed from: b */
    static CornerTreatment m77587b() {
        return new RoundedCornerTreatment();
    }

    /* JADX INFO: renamed from: c */
    static EdgeTreatment m77588c() {
        return new EdgeTreatment();
    }

    /* JADX INFO: renamed from: d */
    public static void m77589d(View view, float f3) {
        Drawable background = view.getBackground();
        if (background instanceof MaterialShapeDrawable) {
            ((MaterialShapeDrawable) background).m77559Z(f3);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m77590e(View view) {
        Drawable background = view.getBackground();
        if (background instanceof MaterialShapeDrawable) {
            m77591f(view, (MaterialShapeDrawable) background);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m77591f(View view, MaterialShapeDrawable materialShapeDrawable) {
        if (materialShapeDrawable.m77554R()) {
            materialShapeDrawable.m77563d0(ViewUtils.m77048m(view));
        }
    }
}
