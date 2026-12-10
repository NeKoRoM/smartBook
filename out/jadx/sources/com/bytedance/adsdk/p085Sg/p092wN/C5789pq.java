package com.bytedance.adsdk.p085Sg.p092wN;

import android.graphics.PointF;
import android.util.JsonReader;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5749Sg;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5753vc;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.InterfaceC5748GA;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.C5741eT;
import java.io.IOException;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.wN.pq */
/* JADX INFO: loaded from: classes2.dex */
class C5789pq {
    static C5741eT YFl(JsonReader jsonReader, DSW dsw) throws IOException {
        String strNextString = null;
        InterfaceC5748GA<PointF, PointF> interfaceC5748GAM56434Sg = null;
        C5753vc c5753vcM56427tN = null;
        C5749Sg c5749SgYFl = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "p":
                    interfaceC5748GAM56434Sg = YFl.m56434Sg(jsonReader, dsw);
                    break;
                case "r":
                    c5749SgYFl = AlY.YFl(jsonReader, dsw);
                    break;
                case "s":
                    c5753vcM56427tN = AlY.m56427tN(jsonReader, dsw);
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new C5741eT(strNextString, interfaceC5748GAM56434Sg, c5753vcM56427tN, c5749SgYFl, zNextBoolean);
    }
}
