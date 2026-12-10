package com.bytedance.adsdk.p085Sg.p092wN;

import android.util.JsonReader;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.YFl;
import java.io.IOException;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.wN.wN */
/* JADX INFO: loaded from: classes2.dex */
class C5793wN {
    /* JADX INFO: renamed from: Sg */
    private static YFl m56446Sg(JsonReader jsonReader, DSW dsw) throws IOException {
        jsonReader.beginObject();
        YFl yFl = null;
        while (true) {
            boolean z2 = false;
            while (true) {
                if (!jsonReader.hasNext()) {
                    jsonReader.endObject();
                    return yFl;
                }
                String strNextName = jsonReader.nextName();
                strNextName.hashCode();
                if (strNextName.equals("v")) {
                    if (z2) {
                        yFl = new YFl(AlY.YFl(jsonReader, dsw));
                    } else {
                        jsonReader.skipValue();
                    }
                } else if (!strNextName.equals("ty")) {
                    jsonReader.skipValue();
                } else if (jsonReader.nextInt() == 0) {
                    z2 = true;
                }
            }
        }
    }

    static YFl YFl(JsonReader jsonReader, DSW dsw) throws IOException {
        YFl yFl = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("ef")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    YFl yFlM56446Sg = m56446Sg(jsonReader, dsw);
                    if (yFlM56446Sg != null) {
                        yFl = yFlM56446Sg;
                    }
                }
                jsonReader.endArray();
            } else {
                jsonReader.skipValue();
            }
        }
        return yFl;
    }
}
