package com.yandex.mobile.ads.impl;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes14.dex */
public abstract class n80<K, V> extends o80 implements Map<K, V> {
    protected n80() {
    }

    /* JADX INFO: renamed from: a */
    protected final boolean m139078a(@CheckForNull Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        return ((cr1.C21423a) entrySet()).equals(((Map) obj).entrySet());
    }

    /* JADX INFO: renamed from: b */
    protected abstract Map<K, V> mo136013b();

    /* JADX INFO: renamed from: c */
    protected final int m139079c() {
        return cr1.m135052a(entrySet());
    }

    @Override // java.util.Map
    public final void clear() {
        mo136013b().clear();
    }

    public boolean containsKey(@CheckForNull Object obj) {
        return mo136013b().containsKey(obj);
    }

    public Set<Map.Entry<K, V>> entrySet() {
        return mo136013b().entrySet();
    }

    @CheckForNull
    public V get(@CheckForNull Object obj) {
        return mo136013b().get(obj);
    }

    public boolean isEmpty() {
        return mo136013b().isEmpty();
    }

    public Set<K> keySet() {
        return mo136013b().keySet();
    }

    @Override // java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public final V put(K k3, V v2) {
        return mo136013b().put(k3, v2);
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        mo136013b().putAll(map);
    }

    @Override // java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public final V remove(@CheckForNull Object obj) {
        return mo136013b().remove(obj);
    }

    public int size() {
        return mo136013b().size();
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        return mo136013b().values();
    }
}
