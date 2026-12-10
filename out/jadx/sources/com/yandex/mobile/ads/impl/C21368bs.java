package com.yandex.mobile.ads.impl;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bs */
/* JADX INFO: loaded from: classes11.dex */
public final class C21368bs {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final View f150616a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final RectF f150617b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Path f150618c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final float[] f150619d;

    public /* synthetic */ C21368bs(View view, float f3, float f4, float f5, float f6) {
        this(view, f3, f4, f5, f6, new RectF(), new Path());
    }

    public C21368bs(@NotNull View roundView, float f3, float f4, float f5, float f6, @NotNull RectF clipRect, @NotNull Path clipPath) {
        Intrinsics.m151744j(roundView, "roundView");
        Intrinsics.m151744j(clipRect, "clipRect");
        Intrinsics.m151744j(clipPath, "clipPath");
        this.f150616a = roundView;
        this.f150617b = clipRect;
        this.f150618c = clipPath;
        this.f150619d = m134589a(f3, f4, f5, f6);
    }

    /* JADX INFO: renamed from: a */
    private static float[] m134589a(float f3, float f4, float f5, float f6) {
        if (f3 > 0.0f || f4 > 0.0f || f5 > 0.0f || f6 > 0.0f) {
            return new float[]{f3, f3, f4, f4, f5, f5, f6, f6};
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m134590a() {
        if (this.f150619d != null) {
            int measuredWidth = this.f150616a.getMeasuredWidth();
            int measuredHeight = this.f150616a.getMeasuredHeight();
            int paddingLeft = this.f150616a.getPaddingLeft();
            int paddingTop = this.f150616a.getPaddingTop();
            int paddingRight = measuredWidth - this.f150616a.getPaddingRight();
            int paddingBottom = measuredHeight - this.f150616a.getPaddingBottom();
            if (paddingLeft >= paddingRight || paddingTop >= paddingBottom) {
                return;
            }
            this.f150617b.set(paddingLeft, paddingTop, paddingRight, paddingBottom);
            this.f150618c.reset();
            this.f150618c.addRoundRect(this.f150617b, this.f150619d, Path.Direction.CW);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m134591a(@NotNull Canvas canvas) {
        Intrinsics.m151744j(canvas, "canvas");
        if (this.f150619d == null || this.f150618c.isEmpty()) {
            return;
        }
        canvas.clipPath(this.f150618c);
    }
}
