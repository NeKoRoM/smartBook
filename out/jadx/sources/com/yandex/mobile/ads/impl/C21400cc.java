package com.yandex.mobile.ads.impl;

import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cc */
/* JADX INFO: loaded from: classes3.dex */
public final class C21400cc implements C21574ey.a {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ String f150928a = "com.google.android.gms.org.conscrypt";

    C21400cc() {
    }

    @Override // com.yandex.mobile.ads.impl.C21574ey.a
    /* JADX INFO: renamed from: a */
    public final boolean mo134865a(@NotNull SSLSocket sslSocket) {
        Intrinsics.m151744j(sslSocket, "sslSocket");
        String name = sslSocket.getClass().getName();
        Intrinsics.m151743i(name, "getName(...)");
        return StringsKt.m157971R(name, this.f150928a + ".", false, 2, null);
    }

    @Override // com.yandex.mobile.ads.impl.C21574ey.a
    @NotNull
    /* JADX INFO: renamed from: b */
    public final C21462dc mo134866b(@NotNull SSLSocket sslSocket) {
        Intrinsics.m151744j(sslSocket, "sslSocket");
        int i3 = C21462dc.f151410g;
        return C21462dc.a.m135352b(sslSocket.getClass());
    }
}
