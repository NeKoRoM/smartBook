package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.animation.keyframe.PathKeyframe;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Utils;

/* JADX INFO: loaded from: classes13.dex */
class PathKeyframeParser {
    /* JADX INFO: renamed from: a */
    static PathKeyframe m44225a(JsonReader jsonReader, LottieComposition lottieComposition) {
        return new PathKeyframe(lottieComposition, KeyframeParser.m44207c(jsonReader, lottieComposition, Utils.m44350e(), PathParser.f51718a, jsonReader.mo44253n() == JsonReader.Token.BEGIN_OBJECT, false));
    }
}
