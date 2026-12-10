package androidx.work.impl.utils.futures;

import androidx.annotation.RestrictTo;
import androidx.concurrent.futures.AbstractC1864a;
import com.google.common.util.concurrent.ListenableFuture;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public abstract class AbstractFuture<V> implements ListenableFuture<V> {

    /* JADX INFO: renamed from: f */
    static final boolean f49404f = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: g */
    private static final Logger f49405g = Logger.getLogger(AbstractFuture.class.getName());

    /* JADX INFO: renamed from: h */
    static final AtomicHelper f49406h;

    /* JADX INFO: renamed from: i */
    private static final Object f49407i;

    /* JADX INFO: renamed from: b */
    volatile Object f49408b;

    /* JADX INFO: renamed from: c */
    volatile Listener f49409c;

    /* JADX INFO: renamed from: d */
    volatile Waiter f49410d;

    /* JADX INFO: loaded from: classes3.dex */
    private static abstract class AtomicHelper {
        private AtomicHelper() {
        }

        /* JADX INFO: renamed from: a */
        abstract boolean mo42531a(AbstractFuture abstractFuture, Listener listener, Listener listener2);

        /* JADX INFO: renamed from: b */
        abstract boolean mo42532b(AbstractFuture abstractFuture, Object obj, Object obj2);

        /* JADX INFO: renamed from: c */
        abstract boolean mo42533c(AbstractFuture abstractFuture, Waiter waiter, Waiter waiter2);

        /* JADX INFO: renamed from: d */
        abstract void mo42534d(Waiter waiter, Waiter waiter2);

        /* JADX INFO: renamed from: e */
        abstract void mo42535e(Waiter waiter, Thread thread);
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class Cancellation {

        /* JADX INFO: renamed from: c */
        static final Cancellation f49411c;

        /* JADX INFO: renamed from: d */
        static final Cancellation f49412d;

        /* JADX INFO: renamed from: a */
        final boolean f49413a;

        /* JADX INFO: renamed from: b */
        final Throwable f49414b;

        static {
            if (AbstractFuture.f49404f) {
                f49412d = null;
                f49411c = null;
            } else {
                f49412d = new Cancellation(false, null);
                f49411c = new Cancellation(true, null);
            }
        }

        Cancellation(boolean z2, Throwable th) {
            this.f49413a = z2;
            this.f49414b = th;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class Failure {

        /* JADX INFO: renamed from: b */
        static final Failure f49415b = new Failure(new Throwable("Failure occurred while trying to finish a future.") { // from class: androidx.work.impl.utils.futures.AbstractFuture.Failure.1
            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        });

        /* JADX INFO: renamed from: a */
        final Throwable f49416a;

        Failure(Throwable th) {
            this.f49416a = (Throwable) AbstractFuture.m42515d(th);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class Listener {

        /* JADX INFO: renamed from: d */
        static final Listener f49417d = new Listener(null, null);

        /* JADX INFO: renamed from: a */
        final Runnable f49418a;

        /* JADX INFO: renamed from: b */
        final Executor f49419b;

        /* JADX INFO: renamed from: c */
        Listener f49420c;

        Listener(Runnable runnable, Executor executor) {
            this.f49418a = runnable;
            this.f49419b = executor;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class SafeAtomicHelper extends AtomicHelper {

        /* JADX INFO: renamed from: a */
        final AtomicReferenceFieldUpdater f49421a;

        /* JADX INFO: renamed from: b */
        final AtomicReferenceFieldUpdater f49422b;

        /* JADX INFO: renamed from: c */
        final AtomicReferenceFieldUpdater f49423c;

        /* JADX INFO: renamed from: d */
        final AtomicReferenceFieldUpdater f49424d;

        /* JADX INFO: renamed from: e */
        final AtomicReferenceFieldUpdater f49425e;

        SafeAtomicHelper(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f49421a = atomicReferenceFieldUpdater;
            this.f49422b = atomicReferenceFieldUpdater2;
            this.f49423c = atomicReferenceFieldUpdater3;
            this.f49424d = atomicReferenceFieldUpdater4;
            this.f49425e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: a */
        boolean mo42531a(AbstractFuture abstractFuture, Listener listener, Listener listener2) {
            return AbstractC1864a.m23946a(this.f49424d, abstractFuture, listener, listener2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: b */
        boolean mo42532b(AbstractFuture abstractFuture, Object obj, Object obj2) {
            return AbstractC1864a.m23946a(this.f49425e, abstractFuture, obj, obj2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: c */
        boolean mo42533c(AbstractFuture abstractFuture, Waiter waiter, Waiter waiter2) {
            return AbstractC1864a.m23946a(this.f49423c, abstractFuture, waiter, waiter2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: d */
        void mo42534d(Waiter waiter, Waiter waiter2) {
            this.f49422b.lazySet(waiter, waiter2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: e */
        void mo42535e(Waiter waiter, Thread thread) {
            this.f49421a.lazySet(waiter, thread);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class SetFuture<V> implements Runnable {

        /* JADX INFO: renamed from: b */
        final AbstractFuture f49426b;

        /* JADX INFO: renamed from: c */
        final ListenableFuture f49427c;

        SetFuture(AbstractFuture abstractFuture, ListenableFuture listenableFuture) {
            this.f49426b = abstractFuture;
            this.f49427c = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f49426b.f49408b != this) {
                return;
            }
            if (AbstractFuture.f49406h.mo42532b(this.f49426b, this, AbstractFuture.m42520i(this.f49427c))) {
                AbstractFuture.m42517f(this.f49426b);
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class SynchronizedHelper extends AtomicHelper {
        SynchronizedHelper() {
            super();
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: a */
        boolean mo42531a(AbstractFuture abstractFuture, Listener listener, Listener listener2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f49409c != listener) {
                        return false;
                    }
                    abstractFuture.f49409c = listener2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: b */
        boolean mo42532b(AbstractFuture abstractFuture, Object obj, Object obj2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f49408b != obj) {
                        return false;
                    }
                    abstractFuture.f49408b = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: c */
        boolean mo42533c(AbstractFuture abstractFuture, Waiter waiter, Waiter waiter2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f49410d != waiter) {
                        return false;
                    }
                    abstractFuture.f49410d = waiter2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: d */
        void mo42534d(Waiter waiter, Waiter waiter2) {
            waiter.f49430b = waiter2;
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: e */
        void mo42535e(Waiter waiter, Thread thread) {
            waiter.f49429a = thread;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static final class Waiter {

        /* JADX INFO: renamed from: c */
        static final Waiter f49428c = new Waiter(false);

        /* JADX INFO: renamed from: a */
        volatile Thread f49429a;

        /* JADX INFO: renamed from: b */
        volatile Waiter f49430b;

        Waiter() {
            AbstractFuture.f49406h.mo42535e(this, Thread.currentThread());
        }

        Waiter(boolean z2) {
        }

        /* JADX INFO: renamed from: a */
        void m42536a(Waiter waiter) {
            AbstractFuture.f49406h.mo42534d(this, waiter);
        }

        /* JADX INFO: renamed from: b */
        void m42537b() {
            Thread thread = this.f49429a;
            if (thread != null) {
                this.f49429a = null;
                LockSupport.unpark(thread);
            }
        }
    }

    static {
        AtomicHelper synchronizedHelper;
        try {
            synchronizedHelper = new SafeAtomicHelper(AtomicReferenceFieldUpdater.newUpdater(Waiter.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(Waiter.class, Waiter.class, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Waiter.class, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Listener.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Object.class, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B));
            th = null;
        } catch (Throwable th) {
            th = th;
            synchronizedHelper = new SynchronizedHelper();
        }
        f49406h = synchronizedHelper;
        if (th != null) {
            f49405g.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f49407i = new Object();
    }

    protected AbstractFuture() {
    }

    /* JADX INFO: renamed from: a */
    private void m42513a(StringBuilder sb) {
        try {
            Object objM42521j = m42521j(this);
            sb.append("SUCCESS, result=[");
            sb.append(m42524r(objM42521j));
            sb.append(C14170v8.i.f104248e);
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e3) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e3.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e4) {
            sb.append("FAILURE, cause=[");
            sb.append(e4.getCause());
            sb.append(C14170v8.i.f104248e);
        }
    }

    /* JADX INFO: renamed from: c */
    private static CancellationException m42514c(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    /* JADX INFO: renamed from: d */
    static Object m42515d(Object obj) {
        obj.getClass();
        return obj;
    }

    /* JADX INFO: renamed from: e */
    private Listener m42516e(Listener listener) {
        Listener listener2;
        do {
            listener2 = this.f49409c;
        } while (!f49406h.mo42531a(this, listener2, Listener.f49417d));
        Listener listener3 = listener;
        Listener listener4 = listener2;
        while (listener4 != null) {
            Listener listener5 = listener4.f49420c;
            listener4.f49420c = listener3;
            listener3 = listener4;
            listener4 = listener5;
        }
        return listener3;
    }

    /* JADX INFO: renamed from: f */
    static void m42517f(AbstractFuture abstractFuture) {
        Listener listener = null;
        while (true) {
            abstractFuture.m42522m();
            abstractFuture.m42525b();
            Listener listenerM42516e = abstractFuture.m42516e(listener);
            while (listenerM42516e != null) {
                listener = listenerM42516e.f49420c;
                Runnable runnable = listenerM42516e.f49418a;
                if (runnable instanceof SetFuture) {
                    SetFuture setFuture = (SetFuture) runnable;
                    abstractFuture = setFuture.f49426b;
                    if (abstractFuture.f49408b == setFuture) {
                        if (f49406h.mo42532b(abstractFuture, setFuture, m42520i(setFuture.f49427c))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    m42518g(runnable, listenerM42516e.f49419b);
                }
                listenerM42516e = listener;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m42518g(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e3) {
            f49405g.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e3);
        }
    }

    /* JADX INFO: renamed from: h */
    private Object m42519h(Object obj) throws ExecutionException {
        if (obj instanceof Cancellation) {
            throw m42514c("Task was cancelled.", ((Cancellation) obj).f49414b);
        }
        if (obj instanceof Failure) {
            throw new ExecutionException(((Failure) obj).f49416a);
        }
        if (obj == f49407i) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: i */
    static Object m42520i(ListenableFuture listenableFuture) {
        if (listenableFuture instanceof AbstractFuture) {
            Object obj = ((AbstractFuture) listenableFuture).f49408b;
            if (!(obj instanceof Cancellation)) {
                return obj;
            }
            Cancellation cancellation = (Cancellation) obj;
            if (cancellation.f49413a) {
                return cancellation.f49414b != null ? new Cancellation(false, cancellation.f49414b) : Cancellation.f49412d;
            }
            return obj;
        }
        boolean zIsCancelled = listenableFuture.isCancelled();
        if ((!f49404f) && zIsCancelled) {
            return Cancellation.f49412d;
        }
        try {
            Object objM42521j = m42521j(listenableFuture);
            return objM42521j == null ? f49407i : objM42521j;
        } catch (CancellationException e3) {
            if (zIsCancelled) {
                return new Cancellation(false, e3);
            }
            return new Failure(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + listenableFuture, e3));
        } catch (ExecutionException e4) {
            return new Failure(e4.getCause());
        } catch (Throwable th) {
            return new Failure(th);
        }
    }

    /* JADX INFO: renamed from: j */
    private static Object m42521j(Future future) {
        Object obj;
        boolean z2 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z2 = true;
            } catch (Throwable th) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* JADX INFO: renamed from: m */
    private void m42522m() {
        Waiter waiter;
        do {
            waiter = this.f49410d;
        } while (!f49406h.mo42533c(this, waiter, Waiter.f49428c));
        while (waiter != null) {
            waiter.m42537b();
            waiter = waiter.f49430b;
        }
    }

    /* JADX INFO: renamed from: n */
    private void m42523n(Waiter waiter) {
        waiter.f49429a = null;
        while (true) {
            Waiter waiter2 = this.f49410d;
            if (waiter2 == Waiter.f49428c) {
                return;
            }
            Waiter waiter3 = null;
            while (waiter2 != null) {
                Waiter waiter4 = waiter2.f49430b;
                if (waiter2.f49429a != null) {
                    waiter3 = waiter2;
                } else if (waiter3 != null) {
                    waiter3.f49430b = waiter4;
                    if (waiter3.f49429a == null) {
                    }
                } else if (!f49406h.mo42533c(this, waiter2, waiter4)) {
                }
                waiter2 = waiter4;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: r */
    private String m42524r(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        m42515d(runnable);
        m42515d(executor);
        Listener listener = this.f49409c;
        if (listener != Listener.f49417d) {
            Listener listener2 = new Listener(runnable, executor);
            do {
                listener2.f49420c = listener;
                if (f49406h.mo42531a(this, listener, listener2)) {
                    return;
                } else {
                    listener = this.f49409c;
                }
            } while (listener != Listener.f49417d);
        }
        m42518g(runnable, executor);
    }

    /* JADX INFO: renamed from: b */
    protected void m42525b() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        Cancellation cancellation;
        Object obj = this.f49408b;
        if (!(obj == null) && !(obj instanceof SetFuture)) {
            return false;
        }
        if (f49404f) {
            cancellation = new Cancellation(z2, new CancellationException("Future.cancel() was called."));
        } else {
            cancellation = z2 ? Cancellation.f49411c : Cancellation.f49412d;
        }
        boolean z3 = false;
        AbstractFuture<V> abstractFuture = this;
        while (true) {
            if (f49406h.mo42532b(abstractFuture, obj, cancellation)) {
                if (z2) {
                    abstractFuture.m42526k();
                }
                m42517f(abstractFuture);
                if (!(obj instanceof SetFuture)) {
                    return true;
                }
                ListenableFuture listenableFuture = ((SetFuture) obj).f49427c;
                if (!(listenableFuture instanceof AbstractFuture)) {
                    listenableFuture.cancel(z2);
                    return true;
                }
                abstractFuture = (AbstractFuture) listenableFuture;
                obj = abstractFuture.f49408b;
                if (!(obj == null) && !(obj instanceof SetFuture)) {
                    return true;
                }
                z3 = true;
            } else {
                obj = abstractFuture.f49408b;
                if (!(obj instanceof SetFuture)) {
                    return z3;
                }
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f49408b;
        if ((obj2 != null) && (!(obj2 instanceof SetFuture))) {
            return m42519h(obj2);
        }
        Waiter waiter = this.f49410d;
        if (waiter != Waiter.f49428c) {
            Waiter waiter2 = new Waiter();
            do {
                waiter2.m42536a(waiter);
                if (f49406h.mo42533c(this, waiter, waiter2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            m42523n(waiter2);
                            throw new InterruptedException();
                        }
                        obj = this.f49408b;
                    } while (!((obj != null) & (!(obj instanceof SetFuture))));
                    return m42519h(obj);
                }
                waiter = this.f49410d;
            } while (waiter != Waiter.f49428c);
        }
        return m42519h(this.f49408b);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j3, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j3);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f49408b;
        if ((obj != null) && (!(obj instanceof SetFuture))) {
            return m42519h(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            Waiter waiter = this.f49410d;
            if (waiter != Waiter.f49428c) {
                Waiter waiter2 = new Waiter();
                while (true) {
                    waiter2.m42536a(waiter);
                    if (f49406h.mo42533c(this, waiter, waiter2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m42523n(waiter2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f49408b;
                            if ((obj2 != null) && (!(obj2 instanceof SetFuture))) {
                                return m42519h(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m42523n(waiter2);
                        break;
                    }
                    waiter = this.f49410d;
                    if (waiter == Waiter.f49428c) {
                    }
                }
            }
            return m42519h(this.f49408b);
        }
        while (nanos > 0) {
            Object obj3 = this.f49408b;
            if ((obj3 != null) && (!(obj3 instanceof SetFuture))) {
                return m42519h(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + j3 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j4 = -nanos;
            long jConvert = timeUnit.convert(j4, TimeUnit.NANOSECONDS);
            long nanos2 = j4 - timeUnit.toNanos(jConvert);
            boolean z2 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z2) {
                    str3 = str3 + StringUtils.COMMA;
                }
                str2 = str3 + " ";
            }
            if (z2) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f49408b instanceof Cancellation;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f49408b;
        return (!(obj instanceof SetFuture)) & (obj != null);
    }

    /* JADX INFO: renamed from: k */
    protected void m42526k() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    protected String m42527l() {
        Object obj = this.f49408b;
        if (obj instanceof SetFuture) {
            return "setFuture=[" + m42524r(((SetFuture) obj).f49427c) + C14170v8.i.f104248e;
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX INFO: renamed from: o */
    protected boolean mo42528o(Object obj) {
        if (obj == null) {
            obj = f49407i;
        }
        if (!f49406h.mo42532b(this, null, obj)) {
            return false;
        }
        m42517f(this);
        return true;
    }

    /* JADX INFO: renamed from: p */
    protected boolean mo42529p(Throwable th) {
        if (!f49406h.mo42532b(this, null, new Failure((Throwable) m42515d(th)))) {
            return false;
        }
        m42517f(this);
        return true;
    }

    /* JADX INFO: renamed from: q */
    protected boolean mo42530q(ListenableFuture listenableFuture) {
        Failure failure;
        m42515d(listenableFuture);
        Object obj = this.f49408b;
        if (obj == null) {
            if (listenableFuture.isDone()) {
                if (!f49406h.mo42532b(this, null, m42520i(listenableFuture))) {
                    return false;
                }
                m42517f(this);
                return true;
            }
            SetFuture setFuture = new SetFuture(this, listenableFuture);
            if (f49406h.mo42532b(this, null, setFuture)) {
                try {
                    listenableFuture.addListener(setFuture, DirectExecutor.INSTANCE);
                } catch (Throwable th) {
                    try {
                        failure = new Failure(th);
                    } catch (Throwable unused) {
                        failure = Failure.f49415b;
                    }
                    f49406h.mo42532b(this, setFuture, failure);
                }
                return true;
            }
            obj = this.f49408b;
        }
        if (obj instanceof Cancellation) {
            listenableFuture.cancel(((Cancellation) obj).f49413a);
        }
        return false;
    }

    public String toString() {
        String strM42527l;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m42513a(sb);
        } else {
            try {
                strM42527l = m42527l();
            } catch (RuntimeException e3) {
                strM42527l = "Exception thrown from implementation: " + e3.getClass();
            }
            if (strM42527l != null && !strM42527l.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strM42527l);
                sb.append(C14170v8.i.f104248e);
            } else if (isDone()) {
                m42513a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append(C14170v8.i.f104248e);
        return sb.toString();
    }
}
