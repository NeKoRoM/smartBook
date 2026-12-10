package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.content.RectangleShape;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes13.dex */
class RectangleShapeParser {

    /* JADX INFO: renamed from: a */
    private static final JsonReader.Options f51721a = JsonReader.Options.m44259a("nm", TtmlNode.TAG_P, "s", "r", "hd");

    /* JADX INFO: renamed from: a */
    static RectangleShape m44229a(JsonReader jsonReader, LottieComposition lottieComposition) {
        String strMo44252l = null;
        AnimatableValue animatableValueM44152b = null;
        AnimatablePointValue animatablePointValueM44170i = null;
        AnimatableFloatValue animatableFloatValueM44166e = null;
        boolean zMo44248h = false;
        while (jsonReader.mo44247g()) {
            int iMo44255q = jsonReader.mo44255q(f51721a);
            if (iMo44255q == 0) {
                strMo44252l = jsonReader.mo44252l();
            } else if (iMo44255q == 1) {
                animatableValueM44152b = AnimatablePathValueParser.m44152b(jsonReader, lottieComposition);
            } else if (iMo44255q == 2) {
                animatablePointValueM44170i = AnimatableValueParser.m44170i(jsonReader, lottieComposition);
            } else if (iMo44255q == 3) {
                animatableFloatValueM44166e = AnimatableValueParser.m44166e(jsonReader, lottieComposition);
            } else if (iMo44255q != 4) {
                jsonReader.mo44257s();
            } else {
                zMo44248h = jsonReader.mo44248h();
            }
        }
        return new RectangleShape(strMo44252l, animatableValueM44152b, animatablePointValueM44170i, animatableFloatValueM44166e, zMo44248h);
    }
}
