package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class xp1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final wo0 f161028a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final lo1 f161029b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final y40 f161030c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xp1$a */
    /* JADX INFO: loaded from: classes14.dex */
    static final class C22775a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Context f161032c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22775a(Context context) {
            super(0);
            this.f161032c = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            xp1.this.m142815b(this.f161032c);
            return Unit.f175455a;
        }
    }

    public xp1(@NotNull so0 mainThreadHandler, @NotNull wo0 manifestAnalyzer, @NotNull ze2 sdkEnvironmentModule) {
        Intrinsics.m151744j(mainThreadHandler, "mainThreadHandler");
        Intrinsics.m151744j(manifestAnalyzer, "manifestAnalyzer");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        this.f161028a = manifestAnalyzer;
        this.f161029b = sdkEnvironmentModule;
        this.f161030c = new y40(mainThreadHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m142812a() {
        dl0.m135495a(new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m142815b(Context context) {
        this.f161028a.getClass();
        if (wo0.m142476d(context)) {
            qw0.m140172a(context, this.f161029b, new InterfaceC22393rq() { // from class: com.yandex.mobile.ads.impl.ww2
                @Override // com.yandex.mobile.ads.impl.InterfaceC22393rq
                public final void onInitializationCompleted() {
                    xp1.m142812a();
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m142816a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
        if (un1VarM142488a == null || !un1VarM142488a.m141507L()) {
            m142815b(context);
        } else {
            this.f161030c.m143079a(new C22775a(context));
        }
    }
}
