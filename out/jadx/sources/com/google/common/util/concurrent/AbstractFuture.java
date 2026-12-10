package com.google.common.util.concurrent;

import androidx.concurrent.futures.AbstractC1864a;
import com.google.android.gms.internal.ads.AbstractC10347w;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.base.Throwables;
import com.google.common.util.concurrent.internal.InternalFutureFailureAccess;
import com.google.common.util.concurrent.internal.InternalFutures;
import com.google.j2objc.annotations.ReflectionSupport;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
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
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
@ReflectionSupport
public abstract class AbstractFuture<V> extends InternalFutureFailureAccess implements ListenableFuture<V> {

    /* JADX INFO: renamed from: f */
    static final boolean f88240f;

    /* JADX INFO: renamed from: g */
    private static final Logger f88241g;

    /* JADX INFO: renamed from: h */
    private static final AtomicHelper f88242h;

    /* JADX INFO: renamed from: i */
    private static final Object f88243i;

    /* JADX INFO: renamed from: b */
    private volatile Object f88244b;

    /* JADX INFO: renamed from: c */
    private volatile Listener f88245c;

    /* JADX INFO: renamed from: d */
    private volatile Waiter f88246d;

    /* JADX INFO: loaded from: classes4.dex */
    private static abstract class AtomicHelper {
        private AtomicHelper() {
        }

        /* JADX INFO: renamed from: a */
        abstract boolean mo81945a(AbstractFuture abstractFuture, Listener listener, Listener listener2);

        /* JADX INFO: renamed from: b */
        abstract boolean mo81946b(AbstractFuture abstractFuture, Object obj, Object obj2);

        /* JADX INFO: renamed from: c */
        abstract boolean mo81947c(AbstractFuture abstractFuture, Waiter waiter, Waiter waiter2);

        /* JADX INFO: renamed from: d */
        abstract Listener mo81948d(AbstractFuture abstractFuture, Listener listener);

        /* JADX INFO: renamed from: e */
        abstract Waiter mo81949e(AbstractFuture abstractFuture, Waiter waiter);

        /* JADX INFO: renamed from: f */
        abstract void mo81950f(Waiter waiter, Waiter waiter2);

