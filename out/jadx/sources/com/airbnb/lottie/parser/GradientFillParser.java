package com.airbnb.lottie.parser;

import android.graphics.Path;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableGradientColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.content.GradientFill;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.value.Keyframe;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Collections;

/* JADX INFO: loaded from: classes8.dex */
class GradientFillParser {

    /* JADX INFO: renamed from: a */
    private static final JsonReader.Options f51696a = JsonReader.Options.m44259a("nm", "g", "o", "t", "s", "e", "r", "hd");

    /* JADX INFO: renamed from: b */
    private static final JsonReader.Options f51697b = JsonReader.Options.m44259a(TtmlNode.TAG_P, CampaignEx.JSON_KEY_AD_K);

    /* JADX INFO: renamed from: a */
    static GradientFill m44195a(JsonReader jsonReader, LottieComposition lottieComposition) {
        AnimatableIntegerValue animatableIntegerValueM44169h = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strMo44252l = null;
        GradientType gradientType = null;
        AnimatableGradientColorValue animatableGradientColorValueM44168g = null;
        AnimatablePointValue animatablePointValueM44170i = null;
        AnimatablePointValue animatablePointValueM44170i2 = null;
        boolean zMo44248h = false;
        while (jsonReader.mo44247g()) {
            switch (jsonReader.mo44255q(f51696a)) {
                case 0:
                    strMo44252l = jsonReader.mo44252l();
                    break;
                case 1:
                    jsonReader.mo44244c();
                    int iMo44250j = -1;
                    while (jsonReader.mo44247g()) {
                        int iMo44255q = jsonReader.mo44255q(f51697b);
                        if (iMo44255q == 0) {
                            iMo44250j = jsonReader.mo44250j();
                        } else if (iMo44255q != 1) {
                            jsonReader.mo44256r();
                            jsonReader.mo44257s();
                        } else {
                            animatableGradientColorValueM44168g = AnimatableValueParser.m44168g(jsonReader, lottieComposition, iMo44250j);
                        }
                    }
                    jsonReader.mo44246e();
                    break;
                case 2:
                    animatableIntegerValueM44169h = AnimatableValueParser.m44169h(jsonReader, lottieComposition);
                    break;
                case 3:
                    gradientType = jsonReader.mo44250j() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    break;
                case 4:
                    animatablePointValueM44170i = AnimatableValueParser.m44170i(jsonReader, lottieComposition);
                    break;
                case 5:
                    animatablePointValueM44170i2 = AnimatableValueParser.m44170i(jsonReader, lottieComposition);
                    break;
                case 6:
                    fillType = jsonReader.mo44250j() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    zMo44248h = jsonReader.mo44248h();
                    break;
                default:
                    jsonReader.mo44256r();
                    jsonReader.mo44257s();
                    break;
            }
        }
        return new GradientFill(strMo44252l, gradientType, fillType, animatableGradientColorValueM44168g, animatableIntegerValueM44169h == null ? new AnimatableIntegerValue(Collections.singletonList(new Keyframe(100))) : animatableIntegerValueM44169h, animatablePointValueM44170i, animatablePointValueM44170i2, null, null, zMo44248h);
    }
}
