package com.bytedance.adsdk.p085Sg.p092wN;

import android.graphics.PointF;
import android.util.JsonReader;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5753vc;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.InterfaceC5748GA;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.C5738Sg;
import java.io.IOException;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.wN.vc */
/* JADX INFO: loaded from: classes8.dex */
class C5792vc {
    static C5738Sg YFl(JsonReader jsonReader, DSW dsw, int i3) throws IOException {
        boolean z2 = i3 == 3;
        String strNextString = null;
        InterfaceC5748GA<PointF, PointF> interfaceC5748GAM56434Sg = null;
        C5753vc c5753vcM56427tN = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "d":
                    if (jsonReader.nextInt() != 3) {
                        z2 = false;
                        break;
                    } else {
                        z2 = true;
                        break;
                    }
                    break;
                case "p":
                    interfaceC5748GAM56434Sg = YFl.m56434Sg(jsonReader, dsw);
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
        return new C5738Sg(strNextString, interfaceC5748GAM56434Sg, c5753vcM56427tN, z2, zNextBoolean);
    }
}
