package com.bytedance.adsdk.p085Sg.p092wN;

import android.graphics.Color;
import android.graphics.Rect;
import android.util.JsonReader;
import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5749Sg;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5750eT;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5751nc;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.YoT;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.InterfaceC5745tN;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.YFl;
import com.bytedance.adsdk.p085Sg.p088tN.p090tN.C5764wN;
import com.bytedance.adsdk.p085Sg.p091vc.C5770vc;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.wN.Ne */
/* JADX INFO: loaded from: classes10.dex */
public class C5776Ne {

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.wN.Ne$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] YFl;

        static {
            int[] iArr = new int[C5764wN.Sg.values().length];
            YFl = iArr;
            try {
                iArr[C5764wN.Sg.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                YFl[C5764wN.Sg.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static C5764wN YFl(JsonReader jsonReader, DSW dsw) throws IOException {
        int i3 = 2;
        int i4 = 1;
        C5764wN.Sg sg = C5764wN.Sg.NONE;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        jsonReader.beginObject();
        long jNextInt = 0;
        boolean z2 = false;
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        C5764wN.Sg sg2 = sg;
        String strNextString = null;
        YoT yoTYFl = null;
        C5751nc c5751ncM56428vc = null;
        C5750eT c5750eTYFl = null;
        C5749Sg c5749SgYFl = null;
        YFl YFl = null;
        C5788nc c5788ncYFl = null;
        long jNextInt2 = -1;
        float fNextDouble = 0.0f;
        int iNextInt = 0;
        int iNextInt2 = 0;
        int color = 0;
        float fNextDouble2 = 1.0f;
        float fNextDouble3 = 0.0f;
        float fNextDouble4 = 0.0f;
        float fNextDouble5 = 0.0f;
        boolean zNextBoolean = false;
        float fDSW = 0.0f;
        C5764wN.YFl yFl = null;
        String strNextString2 = "UNSET";
        String strNextString3 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            byte b3 = -1;
            switch (strNextName.hashCode()) {
                case -995424086:
                    if (strNextName.equals("parent")) {
                        b3 = 0;
                    }
                    break;
                case -903568142:
                    if (strNextName.equals("shapes")) {
                        b3 = 1;
                    }
                    break;
                case 104:
                    if (strNextName.equals("h")) {
                        b3 = 2;
                    }
                    break;
                case 116:
                    if (strNextName.equals("t")) {
                        b3 = 3;
                    }
                    break;
                case 119:
                    if (strNextName.equals("w")) {
                        b3 = 4;
                    }
                    break;
                case 3177:
                    if (strNextName.equals("cl")) {
                        b3 = 5;
                    }
                    break;
                case 3233:
                    if (strNextName.equals("ef")) {
                        b3 = 6;
                    }
                    break;
                case 3324:
                    if (strNextName.equals("hd")) {
                        b3 = 7;
                    }
                    break;
                case 3367:
                    if (strNextName.equals("ip")) {
                        b3 = 8;
                    }
                    break;
                case 3432:
                    if (strNextName.equals("ks")) {
                        b3 = 9;
                    }
                    break;
                case 3519:
                    if (strNextName.equals("nm")) {
                        b3 = 10;
                    }
                    break;
                case 3553:
                    if (strNextName.equals("op")) {
                        b3 = Ascii.f52493VT;
                    }
                    break;
                case 3664:
                    if (strNextName.equals("sc")) {
                        b3 = Ascii.f52482FF;
                    }
                    break;
                case 3669:
                    if (strNextName.equals(AbstractC16378b.JSON_KEY_SH)) {
                        b3 = Ascii.f52480CR;
                    }
                    break;
                case 3679:
                    if (strNextName.equals("sr")) {
                        b3 = Ascii.f52490SO;
                    }
                    break;
                case 3681:
                    if (strNextName.equals("st")) {
                        b3 = Ascii.f52489SI;
                    }
                    break;
                case 3684:
                    if (strNextName.equals("sw")) {
                        b3 = Ascii.DLE;
                    }
                    break;
                case 3705:
                    if (strNextName.equals("tm")) {
                        b3 = 17;
                    }
                    break;
                case 3712:
                    if (strNextName.equals(TtmlNode.TAG_TT)) {
                        b3 = Ascii.DC2;
                    }
                    break;
                case 3717:
                    if (strNextName.equals("ty")) {
                        b3 = 19;
                    }
                    break;
                case 104415:
                    if (strNextName.equals("ind")) {
                        b3 = Ascii.DC4;
                    }
                    break;
                case 108390670:
                    if (strNextName.equals("refId")) {
                        b3 = Ascii.NAK;
                    }
                    break;
                case 1441620890:
                    if (strNextName.equals("masksProperties")) {
                        b3 = Ascii.SYN;
                    }
                    break;
            }
            switch (b3) {
                case 0:
                    jNextInt2 = jsonReader.nextInt();
                    i3 = 2;
                    i4 = 1;
                    z2 = false;
                    break;
                case 1:
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        InterfaceC5745tN interfaceC5745tNYFl = qsH.YFl(jsonReader, dsw);
                        if (interfaceC5745tNYFl != null) {
                            arrayList2.add(interfaceC5745tNYFl);
                        }
                    }
                    jsonReader.endArray();
                    i3 = 2;
                    i4 = 1;
                    z2 = false;
                    break;
                case 2:
                    fNextDouble5 = (float) (jsonReader.nextDouble() * ((double) C5770vc.YFl()));
                    i3 = 2;
                    i4 = 1;
                    z2 = false;
                    break;
                case 3:
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.hashCode();
                        if (strNextName2.equals("a")) {
                            jsonReader.beginArray();
                            if (jsonReader.hasNext()) {
                                c5750eTYFl = C5777Sg.YFl(jsonReader, dsw);
                            }
                            while (jsonReader.hasNext()) {
                                jsonReader.skipValue();
                            }
                            jsonReader.endArray();
                        } else if (strNextName2.equals(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D)) {
                            c5751ncM56428vc = AlY.m56428vc(jsonReader, dsw);
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    i3 = 2;
                    i4 = 1;
                    z2 = false;
                    break;
                case 4:
                    fNextDouble4 = (float) (jsonReader.nextDouble() * ((double) C5770vc.YFl()));
                    i3 = 2;
                    i4 = 1;
                    z2 = false;
                    break;
                case 5:
                    strNextString3 = jsonReader.nextString();
                    i3 = 2;
                    i4 = 1;
                    break;
                case 6:
                    jsonReader.beginArray();
                    ArrayList arrayList3 = new ArrayList();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            String strNextName3 = jsonReader.nextName();
                            strNextName3.hashCode();
                            if (strNextName3.equals("nm")) {
                                arrayList3.add(jsonReader.nextString());
                            } else if (strNextName3.equals("ty")) {
                                int iNextInt3 = jsonReader.nextInt();
                                if (iNextInt3 == 29) {
                                    YFl = C5793wN.YFl(jsonReader, dsw);
                                } else if (iNextInt3 == 25) {
                                    c5788ncYFl = new C5782eT().YFl(jsonReader, dsw);
                                }
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                    }
                    jsonReader.endArray();
                    dsw.YFl("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: ".concat(String.valueOf(arrayList3)));
                    i3 = 2;
                    i4 = 1;
                    break;
                case 7:
                    zNextBoolean = jsonReader.nextBoolean();
                    i3 = 2;
                    i4 = 1;
                    break;
                case 8:
                    fNextDouble = (float) jsonReader.nextDouble();
                    i3 = 2;
                    i4 = 1;
                    break;
                case 9:
                    yoTYFl = C5791tN.YFl(jsonReader, dsw);
                    i3 = 2;
                    i4 = 1;
                    break;
                case 10:
                    strNextString2 = jsonReader.nextString();
                    i3 = 2;
                    i4 = 1;
                    break;
                case 11:
                    fDSW = (float) jsonReader.nextDouble();
                    i3 = 2;
                    i4 = 1;
                    break;
                case 12:
                    color = Color.parseColor(jsonReader.nextString());
                    i3 = 2;
                    i4 = 1;
                    break;
                case 13:
                    iNextInt2 = (int) (jsonReader.nextInt() * C5770vc.YFl());
                    i3 = 2;
                    i4 = 1;
                    break;
                case 14:
                    fNextDouble2 = (float) jsonReader.nextDouble();
                    i3 = 2;
                    i4 = 1;
                    break;
                case 15:
                    fNextDouble3 = (float) jsonReader.nextDouble();
                    i3 = 2;
                    i4 = 1;
                    break;
                case 16:
                    iNextInt = (int) (jsonReader.nextInt() * C5770vc.YFl());
                    break;
                case 17:
                    c5749SgYFl = AlY.YFl(jsonReader, dsw, z2);
                    break;
                case 18:
                    int iNextInt4 = jsonReader.nextInt();
                    if (iNextInt4 < C5764wN.Sg.values().length) {
                        sg2 = C5764wN.Sg.values()[iNextInt4];
                        int i5 = AnonymousClass1.YFl[sg2.ordinal()];
                        if (i5 == i4) {
                            dsw.YFl("Unsupported matte type: Luma");
                        } else if (i5 == i3) {
                            dsw.YFl("Unsupported matte type: Luma Inverted");
                        }
                        dsw.YFl(i4);
                    } else {
                        dsw.YFl("Unsupported matte type: ".concat(String.valueOf(iNextInt4)));
                        i3 = 2;
                        i4 = 1;
                        z2 = false;
                    }
                    break;
                case 19:
                    int iNextInt5 = jsonReader.nextInt();
                    yFl = C5764wN.YFl.UNKNOWN;
                    if (iNextInt5 < yFl.ordinal()) {
                        yFl = C5764wN.YFl.values()[iNextInt5];
                    }
                    break;
                case 20:
                    jNextInt = jsonReader.nextInt();
                    break;
                case 21:
                    strNextString = jsonReader.nextString();
                    break;
                case 22:
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        arrayList.add(C5781bZ.YFl(jsonReader, dsw));
                    }
                    dsw.YFl(arrayList.size());
                    jsonReader.endArray();
                    i3 = 2;
                    i4 = 1;
                    z2 = false;
                    break;
                default:
                    jsonReader.skipValue();
                    i3 = 2;
                    i4 = 1;
                    z2 = false;
                    break;
            }
        }
        jsonReader.endObject();
        ArrayList arrayList4 = new ArrayList();
        if (fNextDouble > 0.0f) {
            arrayList4.add(new com.bytedance.adsdk.p085Sg.DSW.YFl(dsw, fValueOf, fValueOf, null, 0.0f, Float.valueOf(fNextDouble)));
        }
        if (fDSW <= 0.0f) {
            fDSW = dsw.DSW();
        }
        arrayList4.add(new com.bytedance.adsdk.p085Sg.DSW.YFl(dsw, fValueOf2, fValueOf2, null, fNextDouble, Float.valueOf(fDSW)));
        arrayList4.add(new com.bytedance.adsdk.p085Sg.DSW.YFl(dsw, fValueOf, fValueOf, null, fDSW, Float.valueOf(Float.MAX_VALUE)));
        if (strNextString2.endsWith(".ai") || "ai".equals(strNextString3)) {
            dsw.YFl("Convert your Illustrator layers to shape layers.");
        }
        return new C5764wN(arrayList2, dsw, strNextString2, jNextInt, yFl, jNextInt2, strNextString, arrayList, yoTYFl, iNextInt, iNextInt2, color, fNextDouble2, fNextDouble3, fNextDouble4, fNextDouble5, c5751ncM56428vc, c5750eTYFl, arrayList4, sg2, c5749SgYFl, zNextBoolean, YFl, c5788ncYFl);
    }

    public static C5764wN YFl(DSW dsw) {
        Rect rectAlY = dsw.AlY();
        return new C5764wN(Collections.emptyList(), dsw, "__container", -1L, C5764wN.YFl.PRE_COMP, -1L, null, Collections.emptyList(), new YoT(), 0, 0, 0, 0.0f, 0.0f, rectAlY.width(), rectAlY.height(), null, null, Collections.emptyList(), C5764wN.Sg.NONE, null, false, null, null);
    }
}
