package com.bytedance.adsdk.p085Sg.p092wN;

import android.util.JsonReader;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.AlY;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5749Sg;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.YFl;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.Wwa;
import com.json.C13832nb;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.wN.ZU */
/* JADX INFO: loaded from: classes13.dex */
class C5780ZU {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:70:0x011b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0029  */
    static Wwa YFl(JsonReader jsonReader, DSW dsw) throws IOException {
        String str;
        ArrayList arrayList = new ArrayList();
        String strNextString = null;
        C5749Sg c5749Sg = null;
        YFl yFlDSW = null;
        C5749Sg c5749SgYFl = null;
        Wwa.YFl yFl = null;
        Wwa.EnumC5740Sg enumC5740Sg = null;
        float fNextDouble = 0.0f;
        boolean zNextBoolean = false;
        AlY alYM56426Sg = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "c":
                    yFlDSW = AlY.DSW(jsonReader, dsw);
                    break;
                case "d":
                    str = strNextString;
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        C5749Sg c5749SgYFl2 = null;
                        String strNextString2 = null;
                        while (jsonReader.hasNext()) {
                            String strNextName2 = jsonReader.nextName();
                            strNextName2.hashCode();
                            if (strNextName2.equals(C13832nb.f102296q)) {
                                strNextString2 = jsonReader.nextString();
                            } else if (strNextName2.equals("v")) {
                                c5749SgYFl2 = AlY.YFl(jsonReader, dsw);
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                        strNextString2.hashCode();
                        switch (strNextString2) {
                            case "d":
                            case "g":
                                dsw.YFl(true);
                                arrayList.add(c5749SgYFl2);
                                break;
                            case "o":
                                c5749Sg = c5749SgYFl2;
                                break;
                        }
                    }
                    jsonReader.endArray();
                    if (arrayList.size() == 1) {
                        arrayList.add(arrayList.get(0));
                    }
                    strNextString = str;
                    break;
                case "o":
                    alYM56426Sg = AlY.m56426Sg(jsonReader, dsw);
                    break;
                case "w":
                    c5749SgYFl = AlY.YFl(jsonReader, dsw);
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "lc":
                    str = strNextString;
                    yFl = Wwa.YFl.values()[jsonReader.nextInt() - 1];
                    strNextString = str;
                    break;
                case "lj":
                    str = strNextString;
                    enumC5740Sg = Wwa.EnumC5740Sg.values()[jsonReader.nextInt() - 1];
                    strNextString = str;
                    break;
                case "ml":
                    str = strNextString;
                    fNextDouble = (float) jsonReader.nextDouble();
                    strNextString = str;
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    str = strNextString;
                    strNextString = str;
                    break;
            }
        }
        return new Wwa(strNextString, c5749Sg, arrayList, yFlDSW, alYM56426Sg == null ? new AlY(Collections.singletonList(new com.bytedance.adsdk.p085Sg.DSW.YFl(100))) : alYM56426Sg, c5749SgYFl, yFl, enumC5740Sg, fNextDouble, zNextBoolean);
    }
}
