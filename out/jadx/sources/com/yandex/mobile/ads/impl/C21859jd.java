package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jd */
/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
public final class C21859jd {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Object f154162a = new Object();

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ArrayList f154163b = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final void m137733a() {
        synchronized (this.f154162a) {
            this.f154163b.clear();
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m137734a(@NotNull C21785id appMetricaIdentifiers) {
        ArrayList arrayList;
        Intrinsics.m151744j(appMetricaIdentifiers, "appMetricaIdentifiers");
        synchronized (this.f154162a) {
            arrayList = new ArrayList(this.f154163b);
            this.f154163b.clear();
            Unit unit = Unit.f175455a;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((se0) it.next()).m140704a(appMetricaIdentifiers);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m137735a(@NotNull se0 observer) {
        Intrinsics.m151744j(observer, "observer");
        synchronized (this.f154162a) {
            this.f154163b.add(observer);
        }
    }
}
