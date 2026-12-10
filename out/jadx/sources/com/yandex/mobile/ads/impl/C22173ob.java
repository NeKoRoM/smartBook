package com.yandex.mobile.ads.impl;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ob */
/* JADX INFO: loaded from: classes14.dex */
public final class C22173ob extends ImageSpan {

    /* JADX INFO: renamed from: a */
    private final int f156224a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private WeakReference<Drawable> f156225b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22173ob(@NotNull Drawable drawable) {
        super(drawable);
        Intrinsics.m151744j(drawable, "drawable");
        this.f156224a = -1;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(@NotNull Canvas canvas, @Nullable CharSequence charSequence, int i3, int i4, float f3, int i5, int i6, int i7, @NotNull Paint paint) {
        Intrinsics.m151744j(canvas, "canvas");
        Intrinsics.m151744j(paint, "paint");
        if (this.f156224a != -1) {
            super.draw(canvas, charSequence, i3, i4, f3, i5, i6, i7, paint);
            return;
        }
        WeakReference<Drawable> weakReference = this.f156225b;
        Drawable drawable = weakReference != null ? weakReference.get() : null;
        if (drawable == null) {
            drawable = getDrawable();
            this.f156225b = new WeakReference<>(drawable);
            Intrinsics.m151741g(drawable);
        }
        canvas.save();
        canvas.translate(f3, MathKt.m151831d(((i5 + i7) / 2.0f) - (drawable.getBounds().height() / 2.0f)));
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(@NotNull Paint paint, @Nullable CharSequence charSequence, int i3, int i4, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.m151744j(paint, "paint");
        WeakReference<Drawable> weakReference = this.f156225b;
        Drawable drawable = weakReference != null ? weakReference.get() : null;
        if (drawable == null) {
            drawable = getDrawable();
            this.f156225b = new WeakReference<>(drawable);
            Intrinsics.m151741g(drawable);
        }
        Rect bounds = drawable.getBounds();
        Intrinsics.m151743i(bounds, "getBounds(...)");
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return bounds.right;
    }
}
