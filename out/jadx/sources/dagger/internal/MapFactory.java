package dagger.internal;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class MapFactory<K, V> extends AbstractMapFactory<K, V, V> {

    /* JADX INFO: renamed from: b */
    private static final Provider f162393b = InstanceFactory.m143800a(Collections.emptyMap());

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Builder<K, V> extends AbstractMapFactory.Builder<K, V, V> {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Map get() {
        LinkedHashMap linkedHashMapM143794c = DaggerCollections.m143794c(m143790a().size());
        for (Map.Entry<K, V> entry : m143790a().entrySet()) {
            linkedHashMapM143794c.put(entry.getKey(), ((Provider) entry.getValue()).get());
        }
        return Collections.unmodifiableMap(linkedHashMapM143794c);
    }
}