        /* JADX INFO: renamed from: g */
        abstract void mo81951g(Waiter waiter, Thread thread);
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class Cancellation {

        /* JADX INFO: renamed from: c */
        static final Cancellation f88247c;

        /* JADX INFO: renamed from: d */
        static final Cancellation f88248d;

        /* JADX INFO: renamed from: a */
        final boolean f88249a;

        /* JADX INFO: renamed from: b */
        final Throwable f88250b;

        static {
            if (AbstractFuture.f88240f) {
                f88248d = null;
                f88247c = null;
            } else {
                f88248d = new Cancellation(false, null);
                f88247c = new Cancellation(true, null);
            }
        }

        Cancellation(boolean z2, Throwable th) {
            this.f88249a = z2;
            this.f88250b = th;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static final class Failure {

        /* JADX INFO: renamed from: b */
        static final Failure f88251b = new Failure(new Throwable("Failure occurred while trying to finish a future.") { // from class: com.google.common.util.concurrent.AbstractFuture.Failure.1
            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        });

        /* JADX INFO: renamed from: a */
        final Throwable f88252a;

        Failure(Throwable th) {
            this.f88252a = (Throwable) Preconditions.m79303q(th);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class Listener {

        /* JADX INFO: renamed from: d */
        static final Listener f88253d = new Listener();

        /* JADX INFO: renamed from: a */
        final Runnable f88254a;

        /* JADX INFO: renamed from: b */
        final Executor f88255b;

        /* JADX INFO: renamed from: c */
        Listener f88256c;

        Listener() {
            this.f88254a = null;
            this.f88255b = null;
        }

        Listener(Runnable runnable, Executor executor) {
            this.f88254a = runnable;
            this.f88255b = executor;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class SafeAtomicHelper extends AtomicHelper {

        /* JADX INFO: renamed from: a */
        final AtomicReferenceFieldUpdater f88257a;

        /* JADX INFO: renamed from: b */
        final AtomicReferenceFieldUpdater f88258b;

        /* JADX INFO: renamed from: c */
        final AtomicReferenceFieldUpdater f88259c;

        /* JADX INFO: renamed from: d */
        final AtomicReferenceFieldUpdater f88260d;

        /* JADX INFO: renamed from: e */
        final AtomicReferenceFieldUpdater f88261e;

        SafeAtomicHelper(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f88257a = atomicReferenceFieldUpdater;
            this.f88258b = atomicReferenceFieldUpdater2;
            this.f88259c = atomicReferenceFieldUpdater3;
            this.f88260d = atomicReferenceFieldUpdater4;
            this.f88261e = atomicReferenceFieldUpdater5;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: a */
        boolean mo81945a(AbstractFuture abstractFuture, Listener listener, Listener listener2) {
            return AbstractC1864a.m23946a(this.f88260d, abstractFuture, listener, listener2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: b */
        boolean mo81946b(AbstractFuture abstractFuture, Object obj, Object obj2) {
            return AbstractC1864a.m23946a(this.f88261e, abstractFuture, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: c */
        boolean mo81947c(AbstractFuture abstractFuture, Waiter waiter, Waiter waiter2) {
            return AbstractC1864a.m23946a(this.f88259c, abstractFuture, waiter, waiter2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: d */
        Listener mo81948d(AbstractFuture abstractFuture, Listener listener) {
            return (Listener) this.f88260d.getAndSet(abstractFuture, listener);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: e */
        Waiter mo81949e(AbstractFuture abstractFuture, Waiter waiter) {
            return (Waiter) this.f88259c.getAndSet(abstractFuture, waiter);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: f */
        void mo81950f(Waiter waiter, Waiter waiter2) {
            this.f88258b.lazySet(waiter, waiter2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: g */
        void mo81951g(Waiter waiter, Thread thread) {
            this.f88257a.lazySet(waiter, thread);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class SetFuture<V> implements Runnable {

        /* JADX INFO: renamed from: b */
        final AbstractFuture f88262b;

        /* JADX INFO: renamed from: c */
        final ListenableFuture f88263c;

        SetFuture(AbstractFuture abstractFuture, ListenableFuture listenableFuture) {
            this.f88262b = abstractFuture;
            this.f88263c = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f88262b.f88244b != this) {
                return;
            }
            if (AbstractFuture.f88242h.mo81946b(this.f88262b, this, AbstractFuture.m81935u(this.f88263c))) {
                AbstractFuture.m81932r(this.f88262b);
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class SynchronizedHelper extends AtomicHelper {
        private SynchronizedHelper() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: a */
        boolean mo81945a(AbstractFuture abstractFuture, Listener listener, Listener listener2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f88245c != listener) {
                        return false;
                    }
                    abstractFuture.f88245c = listener2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: b */
        boolean mo81946b(AbstractFuture abstractFuture, Object obj, Object obj2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f88244b != obj) {
                        return false;
                    }
                    abstractFuture.f88244b = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: c */
        boolean mo81947c(AbstractFuture abstractFuture, Waiter waiter, Waiter waiter2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f88246d != waiter) {
                        return false;
                    }
                    abstractFuture.f88246d = waiter2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: d */
        Listener mo81948d(AbstractFuture abstractFuture, Listener listener) {
            Listener listener2;
            synchronized (abstractFuture) {
                try {
                    listener2 = abstractFuture.f88245c;
                    if (listener2 != listener) {
                        abstractFuture.f88245c = listener;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return listener2;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: e */
        Waiter mo81949e(AbstractFuture abstractFuture, Waiter waiter) {
            Waiter waiter2;
            synchronized (abstractFuture) {
                try {
                    waiter2 = abstractFuture.f88246d;
                    if (waiter2 != waiter) {
                        abstractFuture.f88246d = waiter;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return waiter2;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: f */
        void mo81950f(Waiter waiter, Waiter waiter2) {
            waiter.f88272b = waiter2;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: g */
        void mo81951g(Waiter waiter, Thread thread) {
            waiter.f88271a = thread;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    interface Trusted<V> extends ListenableFuture<V> {
    }

    /* JADX INFO: loaded from: classes10.dex */
    static abstract class TrustedFuture<V> extends AbstractFuture<V> implements Trusted<V> {
        TrustedFuture() {
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, com.google.common.util.concurrent.ListenableFuture
        public final void addListener(Runnable runnable, Executor executor) {
            super.addListener(runnable, executor);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean cancel(boolean z2) {
            return super.cancel(z2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final Object get() {
            return super.get();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final Object get(long j3, TimeUnit timeUnit) {
            return super.get(j3, timeUnit);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class UnsafeAtomicHelper extends AtomicHelper {

        /* JADX INFO: renamed from: a */
        static final Unsafe f88264a;

        /* JADX INFO: renamed from: b */
        static final long f88265b;

        /* JADX INFO: renamed from: c */
        static final long f88266c;

        /* JADX INFO: renamed from: d */
        static final long f88267d;

        /* JADX INFO: renamed from: e */
        static final long f88268e;

        /* JADX INFO: renamed from: f */
        static final long f88269f;

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e3) {
                    throw new RuntimeException("Could not initialize intrinsics", e3.getCause());
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction<Unsafe>() { // from class: com.google.common.util.concurrent.AbstractFuture.UnsafeAtomicHelper.1
                    @Override // java.security.PrivilegedExceptionAction
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Unsafe run() throws IllegalAccessException {
                        for (Field field : Unsafe.class.getDeclaredFields()) {
                            field.setAccessible(true);
                            Object obj = field.get(null);
                            if (Unsafe.class.isInstance(obj)) {
                                return (Unsafe) Unsafe.class.cast(obj);
                            }
                        }
                        throw new NoSuchFieldError("the Unsafe");
                    }
                });
            }
            try {
                f88266c = unsafe.objectFieldOffset(AbstractFuture.class.getDeclaredField(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D));
                f88265b = unsafe.objectFieldOffset(AbstractFuture.class.getDeclaredField("c"));
                f88267d = unsafe.objectFieldOffset(AbstractFuture.class.getDeclaredField(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B));
                f88268e = unsafe.objectFieldOffset(Waiter.class.getDeclaredField("a"));
                f88269f = unsafe.objectFieldOffset(Waiter.class.getDeclaredField(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B));
                f88264a = unsafe;
            } catch (Exception e4) {
                Throwables.m79387o(e4);
                throw new RuntimeException(e4);
            }
        }

        private UnsafeAtomicHelper() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: a */
        boolean mo81945a(AbstractFuture abstractFuture, Listener listener, Listener listener2) {
            return AbstractC10347w.m74681a(f88264a, abstractFuture, f88265b, listener, listener2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: b */
        boolean mo81946b(AbstractFuture abstractFuture, Object obj, Object obj2) {
            return AbstractC10347w.m74681a(f88264a, abstractFuture, f88267d, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: c */
        boolean mo81947c(AbstractFuture abstractFuture, Waiter waiter, Waiter waiter2) {
            return AbstractC10347w.m74681a(f88264a, abstractFuture, f88266c, waiter, waiter2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: d */
        Listener mo81948d(AbstractFuture abstractFuture, Listener listener) {
            Listener listener2;
            do {
                listener2 = abstractFuture.f88245c;
                if (listener == listener2) {
                    return listener2;
                }
            } while (!mo81945a(abstractFuture, listener2, listener));
            return listener2;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: e */
        Waiter mo81949e(AbstractFuture abstractFuture, Waiter waiter) {
            Waiter waiter2;
            do {
                waiter2 = abstractFuture.f88246d;
                if (waiter == waiter2) {
                    return waiter2;
                }
            } while (!mo81947c(abstractFuture, waiter2, waiter));
            return waiter2;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: f */
        void mo81950f(Waiter waiter, Waiter waiter2) {
            f88264a.putObject(waiter, f88269f, waiter2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: g */
        void mo81951g(Waiter waiter, Thread thread) {
            f88264a.putObject(waiter, f88268e, thread);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static final class Waiter {

        /* JADX INFO: renamed from: c */
        static final Waiter f88270c = new Waiter(false);

        /* JADX INFO: renamed from: a */
        volatile Thread f88271a;

        /* JADX INFO: renamed from: b */
        volatile Waiter f88272b;

        Waiter() {
            AbstractFuture.f88242h.mo81951g(this, Thread.currentThread());
        }

        Waiter(boolean z2) {
        }

        /* JADX INFO: renamed from: a */
        void m81953a(Waiter waiter) {
            AbstractFuture.f88242h.mo81950f(this, waiter);
        }

        /* JADX INFO: renamed from: b */
        void m81954b() {
            Thread thread = this.f88271a;
            if (thread != null) {
                this.f88271a = null;
                LockSupport.unpark(thread);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.logging.Logger] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.google.common.util.concurrent.AbstractFuture$1] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v5 */
    static {
        boolean z2;
        AtomicHelper synchronizedHelper;
        try {
            z2 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z2 = false;
        }
        f88240f = z2;
        f88241g = Logger.getLogger(AbstractFuture.class.getName());
        ?? r3 = 0;
        r3 = 0;
        try {
            synchronizedHelper = new UnsafeAtomicHelper();
            th = null;
        } catch (Throwable th) {
            th = th;
            try {
                synchronizedHelper = new SafeAtomicHelper(AtomicReferenceFieldUpdater.newUpdater(Waiter.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(Waiter.class, Waiter.class, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Waiter.class, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Listener.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Object.class, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B));
            } catch (Throwable th2) {
                synchronizedHelper = new SynchronizedHelper();
                r3 = th2;
            }
        }
        f88242h = synchronizedHelper;
        if (r3 != 0) {
            ?? r2 = f88241g;
            Level level = Level.SEVERE;
            r2.log(level, "UnsafeAtomicHelper is broken!", th);
            r2.log(level, "SafeAtomicHelper is broken!", r3);
        }
        f88243i = new Object();
    }

    protected AbstractFuture() {
    }

    /* JADX INFO: renamed from: A */
    private void m81916A(Waiter waiter) {
        waiter.f88271a = null;
        while (true) {
            Waiter waiter2 = this.f88246d;
            if (waiter2 == Waiter.f88270c) {
                return;
            }
            Waiter waiter3 = null;
            while (waiter2 != null) {
                Waiter waiter4 = waiter2.f88272b;
                if (waiter2.f88271a != null) {
                    waiter3 = waiter2;
                } else if (waiter3 != null) {
                    waiter3.f88272b = waiter4;
                    if (waiter3.f88271a == null) {
                    }
                } else if (!f88242h.mo81947c(this, waiter2, waiter4)) {
                }
                waiter2 = waiter4;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: k */
    private void m81926k(StringBuilder sb) {
        try {
            Object objM81936v = m81936v(this);
            sb.append("SUCCESS, result=[");
            m81928n(sb, objM81936v);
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

    /* JADX INFO: renamed from: l */
    private void m81927l(StringBuilder sb) {
        String string;
        int length = sb.length();
        sb.append("PENDING");
        Object obj = this.f88244b;
        if (obj instanceof SetFuture) {
            sb.append(", setFuture=[");
            m81929o(sb, ((SetFuture) obj).f88263c);
            sb.append(C14170v8.i.f104248e);
        } else {
            try {
                string = Strings.m79365a(mo81903y());
            } catch (RuntimeException | StackOverflowError e3) {
                String strValueOf = String.valueOf(e3.getClass());
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 38);
                sb2.append("Exception thrown from implementation: ");
                sb2.append(strValueOf);
                string = sb2.toString();
            }
            if (string != null) {
                sb.append(", info=[");
                sb.append(string);
                sb.append(C14170v8.i.f104248e);
            }
        }
        if (isDone()) {
            sb.delete(length, sb.length());
            m81926k(sb);
        }
    }

    /* JADX INFO: renamed from: n */
    private void m81928n(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    /* JADX INFO: renamed from: o */
    private void m81929o(StringBuilder sb, Object obj) {
        try {
            if (obj == this) {
                sb.append("this future");
            } else {
                sb.append(obj);
            }
        } catch (RuntimeException e3) {
            e = e3;
            sb.append("Exception thrown from implementation: ");
            sb.append(e.getClass());
        } catch (StackOverflowError e4) {
            e = e4;
            sb.append("Exception thrown from implementation: ");
            sb.append(e.getClass());
        }
    }

    /* JADX INFO: renamed from: p */
    private static CancellationException m81930p(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    /* JADX INFO: renamed from: q */
    private Listener m81931q(Listener listener) {
        Listener listener2 = listener;
        Listener listenerMo81948d = f88242h.mo81948d(this, Listener.f88253d);
        while (listenerMo81948d != null) {
            Listener listener3 = listenerMo81948d.f88256c;
            listenerMo81948d.f88256c = listener2;
            listener2 = listenerMo81948d;
            listenerMo81948d = listener3;
        }
        return listener2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static void m81932r(AbstractFuture abstractFuture) {
        Listener listener = null;
        while (true) {
            abstractFuture.m81937z();
            abstractFuture.mo81902m();
            Listener listenerM81931q = abstractFuture.m81931q(listener);
            while (listenerM81931q != null) {
                listener = listenerM81931q.f88256c;
                Runnable runnable = listenerM81931q.f88254a;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof SetFuture) {
                    SetFuture setFuture = (SetFuture) runnable2;
                    abstractFuture = setFuture.f88262b;
                    if (abstractFuture.f88244b == setFuture) {
                        if (f88242h.mo81946b(abstractFuture, setFuture, m81935u(setFuture.f88263c))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = listenerM81931q.f88255b;
                    Objects.requireNonNull(executor);
                    m81933s(runnable2, executor);
                }
                listenerM81931q = listener;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: s */
    private static void m81933s(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e3) {
            Logger logger = f88241g;
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 57 + strValueOf2.length());
            sb.append("RuntimeException while executing runnable ");
            sb.append(strValueOf);
            sb.append(" with executor ");
            sb.append(strValueOf2);
            logger.log(level, sb.toString(), (Throwable) e3);
        }
    }

    /* JADX INFO: renamed from: t */
    private Object m81934t(Object obj) throws ExecutionException {
        if (obj instanceof Cancellation) {
            throw m81930p("Task was cancelled.", ((Cancellation) obj).f88250b);
        }
        if (obj instanceof Failure) {
            throw new ExecutionException(((Failure) obj).f88252a);
        }
        return obj == f88243i ? NullnessCasts.m82180b() : obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u */
    public static Object m81935u(ListenableFuture listenableFuture) {
        Throwable thM82238a;
        if (listenableFuture instanceof Trusted) {
            Object cancellation = ((AbstractFuture) listenableFuture).f88244b;
            if (cancellation instanceof Cancellation) {
                Cancellation cancellation2 = (Cancellation) cancellation;
                if (cancellation2.f88249a) {
                    cancellation = cancellation2.f88250b != null ? new Cancellation(false, cancellation2.f88250b) : Cancellation.f88248d;
                }
            }
            Objects.requireNonNull(cancellation);
            return cancellation;
        }
        if ((listenableFuture instanceof InternalFutureFailureAccess) && (thM82238a = InternalFutures.m82238a((InternalFutureFailureAccess) listenableFuture)) != null) {
            return new Failure(thM82238a);
        }
        boolean zIsCancelled = listenableFuture.isCancelled();
        if ((!f88240f) && zIsCancelled) {
            Cancellation cancellation3 = Cancellation.f88248d;
            Objects.requireNonNull(cancellation3);
            return cancellation3;
        }
        try {
            Object objM81936v = m81936v(listenableFuture);
            if (!zIsCancelled) {
                return objM81936v == null ? f88243i : objM81936v;
            }
            String strValueOf = String.valueOf(listenableFuture);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 84);
            sb.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
            sb.append(strValueOf);
            return new Cancellation(false, new IllegalArgumentException(sb.toString()));
        } catch (CancellationException e3) {
            if (zIsCancelled) {
                return new Cancellation(false, e3);
            }
            String strValueOf2 = String.valueOf(listenableFuture);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 77);
            sb2.append("get() threw CancellationException, despite reporting isCancelled() == false: ");
            sb2.append(strValueOf2);
            return new Failure(new IllegalArgumentException(sb2.toString(), e3));
        } catch (ExecutionException e4) {
            if (!zIsCancelled) {
                return new Failure(e4.getCause());
            }
            String strValueOf3 = String.valueOf(listenableFuture);
            StringBuilder sb3 = new StringBuilder(strValueOf3.length() + 84);
            sb3.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
            sb3.append(strValueOf3);
            return new Cancellation(false, new IllegalArgumentException(sb3.toString(), e4));
        } catch (Throwable th) {
            return new Failure(th);
        }
    }

    /* JADX INFO: renamed from: v */
    private static Object m81936v(Future future) {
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

    /* JADX INFO: renamed from: z */
    private void m81937z() {
        for (Waiter waiterMo81949e = f88242h.mo81949e(this, Waiter.f88270c); waiterMo81949e != null; waiterMo81949e = waiterMo81949e.f88272b) {
            waiterMo81949e.m81954b();
        }
    }

    /* JADX INFO: renamed from: B */
    protected boolean mo81938B(Object obj) {
        if (obj == null) {
            obj = f88243i;
        }
        if (!f88242h.mo81946b(this, null, obj)) {
            return false;
        }
        m81932r(this);
        return true;
    }

    /* JADX INFO: renamed from: C */
    protected boolean mo81939C(Throwable th) {
        if (!f88242h.mo81946b(this, null, new Failure((Throwable) Preconditions.m79303q(th)))) {
            return false;
        }
        m81932r(this);
        return true;
    }

    /* JADX INFO: renamed from: D */
    protected boolean mo81940D(ListenableFuture listenableFuture) {
        Failure failure;
        Preconditions.m79303q(listenableFuture);
        Object obj = this.f88244b;
        if (obj == null) {
            if (listenableFuture.isDone()) {
                if (!f88242h.mo81946b(this, null, m81935u(listenableFuture))) {
                    return false;
                }
                m81932r(this);
                return true;
            }
            SetFuture setFuture = new SetFuture(this, listenableFuture);
            if (f88242h.mo81946b(this, null, setFuture)) {
                try {
                    listenableFuture.addListener(setFuture, DirectExecutor.INSTANCE);
                } catch (Throwable th) {
                    try {
                        failure = new Failure(th);
                    } catch (Throwable unused) {
                        failure = Failure.f88251b;
                    }
                    f88242h.mo81946b(this, setFuture, failure);
                }
                return true;
            }
            obj = this.f88244b;
        }
        if (obj instanceof Cancellation) {
            listenableFuture.cancel(((Cancellation) obj).f88249a);
        }
        return false;
    }

    /* JADX INFO: renamed from: E */
    protected final boolean m81941E() {
        Object obj = this.f88244b;
        return (obj instanceof Cancellation) && ((Cancellation) obj).f88249a;
    }

    @Override // com.google.common.util.concurrent.internal.InternalFutureFailureAccess
    /* JADX INFO: renamed from: a */
    protected final Throwable mo81942a() {
        if (!(this instanceof Trusted)) {
            return null;
        }
        Object obj = this.f88244b;
        if (obj instanceof Failure) {
            return ((Failure) obj).f88252a;
        }
        return null;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable runnable, Executor executor) {
        Listener listener;
        Preconditions.m79304r(runnable, "Runnable was null.");
        Preconditions.m79304r(executor, "Executor was null.");
        if (!isDone() && (listener = this.f88245c) != Listener.f88253d) {
            Listener listener2 = new Listener(runnable, executor);
            do {
                listener2.f88256c = listener;
                if (f88242h.mo81945a(this, listener, listener2)) {
                    return;
                } else {
                    listener = this.f88245c;
                }
            } while (listener != Listener.f88253d);
        }
        m81933s(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z2) {
        Cancellation cancellation;
        Object obj = this.f88244b;
        if (!(obj == null) && !(obj instanceof SetFuture)) {
            return false;
        }
        if (f88240f) {
            cancellation = new Cancellation(z2, new CancellationException("Future.cancel() was called."));
        } else {
            cancellation = z2 ? Cancellation.f88247c : Cancellation.f88248d;
            Objects.requireNonNull(cancellation);
        }
        boolean z3 = false;
        AbstractFuture<V> abstractFuture = this;
        while (true) {
            if (f88242h.mo81946b(abstractFuture, obj, cancellation)) {
                if (z2) {
                    abstractFuture.mo81943w();
                }
                m81932r(abstractFuture);
                if (!(obj instanceof SetFuture)) {
                    return true;
                }
                ListenableFuture listenableFuture = ((SetFuture) obj).f88263c;
                if (!(listenableFuture instanceof Trusted)) {
                    listenableFuture.cancel(z2);
                    return true;
                }
                abstractFuture = (AbstractFuture) listenableFuture;
                obj = abstractFuture.f88244b;
                if (!(obj == null) && !(obj instanceof SetFuture)) {
                    return true;
                }
                z3 = true;
            } else {
                obj = abstractFuture.f88244b;
                if (!(obj instanceof SetFuture)) {
                    return z3;
                }
            }
        }
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f88244b;
        if ((obj2 != null) && (!(obj2 instanceof SetFuture))) {
            return m81934t(obj2);
        }
        Waiter waiter = this.f88246d;
        if (waiter != Waiter.f88270c) {
            Waiter waiter2 = new Waiter();
            do {
                waiter2.m81953a(waiter);
                if (f88242h.mo81947c(this, waiter, waiter2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            m81916A(waiter2);
                            throw new InterruptedException();
                        }
                        obj = this.f88244b;
                    } while (!((obj != null) & (!(obj instanceof SetFuture))));
                    return m81934t(obj);
                }
                waiter = this.f88246d;
            } while (waiter != Waiter.f88270c);
        }
        Object obj3 = this.f88244b;
        Objects.requireNonNull(obj3);
        return m81934t(obj3);
    }

    @Override // java.util.concurrent.Future
    public Object get(long j3, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j3);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f88244b;
        if ((obj != null) && (!(obj instanceof SetFuture))) {
            return m81934t(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            Waiter waiter = this.f88246d;
            if (waiter != Waiter.f88270c) {
                Waiter waiter2 = new Waiter();
                while (true) {
                    waiter2.m81953a(waiter);
                    if (f88242h.mo81947c(this, waiter, waiter2)) {
                        do {
                            OverflowAvoidingLockSupport.m82181a(this, nanos);
                            if (Thread.interrupted()) {
                                m81916A(waiter2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f88244b;
                            if ((obj2 != null) && (!(obj2 instanceof SetFuture))) {
                                return m81934t(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m81916A(waiter2);
                        break;
                    }
                    waiter = this.f88246d;
                    if (waiter == Waiter.f88270c) {
                    }
                }
            }
            Object obj3 = this.f88244b;
            Objects.requireNonNull(obj3);
            return m81934t(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.f88244b;
            if ((obj4 != null) && (!(obj4 instanceof SetFuture))) {
                return m81934t(obj4);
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
        String lowerCase2 = timeUnit.toString().toLowerCase(locale);
        StringBuilder sb = new StringBuilder(String.valueOf(lowerCase2).length() + 28);
        sb.append("Waited ");
        sb.append(j3);
        sb.append(" ");
        sb.append(lowerCase2);
        String string3 = sb.toString();
        if (nanos + 1000 < 0) {
            String strConcat = String.valueOf(string3).concat(" (plus ");
            long j4 = -nanos;
            long jConvert = timeUnit.convert(j4, TimeUnit.NANOSECONDS);
            long nanos2 = j4 - timeUnit.toNanos(jConvert);
            boolean z2 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strValueOf = String.valueOf(strConcat);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 21 + String.valueOf(lowerCase).length());
                sb2.append(strValueOf);
                sb2.append(jConvert);
                sb2.append(" ");
                sb2.append(lowerCase);
                String string4 = sb2.toString();
                if (z2) {
                    string4 = String.valueOf(string4).concat(StringUtils.COMMA);
                }
                strConcat = String.valueOf(string4).concat(" ");
            }
            if (z2) {
                String strValueOf2 = String.valueOf(strConcat);
                StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 33);
                sb3.append(strValueOf2);
                sb3.append(nanos2);
                sb3.append(" nanoseconds ");
                strConcat = sb3.toString();
            }
            string3 = String.valueOf(strConcat).concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(String.valueOf(string3).concat(" but future completed as timeout expired"));
        }
        StringBuilder sb4 = new StringBuilder(String.valueOf(string3).length() + 5 + String.valueOf(string).length());
        sb4.append(string3);
        sb4.append(" for ");
        sb4.append(string);
        throw new TimeoutException(sb4.toString());
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f88244b instanceof Cancellation;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.f88244b;
        return (!(obj instanceof SetFuture)) & (obj != null);
    }

    /* JADX INFO: renamed from: m */
    protected void mo81902m() {
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m81926k(sb);
        } else {
            m81927l(sb);
        }
        sb.append(C14170v8.i.f104248e);
        return sb.toString();
    }

    /* JADX INFO: renamed from: w */
    protected void mo81943w() {
    }

    /* JADX INFO: renamed from: x */
    final void m81944x(Future future) {
        if ((future != null) && isCancelled()) {
            future.cancel(m81941E());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: y */
    protected String mo81903y() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        long delay = ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS);
        StringBuilder sb = new StringBuilder(41);
        sb.append("remaining delay=[");
        sb.append(delay);
        sb.append(" ms]");
        return sb.toString();
    }
}
