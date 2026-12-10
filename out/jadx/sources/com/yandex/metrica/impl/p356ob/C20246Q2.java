package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.p356ob.InterfaceC20743j4;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Q2 */
/* JADX INFO: loaded from: classes11.dex */
public class C20246Q2<C extends InterfaceC20743j4> implements InterfaceC19971F2 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private C f145924a;

    /* JADX INFO: renamed from: b */
    final Object f145925b = new Object();

    /* JADX INFO: renamed from: c */
    boolean f145926c = false;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final InterfaceC20486Zi f145927d;

    public C20246Q2(@NonNull C c3, @NonNull InterfaceC20486Zi interfaceC20486Zi) {
        this.f145924a = c3;
        this.f145927d = interfaceC20486Zi;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19971F2
    /* JADX INFO: renamed from: a */
    public void mo130194a() {
        synchronized (this.f145925b) {
            try {
                if (this.f145926c) {
                    this.f145926c = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19971F2
    /* JADX INFO: renamed from: b */
    public void mo130196b() {
        synchronized (this.f145925b) {
            try {
                if (!this.f145926c) {
                    mo130982c();
                    this.f145926c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    void mo130982c() {
    }

    /* JADX INFO: renamed from: d */
    public void m130983d() {
        synchronized (this.f145925b) {
            if (!this.f145926c) {
                synchronized (this.f145925b) {
                    try {
                        if (!this.f145926c) {
                            mo130985f();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                mo130982c();
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public C m130984e() {
        return this.f145924a;
    }

    /* JADX INFO: renamed from: f */
    void mo130985f() {
        this.f145927d.mo131689a();
    }
}
