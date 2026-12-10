package androidx.concurrent.futures;

import androidx.annotation.RestrictTo;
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
public abstract class AbstractResolvableFuture<V> implements ListenableFuture<V> {

    /* JADX INFO: renamed from: f */
    static final boolean f30936f = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: g */
    private static final Logger f30937g = Logger.getLogger(AbstractResolvableFuture.class.getName());

    /* JADX INFO: renamed from: h */
    static final AtomicHelper f30938h;

    /* JADX INFO: renamed from: i */
    private static final Object f30939i;

    /* JADX INFO: renamed from: b */
    volatile Object f30940b;

    /* JADX INFO: renamed from: c */
    volatile Listener f30941c;

    /* JADX INFO: renamed from: d */
    volatile Waiter f30942d;

    /* JADX INFO: loaded from: classes7.dex */
    private static abstract class AtomicHelper {
        private AtomicHelper() {
        }

        /* JADX INFO: renamed from: a */
        abstract boolean mo23928a(AbstractResolvableFuture abstractResolvableFuture, Listener listener, Listener listener2);

        /* JADX INFO: renamed from: b */
        abstract boolean mo23929b(AbstractResolvableFuture abstractResolvableFuture, Object obj, Object obj2);

        /* JADX INFO: renamed from: c */
        abstract boolean mo23930c(AbstractResolvableFuture abstractResolvableFuture, Waiter waiter, Waiter waiter2);

        /* JADX INFO: renamed from: d */
        abstract void mo23931d(Waiter waiter, Waiter waiter2);

        /* JADX INFO: renamed from: e */
        abstract void mo23932e(Waiter waiter, Thread thread);
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class Cancellation {

        /* JADX INFO: renamed from: c */
        static final Cancellation f30943c;

        /* JADX INFO: renamed from: d */
        static final Cancellation f30944d;

        /* JADX INFO: renamed from: a */
        final boolean f30945a;

        /* JADX INFO: renamed from: b */
        final Throwable f30946b;

        static {
            if (AbstractResolvableFuture.f30936f) {
                f30944d = null;
                f30943c = null;
            } else {
                f30944d = new Cancellation(false, null);
                f30943c = new Cancellation(true, null);
            }
        }

        Cancellation(boolean z2, Throwable th) {
            this.f30945a = z2;
            this.f30946b = th;
        }
    }

    private static final class Failure {

        /* JADX INFO: renamed from: b */
        static final Failure f30947b = new Failure(new Throwable("Failure occurred while trying to finish a future.") { // from class: androidx.concurrent.futures.AbstractResolvableFuture.Failure.1
            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        });

        /* JADX INFO: renamed from: a */
        final Throwable f30948a;

