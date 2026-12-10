package dagger.internal;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class MapBuilder<K, V> {

    /* JADX INFO: renamed from: a */
    private final Map f162392a;

    private MapBuilder(int i3) {
        this.f162392a = DaggerCollections.m143794c(i3);
    }

    /* JADX INFO: renamed from: b */
    public static MapBuilder m143806b(int i3) {
        return new MapBuilder(i3);
    }

    /* JADX INFO: renamed from: a */
    public Map m143807a() {
        return this.f162392a.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f162392a);
    }

    /* JADX INFO: renamed from: c */
    public MapBuilder m143808c(Object obj, Object obj2) {
        this.f162392a.put(obj, obj2);
        return this;
    }
}
