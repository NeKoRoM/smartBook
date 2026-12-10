package com.bytedance.adsdk.p085Sg.p092wN;

import android.util.JsonReader;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5749Sg;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5750eT;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.YFl;
import java.io.IOException;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.wN.Sg */
/* JADX INFO: loaded from: classes3.dex */
public class C5777Sg {
    /* JADX INFO: renamed from: Sg */
    private static C5750eT m56431Sg(JsonReader jsonReader, DSW dsw) throws IOException {
        jsonReader.beginObject();
        YFl yFlDSW = null;
        YFl yFlDSW2 = null;
        C5749Sg c5749SgYFl = null;
        C5749Sg c5749SgYFl2 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "t":
                    c5749SgYFl2 = AlY.YFl(jsonReader, dsw);
                    break;
                case "fc":
                    yFlDSW = AlY.DSW(jsonReader, dsw);
                    break;
                case "sc":
                    yFlDSW2 = AlY.DSW(jsonReader, dsw);
                    break;
                case "sw":
                    c5749SgYFl = AlY.YFl(jsonReader, dsw);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new C5750eT(yFlDSW, yFlDSW2, c5749SgYFl, c5749SgYFl2);
    }

    public static C5750eT YFl(JsonReader jsonReader, DSW dsw) throws IOException {
        jsonReader.beginObject();
        C5750eT c5750eTM56431Sg = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("a")) {
                c5750eTM56431Sg = m56431Sg(jsonReader, dsw);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return c5750eTM56431Sg == null ? new C5750eT(null, null, null, null) : c5750eTM56431Sg;
    }
}
