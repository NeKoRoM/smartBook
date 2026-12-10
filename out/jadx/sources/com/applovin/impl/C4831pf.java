package com.applovin.impl;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: com.applovin.impl.pf */
/* JADX INFO: loaded from: classes11.dex */
public final class C4831pf extends AbstractC4329ek {

    /* JADX INFO: renamed from: o */
    private final C4177ah f57370o;

    public C4831pf() {
        super("Mp4WebvttDecoder");
        this.f57370o = new C4177ah();
    }

    /* JADX INFO: renamed from: a */
    private static C4124a5 m50681a(C4177ah c4177ah, int i3) throws C4837pl {
        CharSequence charSequenceM54002a = null;
        C4124a5.b bVarM54017c = null;
        while (i3 > 0) {
            if (i3 < 8) {
                throw new C4837pl("Incomplete vtt cue box header found.");
            }
            int iM46098j = c4177ah.m46098j();
            int iM46098j2 = c4177ah.m46098j();
            int i4 = iM46098j - 8;
            String strM53938a = AbstractC5288xp.m53938a(c4177ah.m46087c(), c4177ah.m46088d(), i4);
            c4177ah.m46095g(i4);
            i3 = (i3 - 8) - i4;
            if (iM46098j2 == 1937011815) {
                bVarM54017c = AbstractC5290xr.m54017c(strM53938a);
            } else if (iM46098j2 == 1885436268) {
                charSequenceM54002a = AbstractC5290xr.m54002a((String) null, strM53938a.trim(), Collections.emptyList());
            }
        }
        if (charSequenceM54002a == null) {
            charSequenceM54002a = "";
        }
        return bVarM54017c != null ? bVarM54017c.m45780a(charSequenceM54002a).m45781a() : AbstractC5290xr.m54003a(charSequenceM54002a);
    }

    @Override // com.applovin.impl.AbstractC4329ek
    /* JADX INFO: renamed from: a */
    protected InterfaceC4763nl mo47658a(byte[] bArr, int i3, boolean z2) throws C4837pl {
        this.f57370o.m46082a(bArr, i3);
        ArrayList arrayList = new ArrayList();
        while (this.f57370o.m46076a() > 0) {
            if (this.f57370o.m46076a() < 8) {
                throw new C4837pl("Incomplete Mp4Webvtt Top Level box header found.");
            }
            int iM46098j = this.f57370o.m46098j();
            if (this.f57370o.m46098j() == 1987343459) {
                arrayList.add(m50681a(this.f57370o, iM46098j - 8));
            } else {
                this.f57370o.m46095g(iM46098j - 8);
            }
        }
        return new C4874qf(arrayList);
    }
}
