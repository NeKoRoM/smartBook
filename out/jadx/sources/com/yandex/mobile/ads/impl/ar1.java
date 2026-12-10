package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes12.dex */
final class ar1 extends AbstractC21893k<Object> {

    /* JADX INFO: renamed from: d */
    final Iterator<Object> f150052d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ br1 f150053e;

    ar1(br1 br1Var) {
        this.f150053e = br1Var;
        this.f150052d = br1Var.f150610b.iterator();
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21893k
    @CheckForNull
    /* JADX INFO: renamed from: a */
    protected final Object mo134081a() {
        while (this.f150052d.hasNext()) {
            Object next = this.f150052d.next();
            if (this.f150053e.f150611c.contains(next)) {
                return next;
            }
        }
        m137887b();
        return null;
    }
}
