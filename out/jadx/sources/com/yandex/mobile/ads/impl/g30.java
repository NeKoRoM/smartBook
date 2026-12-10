package com.yandex.mobile.ads.impl;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class g30 {

    /* JADX INFO: renamed from: c */
    private static final long f152645c = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: a */
    @NotNull
    private final gc1.InterfaceC21664b f152646a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final oa1 f152647b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.g30$a */
    /* JADX INFO: loaded from: classes6.dex */
    private final class C21646a implements qa1 {
        public C21646a() {
        }

        @Override // com.yandex.mobile.ads.impl.qa1
        /* JADX INFO: renamed from: a */
        public final void mo136581a() {
            g30.this.f152646a.mo136665b(t20.m140932a());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g30(gc1.InterfaceC21664b interfaceC21664b) {
        this(interfaceC21664b, oa1.C22172a.m139398a(false));
        int i3 = oa1.f156222a;
    }

    @JvmOverloads
    public g30(@NotNull gc1.InterfaceC21664b eventListener, @NotNull oa1 pausableTimer) {
        Intrinsics.m151744j(eventListener, "eventListener");
        Intrinsics.m151744j(pausableTimer, "pausableTimer");
        this.f152646a = eventListener;
        this.f152647b = pausableTimer;
    }

    /* JADX INFO: renamed from: a */
    public final void m136579a() {
        this.f152647b.mo139396a(f152645c, new C21646a());
    }

    /* JADX INFO: renamed from: b */
    public final void m136580b() {
        this.f152647b.stop();
    }
}
