package com.yandex.metrica.impl.p356ob;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Sf */
/* JADX INFO: loaded from: classes14.dex */
public final class C20308Sf extends AbstractC20603e {

    /* JADX INFO: renamed from: b */
    public byte[] f146265b;

    public C20308Sf() {
        m131294b();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        if (Arrays.equals(this.f146265b, C20657g.f147417d)) {
            return 0;
        }
        return C20520b.m131809a(1, this.f146265b);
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
                this.f146265b = c20492a.m131756d();
            } else if (!c20492a.m131761f(iM131768l)) {
                break;
            }
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
        if (Arrays.equals(this.f146265b, C20657g.f147417d)) {
            return;
        }
        c20520b.m131826b(1, this.f146265b);
    }

    /* JADX INFO: renamed from: b */
    public C20308Sf m131294b() {
        this.f146265b = C20657g.f147417d;
        this.f147241a = -1;
        return this;
    }
}
