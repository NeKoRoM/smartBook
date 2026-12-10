package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.content.CircleShape;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes8.dex */
class CircleShapeParser {

    /* JADX INFO: renamed from: a */
    private static final JsonReader.Options f51674a = JsonReader.Options.m44259a("nm", TtmlNode.TAG_P, "s", "hd", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D);

    /* JADX INFO: renamed from: a */
    static CircleShape m44175a(JsonReader jsonReader, LottieComposition lottieComposition, int i3) {
        boolean z2 = i3 == 3;
        String strMo44252l = null;
        AnimatableValue animatableValueM44152b = null;
        AnimatablePointValue animatablePointValueM44170i = null;
        boolean zMo44248h = false;
        while (jsonReader.mo44247g()) {
            int iMo44255q = jsonReader.mo44255q(f51674a);
            if (iMo44255q == 0) {
                strMo44252l = jsonReader.mo44252l();
            } else if (iMo44255q == 1) {
                animatableValueM44152b = AnimatablePathValueParser.m44152b(jsonReader, lottieComposition);
            } else if (iMo44255q == 2) {
                animatablePointValueM44170i = AnimatableValueParser.m44170i(jsonReader, lottieComposition);
            } else if (iMo44255q == 3) {
                zMo44248h = jsonReader.mo44248h();
            } else if (iMo44255q != 4) {
                jsonReader.mo44256r();
                jsonReader.mo44257s();
            } else {
                z2 = jsonReader.mo44250j() == 3;
            }
        }
        return new CircleShape(strMo44252l, animatableValueM44152b, animatablePointValueM44170i, z2, zMo44248h);
    }
}
