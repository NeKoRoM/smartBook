package com.applovin.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.e */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4308e extends AbstractC4345f implements InterfaceC4321ec {
    protected AbstractC4308e(Map map) {
        super(map);
    }

    @Override // com.applovin.impl.AbstractC4345f
    /* JADX INFO: renamed from: a */
    Collection mo47402a(Object obj, Collection collection) {
        return m47719a(obj, (List) collection, null);
    }

    @Override // com.applovin.impl.AbstractC4419h, com.applovin.impl.InterfaceC5130tf
    /* JADX INFO: renamed from: a */
    public Map mo47403a() {
        return super.mo47403a();
    }

    @Override // com.applovin.impl.AbstractC4345f
    /* JADX INFO: renamed from: c */
    Collection mo47404c(Collection collection) {
        return Collections.unmodifiableList((List) collection);
    }

    @Override // com.applovin.impl.AbstractC4419h
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.applovin.impl.AbstractC4345f, com.applovin.impl.InterfaceC5130tf
    public boolean put(Object obj, Object obj2) {
        return super.put(obj, obj2);
    }
}
