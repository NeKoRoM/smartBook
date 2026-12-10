package com.yandex.div.svg;

import android.graphics.RectF;
import android.graphics.drawable.PictureDrawable;
import com.caverock.androidsvg.SVG;
import com.caverock.androidsvg.SVGParseException;
import com.yandex.div.core.annotations.InternalApi;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@InternalApi
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/yandex/div/svg/SvgDecoder;", "", "", "useViewBoundsAsIntrinsicSize", "<init>", "(Z)V", "Ljava/io/InputStream;", "source", "Landroid/graphics/drawable/PictureDrawable;", "a", "(Ljava/io/InputStream;)Landroid/graphics/drawable/PictureDrawable;", "Z", "div-svg_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class SvgDecoder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean useViewBoundsAsIntrinsicSize;

    public SvgDecoder(boolean z2) {
        this.useViewBoundsAsIntrinsicSize = z2;
    }

    public /* synthetic */ SvgDecoder(boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? true : z2);
    }

    /* JADX INFO: renamed from: a */
    public final PictureDrawable m124451a(InputStream source) {
        float fM60312h;
        float fM60310f;
        Intrinsics.m151744j(source, "source");
        try {
            SVG svgM60301l = SVG.m60301l(source);
            Intrinsics.m151743i(svgM60301l, "getFromInputStream(source)");
            RectF rectFM60311g = svgM60301l.m60311g();
            if (!this.useViewBoundsAsIntrinsicSize || rectFM60311g == null) {
                fM60312h = svgM60301l.m60312h();
                fM60310f = svgM60301l.m60310f();
            } else {
                fM60312h = rectFM60311g.width();
                fM60310f = rectFM60311g.height();
            }
            if (rectFM60311g == null && fM60312h > 0.0f && fM60310f > 0.0f) {
                svgM60301l.m60323y(0.0f, 0.0f, fM60312h, fM60310f);
            }
            return new PictureDrawable(svgM60301l.m60317s());
        } catch (SVGParseException unused) {
            return null;
        }
    }
}
