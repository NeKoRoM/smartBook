package com.yandex.mobile.ads.impl;

import com.monetization.ads.core.utils.CallbackStackTraceMarker;
import com.yandex.mobile.ads.instream.InstreamAdBreakEventListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class xd2 implements yo0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InstreamAdBreakEventListener f160854a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xd2$a */
    static final class C22742a extends Lambda implements Function0<Unit> {
        C22742a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            xd2.this.f160854a.onInstreamAdBreakCompleted();
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xd2$b */
    /* JADX INFO: loaded from: classes9.dex */
    static final class C22743b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f160857c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22743b(String str) {
            super(0);
            this.f160857c = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            xd2.this.f160854a.onInstreamAdBreakError(this.f160857c);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xd2$c */
    /* JADX INFO: loaded from: classes8.dex */
    static final class C22744c extends Lambda implements Function0<Unit> {
        C22744c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            xd2.this.f160854a.onInstreamAdBreakPrepared();
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xd2$d */
    /* JADX INFO: loaded from: classes4.dex */
    static final class C22745d extends Lambda implements Function0<Unit> {
        C22745d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            xd2.this.f160854a.onInstreamAdBreakStarted();
            return Unit.f175455a;
        }
    }

    public xd2(@NotNull InstreamAdBreakEventListener adBreakEventListener) {
        Intrinsics.m151744j(adBreakEventListener, "adBreakEventListener");
        this.f160854a = adBreakEventListener;
    }

    @Override // com.yandex.mobile.ads.impl.yo0
    public final void onInstreamAdBreakCompleted() {
        new CallbackStackTraceMarker(new C22742a());
    }

    @Override // com.yandex.mobile.ads.impl.yo0
    public final void onInstreamAdBreakError(@NotNull String reason) {
        Intrinsics.m151744j(reason, "reason");
        new CallbackStackTraceMarker(new C22743b(reason));
    }

    @Override // com.yandex.mobile.ads.impl.yo0
    public final void onInstreamAdBreakPrepared() {
        new CallbackStackTraceMarker(new C22744c());
    }

    @Override // com.yandex.mobile.ads.impl.yo0
    public final void onInstreamAdBreakStarted() {
        new CallbackStackTraceMarker(new C22745d());
    }
}
