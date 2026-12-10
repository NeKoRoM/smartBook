package com.applovin.impl;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;

/* JADX INFO: renamed from: com.applovin.impl.x2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C5265x2 {

    /* JADX INFO: renamed from: g */
    public static final C5265x2 f60204g = new C5265x2(-1, -16777216, 0, 0, -1, null);

    /* JADX INFO: renamed from: a */
    public final int f60205a;

    /* JADX INFO: renamed from: b */
    public final int f60206b;

    /* JADX INFO: renamed from: c */
    public final int f60207c;

    /* JADX INFO: renamed from: d */
    public final int f60208d;

    /* JADX INFO: renamed from: e */
    public final int f60209e;

    /* JADX INFO: renamed from: f */
    public final Typeface f60210f;

    public C5265x2(int i3, int i4, int i5, int i6, int i7, Typeface typeface) {
        this.f60205a = i3;
        this.f60206b = i4;
        this.f60207c = i5;
        this.f60208d = i6;
        this.f60209e = i7;
        this.f60210f = typeface;
    }

    /* JADX INFO: renamed from: a */
    public static C5265x2 m53670a(CaptioningManager.CaptionStyle captionStyle) {
        return AbstractC5288xp.f60487a >= 21 ? m53672c(captionStyle) : m53671b(captionStyle);
    }

    /* JADX INFO: renamed from: b */
    private static C5265x2 m53671b(CaptioningManager.CaptionStyle captionStyle) {
        return new C5265x2(captionStyle.foregroundColor, captionStyle.backgroundColor, 0, captionStyle.edgeType, captionStyle.edgeColor, captionStyle.getTypeface());
    }

    /* JADX INFO: renamed from: c */
    private static C5265x2 m53672c(CaptioningManager.CaptionStyle captionStyle) {
        return new C5265x2(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : f60204g.f60205a, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : f60204g.f60206b, captionStyle.hasWindowColor() ? captionStyle.windowColor : f60204g.f60207c, captionStyle.hasEdgeType() ? captionStyle.edgeType : f60204g.f60208d, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : f60204g.f60209e, captionStyle.getTypeface());
    }
}
