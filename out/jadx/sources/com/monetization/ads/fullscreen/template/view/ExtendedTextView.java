package com.monetization.ads.fullscreen.template.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.TextView;
import com.yandex.mobile.ads.impl.C22432sc;
import com.yandex.mobile.ads.impl.C22493tc;
import com.yandex.mobile.ads.impl.bq0;
import com.yandex.mobile.ads.impl.xr1;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, m150671d2 = {"Lcom/monetization/ads/fullscreen/template/view/ExtendedTextView;", "Landroid/widget/TextView;", "Lcom/yandex/mobile/ads/impl/bq0;", "measureSpecProvider", "", "setMeasureSpecProvider", "(Lcom/yandex/mobile/ads/impl/bq0;)V", "", "autoSizeTextType", "setAutoSizeTextType", "(I)V", "unit", "", "size", "setTextSize", "(IF)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "defStyleAttr", "Lcom/yandex/mobile/ads/impl/tc;", "appCompatAutoSizeControllerFactory", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;ILcom/yandex/mobile/ads/impl/bq0;Lcom/yandex/mobile/ads/impl/tc;)V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class ExtendedTextView extends TextView {

    /* JADX INFO: renamed from: a */
    @NotNull
    private bq0 f127701a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final C22432sc f127702b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @SuppressLint({"CustomViewStyleable"})
    public ExtendedTextView(@NotNull Context context) {
        this(context, null, 0, null, null, 30, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @SuppressLint({"CustomViewStyleable"})
    public ExtendedTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, null, null, 28, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @SuppressLint({"CustomViewStyleable"})
    public ExtendedTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        this(context, attributeSet, i3, null, null, 24, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @SuppressLint({"CustomViewStyleable"})
    public ExtendedTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3, @NotNull bq0 measureSpecProvider) {
        this(context, attributeSet, i3, measureSpecProvider, null, 16, null);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(measureSpecProvider, "measureSpecProvider");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @SuppressLint({"CustomViewStyleable"})
    public ExtendedTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3, @NotNull bq0 measureSpecProvider, @NotNull C22493tc appCompatAutoSizeControllerFactory) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(measureSpecProvider, "measureSpecProvider");
        Intrinsics.m151744j(appCompatAutoSizeControllerFactory, "appCompatAutoSizeControllerFactory");
        this.f127701a = measureSpecProvider;
        appCompatAutoSizeControllerFactory.getClass();
        this.f127702b = C22493tc.m141044a(this);
    }

    public /* synthetic */ ExtendedTextView(Context context, AttributeSet attributeSet, int i3, bq0 bq0Var, C22493tc c22493tc, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? new xr1() : bq0Var, (i4 & 16) != 0 ? new C22493tc() : c22493tc);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        C22432sc c22432sc;
        super.onLayout(z2, i3, i4, i5, i6);
        if (Build.VERSION.SDK_INT < 27 && (c22432sc = this.f127702b) != null) {
            c22432sc.m140678a();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i3, int i4) {
        bq0.C21359a c21359aMo134078a = this.f127701a.mo134078a(i3, i4);
        super.onMeasure(c21359aMo134078a.f150584a, c21359aMo134078a.f150585b);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(@NotNull CharSequence text, int i3, int i4, int i5) {
        C22432sc c22432sc;
        Intrinsics.m151744j(text, "text");
        super.onTextChanged(text, i3, i4, i5);
        if (Build.VERSION.SDK_INT < 27 && (c22432sc = this.f127702b) != null) {
            c22432sc.m140681b();
        }
    }

    public final void setAutoSizeTextType(int autoSizeTextType) {
        if (Build.VERSION.SDK_INT >= 27) {
            setAutoSizeTextTypeWithDefaults(autoSizeTextType);
            return;
        }
        C22432sc c22432sc = this.f127702b;
        if (c22432sc != null) {
            c22432sc.m140679a(autoSizeTextType);
        }
    }

    public final void setMeasureSpecProvider(@NotNull bq0 measureSpecProvider) {
        Intrinsics.m151744j(measureSpecProvider, "measureSpecProvider");
        this.f127701a = measureSpecProvider;
        requestLayout();
        invalidate();
    }

    @Override // android.widget.TextView
    public void setTextSize(int unit, float size) {
        if (Build.VERSION.SDK_INT >= 27) {
            super.setTextSize(unit, size);
            return;
        }
        C22432sc c22432sc = this.f127702b;
        if (c22432sc != null) {
            c22432sc.m140680a(unit, size);
        }
    }
}
