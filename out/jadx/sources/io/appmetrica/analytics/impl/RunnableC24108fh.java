package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.profile.UserProfile;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.fh */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC24108fh implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ UserProfile f164803a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24606yh f164804b;

    public RunnableC24108fh(C24606yh c24606yh, UserProfile userProfile) {
        this.f164804b = c24606yh;
        this.f164803a = userProfile;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24606yh c24606yh = this.f164804b;
        C24606yh.m145974a(c24606yh.f165998a, c24606yh.f166001d, c24606yh.f166002e).reportUserProfile(this.f164803a);
    }
}
