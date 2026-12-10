package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class r41 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ll1 f157556a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final y80 f157557b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private View f157558c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.r41$a */
    @SourceDebugExtension
    private final class C22352a implements sf1 {
        public C22352a() {
        }

        @Override // com.yandex.mobile.ads.impl.sf1
        /* JADX INFO: renamed from: a */
        public final void mo135875a() {
            View view = r41.this.f157558c;
            if (view == null) {
                return;
            }
            view.setVisibility(8);
        }

        @Override // com.yandex.mobile.ads.impl.sf1
        /* JADX INFO: renamed from: a */
        public final void mo135876a(long j3, long j4) {
            View view = r41.this.f157558c;
            if (view != null) {
                r41.this.f157556a.m138620a(view, j3, j4);
            }
        }
    }

    public /* synthetic */ r41(iy1 iy1Var, c41 c41Var, ay1 ay1Var) {
        this(iy1Var, c41Var, ay1Var, new ml1(), new ll1(iy1Var));
    }

    @JvmOverloads
    public r41(@NotNull iy1 timerViewProvider, @NotNull c41 nativeMediaContent, @NotNull ay1 timeProviderContainer, @NotNull ml1 rewardViewControllerProvider, @NotNull ll1 rewardTimerViewController) {
        Intrinsics.m151744j(timerViewProvider, "timerViewProvider");
        Intrinsics.m151744j(nativeMediaContent, "nativeMediaContent");
        Intrinsics.m151744j(timeProviderContainer, "timeProviderContainer");
        Intrinsics.m151744j(rewardViewControllerProvider, "rewardViewControllerProvider");
        Intrinsics.m151744j(rewardTimerViewController, "rewardTimerViewController");
        this.f157556a = rewardTimerViewController;
        C22352a c22352a = new C22352a();
        rewardViewControllerProvider.getClass();
        this.f157557b = ml1.m138908a(c22352a, nativeMediaContent, timeProviderContainer);
    }

    /* JADX INFO: renamed from: a */
    public final void m140241a() {
        this.f157558c = null;
        y80 y80Var = this.f157557b;
        if (y80Var != null) {
            y80Var.invalidate();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m140242a(@Nullable View view) {
        this.f157558c = view;
        y80 y80Var = this.f157557b;
        if (y80Var != null) {
            y80Var.start();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m140243b() {
        y80 y80Var = this.f157557b;
        if (y80Var != null) {
            y80Var.pause();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m140244c() {
        y80 y80Var = this.f157557b;
        if (y80Var != null) {
            y80Var.resume();
        }
    }
}
