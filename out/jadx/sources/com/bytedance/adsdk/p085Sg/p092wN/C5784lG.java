package com.bytedance.adsdk.p085Sg.p092wN;

import android.util.JsonReader;
import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.DSW.YFl;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.AlY;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5749Sg;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5752tN;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5753vc;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.C5746vc;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.Wwa;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.BuildConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.wN.lG */
/* JADX INFO: loaded from: classes13.dex */
class C5784lG {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0034  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    static C5746vc YFl(JsonReader jsonReader, DSW dsw) throws IOException {
        byte b3;
        com.bytedance.adsdk.p085Sg.p088tN.p089Sg.DSW dsw2;
        int i3 = 1;
        ArrayList arrayList = new ArrayList();
        String strNextString = null;
        com.bytedance.adsdk.p085Sg.p088tN.p089Sg.DSW dsw3 = null;
        C5752tN c5752tNYFl = null;
        C5753vc c5753vcM56427tN = null;
        C5753vc c5753vcM56427tN2 = null;
        C5749Sg c5749SgYFl = null;
        Wwa.YFl yFl = null;
        Wwa.EnumC5740Sg enumC5740Sg = null;
        float fNextDouble = 0.0f;
        C5749Sg c5749Sg = null;
        boolean zNextBoolean = false;
        AlY alYM56426Sg = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName.hashCode()) {
                case 100:
                    if (!strNextName.equals(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D)) {
                        b3 = -1;
                    } else {
                        b3 = 0;
                    }
                    break;
                case 101:
                    if (!strNextName.equals("e")) {
                        b3 = -1;
                    } else {
                        b3 = 1;
                    }
                    break;
                case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS /* 103 */:
                    if (!strNextName.equals("g")) {
                        b3 = -1;
                    } else {
                        b3 = 2;
                    }
                    break;
                case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL /* 111 */:
                    if (!strNextName.equals("o")) {
                        b3 = -1;
                    } else {
                        b3 = 3;
                    }
                    break;
                case BuildConfig.API_LEVEL /* 115 */:
                    if (!strNextName.equals("s")) {
                        b3 = -1;
                    } else {
                        b3 = 4;
                    }
                    break;
                case 116:
                    if (!strNextName.equals("t")) {
                        b3 = -1;
                    } else {
                        b3 = 5;
                    }
                    break;
                case 119:
                    if (!strNextName.equals("w")) {
                        b3 = -1;
                    } else {
                        b3 = 6;
                    }
                    break;
                case 3324:
                    if (!strNextName.equals("hd")) {
                        b3 = -1;
                    } else {
                        b3 = 7;
                    }
                    break;
                case 3447:
                    if (!strNextName.equals("lc")) {
                        b3 = -1;
                    } else {
                        b3 = 8;
                    }
                    break;
                case 3454:
                    if (!strNextName.equals("lj")) {
                        b3 = -1;
                    } else {
                        b3 = 9;
                    }
                    break;
                case 3487:
                    if (!strNextName.equals("ml")) {
                        b3 = -1;
                    } else {
                        b3 = 10;
                    }
                    break;
                case 3519:
                    if (!strNextName.equals("nm")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52493VT;
                    }
                    break;
                default:
                    b3 = -1;
                    break;
            }
            switch (b3) {
                case 0:
                    dsw2 = dsw3;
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
                        if (strNextString2.equals("o")) {
                            c5749Sg = c5749SgYFl2;
                        } else if (strNextString2.equals(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D) || strNextString2.equals("g")) {
                            dsw.YFl(true);
                            arrayList.add(c5749SgYFl2);
                        }
                    }
                    jsonReader.endArray();
                    if (arrayList.size() == 1) {
                        arrayList.add(arrayList.get(0));
                    }
                    dsw3 = dsw2;
                    i3 = 1;
                    break;
                case 1:
                    c5753vcM56427tN2 = AlY.m56427tN(jsonReader, dsw);
                    break;
                case 2:
                    jsonReader.beginObject();
                    int iNextInt = -1;
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        strNextName3.hashCode();
                        if (strNextName3.equals(CampaignEx.JSON_KEY_AD_K)) {
                            c5752tNYFl = AlY.YFl(jsonReader, dsw, iNextInt);
                        } else if (strNextName3.equals(TtmlNode.TAG_P)) {
                            iNextInt = jsonReader.nextInt();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    dsw3 = dsw3;
                    break;
                case 3:
                    alYM56426Sg = AlY.m56426Sg(jsonReader, dsw);
                    break;
                case 4:
                    c5753vcM56427tN = AlY.m56427tN(jsonReader, dsw);
                    break;
                case 5:
                    dsw3 = jsonReader.nextInt() == i3 ? com.bytedance.adsdk.p085Sg.p088tN.p089Sg.DSW.LINEAR : com.bytedance.adsdk.p085Sg.p088tN.p089Sg.DSW.RADIAL;
                    break;
                case 6:
                    c5749SgYFl = AlY.YFl(jsonReader, dsw);
                    break;
                case 7:
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case 8:
                    yFl = Wwa.YFl.values()[jsonReader.nextInt() - i3];
                    break;
                case 9:
                    enumC5740Sg = Wwa.EnumC5740Sg.values()[jsonReader.nextInt() - i3];
                    break;
                case 10:
                    fNextDouble = (float) jsonReader.nextDouble();
                    dsw3 = dsw3;
                    break;
                case 11:
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    dsw2 = dsw3;
                    dsw3 = dsw2;
                    i3 = 1;
                    break;
            }
        }
        return new C5746vc(strNextString, dsw3, c5752tNYFl, alYM56426Sg == null ? new AlY(Collections.singletonList(new YFl(100))) : alYM56426Sg, c5753vcM56427tN, c5753vcM56427tN2, c5749SgYFl, yFl, enumC5740Sg, fNextDouble, arrayList, c5749Sg, zNextBoolean);
    }
}
