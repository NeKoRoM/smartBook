package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SuppressLint({"ViewConstructor"})
public final class tg0 extends LinearLayout {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22663vy f158768a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21873jk f158769b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final TextView f158770c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final View.OnClickListener f158771d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tg0(@NotNull Context context, @NotNull C22663vy dimensionConverter) {
        super(context);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(dimensionConverter, "dimensionConverter");
        this.f158768a = dimensionConverter;
        this.f158769b = new C21873jk(context, dimensionConverter);
        this.f158770c = new TextView(context);
        this.f158771d = new View.OnClickListener() { // from class: com.yandex.mobile.ads.impl.mt2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                tg0.m141077a(this.f155707b, view);
            }
        };
        m141076a(context);
    }

    /* JADX INFO: renamed from: a */
    private final void m141076a(Context context) {
        setOrientation(0);
        this.f158768a.getClass();
        int iM142267a = C22663vy.m142267a(context, 4.0f);
        setPadding(iM142267a, iM142267a, iM142267a, iM142267a);
        this.f158769b.setOnClickListener(this.f158771d);
        addView(this.f158769b);
        this.f158768a.getClass();
        Intrinsics.m151744j(context, "context");
        int iD = MathKt.m151831d(TypedValue.applyDimension(1, 3.0f, context.getResources().getDisplayMetrics()));
        this.f158770c.setPadding(iD, iD, iD, iD);
        this.f158768a.getClass();
        Intrinsics.m151744j(context, "context");
        int iD2 = MathKt.m151831d(TypedValue.applyDimension(1, 2.0f, context.getResources().getDisplayMetrics()));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setStroke(iD2, -65536);
        this.f158770c.setBackgroundDrawable(gradientDrawable);
        addView(this.f158770c);
        this.f158768a.getClass();
        Intrinsics.m151744j(context, "context");
        int iD3 = MathKt.m151831d(TypedValue.applyDimension(1, 2.0f, context.getResources().getDisplayMetrics()));
        ViewGroup.LayoutParams layoutParams = this.f158770c.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.setMargins(iD3, 0, iD3, iD3);
        this.f158770c.setLayoutParams(layoutParams2);
        this.f158770c.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m141077a(tg0 this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        boolean zIsSelected = this$0.f158769b.isSelected();
        this$0.f158769b.setSelected(!zIsSelected);
        this$0.f158770c.setVisibility(!zIsSelected ? 0 : 8);
    }

    public final void setDescription(@NotNull String description) {
        Intrinsics.m151744j(description, "description");
        this.f158770c.setText(description);
    }
}
