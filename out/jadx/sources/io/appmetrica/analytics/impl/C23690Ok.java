package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.StartupParamsCallback;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ok */
/* JADX INFO: loaded from: classes4.dex */
public final class C23690Ok implements InterfaceC23336A6 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ StartupParamsCallback f163685a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23714Pk f163686b;

    public C23690Ok(C23714Pk c23714Pk, StartupParamsCallback startupParamsCallback) {
        this.f163686b = c23714Pk;
        this.f163685a = startupParamsCallback;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23336A6
    /* JADX INFO: renamed from: a */
    public final void mo143934a(int i3, Bundle bundle) {
        this.f163686b.m144472b(bundle, this.f163685a);
    }
}
