package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kd */
/* JADX INFO: loaded from: classes5.dex */
public final class C21921kd implements InterfaceC22366rd {

    /* JADX INFO: renamed from: g */
    private static final long f154581g = TimeUnit.SECONDS.toMillis(30);

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21859jd f154582a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22884zc f154583b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Handler f154584c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21666gd f154585d;

    /* JADX INFO: renamed from: e */
    private boolean f154586e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final Object f154587f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kd$a */
    /* JADX INFO: loaded from: classes12.dex */
    static final class a extends Lambda implements Function0<Unit> {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            C21921kd.this.m138125b();
            C21921kd.this.f154585d.getClass();
            C21666gd.m136669a();
            C21921kd.m138126b(C21921kd.this);
            return Unit.f175455a;
        }
    }

    public C21921kd(@NotNull C21859jd appMetricaIdentifiersChangedObservable, @NotNull InterfaceC22884zc appMetricaAdapter) {
        Intrinsics.m151744j(appMetricaIdentifiersChangedObservable, "appMetricaIdentifiersChangedObservable");
        Intrinsics.m151744j(appMetricaAdapter, "appMetricaAdapter");
        this.f154582a = appMetricaIdentifiersChangedObservable;
        this.f154583b = appMetricaAdapter;
        this.f154584c = new Handler(Looper.getMainLooper());
        this.f154585d = new C21666gd();
        this.f154587f = new Object();
    }

    /* JADX INFO: renamed from: a */
    private final void m138123a() {
        final a aVar = new a();
        this.f154584c.postDelayed(new Runnable() { // from class: com.yandex.mobile.ads.impl.mm2
            @Override // java.lang.Runnable
            public final void run() {
                C21921kd.m138124a(aVar);
            }
        }, f154581g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m138124a(Function0 tmp0) {
        Intrinsics.m151744j(tmp0, "$tmp0");
        tmp0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m138125b() {
        synchronized (this.f154587f) {
            this.f154584c.removeCallbacksAndMessages(null);
            this.f154586e = false;
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m138126b(C21921kd c21921kd) {
        c21921kd.getClass();
        dl0.m135497b(new Object[0]);
        c21921kd.f154582a.m137733a();
    }

    /* JADX INFO: renamed from: a */
    public final void m138129a(@NotNull Context context, @NotNull se0 observer) {
        boolean z2;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(observer, "observer");
        this.f154582a.m137735a(observer);
        try {
            synchronized (this.f154587f) {
                try {
                    if (this.f154586e) {
                        z2 = false;
                    } else {
                        z2 = true;
                        this.f154586e = true;
                    }
                    Unit unit = Unit.f175455a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z2) {
                dl0.m135495a(new Object[0]);
                m138123a();
                this.f154583b.mo141054a(context, this);
            }
        } catch (Throwable unused) {
            m138125b();
            dl0.m135498c(new Object[0]);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22366rd
    /* JADX INFO: renamed from: a */
    public final void mo138130a(@NotNull C22238pd params) {
        Intrinsics.m151744j(params, "params");
        dl0.m135499d(params);
        m138125b();
        this.f154582a.m137734a(new C21785id(params.m139775b(), params.m139774a(), params.m139776c()));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22366rd
    /* JADX INFO: renamed from: a */
    public final void mo138131a(@NotNull EnumC22311qd error) {
        Intrinsics.m151744j(error, "error");
        m138125b();
        this.f154585d.m136672a(error);
        dl0.m135497b(new Object[0]);
        this.f154582a.m137733a();
    }
}
