package com.yandex.mobile.ads.impl;

import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ed */
/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class C21537ed implements InterfaceC21931kg {

    /* JADX INFO: renamed from: f */
    private static final long f151897f = TimeUnit.SECONDS.toMillis(30);

    /* JADX INFO: renamed from: g */
    @NotNull
    private static final Object f151898g = new Object();

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21463dd f151899a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21666gd f151900b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Handler f151901c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final WeakHashMap<InterfaceC22003lg, Object> f151902d;

    /* JADX INFO: renamed from: e */
    private boolean f151903e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ed$a */
    /* JADX INFO: loaded from: classes12.dex */
    private final class a implements InterfaceC21402cd {
        public a() {
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21402cd
        /* JADX INFO: renamed from: a */
        public final void mo134873a(@Nullable String str) {
            C21537ed.this.m135758a();
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ed$b */
    static final class b extends Lambda implements Function0<Unit> {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            C21537ed.this.f151900b.getClass();
            C21666gd.m136669a();
            C21537ed.this.m135758a();
            return Unit.f175455a;
        }
    }

    public C21537ed(@NotNull C21463dd appMetricaAutograbLoader, @NotNull C21666gd appMetricaErrorProvider, @NotNull Handler stopStartupParamsRequestHandler) {
        Intrinsics.m151744j(appMetricaAutograbLoader, "appMetricaAutograbLoader");
        Intrinsics.m151744j(appMetricaErrorProvider, "appMetricaErrorProvider");
        Intrinsics.m151744j(stopStartupParamsRequestHandler, "stopStartupParamsRequestHandler");
        this.f151899a = appMetricaAutograbLoader;
        this.f151900b = appMetricaErrorProvider;
        this.f151901c = stopStartupParamsRequestHandler;
        this.f151902d = new WeakHashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m135758a() {
        HashSet hashSet;
        dl0.m135495a(new Object[0]);
        synchronized (f151898g) {
            hashSet = new HashSet(this.f151902d.keySet());
            this.f151902d.clear();
            m135763c();
            Unit unit = Unit.f175455a;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((InterfaceC22003lg) it.next()).mo138230a(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m135759a(Function0 tmp0) {
        Intrinsics.m151744j(tmp0, "$tmp0");
        tmp0.invoke();
    }

    /* JADX INFO: renamed from: b */
    private final void m135760b() {
        final b bVar = new b();
        this.f151901c.postDelayed(new Runnable() { // from class: com.yandex.mobile.ads.impl.uj2
            @Override // java.lang.Runnable
            public final void run() {
                C21537ed.m135759a(bVar);
            }
        }, f151897f);
    }

    /* JADX INFO: renamed from: c */
    private final void m135763c() {
        synchronized (f151898g) {
            this.f151901c.removeCallbacksAndMessages(null);
            this.f151903e = false;
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m135764d() {
        boolean z2;
        synchronized (f151898g) {
            try {
                if (this.f151903e) {
                    z2 = false;
                } else {
                    z2 = true;
                    this.f151903e = true;
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            m135760b();
            this.f151899a.m135358a(new a());
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21931kg
    /* JADX INFO: renamed from: a */
    public final void mo135765a(@NotNull InterfaceC22003lg autograbRequestListener) {
        Intrinsics.m151744j(autograbRequestListener, "autograbRequestListener");
        synchronized (f151898g) {
            this.f151902d.put(autograbRequestListener, null);
        }
        try {
            m135764d();
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
            this.f151900b.getClass();
            C21666gd.m136671b();
            m135758a();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21931kg
    /* JADX INFO: renamed from: b */
    public final void mo135766b(@NotNull InterfaceC22003lg autograbRequestListener) {
        Intrinsics.m151744j(autograbRequestListener, "autograbRequestListener");
        synchronized (f151898g) {
            this.f151902d.remove(autograbRequestListener);
        }
    }
}
