package com.yandex.mobile.ads.impl;

import android.os.Handler;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ia1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad0 f153684a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Handler f153685b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final js1 f153686c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final RunnableC22110n6 f153687d;

    /* JADX INFO: renamed from: e */
    private boolean f153688e;

    @JvmOverloads
    public ia1(@NotNull ad0 htmlWebViewRenderer, @NotNull Handler handler, @NotNull js1 singleTimeRunner, @NotNull RunnableC22110n6 adRenderWaitBreaker) {
        Intrinsics.m151744j(htmlWebViewRenderer, "htmlWebViewRenderer");
        Intrinsics.m151744j(handler, "handler");
        Intrinsics.m151744j(singleTimeRunner, "singleTimeRunner");
        Intrinsics.m151744j(adRenderWaitBreaker, "adRenderWaitBreaker");
        this.f153684a = htmlWebViewRenderer;
        this.f153685b = handler;
        this.f153686c = singleTimeRunner;
        this.f153687d = adRenderWaitBreaker;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m137394a(ia1 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        dl0.m135499d(new Object[0]);
        this$0.f153685b.postDelayed(this$0.f153687d, 10000L);
    }

    /* JADX INFO: renamed from: a */
    public final void m137396a() {
        this.f153685b.removeCallbacksAndMessages(null);
        this.f153687d.m139036a(null);
    }

    /* JADX INFO: renamed from: a */
    public final void m137397a(int i3, @Nullable String str) {
        this.f153688e = true;
        this.f153685b.removeCallbacks(this.f153687d);
        this.f153685b.post(new ub2(i3, str, this.f153684a));
    }

    /* JADX INFO: renamed from: a */
    public final void m137398a(@Nullable zc0 zc0Var) {
        this.f153687d.m139036a(zc0Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m137399b() {
        if (this.f153688e) {
            return;
        }
        this.f153686c.m137831a(new Runnable() { // from class: com.yandex.mobile.ads.impl.ml2
            @Override // java.lang.Runnable
            public final void run() {
                ia1.m137394a(this.f155569b);
            }
        });
    }
}
