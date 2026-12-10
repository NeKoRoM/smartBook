package com.bytedance.adsdk.p085Sg.p092wN;

import android.util.JsonReader;
import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.InterfaceC5745tN;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
class qsH {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x003d  */
    static InterfaceC5745tN YFl(JsonReader jsonReader, DSW dsw) throws IOException {
        InterfaceC5745tN interfaceC5745tNYFl;
        String strNextString;
        jsonReader.beginObject();
        byte b3 = 2;
        int iNextInt = 2;
        while (true) {
            interfaceC5745tNYFl = null;
            if (!jsonReader.hasNext()) {
                strNextString = null;
                break;
            }
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (!strNextName.equals(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D)) {
                if (strNextName.equals("ty")) {
                    strNextString = jsonReader.nextString();
                    break;
                }
                jsonReader.skipValue();
            } else {
                iNextInt = jsonReader.nextInt();
            }
        }
        if (strNextString == null) {
            return null;
        }
        switch (strNextString.hashCode()) {
            case 3239:
                if (!strNextString.equals("el")) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case 3270:
                if (!strNextString.equals("fl")) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case 3295:
                if (!strNextString.equals("gf")) {
                    b3 = -1;
                }
                break;
            case IronSourceConstants.BN_INSTANCE_RELOAD_NO_FILL /* 3307 */:
                if (!strNextString.equals("gr")) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case IronSourceConstants.BN_INSTANCE_BOUND /* 3308 */:
                if (!strNextString.equals("gs")) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case 3488:
                if (!strNextString.equals("mm")) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case 3633:
                if (!strNextString.equals(DownloadCommon.DOWNLOAD_REPORT_RETRY_COUNT)) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case 3634:
                if (!strNextString.equals("rd")) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case 3646:
                if (!strNextString.equals("rp")) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case 3669:
                if (!strNextString.equals(AbstractC16378b.JSON_KEY_SH)) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case 3679:
                if (!strNextString.equals("sr")) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case 3681:
                if (!strNextString.equals("st")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 3705:
                if (!strNextString.equals("tm")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 3710:
                if (!strNextString.equals("tr")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                interfaceC5745tNYFl = C5792vc.YFl(jsonReader, dsw, iNextInt);
                break;
            case 1:
                interfaceC5745tNYFl = C5785lu.YFl(jsonReader, dsw);
                break;
            case 2:
                interfaceC5745tNYFl = rkt.YFl(jsonReader, dsw);
                break;
            case 3:
                interfaceC5745tNYFl = C5786mB.YFl(jsonReader, dsw);
                break;
            case 4:
                interfaceC5745tNYFl = C5784lG.YFl(jsonReader, dsw);
                break;
            case 5:
                interfaceC5745tNYFl = UZM.YFl(jsonReader);
                dsw.YFl("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case 6:
                interfaceC5745tNYFl = C5789pq.YFl(jsonReader, dsw);
                break;
            case 7:
                interfaceC5745tNYFl = C5794zB.YFl(jsonReader, dsw);
                break;
            case 8:
                interfaceC5745tNYFl = C5787mn.YFl(jsonReader, dsw);
                break;
            case 9:
                interfaceC5745tNYFl = C5778UI.YFl(jsonReader, dsw);
                break;
            case 10:
                interfaceC5745tNYFl = C5783hQ.YFl(jsonReader, dsw, iNextInt);
                break;
            case 11:
                interfaceC5745tNYFl = C5780ZU.YFl(jsonReader, dsw);
                break;
            case 12:
                interfaceC5745tNYFl = BPI.YFl(jsonReader, dsw);
                break;
            case 13:
                interfaceC5745tNYFl = C5791tN.YFl(jsonReader, dsw);
                break;
        }
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        return interfaceC5745tNYFl;
    }
}
