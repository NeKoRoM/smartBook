package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.z3 */
/* JADX INFO: loaded from: classes13.dex */
public final class C22872z3 {

    /* JADX INFO: renamed from: d */
    private static final long f161767d = TimeUnit.SECONDS.toMillis(1);

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22540u3 f161768a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final oj0 f161769b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Handler f161770c;

    public C22872z3(@NotNull C22540u3 adGroupController) {
        Intrinsics.m151744j(adGroupController, "adGroupController");
        this.f161768a = adGroupController;
        int i3 = oj0.f156346f;
        this.f161769b = oj0.C22192a.m139485a();
        this.f161770c = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m143487a(C22872z3 this$0, C21450d4 nextAd) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(nextAd, "$nextAd");
        if (Intrinsics.m151739e(this$0.f161768a.m141348e(), nextAd)) {
            v52 v52VarM135222b = nextAd.m135222b();
            rj0 rj0VarM135221a = nextAd.m135221a();
            if (v52VarM135222b.m141913a().ordinal() != 0) {
                return;
            }
            rj0VarM135221a.m140347d();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m143489a() {
        rj0 rj0VarM135221a;
        C21450d4 c21450d4M141348e = this.f161768a.m141348e();
        if (c21450d4M141348e != null && (rj0VarM135221a = c21450d4M141348e.m135221a()) != null) {
            rj0VarM135221a.m140344a();
        }
        this.f161770c.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: b */
    public final void m143490b() {
        final C21450d4 c21450d4M141348e;
        if (!this.f161769b.m139482c() || (c21450d4M141348e = this.f161768a.m141348e()) == null) {
            return;
        }
        this.f161770c.postDelayed(new Runnable() { // from class: com.yandex.mobile.ads.impl.pz2
            @Override // java.lang.Runnable
            public final void run() {
                C22872z3.m143487a(this.f157027b, c21450d4M141348e);
            }
        }, f161767d);
    }

    /* JADX INFO: renamed from: c */
    public final void m143491c() {
        C21450d4 c21450d4M141348e = this.f161768a.m141348e();
        if (c21450d4M141348e != null) {
            v52 v52VarM135222b = c21450d4M141348e.m135222b();
            rj0 rj0VarM135221a = c21450d4M141348e.m135221a();
            int iOrdinal = v52VarM135222b.m141913a().ordinal();
            if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 6 || iOrdinal == 7) {
                rj0VarM135221a.m140350g();
            }
        }
        this.f161770c.removeCallbacksAndMessages(null);
    }
}
