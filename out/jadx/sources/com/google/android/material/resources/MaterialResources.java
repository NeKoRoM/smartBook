package com.google.android.material.resources;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import androidx.annotation.RestrictTo;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.TintTypedArray;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes7.dex */
@RestrictTo
public class MaterialResources {
    /* JADX INFO: renamed from: a */
    public static ColorStateList m77339a(Context context, TypedArray typedArray, int i3) {
        int resourceId;
        ColorStateList colorStateListM874a;
        return (!typedArray.hasValue(i3) || (resourceId = typedArray.getResourceId(i3, 0)) == 0 || (colorStateListM874a = AppCompatResources.m874a(context, resourceId)) == null) ? typedArray.getColorStateList(i3) : colorStateListM874a;
    }

    /* JADX INFO: renamed from: b */
    public static ColorStateList m77340b(Context context, TintTypedArray tintTypedArray, int i3) {
        int iM1844n;
        ColorStateList colorStateListM874a;
        return (!tintTypedArray.m1849s(i3) || (iM1844n = tintTypedArray.m1844n(i3, 0)) == 0 || (colorStateListM874a = AppCompatResources.m874a(context, iM1844n)) == null) ? tintTypedArray.m1833c(i3) : colorStateListM874a;
    }

    /* JADX INFO: renamed from: c */
    private static int m77341c(TypedValue typedValue) {
        return Build.VERSION.SDK_INT >= 22 ? typedValue.getComplexUnit() : typedValue.data & 15;
    }

    /* JADX INFO: renamed from: d */
    public static int m77342d(Context context, TypedArray typedArray, int i3, int i4) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i3, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i3, i4);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i4);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    /* JADX INFO: renamed from: e */
    public static Drawable m77343e(Context context, TypedArray typedArray, int i3) {
        int resourceId;
        Drawable drawableM875b;
        return (!typedArray.hasValue(i3) || (resourceId = typedArray.getResourceId(i3, 0)) == 0 || (drawableM875b = AppCompatResources.m875b(context, resourceId)) == null) ? typedArray.getDrawable(i3) : drawableM875b;
    }

    /* JADX INFO: renamed from: f */
    public static float m77344f(Context context) {
        return context.getResources().getConfiguration().fontScale;
    }

    /* JADX INFO: renamed from: g */
    static int m77345g(TypedArray typedArray, int i3, int i4) {
        return typedArray.hasValue(i3) ? i3 : i4;
    }

    /* JADX INFO: renamed from: h */
    public static TextAppearance m77346h(Context context, TypedArray typedArray, int i3) {
        int resourceId;
        if (!typedArray.hasValue(i3) || (resourceId = typedArray.getResourceId(i3, 0)) == 0) {
            return null;
        }
        return new TextAppearance(context, resourceId);
    }

    /* JADX INFO: renamed from: i */
    public static int m77347i(Context context, int i3, int i4) {
        if (i3 == 0) {
            return i4;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, R.styleable.f81696H7);
        TypedValue typedValue = new TypedValue();
        boolean value = typedArrayObtainStyledAttributes.getValue(R.styleable.f81707I7, typedValue);
        typedArrayObtainStyledAttributes.recycle();
        if (value) {
            return m77341c(typedValue) == 2 ? Math.round(TypedValue.complexToFloat(typedValue.data) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
        }
        return i4;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m77348j(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m77349k(Context context) {
        return context.getResources().getConfiguration().fontScale >= 2.0f;
    }
}
