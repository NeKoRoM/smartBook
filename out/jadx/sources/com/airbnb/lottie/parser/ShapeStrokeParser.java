package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.value.Keyframe;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes14.dex */
class ShapeStrokeParser {

    /* JADX INFO: renamed from: a */
    private static final JsonReader.Options f51730a = JsonReader.Options.m44259a("nm", "c", "w", "o", "lc", "lj", "ml", "hd", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D);

    /* JADX INFO: renamed from: b */
    private static final JsonReader.Options f51731b = JsonReader.Options.m44259a(C13832nb.f102296q, "v");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX INFO: renamed from: a */
    static ShapeStroke m44237a(JsonReader jsonReader, LottieComposition lottieComposition) {
        ArrayList arrayList = new ArrayList();
        String strMo44252l = null;
        AnimatableFloatValue animatableFloatValue = null;
        AnimatableColorValue animatableColorValueM44164c = null;
        AnimatableFloatValue animatableFloatValueM44166e = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        float fMo44249i = 0.0f;
        boolean zMo44248h = false;
        AnimatableIntegerValue animatableIntegerValueM44169h = null;
        while (jsonReader.mo44247g()) {
            switch (jsonReader.mo44255q(f51730a)) {
                case 0:
                    strMo44252l = jsonReader.mo44252l();
                    break;
                case 1:
                    animatableColorValueM44164c = AnimatableValueParser.m44164c(jsonReader, lottieComposition);
                    break;
                case 2:
                    animatableFloatValueM44166e = AnimatableValueParser.m44166e(jsonReader, lottieComposition);
                    break;
                case 3:
                    animatableIntegerValueM44169h = AnimatableValueParser.m44169h(jsonReader, lottieComposition);
                    break;
                case 4:
                    lineCapType = ShapeStroke.LineCapType.values()[jsonReader.mo44250j() - 1];
                    break;
                case 5:
                    lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.mo44250j() - 1];
                    break;
                case 6:
                    fMo44249i = (float) jsonReader.mo44249i();
                    break;
                case 7:
                    zMo44248h = jsonReader.mo44248h();
                    break;
                case 8:
                    jsonReader.mo44243b();
                    while (jsonReader.mo44247g()) {
                        jsonReader.mo44244c();
                        String strMo44252l2 = null;
                        AnimatableFloatValue animatableFloatValueM44166e2 = null;
                        while (jsonReader.mo44247g()) {
                            int iMo44255q = jsonReader.mo44255q(f51731b);
                            if (iMo44255q == 0) {
                                strMo44252l2 = jsonReader.mo44252l();
                            } else if (iMo44255q != 1) {
                                jsonReader.mo44256r();
                                jsonReader.mo44257s();
                            } else {
                                animatableFloatValueM44166e2 = AnimatableValueParser.m44166e(jsonReader, lottieComposition);
                            }
                        }
                        jsonReader.mo44246e();
                        strMo44252l2.hashCode();
                        switch (strMo44252l2) {
                            case "d":
                            case "g":
                                lottieComposition.m43621u(true);
                                arrayList.add(animatableFloatValueM44166e2);
                                break;
                            case "o":
                                animatableFloatValue = animatableFloatValueM44166e2;
                                break;
                        }
                    }
                    jsonReader.mo44245d();
                    if (arrayList.size() == 1) {
                        arrayList.add((AnimatableFloatValue) arrayList.get(0));
                    }
                    break;
                default:
                    jsonReader.mo44257s();
                    break;
            }
        }
        return new ShapeStroke(strMo44252l, animatableFloatValue, arrayList, animatableColorValueM44164c, animatableIntegerValueM44169h == null ? new AnimatableIntegerValue(Collections.singletonList(new Keyframe(100))) : animatableIntegerValueM44169h, animatableFloatValueM44166e, lineCapType, lineJoinType, fMo44249i, zMo44248h);
    }
}
