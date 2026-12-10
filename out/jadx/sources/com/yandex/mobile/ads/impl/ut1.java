package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.preference.PreferenceManager;
import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
public final class ut1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final qt1 f159577a = new qt1();

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Matrix f159578b = new Matrix();

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Paint f159579c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Rect f159580d;

    public ut1() {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(Color.parseColor("#2E7D32"));
        paint.setStrokeWidth(10.0f);
        this.f159579c = paint;
        this.f159580d = new Rect();
    }

    /* JADX INFO: renamed from: a */
    public final void m141768a(@NotNull ImageView view, @NotNull Bitmap bitmap, @NotNull ot1 smartCenter) {
        float fM139538c;
        Float fValueOf;
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(bitmap, "bitmap");
        Intrinsics.m151744j(smartCenter, "smartCenter");
        float width = view.getWidth();
        float height = view.getHeight();
        float width2 = bitmap.getWidth();
        float height2 = bitmap.getHeight();
        float fFloatValue = 0.0f;
        Float fValueOf2 = Float.valueOf(0.0f);
        if (height == 0.0f || height2 == 0.0f) {
            return;
        }
        boolean z2 = width / height > width2 / height2;
        float f3 = z2 ? width / width2 : height / height2;
        float f4 = width2 * f3;
        float f5 = height2 * f3;
        if (z2) {
            fM139538c = 0.0f;
        } else {
            fM139538c = (width / 2) - (((smartCenter.m139538c() / 2) + smartCenter.m139539d()) * f3);
            if (fM139538c > 0.0f) {
                fValueOf = fValueOf2;
            } else {
                fValueOf = fM139538c + f4 < width ? Float.valueOf(width - f4) : null;
            }
            if (fValueOf != null) {
                fM139538c = fValueOf.floatValue();
            }
        }
        if (z2) {
            float fM139537b = (height / 2) - (((smartCenter.m139537b() / 2) + smartCenter.m139540e()) * f3);
            if (fM139537b <= 0.0f) {
                fValueOf2 = fM139537b + f5 < height ? Float.valueOf(height - f5) : null;
            }
            fFloatValue = fValueOf2 != null ? fValueOf2.floatValue() : fM139537b;
        }
        this.f159578b.setScale(f3, f3);
        this.f159578b.postTranslate(fM139538c, fFloatValue);
        view.setScaleType(ImageView.ScaleType.MATRIX);
        view.setImageMatrix(this.f159578b);
        qt1 qt1Var = this.f159577a;
        Context context = view.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        qt1Var.getClass();
        Intrinsics.m151744j(context, "context");
        if (PreferenceManager.getDefaultSharedPreferences(context).getBoolean("preference_smart_centers_debug_enabled", false)) {
            Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
            Canvas canvas = new Canvas(bitmapCopy);
            Rect rect = this.f159580d;
            rect.set(smartCenter.m139539d(), smartCenter.m139540e(), smartCenter.m139538c() + smartCenter.m139539d(), smartCenter.m139537b() + smartCenter.m139540e());
            canvas.drawRect(rect, this.f159579c);
            view.setImageBitmap(bitmapCopy);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m141769a(@NotNull ImageView view, @NotNull Bitmap bitmap, @NotNull ot1 smartCenter, @NotNull String backGroundColor) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(bitmap, "bitmap");
        Intrinsics.m151744j(smartCenter, "smartCenter");
        Intrinsics.m151744j(backGroundColor, "backGroundColor");
        float width = view.getWidth();
        float height = view.getHeight();
        float width2 = bitmap.getWidth();
        float height2 = bitmap.getHeight();
        float fM139538c = smartCenter.m139538c();
        float fM139537b = smartCenter.m139537b();
        if (height == 0.0f || fM139537b == 0.0f || height2 == 0.0f) {
            return;
        }
        float f3 = width / height;
        float f4 = f3 < fM139538c / fM139537b ? width / fM139538c : height / fM139537b;
        if (f4 > 1.0f) {
            f4 = f3 < width2 / height2 ? width / width2 : height / height2;
        }
        float f5 = 2;
        float fM139538c2 = (width / f5) - (((smartCenter.m139538c() / 2) + smartCenter.m139539d()) * f4);
        float fM139537b2 = (height / f5) - (((smartCenter.m139537b() / 2) + smartCenter.m139540e()) * f4);
        this.f159578b.setScale(f4, f4);
        this.f159578b.postTranslate(fM139538c2, fM139537b2);
        view.setScaleType(ImageView.ScaleType.MATRIX);
        view.setImageMatrix(this.f159578b);
        view.setBackgroundColor(Color.parseColor(backGroundColor));
        qt1 qt1Var = this.f159577a;
        Context context = view.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        qt1Var.getClass();
        Intrinsics.m151744j(context, "context");
        if (PreferenceManager.getDefaultSharedPreferences(context).getBoolean("preference_smart_centers_debug_enabled", false)) {
            Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
            Canvas canvas = new Canvas(bitmapCopy);
            Rect rect = this.f159580d;
            rect.set(smartCenter.m139539d(), smartCenter.m139540e(), smartCenter.m139538c() + smartCenter.m139539d(), smartCenter.m139537b() + smartCenter.m139540e());
            canvas.drawRect(rect, this.f159579c);
            view.setImageBitmap(bitmapCopy);
        }
    }
}
