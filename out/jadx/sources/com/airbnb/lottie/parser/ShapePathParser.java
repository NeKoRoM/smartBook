package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableShapeValue;
import com.airbnb.lottie.model.content.ShapePath;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes2.dex */
class ShapePathParser {

    /* JADX INFO: renamed from: a */
    static JsonReader.Options f51729a = JsonReader.Options.m44259a("nm", "ind", "ks", "hd");

    /* JADX INFO: renamed from: a */
    static ShapePath m44236a(JsonReader jsonReader, LottieComposition lottieComposition) {
        String strMo44252l = null;
        AnimatableShapeValue animatableShapeValueM44172k = null;
        int iMo44250j = 0;
        boolean zMo44248h = false;
        while (jsonReader.mo44247g()) {
            int iMo44255q = jsonReader.mo44255q(f51729a);
            if (iMo44255q == 0) {
                strMo44252l = jsonReader.mo44252l();
            } else if (iMo44255q == 1) {
                iMo44250j = jsonReader.mo44250j();
            } else if (iMo44255q == 2) {
                animatableShapeValueM44172k = AnimatableValueParser.m44172k(jsonReader, lottieComposition);
            } else if (iMo44255q != 3) {
                jsonReader.mo44257s();
            } else {
                zMo44248h = jsonReader.mo44248h();
            }
        }
        return new ShapePath(strMo44252l, iMo44250j, animatableShapeValueM44172k, zMo44248h);
    }
}
