package com.yandex.div.core.util;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\u0004\n\u0002\u0010\u001f\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0006J!\u0010\u000b\u001a\u0004\u0018\u00018\u00012\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000f\u001a\u00020\u00072\u0014\u0010\u000e\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u0004\u0018\u00018\u00012\b\u0010\t\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0011\u001a\u00020\u00132\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0011\u0010\u0014J\u001c\u0010\u0015\u001a\u0004\u0018\u00018\u00012\b\u0010\t\u001a\u0004\u0018\u00018\u0000H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\u0019\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR&\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d0\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001eR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00010\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, m150671d2 = {"Lcom/yandex/div/core/util/SynchronizedWeakHashMap;", "", "K", "N", "Ljava/util/WeakHashMap;", "<init>", "()V", "", "clear", C14170v8.h.f104159W, "value", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", "from", "putAll", "(Ljava/util/Map;)V", "remove", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "get", "a", "()Ljava/util/Map;", "Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Object;", "lock", "", "", "()Ljava/util/Set;", "entries", "c", "keys", "", "f", "()Ljava/util/Collection;", "values", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class SynchronizedWeakHashMap<K, N> extends WeakHashMap<K, N> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Object lock = new Object();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final Map m120812a() {
        LinkedHashMap linkedHashMap;
        synchronized (this.lock) {
            Set<Map.Entry> setEntrySet = entrySet();
            linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(setEntrySet, 10)), 16));
            for (Map.Entry entry : setEntrySet) {
                Pair pairM150704a = TuplesKt.m150704a(entry.getKey(), entry.getValue());
                linkedHashMap.put(pairM150704a.m150681e(), pairM150704a.m150682f());
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: b */
    public Set m120813b() {
        Set setEntrySet;
        synchronized (this.lock) {
            setEntrySet = super.entrySet();
        }
        Intrinsics.m151743i(setEntrySet, "synchronized(lock) { super.entries }");
        return setEntrySet;
    }

    /* JADX INFO: renamed from: c */
    public Set m120814c() {
        Set<K> setKeySet;
        synchronized (this.lock) {
            setKeySet = super.keySet();
        }
        Intrinsics.m151743i(setKeySet, "synchronized(lock) { super.keys }");
        return setKeySet;
    }

    @Override // java.util.WeakHashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        synchronized (this.lock) {
            super.clear();
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: d */
    public /* bridge */ int m120815d() {
        return super.size();
    }

    @Override // java.util.WeakHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set entrySet() {
        return m120813b();
    }

    /* JADX INFO: renamed from: f */
    public Collection m120816f() {
        Collection collectionValues;
        synchronized (this.lock) {
            collectionValues = super.values();
        }
        Intrinsics.m151743i(collectionValues, "synchronized(lock) { super.values }");
        return collectionValues;
    }

    @Override // java.util.WeakHashMap, java.util.AbstractMap, java.util.Map
    public Object get(Object key) {
        Object obj;
        synchronized (this.lock) {
            obj = super.get(key);
        }
        return obj;
    }

    @Override // java.util.WeakHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set keySet() {
        return m120814c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.WeakHashMap, java.util.AbstractMap, java.util.Map
    public Object put(Object key, Object value) {
        Object objPut;
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(value, "value");
        synchronized (this.lock) {
            objPut = super.put(key, value);
        }
        return objPut;
    }

    @Override // java.util.WeakHashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map from) {
        Intrinsics.m151744j(from, "from");
        synchronized (this.lock) {
            super.putAll(from);
            Unit unit = Unit.f175455a;
        }
    }

    @Override // java.util.WeakHashMap, java.util.AbstractMap, java.util.Map
    public Object remove(Object key) {
        Object objRemove;
        synchronized (this.lock) {
            objRemove = super.remove(key);
        }
        return objRemove;
    }

    @Override // java.util.Map
    public boolean remove(Object key, Object value) {
        boolean zRemove;
        if (key == null || value == null) {
            return false;
        }
        synchronized (this.lock) {
            zRemove = super.remove(key, value);
        }
        return zRemove;
    }

    @Override // java.util.WeakHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return m120815d();
    }

    @Override // java.util.WeakHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection values() {
        return m120816f();
    }
}
