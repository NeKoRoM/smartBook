package com.yandex.metrica.impl.p356ob;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Kf */
/* JADX INFO: loaded from: classes6.dex */
public final class C20109Kf extends AbstractC20603e {

    /* JADX INFO: renamed from: d */
    private static volatile C20109Kf[] f145544d;

    /* JADX INFO: renamed from: b */
    public byte[] f145545b;

    /* JADX INFO: renamed from: c */
    public byte[] f145546c;

    public C20109Kf() {
        m130653b();
    }

    /* JADX INFO: renamed from: c */
    public static C20109Kf[] m130652c() {
        if (f145544d == null) {
            synchronized (C20548c.f147122a) {
                try {
                    if (f145544d == null) {
                        f145544d = new C20109Kf[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f145544d;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        byte[] bArr = this.f145545b;
        byte[] bArr2 = C20657g.f147417d;
        int iM131809a = !Arrays.equals(bArr, bArr2) ? C20520b.m131809a(1, this.f145545b) : 0;
        return !Arrays.equals(this.f145546c, bArr2) ? iM131809a + C20520b.m131809a(2, this.f145546c) : iM131809a;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public AbstractC20603e mo130517a(C20492a c20492a) throws IOException {
        while (true) {
            int iM131768l = c20492a.m131768l();
            if (iM131768l == 0) {
                break;
            }
            if (iM131768l == 10) {
                this.f145545b = c20492a.m131756d();
            } else if (iM131768l == 18) {
                this.f145546c = c20492a.m131756d();
            } else if (!c20492a.m131761f(iM131768l)) {
                break;
            }
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
        byte[] bArr = this.f145545b;
        byte[] bArr2 = C20657g.f147417d;
        if (!Arrays.equals(bArr, bArr2)) {
            c20520b.m131826b(1, this.f145545b);
        }
        if (Arrays.equals(this.f145546c, bArr2)) {
            return;
        }
        c20520b.m131826b(2, this.f145546c);
    }

    /* JADX INFO: renamed from: b */
    public C20109Kf m130653b() {
        byte[] bArr = C20657g.f147417d;
        this.f145545b = bArr;
        this.f145546c = bArr;
        this.f147241a = -1;
        return this;
    }
}
