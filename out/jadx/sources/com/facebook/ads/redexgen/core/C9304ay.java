package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ay */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9304ay implements InterfaceC73143z {
    public final /* synthetic */ C7988FV A00;
    public final /* synthetic */ C73093u A01;

    public C9304ay(C7988FV c7988fv, C73093u c73093u) {
        this.A00 = c7988fv;
        this.A01 = c73093u;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC73143z
    public final Object A4s(int i3) {
        C73073s compatInfo = this.A01.A00(i3);
        if (compatInfo == null) {
            return null;
        }
        return compatInfo.A0M();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC73143z
    public final List<Object> A63(String str, int i3) {
        List<C73073s> listA03 = this.A01.A03(str, i3);
        if (listA03 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int infoCount = listA03.size();
        for (int i4 = 0; i4 < infoCount; i4++) {
            arrayList.add(listA03.get(i4).A0M());
        }
        return arrayList;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC73143z
    public final Object A64(int i3) {
        C73073s compatInfo = this.A01.A01(i3);
        if (compatInfo == null) {
            return null;
        }
        return compatInfo.A0M();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC73143z
    public final boolean AEQ(int i3, int i4, Bundle bundle) {
        return this.A01.A04(i3, i4, bundle);
    }
}
