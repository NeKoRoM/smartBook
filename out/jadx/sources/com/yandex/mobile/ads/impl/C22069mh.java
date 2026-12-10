package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mh */
/* JADX INFO: loaded from: classes6.dex */
public final class C22069mh<T extends ViewGroup> {

    /* JADX INFO: renamed from: d */
    static final /* synthetic */ KProperty<Object>[] f155522d = {Reflection.m151771f(new MutablePropertyReference1Impl(C22069mh.class, "parentDesignView", "getParentDesignView()Landroid/view/ViewGroup;", 0))};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ViewTreeObserver.OnPreDrawListener f155523a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private InterfaceC21823iy<T> f155524b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final vh1 f155525c;

    public C22069mh(@NotNull ViewTreeObserver.OnPreDrawListener preDrawListener) {
        Intrinsics.m151744j(preDrawListener, "preDrawListener");
        this.f155523a = preDrawListener;
        this.f155525c = wh1.m142438a(null);
    }

    /* JADX INFO: renamed from: a */
    public final void m138891a() {
        ViewGroup viewGroup = (ViewGroup) this.f155525c.getValue(this, f155522d[0]);
        if (viewGroup != null) {
            Intrinsics.m151744j(viewGroup, "<this>");
            ViewParent parent = viewGroup.getParent();
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup2 != null) {
                viewGroup2.removeView(viewGroup);
            }
        }
        InterfaceC21823iy<T> interfaceC21823iy = this.f155524b;
        if (interfaceC21823iy != null) {
            interfaceC21823iy.mo133663c();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138892a(@NotNull ViewGroup container, @NotNull T contentView, @NotNull pm0<T> layoutDesign, @Nullable ms1 ms1Var) {
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(contentView, "designView");
        Intrinsics.m151744j(layoutDesign, "layoutDesign");
        this.f155525c.setValue(this, f155522d[0], contentView);
        container.setVisibility(0);
        container.removeAllViews();
        Context context = container.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.f155523a;
        int i3 = a92.f149838b;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(contentView, "contentView");
        if (container.indexOfChild(contentView) == -1) {
            RelativeLayout.LayoutParams layoutParamsM137692a = C21845j7.m137692a(context, ms1Var);
            container.setVisibility(0);
            contentView.setVisibility(0);
            container.addView(contentView, layoutParamsM137692a);
            if (onPreDrawListener != null) {
                w92.m142368a(contentView, onPreDrawListener);
            }
        }
        InterfaceC21823iy<T> interfaceC21823iy = (InterfaceC21823iy<T>) layoutDesign.m139838a();
        this.f155524b = interfaceC21823iy;
        if (interfaceC21823iy != null) {
            interfaceC21823iy.mo133662a(contentView);
        }
    }
}
