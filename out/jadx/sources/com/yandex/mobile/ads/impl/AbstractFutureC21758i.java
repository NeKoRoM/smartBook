package com.yandex.mobile.ads.impl;

import androidx.concurrent.futures.AbstractC1864a;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.j2objc.annotations.ReflectionSupport;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i */
/* JADX INFO: loaded from: classes.dex */
@ReflectionSupport
public abstract class AbstractFutureC21758i<V> extends cl0 implements Future {

    /* JADX INFO: renamed from: e */
    private static final boolean f153374e;

    /* JADX INFO: renamed from: f */
    private static final Logger f153375f;

    /* JADX INFO: renamed from: g */
    private static final a f153376g;

    /* JADX INFO: renamed from: h */
    private static final Object f153377h;

    /* JADX INFO: renamed from: b */
    @CheckForNull
    private volatile Object f153378b;

    /* JADX INFO: renamed from: c */
    @CheckForNull
    private volatile d f153379c;

    /* JADX INFO: renamed from: d */
    @CheckForNull
    private volatile i f153380d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i$a */
    /* JADX INFO: loaded from: classes4.dex */
    private static abstract class a {
        private a() {
        }

        /* JADX INFO: renamed from: a */
        abstract void mo137151a(i iVar, @CheckForNull i iVar2);

        /* JADX INFO: renamed from: a */
        abstract void mo137152a(i iVar, Thread thread);

        /* JADX INFO: renamed from: a */
        abstract boolean mo137153a(AbstractFutureC21758i<?> abstractFutureC21758i, @CheckForNull d dVar, d dVar2);

        /* JADX INFO: renamed from: a */
        abstract boolean mo137154a(AbstractFutureC21758i<?> abstractFutureC21758i, @CheckForNull i iVar, @CheckForNull i iVar2);

