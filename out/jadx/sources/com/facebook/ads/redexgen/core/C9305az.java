package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.az */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9305az implements InterfaceC73113w {
    public static String[] A02 = {"BxeCSXrFaRj", "IWeOsMGsO3rBvyiTuJXWjMqB2n5POdot", "NGgDVvJhpCyddRCxf5O6", "v7dseD2N", "b08ux26", "fg5WsruxE6pK3fVhNLQH97P2VsWOQFn1", "RDjE3tUyFXCJEzmAXOjq2W6VFZ2zcAes", "Fn45yaemrdjcOolPakoXMsDmphHClKxa"};
    public final /* synthetic */ C7989FW A00;
    public final /* synthetic */ C73093u A01;

    public C9305az(C7989FW c7989fw, C73093u c73093u) {
        this.A00 = c7989fw;
        this.A01 = c73093u;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC73113w
    public final Object A4s(int i3) {
        C73073s compatInfo = this.A01.A00(i3);
        if (compatInfo == null) {
            return null;
        }
        return compatInfo.A0M();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC73113w
    public final List<Object> A63(String str, int i3) {
        List<C73073s> listA03 = this.A01.A03(str, i3);
        if (listA03 != null) {
            ArrayList arrayList = new ArrayList();
            int size = listA03.size();
            for (int i4 = 0; i4 < size; i4++) {
                C73073s c73073s = listA03.get(i4);
                String[] strArr = A02;
                if (strArr[5].charAt(23) != strArr[1].charAt(23)) {
                    String[] strArr2 = A02;
                    strArr2[5] = "3GGS2FgfxS9PdCMsSIgMeheOLZnf3MlZ";
                    strArr2[1] = "aJbfA8b3NLiXQBSk9lndmf25pj9B4jE7";
                    arrayList.add(c73073s.A0M());
                }
            }
            return arrayList;
        }
        if (A02[0].length() == 11) {
            String[] strArr3 = A02;
            strArr3[5] = "atS9tmOPh4Y1RWGDtCP1b0ECIDkAYM0P";
            strArr3[1] = "WZrNDLg8WSJodQHinSBZlHZp62izmcoM";
            return null;
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC73113w
    public final boolean AEQ(int i3, int i4, Bundle bundle) {
        return this.A01.A04(i3, i4, bundle);
    }
}
