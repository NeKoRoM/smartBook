package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.json.C12918ad;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes4.dex */
class PolystarShapeParser {

    /* JADX INFO: renamed from: a */
    private static final JsonReader.Options f51720a = JsonReader.Options.m44259a("nm", "sy", "pt", TtmlNode.TAG_P, "r", "or", C12918ad.f95495y, "ir", "is", "hd", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D);

    /* JADX INFO: renamed from: a */
    static PolystarShape m44228a(JsonReader jsonReader, LottieComposition lottieComposition, int i3) {
        boolean z2 = i3 == 3;
        String strMo44252l = null;
        PolystarShape.Type typeM44009a = null;
        AnimatableFloatValue animatableFloatValueM44167f = null;
        AnimatableValue animatableValueM44152b = null;
        AnimatableFloatValue animatableFloatValueM44167f2 = null;
        AnimatableFloatValue animatableFloatValueM44166e = null;
        AnimatableFloatValue animatableFloatValueM44166e2 = null;
        AnimatableFloatValue animatableFloatValueM44167f3 = null;
        AnimatableFloatValue animatableFloatValueM44167f4 = null;
        boolean zMo44248h = false;
        while (jsonReader.mo44247g()) {
            switch (jsonReader.mo44255q(f51720a)) {
                case 0:
                    strMo44252l = jsonReader.mo44252l();
                    break;
                case 1:
                    typeM44009a = PolystarShape.Type.m44009a(jsonReader.mo44250j());
                    break;
                case 2:
                    animatableFloatValueM44167f = AnimatableValueParser.m44167f(jsonReader, lottieComposition, false);
                    break;
                case 3:
                    animatableValueM44152b = AnimatablePathValueParser.m44152b(jsonReader, lottieComposition);
                    break;
                case 4:
                    animatableFloatValueM44167f2 = AnimatableValueParser.m44167f(jsonReader, lottieComposition, false);
                    break;
                case 5:
                    animatableFloatValueM44166e2 = AnimatableValueParser.m44166e(jsonReader, lottieComposition);
                    break;
                case 6:
                    animatableFloatValueM44167f4 = AnimatableValueParser.m44167f(jsonReader, lottieComposition, false);
                    break;
                case 7:
                    animatableFloatValueM44166e = AnimatableValueParser.m44166e(jsonReader, lottieComposition);
                    break;
                case 8:
                    animatableFloatValueM44167f3 = AnimatableValueParser.m44167f(jsonReader, lottieComposition, false);
                    break;
                case 9:
                    zMo44248h = jsonReader.mo44248h();
                    break;
                case 10:
                    z2 = jsonReader.mo44250j() == 3;
                    break;
                default:
                    jsonReader.mo44256r();
                    jsonReader.mo44257s();
                    break;
            }
        }
        return new PolystarShape(strMo44252l, typeM44009a, animatableFloatValueM44167f, animatableValueM44152b, animatableFloatValueM44167f2, animatableFloatValueM44166e, animatableFloatValueM44166e2, animatableFloatValueM44167f3, animatableFloatValueM44167f4, zMo44248h, z2);
    }
}
