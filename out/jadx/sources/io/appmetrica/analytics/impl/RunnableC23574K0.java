package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.profile.UserProfile;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.K0 */
/* JADX INFO: loaded from: classes5.dex */
public final class RunnableC23574K0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ UserProfile f163477a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24173i1 f163478b;

    public RunnableC23574K0(C24173i1 c24173i1, UserProfile userProfile) {
        this.f163478b = c24173i1;
        this.f163477a = userProfile;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24173i1.m145271a(this.f163478b).reportUserProfile(this.f163477a);
    }
}
