package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.ColorUtils;

/* JADX INFO: loaded from: classes10.dex */
@RestrictTo
public class ThemeUtils {

    /* JADX INFO: renamed from: a */
    private static final ThreadLocal f3479a = new ThreadLocal();

    /* JADX INFO: renamed from: b */
    static final int[] f3480b = {-16842910};

    /* JADX INFO: renamed from: c */
    static final int[] f3481c = {R.attr.state_focused};

    /* JADX INFO: renamed from: d */
    static final int[] f3482d = {R.attr.state_activated};

    /* JADX INFO: renamed from: e */
    static final int[] f3483e = {R.attr.state_pressed};

    /* JADX INFO: renamed from: f */
    static final int[] f3484f = {R.attr.state_checked};

    /* JADX INFO: renamed from: g */
    static final int[] f3485g = {R.attr.state_selected};

    /* JADX INFO: renamed from: h */
    static final int[] f3486h = {-16842919, -16842908};

    /* JADX INFO: renamed from: i */
    static final int[] f3487i = new int[0];

    /* JADX INFO: renamed from: j */
    private static final int[] f3488j = new int[1];

    /* JADX INFO: renamed from: a */
    public static void m1819a(View view, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(androidx.appcompat.R.styleable.f1863A0);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.R.styleable.f1888F0)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m1820b(Context context, int i3) {
        ColorStateList colorStateListM1823e = m1823e(context, i3);
        if (colorStateListM1823e != null && colorStateListM1823e.isStateful()) {
            return colorStateListM1823e.getColorForState(f3480b, colorStateListM1823e.getDefaultColor());
        }
        TypedValue typedValueM1824f = m1824f();
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValueM1824f, true);
        return m1822d(context, i3, typedValueM1824f.getFloat());
    }

    /* JADX INFO: renamed from: c */
    public static int m1821c(Context context, int i3) {
        int[] iArr = f3488j;
        iArr[0] = i3;
        TintTypedArray tintTypedArrayM1829u = TintTypedArray.m1829u(context, null, iArr);
        try {
            return tintTypedArrayM1829u.m1832b(0, 0);
        } finally {
            tintTypedArrayM1829u.m1850w();
        }
    }

    /* JADX INFO: renamed from: d */
    static int m1822d(Context context, int i3, float f3) {
        int iM1821c = m1821c(context, i3);
        return ColorUtils.m27088o(iM1821c, Math.round(Color.alpha(iM1821c) * f3));
    }

    /* JADX INFO: renamed from: e */
    public static ColorStateList m1823e(Context context, int i3) {
        int[] iArr = f3488j;
        iArr[0] = i3;
        TintTypedArray tintTypedArrayM1829u = TintTypedArray.m1829u(context, null, iArr);
        try {
            return tintTypedArrayM1829u.m1833c(0);
        } finally {
            tintTypedArrayM1829u.m1850w();
        }
    }

    /* JADX INFO: renamed from: f */
    private static TypedValue m1824f() {
        ThreadLocal threadLocal = f3479a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }
}
