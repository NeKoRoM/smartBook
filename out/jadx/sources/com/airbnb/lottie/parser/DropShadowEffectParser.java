package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes9.dex */
public class DropShadowEffectParser {

    /* JADX INFO: renamed from: f */
    private static final JsonReader.Options f51684f = JsonReader.Options.m44259a("ef");

    /* JADX INFO: renamed from: g */
    private static final JsonReader.Options f51685g = JsonReader.Options.m44259a("nm", "v");

    /* JADX INFO: renamed from: a */
    private AnimatableColorValue f51686a;

    /* JADX INFO: renamed from: b */
    private AnimatableFloatValue f51687b;

    /* JADX INFO: renamed from: c */
    private AnimatableFloatValue f51688c;

    /* JADX INFO: renamed from: d */
    private AnimatableFloatValue f51689d;

    /* JADX INFO: renamed from: e */
    private AnimatableFloatValue f51690e;

    /* JADX INFO: renamed from: a */
    private void m44185a(JsonReader jsonReader, LottieComposition lottieComposition) {
        jsonReader.mo44244c();
        String strMo44252l = "";
        while (jsonReader.mo44247g()) {
            int iMo44255q = jsonReader.mo44255q(f51685g);
            if (iMo44255q == 0) {
                strMo44252l = jsonReader.mo44252l();
            } else if (iMo44255q == 1) {
                strMo44252l.hashCode();
                switch (strMo44252l) {
                    case "Distance":
                        this.f51689d = AnimatableValueParser.m44166e(jsonReader, lottieComposition);
                        break;
                    case "Opacity":
                        this.f51687b = AnimatableValueParser.m44167f(jsonReader, lottieComposition, false);
                        break;
                    case "Direction":
                        this.f51688c = AnimatableValueParser.m44167f(jsonReader, lottieComposition, false);
                        break;
                    case "Shadow Color":
                        this.f51686a = AnimatableValueParser.m44164c(jsonReader, lottieComposition);
                        break;
                    case "Softness":
                        this.f51690e = AnimatableValueParser.m44166e(jsonReader, lottieComposition);
                        break;
                    default:
                        jsonReader.mo44257s();
                        break;
                }
            } else {
                jsonReader.mo44256r();
                jsonReader.mo44257s();
            }
        }
        jsonReader.mo44246e();
    }

    /* JADX INFO: renamed from: b */
    DropShadowEffect m44186b(JsonReader jsonReader, LottieComposition lottieComposition) {
        AnimatableFloatValue animatableFloatValue;
        AnimatableFloatValue animatableFloatValue2;
        AnimatableFloatValue animatableFloatValue3;
        AnimatableFloatValue animatableFloatValue4;
        while (jsonReader.mo44247g()) {
            if (jsonReader.mo44255q(f51684f) != 0) {
                jsonReader.mo44256r();
                jsonReader.mo44257s();
            } else {
                jsonReader.mo44243b();
                while (jsonReader.mo44247g()) {
                    m44185a(jsonReader, lottieComposition);
                }
                jsonReader.mo44245d();
            }
        }
        AnimatableColorValue animatableColorValue = this.f51686a;
        if (animatableColorValue == null || (animatableFloatValue = this.f51687b) == null || (animatableFloatValue2 = this.f51688c) == null || (animatableFloatValue3 = this.f51689d) == null || (animatableFloatValue4 = this.f51690e) == null) {
            return null;
        }
        return new DropShadowEffect(animatableColorValue, animatableFloatValue, animatableFloatValue2, animatableFloatValue3, animatableFloatValue4);
    }
}
