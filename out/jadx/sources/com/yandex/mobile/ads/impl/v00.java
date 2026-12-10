package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.TypedValue;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class v00 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22663vy f159664a = new C22663vy();

    @NotNull
    /* JADX INFO: renamed from: a */
    public final LayerDrawable m141806a(@NotNull Context context, int i3, int i4) {
        Intrinsics.m151744j(context, "context");
        this.f159664a.getClass();
        int iM142267a = C22663vy.m142267a(context, 6.0f);
        this.f159664a.getClass();
        Intrinsics.m151744j(context, "context");
        int iD = MathKt.m151831d(TypedValue.applyDimension(1, 4.0f, context.getResources().getDisplayMetrics()));
        this.f159664a.getClass();
        Intrinsics.m151744j(context, "context");
        int iD2 = MathKt.m151831d(TypedValue.applyDimension(1, 3.0f, context.getResources().getDisplayMetrics()));
        this.f159664a.getClass();
        Intrinsics.m151744j(context, "context");
        int iD3 = MathKt.m151831d(TypedValue.applyDimension(1, 12.0f, context.getResources().getDisplayMetrics()));
        int i5 = (iM142267a * i4) + ((i4 + 1) * iD);
        float f3 = iD3;
        RectF rectF = new RectF(0.0f, 0.0f, i5, f3);
        float[] fArr = new float[8];
        int i6 = 0;
        for (int i7 = 0; i7 < 8; i7++) {
            fArr[i7] = f3;
        }
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, rectF, null));
        shapeDrawable.setIntrinsicWidth(i5);
        shapeDrawable.setIntrinsicHeight(iD3);
        shapeDrawable.getPaint().setColor(-16777216);
        shapeDrawable.setAlpha(102);
        ShapeDrawable[] shapeDrawableArr = new ShapeDrawable[i4];
        for (int i8 = 0; i8 < i4; i8++) {
            ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShape());
            shapeDrawable2.setIntrinsicHeight(iM142267a);
            shapeDrawable2.setIntrinsicWidth(iM142267a);
            shapeDrawable2.getPaint().setColor(-1);
            if (i8 != i3) {
                shapeDrawable2.setAlpha(102);
            }
            Unit unit = Unit.f175455a;
            shapeDrawableArr[i8] = shapeDrawable2;
        }
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.m151793a(shapeDrawable);
        spreadBuilder.m151794b(shapeDrawableArr);
        LayerDrawable layerDrawable = new LayerDrawable((Drawable[]) spreadBuilder.m151796d(new ShapeDrawable[spreadBuilder.m151795c()]));
        while (i6 < i4) {
            int i9 = iD + iM142267a;
            int i10 = i6 + 1;
            layerDrawable.setLayerInset(i10, (i9 * i6) + iD, iD2, i5 - (i9 * i10), iD2);
            i6 = i10;
        }
        return layerDrawable;
    }
}
