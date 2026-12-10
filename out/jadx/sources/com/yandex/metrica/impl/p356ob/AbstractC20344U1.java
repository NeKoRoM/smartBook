package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.p356ob.AbstractC20918ph;
import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.U1 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC20344U1<T extends AbstractC20918ph> extends AbstractC20419X1<T, C21063v0.a> {

    /* JADX INFO: renamed from: o */
    @NonNull
    private final C20708hn f146389o;

    /* JADX INFO: renamed from: p */
    @NonNull
    private final C21085vm f146390p;

    /* JADX INFO: renamed from: q */
    @NonNull
    private final InterfaceC20216Om f146391q;

    public AbstractC20344U1(@NonNull InterfaceC20294S1 interfaceC20294S1, @NonNull C20708hn c20708hn, @NonNull C21085vm c21085vm, @NonNull InterfaceC20216Om interfaceC20216Om, @NonNull T t2) {
        super(interfaceC20294S1, t2);
        this.f146389o = c20708hn;
        this.f146390p = c21085vm;
        this.f146391q = interfaceC20216Om;
        t2.m132781a(c20708hn);
    }

    public AbstractC20344U1(@NonNull T t2) {
        this(new C21009t0(), new C20708hn(), new C21085vm(), new C20191Nm(), t2);
    }

    /* JADX INFO: renamed from: C */
    protected abstract void mo130711C();

    /* JADX INFO: renamed from: D */
    protected abstract void mo130712D();

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: a */
    public void mo131321a(byte[] bArr) {
        super.mo131321a(bArr);
    }

    /* JADX INFO: renamed from: c */
    public boolean m131400c(@NonNull byte[] bArr) throws Throwable {
        byte[] bArrM132241a;
        try {
            this.f146390p.getClass();
            byte[] bArrM131473b = C20368V0.m131473b(bArr);
            if (bArrM131473b == null || (bArrM132241a = this.f146389o.m132241a(bArrM131473b)) == null) {
                return false;
            }
            super.mo131321a(bArrM132241a);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: p */
    public boolean mo131334p() {
        boolean zMo131334p = super.mo131334p();
        m131317a(this.f146391q.mo130849a());
        return zMo131334p;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: r */
    protected boolean mo130638r() {
        C21063v0.a aVarM131583B = m131583B();
        boolean z2 = aVarM131583B != null && "accepted".equals(aVarM131583B.f148930a);
        if (z2) {
            mo130711C();
        } else if (m131332m()) {
            mo130712D();
        }
        return z2;
    }
}
