package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.profile.UserProfile;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Li */
/* JADX INFO: loaded from: classes14.dex */
public final class C23616Li implements InterfaceC23656Na {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ UserProfile f163549a;

    public C23616Li(UserProfile userProfile) {
        this.f163549a = userProfile;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23656Na
    /* JADX INFO: renamed from: a */
    public final void mo144201a(InterfaceC23680Oa interfaceC23680Oa) {
        interfaceC23680Oa.reportUserProfile(this.f163549a);
    }
}
