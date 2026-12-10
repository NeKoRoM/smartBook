package com.bytedance.adsdk.p085Sg.p092wN;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.DSW.C5676tN;
import com.bytedance.adsdk.p085Sg.DSW.YFl;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.AlY;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5749Sg;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5754wN;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.InterfaceC5748GA;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.NjR;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.YoT;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.wN.tN */
/* JADX INFO: loaded from: classes10.dex */
public class C5791tN {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Sg */
    private static boolean m56444Sg(C5749Sg c5749Sg) {
        if (c5749Sg != null) {
            return c5749Sg.mo56335Sg() && ((Float) ((YFl) c5749Sg.mo56336tN().get(0)).YFl).floatValue() == 0.0f;
        }
        return true;
    }

    public static YoT YFl(JsonReader jsonReader, DSW dsw) throws IOException {
        boolean z2 = jsonReader.peek() == JsonToken.BEGIN_OBJECT;
        if (z2) {
            jsonReader.beginObject();
        }
        C5749Sg c5749Sg = null;
        C5754wN c5754wNYFl = null;
        InterfaceC5748GA<PointF, PointF> interfaceC5748GAM56434Sg = null;
        com.bytedance.adsdk.p085Sg.p088tN.YFl.DSW dswAlY = null;
        C5749Sg c5749SgYFl = null;
        C5749Sg c5749SgYFl2 = null;
        AlY alYM56426Sg = null;
        C5749Sg c5749SgYFl3 = null;
        C5749Sg c5749SgYFl4 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "a":
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.hashCode();
                        if (strNextName2.equals(CampaignEx.JSON_KEY_AD_K)) {
                            c5754wNYFl = YFl.YFl(jsonReader, dsw);
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    continue;
                    break;
                case "o":
                    alYM56426Sg = AlY.m56426Sg(jsonReader, dsw);
                    continue;
                    break;
                case "p":
                    interfaceC5748GAM56434Sg = YFl.m56434Sg(jsonReader, dsw);
                    continue;
                    break;
                case "r":
                    break;
                case "s":
                    dswAlY = AlY.AlY(jsonReader, dsw);
                    continue;
                    break;
                case "eo":
                    c5749SgYFl4 = AlY.YFl(jsonReader, dsw, false);
                    continue;
                    break;
                case "rz":
                    dsw.YFl("Lottie doesn't support 3D layers.");
                    break;
                case "sa":
                    c5749SgYFl2 = AlY.YFl(jsonReader, dsw, false);
                    continue;
                    break;
                case "sk":
                    c5749SgYFl = AlY.YFl(jsonReader, dsw, false);
                    continue;
                    break;
                case "so":
                    c5749SgYFl3 = AlY.YFl(jsonReader, dsw, false);
                    continue;
                    break;
                default:
                    jsonReader.skipValue();
                    continue;
                    break;
            }
            C5749Sg c5749SgYFl5 = AlY.YFl(jsonReader, dsw, false);
            if (c5749SgYFl5.mo56336tN().isEmpty()) {
                c5749SgYFl5.mo56336tN().add(new YFl(dsw, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(dsw.DSW())));
            } else if (((YFl) c5749SgYFl5.mo56336tN().get(0)).YFl == 0) {
                c5749SgYFl5.mo56336tN().set(0, new YFl(dsw, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(dsw.DSW())));
            }
            c5749Sg = c5749SgYFl5;
        }
        if (z2) {
            jsonReader.endObject();
        }
        C5754wN c5754wN = YFl(c5754wNYFl) ? null : c5754wNYFl;
        if (YFl(interfaceC5748GAM56434Sg)) {
            interfaceC5748GAM56434Sg = null;
        }
        return new YoT(c5754wN, interfaceC5748GAM56434Sg, YFl(dswAlY) ? null : dswAlY, YFl(c5749Sg) ? null : c5749Sg, alYM56426Sg, c5749SgYFl3, c5749SgYFl4, m56444Sg(c5749SgYFl) ? null : c5749SgYFl, m56445tN(c5749SgYFl2) ? null : c5749SgYFl2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean YFl(com.bytedance.adsdk.p085Sg.p088tN.YFl.DSW dsw) {
        if (dsw != null) {
            return dsw.mo56335Sg() && ((C5676tN) ((YFl) dsw.mo56336tN().get(0)).YFl).m56158Sg(1.0f, 1.0f);
        }
        return true;
    }

    private static boolean YFl(InterfaceC5748GA<PointF, PointF> interfaceC5748GA) {
        if (interfaceC5748GA != null) {
            return !(interfaceC5748GA instanceof NjR) && interfaceC5748GA.mo56335Sg() && interfaceC5748GA.mo56336tN().get(0).YFl.equals(0.0f, 0.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean YFl(C5749Sg c5749Sg) {
        if (c5749Sg != null) {
            return c5749Sg.mo56335Sg() && ((Float) ((YFl) c5749Sg.mo56336tN().get(0)).YFl).floatValue() == 0.0f;
        }
        return true;
    }

    private static boolean YFl(C5754wN c5754wN) {
        if (c5754wN != null) {
            return c5754wN.mo56335Sg() && c5754wN.mo56336tN().get(0).YFl.equals(0.0f, 0.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: tN */
    private static boolean m56445tN(C5749Sg c5749Sg) {
        if (c5749Sg != null) {
            return c5749Sg.mo56335Sg() && ((Float) ((YFl) c5749Sg.mo56336tN().get(0)).YFl).floatValue() == 0.0f;
        }
        return true;
    }
}
