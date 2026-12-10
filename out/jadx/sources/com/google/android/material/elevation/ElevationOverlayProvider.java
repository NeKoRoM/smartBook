package com.google.android.material.elevation;

import android.content.Context;
import android.graphics.Color;
import androidx.core.graphics.ColorUtils;
import com.google.android.material.R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.resources.MaterialAttributes;

/* JADX INFO: loaded from: classes14.dex */
public class ElevationOverlayProvider {

    /* JADX INFO: renamed from: f */
    private static final int f83353f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a */
    private final boolean f83354a;

    /* JADX INFO: renamed from: b */
    private final int f83355b;

    /* JADX INFO: renamed from: c */
    private final int f83356c;

    /* JADX INFO: renamed from: d */
    private final int f83357d;

    /* JADX INFO: renamed from: e */
    private final float f83358e;

    public ElevationOverlayProvider(Context context) {
        this(MaterialAttributes.m77334b(context, R.attr.f81164A, false), MaterialColors.m75899b(context, R.attr.f81248z, 0), MaterialColors.m75899b(context, R.attr.f81246y, 0), MaterialColors.m75899b(context, R.attr.f81238u, 0), context.getResources().getDisplayMetrics().density);
    }

    public ElevationOverlayProvider(boolean z2, int i3, int i4, int i5, float f3) {
        this.f83354a = z2;
        this.f83355b = i3;
        this.f83356c = i4;
        this.f83357d = i5;
        this.f83358e = f3;
    }

    /* JADX INFO: renamed from: f */
    private boolean m76568f(int i3) {
        return ColorUtils.m27088o(i3, 255) == this.f83357d;
    }

    /* JADX INFO: renamed from: a */
    public float m76569a(float f3) {
        float f4 = this.f83358e;
        if (f4 <= 0.0f || f3 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f3 / f4)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    /* JADX INFO: renamed from: b */
    public int m76570b(int i3, float f3) {
        int i4;
        float fM76569a = m76569a(f3);
        int iAlpha = Color.alpha(i3);
        int iM75909l = MaterialColors.m75909l(ColorUtils.m27088o(i3, 255), this.f83355b, fM76569a);
        if (fM76569a > 0.0f && (i4 = this.f83356c) != 0) {
            iM75909l = MaterialColors.m75908k(iM75909l, ColorUtils.m27088o(i4, f83353f));
        }
        return ColorUtils.m27088o(iM75909l, iAlpha);
    }

    /* JADX INFO: renamed from: c */
    public int m76571c(int i3, float f3) {
        return (this.f83354a && m76568f(i3)) ? m76570b(i3, f3) : i3;
    }

    /* JADX INFO: renamed from: d */
    public int m76572d(float f3) {
        return m76571c(this.f83357d, f3);
    }

    /* JADX INFO: renamed from: e */
    public boolean m76573e() {
        return this.f83354a;
    }
}