        /* JADX INFO: renamed from: a */
        abstract boolean mo137155a(AbstractFutureC21758i<?> abstractFutureC21758i, @CheckForNull Object obj, Object obj2);
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i$b */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class b {

        /* JADX INFO: renamed from: b */
        @CheckForNull
        static final b f153381b;

        /* JADX INFO: renamed from: c */
        @CheckForNull
        static final b f153382c;

        /* JADX INFO: renamed from: a */
        @CheckForNull
        final Throwable f153383a;

        static {
            if (AbstractFutureC21758i.f153374e) {
                f153382c = null;
                f153381b = null;
            } else {
                f153382c = new b(false, null);
                f153381b = new b(true, null);
            }
        }

        b(boolean z2, @CheckForNull Throwable th) {
            this.f153383a = th;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i$c */
    /* JADX INFO: loaded from: classes7.dex */
    private static final class c {

        /* JADX INFO: renamed from: a */
        final Throwable f153384a;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i$c$a */
        /* JADX INFO: loaded from: classes2.dex */
        final class a extends Throwable {
            a() {
                super("Failure occurred while trying to finish a future.");
            }

            @Override // java.lang.Throwable
            public final synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        static {
            new c(new a());
        }

        c(Throwable th) {
            this.f153384a = (Throwable) ud1.m141394a(th);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i$d */
    /* JADX INFO: loaded from: classes11.dex */
    private static final class d {

        /* JADX INFO: renamed from: b */
        static final d f153385b = new d();

        /* JADX INFO: renamed from: a */
        @CheckForNull
        d f153386a;

        d() {
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i$e */
    /* JADX INFO: loaded from: classes2.dex */
    private static final class e extends a {

        /* JADX INFO: renamed from: a */
        final AtomicReferenceFieldUpdater<i, Thread> f153387a;

        /* JADX INFO: renamed from: b */
        final AtomicReferenceFieldUpdater<i, i> f153388b;

        /* JADX INFO: renamed from: c */
        final AtomicReferenceFieldUpdater<AbstractFutureC21758i, i> f153389c;

        /* JADX INFO: renamed from: d */
        final AtomicReferenceFieldUpdater<AbstractFutureC21758i, d> f153390d;

        /* JADX INFO: renamed from: e */
        final AtomicReferenceFieldUpdater<AbstractFutureC21758i, Object> f153391e;

        e(AtomicReferenceFieldUpdater<i, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<i, i> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<AbstractFutureC21758i, i> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<AbstractFutureC21758i, d> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<AbstractFutureC21758i, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f153387a = atomicReferenceFieldUpdater;
            this.f153388b = atomicReferenceFieldUpdater2;
            this.f153389c = atomicReferenceFieldUpdater3;
            this.f153390d = atomicReferenceFieldUpdater4;
            this.f153391e = atomicReferenceFieldUpdater5;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractFutureC21758i.a
        /* JADX INFO: renamed from: a */
        final void mo137151a(i iVar, @CheckForNull i iVar2) {
            this.f153388b.lazySet(iVar, iVar2);
        }

        @Override // com.yandex.mobile.ads.impl.AbstractFutureC21758i.a
        /* JADX INFO: renamed from: a */
        final void mo137152a(i iVar, Thread thread) {
            this.f153387a.lazySet(iVar, thread);
        }

        @Override // com.yandex.mobile.ads.impl.AbstractFutureC21758i.a
        /* JADX INFO: renamed from: a */
        final boolean mo137153a(AbstractFutureC21758i<?> abstractFutureC21758i, @CheckForNull d dVar, d dVar2) {
            return AbstractC1864a.m23946a(this.f153390d, abstractFutureC21758i, dVar, dVar2);
        }

        @Override // com.yandex.mobile.ads.impl.AbstractFutureC21758i.a
        /* JADX INFO: renamed from: a */
        final boolean mo137154a(AbstractFutureC21758i<?> abstractFutureC21758i, @CheckForNull i iVar, @CheckForNull i iVar2) {
            return AbstractC1864a.m23946a(this.f153389c, abstractFutureC21758i, iVar, iVar2);
        }

        @Override // com.yandex.mobile.ads.impl.AbstractFutureC21758i.a
        /* JADX INFO: renamed from: a */
        final boolean mo137155a(AbstractFutureC21758i<?> abstractFutureC21758i, @CheckForNull Object obj, Object obj2) {
            return AbstractC1864a.m23946a(this.f153391e, abstractFutureC21758i, obj, obj2);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i$f */
    /* JADX INFO: loaded from: classes14.dex */
    private static final class f<V> implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i$g */
    /* JADX INFO: loaded from: classes9.dex */
    private static final class g extends a {
        private g() {
            super();
        }

        @Override // com.yandex.mobile.ads.impl.AbstractFutureC21758i.a
        /* JADX INFO: renamed from: a */
        final void mo137151a(i iVar, @CheckForNull i iVar2) {
            iVar.f153394b = iVar2;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractFutureC21758i.a
        /* JADX INFO: renamed from: a */
        final void mo137152a(i iVar, Thread thread) {
            iVar.f153393a = thread;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractFutureC21758i.a
        /* JADX INFO: renamed from: a */
        final boolean mo137153a(AbstractFutureC21758i<?> abstractFutureC21758i, @CheckForNull d dVar, d dVar2) {
            synchronized (abstractFutureC21758i) {
                try {
                    if (((AbstractFutureC21758i) abstractFutureC21758i).f153379c != dVar) {
                        return false;
                    }
                    ((AbstractFutureC21758i) abstractFutureC21758i).f153379c = dVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.yandex.mobile.ads.impl.AbstractFutureC21758i.a
        /* JADX INFO: renamed from: a */
        final boolean mo137154a(AbstractFutureC21758i<?> abstractFutureC21758i, @CheckForNull i iVar, @CheckForNull i iVar2) {
            synchronized (abstractFutureC21758i) {
                try {
                    if (((AbstractFutureC21758i) abstractFutureC21758i).f153380d != iVar) {
                        return false;
                    }
                    ((AbstractFutureC21758i) abstractFutureC21758i).f153380d = iVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.yandex.mobile.ads.impl.AbstractFutureC21758i.a
        /* JADX INFO: renamed from: a */
        final boolean mo137155a(AbstractFutureC21758i<?> abstractFutureC21758i, @CheckForNull Object obj, Object obj2) {
            synchronized (abstractFutureC21758i) {
                try {
                    if (((AbstractFutureC21758i) abstractFutureC21758i).f153378b != obj) {
                        return false;
                    }
                    ((AbstractFutureC21758i) abstractFutureC21758i).f153378b = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i$h */
    /* JADX INFO: loaded from: classes8.dex */
    static abstract class h<V> extends AbstractFutureC21758i<V> implements Future {
        h() {
        }

        @Override // com.yandex.mobile.ads.impl.AbstractFutureC21758i, java.util.concurrent.Future
        @CanIgnoreReturnValue
        public final boolean cancel(boolean z2) {
            return super.cancel(z2);
        }

        @Override // com.yandex.mobile.ads.impl.AbstractFutureC21758i, java.util.concurrent.Future
        @CanIgnoreReturnValue
        public V get() throws ExecutionException, InterruptedException {
            return (V) super.get();
        }

        @Override // com.yandex.mobile.ads.impl.AbstractFutureC21758i, java.util.concurrent.Future
        @CanIgnoreReturnValue
        public final V get(long j3, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return (V) super.get(j3, timeUnit);
        }

        @Override // com.yandex.mobile.ads.impl.AbstractFutureC21758i, java.util.concurrent.Future
        public final boolean isCancelled() {
            return ((AbstractFutureC21758i) this).f153378b instanceof b;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractFutureC21758i, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i$i */
    /* JADX INFO: loaded from: classes10.dex */
    private static final class i {

        /* JADX INFO: renamed from: c */
        static final i f153392c = new i(0);

        /* JADX INFO: renamed from: a */
        @CheckForNull
        volatile Thread f153393a;

        /* JADX INFO: renamed from: b */
        @CheckForNull
        volatile i f153394b;

        i() {
            AbstractFutureC21758i.f153376g.mo137152a(this, Thread.currentThread());
        }

        i(int i3) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        boolean z2;
        a gVar;
        try {
            z2 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z2 = false;
        }
        f153374e = z2;
        f153375f = Logger.getLogger(AbstractFutureC21758i.class.getName());
        Throwable th = null;
        Object[] objArr = 0;
        try {
            gVar = new e(AtomicReferenceFieldUpdater.newUpdater(i.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(i.class, i.class, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B), AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC21758i.class, i.class, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D), AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC21758i.class, d.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC21758i.class, Object.class, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B));
        } catch (Throwable th2) {
            gVar = new g();
            th = th2;
        }
        f153376g = gVar;
        if (th != null) {
            f153375f.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f153377h = new Object();
    }

    protected AbstractFutureC21758i() {
    }

    /* JADX INFO: renamed from: a */
    private static Object m137137a(Object obj) throws ExecutionException {
        if (obj instanceof b) {
            Throwable th = ((b) obj).f153383a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof c) {
            throw new ExecutionException(((c) obj).f153384a);
        }
        if (obj == f153377h) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: a */
    private void m137138a(i iVar) {
        iVar.f153393a = null;
        while (true) {
            i iVar2 = this.f153380d;
            if (iVar2 == i.f153392c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f153394b;
                if (iVar2.f153393a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f153394b = iVar4;
                    if (iVar3.f153393a == null) {
                    }
                } else if (!f153376g.mo137154a((AbstractFutureC21758i<?>) this, iVar2, iVar4)) {
                }
                iVar2 = iVar4;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m137139a(AbstractFutureC21758i<?> abstractFutureC21758i) {
        i iVar;
        d dVar;
        do {
            iVar = ((AbstractFutureC21758i) abstractFutureC21758i).f153380d;
        } while (!f153376g.mo137154a(abstractFutureC21758i, iVar, i.f153392c));
        while (iVar != null) {
            Thread thread = iVar.f153393a;
            if (thread != null) {
                iVar.f153393a = null;
                LockSupport.unpark(thread);
            }
            iVar = iVar.f153394b;
        }
        do {
            dVar = ((AbstractFutureC21758i) abstractFutureC21758i).f153379c;
        } while (!f153376g.mo137153a(abstractFutureC21758i, dVar, d.f153385b));
        d dVar2 = null;
        while (dVar != null) {
            d dVar3 = dVar.f153386a;
            dVar.f153386a = dVar2;
            dVar2 = dVar;
            dVar = dVar3;
        }
        if (dVar2 != null) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m137140a(StringBuilder sb) {
        V v2;
        boolean z2 = false;
        while (true) {
            try {
                try {
                    v2 = get();
                    break;
                } catch (InterruptedException unused) {
                    z2 = true;
                } catch (Throwable th) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (RuntimeException e3) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e3.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e4) {
                sb.append("FAILURE, cause=[");
                sb.append(e4.getCause());
                sb.append(C14170v8.i.f104248e);
                return;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        m137141a(sb, v2);
        sb.append(C14170v8.i.f104248e);
    }

    /* JADX INFO: renamed from: a */
    private void m137141a(StringBuilder sb, @CheckForNull Object obj) {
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

    /* JADX WARN: Multi-variable type inference failed */
    @CheckForNull
    /* JADX INFO: renamed from: a */
    protected final String m137150a() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @CanIgnoreReturnValue
    /* JADX INFO: renamed from: a */
    protected boolean mo135541a(Throwable th) {
        if (!f153376g.mo137155a((AbstractFutureC21758i<?>) this, (Object) null, (Object) new c(th))) {
            return false;
        }
        m137139a((AbstractFutureC21758i<?>) this);
        return true;
    }

    @CanIgnoreReturnValue
    /* JADX INFO: renamed from: b */
    protected boolean mo135542b(V v2) {
        if (!f153376g.mo137155a((AbstractFutureC21758i<?>) this, (Object) null, (Object) v2)) {
            return false;
        }
        m137139a((AbstractFutureC21758i<?>) this);
        return true;
    }

    @Override // java.util.concurrent.Future
    @CanIgnoreReturnValue
    public boolean cancel(boolean z2) {
        b bVar;
        Object obj = this.f153378b;
        if ((obj == null) | (obj instanceof f)) {
            if (f153374e) {
                bVar = new b(z2, new CancellationException("Future.cancel() was called."));
            } else {
                bVar = z2 ? b.f153381b : b.f153382c;
                Objects.requireNonNull(bVar);
            }
            while (!f153376g.mo137155a((AbstractFutureC21758i<?>) this, obj, (Object) bVar)) {
                obj = this.f153378b;
                if (!(obj instanceof f)) {
                }
            }
            m137139a((AbstractFutureC21758i<?>) this);
            if (!(obj instanceof f)) {
                return true;
            }
            ((f) obj).getClass();
            throw null;
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    @CanIgnoreReturnValue
    public V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f153378b;
        if ((obj2 != null) && (!(obj2 instanceof f))) {
            return (V) m137137a(obj2);
        }
        i iVar = this.f153380d;
        if (iVar != i.f153392c) {
            i iVar2 = new i();
            do {
                a aVar = f153376g;
                aVar.mo137151a(iVar2, iVar);
                if (aVar.mo137154a((AbstractFutureC21758i<?>) this, iVar, iVar2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            m137138a(iVar2);
                            throw new InterruptedException();
                        }
                        obj = this.f153378b;
                    } while (!((obj != null) & (!(obj instanceof f))));
                    return (V) m137137a(obj);
                }
                iVar = this.f153380d;
            } while (iVar != i.f153392c);
        }
        Object obj3 = this.f153378b;
        Objects.requireNonNull(obj3);
        return (V) m137137a(obj3);
    }

    @Override // java.util.concurrent.Future
    @CanIgnoreReturnValue
    public V get(long j3, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j3);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f153378b;
        if ((obj != null) && (!(obj instanceof f))) {
            return (V) m137137a(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i iVar = this.f153380d;
            if (iVar != i.f153392c) {
                i iVar2 = new i();
                while (true) {
                    a aVar = f153376g;
                    aVar.mo137151a(iVar2, iVar);
                    if (aVar.mo137154a((AbstractFutureC21758i<?>) this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                m137138a(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f153378b;
                            if ((obj2 != null) && (!(obj2 instanceof f))) {
                                return (V) m137137a(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m137138a(iVar2);
                        break;
                    }
                    iVar = this.f153380d;
                    if (iVar == i.f153392c) {
                    }
                }
            }
            Object obj3 = this.f153378b;
            Objects.requireNonNull(obj3);
            return (V) m137137a(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.f153378b;
            if ((obj4 != null) && (!(obj4 instanceof f))) {
                return (V) m137137a(obj4);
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
    public boolean isCancelled() {
        return this.f153378b instanceof b;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.f153378b;
        return (!(obj instanceof f)) & (obj != null);
    }

    public final String toString() {
        String strM136473a;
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
            m137140a(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.f153378b;
            if (obj instanceof f) {
                sb.append(", setFuture=[");
                ((f) obj).getClass();
                try {
                    sb.append((Object) null);
                } catch (RuntimeException | StackOverflowError e3) {
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e3.getClass());
                }
                sb.append(C14170v8.i.f104248e);
            } else {
                try {
                    strM136473a = fw1.m136473a(m137150a());
                } catch (RuntimeException | StackOverflowError e4) {
                    strM136473a = "Exception thrown from implementation: " + e4.getClass();
                }
                if (strM136473a != null) {
                    sb.append(", info=[");
                    sb.append(strM136473a);
                    sb.append(C14170v8.i.f104248e);
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                m137140a(sb);
            }
        }
        sb.append(C14170v8.i.f104248e);
        return sb.toString();
    }
}
