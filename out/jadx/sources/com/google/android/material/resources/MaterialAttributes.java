package com.google.android.material.resources;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo
public class MaterialAttributes {
    /* JADX INFO: renamed from: a */
    public static TypedValue m77333a(Context context, int i3) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i3, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m77334b(Context context, int i3, boolean z2) {
        TypedValue typedValueM77333a = m77333a(context, i3);
        if (typedValueM77333a == null || typedValueM77333a.type != 18) {
            return z2;
        }
        return typedValueM77333a.data != 0;
    }

    /* JADX INFO: renamed from: c */
    public static int m77335c(Context context, int i3, int i4) {
        TypedValue typedValueM77333a = m77333a(context, i3);
        return (typedValueM77333a == null || typedValueM77333a.type != 16) ? i4 : typedValueM77333a.data;
    }

    /* JADX INFO: renamed from: d */
    public static int m77336d(Context context, int i3, String str) {
        return m77337e(context, i3, str).data;
    }

    /* JADX INFO: renamed from: e */
    public static TypedValue m77337e(Context context, int i3, String str) {
        TypedValue typedValueM77333a = m77333a(context, i3);
        if (typedValueM77333a != null) {
            return typedValueM77333a;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i3)));
    }

    /* JADX INFO: renamed from: f */
    public static TypedValue m77338f(View view, int i3) {
        return m77337e(view.getContext(), i3, view.getClass().getCanonicalName());
    }
}
