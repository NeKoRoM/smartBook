package com.bytedance.adsdk.p085Sg.p092wN;

import android.util.JsonReader;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5749Sg;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.YFl;
import java.io.IOException;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.wN.eT */
/* JADX INFO: loaded from: classes2.dex */
public class C5782eT {
    private C5749Sg AlY;

    /* JADX INFO: renamed from: Sg */
    private C5749Sg f63372Sg;
    private YFl YFl;

    /* JADX INFO: renamed from: tN */
    private C5749Sg f63373tN;

    /* JADX INFO: renamed from: wN */
    private C5749Sg f63374wN;

    /* JADX INFO: renamed from: Sg */
    private void m56436Sg(JsonReader jsonReader, DSW dsw) throws IOException {
        jsonReader.beginObject();
        String strNextString = "";
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("v")) {
                strNextString.hashCode();
                switch (strNextString) {
                    case "Distance":
                        this.AlY = AlY.YFl(jsonReader, dsw);
                        break;
                    case "Opacity":
                        this.f63372Sg = AlY.YFl(jsonReader, dsw, false);
                        break;
                    case "Direction":
                        this.f63373tN = AlY.YFl(jsonReader, dsw, false);
                        break;
                    case "Shadow Color":
                        this.YFl = AlY.DSW(jsonReader, dsw);
                        break;
                    case "Softness":
                        this.f63374wN = AlY.YFl(jsonReader, dsw);
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            } else if (strNextName.equals("nm")) {
                strNextString = jsonReader.nextString();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
    }

    C5788nc YFl(JsonReader jsonReader, DSW dsw) throws IOException {
        C5749Sg c5749Sg;
        C5749Sg c5749Sg2;
        C5749Sg c5749Sg3;
        C5749Sg c5749Sg4;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("ef")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    m56436Sg(jsonReader, dsw);
                }
                jsonReader.endArray();
            } else {
                jsonReader.skipValue();
            }
        }
        YFl yFl = this.YFl;
        if (yFl == null || (c5749Sg = this.f63372Sg) == null || (c5749Sg2 = this.f63373tN) == null || (c5749Sg3 = this.AlY) == null || (c5749Sg4 = this.f63374wN) == null) {
            return null;
        }
        return new C5788nc(yFl, c5749Sg, c5749Sg2, c5749Sg3, c5749Sg4);
    }
}
