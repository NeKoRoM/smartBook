package androidx.collection;

import com.json.C14170v8;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u0001H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u00012\b\u0010\f\u001a\u0004\u0018\u00018\u0001H\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"androidx/collection/LruCacheKt$lruCache$4", "Landroidx/collection/LruCache;", C14170v8.h.f104159W, "value", "", "sizeOf", "(Ljava/lang/Object;Ljava/lang/Object;)I", "create", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "evicted", "oldValue", "newValue", "", "entryRemoved", "(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 176)
@SourceDebugExtension
public final class LruCacheKt$lruCache$4 extends LruCache<Object, Object> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Function2 f4025a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function1 f4026b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Function4 f4027c;

    @Override // androidx.collection.LruCache
    protected Object create(Object key) {
        Intrinsics.m151744j(key, "key");
        return this.f4026b.invoke(key);
    }

    @Override // androidx.collection.LruCache
    protected void entryRemoved(boolean evicted, Object key, Object oldValue, Object newValue) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(oldValue, "oldValue");
        this.f4027c.mo2346z(Boolean.valueOf(evicted), key, oldValue, newValue);
    }

    @Override // androidx.collection.LruCache
    protected int sizeOf(Object key, Object value) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(value, "value");
        return ((Number) this.f4025a.invoke(key, value)).intValue();
    }
}
