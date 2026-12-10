package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.md */
/* JADX INFO: loaded from: classes10.dex */
public class C20833md<T> implements InterfaceC20430Xc<T> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final AbstractC20806ld<T> f148215a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceC20994sc<T> f148216b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceC20887od f148217c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final InterfaceC21129xc<T> f148218d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final Runnable f148219e = new a();

    /* JADX INFO: renamed from: f */
    @Nullable
    private T f148220f;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.md$a */
    /* JADX INFO: loaded from: classes9.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C20833md.this.m132620b();
        }
    }

    public C20833md(@NonNull AbstractC20806ld<T> abstractC20806ld, @NonNull InterfaceC20994sc<T> interfaceC20994sc, @NonNull InterfaceC20887od interfaceC20887od, @NonNull InterfaceC21129xc<T> interfaceC21129xc, @Nullable T t2) {
        this.f148215a = abstractC20806ld;
        this.f148216b = interfaceC20994sc;
        this.f148217c = interfaceC20887od;
        this.f148218d = interfaceC21129xc;
        this.f148220f = t2;
    }

    /* JADX INFO: renamed from: a */
    public void m132618a() {
        T t2 = this.f148220f;
        if (t2 != null && this.f148216b.mo130365a(t2) && this.f148215a.mo130105a(this.f148220f)) {
            this.f148217c.mo132729a();
            this.f148218d.mo130514a(this.f148219e, this.f148220f);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m132619a(@Nullable T t2) {
        if (C20345U2.m131419a(this.f148220f, t2)) {
            return;
        }
        this.f148220f = t2;
        m132620b();
        m132618a();
    }

    /* JADX INFO: renamed from: b */
    public void m132620b() {
        this.f148218d.mo130101a();
        this.f148215a.mo130104a();
    }

    /* JADX INFO: renamed from: c */
    public void m132621c() {
        T t2 = this.f148220f;
        if (t2 != null && this.f148216b.mo130366b(t2)) {
            this.f148215a.mo130106b();
        }
        m132618a();
    }
}
