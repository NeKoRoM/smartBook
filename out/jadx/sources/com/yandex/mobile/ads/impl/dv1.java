package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class dv1 extends TextView {

    /* JADX INFO: renamed from: a */
    @NotNull
    private Rect f151686a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private Paint f151687b;

    /* JADX INFO: renamed from: c */
    private int f151688c;

    /* JADX INFO: renamed from: d */
    private int f151689d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dv1(@NotNull Context context) {
        super(context);
        Intrinsics.m151744j(context, "context");
        this.f151686a = new Rect();
        this.f151687b = new Paint();
        Context context2 = getContext();
        Intrinsics.m151743i(context2, "getContext(...)");
        this.f151688c = w92.m142364a(context2, 1.0f);
        Context context3 = getContext();
        Intrinsics.m151743i(context3, "getContext(...)");
        this.f151689d = w92.m142364a(context3, 4.0f);
    }

    @Override // android.widget.TextView, android.view.View
    protected final void onDraw(@NotNull Canvas canvas) {
        Intrinsics.m151744j(canvas, "canvas");
        int iM142362a = w92.m142362a(getCurrentTextColor(), 85.0f);
        Paint paint = this.f151687b;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.f151688c);
        paint.setColor(iM142362a);
        int lineCount = getLineCount();
        Layout layout = getLayout();
        for (int i3 = 0; i3 < lineCount; i3++) {
            int lineBounds = getLineBounds(i3, this.f151686a);
            int lineStart = layout.getLineStart(i3);
            int lineEnd = layout.getLineEnd(i3);
            float primaryHorizontal = layout.getPrimaryHorizontal(lineStart);
            float primaryHorizontal2 = layout.getPrimaryHorizontal(lineEnd - 1) + (layout.getPrimaryHorizontal(lineStart + 1) - primaryHorizontal);
            float f3 = lineBounds + this.f151689d;
            canvas.drawLine(primaryHorizontal, f3, primaryHorizontal2, f3, paint);
        }
        super.onDraw(canvas);
    }
}
