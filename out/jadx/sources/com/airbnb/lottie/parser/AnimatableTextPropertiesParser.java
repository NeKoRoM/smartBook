package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes13.dex */
public class AnimatableTextPropertiesParser {

    /* JADX INFO: renamed from: a */
    private static final JsonReader.Options f51668a = JsonReader.Options.m44259a("a");

    /* JADX INFO: renamed from: b */
    private static final JsonReader.Options f51669b = JsonReader.Options.m44259a("fc", "sc", "sw", "t");

    /* JADX INFO: renamed from: a */
    public static AnimatableTextProperties m44153a(JsonReader jsonReader, LottieComposition lottieComposition) {
        jsonReader.mo44244c();
        AnimatableTextProperties animatableTextPropertiesM44154b = null;
        while (jsonReader.mo44247g()) {
            if (jsonReader.mo44255q(f51668a) != 0) {
                jsonReader.mo44256r();
                jsonReader.mo44257s();
            } else {
                animatableTextPropertiesM44154b = m44154b(jsonReader, lottieComposition);
            }
        }
        jsonReader.mo44246e();
        return animatableTextPropertiesM44154b == null ? new AnimatableTextProperties(null, null, null, null) : animatableTextPropertiesM44154b;
    }

    /* JADX INFO: renamed from: b */
    private static AnimatableTextProperties m44154b(JsonReader jsonReader, LottieComposition lottieComposition) {
        jsonReader.mo44244c();
        AnimatableColorValue animatableColorValueM44164c = null;
        AnimatableColorValue animatableColorValueM44164c2 = null;
        AnimatableFloatValue animatableFloatValueM44166e = null;
        AnimatableFloatValue animatableFloatValueM44166e2 = null;
        while (jsonReader.mo44247g()) {
            int iMo44255q = jsonReader.mo44255q(f51669b);
            if (iMo44255q == 0) {
                animatableColorValueM44164c = AnimatableValueParser.m44164c(jsonReader, lottieComposition);
            } else if (iMo44255q == 1) {
                animatableColorValueM44164c2 = AnimatableValueParser.m44164c(jsonReader, lottieComposition);
            } else if (iMo44255q == 2) {
                animatableFloatValueM44166e = AnimatableValueParser.m44166e(jsonReader, lottieComposition);
            } else if (iMo44255q != 3) {
                jsonReader.mo44256r();
                jsonReader.mo44257s();
            } else {
                animatableFloatValueM44166e2 = AnimatableValueParser.m44166e(jsonReader, lottieComposition);
            }
        }
        jsonReader.mo44246e();
        return new AnimatableTextProperties(animatableColorValueM44164c, animatableColorValueM44164c2, animatableFloatValueM44166e, animatableFloatValueM44166e2);
    }
}
