package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class wy0<K, V> extends AbstractC22031m<K, V> {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: g */
    transient qw1<? extends List<V>> f160695g;

    wy0(Map<K, Collection<V>> map, qw1<? extends List<V>> qw1Var) {
        super(map);
        this.f160695g = (qw1) ud1.m141394a(qw1Var);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f160695g = (qw1) objectInputStream.readObject();
        m139303a((Map) objectInputStream.readObject());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.f160695g);
        objectOutputStream.writeObject(m139304c());
    }
}
