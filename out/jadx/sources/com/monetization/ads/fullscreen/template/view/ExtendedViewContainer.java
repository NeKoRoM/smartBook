package com.monetization.ads.fullscreen.template.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.yandex.mobile.ads.C21220R;
import com.yandex.mobile.ads.impl.C21368bs;
import com.yandex.mobile.ads.impl.C22510to;
import com.yandex.mobile.ads.impl.aq0;
import com.yandex.mobile.ads.impl.bq0;
import com.yandex.mobile.ads.impl.xr1;
import com.yandex.mobile.ads.impl.zp0;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m150671d2 = {"Lcom/monetization/ads/fullscreen/template/view/ExtendedViewContainer;", "Landroid/widget/FrameLayout;", "Lcom/yandex/mobile/ads/impl/bq0;", "measureSpecProvider", "", "setMeasureSpecProvider", "(Lcom/yandex/mobile/ads/impl/bq0;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class ExtendedViewContainer extends FrameLayout {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21368bs f127703a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private bq0 f127704b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private bq0 f127705c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @SuppressLint({"CustomViewStyleable"})
    public ExtendedViewContainer(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @SuppressLint({"CustomViewStyleable"})
    public ExtendedViewContainer(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @SuppressLint({"CustomViewStyleable"})
    public ExtendedViewContainer(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int dimensionPixelSize3;
        int dimensionPixelSize4;
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C21220R.styleable.MonetizationAdsInternalExtendedContainer, i3, 0);
            Intrinsics.m151743i(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            int dimensionPixelSize5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C21220R.styleable.f149536x2a0a5f5, 0);
            dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C21220R.styleable.f149539x6cd73295, dimensionPixelSize5);
            dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C21220R.styleable.f149540xaa9b77e8, dimensionPixelSize5);
            dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C21220R.styleable.f149535x4bcd912c, dimensionPixelSize5);
            dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C21220R.styleable.f149534xb41ae0d1, dimensionPixelSize5);
            this.f127704b = m116350a(typedArrayObtainStyledAttributes.getFloat(C21220R.styleable.f149538xe7ded855, 1.0f), typedArrayObtainStyledAttributes.getFloat(C21220R.styleable.f149537xfa2d3878, 1.0f));
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.f127704b = new xr1();
            dimensionPixelSize = 0;
            dimensionPixelSize2 = 0;
            dimensionPixelSize3 = 0;
            dimensionPixelSize4 = 0;
        }
        this.f127705c = this.f127704b;
        this.f127703a = new C21368bs(this, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4, dimensionPixelSize);
        setWillNotDraw(false);
    }

    public /* synthetic */ ExtendedViewContainer(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i3);
    }

    /* JADX INFO: renamed from: a */
    private final C22510to m116350a(float f3, float f4) {
        Intrinsics.m151744j(this, "view");
        Context applicationContext = getContext().getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        aq0 aq0Var = new aq0(this, f3, applicationContext, new bq0.C21359a());
        Intrinsics.m151744j(this, "view");
        Context applicationContext2 = getContext().getApplicationContext();
        Intrinsics.m151743i(applicationContext2, "getApplicationContext(...)");
        return new C22510to(aq0Var, new zp0(this, f4, applicationContext2));
    }

    @Override // android.view.View
    public final void onDraw(@NotNull Canvas canvas) {
        Intrinsics.m151744j(canvas, "canvas");
        this.f127703a.m134591a(canvas);
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i3, int i4) {
        bq0.C21359a c21359aMo134078a = this.f127705c.mo134078a(i3, i4);
        super.onMeasure(c21359aMo134078a.f150584a, c21359aMo134078a.f150585b);
        this.f127703a.m134590a();
    }

    public final void setMeasureSpecProvider(@NotNull bq0 measureSpecProvider) {
        Intrinsics.m151744j(measureSpecProvider, "measureSpecProvider");
        this.f127705c = new C22510to(this.f127704b, measureSpecProvider);
        requestLayout();
        invalidate();
    }
}
