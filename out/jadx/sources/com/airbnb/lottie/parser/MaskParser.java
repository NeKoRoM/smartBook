package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatableShapeValue;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
class MaskParser {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    /* JADX INFO: renamed from: a */
    static Mask m44223a(JsonReader jsonReader, LottieComposition lottieComposition) {
        jsonReader.mo44244c();
        Mask.MaskMode maskMode = null;
        AnimatableShapeValue animatableShapeValueM44172k = null;
        AnimatableIntegerValue animatableIntegerValueM44169h = null;
        boolean zMo44248h = false;
        while (jsonReader.mo44247g()) {
            String strMo44251k = jsonReader.mo44251k();
            strMo44251k.hashCode();
            switch (strMo44251k) {
                case "o":
                    animatableIntegerValueM44169h = AnimatableValueParser.m44169h(jsonReader, lottieComposition);
                    break;
                case "pt":
                    animatableShapeValueM44172k = AnimatableValueParser.m44172k(jsonReader, lottieComposition);
                    break;
                case "inv":
                    zMo44248h = jsonReader.mo44248h();
                    break;
                case "mode":
                    String strMo44252l = jsonReader.mo44252l();
                    strMo44252l.hashCode();
                    switch (strMo44252l) {
                        case "a":
                            maskMode = Mask.MaskMode.MASK_MODE_ADD;
                            break;
                        case "i":
                            lottieComposition.m43601a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            maskMode = Mask.MaskMode.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            maskMode = Mask.MaskMode.MASK_MODE_NONE;
                            break;
                        case "s":
                            maskMode = Mask.MaskMode.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            Logger.m44309c("Unknown mask mode " + strMo44251k + ". Defaulting to Add.");
                            maskMode = Mask.MaskMode.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    jsonReader.mo44257s();
                    break;
            }
        }
        jsonReader.mo44246e();
        return new Mask(maskMode, animatableShapeValueM44172k, animatableIntegerValueM44169h, zMo44248h);
    }
}
