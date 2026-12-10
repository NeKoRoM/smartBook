package io.appmetrica.analytics.impl;

import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.xf */
/* JADX INFO: loaded from: classes14.dex */
public final class C24578xf implements InstallReferrerStateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC23565Jf f165961a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24630zf f165962b;

    public C24578xf(C24630zf c24630zf, InterfaceC23565Jf interfaceC23565Jf) {
        this.f165962b = c24630zf;
        this.f165961a = interfaceC23565Jf;
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public final void onInstallReferrerServiceDisconnected() {
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public final void onInstallReferrerSetupFinished(int i3) {
        if (i3 == 0) {
            try {
                ReferrerDetails installReferrer = this.f165962b.f166064a.getInstallReferrer();
                this.f165962b.f166065b.execute(new RunnableC24552wf(this, new C23445Ef(installReferrer.getInstallReferrer(), installReferrer.getReferrerClickTimestampSeconds(), installReferrer.getInstallBeginTimestampSeconds(), EnumC23420Df.f163117c)));
            } catch (Throwable th) {
                this.f165962b.f166065b.execute(new RunnableC24604yf(this.f165961a, th));
            }
        } else {
            this.f165962b.f166065b.execute(new RunnableC24604yf(this.f165961a, new IllegalStateException("Referrer check failed with error " + i3)));
        }
        try {
            this.f165962b.f166064a.endConnection();
        } catch (Throwable unused) {
        }
    }
}
