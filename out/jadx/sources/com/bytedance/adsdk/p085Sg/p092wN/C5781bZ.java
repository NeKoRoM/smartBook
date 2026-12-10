package com.bytedance.adsdk.p085Sg.p092wN;

import android.util.JsonReader;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.AlY;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.qsH;
import java.io.IOException;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.wN.bZ */
/* JADX INFO: loaded from: classes12.dex */
class C5781bZ {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    static qsH YFl(JsonReader jsonReader, DSW dsw) throws IOException {
        jsonReader.beginObject();
        qsH.YFl yFl = null;
        com.bytedance.adsdk.p085Sg.p088tN.YFl.qsH qshM56429wN = null;
        AlY alYM56426Sg = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "o":
                    alYM56426Sg = AlY.m56426Sg(jsonReader, dsw);
                    break;
                case "pt":
                    qshM56429wN = AlY.m56429wN(jsonReader, dsw);
                    break;
                case "inv":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "mode":
                    String strNextString = jsonReader.nextString();
                    strNextString.hashCode();
                    switch (strNextString) {
                        case "a":
                            yFl = qsH.YFl.MASK_MODE_ADD;
                            break;
                        case "i":
                            dsw.YFl("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            yFl = qsH.YFl.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            yFl = qsH.YFl.MASK_MODE_NONE;
                            break;
                        case "s":
                            yFl = qsH.YFl.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            yFl = qsH.YFl.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new qsH(yFl, qshM56429wN, alYM56426Sg, zNextBoolean);
    }
}
