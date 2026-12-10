package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableGradientColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.content.GradientStroke;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.value.Keyframe;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes14.dex */
class GradientStrokeParser {

    /* JADX INFO: renamed from: a */
    private static final JsonReader.Options f51698a = JsonReader.Options.m44259a("nm", "g", "o", "t", "s", "e", "w", "lc", "lj", "ml", "hd", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D);

    /* JADX INFO: renamed from: b */
    private static final JsonReader.Options f51699b = JsonReader.Options.m44259a(TtmlNode.TAG_P, CampaignEx.JSON_KEY_AD_K);

    /* JADX INFO: renamed from: c */
    private static final JsonReader.Options f51700c = JsonReader.Options.m44259a(C13832nb.f102296q, "v");

    /* JADX INFO: renamed from: a */
    static GradientStroke m44196a(JsonReader jsonReader, LottieComposition lottieComposition) {
        ArrayList arrayList = new ArrayList();
        String strMo44252l = null;
        GradientType gradientType = null;
        AnimatableGradientColorValue animatableGradientColorValueM44168g = null;
        AnimatablePointValue animatablePointValueM44170i = null;
        AnimatablePointValue animatablePointValueM44170i2 = null;
        AnimatableFloatValue animatableFloatValueM44166e = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        float fMo44249i = 0.0f;
        AnimatableFloatValue animatableFloatValue = null;
        boolean zMo44248h = false;
        AnimatableIntegerValue animatableIntegerValue = null;
        while (jsonReader.mo44247g()) {
            switch (jsonReader.mo44255q(f51698a)) {
                case 0:
                    strMo44252l = jsonReader.mo44252l();
                    continue;
                case 1:
                    jsonReader.mo44244c();
                    int iMo44250j = -1;
                    while (jsonReader.mo44247g()) {
                        int iMo44255q = jsonReader.mo44255q(f51699b);
                        if (iMo44255q == 0) {
                            iMo44250j = jsonReader.mo44250j();
                        } else if (iMo44255q != 1) {
                            jsonReader.mo44256r();
                            jsonReader.mo44257s();
                        } else {
                            animatableGradientColorValueM44168g = AnimatableValueParser.m44168g(jsonReader, lottieComposition, iMo44250j);
                        }
                        animatableGradientColorValueM44168g = animatableGradientColorValueM44168g;
                    }
                    jsonReader.mo44246e();
                    break;
                case 2:
                    animatableIntegerValue = AnimatableValueParser.m44169h(jsonReader, lottieComposition);
                    continue;
                case 3:
                    gradientType = jsonReader.mo44250j() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    break;
                case 4:
                    animatablePointValueM44170i = AnimatableValueParser.m44170i(jsonReader, lottieComposition);
                    continue;
                case 5:
                    animatablePointValueM44170i2 = AnimatableValueParser.m44170i(jsonReader, lottieComposition);
                    continue;
                case 6:
                    animatableFloatValueM44166e = AnimatableValueParser.m44166e(jsonReader, lottieComposition);
                    continue;
                case 7:
                    lineCapType = ShapeStroke.LineCapType.values()[jsonReader.mo44250j() - 1];
                    break;
                case 8:
                    lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.mo44250j() - 1];
                    break;
                case 9:
                    fMo44249i = (float) jsonReader.mo44249i();
                    break;
                case 10:
                    zMo44248h = jsonReader.mo44248h();
                    continue;
                case 11:
                    jsonReader.mo44243b();
                    while (jsonReader.mo44247g()) {
                        jsonReader.mo44244c();
                        String strMo44252l2 = null;
                        AnimatableFloatValue animatableFloatValueM44166e2 = null;
                        while (jsonReader.mo44247g()) {
                            int iMo44255q2 = jsonReader.mo44255q(f51700c);
                            if (iMo44255q2 != 0) {
                                AnimatableFloatValue animatableFloatValue2 = animatableFloatValue;
                                if (iMo44255q2 != 1) {
                                    jsonReader.mo44256r();
                                    jsonReader.mo44257s();
                                } else {
                                    animatableFloatValueM44166e2 = AnimatableValueParser.m44166e(jsonReader, lottieComposition);
                                }
                                animatableFloatValue = animatableFloatValue2;
                            } else {
                                strMo44252l2 = jsonReader.mo44252l();
                            }
                        }
                        AnimatableFloatValue animatableFloatValue3 = animatableFloatValue;
                        jsonReader.mo44246e();
                        if (strMo44252l2.equals("o")) {
                            animatableFloatValue = animatableFloatValueM44166e2;
                        } else {
                            if (strMo44252l2.equals(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D) || strMo44252l2.equals("g")) {
                                lottieComposition.m43621u(true);
                                arrayList.add(animatableFloatValueM44166e2);
                            }
                            animatableFloatValue = animatableFloatValue3;
                        }
                    }
                    AnimatableFloatValue animatableFloatValue4 = animatableFloatValue;
                    jsonReader.mo44245d();
                    if (arrayList.size() == 1) {
                        arrayList.add((AnimatableFloatValue) arrayList.get(0));
                    }
                    animatableFloatValue = animatableFloatValue4;
                    continue;
                default:
                    jsonReader.mo44256r();
                    jsonReader.mo44257s();
                    continue;
            }
            strMo44252l = strMo44252l;
        }
        String str = strMo44252l;
        if (animatableIntegerValue == null) {
            animatableIntegerValue = new AnimatableIntegerValue(Collections.singletonList(new Keyframe(100)));
        }
        return new GradientStroke(str, gradientType, animatableGradientColorValueM44168g, animatableIntegerValue, animatablePointValueM44170i, animatablePointValueM44170i2, animatableFloatValueM44166e, lineCapType, lineJoinType, fMo44249i, arrayList, animatableFloatValue, zMo44248h);
    }
}
