package org.apache.commons.lang3.builder;

import org.apache.commons.lang3.tuple.Pair;

/* JADX INFO: loaded from: classes.dex */
public abstract class Diff<T> extends Pair<T, T> {

    /* JADX INFO: renamed from: c */
    private final String f185526c;

    /* JADX INFO: renamed from: d */
    public final String m163150d() {
        return this.f185526c;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Cannot alter Diff object.");
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public final String toString() {
        return String.format("[%s: %s, %s]", this.f185526c, mo163151b(), mo163152c());
    }
}
