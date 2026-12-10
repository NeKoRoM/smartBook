package com.bytedance.adsdk.p085Sg.p092wN;

import android.util.JsonReader;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5749Sg;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.C5744qO;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
class BPI {
    static C5744qO YFl(JsonReader jsonReader, DSW dsw) throws IOException {
        String strNextString = null;
        C5744qO.YFl YFl = null;
        C5749Sg c5749SgYFl = null;
        C5749Sg c5749SgYFl2 = null;
        C5749Sg c5749SgYFl3 = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "e":
                    c5749SgYFl2 = AlY.YFl(jsonReader, dsw, false);
                    break;
                case "m":
                    YFl = C5744qO.YFl.YFl(jsonReader.nextInt());
                    break;
                case "o":
                    c5749SgYFl3 = AlY.YFl(jsonReader, dsw, false);
                    break;
                case "s":
                    c5749SgYFl = AlY.YFl(jsonReader, dsw, false);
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
        return new C5744qO(strNextString, YFl, c5749SgYFl, c5749SgYFl2, c5749SgYFl3, zNextBoolean);
    }
}
