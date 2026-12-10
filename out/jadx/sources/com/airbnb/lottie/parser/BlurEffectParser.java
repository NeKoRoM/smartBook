package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.content.BlurEffect;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes9.dex */
class BlurEffectParser {

    /* JADX INFO: renamed from: a */
    private static final JsonReader.Options f51672a = JsonReader.Options.m44259a("ef");

    /* JADX INFO: renamed from: b */
    private static final JsonReader.Options f51673b = JsonReader.Options.m44259a("ty", "v");

    /* JADX INFO: renamed from: a */
    private static BlurEffect m44173a(JsonReader jsonReader, LottieComposition lottieComposition) {
        jsonReader.mo44244c();
        BlurEffect blurEffect = null;
        while (true) {
            boolean z2 = false;
            while (true) {
                if (!jsonReader.mo44247g()) {
                    jsonReader.mo44246e();
                    return blurEffect;
                }
                int iMo44255q = jsonReader.mo44255q(f51673b);
                if (iMo44255q != 0) {
                    if (iMo44255q != 1) {
                        jsonReader.mo44256r();
                        jsonReader.mo44257s();
                    } else if (z2) {
                        blurEffect = new BlurEffect(AnimatableValueParser.m44166e(jsonReader, lottieComposition));
                    } else {
                        jsonReader.mo44257s();
                    }
                } else if (jsonReader.mo44250j() == 0) {
                    z2 = true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    static BlurEffect m44174b(JsonReader jsonReader, LottieComposition lottieComposition) {
        BlurEffect blurEffect = null;
        while (jsonReader.mo44247g()) {
            if (jsonReader.mo44255q(f51672a) != 0) {
                jsonReader.mo44256r();
                jsonReader.mo44257s();
            } else {
                jsonReader.mo44243b();
                while (jsonReader.mo44247g()) {
                    BlurEffect blurEffectM44173a = m44173a(jsonReader, lottieComposition);
                    if (blurEffectM44173a != null) {
                        blurEffect = blurEffectM44173a;
                    }
                }
                jsonReader.mo44245d();
            }
        }
        return blurEffect;
    }
}
