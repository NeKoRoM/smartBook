package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.Repeater;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes14.dex */
class RepeaterParser {

    /* JADX INFO: renamed from: a */
    private static final JsonReader.Options f51722a = JsonReader.Options.m44259a("nm", "c", "o", "tr", "hd");

    /* JADX INFO: renamed from: a */
    static Repeater m44230a(JsonReader jsonReader, LottieComposition lottieComposition) {
        String strMo44252l = null;
        AnimatableFloatValue animatableFloatValueM44167f = null;
        AnimatableFloatValue animatableFloatValueM44167f2 = null;
        AnimatableTransform animatableTransformM44161g = null;
        boolean zMo44248h = false;
        while (jsonReader.mo44247g()) {
            int iMo44255q = jsonReader.mo44255q(f51722a);
            if (iMo44255q == 0) {
                strMo44252l = jsonReader.mo44252l();
            } else if (iMo44255q == 1) {
                animatableFloatValueM44167f = AnimatableValueParser.m44167f(jsonReader, lottieComposition, false);
            } else if (iMo44255q == 2) {
                animatableFloatValueM44167f2 = AnimatableValueParser.m44167f(jsonReader, lottieComposition, false);
            } else if (iMo44255q == 3) {
                animatableTransformM44161g = AnimatableTransformParser.m44161g(jsonReader, lottieComposition);
            } else if (iMo44255q != 4) {
                jsonReader.mo44257s();
            } else {
                zMo44248h = jsonReader.mo44248h();
            }
        }
        return new Repeater(strMo44252l, animatableFloatValueM44167f, animatableFloatValueM44167f2, animatableTransformM44161g, zMo44248h);
    }
}
