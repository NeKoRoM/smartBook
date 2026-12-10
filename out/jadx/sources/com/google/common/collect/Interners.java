package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Function;

/* JADX INFO: loaded from: classes8.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public final class Interners {

    /* JADX INFO: loaded from: classes5.dex */
    public static class InternerBuilder {
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static class InternerFunction<E> implements Function<E, E> {

        /* JADX INFO: renamed from: b */
        private final Interner f86793b;

        @Override // com.google.common.base.Function
        public Object apply(Object obj) {
            return this.f86793b.mo80384a(obj);
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object obj) {
            if (obj instanceof InternerFunction) {
                return this.f86793b.equals(((InternerFunction) obj).f86793b);
            }
            return false;
        }

        public int hashCode() {
            return this.f86793b.hashCode();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @VisibleForTesting
    static final class InternerImpl<E> implements Interner<E> {

        /* JADX INFO: renamed from: a */
        final MapMakerInternalMap f86794a;

        @Override // com.google.common.collect.Interner
        /* JADX INFO: renamed from: a */
        public Object mo80384a(Object obj) {
            Object key;
            do {
                MapMakerInternalMap.InternalEntry internalEntryM80548d = this.f86794a.m80548d(obj);
                if (internalEntryM80548d != null && (key = internalEntryM80548d.getKey()) != null) {
                    return key;
                }
            } while (((MapMaker.Dummy) this.f86794a.putIfAbsent(obj, MapMaker.Dummy.VALUE)) != null);
            return obj;
        }
    }
}
