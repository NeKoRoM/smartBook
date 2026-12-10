package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class bc2 extends as1 {

    /* JADX INFO: renamed from: m */
    private final ca1 f150315m = new ca1();

    /* JADX INFO: renamed from: n */
    private final xb2 f150316n = new xb2();

    @Override // com.yandex.mobile.ads.impl.as1
    /* JADX INFO: renamed from: a */
    protected final kw1 mo134083a(byte[] bArr, int i3, boolean z2) throws mw1 {
        zb2 zb2VarM133908a;
        this.f150315m.m134756a(i3, bArr);
        ArrayList arrayList = new ArrayList();
        try {
            ca1 ca1Var = this.f150315m;
            int i4 = cc2.f150934a;
            int iM134763d = ca1Var.m134763d();
            String strM134772j = ca1Var.m134772j();
            if (strM134772j == null || !strM134772j.startsWith("WEBVTT")) {
                ca1Var.m134766e(iM134763d);
                throw ga1.m136630a("Expected WEBVTT. Got " + ca1Var.m134772j(), (Exception) null);
            }
            while (!TextUtils.isEmpty(this.f150315m.m134772j())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                ca1 ca1Var2 = this.f150315m;
                byte b3 = -1;
                int iM134763d2 = 0;
                while (b3 == -1) {
                    iM134763d2 = ca1Var2.m134763d();
                    String strM134772j2 = ca1Var2.m134772j();
                    if (strM134772j2 == null) {
                        b3 = 0;
                    } else if ("STYLE".equals(strM134772j2)) {
                        b3 = 2;
                    } else {
                        b3 = strM134772j2.startsWith("NOTE") ? (byte) 1 : (byte) 3;
                    }
                }
                ca1Var2.m134766e(iM134763d2);
                if (b3 == 0) {
                    return new dc2(arrayList2);
                }
                if (b3 == 1) {
                    while (!TextUtils.isEmpty(this.f150315m.m134772j())) {
                    }
                } else if (b3 == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new mw1("A style block was found after the first cue.");
                    }
                    this.f150315m.m134772j();
                    arrayList.addAll(this.f150316n.m142704a(this.f150315m));
                } else if (b3 == 3 && (zb2VarM133908a = ac2.m133908a(this.f150315m, arrayList)) != null) {
                    arrayList2.add(zb2VarM133908a);
                }
            }
        } catch (ga1 e3) {
            throw new mw1(e3);
        }
    }
}
