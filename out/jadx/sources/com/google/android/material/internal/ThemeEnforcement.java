package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.TintTypedArray;
import com.google.android.material.R;
import com.google.android.material.resources.MaterialAttributes;

/* JADX INFO: loaded from: classes8.dex */
@RestrictTo
public final class ThemeEnforcement {

    /* JADX INFO: renamed from: a */
    private static final int[] f83770a = {R.attr.f81234s};

    /* JADX INFO: renamed from: b */
    private static final int[] f83771b = {R.attr.f81236t};

    /* JADX INFO: renamed from: a */
    public static void m77010a(Context context) {
        m77014e(context, f83770a, "Theme.AppCompat");
    }

    /* JADX INFO: renamed from: b */
    private static void m77011b(Context context, AttributeSet attributeSet, int i3, int i4) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f82093s9, i3, i4);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.f82115u9, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z2) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R.attr.f81178H, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                m77012c(context);
            }
        }
        m77010a(context);
    }

    /* JADX INFO: renamed from: c */
    public static void m77012c(Context context) {
        m77014e(context, f83771b, "Theme.MaterialComponents");
    }

    /* JADX INFO: renamed from: d */
    private static void m77013d(Context context, AttributeSet attributeSet, int[] iArr, int i3, int i4, int... iArr2) {
        boolean zM77015f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f82093s9, i3, i4);
        if (!typedArrayObtainStyledAttributes.getBoolean(R.styleable.f82126v9, false)) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (iArr2 == null || iArr2.length == 0) {
            zM77015f = typedArrayObtainStyledAttributes.getResourceId(R.styleable.f82104t9, -1) != -1;
        } else {
            zM77015f = m77015f(context, attributeSet, iArr, i3, i4, iArr2);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!zM77015f) {
            throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m77014e(Context context, int[] iArr, String str) {
        if (m77017h(context, iArr)) {
            return;
        }
        throw new IllegalArgumentException("The style on this component requires your app theme to be " + str + " (or a descendant).");
    }

    /* JADX INFO: renamed from: f */
    private static boolean m77015f(Context context, AttributeSet attributeSet, int[] iArr, int i3, int i4, int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i3, i4);
        for (int i5 : iArr2) {
            if (typedArrayObtainStyledAttributes.getResourceId(i5, -1) == -1) {
                typedArrayObtainStyledAttributes.recycle();
                return false;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return true;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m77016g(Context context) {
        return MaterialAttributes.m77334b(context, R.attr.f81176G, false);
    }

    /* JADX INFO: renamed from: h */
    private static boolean m77017h(Context context, int[] iArr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i3 = 0; i3 < iArr.length; i3++) {
            if (!typedArrayObtainStyledAttributes.hasValue(i3)) {
                typedArrayObtainStyledAttributes.recycle();
                return false;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static TypedArray m77018i(Context context, AttributeSet attributeSet, int[] iArr, int i3, int i4, int... iArr2) {
        m77011b(context, attributeSet, i3, i4);
        m77013d(context, attributeSet, iArr, i3, i4, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i3, i4);
    }

    /* JADX INFO: renamed from: j */
    public static TintTypedArray m77019j(Context context, AttributeSet attributeSet, int[] iArr, int i3, int i4, int... iArr2) {
        m77011b(context, attributeSet, i3, i4);
        m77013d(context, attributeSet, iArr, i3, i4, iArr2);
        return TintTypedArray.m1830v(context, attributeSet, iArr, i3, i4);
    }
}
