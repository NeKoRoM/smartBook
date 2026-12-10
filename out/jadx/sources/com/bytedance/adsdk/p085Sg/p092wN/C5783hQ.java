package com.bytedance.adsdk.p085Sg.p092wN;

import android.graphics.PointF;
import android.util.JsonReader;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5749Sg;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.InterfaceC5748GA;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.C5743nc;
import java.io.IOException;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.wN.hQ */
/* JADX INFO: loaded from: classes7.dex */
class C5783hQ {
    static C5743nc YFl(JsonReader jsonReader, DSW dsw, int i3) throws IOException {
        boolean z2 = i3 == 3;
        String strNextString = null;
        C5743nc.YFl YFl = null;
        C5749Sg c5749SgYFl = null;
        InterfaceC5748GA<PointF, PointF> interfaceC5748GAM56434Sg = null;
        C5749Sg c5749SgYFl2 = null;
        C5749Sg c5749SgYFl3 = null;
        C5749Sg c5749SgYFl4 = null;
        C5749Sg c5749SgYFl5 = null;
        C5749Sg c5749SgYFl6 = null;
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
                case "r":
                    c5749SgYFl2 = AlY.YFl(jsonReader, dsw, false);
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "ir":
                    c5749SgYFl3 = AlY.YFl(jsonReader, dsw);
                    break;
                case "is":
                    c5749SgYFl5 = AlY.YFl(jsonReader, dsw, false);
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "or":
                    c5749SgYFl4 = AlY.YFl(jsonReader, dsw);
                    break;
                case "os":
                    c5749SgYFl6 = AlY.YFl(jsonReader, dsw, false);
                    break;
                case "pt":
                    c5749SgYFl = AlY.YFl(jsonReader, dsw, false);
                    break;
                case "sy":
                    YFl = C5743nc.YFl.YFl(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new C5743nc(strNextString, YFl, c5749SgYFl, interfaceC5748GAM56434Sg, c5749SgYFl2, c5749SgYFl3, c5749SgYFl4, c5749SgYFl5, c5749SgYFl6, zNextBoolean, z2);
    }
}
