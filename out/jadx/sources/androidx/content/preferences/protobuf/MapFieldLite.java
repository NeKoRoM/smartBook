package androidx.content.preferences.protobuf;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public final class MapFieldLite<K, V> extends LinkedHashMap<K, V> {

    /* JADX INFO: renamed from: c */
    private static final MapFieldLite f36968c;

    /* JADX INFO: renamed from: b */
    private boolean f36969b;

    static {
        MapFieldLite mapFieldLite = new MapFieldLite();
        f36968c = mapFieldLite;
        mapFieldLite.m29847p();
    }

    private MapFieldLite() {
        this.f36969b = true;
    }

    private MapFieldLite(Map map) {
        super(map);
        this.f36969b = true;
    }

    /* JADX INFO: renamed from: a */
    static int m29839a(Map map) {
        int iM29840b = 0;
        for (Map.Entry<K, V> entry : map.entrySet()) {
            iM29840b += m29840b(entry.getValue()) ^ m29840b(entry.getKey());
        }
        return iM29840b;
    }

    /* JADX INFO: renamed from: b */
    private static int m29840b(Object obj) {
        if (obj instanceof byte[]) {
            return Internal.m29750d((byte[]) obj);
        }
        if (obj instanceof Internal.EnumLite) {
            throw new UnsupportedOperationException();
        }
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: c */
    private static void m29841c(Map map) {
        for (K k3 : map.keySet()) {
            Internal.m29747a(k3);
            Internal.m29747a(map.get(k3));
        }
    }

    /* JADX INFO: renamed from: d */
    public static MapFieldLite m29842d() {
        return f36968c;
    }

    /* JADX INFO: renamed from: f */
    private void m29843f() {
        if (!m29846o()) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: i */
    private static boolean m29844i(Object obj, Object obj2) {
        return ((obj instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) obj, (byte[]) obj2) : obj.equals(obj2);
    }

    /* JADX INFO: renamed from: m */
    static boolean m29845m(Map map, Map map2) {
        if (map == map2) {
            return true;
        }
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey()) || !m29844i(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        m29843f();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        return isEmpty() ? Collections.emptySet() : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        return (obj instanceof Map) && m29845m(this, (Map) obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return m29839a(this);
    }

    /* JADX INFO: renamed from: o */
    public boolean m29846o() {
        return this.f36969b;
    }

    /* JADX INFO: renamed from: p */
    public void m29847p() {
        this.f36969b = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        m29843f();
        Internal.m29747a(obj);
        Internal.m29747a(obj2);
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map map) {
        m29843f();
        m29841c(map);
        super.putAll(map);
    }

    /* JADX INFO: renamed from: q */
    public void m29848q(MapFieldLite mapFieldLite) {
        m29843f();
        if (mapFieldLite.isEmpty()) {
            return;
        }
        putAll(mapFieldLite);
    }

    /* JADX INFO: renamed from: r */
    public MapFieldLite m29849r() {
        return isEmpty() ? new MapFieldLite() : new MapFieldLite(this);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        m29843f();
        return super.remove(obj);
    }
}
