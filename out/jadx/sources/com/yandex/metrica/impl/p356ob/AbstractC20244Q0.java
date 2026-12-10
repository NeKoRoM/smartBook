package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Q0 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC20244Q0<T> implements C20268R0.d {

    /* JADX INFO: renamed from: a */
    @NonNull
    protected final C20193O<T> f145922a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private C20268R0 f145923b;

    public AbstractC20244Q0(long j3, long j4) {
        this.f145922a = new C20193O<>(j3, j4);
    }

    /* JADX INFO: renamed from: a */
    protected abstract long mo130976a(@NonNull C20919pi c20919pi);

    @Nullable
    /* JADX INFO: renamed from: a */
    public T mo130931a() {
        C20268R0 c20268r0;
        if (mo130933b() && (c20268r0 = this.f145923b) != null) {
            c20268r0.m131137b();
        }
        if (this.f145922a.m130857c()) {
            this.f145922a.m130855a(null);
        }
        return this.f145922a.m130853a();
    }

    /* JADX INFO: renamed from: a */
    public void m130977a(@NonNull C20268R0 c20268r0) {
        this.f145923b = c20268r0;
    }

    /* JADX INFO: renamed from: a */
    protected abstract boolean mo130978a(@NonNull T t2);

    /* JADX INFO: renamed from: b */
    protected abstract long mo130979b(@NonNull C20919pi c20919pi);

    /* JADX INFO: renamed from: b */
    public void mo130932b(@NonNull T t2) {
        if (mo130978a(t2)) {
            this.f145922a.m130855a(t2);
            C20268R0 c20268r0 = this.f145923b;
            if (c20268r0 != null) {
                c20268r0.m131136a();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo130933b();

    /* JADX INFO: renamed from: c */
    public void m130980c(@NonNull C20919pi c20919pi) {
        this.f145922a.m130854a(mo130979b(c20919pi), mo130976a(c20919pi));
    }
}
