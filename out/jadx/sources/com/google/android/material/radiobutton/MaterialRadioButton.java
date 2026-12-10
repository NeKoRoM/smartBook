package com.google.android.material.radiobutton;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.widget.CompoundButtonCompat;
import com.google.android.material.R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

/* JADX INFO: loaded from: classes14.dex */
public class MaterialRadioButton extends AppCompatRadioButton {

    /* JADX INFO: renamed from: i */
    private static final int f84081i = R.style.f81571J;

    /* JADX INFO: renamed from: j */
    private static final int[][] f84082j = {new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: g */
    private ColorStateList f84083g;

    /* JADX INFO: renamed from: h */
    private boolean f84084h;

    public MaterialRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f81223m0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialRadioButton(Context context, AttributeSet attributeSet, int i3) {
        int i4 = f84081i;
        super(MaterialThemeOverlay.m78534c(context, attributeSet, i3, i4), attributeSet, i3);
        Context context2 = getContext();
        TypedArray typedArrayM77018i = ThemeEnforcement.m77018i(context2, attributeSet, R.styleable.f81748M4, i3, i4, new int[0]);
        if (typedArrayM77018i.hasValue(R.styleable.f81759N4)) {
            CompoundButtonCompat.m28656d(this, MaterialResources.m77339a(context2, typedArrayM77018i, R.styleable.f81759N4));
        }
        this.f84084h = typedArrayM77018i.getBoolean(R.styleable.f81770O4, false);
        typedArrayM77018i.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f84083g == null) {
            int iM75901d = MaterialColors.m75901d(this, R.attr.f81216j);
            int iM75901d2 = MaterialColors.m75901d(this, R.attr.f81230q);
            int iM75901d3 = MaterialColors.m75901d(this, R.attr.f81238u);
            int[][] iArr = f84082j;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = MaterialColors.m75909l(iM75901d3, iM75901d, 1.0f);
            iArr2[1] = MaterialColors.m75909l(iM75901d3, iM75901d2, 0.54f);
            iArr2[2] = MaterialColors.m75909l(iM75901d3, iM75901d2, 0.38f);
            iArr2[3] = MaterialColors.m75909l(iM75901d3, iM75901d2, 0.38f);
            this.f84083g = new ColorStateList(iArr, iArr2);
        }
        return this.f84083g;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f84084h && CompoundButtonCompat.m28654b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z2) {
        this.f84084h = z2;
        if (z2) {
            CompoundButtonCompat.m28656d(this, getMaterialThemeColorsTintList());
        } else {
            CompoundButtonCompat.m28656d(this, null);
        }
    }
}
