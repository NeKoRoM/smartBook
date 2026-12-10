package com.google.android.material.ripple;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Log;
import android.util.StateSet;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.ColorUtils;
import com.google.android.material.color.MaterialColors;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo
public class RippleUtils {

    /* JADX INFO: renamed from: a */
    public static final boolean f84115a = true;

    /* JADX INFO: renamed from: b */
    private static final int[] f84116b = {R.attr.state_pressed};

    /* JADX INFO: renamed from: c */
    private static final int[] f84117c = {R.attr.state_hovered, R.attr.state_focused};

    /* JADX INFO: renamed from: d */
    private static final int[] f84118d = {R.attr.state_focused};

    /* JADX INFO: renamed from: e */
    private static final int[] f84119e = {R.attr.state_hovered};

    /* JADX INFO: renamed from: f */
    private static final int[] f84120f = {R.attr.state_selected, R.attr.state_pressed};

    /* JADX INFO: renamed from: g */
    private static final int[] f84121g = {R.attr.state_selected, R.attr.state_hovered, R.attr.state_focused};

    /* JADX INFO: renamed from: h */
    private static final int[] f84122h = {R.attr.state_selected, R.attr.state_focused};

    /* JADX INFO: renamed from: i */
    private static final int[] f84123i = {R.attr.state_selected, R.attr.state_hovered};

    /* JADX INFO: renamed from: j */
    private static final int[] f84124j = {R.attr.state_selected};

    /* JADX INFO: renamed from: k */
    private static final int[] f84125k = {R.attr.state_enabled, R.attr.state_pressed};

    /* JADX INFO: renamed from: l */
    static final String f84126l = RippleUtils.class.getSimpleName();

    @RequiresApi
    private static class RippleUtilsLollipop {
        /* JADX INFO: Access modifiers changed from: private */
        @DoNotInline
        /* JADX INFO: renamed from: b */
        public static Drawable m77380b(@NonNull Context context, @Px int i3) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setShape(1);
            return new RippleDrawable(MaterialColors.m75904g(context, com.google.android.material.R.attr.f81218k, ColorStateList.valueOf(0)), null, new InsetDrawable((Drawable) gradientDrawable, i3, i3, i3, i3));
        }
    }

    /* JADX INFO: renamed from: a */
    public static ColorStateList m77373a(ColorStateList colorStateList) {
        if (f84115a) {
            int[] iArr = f84118d;
            return new ColorStateList(new int[][]{f84124j, iArr, StateSet.NOTHING}, new int[]{m77376d(colorStateList, f84120f), m77376d(colorStateList, iArr), m77376d(colorStateList, f84116b)});
        }
        int[] iArr2 = f84120f;
        int[] iArr3 = f84121g;
        int[] iArr4 = f84122h;
        int[] iArr5 = f84123i;
        int[] iArr6 = f84116b;
        int[] iArr7 = f84117c;
        int[] iArr8 = f84118d;
        int[] iArr9 = f84119e;
        return new ColorStateList(new int[][]{iArr2, iArr3, iArr4, iArr5, f84124j, iArr6, iArr7, iArr8, iArr9, StateSet.NOTHING}, new int[]{m77376d(colorStateList, iArr2), m77376d(colorStateList, iArr3), m77376d(colorStateList, iArr4), m77376d(colorStateList, iArr5), 0, m77376d(colorStateList, iArr6), m77376d(colorStateList, iArr7), m77376d(colorStateList, iArr8), m77376d(colorStateList, iArr9), 0});
    }

    /* JADX INFO: renamed from: b */
    public static Drawable m77374b(Context context, int i3) {
        return RippleUtilsLollipop.m77380b(context, i3);
    }

    /* JADX INFO: renamed from: c */
    private static int m77375c(int i3) {
        return ColorUtils.m27088o(i3, Math.min(Color.alpha(i3) * 2, 255));
    }

    /* JADX INFO: renamed from: d */
    private static int m77376d(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return f84115a ? m77375c(colorForState) : colorForState;
    }

    /* JADX INFO: renamed from: e */
    public static ColorStateList m77377e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 22 && i3 <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0 && Color.alpha(colorStateList.getColorForState(f84125k, 0)) != 0) {
            Log.w(f84126l, "Use a non-transparent color for the default color as it will be used to finish ripple animations.");
        }
        return colorStateList;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m77378f(int[] iArr) {
        boolean z2 = false;
        boolean z3 = false;
        for (int i3 : iArr) {
            if (i3 == 16842910) {
                z2 = true;
            } else if (i3 == 16842908 || i3 == 16842919 || i3 == 16843623) {
                z3 = true;
            }
        }
        return z2 && z3;
    }
}
