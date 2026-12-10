package com.google.common.util.concurrent;

import androidx.compose.animation.core.AbstractC0565k;
import com.google.common.base.Function;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.errorprone.annotations.DoNotMock;
import java.io.Closeable;
import java.io.IOException;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes7.dex */
@DoNotMock
@ElementTypesAreNonnullByDefault
public final class ClosingFuture<V> {

    /* JADX INFO: renamed from: d */
    private static final Logger f88349d = Logger.getLogger(ClosingFuture.class.getName());

    /* JADX INFO: renamed from: a */
    private final AtomicReference f88350a = new AtomicReference(State.OPEN);

    /* JADX INFO: renamed from: b */
    private final CloseableList f88351b = new CloseableList(null);

    /* JADX INFO: renamed from: c */
    private final FluentFuture f88352c;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ClosingFuture$1 */
    /* JADX INFO: loaded from: classes14.dex */
    class C114271 implements FutureCallback<Closeable> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ClosingFuture f88353a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Executor f88354b;

        @Override // com.google.common.util.concurrent.FutureCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Closeable closeable) {
            this.f88353a.f88351b.f88373b.m82075a(closeable, this.f88354b);
        }

        @Override // com.google.common.util.concurrent.FutureCallback
        public void onFailure(Throwable th) {
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ClosingFuture$10 */
    /* JADX INFO: loaded from: classes11.dex */
    class RunnableC1142810 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ValueAndCloserConsumer f88355b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ClosingFuture f88356c;

        @Override // java.lang.Runnable
        public void run() {
            ClosingFuture.m82036p(this.f88355b, this.f88356c);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ClosingFuture$12 */
    /* JADX INFO: loaded from: classes6.dex */
    static /* synthetic */ class C1143012 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f88358a;

        static {
            int[] iArr = new int[State.values().length];
            f88358a = iArr;
            try {
                iArr[State.SUBSUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f88358a[State.WILL_CREATE_VALUE_AND_CLOSER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f88358a[State.WILL_CLOSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f88358a[State.CLOSING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f88358a[State.CLOSED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f88358a[State.OPEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ClosingFuture$2 */
    /* JADX INFO: loaded from: classes2.dex */
    class CallableC114312 implements Callable<Object> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ClosingCallable f88359b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ClosingFuture f88360c;

        @Override // java.util.concurrent.Callable
        public Object call() {
            return this.f88359b.m82047a(this.f88360c.f88351b.f88373b);
        }

        public String toString() {
            return this.f88359b.toString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ClosingFuture$3 */
    /* JADX INFO: loaded from: classes4.dex */
    class C114323 implements AsyncCallable<Object> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AsyncClosingCallable f88361a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ClosingFuture f88362b;

        @Override // com.google.common.util.concurrent.AsyncCallable
        public ListenableFuture call() {
            CloseableList closeableList = new CloseableList(null);
            try {
                ClosingFuture closingFutureM82042a = this.f88361a.m82042a(closeableList.f88373b);
                closingFutureM82042a.m82030i(this.f88362b.f88351b);
                return closingFutureM82042a.f88352c;
            } finally {
                this.f88362b.f88351b.m82044b(closeableList, MoreExecutors.m82163a());
            }
        }

        public String toString() {
            return this.f88361a.toString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ClosingFuture$4 */
    /* JADX INFO: loaded from: classes11.dex */
    class C114334 implements AsyncFunction<Object, Object> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ClosingFunction f88363a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ClosingFuture f88364b;

        @Override // com.google.common.util.concurrent.AsyncFunction
        public ListenableFuture apply(Object obj) {
            return this.f88364b.f88351b.m82046d(this.f88363a, obj);
        }

        public String toString() {
            return this.f88363a.toString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ClosingFuture$5 */
    /* JADX INFO: loaded from: classes12.dex */
    class C114345 implements AsyncFunction<Object, Object> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AsyncClosingFunction f88365a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ClosingFuture f88366b;

        @Override // com.google.common.util.concurrent.AsyncFunction
        public ListenableFuture apply(Object obj) {
            return this.f88366b.f88351b.m82045c(this.f88365a, obj);
        }

        public String toString() {
            return this.f88365a.toString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ClosingFuture$6 */
    /* JADX INFO: loaded from: classes6.dex */
    class C114356 implements AsyncClosingFunction<Object, Object> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AsyncFunction f88367a;

        @Override // com.google.common.util.concurrent.ClosingFuture.AsyncClosingFunction
        /* JADX INFO: renamed from: a */
        public ClosingFuture mo82039a(DeferredCloser deferredCloser, Object obj) {
            return ClosingFuture.m82035o(this.f88367a.apply(obj));
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ClosingFuture$7 */
    /* JADX INFO: loaded from: classes9.dex */
    class C114367 implements AsyncFunction<Throwable, Object> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ClosingFunction f88368a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ClosingFuture f88369b;

        @Override // com.google.common.util.concurrent.AsyncFunction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ListenableFuture apply(Throwable th) {
            return this.f88369b.f88351b.m82046d(this.f88368a, th);
        }

        public String toString() {
            return this.f88368a.toString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ClosingFuture$8 */
    /* JADX INFO: loaded from: classes13.dex */
    class C114378 implements AsyncFunction<Throwable, Object> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AsyncClosingFunction f88370a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ClosingFuture f88371b;

        @Override // com.google.common.util.concurrent.AsyncFunction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ListenableFuture apply(Throwable th) {
            return this.f88371b.f88351b.m82045c(this.f88370a, th);
        }

        public String toString() {
            return this.f88370a.toString();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface AsyncClosingCallable<V> {
        /* JADX INFO: renamed from: a */
        ClosingFuture m82042a(DeferredCloser deferredCloser);
    }

    /* JADX INFO: loaded from: classes13.dex */
    public interface AsyncClosingFunction<T, U> {
        /* JADX INFO: renamed from: a */
        ClosingFuture mo82039a(DeferredCloser deferredCloser, Object obj);
    }

    private static final class CloseableList extends IdentityHashMap<Closeable, Executor> implements Closeable {

        /* JADX INFO: renamed from: b */
        private final DeferredCloser f88373b;

        /* JADX INFO: renamed from: c */
        private volatile boolean f88374c;

        /* JADX INFO: renamed from: d */
        private volatile CountDownLatch f88375d;

        private CloseableList() {
            this.f88373b = new DeferredCloser(this);
        }

        /* synthetic */ CloseableList(C114271 c114271) {
            this();
        }

        /* JADX INFO: renamed from: b */
        void m82044b(Closeable closeable, Executor executor) {
            Preconditions.m79303q(executor);
            if (closeable == null) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.f88374c) {
                        ClosingFuture.m82033l(closeable, executor);
                    } else {
                        put(closeable, executor);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        FluentFuture m82045c(AsyncClosingFunction asyncClosingFunction, Object obj) {
            CloseableList closeableList = new CloseableList();
            try {
                ClosingFuture closingFutureMo82039a = asyncClosingFunction.mo82039a(closeableList.f88373b, obj);
                closingFutureMo82039a.m82030i(closeableList);
                return closingFutureMo82039a.f88352c;
            } finally {
                m82044b(closeableList, MoreExecutors.m82163a());
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f88374c) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.f88374c) {
                        return;
                    }
                    this.f88374c = true;
                    for (Map.Entry<Closeable, Executor> entry : entrySet()) {
                        ClosingFuture.m82033l(entry.getKey(), entry.getValue());
                    }
                    clear();
                    if (this.f88375d != null) {
                        this.f88375d.countDown();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: d */
        ListenableFuture m82046d(ClosingFunction closingFunction, Object obj) {
            CloseableList closeableList = new CloseableList();
            try {
                return Futures.m82129e(closingFunction.m82048a(closeableList.f88373b, obj));
            } finally {
                m82044b(closeableList, MoreExecutors.m82163a());
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface ClosingCallable<V> {
        /* JADX INFO: renamed from: a */
        Object m82047a(DeferredCloser deferredCloser);
    }

    /* JADX INFO: loaded from: classes8.dex */
    public interface ClosingFunction<T, U> {
        /* JADX INFO: renamed from: a */
        Object m82048a(DeferredCloser deferredCloser, Object obj);
    }

    /* JADX INFO: loaded from: classes13.dex */
    @DoNotMock
    public static class Combiner {

        /* JADX INFO: renamed from: c */
        private static final Function f88376c = new Function<ClosingFuture<?>, FluentFuture<?>>() { // from class: com.google.common.util.concurrent.ClosingFuture.Combiner.3
            @Override // com.google.common.base.Function
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public FluentFuture apply(ClosingFuture closingFuture) {
                return closingFuture.f88352c;
            }
        };

        /* JADX INFO: renamed from: a */
        private final CloseableList f88377a;

        /* JADX INFO: renamed from: b */
        protected final ImmutableList f88378b;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.ClosingFuture$Combiner$1 */
        /* JADX INFO: loaded from: classes11.dex */
        class CallableC114391 implements Callable<Object> {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ CombiningCallable f88379b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ Combiner f88380c;

            @Override // java.util.concurrent.Callable
            public Object call() {
                return new Peeker(this.f88380c.f88378b, null).m82078c(this.f88379b, this.f88380c.f88377a);
            }

            public String toString() {
                return this.f88379b.toString();
            }
        }

        /* JADX INFO: renamed from: com.google.common.util.concurrent.ClosingFuture$Combiner$2 */
        /* JADX INFO: loaded from: classes12.dex */
        class C114402 implements AsyncCallable<Object> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ AsyncCombiningCallable f88381a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Combiner f88382b;

            @Override // com.google.common.util.concurrent.AsyncCallable
            public ListenableFuture call() {
                return new Peeker(this.f88382b.f88378b, null).m82079d(this.f88381a, this.f88382b.f88377a);
            }

            public String toString() {
                return this.f88381a.toString();
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        public interface AsyncCombiningCallable<V> {
            /* JADX INFO: renamed from: a */
            ClosingFuture mo82051a(DeferredCloser deferredCloser, Peeker peeker);
        }

        /* JADX INFO: loaded from: classes8.dex */
        public interface CombiningCallable<V> {
            /* JADX INFO: renamed from: a */
            Object mo82052a(DeferredCloser deferredCloser, Peeker peeker);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class Combiner2<V1, V2> extends Combiner {

        /* JADX INFO: renamed from: d */
        private final ClosingFuture f88383d;

        /* JADX INFO: renamed from: e */
        private final ClosingFuture f88384e;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.ClosingFuture$Combiner2$1 */
        /* JADX INFO: loaded from: classes14.dex */
        class C114421 implements Combiner.CombiningCallable<Object> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ ClosingFunction2 f88385a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Combiner2 f88386b;

            @Override // com.google.common.util.concurrent.ClosingFuture.Combiner.CombiningCallable
            /* JADX INFO: renamed from: a */
            public Object mo82052a(DeferredCloser deferredCloser, Peeker peeker) {
                return this.f88385a.m82056a(deferredCloser, peeker.m82080e(this.f88386b.f88383d), peeker.m82080e(this.f88386b.f88384e));
            }

            public String toString() {
                return this.f88385a.toString();
            }
        }

        /* JADX INFO: renamed from: com.google.common.util.concurrent.ClosingFuture$Combiner2$2 */
        /* JADX INFO: loaded from: classes6.dex */
        class C114432 implements Combiner.AsyncCombiningCallable<Object> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ AsyncClosingFunction2 f88387a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Combiner2 f88388b;

            @Override // com.google.common.util.concurrent.ClosingFuture.Combiner.AsyncCombiningCallable
            /* JADX INFO: renamed from: a */
            public ClosingFuture mo82051a(DeferredCloser deferredCloser, Peeker peeker) {
                return this.f88387a.m82055a(deferredCloser, peeker.m82080e(this.f88388b.f88383d), peeker.m82080e(this.f88388b.f88384e));
            }

            public String toString() {
                return this.f88387a.toString();
            }
        }

        public interface AsyncClosingFunction2<V1, V2, U> {
            /* JADX INFO: renamed from: a */
            ClosingFuture m82055a(DeferredCloser deferredCloser, Object obj, Object obj2);
        }

        /* JADX INFO: loaded from: classes9.dex */
        public interface ClosingFunction2<V1, V2, U> {
            /* JADX INFO: renamed from: a */
            Object m82056a(DeferredCloser deferredCloser, Object obj, Object obj2);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class Combiner3<V1, V2, V3> extends Combiner {

        /* JADX INFO: renamed from: d */
        private final ClosingFuture f88389d;

        /* JADX INFO: renamed from: e */
        private final ClosingFuture f88390e;

        /* JADX INFO: renamed from: f */
        private final ClosingFuture f88391f;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.ClosingFuture$Combiner3$1 */
        /* JADX INFO: loaded from: classes9.dex */
        class C114441 implements Combiner.CombiningCallable<Object> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ ClosingFunction3 f88392a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Combiner3 f88393b;

            @Override // com.google.common.util.concurrent.ClosingFuture.Combiner.CombiningCallable
            /* JADX INFO: renamed from: a */
            public Object mo82052a(DeferredCloser deferredCloser, Peeker peeker) {
                return this.f88392a.m82061a(deferredCloser, peeker.m82080e(this.f88393b.f88389d), peeker.m82080e(this.f88393b.f88390e), peeker.m82080e(this.f88393b.f88391f));
            }

            public String toString() {
                return this.f88392a.toString();
            }
        }

        /* JADX INFO: renamed from: com.google.common.util.concurrent.ClosingFuture$Combiner3$2 */
        /* JADX INFO: loaded from: classes.dex */
        class C114452 implements Combiner.AsyncCombiningCallable<Object> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ AsyncClosingFunction3 f88394a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Combiner3 f88395b;

            @Override // com.google.common.util.concurrent.ClosingFuture.Combiner.AsyncCombiningCallable
            /* JADX INFO: renamed from: a */
            public ClosingFuture mo82051a(DeferredCloser deferredCloser, Peeker peeker) {
                return this.f88394a.m82060a(deferredCloser, peeker.m82080e(this.f88395b.f88389d), peeker.m82080e(this.f88395b.f88390e), peeker.m82080e(this.f88395b.f88391f));
            }

            public String toString() {
                return this.f88394a.toString();
            }
        }

        /* JADX INFO: loaded from: classes10.dex */
        public interface AsyncClosingFunction3<V1, V2, V3, U> {
            /* JADX INFO: renamed from: a */
            ClosingFuture m82060a(DeferredCloser deferredCloser, Object obj, Object obj2, Object obj3);
        }

        /* JADX INFO: loaded from: classes2.dex */
        public interface ClosingFunction3<V1, V2, V3, U> {
            /* JADX INFO: renamed from: a */
            Object m82061a(DeferredCloser deferredCloser, Object obj, Object obj2, Object obj3);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Combiner4<V1, V2, V3, V4> extends Combiner {

        /* JADX INFO: renamed from: d */
        private final ClosingFuture f88396d;

        /* JADX INFO: renamed from: e */
        private final ClosingFuture f88397e;

        /* JADX INFO: renamed from: f */
        private final ClosingFuture f88398f;

        /* JADX INFO: renamed from: g */
        private final ClosingFuture f88399g;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.ClosingFuture$Combiner4$1 */
        /* JADX INFO: loaded from: classes10.dex */
        class C114461 implements Combiner.CombiningCallable<Object> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ ClosingFunction4 f88400a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Combiner4 f88401b;

            @Override // com.google.common.util.concurrent.ClosingFuture.Combiner.CombiningCallable
            /* JADX INFO: renamed from: a */
            public Object mo82052a(DeferredCloser deferredCloser, Peeker peeker) {
                return this.f88400a.m82067a(deferredCloser, peeker.m82080e(this.f88401b.f88396d), peeker.m82080e(this.f88401b.f88397e), peeker.m82080e(this.f88401b.f88398f), peeker.m82080e(this.f88401b.f88399g));
            }

            public String toString() {
                return this.f88400a.toString();
            }
        }

        /* JADX INFO: renamed from: com.google.common.util.concurrent.ClosingFuture$Combiner4$2 */
        /* JADX INFO: loaded from: classes11.dex */
        class C114472 implements Combiner.AsyncCombiningCallable<Object> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ AsyncClosingFunction4 f88402a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Combiner4 f88403b;

            @Override // com.google.common.util.concurrent.ClosingFuture.Combiner.AsyncCombiningCallable
            /* JADX INFO: renamed from: a */
            public ClosingFuture mo82051a(DeferredCloser deferredCloser, Peeker peeker) {
                return this.f88402a.m82066a(deferredCloser, peeker.m82080e(this.f88403b.f88396d), peeker.m82080e(this.f88403b.f88397e), peeker.m82080e(this.f88403b.f88398f), peeker.m82080e(this.f88403b.f88399g));
            }

            public String toString() {
                return this.f88402a.toString();
            }
        }

        /* JADX INFO: loaded from: classes12.dex */
        public interface AsyncClosingFunction4<V1, V2, V3, V4, U> {
            /* JADX INFO: renamed from: a */
            ClosingFuture m82066a(DeferredCloser deferredCloser, Object obj, Object obj2, Object obj3, Object obj4);
        }

        /* JADX INFO: loaded from: classes13.dex */
        public interface ClosingFunction4<V1, V2, V3, V4, U> {
            /* JADX INFO: renamed from: a */
            Object m82067a(DeferredCloser deferredCloser, Object obj, Object obj2, Object obj3, Object obj4);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static final class Combiner5<V1, V2, V3, V4, V5> extends Combiner {

        /* JADX INFO: renamed from: d */
        private final ClosingFuture f88404d;

        /* JADX INFO: renamed from: e */
        private final ClosingFuture f88405e;

        /* JADX INFO: renamed from: f */
        private final ClosingFuture f88406f;

        /* JADX INFO: renamed from: g */
        private final ClosingFuture f88407g;

        /* JADX INFO: renamed from: h */
        private final ClosingFuture f88408h;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.ClosingFuture$Combiner5$1 */
        /* JADX INFO: loaded from: classes4.dex */
        class C114481 implements Combiner.CombiningCallable<Object> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ ClosingFunction5 f88409a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Combiner5 f88410b;

            @Override // com.google.common.util.concurrent.ClosingFuture.Combiner.CombiningCallable
            /* JADX INFO: renamed from: a */
            public Object mo82052a(DeferredCloser deferredCloser, Peeker peeker) {
                return this.f88409a.m82074a(deferredCloser, peeker.m82080e(this.f88410b.f88404d), peeker.m82080e(this.f88410b.f88405e), peeker.m82080e(this.f88410b.f88406f), peeker.m82080e(this.f88410b.f88407g), peeker.m82080e(this.f88410b.f88408h));
            }

            public String toString() {
                return this.f88409a.toString();
            }
        }

        /* JADX INFO: renamed from: com.google.common.util.concurrent.ClosingFuture$Combiner5$2 */
        /* JADX INFO: loaded from: classes5.dex */
        class C114492 implements Combiner.AsyncCombiningCallable<Object> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ AsyncClosingFunction5 f88411a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Combiner5 f88412b;

            @Override // com.google.common.util.concurrent.ClosingFuture.Combiner.AsyncCombiningCallable
            /* JADX INFO: renamed from: a */
            public ClosingFuture mo82051a(DeferredCloser deferredCloser, Peeker peeker) {
                return this.f88411a.m82073a(deferredCloser, peeker.m82080e(this.f88412b.f88404d), peeker.m82080e(this.f88412b.f88405e), peeker.m82080e(this.f88412b.f88406f), peeker.m82080e(this.f88412b.f88407g), peeker.m82080e(this.f88412b.f88408h));
            }

            public String toString() {
                return this.f88411a.toString();
            }
        }

        public interface AsyncClosingFunction5<V1, V2, V3, V4, V5, U> {
            /* JADX INFO: renamed from: a */
            ClosingFuture m82073a(DeferredCloser deferredCloser, Object obj, Object obj2, Object obj3, Object obj4, Object obj5);
        }

        /* JADX INFO: loaded from: classes13.dex */
        public interface ClosingFunction5<V1, V2, V3, V4, V5, U> {
            /* JADX INFO: renamed from: a */
            Object m82074a(DeferredCloser deferredCloser, Object obj, Object obj2, Object obj3, Object obj4, Object obj5);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static final class DeferredCloser {

        /* JADX INFO: renamed from: a */
        private final CloseableList f88413a;

        DeferredCloser(CloseableList closeableList) {
            this.f88413a = closeableList;
        }

        /* JADX INFO: renamed from: a */
        public Object m82075a(Object obj, Executor executor) {
            Preconditions.m79303q(executor);
            if (obj != null) {
                this.f88413a.m82044b((Closeable) obj, executor);
            }
            return obj;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static final class Peeker {

        /* JADX INFO: renamed from: a */
        private final ImmutableList f88414a;

        /* JADX INFO: renamed from: b */
        private volatile boolean f88415b;

        private Peeker(ImmutableList immutableList) {
            this.f88414a = (ImmutableList) Preconditions.m79303q(immutableList);
        }

        /* synthetic */ Peeker(ImmutableList immutableList, C114271 c114271) {
            this(immutableList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public Object m82078c(Combiner.CombiningCallable combiningCallable, CloseableList closeableList) {
            this.f88415b = true;
            CloseableList closeableList2 = new CloseableList(null);
            try {
                return combiningCallable.mo82052a(closeableList2.f88373b, this);
            } finally {
                closeableList.m82044b(closeableList2, MoreExecutors.m82163a());
                this.f88415b = false;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public FluentFuture m82079d(Combiner.AsyncCombiningCallable asyncCombiningCallable, CloseableList closeableList) {
            this.f88415b = true;
            CloseableList closeableList2 = new CloseableList(null);
            try {
                ClosingFuture closingFutureMo82051a = asyncCombiningCallable.mo82051a(closeableList2.f88373b, this);
                closingFutureMo82051a.m82030i(closeableList);
                return closingFutureMo82051a.f88352c;
            } finally {
                closeableList.m82044b(closeableList2, MoreExecutors.m82163a());
                this.f88415b = false;
            }
        }

        /* JADX INFO: renamed from: e */
        public final Object m82080e(ClosingFuture closingFuture) {
            Preconditions.m79309w(this.f88415b);
            Preconditions.m79290d(this.f88414a.contains(closingFuture));
            return Futures.m82126b(closingFuture.f88352c);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    enum State {
        OPEN,
        SUBSUMED,
        WILL_CLOSE,
        CLOSING,
        CLOSED,
        WILL_CREATE_VALUE_AND_CLOSER
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class ValueAndCloser<V> {

        /* JADX INFO: renamed from: a */
        private final ClosingFuture f88423a;

        ValueAndCloser(ClosingFuture closingFuture) {
            this.f88423a = (ClosingFuture) Preconditions.m79303q(closingFuture);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public interface ValueAndCloserConsumer<V> {
        /* JADX INFO: renamed from: a */
        void m82082a(ValueAndCloser valueAndCloser);
    }

    private ClosingFuture(ListenableFuture listenableFuture) {
        this.f88352c = FluentFuture.m82116F(listenableFuture);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m82030i(CloseableList closeableList) {
        m82031j(State.OPEN, State.SUBSUMED);
        closeableList.m82044b(this.f88351b, MoreExecutors.m82163a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m82031j(State state, State state2) {
        Preconditions.m79286A(m82034m(state, state2), "Expected state to be %s, but it was %s", state, state2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m82032k() {
        f88349d.log(Level.FINER, "closing {0}", this);
        this.f88351b.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static void m82033l(final Closeable closeable, Executor executor) {
        if (closeable == null) {
            return;
        }
        try {
            executor.execute(new Runnable() { // from class: com.google.common.util.concurrent.ClosingFuture.11
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        closeable.close();
                    } catch (IOException | RuntimeException e3) {
                        ClosingFuture.f88349d.log(Level.WARNING, "thrown by close()", e3);
                    }
                }
            });
        } catch (RejectedExecutionException e3) {
            Logger logger = f88349d;
            Level level = Level.WARNING;
            if (logger.isLoggable(level)) {
                logger.log(level, String.format("while submitting close to %s; will close inline", executor), (Throwable) e3);
            }
            m82033l(closeable, MoreExecutors.m82163a());
        }
    }

    /* JADX INFO: renamed from: m */
    private boolean m82034m(State state, State state2) {
        return AbstractC0565k.m3758a(this.f88350a, state, state2);
    }

    /* JADX INFO: renamed from: o */
    public static ClosingFuture m82035o(ListenableFuture listenableFuture) {
        return new ClosingFuture(listenableFuture);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static void m82036p(ValueAndCloserConsumer valueAndCloserConsumer, ClosingFuture closingFuture) {
        valueAndCloserConsumer.m82082a(new ValueAndCloser(closingFuture));
    }

    protected void finalize() {
        if (((State) this.f88350a.get()).equals(State.OPEN)) {
            f88349d.log(Level.SEVERE, "Uh oh! An open ClosingFuture has leaked and will close: {0}", this);
            m82037n();
        }
    }

    /* JADX INFO: renamed from: n */
    public FluentFuture m82037n() {
        if (!m82034m(State.OPEN, State.WILL_CLOSE)) {
            switch (C1143012.f88358a[((State) this.f88350a.get()).ordinal()]) {
                case 1:
                    throw new IllegalStateException("Cannot call finishToFuture() after deriving another step");
                case 2:
                    throw new IllegalStateException("Cannot call finishToFuture() after calling finishToValueAndCloser()");
                case 3:
                case 4:
                case 5:
                    throw new IllegalStateException("Cannot call finishToFuture() twice");
                case 6:
                    throw new AssertionError();
            }
        }
        f88349d.log(Level.FINER, "will close {0}", this);
        this.f88352c.addListener(new Runnable() { // from class: com.google.common.util.concurrent.ClosingFuture.9
            @Override // java.lang.Runnable
            public void run() {
                ClosingFuture closingFuture = ClosingFuture.this;
                State state = State.WILL_CLOSE;
                State state2 = State.CLOSING;
                closingFuture.m82031j(state, state2);
                ClosingFuture.this.m82032k();
                ClosingFuture.this.m82031j(state2, State.CLOSED);
            }
        }, MoreExecutors.m82163a());
        return this.f88352c;
    }

    public String toString() {
        return MoreObjects.m79259c(this).m79269d("state", this.f88350a.get()).m79270j(this.f88352c).toString();
    }
}
