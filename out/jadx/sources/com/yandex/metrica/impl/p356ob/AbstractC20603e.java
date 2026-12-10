package com.yandex.metrica.impl.p356ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC20603e {

    /* JADX INFO: renamed from: a */
    protected volatile int f147241a = -1;

    /* JADX INFO: renamed from: a */
    public static final <T extends AbstractC20603e> T m131989a(T t2, byte[] bArr) throws C20576d {
        try {
            C20492a c20492aM131747a = C20492a.m131747a(bArr, 0, bArr.length);
            t2.mo130517a(c20492aM131747a);
            c20492aM131747a.m131750a(0);
            return t2;
        } catch (C20576d e3) {
            throw e3;
        } catch (IOException unused) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).");
        }
    }

    /* JADX INFO: renamed from: a */
    public static final byte[] m131990a(AbstractC20603e abstractC20603e) {
        int iMo130516a = abstractC20603e.mo130516a();
        abstractC20603e.f147241a = iMo130516a;
        byte[] bArr = new byte[iMo130516a];
        try {
            C20520b c20520bM131813a = C20520b.m131813a(bArr, 0, iMo130516a);
            abstractC20603e.mo130518a(c20520bM131813a);
            c20520bM131813a.m131819a();
            return bArr;
        } catch (IOException e3) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC20603e mo130517a(C20492a c20492a) throws IOException;

    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
    }

    public String toString() {
        return C20630f.m132046a(this);
    }
}
