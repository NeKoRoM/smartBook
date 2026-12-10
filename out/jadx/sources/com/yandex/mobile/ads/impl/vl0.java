package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes6.dex */
final class vl0 extends AbstractC21893k<Object> {

    /* JADX INFO: renamed from: d */
    final /* synthetic */ Iterator f159947d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ vd1 f159948e;

    vl0(Iterator it, vd1 vd1Var) {
        this.f159947d = it;
        this.f159948e = vd1Var;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21893k
    @CheckForNull
    /* JADX INFO: renamed from: a */
    protected final Object mo134081a() {
        while (this.f159947d.hasNext()) {
            Object next = this.f159947d.next();
            if (this.f159948e.apply(next)) {
                return next;
            }
        }
        m137887b();
        return null;
    }
}
