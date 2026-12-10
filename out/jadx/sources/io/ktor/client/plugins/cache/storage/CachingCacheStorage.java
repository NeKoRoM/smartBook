package io.ktor.client.plugins.cache.storage;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.http.Url;
import io.ktor.util.collections.ConcurrentMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tH\u0096@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0011R&\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000e0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, m150671d2 = {"Lio/ktor/client/plugins/cache/storage/CachingCacheStorage;", "Lio/ktor/client/plugins/cache/storage/CacheStorage;", "Lio/ktor/http/Url;", "url", "Lio/ktor/client/plugins/cache/storage/CachedResponseData;", "data", "", "a", "(Lio/ktor/http/Url;Lio/ktor/client/plugins/cache/storage/CachedResponseData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "varyKeys", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/http/Url;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "c", "(Lio/ktor/http/Url;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/client/plugins/cache/storage/CacheStorage;", "delegate", "Lio/ktor/util/collections/ConcurrentMap;", "Lio/ktor/util/collections/ConcurrentMap;", "store", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CachingCacheStorage implements CacheStorage {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CacheStorage delegate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ConcurrentMap store;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    /* JADX INFO: renamed from: a */
    public Object mo146537a(Url url, CachedResponseData cachedResponseData, Continuation continuation) {
        CachingCacheStorage$store$1 cachingCacheStorage$store$1;
        CachingCacheStorage cachingCacheStorage;
        Url url2;
        Map map;
        if (continuation instanceof CachingCacheStorage$store$1) {
            cachingCacheStorage$store$1 = (CachingCacheStorage$store$1) continuation;
            int i3 = cachingCacheStorage$store$1.f167111p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cachingCacheStorage$store$1.f167111p = i3 - Integer.MIN_VALUE;
            } else {
                cachingCacheStorage$store$1 = new CachingCacheStorage$store$1(this, continuation);
            }
        } else {
            cachingCacheStorage$store$1 = new CachingCacheStorage$store$1(this, continuation);
        }
        Object obj = cachingCacheStorage$store$1.f167109n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = cachingCacheStorage$store$1.f167111p;
        if (i4 != 0) {
            if (i4 == 1) {
                url = (Url) cachingCacheStorage$store$1.f167108m;
                cachingCacheStorage = (CachingCacheStorage) cachingCacheStorage$store$1.f167107l;
                ResultKt.m150695b(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map = (Map) cachingCacheStorage$store$1.f167108m;
                url2 = (Url) cachingCacheStorage$store$1.f167107l;
                ResultKt.m150695b(obj);
            }
            map.put(url2, obj);
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        CacheStorage cacheStorage = this.delegate;
        cachingCacheStorage$store$1.f167107l = this;
        cachingCacheStorage$store$1.f167108m = url;
        cachingCacheStorage$store$1.f167111p = 1;
        if (cacheStorage.mo146537a(url, cachedResponseData, cachingCacheStorage$store$1) == objF) {
            return objF;
        }
        cachingCacheStorage = this;
        ConcurrentMap concurrentMap = cachingCacheStorage.store;
        CacheStorage cacheStorage2 = cachingCacheStorage.delegate;
        cachingCacheStorage$store$1.f167107l = url;
        cachingCacheStorage$store$1.f167108m = concurrentMap;
        cachingCacheStorage$store$1.f167111p = 2;
        Object objMo146539c = cacheStorage2.mo146539c(url, cachingCacheStorage$store$1);
        if (objMo146539c == objF) {
            return objF;
        }
        url2 = url;
        map = concurrentMap;
        obj = objMo146539c;
        map.put(url2, obj);
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[LOOP:0: B:23:0x0079->B:32:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    /* JADX INFO: renamed from: b */
    public Object mo146538b(Url url, Map map, Continuation continuation) {
        CachingCacheStorage$find$1 cachingCacheStorage$find$1;
        CachingCacheStorage cachingCacheStorage;
        Url url2;
        Map map2;
        if (continuation instanceof CachingCacheStorage$find$1) {
            cachingCacheStorage$find$1 = (CachingCacheStorage$find$1) continuation;
            int i3 = cachingCacheStorage$find$1.f167100r;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cachingCacheStorage$find$1.f167100r = i3 - Integer.MIN_VALUE;
            } else {
                cachingCacheStorage$find$1 = new CachingCacheStorage$find$1(this, continuation);
            }
        } else {
            cachingCacheStorage$find$1 = new CachingCacheStorage$find$1(this, continuation);
        }
        Object obj = cachingCacheStorage$find$1.f167098p;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = cachingCacheStorage$find$1.f167100r;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            if (this.store.containsKey(url)) {
                cachingCacheStorage = this;
            } else {
                ConcurrentMap concurrentMap = this.store;
                CacheStorage cacheStorage = this.delegate;
                cachingCacheStorage$find$1.f167094l = this;
                cachingCacheStorage$find$1.f167095m = url;
                cachingCacheStorage$find$1.f167096n = map;
                cachingCacheStorage$find$1.f167097o = concurrentMap;
                cachingCacheStorage$find$1.f167100r = 1;
                Object objMo146539c = cacheStorage.mo146539c(url, cachingCacheStorage$find$1);
                if (objMo146539c == objF) {
                    return objF;
                }
                url2 = url;
                map2 = concurrentMap;
                obj = objMo146539c;
                cachingCacheStorage = this;
            }
            for (Object obj2 : (Set) MapsKt.m151207l(cachingCacheStorage.store, url)) {
                if (Intrinsics.m151739e(((CachedResponseData) obj2).getVaryKeys(), map)) {
                    return obj2;
                }
            }
            return null;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        map2 = (Map) cachingCacheStorage$find$1.f167097o;
        map = (Map) cachingCacheStorage$find$1.f167096n;
        url2 = (Url) cachingCacheStorage$find$1.f167095m;
        cachingCacheStorage = (CachingCacheStorage) cachingCacheStorage$find$1.f167094l;
        ResultKt.m150695b(obj);
        map2.put(url2, obj);
        url = url2;
        while (r5.hasNext()) {
            if (Intrinsics.m151739e(((CachedResponseData) obj2).getVaryKeys(), map)) {
                return obj2;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    /* JADX INFO: renamed from: c */
    public Object mo146539c(Url url, Continuation continuation) {
        CachingCacheStorage$findAll$1 cachingCacheStorage$findAll$1;
        CachingCacheStorage cachingCacheStorage;
        Url url2;
        Map map;
        if (continuation instanceof CachingCacheStorage$findAll$1) {
            cachingCacheStorage$findAll$1 = (CachingCacheStorage$findAll$1) continuation;
            int i3 = cachingCacheStorage$findAll$1.f167106q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cachingCacheStorage$findAll$1.f167106q = i3 - Integer.MIN_VALUE;
            } else {
                cachingCacheStorage$findAll$1 = new CachingCacheStorage$findAll$1(this, continuation);
            }
        } else {
            cachingCacheStorage$findAll$1 = new CachingCacheStorage$findAll$1(this, continuation);
        }
        Object obj = cachingCacheStorage$findAll$1.f167104o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = cachingCacheStorage$findAll$1.f167106q;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            if (this.store.containsKey(url)) {
                cachingCacheStorage = this;
            } else {
                ConcurrentMap concurrentMap = this.store;
                CacheStorage cacheStorage = this.delegate;
                cachingCacheStorage$findAll$1.f167101l = this;
                cachingCacheStorage$findAll$1.f167102m = url;
                cachingCacheStorage$findAll$1.f167103n = concurrentMap;
                cachingCacheStorage$findAll$1.f167106q = 1;
                Object objMo146539c = cacheStorage.mo146539c(url, cachingCacheStorage$findAll$1);
                if (objMo146539c == objF) {
                    return objF;
                }
                url2 = url;
                map = concurrentMap;
                obj = objMo146539c;
                cachingCacheStorage = this;
            }
            return MapsKt.m151207l(cachingCacheStorage.store, url);
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        map = (Map) cachingCacheStorage$findAll$1.f167103n;
        url2 = (Url) cachingCacheStorage$findAll$1.f167102m;
        cachingCacheStorage = (CachingCacheStorage) cachingCacheStorage$findAll$1.f167101l;
        ResultKt.m150695b(obj);
        map.put(url2, obj);
        url = url2;
        return MapsKt.m151207l(cachingCacheStorage.store, url);
    }
}
