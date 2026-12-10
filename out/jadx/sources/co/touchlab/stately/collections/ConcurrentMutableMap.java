package co.touchlab.stately.collections;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\u0004\n\u0002\u0010\u001f\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00060\u0003j\u0002`\u00042\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u001a\u0010\f\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0006\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0017\u001a\u00020\u00102\u0014\u0010\u0016\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0019\u0010\rR \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u00060\u0003j\u0002`\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R&\u0010'\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010%0$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010&R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010&R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00010*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, m150671d2 = {"Lco/touchlab/stately/collections/ConcurrentMutableMap;", "K", "V", "", "Lco/touchlab/stately/concurrency/Synchronizable;", "", C14170v8.h.f104159W, "", "containsKey", "(Ljava/lang/Object;)Z", "value", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "isEmpty", "()Z", "", "clear", "()V", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", "from", "putAll", "(Ljava/util/Map;)V", "remove", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Map;", "del", "c", "Ljava/lang/Object;", "syncTarget", "", "f", "()I", "size", "", "", "()Ljava/util/Set;", "entries", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "keys", "", "g", "()Ljava/util/Collection;", "values", "stately-concurrent-collections"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ConcurrentMutableMap<K, V> implements Map<K, V>, KMutableMap {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Map del;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Object syncTarget;

    /* JADX INFO: renamed from: b */
    public Set m42767b() {
        Object objInvoke;
        Object obj = this.syncTarget;
        Function0<ConcurrentMutableSet<Map.Entry<K, V>>> function0 = new Function0<ConcurrentMutableSet<Map.Entry<K, V>>>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap$entries$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ConcurrentMutableSet invoke() {
                ConcurrentMutableMap concurrentMutableMap = this.f49814g;
                return new ConcurrentMutableSet(concurrentMutableMap, concurrentMutableMap.del.entrySet());
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return (Set) objInvoke;
    }

    @Override // java.util.Map
    public void clear() {
        Object obj = this.syncTarget;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap.clear.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168311invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168311invoke() {
                ConcurrentMutableMap.this.del.clear();
            }
        };
        synchronized (obj) {
            function0.invoke();
        }
    }

    @Override // java.util.Map
    public boolean containsKey(final Object key) {
        Object objInvoke;
        Object obj = this.syncTarget;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap.containsKey.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableMap.this.del.containsKey(key));
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return ((Boolean) objInvoke).booleanValue();
    }

    @Override // java.util.Map
    public boolean containsValue(final Object value) {
        Object objInvoke;
        Object obj = this.syncTarget;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap.containsValue.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableMap.this.del.containsValue(value));
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return ((Boolean) objInvoke).booleanValue();
    }

    /* JADX INFO: renamed from: d */
    public Set m42768d() {
        Object objInvoke;
        Object obj = this.syncTarget;
        Function0<ConcurrentMutableSet<K>> function0 = new Function0<ConcurrentMutableSet<K>>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap$keys$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ConcurrentMutableSet invoke() {
                ConcurrentMutableMap concurrentMutableMap = this.f49818g;
                return new ConcurrentMutableSet(concurrentMutableMap, concurrentMutableMap.del.keySet());
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return (Set) objInvoke;
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return m42767b();
    }

    /* JADX INFO: renamed from: f */
    public int m42769f() {
        Object objInvoke;
        Object obj = this.syncTarget;
        Function0<Integer> function0 = new Function0<Integer>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap.size.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                return Integer.valueOf(ConcurrentMutableMap.this.del.size());
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return ((Number) objInvoke).intValue();
    }

    /* JADX INFO: renamed from: g */
    public Collection m42770g() {
        Object objInvoke;
        Object obj = this.syncTarget;
        Function0<ConcurrentMutableCollection<V>> function0 = new Function0<ConcurrentMutableCollection<V>>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap.values.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ConcurrentMutableCollection invoke() {
                ConcurrentMutableMap concurrentMutableMap = ConcurrentMutableMap.this;
                return new ConcurrentMutableCollection(concurrentMutableMap, concurrentMutableMap.del.values());
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return (Collection) objInvoke;
    }

    @Override // java.util.Map
    public Object get(final Object key) {
        Object objInvoke;
        Object obj = this.syncTarget;
        Function0<V> function0 = new Function0<V>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap.get.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConcurrentMutableMap.this.del.get(key);
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return objInvoke;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        Object objInvoke;
        Object obj = this.syncTarget;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap.isEmpty.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableMap.this.del.isEmpty());
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return ((Boolean) objInvoke).booleanValue();
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return m42768d();
    }

    @Override // java.util.Map
    public Object put(final Object key, final Object value) {
        Object objInvoke;
        Object obj = this.syncTarget;
        Function0<V> function0 = new Function0<V>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap.put.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConcurrentMutableMap.this.del.put(key, value);
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return objInvoke;
    }

    @Override // java.util.Map
    public void putAll(final Map from) {
        Intrinsics.m151744j(from, "from");
        Object obj = this.syncTarget;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap.putAll.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168312invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168312invoke() {
                ConcurrentMutableMap.this.del.putAll(from);
            }
        };
        synchronized (obj) {
            function0.invoke();
        }
    }

    @Override // java.util.Map
    public Object remove(final Object key) {
        Object objInvoke;
        Object obj = this.syncTarget;
        Function0<V> function0 = new Function0<V>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap.remove.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConcurrentMutableMap.this.del.remove(key);
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return objInvoke;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return m42769f();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return m42770g();
    }
}
