package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.th */
/* JADX INFO: loaded from: classes13.dex */
public final class RunnableC24476th implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f165782a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f165783b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24606yh f165784c;

    public RunnableC24476th(C24606yh c24606yh, String str, String str2) {
        this.f165784c = c24606yh;
        this.f165782a = str;
        this.f165783b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24606yh c24606yh = this.f165784c;
        C24606yh.m145974a(c24606yh.f165998a, c24606yh.f166001d, c24606yh.f166002e).putAppEnvironmentValue(this.f165782a, this.f165783b);
    }
}
