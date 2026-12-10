package com.google.android.material.textview;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

/* JADX INFO: loaded from: classes8.dex */
public class MaterialTextView extends AppCompatTextView {
    public MaterialTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public MaterialTextView(Context context, AttributeSet attributeSet, int i3) {
        super(MaterialThemeOverlay.m78534c(context, attributeSet, i3, 0), attributeSet, i3);
        m78527B(attributeSet, i3, 0);
    }

    /* JADX INFO: renamed from: A */
    private static int m78526A(Resources.Theme theme, AttributeSet attributeSet, int i3, int i4) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, com.google.android.material.R.styleable.f81860X4, i3, i4);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(com.google.android.material.R.styleable.f81870Y4, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* JADX INFO: renamed from: B */
    private void m78527B(AttributeSet attributeSet, int i3, int i4) {
        int iM78526A;
        Context context = getContext();
        if (m78531z(context)) {
            Resources.Theme theme = context.getTheme();
            if (m78529D(context, theme, attributeSet, i3, i4) || (iM78526A = m78526A(theme, attributeSet, i3, i4)) == -1) {
                return;
            }
            m78530y(theme, iM78526A);
        }
    }

    /* JADX INFO: renamed from: C */
    private static int m78528C(Context context, TypedArray typedArray, int... iArr) {
        int iM77342d = -1;
        for (int i3 = 0; i3 < iArr.length && iM77342d < 0; i3++) {
            iM77342d = MaterialResources.m77342d(context, typedArray, iArr[i3], -1);
        }
        return iM77342d;
    }

    /* JADX INFO: renamed from: D */
    private static boolean m78529D(Context context, Resources.Theme theme, AttributeSet attributeSet, int i3, int i4) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, com.google.android.material.R.styleable.f81860X4, i3, i4);
        int iM78528C = m78528C(context, typedArrayObtainStyledAttributes, com.google.android.material.R.styleable.f81880Z4, com.google.android.material.R.styleable.f81891a5);
        typedArrayObtainStyledAttributes.recycle();
        return iM78528C != -1;
    }

    /* JADX INFO: renamed from: y */
    private void m78530y(Resources.Theme theme, int i3) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(i3, com.google.android.material.R.styleable.f81820T4);
        int iM78528C = m78528C(getContext(), typedArrayObtainStyledAttributes, com.google.android.material.R.styleable.f81840V4, com.google.android.material.R.styleable.f81850W4);
        typedArrayObtainStyledAttributes.recycle();
        if (iM78528C >= 0) {
            setLineHeight(iM78528C);
        }
    }

    /* JADX INFO: renamed from: z */
    private static boolean m78531z(Context context) {
        return MaterialAttributes.m77334b(context, com.google.android.material.R.attr.f81167B0, true);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextAppearance(Context context, int i3) {
        super.setTextAppearance(context, i3);
        if (m78531z(context)) {
            m78530y(context.getTheme(), i3);
        }
    }
}
