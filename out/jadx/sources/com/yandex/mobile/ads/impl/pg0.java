package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class pg0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final qg0 f156714a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Handler f156715b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final fa2 f156716c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final vk0 f156717d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pg0$a */
    /* JADX INFO: loaded from: classes2.dex */
    private final class RunnableC22245a implements Runnable {

        /* JADX INFO: renamed from: b */
        @NotNull
        private final a21 f156718b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ pg0 f156719c;

        public RunnableC22245a(pg0 pg0Var, @NotNull a21 nativeAdViewAdapter) {
            Intrinsics.m151744j(nativeAdViewAdapter, "nativeAdViewAdapter");
            this.f156719c = pg0Var;
            this.f156718b = nativeAdViewAdapter;
        }

        @Override // java.lang.Runnable
        public final void run() {
            View viewM133697e = this.f156718b.m133697e();
            if (viewM133697e instanceof FrameLayout) {
                vk0 vk0Var = this.f156719c.f156717d;
                FrameLayout frameLayout = (FrameLayout) viewM133697e;
                Context context = frameLayout.getContext();
                Intrinsics.m151743i(context, "getContext(...)");
                this.f156719c.f156714a.m140063a(vk0Var.m142014a(context), frameLayout);
                this.f156719c.f156715b.postDelayed(new RunnableC22245a(this.f156719c, this.f156718b), 300L);
            }
        }
    }

    public /* synthetic */ pg0(a51 a51Var, List list) {
        this(a51Var, list, new qg0(), new Handler(Looper.getMainLooper()), new fa2(), wk0.m142459a(a51Var, list));
    }

    @JvmOverloads
    public pg0(@NotNull a51 nativeValidator, @NotNull List<kr1> showNotices, @NotNull qg0 indicatorPresenter, @NotNull Handler handler, @NotNull fa2 availabilityChecker, @NotNull vk0 integrationValidator) {
        Intrinsics.m151744j(nativeValidator, "nativeValidator");
        Intrinsics.m151744j(showNotices, "showNotices");
        Intrinsics.m151744j(indicatorPresenter, "indicatorPresenter");
        Intrinsics.m151744j(handler, "handler");
        Intrinsics.m151744j(availabilityChecker, "availabilityChecker");
        Intrinsics.m151744j(integrationValidator, "integrationValidator");
        this.f156714a = indicatorPresenter;
        this.f156715b = handler;
        this.f156716c = availabilityChecker;
        this.f156717d = integrationValidator;
    }

    /* JADX INFO: renamed from: a */
    public final void m139794a() {
        this.f156715b.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: a */
    public final void m139795a(@NotNull Context context, @NotNull a21 nativeAdViewAdapter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nativeAdViewAdapter, "nativeAdViewAdapter");
        this.f156716c.getClass();
        Intrinsics.m151744j(context, "context");
        int i3 = wp1.f160607l;
        wp1 wp1VarM142505a = wp1.C22708a.m142505a();
        un1 un1VarM142488a = wp1VarM142505a.m142488a(context);
        Boolean boolM141555q0 = un1VarM142488a != null ? un1VarM142488a.m141555q0() : null;
        boolean zM142501h = wp1VarM142505a.m142501h();
        boolean zM142502i = wp1VarM142505a.m142502i();
        if (boolM141555q0 != null) {
            if (!boolM141555q0.booleanValue()) {
                return;
            }
        } else if ((!zM142501h || !C21915k9.m138104a(context)) && !zM142502i) {
            return;
        }
        this.f156715b.post(new RunnableC22245a(this, nativeAdViewAdapter));
    }

    /* JADX INFO: renamed from: a */
    public final void m139796a(@NotNull a21 nativeAdViewAdapter) {
        Intrinsics.m151744j(nativeAdViewAdapter, "nativeAdViewAdapter");
        this.f156715b.removeCallbacksAndMessages(null);
        View viewM133697e = nativeAdViewAdapter.m133697e();
        if (viewM133697e instanceof FrameLayout) {
            this.f156714a.m140062a((FrameLayout) viewM133697e);
        }
    }
}
