package com.google.android.material.color;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import com.google.android.material.R;
import com.google.android.material.resources.MaterialAttributes;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialColors {
    /* JADX INFO: renamed from: a */
    public static int m75898a(int i3, int i4) {
        return ColorUtils.m27088o(i3, (Color.alpha(i3) * i4) / 255);
    }

    /* JADX INFO: renamed from: b */
    public static int m75899b(Context context, int i3, int i4) {
        Integer numM75903f = m75903f(context, i3);
        return numM75903f != null ? numM75903f.intValue() : i4;
    }

    /* JADX INFO: renamed from: c */
    public static int m75900c(Context context, int i3, String str) {
        return m75911n(context, MaterialAttributes.m77337e(context, i3, str));
    }

    /* JADX INFO: renamed from: d */
    public static int m75901d(View view, int i3) {
        return m75911n(view.getContext(), MaterialAttributes.m77338f(view, i3));
    }

    /* JADX INFO: renamed from: e */
    public static int m75902e(View view, int i3, int i4) {
        return m75899b(view.getContext(), i3, i4);
    }

    /* JADX INFO: renamed from: f */
    public static Integer m75903f(Context context, int i3) {
        TypedValue typedValueM77333a = MaterialAttributes.m77333a(context, i3);
        if (typedValueM77333a != null) {
            return Integer.valueOf(m75911n(context, typedValueM77333a));
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static ColorStateList m75904g(Context context, int i3, ColorStateList colorStateList) {
        TypedValue typedValueM77333a = MaterialAttributes.m77333a(context, i3);
        ColorStateList colorStateListM75912o = typedValueM77333a != null ? m75912o(context, typedValueM77333a) : null;
        return colorStateListM75912o == null ? colorStateList : colorStateListM75912o;
    }

    /* JADX INFO: renamed from: h */
    public static ColorStateList m75905h(Context context, int i3) {
        TypedValue typedValueM77333a = MaterialAttributes.m77333a(context, i3);
        if (typedValueM77333a == null) {
            return null;
        }
        int i4 = typedValueM77333a.resourceId;
        if (i4 != 0) {
            return ContextCompat.getColorStateList(context, i4);
        }
        int i5 = typedValueM77333a.data;
        if (i5 != 0) {
            return ColorStateList.valueOf(i5);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m75906i(int i3) {
        return i3 != 0 && ColorUtils.m27079f(i3) > 0.5d;
    }

    /* JADX INFO: renamed from: j */
    static boolean m75907j(Context context) {
        return MaterialAttributes.m77334b(context, R.attr.f81174F, true);
    }

    /* JADX INFO: renamed from: k */
    public static int m75908k(int i3, int i4) {
        return ColorUtils.m27083j(i4, i3);
    }

    /* JADX INFO: renamed from: l */
    public static int m75909l(int i3, int i4, float f3) {
        return m75908k(i3, ColorUtils.m27088o(i4, Math.round(Color.alpha(i4) * f3)));
    }

    /* JADX INFO: renamed from: m */
    public static int m75910m(View view, int i3, int i4, float f3) {
        return m75909l(m75901d(view, i3), m75901d(view, i4), f3);
    }

    /* JADX INFO: renamed from: n */
    private static int m75911n(Context context, TypedValue typedValue) {
        int i3 = typedValue.resourceId;
        return i3 != 0 ? ContextCompat.getColor(context, i3) : typedValue.data;
    }

    /* JADX INFO: renamed from: o */
    private static ColorStateList m75912o(Context context, TypedValue typedValue) {
        int i3 = typedValue.resourceId;
        return i3 != 0 ? ContextCompat.getColorStateList(context, i3) : ColorStateList.valueOf(typedValue.data);
    }
}
