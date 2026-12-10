package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.p356ob.C20322T4;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z0 */
/* JADX INFO: loaded from: classes5.dex */
public class C21171z0<C extends C20322T4> extends C20246Q2<C> {

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20472Z4 f149311e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C20052I8 f149312f;

    public C21171z0(@NonNull C c3, @NonNull InterfaceC20486Zi interfaceC20486Zi, @NonNull C20472Z4 c20472z4, @NonNull C20052I8 c20052i8) {
        super(c3, interfaceC20486Zi);
        this.f149311e = c20472z4;
        this.f149312f = c20052i8;
    }

    /* JADX INFO: renamed from: a */
    public void m133513a(@NonNull C20766k0 c20766k0) {
        if (this.f145926c) {
            return;
        }
        synchronized (this.f145925b) {
            try {
                if (!this.f145926c) {
                    mo130985f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C20372V4 c20372v4 = new C20372V4(m130984e(), c20766k0, this.f149311e, this.f149312f);
        C20269R1 c20269r1M130915l = C20219P0.m130902i().m130915l();
        if (c20269r1M130915l != null) {
            c20269r1M130915l.m131141b(c20372v4);
        }
    }
}
