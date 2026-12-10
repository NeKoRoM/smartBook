package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Fm */
/* JADX INFO: loaded from: classes13.dex */
public class C19991Fm<K, V> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Map<K, V> f145192a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final V f145193b;

    public C19991Fm(@NonNull V v2) {
        this(new HashMap(), v2);
    }

    @VisibleForTesting
    public C19991Fm(@NonNull Map<K, V> map, @NonNull V v2) {
        this.f145192a = map;
        this.f145193b = v2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public V m130319a(@Nullable K k3) {
        V v2 = this.f145192a.get(k3);
        return v2 == null ? this.f145193b : v2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public Set<K> m130320a() {
        return this.f145192a.keySet();
    }

    /* JADX INFO: renamed from: a */
    public void m130321a(@Nullable K k3, @Nullable V v2) {
        this.f145192a.put(k3, v2);
    }
}
