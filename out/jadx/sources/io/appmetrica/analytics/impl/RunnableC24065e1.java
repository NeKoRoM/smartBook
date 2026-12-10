package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.e1 */
/* JADX INFO: loaded from: classes13.dex */
public final class RunnableC24065e1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f164627a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f164628b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24173i1 f164629c;

    public RunnableC24065e1(C24173i1 c24173i1, String str, List list) {
        this.f164629c = c24173i1;
        this.f164627a = str;
        this.f164628b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24173i1.m145271a(this.f164629c).reportEvent(this.f164627a, CollectionUtils.getMapFromList(this.f164628b));
    }
}
