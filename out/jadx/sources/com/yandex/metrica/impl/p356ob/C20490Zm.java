package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Zm */
/* JADX INFO: loaded from: classes14.dex */
public class C20490Zm<K, V> {

    /* JADX INFO: renamed from: a */
    private final HashMap<K, Collection<V>> f146971a;

    /* JADX INFO: renamed from: b */
    private final boolean f146972b;

    public C20490Zm() {
        this(false);
    }

    public C20490Zm(boolean z2) {
        this.f146971a = new HashMap<>();
        this.f146972b = z2;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public Collection<V> m131740a(@Nullable K k3) {
        return this.f146971a.get(k3);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public Collection<V> m131741a(@Nullable K k3, @Nullable V v2) {
        Collection<V> collection = this.f146971a.get(k3);
        ArrayList arrayList = collection == null ? new ArrayList() : new ArrayList(collection);
        arrayList.add(v2);
        return this.f146971a.put(k3, arrayList);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public Set<? extends Map.Entry<K, ? extends Collection<V>>> m131742a() {
        return this.f146971a.entrySet();
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public Collection<V> m131743b(@Nullable K k3) {
        return this.f146971a.remove(k3);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public Collection<V> m131744b(@Nullable K k3, @Nullable V v2) {
        Collection<V> collection = this.f146971a.get(k3);
        if (collection == null || !collection.remove(v2)) {
            return null;
        }
        if (collection.isEmpty() && this.f146972b) {
            this.f146971a.remove(k3);
        }
        return new ArrayList(collection);
    }

    /* JADX INFO: renamed from: b */
    public boolean m131745b() {
        return this.f146971a.isEmpty();
    }

    /* JADX INFO: renamed from: c */
    public int m131746c() {
        Iterator<Collection<V>> it = this.f146971a.values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().size();
        }
        return size;
    }

    public String toString() {
        return this.f146971a.toString();
    }
}
