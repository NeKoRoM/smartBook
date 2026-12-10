package com.yandex.mobile.ads.impl;

import com.monetization.ads.core.utils.CallbackStackTraceMarker;
import com.yandex.mobile.ads.common.InitializationListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class ud2 implements InterfaceC22393rq {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InitializationListener f159184a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ud2$a */
    /* JADX INFO: loaded from: classes11.dex */
    static final class C22552a extends Lambda implements Function0<Unit> {
        C22552a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ud2.this.f159184a.onInitializationCompleted();
            return Unit.f175455a;
        }
    }

    public ud2(@NotNull InitializationListener initializationListener) {
        Intrinsics.m151744j(initializationListener, "initializationListener");
        this.f159184a = initializationListener;
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof ud2) && Intrinsics.m151739e(((ud2) obj).f159184a, this.f159184a);
    }

    public final int hashCode() {
        return this.f159184a.hashCode();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22393rq
    public final void onInitializationCompleted() {
        new CallbackStackTraceMarker(new C22552a());
    }
}
