package com.airbnb.lottie.parser;

import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class LottieCompositionMoshiParser {

    /* JADX INFO: renamed from: a */
    private static final JsonReader.Options f51713a = JsonReader.Options.m44259a("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");

    /* JADX INFO: renamed from: b */
    static JsonReader.Options f51714b = JsonReader.Options.m44259a("id", "layers", "w", "h", TtmlNode.TAG_P, "u");

    /* JADX INFO: renamed from: c */
    private static final JsonReader.Options f51715c = JsonReader.Options.m44259a("list");

    /* JADX INFO: renamed from: d */
    private static final JsonReader.Options f51716d = JsonReader.Options.m44259a("cm", "tm", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_RATE);

    /* JADX INFO: renamed from: a */
    public static LottieComposition m44217a(JsonReader jsonReader) {
        float fM44350e = Utils.m44350e();
        LongSparseArray longSparseArray = new LongSparseArray();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        SparseArrayCompat sparseArrayCompat = new SparseArrayCompat();
        LottieComposition lottieComposition = new LottieComposition();
        jsonReader.mo44244c();
        int iMo44250j = 0;
        float fMo44249i = 0.0f;
        float fMo44249i2 = 0.0f;
        float fMo44249i3 = 0.0f;
        int iMo44250j2 = 0;
        while (jsonReader.mo44247g()) {
            switch (jsonReader.mo44255q(f51713a)) {
                case 0:
                    iMo44250j = jsonReader.mo44250j();
                    continue;
                case 1:
                    iMo44250j2 = jsonReader.mo44250j();
                    continue;
                case 2:
                    fMo44249i = (float) jsonReader.mo44249i();
                    continue;
                case 3:
                    fMo44249i2 = ((float) jsonReader.mo44249i()) - 0.01f;
                    break;
                case 4:
                    fMo44249i3 = (float) jsonReader.mo44249i();
                    break;
                case 5:
                    String[] strArrSplit = jsonReader.mo44252l().split("\\.");
                    if (!Utils.m44355j(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        lottieComposition.m43601a("Lottie only supports bodymovin >= 4.4.0");
                        continue;
                    }
                    break;
                case 6:
                    m44221e(jsonReader, lottieComposition, arrayList, longSparseArray);
                    continue;
                case 7:
                    m44218b(jsonReader, lottieComposition, map, map2);
                    continue;
                case 8:
                    m44220d(jsonReader, map3);
                    continue;
                case 9:
                    m44219c(jsonReader, lottieComposition, sparseArrayCompat);
                    continue;
                case 10:
                    m44222f(jsonReader, arrayList2);
                    continue;
                default:
                    jsonReader.mo44256r();
                    jsonReader.mo44257s();
                    continue;
            }
            map3 = map3;
            arrayList2 = arrayList2;
        }
        lottieComposition.m43619s(new Rect(0, 0, (int) (iMo44250j * fM44350e), (int) (iMo44250j2 * fM44350e)), fMo44249i, fMo44249i2, fMo44249i3, arrayList, longSparseArray, map, map2, sparseArrayCompat, map3, arrayList2);
        return lottieComposition;
    }

    /* JADX INFO: renamed from: b */
    private static void m44218b(JsonReader jsonReader, LottieComposition lottieComposition, Map map, Map map2) {
        jsonReader.mo44243b();
        while (jsonReader.mo44247g()) {
            ArrayList arrayList = new ArrayList();
            LongSparseArray longSparseArray = new LongSparseArray();
            jsonReader.mo44244c();
            String strMo44252l = null;
            String strMo44252l2 = null;
            String strMo44252l3 = null;
            int iMo44250j = 0;
            int iMo44250j2 = 0;
            while (jsonReader.mo44247g()) {
                int iMo44255q = jsonReader.mo44255q(f51714b);
                if (iMo44255q == 0) {
                    strMo44252l = jsonReader.mo44252l();
                } else if (iMo44255q == 1) {
                    jsonReader.mo44243b();
                    while (jsonReader.mo44247g()) {
                        Layer layerM44216b = LayerParser.m44216b(jsonReader, lottieComposition);
                        longSparseArray.m2336m(layerM44216b.m44096d(), layerM44216b);
                        arrayList.add(layerM44216b);
                    }
                    jsonReader.mo44245d();
                } else if (iMo44255q == 2) {
                    iMo44250j = jsonReader.mo44250j();
                } else if (iMo44255q == 3) {
                    iMo44250j2 = jsonReader.mo44250j();
                } else if (iMo44255q == 4) {
                    strMo44252l2 = jsonReader.mo44252l();
                } else if (iMo44255q != 5) {
                    jsonReader.mo44256r();
                    jsonReader.mo44257s();
                } else {
                    strMo44252l3 = jsonReader.mo44252l();
                }
            }
            jsonReader.mo44246e();
            if (strMo44252l2 != null) {
                LottieImageAsset lottieImageAsset = new LottieImageAsset(iMo44250j, iMo44250j2, strMo44252l, strMo44252l2, strMo44252l3);
                map2.put(lottieImageAsset.m43764d(), lottieImageAsset);
            } else {
                map.put(strMo44252l, arrayList);
            }
        }
        jsonReader.mo44245d();
    }

    /* JADX INFO: renamed from: c */
    private static void m44219c(JsonReader jsonReader, LottieComposition lottieComposition, SparseArrayCompat sparseArrayCompat) {
        jsonReader.mo44243b();
        while (jsonReader.mo44247g()) {
            FontCharacter fontCharacterM44188a = FontCharacterParser.m44188a(jsonReader, lottieComposition);
            sparseArrayCompat.m2645o(fontCharacterM44188a.hashCode(), fontCharacterM44188a);
        }
        jsonReader.mo44245d();
    }

    /* JADX INFO: renamed from: d */
    private static void m44220d(JsonReader jsonReader, Map map) {
        jsonReader.mo44244c();
        while (jsonReader.mo44247g()) {
            if (jsonReader.mo44255q(f51715c) != 0) {
                jsonReader.mo44256r();
                jsonReader.mo44257s();
            } else {
                jsonReader.mo44243b();
                while (jsonReader.mo44247g()) {
                    Font fontM44189a = FontParser.m44189a(jsonReader);
                    map.put(fontM44189a.m43922b(), fontM44189a);
                }
                jsonReader.mo44245d();
            }
        }
        jsonReader.mo44246e();
    }

    /* JADX INFO: renamed from: e */
    private static void m44221e(JsonReader jsonReader, LottieComposition lottieComposition, List list, LongSparseArray longSparseArray) {
        jsonReader.mo44243b();
        int i3 = 0;
        while (jsonReader.mo44247g()) {
            Layer layerM44216b = LayerParser.m44216b(jsonReader, lottieComposition);
            if (layerM44216b.m44098f() == Layer.LayerType.IMAGE) {
                i3++;
            }
            list.add(layerM44216b);
            longSparseArray.m2336m(layerM44216b.m44096d(), layerM44216b);
            if (i3 > 4) {
                Logger.m44309c("You have " + i3 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        jsonReader.mo44245d();
    }

    /* JADX INFO: renamed from: f */
    private static void m44222f(JsonReader jsonReader, List list) {
        jsonReader.mo44243b();
        while (jsonReader.mo44247g()) {
            jsonReader.mo44244c();
            float fMo44249i = 0.0f;
            String strMo44252l = null;
            float fMo44249i2 = 0.0f;
            while (jsonReader.mo44247g()) {
                int iMo44255q = jsonReader.mo44255q(f51716d);
                if (iMo44255q == 0) {
                    strMo44252l = jsonReader.mo44252l();
                } else if (iMo44255q == 1) {
                    fMo44249i = (float) jsonReader.mo44249i();
                } else if (iMo44255q != 2) {
                    jsonReader.mo44256r();
                    jsonReader.mo44257s();
                } else {
                    fMo44249i2 = (float) jsonReader.mo44249i();
                }
            }
            jsonReader.mo44246e();
            list.add(new Marker(strMo44252l, fMo44249i, fMo44249i2));
        }
        jsonReader.mo44245d();
    }
}
