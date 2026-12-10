package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import java.io.Serializable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes13.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public abstract class CacheLoader<K, V> {

    /* JADX INFO: renamed from: com.google.common.cache.CacheLoader$1 */
    /* JADX INFO: loaded from: classes2.dex */
    class C110401 extends CacheLoader<Object, Object> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ CacheLoader f86190b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Executor f86191c;

        @Override // com.google.common.cache.CacheLoader
        /* JADX INFO: renamed from: a */
        public Object mo79427a(Object obj) {
            return this.f86190b.mo79427a(obj);
        }

        @Override // com.google.common.cache.CacheLoader
        /* JADX INFO: renamed from: b */
        public ListenableFuture mo79428b(final Object obj, final Object obj2) {
            ListenableFutureTask listenableFutureTaskM82150a = ListenableFutureTask.m82150a(new Callable<Object>() { // from class: com.google.common.cache.CacheLoader.1.1
                @Override // java.util.concurrent.Callable
                public Object call() {
                    return C110401.this.f86190b.mo79428b(obj, obj2).get();
                }
            });
            this.f86191c.execute(listenableFutureTaskM82150a);
            return listenableFutureTaskM82150a;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class FunctionToCacheLoader<K, V> extends CacheLoader<K, V> implements Serializable {

        /* JADX INFO: renamed from: b */
        private final Function f86195b;

        @Override // com.google.common.cache.CacheLoader
        /* JADX INFO: renamed from: a */
        public Object mo79427a(Object obj) {
            return this.f86195b.apply(Preconditions.m79303q(obj));
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static final class InvalidCacheLoadException extends RuntimeException {
        public InvalidCacheLoadException(String str) {
            super(str);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class SupplierToCacheLoader<V> extends CacheLoader<Object, V> implements Serializable {

        /* JADX INFO: renamed from: b */
        private final Supplier f86196b;

        @Override // com.google.common.cache.CacheLoader
        /* JADX INFO: renamed from: a */
        public Object mo79427a(Object obj) {
            Preconditions.m79303q(obj);
            return this.f86196b.get();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class UnsupportedLoadingOperationException extends UnsupportedOperationException {
        UnsupportedLoadingOperationException() {
        }
    }

    protected CacheLoader() {
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo79427a(Object obj);

    /* JADX INFO: renamed from: b */
    public ListenableFuture mo79428b(Object obj, Object obj2) {
        Preconditions.m79303q(obj);
        Preconditions.m79303q(obj2);
        return Futures.m82129e(mo79427a(obj));
    }
}
