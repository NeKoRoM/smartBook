package io.reactivex.internal.util;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
public final class ExceptionHelper {

    /* JADX INFO: renamed from: a */
    public static final Throwable f175049a = new Termination();

    /* JADX INFO: loaded from: classes2.dex */
    static final class Termination extends Throwable {
        Termination() {
            super("No further exceptions");
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m150455a(AtomicReference atomicReference, Throwable th) {
        Throwable th2;
        do {
            th2 = (Throwable) atomicReference.get();
            if (th2 == f175049a) {
                return false;
            }
        } while (!AbstractC0565k.m3758a(atomicReference, th2, th2 == null ? th : new CompositeException(th2, th)));
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static Throwable m150456b(AtomicReference atomicReference) {
        Throwable th = (Throwable) atomicReference.get();
        Throwable th2 = f175049a;
        return th != th2 ? (Throwable) atomicReference.getAndSet(th2) : th;
    }

    /* JADX INFO: renamed from: c */
    public static Exception m150457c(Throwable th) throws Throwable {
        if (th instanceof Exception) {
            return (Exception) th;
        }
        throw th;
    }

    /* JADX INFO: renamed from: d */
    public static String m150458d(long j3, TimeUnit timeUnit) {
        return "The source did not signal an event for " + j3 + " " + timeUnit.toString().toLowerCase() + " and has been terminated.";
    }

    /* JADX INFO: renamed from: e */
    public static RuntimeException m150459e(Throwable th) {
        if (th instanceof Error) {
            throw ((Error) th);
        }
        return th instanceof RuntimeException ? (RuntimeException) th : new RuntimeException(th);
    }
}
