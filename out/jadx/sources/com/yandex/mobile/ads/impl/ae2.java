package com.yandex.mobile.ads.impl;

import com.monetization.ads.core.utils.CallbackStackTraceMarker;
import com.yandex.mobile.ads.instream.InstreamAdListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class ae2 implements fh0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InstreamAdListener f149921a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ae2$a */
    static final class C21265a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f149923c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21265a(String str) {
            super(0);
            this.f149923c = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ae2.this.f149921a.onError(this.f149923c);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ae2$b */
    /* JADX INFO: loaded from: classes6.dex */
    static final class C21266b extends Lambda implements Function0<Unit> {
        C21266b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ae2.this.f149921a.onInstreamAdCompleted();
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ae2$c */
    /* JADX INFO: loaded from: classes14.dex */
    static final class C21267c extends Lambda implements Function0<Unit> {
        C21267c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ae2.this.f149921a.onInstreamAdPrepared();
            return Unit.f175455a;
        }
    }

    public ae2(@NotNull InstreamAdListener instreamAdListener) {
        Intrinsics.m151744j(instreamAdListener, "instreamAdListener");
        this.f149921a = instreamAdListener;
    }

    @Override // com.yandex.mobile.ads.impl.fh0
    public final void onError(@NotNull String reason) {
        Intrinsics.m151744j(reason, "reason");
        new CallbackStackTraceMarker(new C21265a(reason));
    }

    @Override // com.yandex.mobile.ads.impl.fh0
    public final void onInstreamAdCompleted() {
        new CallbackStackTraceMarker(new C21266b());
    }

    @Override // com.yandex.mobile.ads.impl.fh0
    public final void onInstreamAdPrepared() {
        new CallbackStackTraceMarker(new C21267c());
    }
}
