package com.bytedance.adsdk.p085Sg.p092wN;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5749Sg;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5754wN;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.InterfaceC5748GA;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.NjR;
import com.bytedance.adsdk.p085Sg.p091vc.C5770vc;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class YFl {
    /* JADX INFO: renamed from: Sg */
    static InterfaceC5748GA<PointF, PointF> m56434Sg(JsonReader jsonReader, DSW dsw) throws IOException {
        jsonReader.beginObject();
        C5754wN c5754wNYFl = null;
        C5749Sg c5749SgYFl = null;
        C5749Sg c5749SgYFl2 = null;
        boolean z2 = false;
        while (jsonReader.peek() != JsonToken.END_OBJECT) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "k":
                    c5754wNYFl = YFl(jsonReader, dsw);
                    break;
                case "x":
                    if (jsonReader.peek() != JsonToken.STRING) {
                        c5749SgYFl = AlY.YFl(jsonReader, dsw);
                        break;
                    } else {
                        z2 = true;
                        jsonReader.skipValue();
                        break;
                    }
                    break;
                case "y":
                    if (jsonReader.peek() != JsonToken.STRING) {
                        c5749SgYFl2 = AlY.YFl(jsonReader, dsw);
                        break;
                    } else {
                        z2 = true;
                        jsonReader.skipValue();
                        break;
                    }
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (z2) {
            dsw.YFl("Lottie doesn't support expressions.");
        }
        return c5754wNYFl != null ? c5754wNYFl : new NjR(c5749SgYFl, c5749SgYFl2);
    }

    public static C5754wN YFl(JsonReader jsonReader, DSW dsw) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                arrayList.add(C5779YI.YFl(jsonReader, dsw));
            }
            jsonReader.endArray();
            wXo.YFl(arrayList);
        } else {
            arrayList.add(new com.bytedance.adsdk.p085Sg.DSW.YFl(C5790qO.m56441Sg(jsonReader, C5770vc.YFl())));
        }
        return new C5754wN(arrayList);
    }
}
