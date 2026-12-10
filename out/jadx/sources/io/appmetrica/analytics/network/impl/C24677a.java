package io.appmetrica.analytics.network.impl;

import javax.net.ssl.HttpsURLConnection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.network.impl.a */
/* JADX INFO: loaded from: classes10.dex */
public final class C24677a extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ HttpsURLConnection f166200a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24677a(HttpsURLConnection httpsURLConnection) {
        super(0);
        this.f166200a = httpsURLConnection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f166200a.getInputStream();
    }
}
