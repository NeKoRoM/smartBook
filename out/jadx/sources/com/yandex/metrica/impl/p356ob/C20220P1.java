package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.P1 */
/* JADX INFO: loaded from: classes12.dex */
class C20220P1 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: f */
    private static final AtomicBoolean f145876f = new AtomicBoolean();

    /* JADX INFO: renamed from: a */
    @NonNull
    private final List<InterfaceC20719i7> f145877a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final Thread.UncaughtExceptionHandler f145878b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C19947E3 f145879c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final InterfaceC20041Hm f145880d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C19897C3 f145881e;

    @VisibleForTesting
    C20220P1(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, @NonNull List<InterfaceC20719i7> list, @NonNull InterfaceC20041Hm interfaceC20041Hm, @NonNull C19897C3 c19897c3, @NonNull C19947E3 c19947e3) {
        this.f145877a = list;
        this.f145878b = uncaughtExceptionHandler;
        this.f145880d = interfaceC20041Hm;
        this.f145881e = c19897c3;
        this.f145879c = c19947e3;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m130930a() {
        return f145876f.get();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        try {
            f145876f.set(true);
            C20611e7 c20611e7 = new C20611e7(this.f145881e.mo130123a(thread), this.f145879c.m130205a(thread), ((C19941Dm) this.f145880d).m130190b());
            Iterator<InterfaceC20719i7> it = this.f145877a.iterator();
            while (it.hasNext()) {
                it.next().mo132166a(th, c20611e7);
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f145878b;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        } catch (Throwable th2) {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f145878b;
            if (uncaughtExceptionHandler2 != null) {
                uncaughtExceptionHandler2.uncaughtException(thread, th);
            }
            throw th2;
        }
    }
}
