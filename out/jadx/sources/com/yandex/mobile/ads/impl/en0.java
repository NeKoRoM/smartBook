package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.ProgressBar;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class en0 implements sf1 {

    /* JADX INFO: renamed from: d */
    static final /* synthetic */ KProperty<Object>[] f152027d = {Reflection.m151771f(new MutablePropertyReference1Impl(en0.class, "progressBar", "getProgressBar()Landroid/widget/ProgressBar;", 0))};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final dn0 f152028a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21536ec f152029b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final vh1 f152030c;

    public en0() {
        this(0);
    }

    public /* synthetic */ en0(int i3) {
        this(new dn0(), new C21536ec());
    }

    public en0(@NotNull dn0 progressBarProvider, @NotNull C21536ec animatedProgressBarController) {
        Intrinsics.m151744j(progressBarProvider, "progressBarProvider");
        Intrinsics.m151744j(animatedProgressBarController, "animatedProgressBarController");
        this.f152028a = progressBarProvider;
        this.f152029b = animatedProgressBarController;
        this.f152030c = wh1.m142438a(null);
    }

    @Override // com.yandex.mobile.ads.impl.sf1
    /* JADX INFO: renamed from: a */
    public final void mo135875a() {
        ProgressBar progressBar = (ProgressBar) this.f152030c.getValue(this, f152027d[0]);
        if (progressBar != null) {
            long max = progressBar.getMax();
            this.f152029b.getClass();
            C21536ec.m135753a(progressBar, max, max);
        }
    }

    @Override // com.yandex.mobile.ads.impl.sf1
    /* JADX INFO: renamed from: a */
    public final void mo135876a(long j3, long j4) {
        ProgressBar progressBar = (ProgressBar) this.f152030c.getValue(this, f152027d[0]);
        if (progressBar != null) {
            this.f152029b.getClass();
            C21536ec.m135753a(progressBar, j3, j4);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m135877a(@NotNull View view) {
        Intrinsics.m151744j(view, "view");
        this.f152028a.getClass();
        Intrinsics.m151744j(view, "view");
        View viewFindViewWithTag = view.findViewWithTag("linear_progress_view");
        this.f152030c.setValue(this, f152027d[0], viewFindViewWithTag instanceof ProgressBar ? (ProgressBar) viewFindViewWithTag : null);
    }

    /* JADX INFO: renamed from: b */
    public final void m135878b() {
        this.f152030c.setValue(this, f152027d[0], null);
    }
}
