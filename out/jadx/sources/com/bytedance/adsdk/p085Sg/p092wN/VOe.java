package com.bytedance.adsdk.p085Sg.p092wN;

import android.graphics.Rect;
import android.util.JsonReader;
import android.util.LongSparseArray;
import android.util.SparseArray;
import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.adsdk.p085Sg.C5725nc;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.p088tN.AlY;
import com.bytedance.adsdk.p085Sg.p088tN.C5755tN;
import com.bytedance.adsdk.p085Sg.p088tN.C5765vc;
import com.bytedance.adsdk.p085Sg.p088tN.p090tN.C5764wN;
import com.bytedance.adsdk.p085Sg.p091vc.C5770vc;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class VOe {
    /* JADX INFO: renamed from: Sg */
    private static Map<String, Object> m56432Sg(JsonReader jsonReader) throws IOException {
        HashMap map = new HashMap();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("lottie_back")) {
                HashMap map2 = new HashMap();
                map.put("lottie_back", map2);
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    strNextName2.hashCode();
                    if (strNextName2.equals("hd")) {
                        map2.put("hd", Integer.valueOf(jsonReader.nextInt()));
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return map;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static DSW YFl(JsonReader jsonReader) throws IOException {
        float fYFl = C5770vc.YFl();
        LongSparseArray<C5764wN> longSparseArray = new LongSparseArray<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        SparseArray<AlY> sparseArray = new SparseArray<>();
        DSW.C5674tN c5674tN = new DSW.C5674tN();
        DSW.YFl yFl = new DSW.YFl();
        DSW.C5673Sg c5673Sg = new DSW.C5673Sg();
        DSW dsw = new DSW();
        jsonReader.beginObject();
        String strNextString = null;
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        int iNextInt = 0;
        int iNextInt2 = 0;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            byte b3 = -1;
            switch (strNextName.hashCode()) {
                case -1408207997:
                    if (strNextName.equals("assets")) {
                        b3 = 0;
                    }
                    break;
                case -1109732030:
                    if (strNextName.equals("layers")) {
                        b3 = 1;
                    }
                    break;
                case -865448777:
                    if (strNextName.equals("globalEvent")) {
                        b3 = 2;
                    }
                    break;
                case 104:
                    if (strNextName.equals("h")) {
                        b3 = 3;
                    }
                    break;
                case 118:
                    if (strNextName.equals("v")) {
                        b3 = 4;
                    }
                    break;
                case 119:
                    if (strNextName.equals("w")) {
                        b3 = 5;
                    }
                    break;
                case 3208:
                    if (strNextName.equals("dl")) {
                        b3 = 6;
                    }
                    break;
                case 3276:
                    if (strNextName.equals("fr")) {
                        b3 = 7;
                    }
                    break;
                case 3292:
                    if (strNextName.equals("gc")) {
                        b3 = 8;
                    }
                    break;
                case 3367:
                    if (strNextName.equals("ip")) {
                        b3 = 9;
                    }
                    break;
                case 3553:
                    if (strNextName.equals("op")) {
                        b3 = 10;
                    }
                    break;
                case 94623709:
                    if (strNextName.equals("chars")) {
                        b3 = Ascii.f52493VT;
                    }
                    break;
                case 97615364:
                    if (strNextName.equals("fonts")) {
                        b3 = Ascii.f52482FF;
                    }
                    break;
                case 110364485:
                    if (strNextName.equals("timer")) {
                        b3 = Ascii.f52480CR;
                    }
                    break;
                case 839250809:
                    if (strNextName.equals("markers")) {
                        b3 = Ascii.f52490SO;
                    }
                    break;
            }
            switch (b3) {
                case 0:
                    YFl(jsonReader, dsw, map, map2);
                    continue;
                case 1:
                    YFl(jsonReader, dsw, arrayList, longSparseArray);
                    continue;
                case 2:
                    YFl(jsonReader, c5673Sg);
                    continue;
                case 3:
                    iNextInt2 = jsonReader.nextInt();
                    continue;
                case 4:
                    String[] strArrSplit = jsonReader.nextString().split("\\.");
                    if (C5770vc.YFl(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        continue;
                    } else {
                        dsw.YFl("Lottie only supports bodymovin >= 4.4.0");
                    }
                    break;
                case 5:
                    iNextInt = jsonReader.nextInt();
                    continue;
                case 6:
                    strNextString = jsonReader.nextString();
                    continue;
                case 7:
                    fNextDouble3 = (float) jsonReader.nextDouble();
                    continue;
                case 8:
                    YFl(jsonReader, yFl);
                    break;
                case 9:
                    fNextDouble2 = (float) jsonReader.nextDouble();
                    continue;
                case 10:
                    fNextDouble = ((float) jsonReader.nextDouble()) - 0.01f;
                    continue;
                case 11:
                    YFl(jsonReader, dsw, sparseArray);
                    break;
                case 12:
                    YFl(jsonReader, map3);
                    break;
                case 13:
                    YFl(jsonReader, c5674tN);
                    break;
                case 14:
                    YFl(jsonReader, arrayList2);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        dsw.YFl(new Rect(0, 0, (int) (iNextInt * fYFl), (int) (iNextInt2 * fYFl)), fNextDouble2, fNextDouble, fNextDouble3, arrayList, longSparseArray, map, map2, sparseArray, map3, arrayList2, c5674tN, strNextString, yFl, c5673Sg);
        return dsw;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
    private static void YFl(JsonReader jsonReader, DSW.C5673Sg c5673Sg) {
        byte b3;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                int iHashCode = strNextName.hashCode();
                if (iHashCode != 3239) {
                    if (iHashCode == 3237004 && strNextName.equals("inel")) {
                        b3 = 0;
                    } else {
                        b3 = -1;
                    }
                } else if (strNextName.equals("el")) {
                    b3 = 1;
                } else {
                    b3 = -1;
                }
                if (b3 == 0) {
                    c5673Sg.f62962Sg = new int[][]{new int[]{-1, -1}};
                    jsonReader.beginArray();
                    if (jsonReader.hasNext()) {
                        jsonReader.beginArray();
                        for (int i3 = 0; i3 < 2; i3++) {
                            if (jsonReader.hasNext()) {
                                c5673Sg.f62962Sg[0][i3] = jsonReader.nextInt();
                            }
                        }
                        jsonReader.endArray();
                    }
                    jsonReader.endArray();
                } else if (b3 != 1) {
                    jsonReader.skipValue();
                } else {
                    c5673Sg.YFl = jsonReader.nextString();
                }
            }
            jsonReader.endObject();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    private static void YFl(JsonReader jsonReader, DSW.YFl yFl) {
        byte b3;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                int iHashCode = strNextName.hashCode();
                if (iHashCode != 3139) {
                    if (iHashCode != 3232) {
                        if (iHashCode == 3666 && strNextName.equals("se")) {
                            b3 = 0;
                        } else {
                            b3 = -1;
                        }
                    } else if (strNextName.equals("ee")) {
                        b3 = 2;
                    } else {
                        b3 = -1;
                    }
                } else if (strNextName.equals("be")) {
                    b3 = 1;
                } else {
                    b3 = -1;
                }
                if (b3 == 0) {
                    yFl.YFl = jsonReader.nextInt();
                } else if (b3 == 1) {
                    yFl.f62963Sg = m56432Sg(jsonReader);
                } else if (b3 != 2) {
                    jsonReader.skipValue();
                } else {
                    yFl.f62964tN = m56432Sg(jsonReader);
                }
            }
            jsonReader.endObject();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    private static void YFl(JsonReader jsonReader, DSW.C5674tN c5674tN) {
        byte b3;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                int iHashCode = strNextName.hashCode();
                if (iHashCode != 3123) {
                    if (iHashCode != 3239) {
                        if (iHashCode != 3355) {
                            if (iHashCode != 3418) {
                                if (iHashCode != 3704) {
                                    if (iHashCode == 3237004 && strNextName.equals("inel")) {
                                        b3 = 4;
                                    } else {
                                        b3 = -1;
                                    }
                                } else if (strNextName.equals("tl")) {
                                    b3 = 2;
                                } else {
                                    b3 = -1;
                                }
                            } else if (strNextName.equals("ke")) {
                                b3 = 0;
                            } else {
                                b3 = -1;
                            }
                        } else if (strNextName.equals("id")) {
                            b3 = 1;
                        } else {
                            b3 = -1;
                        }
                    } else if (strNextName.equals("el")) {
                        b3 = 5;
                    } else {
                        b3 = -1;
                    }
                } else if (strNextName.equals("at")) {
                    b3 = 3;
                } else {
                    b3 = -1;
                }
                if (b3 == 0) {
                    c5674tN.YFl = jsonReader.nextInt();
                } else if (b3 == 1) {
                    c5674tN.f62965Sg = jsonReader.nextString();
                } else if (b3 == 2) {
                    c5674tN.f62966tN = jsonReader.nextString();
                } else if (b3 == 3) {
                    c5674tN.AlY = jsonReader.nextString();
                } else if (b3 == 4) {
                    c5674tN.f62968wN = new int[]{-1, -1};
                    jsonReader.beginArray();
                    for (int i3 = 0; i3 < 2; i3++) {
                        if (jsonReader.hasNext()) {
                            c5674tN.f62968wN[i3] = jsonReader.nextInt();
                        }
                    }
                    jsonReader.endArray();
                } else if (b3 != 5) {
                    jsonReader.skipValue();
                } else {
                    c5674tN.f62967vc = jsonReader.nextString();
                }
            }
            jsonReader.endObject();
        } catch (Exception unused) {
        }
    }

    private static void YFl(JsonReader jsonReader, DSW dsw, SparseArray<AlY> sparseArray) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            AlY alYYFl = C5774GA.YFl(jsonReader, dsw);
            sparseArray.put(alYYFl.hashCode(), alYYFl);
        }
        jsonReader.endArray();
    }

    private static void YFl(JsonReader jsonReader, DSW dsw, List<C5764wN> list, LongSparseArray<C5764wN> longSparseArray) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            C5764wN c5764wNYFl = C5776Ne.YFl(jsonReader, dsw);
            c5764wNYFl.m56372eT();
            C5764wN.YFl yFl = C5764wN.YFl.PRE_COMP;
            list.add(c5764wNYFl);
            longSparseArray.put(c5764wNYFl.m56378wN(), c5764wNYFl);
        }
        jsonReader.endArray();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x0039  */
    private static void YFl(JsonReader jsonReader, DSW dsw, Map<String, List<C5764wN>> map, Map<String, C5725nc> map2) throws IOException {
        int i3 = 2;
        int i4 = -1;
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            ArrayList arrayList = new ArrayList();
            LongSparseArray longSparseArray = new LongSparseArray();
            jsonReader.beginObject();
            String strNextString = null;
            String strNextString2 = null;
            String strNextString3 = null;
            String strNextString4 = null;
            List<C5725nc.YFl> listM56433tN = null;
            String strNextString5 = null;
            int[][] iArr = null;
            int iNextInt = 0;
            int iNextInt2 = 0;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "layers":
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            C5764wN c5764wNYFl = C5776Ne.YFl(jsonReader, dsw);
                            longSparseArray.put(c5764wNYFl.m56378wN(), c5764wNYFl);
                            arrayList.add(c5764wNYFl);
                        }
                        jsonReader.endArray();
                        i3 = 2;
                        i4 = -1;
                        break;
                    case "h":
                        iNextInt2 = jsonReader.nextInt();
                        break;
                    case "p":
                        strNextString2 = jsonReader.nextString();
                        break;
                    case "u":
                        strNextString3 = jsonReader.nextString();
                        break;
                    case "w":
                        iNextInt = jsonReader.nextInt();
                        break;
                    case "el":
                        strNextString5 = jsonReader.nextString();
                        break;
                    case "id":
                        strNextString = jsonReader.nextString();
                        break;
                    case "tc":
                        jsonReader.beginArray();
                        listM56433tN = m56433tN(jsonReader);
                        jsonReader.endArray();
                        break;
                    case "rel":
                        strNextString4 = jsonReader.nextString();
                        break;
                    case "inel":
                        int[][] iArr2 = {new int[]{i4, i4}};
                        jsonReader.beginArray();
                        if (jsonReader.hasNext()) {
                            jsonReader.beginArray();
                            for (int i5 = 0; i5 < i3; i5++) {
                                if (jsonReader.hasNext()) {
                                    iArr2[0][i5] = jsonReader.nextInt();
                                }
                            }
                            jsonReader.endArray();
                        }
                        jsonReader.endArray();
                        iArr = iArr2;
                        break;
                    default:
                        jsonReader.skipValue();
                        i3 = 2;
                        i4 = -1;
                        break;
                }
            }
            jsonReader.endObject();
            if (strNextString2 != null) {
                C5725nc c5725nc = new C5725nc(iNextInt, iNextInt2, strNextString, strNextString2, strNextString3, strNextString4, listM56433tN, strNextString5, iArr);
                map2.put(c5725nc.DSW(), c5725nc);
            } else {
                map.put(strNextString, arrayList);
            }
            i3 = 2;
            i4 = -1;
        }
        jsonReader.endArray();
    }

    private static void YFl(JsonReader jsonReader, List<C5765vc> list) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            jsonReader.beginObject();
            float fNextDouble = 0.0f;
            String strNextString = null;
            float fNextDouble2 = 0.0f;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "cm":
                        strNextString = jsonReader.nextString();
                        break;
                    case "dr":
                        fNextDouble2 = (float) jsonReader.nextDouble();
                        break;
                    case "tm":
                        fNextDouble = (float) jsonReader.nextDouble();
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
            list.add(new C5765vc(strNextString, fNextDouble, fNextDouble2));
        }
        jsonReader.endArray();
    }

    private static void YFl(JsonReader jsonReader, Map<String, C5755tN> map) throws IOException {
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("list")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    C5755tN c5755tNYFl = pDU.YFl(jsonReader);
                    map.put(c5755tNYFl.m56342Sg(), c5755tNYFl);
                }
                jsonReader.endArray();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007b  */
    /* JADX INFO: renamed from: tN */
    private static List<C5725nc.YFl> m56433tN(JsonReader jsonReader) {
        byte b3;
        try {
            ArrayList arrayList = new ArrayList();
            while (jsonReader.hasNext()) {
                C5725nc.YFl yFl = new C5725nc.YFl();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    int iHashCode = strNextName.hashCode();
                    if (iHashCode != 99) {
                        if (iHashCode != 102) {
                            if (iHashCode != 108) {
                                if (iHashCode != 115) {
                                    if (iHashCode != 3153) {
                                        if (iHashCode == 3449 && strNextName.equals("le")) {
                                            b3 = 1;
                                        } else {
                                            b3 = -1;
                                        }
                                    } else if (strNextName.equals("bs")) {
                                        b3 = 5;
                                    } else {
                                        b3 = -1;
                                    }
                                } else if (strNextName.equals("s")) {
                                    b3 = 2;
                                } else {
                                    b3 = -1;
                                }
                            } else if (strNextName.equals("l")) {
                                b3 = 0;
                            } else {
                                b3 = -1;
                            }
                        } else if (strNextName.equals("f")) {
                            b3 = 4;
                        } else {
                            b3 = -1;
                        }
                    } else if (strNextName.equals("c")) {
                        b3 = 3;
                    } else {
                        b3 = -1;
                    }
                    if (b3 == 0) {
                        yFl.YFl = jsonReader.nextInt();
                    } else if (b3 == 1) {
                        yFl.f63149Sg = jsonReader.nextInt();
                    } else if (b3 == 2) {
                        yFl.f63152wN = jsonReader.nextInt();
                    } else if (b3 == 3) {
                        yFl.f63150tN = jsonReader.nextString();
                    } else if (b3 == 4) {
                        yFl.AlY = jsonReader.nextString();
                    } else if (b3 != 5) {
                        jsonReader.skipValue();
                    } else {
                        yFl.f63151vc = jsonReader.nextInt();
                    }
                }
                jsonReader.endObject();
                arrayList.add(yFl);
            }
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }
}
