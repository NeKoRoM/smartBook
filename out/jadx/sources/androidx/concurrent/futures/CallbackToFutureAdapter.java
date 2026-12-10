package androidx.concurrent.futures;

import com.google.common.util.concurrent.ListenableFuture;
import com.json.C14170v8;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class CallbackToFutureAdapter {

    /* JADX INFO: loaded from: classes12.dex */
    public static final class Completer<T> {

        /* JADX INFO: renamed from: a */
        Object f30963a;

        /* JADX INFO: renamed from: b */
        SafeFuture f30964b;

        /* JADX INFO: renamed from: c */
        private ResolvableFuture f30965c = ResolvableFuture.m23945u();

        /* JADX INFO: renamed from: d */
        private boolean f30966d;

        Completer() {
        }

        /* JADX INFO: renamed from: d */
        private void m23936d() {
            this.f30963a = null;
            this.f30964b = null;
            this.f30965c = null;
        }

        /* JADX INFO: renamed from: a */
        void m23937a() {
            this.f30963a = null;
            this.f30964b = null;
            this.f30965c.mo23925q(null);
        }

        /* JADX INFO: renamed from: b */
        public boolean m23938b(Object obj) {
            this.f30966d = true;
            SafeFuture safeFuture = this.f30964b;
            boolean z2 = safeFuture != null && safeFuture.m23943b(obj);
            if (z2) {
                m23936d();
            }
            return z2;
        }

        /* JADX INFO: renamed from: c */
        public boolean m23939c() {
            this.f30966d = true;
            SafeFuture safeFuture = this.f30964b;
            boolean z2 = safeFuture != null && safeFuture.m23942a(true);
            if (z2) {
                m23936d();
            }
            return z2;
        }

        /* JADX INFO: renamed from: e */
        public boolean m23940e(Throwable th) {
            this.f30966d = true;
            SafeFuture safeFuture = this.f30964b;
            boolean z2 = safeFuture != null && safeFuture.m23944c(th);
            if (z2) {
                m23936d();
            }
            return z2;
        }

        protected void finalize() {
            ResolvableFuture resolvableFuture;
            SafeFuture safeFuture = this.f30964b;
            if (safeFuture != null && !safeFuture.isDone()) {
                safeFuture.m23944c(new FutureGarbageCollectedException("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f30963a));
            }
            if (this.f30966d || (resolvableFuture = this.f30965c) == null) {
                return;
            }
            resolvableFuture.mo23925q(null);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class FutureGarbageCollectedException extends Throwable {
        FutureGarbageCollectedException(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public interface Resolver<T> {
        /* JADX INFO: renamed from: a */
        Object mo23941a(Completer completer);
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class SafeFuture<T> implements ListenableFuture<T> {

        /* JADX INFO: renamed from: b */
        final WeakReference f30967b;

        /* JADX INFO: renamed from: c */
        private final AbstractResolvableFuture f30968c = new AbstractResolvableFuture<T>() { // from class: androidx.concurrent.futures.CallbackToFutureAdapter.SafeFuture.1
            @Override // androidx.concurrent.futures.AbstractResolvableFuture
            /* JADX INFO: renamed from: m */
            protected String mo23924m() {
                Completer completer = (Completer) SafeFuture.this.f30967b.get();
                if (completer == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + completer.f30963a + C14170v8.i.f104248e;
            }
        };

        SafeFuture(Completer completer) {
            this.f30967b = new WeakReference(completer);
        }

        /* JADX INFO: renamed from: a */
        boolean m23942a(boolean z2) {
            return this.f30968c.cancel(z2);
        }

        @Override // com.google.common.util.concurrent.ListenableFuture
        public void addListener(Runnable runnable, Executor executor) {
            this.f30968c.addListener(runnable, executor);
        }

        /* JADX INFO: renamed from: b */
        boolean m23943b(Object obj) {
            return this.f30968c.mo23925q(obj);
        }

        /* JADX INFO: renamed from: c */
        boolean m23944c(Throwable th) {
            return this.f30968c.mo23926r(th);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z2) {
            Completer completer = (Completer) this.f30967b.get();
            boolean zCancel = this.f30968c.cancel(z2);
            if (zCancel && completer != null) {
                completer.m23937a();
            }
            return zCancel;
        }

        @Override // java.util.concurrent.Future
        public Object get() {
            return this.f30968c.get();
        }

        @Override // java.util.concurrent.Future
        public Object get(long j3, TimeUnit timeUnit) {
            return this.f30968c.get(j3, timeUnit);
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f30968c.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f30968c.isDone();
        }

        public String toString() {
            return this.f30968c.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public static ListenableFuture m23935a(Resolver resolver) {
        Completer completer = new Completer();
        SafeFuture safeFuture = new SafeFuture(completer);
        completer.f30964b = safeFuture;
        completer.f30963a = resolver.getClass();
        try {
            Object objMo23941a = resolver.mo23941a(completer);
            if (objMo23941a != null) {
                completer.f30963a = objMo23941a;
            }
        } catch (Exception e3) {
            safeFuture.m23944c(e3);
        }
        return safeFuture;
    }
}
