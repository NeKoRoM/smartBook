package com.applovin.impl;

import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.applovin.impl.yr */
/* JADX INFO: loaded from: classes14.dex */
public final class C5327yr extends AbstractC4329ek {

    /* JADX INFO: renamed from: o */
    private final C4177ah f60723o;

    /* JADX INFO: renamed from: p */
    private final C5179ur f60724p;

    public C5327yr() {
        super("WebvttDecoder");
        this.f60723o = new C4177ah();
        this.f60724p = new C5179ur();
    }

    /* JADX INFO: renamed from: a */
    private static int m54289a(C4177ah c4177ah) {
        int i3 = -1;
        int iM46088d = 0;
        while (i3 == -1) {
            iM46088d = c4177ah.m46088d();
            String strM46100l = c4177ah.m46100l();
            if (strM46100l == null) {
                i3 = 0;
            } else if ("STYLE".equals(strM46100l)) {
                i3 = 2;
            } else {
                i3 = strM46100l.startsWith("NOTE") ? 1 : 3;
            }
        }
        c4177ah.m46093f(iM46088d);
        return i3;
    }

    /* JADX INFO: renamed from: b */
    private static void m54290b(C4177ah c4177ah) {
        while (!TextUtils.isEmpty(c4177ah.m46100l())) {
        }
    }

    @Override // com.applovin.impl.AbstractC4329ek
    /* JADX INFO: renamed from: a */
    protected InterfaceC4763nl mo47658a(byte[] bArr, int i3, boolean z2) throws C4837pl {
        C5253wr c5253wrM54004a;
        this.f60723o.m46082a(bArr, i3);
        ArrayList arrayList = new ArrayList();
        try {
            AbstractC5364zr.m54549b(this.f60723o);
            while (!TextUtils.isEmpty(this.f60723o.m46100l())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iM54289a = m54289a(this.f60723o);
                if (iM54289a == 0) {
                    return new C4188as(arrayList2);
                }
                if (iM54289a == 1) {
                    m54290b(this.f60723o);
                } else if (iM54289a == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new C4837pl("A style block was found after the first cue.");
                    }
                    this.f60723o.m46100l();
                    arrayList.addAll(this.f60724p.m53069c(this.f60723o));
                } else if (iM54289a == 3 && (c5253wrM54004a = AbstractC5290xr.m54004a(this.f60723o, arrayList)) != null) {
                    arrayList2.add(c5253wrM54004a);
                }
            }
        } catch (C4250ch e3) {
            throw new C4837pl(e3);
        }
    }
}
