package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatablePathValue;
import com.airbnb.lottie.model.animatable.AnimatableSplitDimensionPathValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes14.dex */
public class AnimatablePathValueParser {

    /* JADX INFO: renamed from: a */
    private static final JsonReader.Options f51667a = JsonReader.Options.m44259a(CampaignEx.JSON_KEY_AD_K, "x", "y");

    /* JADX INFO: renamed from: a */
    public static AnimatablePathValue m44151a(JsonReader jsonReader, LottieComposition lottieComposition) {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.mo44253n() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.mo44243b();
            while (jsonReader.mo44247g()) {
                arrayList.add(PathKeyframeParser.m44225a(jsonReader, lottieComposition));
            }
            jsonReader.mo44245d();
            KeyframesParser.m44214b(arrayList);
        } else {
            arrayList.add(new Keyframe(JsonUtils.m44202e(jsonReader, Utils.m44350e())));
        }
        return new AnimatablePathValue(arrayList);
    }

    /* JADX INFO: renamed from: b */
    static AnimatableValue m44152b(JsonReader jsonReader, LottieComposition lottieComposition) {
        jsonReader.mo44244c();
        AnimatablePathValue animatablePathValueM44151a = null;
        AnimatableFloatValue animatableFloatValueM44166e = null;
        AnimatableFloatValue animatableFloatValueM44166e2 = null;
        boolean z2 = false;
        while (jsonReader.mo44253n() != JsonReader.Token.END_OBJECT) {
            int iMo44255q = jsonReader.mo44255q(f51667a);
            if (iMo44255q == 0) {
                animatablePathValueM44151a = m44151a(jsonReader, lottieComposition);
            } else if (iMo44255q != 1) {
                if (iMo44255q != 2) {
                    jsonReader.mo44256r();
                    jsonReader.mo44257s();
                } else if (jsonReader.mo44253n() == JsonReader.Token.STRING) {
                    jsonReader.mo44257s();
                    z2 = true;
                } else {
                    animatableFloatValueM44166e2 = AnimatableValueParser.m44166e(jsonReader, lottieComposition);
                }
            } else if (jsonReader.mo44253n() == JsonReader.Token.STRING) {
                jsonReader.mo44257s();
                z2 = true;
            } else {
                animatableFloatValueM44166e = AnimatableValueParser.m44166e(jsonReader, lottieComposition);
            }
        }
        jsonReader.mo44246e();
        if (z2) {
            lottieComposition.m43601a("Lottie doesn't support expressions.");
        }
        return animatablePathValueM44151a != null ? animatablePathValueM44151a : new AnimatableSplitDimensionPathValue(animatableFloatValueM44166e, animatableFloatValueM44166e2);
    }
}