        Failure(Throwable th) {
            this.f30948a = (Throwable) AbstractResolvableFuture.m23912d(th);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class Listener {

        /* JADX INFO: renamed from: d */
        static final Listener f30949d = new Listener(null, null);

        /* JADX INFO: renamed from: a */
        final Runnable f30950a;

        /* JADX INFO: renamed from: b */
        final Executor f30951b;

        /* JADX INFO: renamed from: c */
        Listener f30952c;

        Listener(Runnable runnable, Executor executor) {
            this.f30950a = runnable;
            this.f30951b = executor;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class SafeAtomicHelper extends AtomicHelper {

        /* JADX INFO: renamed from: a */
        final AtomicReferenceFieldUpdater f30953a;

        /* JADX INFO: renamed from: b */
        final AtomicReferenceFieldUpdater f30954b;

        /* JADX INFO: renamed from: c */
        final AtomicReferenceFieldUpdater f30955c;

        /* JADX INFO: renamed from: d */
        final AtomicReferenceFieldUpdater f30956d;

        /* JADX INFO: renamed from: e */
        final AtomicReferenceFieldUpdater f30957e;

        SafeAtomicHelper(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f30953a = atomicReferenceFieldUpdater;
            this.f30954b = atomicReferenceFieldUpdater2;
            this.f30955c = atomicReferenceFieldUpdater3;
            this.f30956d = atomicReferenceFieldUpdater4;
            this.f30957e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        /* JADX INFO: renamed from: a */
        boolean mo23928a(AbstractResolvableFuture abstractResolvableFuture, Listener listener, Listener listener2) {
            return AbstractC1864a.m23946a(this.f30956d, abstractResolvableFuture, listener, listener2);
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        /* JADX INFO: renamed from: b */
        boolean mo23929b(AbstractResolvableFuture abstractResolvableFuture, Object obj, Object obj2) {
            return AbstractC1864a.m23946a(this.f30957e, abstractResolvableFuture, obj, obj2);
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        /* JADX INFO: renamed from: c */
        boolean mo23930c(AbstractResolvableFuture abstractResolvableFuture, Waiter waiter, Waiter waiter2) {
            return AbstractC1864a.m23946a(this.f30955c, abstractResolvableFuture, waiter, waiter2);
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        /* JADX INFO: renamed from: d */
        void mo23931d(Waiter waiter, Waiter waiter2) {
            this.f30954b.lazySet(waiter, waiter2);
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        /* JADX INFO: renamed from: e */
        void mo23932e(Waiter waiter, Thread thread) {
            this.f30953a.lazySet(waiter, thread);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static final class SetFuture<V> implements Runnable {

        /* JADX INFO: renamed from: b */
        final AbstractResolvableFuture f30958b;

        /* JADX INFO: renamed from: c */
        final ListenableFuture f30959c;

        @Override // java.lang.Runnable
        public void run() {
            if (this.f30958b.f30940b != this) {
                return;
            }
            if (AbstractResolvableFuture.f30938h.mo23929b(this.f30958b, this, AbstractResolvableFuture.m23917j(this.f30959c))) {
                AbstractResolvableFuture.m23914g(this.f30958b);
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class SynchronizedHelper extends AtomicHelper {
        SynchronizedHelper() {
            super();
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        /* JADX INFO: renamed from: a */
        boolean mo23928a(AbstractResolvableFuture abstractResolvableFuture, Listener listener, Listener listener2) {
            synchronized (abstractResolvableFuture) {
                try {
                    if (abstractResolvableFuture.f30941c != listener) {
                        return false;
                    }
                    abstractResolvableFuture.f30941c = listener2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        /* JADX INFO: renamed from: b */
        boolean mo23929b(AbstractResolvableFuture abstractResolvableFuture, Object obj, Object obj2) {
            synchronized (abstractResolvableFuture) {
                try {
                    if (abstractResolvableFuture.f30940b != obj) {
                        return false;
                    }
                    abstractResolvableFuture.f30940b = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        /* JADX INFO: renamed from: c */
        boolean mo23930c(AbstractResolvableFuture abstractResolvableFuture, Waiter waiter, Waiter waiter2) {
            synchronized (abstractResolvableFuture) {
                try {
                    if (abstractResolvableFuture.f30942d != waiter) {
                        return false;
                    }
                    abstractResolvableFuture.f30942d = waiter2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        /* JADX INFO: renamed from: d */
        void mo23931d(Waiter waiter, Waiter waiter2) {
            waiter.f30962b = waiter2;
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        /* JADX INFO: renamed from: e */
        void mo23932e(Waiter waiter, Thread thread) {
            waiter.f30961a = thread;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class Waiter {

        /* JADX INFO: renamed from: c */
        static final Waiter f30960c = new Waiter(false);

        /* JADX INFO: renamed from: a */
        volatile Thread f30961a;

        /* JADX INFO: renamed from: b */
        volatile Waiter f30962b;

        Waiter() {
            AbstractResolvableFuture.f30938h.mo23932e(this, Thread.currentThread());
        }

        Waiter(boolean z2) {
        }

        /* JADX INFO: renamed from: a */
        void m23933a(Waiter waiter) {
            AbstractResolvableFuture.f30938h.mo23931d(this, waiter);
        }

        /* JADX INFO: renamed from: b */
        void m23934b() {
            Thread thread = this.f30961a;
            if (thread != null) {
                this.f30961a = null;
                LockSupport.unpark(thread);
            }
        }
    }

    static {
        AtomicHelper synchronizedHelper;
        try {
            synchronizedHelper = new SafeAtomicHelper(AtomicReferenceFieldUpdater.newUpdater(Waiter.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(Waiter.class, Waiter.class, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B), AtomicReferenceFieldUpdater.newUpdater(AbstractResolvableFuture.class, Waiter.class, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D), AtomicReferenceFieldUpdater.newUpdater(AbstractResolvableFuture.class, Listener.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractResolvableFuture.class, Object.class, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B));
            th = null;
        } catch (Throwable th) {
            th = th;
            synchronizedHelper = new SynchronizedHelper();
        }
        f30938h = synchronizedHelper;
        if (th != null) {
            f30937g.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f30939i = new Object();
    }

    protected AbstractResolvableFuture() {
    }

    /* JADX INFO: renamed from: a */
    private void m23910a(StringBuilder sb) {
        try {
            Object objM23918k = m23918k(this);
            sb.append("SUCCESS, result=[");
            sb.append(m23921s(objM23918k));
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
    private static CancellationException m23911c(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    /* JADX INFO: renamed from: d */
    static Object m23912d(Object obj) {
        obj.getClass();
        return obj;
    }

    /* JADX INFO: renamed from: e */
    private Listener m23913e(Listener listener) {
        Listener listener2;
        do {
            listener2 = this.f30941c;
        } while (!f30938h.mo23928a(this, listener2, Listener.f30949d));
        Listener listener3 = listener;
        Listener listener4 = listener2;
        while (listener4 != null) {
            Listener listener5 = listener4.f30952c;
            listener4.f30952c = listener3;
            listener3 = listener4;
            listener4 = listener5;
        }
        return listener3;
    }

    /* JADX INFO: renamed from: g */
    static void m23914g(AbstractResolvableFuture abstractResolvableFuture) {
        Listener listener = null;
        while (true) {
            abstractResolvableFuture.m23919n();
            abstractResolvableFuture.mo23922b();
            Listener listenerM23913e = abstractResolvableFuture.m23913e(listener);
            while (listenerM23913e != null) {
                listener = listenerM23913e.f30952c;
                Runnable runnable = listenerM23913e.f30950a;
                if (runnable instanceof SetFuture) {
                    SetFuture setFuture = (SetFuture) runnable;
                    abstractResolvableFuture = setFuture.f30958b;
                    if (abstractResolvableFuture.f30940b == setFuture) {
                        if (f30938h.mo23929b(abstractResolvableFuture, setFuture, m23917j(setFuture.f30959c))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    m23915h(runnable, listenerM23913e.f30951b);
                }
                listenerM23913e = listener;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: h */
    private static void m23915h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e3) {
            f30937g.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e3);
        }
    }

    /* JADX INFO: renamed from: i */
    private Object m23916i(Object obj) throws ExecutionException {
        if (obj instanceof Cancellation) {
            throw m23911c("Task was cancelled.", ((Cancellation) obj).f30946b);
        }
        if (obj instanceof Failure) {
            throw new ExecutionException(((Failure) obj).f30948a);
        }
        if (obj == f30939i) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: j */
    static Object m23917j(ListenableFuture listenableFuture) {
        if (listenableFuture instanceof AbstractResolvableFuture) {
            Object obj = ((AbstractResolvableFuture) listenableFuture).f30940b;
            if (!(obj instanceof Cancellation)) {
                return obj;
            }
            Cancellation cancellation = (Cancellation) obj;
            if (cancellation.f30945a) {
                return cancellation.f30946b != null ? new Cancellation(false, cancellation.f30946b) : Cancellation.f30944d;
            }
            return obj;
        }
        boolean zIsCancelled = listenableFuture.isCancelled();
        if ((!f30936f) && zIsCancelled) {
            return Cancellation.f30944d;
        }
        try {
            Object objM23918k = m23918k(listenableFuture);
            return objM23918k == null ? f30939i : objM23918k;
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

    /* JADX INFO: renamed from: k */
    static Object m23918k(Future future) {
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

    /* JADX INFO: renamed from: n */
    private void m23919n() {
        Waiter waiter;
        do {
            waiter = this.f30942d;
        } while (!f30938h.mo23930c(this, waiter, Waiter.f30960c));
        while (waiter != null) {
            waiter.m23934b();
            waiter = waiter.f30962b;
        }
    }

    /* JADX INFO: renamed from: p */
    private void m23920p(Waiter waiter) {
        waiter.f30961a = null;
        while (true) {
            Waiter waiter2 = this.f30942d;
            if (waiter2 == Waiter.f30960c) {
                return;
            }
            Waiter waiter3 = null;
            while (waiter2 != null) {
                Waiter waiter4 = waiter2.f30962b;
                if (waiter2.f30961a != null) {
                    waiter3 = waiter2;
                } else if (waiter3 != null) {
                    waiter3.f30962b = waiter4;
                    if (waiter3.f30961a == null) {
                    }
                } else if (!f30938h.mo23930c(this, waiter2, waiter4)) {
                }
                waiter2 = waiter4;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: s */
    private String m23921s(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        m23912d(runnable);
        m23912d(executor);
        Listener listener = this.f30941c;
        if (listener != Listener.f30949d) {
            Listener listener2 = new Listener(runnable, executor);
            do {
                listener2.f30952c = listener;
                if (f30938h.mo23928a(this, listener, listener2)) {
                    return;
                } else {
                    listener = this.f30941c;
                }
            } while (listener != Listener.f30949d);
        }
        m23915h(runnable, executor);
    }

    /* JADX INFO: renamed from: b */
    protected void mo23922b() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        Cancellation cancellation;
        Object obj = this.f30940b;
        if (!(obj == null) && !(obj instanceof SetFuture)) {
            return false;
        }
        if (f30936f) {
            cancellation = new Cancellation(z2, new CancellationException("Future.cancel() was called."));
        } else {
            cancellation = z2 ? Cancellation.f30943c : Cancellation.f30944d;
        }
        boolean z3 = false;
        AbstractResolvableFuture<V> abstractResolvableFuture = this;
        while (true) {
            if (f30938h.mo23929b(abstractResolvableFuture, obj, cancellation)) {
                if (z2) {
                    abstractResolvableFuture.m23923l();
                }
                m23914g(abstractResolvableFuture);
                if (!(obj instanceof SetFuture)) {
                    return true;
                }
                ListenableFuture listenableFuture = ((SetFuture) obj).f30959c;
                if (!(listenableFuture instanceof AbstractResolvableFuture)) {
                    listenableFuture.cancel(z2);
                    return true;
                }
                abstractResolvableFuture = (AbstractResolvableFuture) listenableFuture;
                obj = abstractResolvableFuture.f30940b;
                if (!(obj == null) && !(obj instanceof SetFuture)) {
                    return true;
                }
                z3 = true;
            } else {
                obj = abstractResolvableFuture.f30940b;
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
        Object obj2 = this.f30940b;
        if ((obj2 != null) && (!(obj2 instanceof SetFuture))) {
            return m23916i(obj2);
        }
        Waiter waiter = this.f30942d;
        if (waiter != Waiter.f30960c) {
            Waiter waiter2 = new Waiter();
            do {
                waiter2.m23933a(waiter);
                if (f30938h.mo23930c(this, waiter, waiter2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            m23920p(waiter2);
                            throw new InterruptedException();
                        }
                        obj = this.f30940b;
                    } while (!((obj != null) & (!(obj instanceof SetFuture))));
                    return m23916i(obj);
                }
                waiter = this.f30942d;
            } while (waiter != Waiter.f30960c);
        }
        return m23916i(this.f30940b);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j3, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j3);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f30940b;
        if ((obj != null) && (!(obj instanceof SetFuture))) {
            return m23916i(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            Waiter waiter = this.f30942d;
            if (waiter != Waiter.f30960c) {
                Waiter waiter2 = new Waiter();
                while (true) {
                    waiter2.m23933a(waiter);
                    if (f30938h.mo23930c(this, waiter, waiter2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m23920p(waiter2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f30940b;
                            if ((obj2 != null) && (!(obj2 instanceof SetFuture))) {
                                return m23916i(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m23920p(waiter2);
                        break;
                    }
                    waiter = this.f30942d;
                    if (waiter == Waiter.f30960c) {
                    }
                }
            }
            return m23916i(this.f30940b);
        }
        while (nanos > 0) {
            Object obj3 = this.f30940b;
            if ((obj3 != null) && (!(obj3 instanceof SetFuture))) {
                return m23916i(obj3);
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
        return this.f30940b instanceof Cancellation;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f30940b;
        return (!(obj instanceof SetFuture)) & (obj != null);
    }

    /* JADX INFO: renamed from: l */
    protected void m23923l() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    protected String mo23924m() {
        Object obj = this.f30940b;
        if (obj instanceof SetFuture) {
            return "setFuture=[" + m23921s(((SetFuture) obj).f30959c) + C14170v8.i.f104248e;
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: q */
    public boolean mo23925q(Object obj) {
        if (obj == null) {
            obj = f30939i;
        }
        if (!f30938h.mo23929b(this, null, obj)) {
            return false;
        }
        m23914g(this);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: r */
    public boolean mo23926r(Throwable th) {
        if (!f30938h.mo23929b(this, null, new Failure((Throwable) m23912d(th)))) {
            return false;
        }
        m23914g(this);
        return true;
    }

    /* JADX INFO: renamed from: t */
    protected final boolean m23927t() {
        Object obj = this.f30940b;
        return (obj instanceof Cancellation) && ((Cancellation) obj).f30945a;
    }

    public String toString() {
        String strMo23924m;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m23910a(sb);
        } else {
            try {
                strMo23924m = mo23924m();
            } catch (RuntimeException e3) {
                strMo23924m = "Exception thrown from implementation: " + e3.getClass();
            }
            if (strMo23924m != null && !strMo23924m.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strMo23924m);
                sb.append(C14170v8.i.f104248e);
            } else if (isDone()) {
                m23910a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append(C14170v8.i.f104248e);
        return sb.toString();
    }
}
