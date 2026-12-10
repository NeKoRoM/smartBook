package dagger.internal;

import dagger.Lazy;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
public final class MapProviderFactory<K, V> extends AbstractMapFactory<K, V, Provider<V>> implements Lazy<Map<K, Provider<V>>> {

    /* JADX INFO: loaded from: classes9.dex */
    public static final class Builder<K, V> extends AbstractMapFactory.Builder<K, V, Provider<V>> {

        /* JADX INFO: renamed from: dagger.internal.MapProviderFactory$Builder$1 */
        /* JADX INFO: loaded from: classes4.dex */
        class C230221 implements Provider<Map<Object, Provider<Object>>> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ javax.inject.Provider f162394a;

            @Override // javax.inject.Provider
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map get() {
                Map map = (Map) this.f162394a.get();
                if (map.isEmpty()) {
                    return Collections.emptyMap();
                }
                LinkedHashMap linkedHashMapM143794c = DaggerCollections.m143794c(map.size());
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    linkedHashMapM143794c.put(entry.getKey(), Providers.m143822a((javax.inject.Provider) entry.getValue()));
                }
                return Collections.unmodifiableMap(linkedHashMapM143794c);
            }
        }

        private Builder(int i3) {
            super(i3);
        }

        /* JADX INFO: renamed from: b */
        public MapProviderFactory m143812b() {
            return new MapProviderFactory(this.f162383a);
        }

        /* JADX INFO: renamed from: c */
        public Builder m143813c(Object obj, Provider provider) {
            super.m143791a(obj, provider);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m143814d(Object obj, javax.inject.Provider provider) {
            return m143813c(obj, Providers.m143822a(provider));
        }
    }

    private MapProviderFactory(Map map) {
        super(map);
    }

    /* JADX INFO: renamed from: b */
    public static Builder m143810b(int i3) {
        return new Builder(i3);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Map get() {
        return m143790a();
    }
}
