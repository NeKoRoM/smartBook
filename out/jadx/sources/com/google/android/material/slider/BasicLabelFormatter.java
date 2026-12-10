package com.google.android.material.slider;

import java.util.Locale;

/* JADX INFO: loaded from: classes11.dex */
public final class BasicLabelFormatter implements LabelFormatter {
    @Override // com.google.android.material.slider.LabelFormatter
    /* JADX INFO: renamed from: a */
    public String mo77937a(float f3) {
        if (f3 >= 1.0E12f) {
            return String.format(Locale.US, "%.1fT", Float.valueOf(f3 / 1.0E12f));
        }
        if (f3 >= 1.0E9f) {
            return String.format(Locale.US, "%.1fB", Float.valueOf(f3 / 1.0E9f));
        }
        if (f3 >= 1000000.0f) {
            return String.format(Locale.US, "%.1fM", Float.valueOf(f3 / 1000000.0f));
        }
        return f3 >= 1000.0f ? String.format(Locale.US, "%.1fK", Float.valueOf(f3 / 1000.0f)) : String.format(Locale.US, "%.0f", Float.valueOf(f3));
    }
}
