package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.content.RoundedCorners;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes2.dex */
public class RoundedCornersParser {

    /* JADX INFO: renamed from: a */
    private static final JsonReader.Options f51723a = JsonReader.Options.m44259a("nm", "r", "hd");

    /* JADX INFO: renamed from: a */
    static RoundedCorners m44231a(JsonReader jsonReader, LottieComposition lottieComposition) {
        boolean zMo44248h = false;
        String strMo44252l = null;
        AnimatableFloatValue animatableFloatValueM44167f = null;
        while (jsonReader.mo44247g()) {
            int iMo44255q = jsonReader.mo44255q(f51723a);
            if (iMo44255q == 0) {
                strMo44252l = jsonReader.mo44252l();
            } else if (iMo44255q == 1) {
                animatableFloatValueM44167f = AnimatableValueParser.m44167f(jsonReader, lottieComposition, true);
            } else if (iMo44255q != 2) {
                jsonReader.mo44257s();
            } else {
                zMo44248h = jsonReader.mo44248h();
            }
        }
        if (zMo44248h) {
            return null;
        }
        return new RoundedCorners(strMo44252l, animatableFloatValueM44167f);
    }
}
