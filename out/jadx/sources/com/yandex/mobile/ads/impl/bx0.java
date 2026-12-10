package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes14.dex */
public final class bx0 extends as1 {

    /* JADX INFO: renamed from: m */
    private final ca1 f150672m = new ca1();

    @Override // com.yandex.mobile.ads.impl.as1
    /* JADX INFO: renamed from: a */
    protected final kw1 mo134083a(byte[] bArr, int i3, boolean z2) throws mw1 {
        C22460ss c22460ssM140852a;
        this.f150672m.m134756a(i3, bArr);
        ArrayList arrayList = new ArrayList();
        while (this.f150672m.m134753a() > 0) {
            if (this.f150672m.m134753a() < 8) {
                throw new mw1("Incomplete Mp4Webvtt Top Level box header found.");
            }
            int iM134770h = this.f150672m.m134770h();
            if (this.f150672m.m134770h() == 1987343459) {
                ca1 ca1Var = this.f150672m;
                int i4 = iM134770h - 8;
                CharSequence charSequenceM133906a = null;
                C22460ss.a aVarM133907a = null;
                while (i4 > 0) {
                    if (i4 < 8) {
                        throw new mw1("Incomplete vtt cue box header found.");
                    }
                    int iM134770h2 = ca1Var.m134770h();
                    int iM134770h3 = ca1Var.m134770h();
                    int i5 = iM134770h2 - 8;
                    String strM141294a = u12.m141294a(ca1Var.m134762c(), ca1Var.m134763d(), i5);
                    ca1Var.m134768f(i5);
                    i4 = (i4 - 8) - i5;
                    if (iM134770h3 == 1937011815) {
                        aVarM133907a = ac2.m133907a(strM141294a);
                    } else if (iM134770h3 == 1885436268) {
                        charSequenceM133906a = ac2.m133906a(null, strM141294a.trim(), Collections.emptyList());
                    }
                }
                if (charSequenceM133906a == null) {
                    charSequenceM133906a = "";
                }
                if (aVarM133907a != null) {
                    c22460ssM140852a = aVarM133907a.m140851a(charSequenceM133906a).m140852a();
                } else {
                    Pattern pattern = ac2.f149887a;
                    ac2.C21262d c21262d = new ac2.C21262d();
                    c21262d.f149902c = charSequenceM133906a;
                    c22460ssM140852a = c21262d.m133918a().m140852a();
                }
                arrayList.add(c22460ssM140852a);
            } else {
                this.f150672m.m134768f(iM134770h - 8);
            }
        }
        return new cx0(arrayList);
    }
}
