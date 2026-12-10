package com.bytedance.sdk.openadsdk.core.qsH;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.C6717nc;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class qsH extends com.bytedance.sdk.openadsdk.core.p165Sg.YFl {
    public qsH(@NonNull Context context, @NonNull com.bytedance.sdk.openadsdk.core.model.Wwa wwa, @NonNull String str, int i3) {
        super(context, wwa, str, i3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg
    protected C6717nc YFl(float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, long j3, long j4, View view, View view2, String str, float f7, int i3, float f8, int i4, JSONObject jSONObject, JSONObject jSONObject2) {
        float f9;
        float f10;
        float f11;
        float fM60090tN;
        int i5;
        int i6;
        long j5;
        long j6;
        char c3;
        char c4;
        int iM60090tN;
        int iM60090tN2;
        int[] iArrYFl = C6957GS.YFl(view);
        int i7 = 0;
        if (iArrYFl == null || iArrYFl.length != 2) {
            f9 = f3;
            f10 = f4;
            f11 = f5;
            fM60090tN = f6;
            i5 = 0;
            i6 = 0;
        } else {
            i5 = iArrYFl[0];
            i6 = iArrYFl[1];
            if (this.aIu == 0) {
                float fM60090tN2 = (C6957GS.m60090tN(this.AlY, f3) + i5) - 0.5f;
                float fM60090tN3 = (C6957GS.m60090tN(this.AlY, f4) + i6) - 0.5f;
                float fM60090tN4 = (C6957GS.m60090tN(this.AlY, f5) + i5) - 0.5f;
                fM60090tN = (C6957GS.m60090tN(this.AlY, f6) + i6) - 0.5f;
                f11 = fM60090tN4;
                f9 = fM60090tN2;
                f10 = fM60090tN3;
            } else {
                f9 = f3;
                f10 = f4;
                f11 = f5;
                fM60090tN = f6;
            }
        }
        int[] iArrYFl2 = new int[2];
        int[] iArrM60093tN = new int[2];
        com.bytedance.sdk.openadsdk.core.model.pDU pdu = this.f66293wN;
        if (pdu != null) {
            j5 = pdu.f66761wN;
            j6 = pdu.f66760vc;
            if (this.aIu == 0) {
                iArrYFl2[0] = C6957GS.m60090tN(this.AlY, pdu.DSW) + i5;
                iArrYFl2[1] = C6957GS.m60090tN(this.AlY, this.f66293wN.qsH) + i6;
                iM60090tN = C6957GS.m60090tN(this.AlY, this.f66293wN.NjR);
                iM60090tN2 = C6957GS.m60090tN(this.AlY, this.f66293wN.f66758nc);
                c3 = 0;
                c4 = 1;
            } else {
                c3 = 0;
                iArrYFl2[0] = pdu.DSW;
                c4 = 1;
                iArrYFl2[1] = pdu.qsH;
                iM60090tN = pdu.NjR;
                iM60090tN2 = pdu.f66758nc;
            }
            iArrM60093tN[c3] = iM60090tN;
            iArrM60093tN[c4] = iM60090tN2;
            if (iM60090tN == 0 && iM60090tN2 == 0 && view2 != null) {
                iArrYFl2 = C6957GS.YFl(view2);
                iArrM60093tN = C6957GS.m60093tN(view2);
            }
            i7 = 0;
        } else {
            j5 = j3;
            j6 = j4;
        }
        this.aIu = i7;
        return new C6717nc.YFl().m59446vc(f9).m59448wN(f10).AlY(f11).m59443tN(fM60090tN).m59440Sg(j5).YFl(j6).m59442Sg(iArrYFl).YFl(iArrYFl2).m59445tN(C6957GS.m60093tN(view)).AlY(iArrM60093tN).AlY(this.f66301Ga).m59449wN(this.dXO).m59447vc(this.Cfr).m59439Sg(com.bytedance.sdk.openadsdk.core.NjR.m58904Sg().YFl() ? 1 : 2).YFl(sparseArray).YFl(str).YFl(f7).m59444tN(i3).m59438Sg(f8).YFl(i4).YFl(jSONObject).m59441Sg(jSONObject2).YFl();
    }

    public void YFl(com.bytedance.sdk.openadsdk.core.model.pDU pdu) {
        this.f66293wN = pdu;
    }
}
