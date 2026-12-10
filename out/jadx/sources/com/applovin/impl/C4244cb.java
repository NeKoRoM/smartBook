package com.applovin.impl;

import java.io.Serializable;

/* JADX INFO: renamed from: com.applovin.impl.cb */
/* JADX INFO: loaded from: classes2.dex */
class C4244cb extends AbstractC4382g implements Serializable {

    /* JADX INFO: renamed from: a */
    final Object f53573a;

    /* JADX INFO: renamed from: b */
    final Object f53574b;

    C4244cb(Object obj, Object obj2) {
        this.f53573a = obj;
        this.f53574b = obj2;
    }

    @Override // com.applovin.impl.AbstractC4382g, java.util.Map.Entry
    public final Object getKey() {
        return this.f53573a;
    }

    @Override // com.applovin.impl.AbstractC4382g, java.util.Map.Entry
    public final Object getValue() {
        return this.f53574b;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
