package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.Iterator;

/* JADX INFO: renamed from: com.applovin.impl.yo */
/* JADX INFO: loaded from: classes12.dex */
abstract class AbstractC5324yo implements Iterator {

    /* JADX INFO: renamed from: a */
    final Iterator f60707a;

    AbstractC5324yo(Iterator it) {
        this.f60707a = (Iterator) Preconditions.checkNotNull(it);
    }

    /* JADX INFO: renamed from: a */
    abstract Object mo52920a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f60707a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return mo52920a(this.f60707a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f60707a.remove();
    }
}
