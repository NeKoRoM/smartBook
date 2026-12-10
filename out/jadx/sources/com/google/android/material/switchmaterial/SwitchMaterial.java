package com.google.android.material.switchmaterial;

import android.content.res.ColorStateList;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.elevation.ElevationOverlayProvider;
import com.google.android.material.internal.ViewUtils;

/* JADX INFO: loaded from: classes10.dex */
public class SwitchMaterial extends SwitchCompat {

    /* JADX INFO: renamed from: g */
    private static final int f84664g = R.style.f81572K;

    /* JADX INFO: renamed from: h */
    private static final int[][] f84665h = {new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: b */
    private final ElevationOverlayProvider f84666b;

    /* JADX INFO: renamed from: c */
    private ColorStateList f84667c;

    /* JADX INFO: renamed from: d */
    private ColorStateList f84668d;

    /* JADX INFO: renamed from: f */
    private boolean f84669f;

    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.f84667c == null) {
            int iM75901d = MaterialColors.m75901d(this, R.attr.f81238u);
            int iM75901d2 = MaterialColors.m75901d(this, R.attr.f81216j);
            float dimension = getResources().getDimension(R.dimen.f81318H0);
            if (this.f84666b.m76573e()) {
                dimension += ViewUtils.m77048m(this);
            }
            int iM76571c = this.f84666b.m76571c(iM75901d, dimension);
            int[][] iArr = f84665h;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = MaterialColors.m75909l(iM75901d, iM75901d2, 1.0f);
            iArr2[1] = iM76571c;
            iArr2[2] = MaterialColors.m75909l(iM75901d, iM75901d2, 0.38f);
            iArr2[3] = iM76571c;
            this.f84667c = new ColorStateList(iArr, iArr2);
        }
        return this.f84667c;
    }

    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.f84668d == null) {
            int[][] iArr = f84665h;
            int[] iArr2 = new int[iArr.length];
            int iM75901d = MaterialColors.m75901d(this, R.attr.f81238u);
            int iM75901d2 = MaterialColors.m75901d(this, R.attr.f81216j);
            int iM75901d3 = MaterialColors.m75901d(this, R.attr.f81230q);
            iArr2[0] = MaterialColors.m75909l(iM75901d, iM75901d2, 0.54f);
            iArr2[1] = MaterialColors.m75909l(iM75901d, iM75901d3, 0.32f);
            iArr2[2] = MaterialColors.m75909l(iM75901d, iM75901d2, 0.12f);
            iArr2[3] = MaterialColors.m75909l(iM75901d, iM75901d3, 0.12f);
            this.f84668d = new ColorStateList(iArr, iArr2);
        }
        return this.f84668d;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f84669f && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.f84669f && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z2) {
        this.f84669f = z2;
        if (z2) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        } else {
            setThumbTintList(null);
            setTrackTintList(null);
        }
    }
}
