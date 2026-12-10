package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class rf2 {

    /* JADX INFO: renamed from: c */
    private static rf2 f157701c = new rf2();

    /* JADX INFO: renamed from: a */
    private final ArrayList<qf2> f157702a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    private final ArrayList<qf2> f157703b = new ArrayList<>();

    private rf2() {
    }

    /* JADX INFO: renamed from: a */
    public static rf2 m140302a() {
        return f157701c;
    }

    /* JADX INFO: renamed from: a */
    public final void m140303a(qf2 qf2Var) {
        this.f157702a.add(qf2Var);
    }

    /* JADX INFO: renamed from: b */
    public final Collection<qf2> m140304b() {
        return Collections.unmodifiableCollection(this.f157702a);
    }

    /* JADX INFO: renamed from: b */
    public final void m140305b(qf2 qf2Var) {
        boolean z2 = this.f157703b.size() > 0;
        this.f157703b.add(qf2Var);
        if (z2) {
            return;
        }
        xg2.m142771a().m142774b();
    }

    /* JADX INFO: renamed from: c */
    public final Collection<qf2> m140306c() {
        return Collections.unmodifiableCollection(this.f157703b);
    }

    /* JADX INFO: renamed from: c */
    public final void m140307c(qf2 qf2Var) {
        boolean z2 = this.f157703b.size() > 0;
        this.f157702a.remove(qf2Var);
        this.f157703b.remove(qf2Var);
        if (!z2 || this.f157703b.size() > 0) {
            return;
        }
        xg2.m142771a().m142775c();
    }
}
