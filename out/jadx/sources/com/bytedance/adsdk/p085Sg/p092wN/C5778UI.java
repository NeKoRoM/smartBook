package com.bytedance.adsdk.p085Sg.p092wN;

import android.util.JsonReader;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.qsH;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.C5742lG;
import java.io.IOException;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.wN.UI */
/* JADX INFO: loaded from: classes9.dex */
class C5778UI {
    static C5742lG YFl(JsonReader jsonReader, DSW dsw) throws IOException {
        String strNextString = null;
        qsH qshM56429wN = null;
        int iNextInt = 0;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "ks":
                    qshM56429wN = AlY.m56429wN(jsonReader, dsw);
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "ind":
                    iNextInt = jsonReader.nextInt();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new C5742lG(strNextString, iNextInt, qshM56429wN, zNextBoolean);
    }
}
