package com.google.android.exoplayer2.p198ui;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import com.google.android.exoplayer2.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class CaptionStyleCompat {

    /* JADX INFO: renamed from: g */
    public static final CaptionStyleCompat f79506g = new CaptionStyleCompat(-1, -16777216, 0, 0, -1, null);

    /* JADX INFO: renamed from: a */
    public final int f79507a;

    /* JADX INFO: renamed from: b */
    public final int f79508b;

    /* JADX INFO: renamed from: c */
    public final int f79509c;

    /* JADX INFO: renamed from: d */
    public final int f79510d;

    /* JADX INFO: renamed from: e */
    public final int f79511e;

    /* JADX INFO: renamed from: f */
    public final Typeface f79512f;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface EdgeType {
    }

    public CaptionStyleCompat(int i3, int i4, int i5, int i6, int i7, Typeface typeface) {
        this.f79507a = i3;
        this.f79508b = i4;
        this.f79509c = i5;
        this.f79510d = i6;
        this.f79511e = i7;
        this.f79512f = typeface;
    }

    /* JADX INFO: renamed from: a */
    public static CaptionStyleCompat m72863a(CaptioningManager.CaptionStyle captionStyle) {
        return Util.f80617a >= 21 ? m72865c(captionStyle) : m72864b(captionStyle);
    }

    /* JADX INFO: renamed from: b */
    private static CaptionStyleCompat m72864b(CaptioningManager.CaptionStyle captionStyle) {
        return new CaptionStyleCompat(captionStyle.foregroundColor, captionStyle.backgroundColor, 0, captionStyle.edgeType, captionStyle.edgeColor, captionStyle.getTypeface());
    }

    /* JADX INFO: renamed from: c */
    private static CaptionStyleCompat m72865c(CaptioningManager.CaptionStyle captionStyle) {
        return new CaptionStyleCompat(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : f79506g.f79507a, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : f79506g.f79508b, captionStyle.hasWindowColor() ? captionStyle.windowColor : f79506g.f79509c, captionStyle.hasEdgeType() ? captionStyle.edgeType : f79506g.f79510d, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : f79506g.f79511e, captionStyle.getTypeface());
    }
}
