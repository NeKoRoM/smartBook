package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes14.dex */
class FontCharacterParser {

    /* JADX INFO: renamed from: a */
    private static final JsonReader.Options f51692a = JsonReader.Options.m44259a("ch", "size", "w", TtmlNode.TAG_STYLE, "fFamily", "data");

    /* JADX INFO: renamed from: b */
    private static final JsonReader.Options f51693b = JsonReader.Options.m44259a("shapes");

    /* JADX INFO: renamed from: a */
    static FontCharacter m44188a(JsonReader jsonReader, LottieComposition lottieComposition) {
        ArrayList arrayList = new ArrayList();
        jsonReader.mo44244c();
        double dMo44249i = 0.0d;
        String strMo44252l = null;
        String strMo44252l2 = null;
        double dMo44249i2 = 0.0d;
        char cCharAt = 0;
        while (jsonReader.mo44247g()) {
            int iMo44255q = jsonReader.mo44255q(f51692a);
            if (iMo44255q == 0) {
                cCharAt = jsonReader.mo44252l().charAt(0);
            } else if (iMo44255q == 1) {
                dMo44249i2 = jsonReader.mo44249i();
            } else if (iMo44255q == 2) {
                dMo44249i = jsonReader.mo44249i();
            } else if (iMo44255q == 3) {
                strMo44252l = jsonReader.mo44252l();
            } else if (iMo44255q == 4) {
                strMo44252l2 = jsonReader.mo44252l();
            } else if (iMo44255q != 5) {
                jsonReader.mo44256r();
                jsonReader.mo44257s();
            } else {
                jsonReader.mo44244c();
                while (jsonReader.mo44247g()) {
                    if (jsonReader.mo44255q(f51693b) != 0) {
                        jsonReader.mo44256r();
                        jsonReader.mo44257s();
                    } else {
                        jsonReader.mo44243b();
                        while (jsonReader.mo44247g()) {
                            arrayList.add((ShapeGroup) ContentModelParser.m44178a(jsonReader, lottieComposition));
                        }
                        jsonReader.mo44245d();
                    }
                }
                jsonReader.mo44246e();
            }
        }
        jsonReader.mo44246e();
        return new FontCharacter(arrayList, cCharAt, dMo44249i2, dMo44249i, strMo44252l, strMo44252l2);
    }
}
