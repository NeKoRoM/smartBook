package io.reactivex.internal.disposables;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public enum DisposableHelper implements Disposable {
    DISPOSED;

    /* JADX INFO: renamed from: a */
    public static boolean m149487a(AtomicReference atomicReference) {
        Disposable disposable;
        Disposable disposable2 = (Disposable) atomicReference.get();
        DisposableHelper disposableHelper = DISPOSED;
        if (disposable2 == disposableHelper || (disposable = (Disposable) atomicReference.getAndSet(disposableHelper)) == disposableHelper) {
            return false;
        }
        if (disposable == null) {
            return true;
        }
        disposable.dispose();
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m149488b(Disposable disposable) {
        return disposable == DISPOSED;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m149489c(AtomicReference atomicReference, Disposable disposable) {
        Disposable disposable2;
        do {
            disposable2 = (Disposable) atomicReference.get();
            if (disposable2 == DISPOSED) {
                if (disposable == null) {
                    return false;
                }
                disposable.dispose();
                return false;
            }
        } while (!AbstractC0565k.m3758a(atomicReference, disposable2, disposable));
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static void m149490e() {
        RxJavaPlugins.m150538s(new ProtocolViolationException("Disposable already set!"));
    }

    /* JADX INFO: renamed from: g */
    public static boolean m149491g(AtomicReference atomicReference, Disposable disposable) {
        Disposable disposable2;
        do {
            disposable2 = (Disposable) atomicReference.get();
            if (disposable2 == DISPOSED) {
                if (disposable == null) {
                    return false;
                }
                disposable.dispose();
                return false;
            }
        } while (!AbstractC0565k.m3758a(atomicReference, disposable2, disposable));
        if (disposable2 == null) {
            return true;
        }
        disposable2.dispose();
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m149492i(AtomicReference atomicReference, Disposable disposable) {
        ObjectHelper.m149532d(disposable, "d is null");
        if (AbstractC0565k.m3758a(atomicReference, null, disposable)) {
            return true;
        }
        disposable.dispose();
        if (atomicReference.get() == DISPOSED) {
            return false;
        }
        m149490e();
        return false;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m149493j(AtomicReference atomicReference, Disposable disposable) {
        if (AbstractC0565k.m3758a(atomicReference, null, disposable)) {
            return true;
        }
        if (atomicReference.get() != DISPOSED) {
            return false;
        }
        disposable.dispose();
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m149494k(Disposable disposable, Disposable disposable2) {
        if (disposable2 == null) {
            RxJavaPlugins.m150538s(new NullPointerException("next is null"));
            return false;
        }
        if (disposable == null) {
            return true;
        }
        disposable2.dispose();
        m149490e();
        return false;
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public boolean mo149435d() {
        return true;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
    }
}
