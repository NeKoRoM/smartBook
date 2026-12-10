package com.google.android.material.theme.overlay;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.view.ContextThemeWrapper;

/* JADX INFO: loaded from: classes7.dex */
public class MaterialThemeOverlay {

    /* JADX INFO: renamed from: a */
    private static final int[] f85004a = {R.attr.theme, com.google.android.material.R.attr.f81173E0};

    /* JADX INFO: renamed from: b */
    private static final int[] f85005b = {com.google.android.material.R.attr.f81189R};

    /* JADX INFO: renamed from: a */
    private static int m78532a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f85004a);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != 0 ? resourceId : resourceId2;
    }

    /* JADX INFO: renamed from: b */
    private static int m78533b(Context context, AttributeSet attributeSet, int i3, int i4) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f85005b, i3, i4);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* JADX INFO: renamed from: c */
    public static Context m78534c(Context context, AttributeSet attributeSet, int i3, int i4) {
        int iM78533b = m78533b(context, attributeSet, i3, i4);
        boolean z2 = (context instanceof ContextThemeWrapper) && ((ContextThemeWrapper) context).m974c() == iM78533b;
        if (iM78533b == 0 || z2) {
            return context;
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, iM78533b);
        int iM78532a = m78532a(context, attributeSet);
        if (iM78532a != 0) {
            contextThemeWrapper.getTheme().applyStyle(iM78532a, true);
        }
        return contextThemeWrapper;
    }
}
