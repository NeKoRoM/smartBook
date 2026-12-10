package org.apache.commons.lang3.concurrent;

import java.util.Objects;

/* JADX INFO: loaded from: classes13.dex */
public class ConstantInitializer<T> implements ConcurrentInitializer<T> {

    /* JADX INFO: renamed from: a */
    private final Object f185627a;

    /* JADX INFO: renamed from: a */
    public final Object m163312a() {
        return this.f185627a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ConstantInitializer) {
            return Objects.equals(m163312a(), ((ConstantInitializer) obj).m163312a());
        }
        return false;
    }

    public int hashCode() {
        if (m163312a() != null) {
            return m163312a().hashCode();
        }
        return 0;
    }

    public String toString() {
        return String.format("ConstantInitializer@%d [ object = %s ]", Integer.valueOf(System.identityHashCode(this)), String.valueOf(m163312a()));
    }
}
