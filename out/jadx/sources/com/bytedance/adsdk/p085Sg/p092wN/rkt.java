package com.bytedance.adsdk.p085Sg.p092wN;

import android.graphics.Path;
import android.util.JsonReader;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.DSW.YFl;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.AlY;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5752tN;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5753vc;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.C5747wN;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: loaded from: classes13.dex */
class rkt {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    static C5747wN YFl(JsonReader jsonReader, DSW dsw) throws IOException {
        AlY alYM56426Sg = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strNextString = null;
        com.bytedance.adsdk.p085Sg.p088tN.p089Sg.DSW dsw2 = null;
        C5752tN c5752tNYFl = null;
        C5753vc c5753vcM56427tN = null;
        C5753vc c5753vcM56427tN2 = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "e":
                    c5753vcM56427tN2 = AlY.m56427tN(jsonReader, dsw);
                    break;
                case "g":
                    jsonReader.beginObject();
                    int iNextInt = -1;
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.hashCode();
                        if (strNextName2.equals(CampaignEx.JSON_KEY_AD_K)) {
                            c5752tNYFl = AlY.YFl(jsonReader, dsw, iNextInt);
                        } else if (strNextName2.equals(TtmlNode.TAG_P)) {
                            iNextInt = jsonReader.nextInt();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    break;
                case "o":
                    alYM56426Sg = AlY.m56426Sg(jsonReader, dsw);
                    break;
                case "r":
                    fillType = jsonReader.nextInt() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case "s":
                    c5753vcM56427tN = AlY.m56427tN(jsonReader, dsw);
                    break;
                case "t":
                    dsw2 = jsonReader.nextInt() == 1 ? com.bytedance.adsdk.p085Sg.p088tN.p089Sg.DSW.LINEAR : com.bytedance.adsdk.p085Sg.p088tN.p089Sg.DSW.RADIAL;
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
        return new C5747wN(strNextString, dsw2, fillType, c5752tNYFl, alYM56426Sg == null ? new AlY(Collections.singletonList(new YFl(100))) : alYM56426Sg, c5753vcM56427tN, c5753vcM56427tN2, null, null, zNextBoolean);
    }
}
