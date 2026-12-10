package com.bytedance.adsdk.p085Sg.p092wN;

import android.util.JsonReader;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5749Sg;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.YoT;
import java.io.IOException;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.wN.mn */
/* JADX INFO: loaded from: classes.dex */
class C5787mn {
    static YoT YFl(JsonReader jsonReader, DSW dsw) throws IOException {
        String strNextString = null;
        C5749Sg c5749SgYFl = null;
        C5749Sg c5749SgYFl2 = null;
        com.bytedance.adsdk.p085Sg.p088tN.YFl.YoT yoTYFl = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "c":
                    c5749SgYFl = AlY.YFl(jsonReader, dsw, false);
                    break;
                case "o":
                    c5749SgYFl2 = AlY.YFl(jsonReader, dsw, false);
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "tr":
                    yoTYFl = C5791tN.YFl(jsonReader, dsw);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new YoT(strNextString, c5749SgYFl, c5749SgYFl2, yoTYFl, zNextBoolean);
    }
}
