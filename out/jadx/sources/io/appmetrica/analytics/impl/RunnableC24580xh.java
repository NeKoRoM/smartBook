package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.xh */
/* JADX INFO: loaded from: classes13.dex */
public final class RunnableC24580xh implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f165963a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f165964b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24606yh f165965c;

    public RunnableC24580xh(C24606yh c24606yh, String str, List list) {
        this.f165965c = c24606yh;
        this.f165963a = str;
        this.f165964b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24606yh c24606yh = this.f165965c;
        C24606yh.m145974a(c24606yh.f165998a, c24606yh.f166001d, c24606yh.f166002e).reportEvent(this.f165963a, CollectionUtils.getMapFromList(this.f165964b));
    }
}
