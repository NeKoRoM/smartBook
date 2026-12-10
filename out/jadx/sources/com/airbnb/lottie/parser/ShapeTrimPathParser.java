package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes4.dex */
class ShapeTrimPathParser {

    /* JADX INFO: renamed from: a */
    private static final JsonReader.Options f51732a = JsonReader.Options.m44259a("s", "e", "o", "nm", "m", "hd");

    /* JADX INFO: renamed from: a */
    static ShapeTrimPath m44238a(JsonReader jsonReader, LottieComposition lottieComposition) {
        String strMo44252l = null;
        ShapeTrimPath.Type typeM44057a = null;
        AnimatableFloatValue animatableFloatValueM44167f = null;
        AnimatableFloatValue animatableFloatValueM44167f2 = null;
        AnimatableFloatValue animatableFloatValueM44167f3 = null;
        boolean zMo44248h = false;
        while (jsonReader.mo44247g()) {
            int iMo44255q = jsonReader.mo44255q(f51732a);
            if (iMo44255q == 0) {
                animatableFloatValueM44167f = AnimatableValueParser.m44167f(jsonReader, lottieComposition, false);
            } else if (iMo44255q == 1) {
                animatableFloatValueM44167f2 = AnimatableValueParser.m44167f(jsonReader, lottieComposition, false);
            } else if (iMo44255q == 2) {
                animatableFloatValueM44167f3 = AnimatableValueParser.m44167f(jsonReader, lottieComposition, false);
            } else if (iMo44255q == 3) {
                strMo44252l = jsonReader.mo44252l();
            } else if (iMo44255q == 4) {
                typeM44057a = ShapeTrimPath.Type.m44057a(jsonReader.mo44250j());
            } else if (iMo44255q != 5) {
                jsonReader.mo44257s();
            } else {
                zMo44248h = jsonReader.mo44248h();
            }
        }
        return new ShapeTrimPath(strMo44252l, typeM44057a, animatableFloatValueM44167f, animatableFloatValueM44167f2, animatableFloatValueM44167f3, zMo44248h);
    }
}
