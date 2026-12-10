package com.bytedance.adsdk.p085Sg.p092wN;

import android.util.JsonReader;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.NjR;
import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
class UZM {
    static NjR YFl(JsonReader jsonReader) throws IOException {
        String strNextString = null;
        NjR.YFl YFl = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "mm":
                    YFl = NjR.YFl.YFl(jsonReader.nextInt());
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new NjR(strNextString, YFl, zNextBoolean);
    }
}
