package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableGradientColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.animatable.AnimatableScaleValue;
import com.airbnb.lottie.model.animatable.AnimatableShapeValue;
import com.airbnb.lottie.model.animatable.AnimatableTextFrame;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Utils;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class AnimatableValueParser {
    /* JADX INFO: renamed from: a */
    private static List m44162a(JsonReader jsonReader, float f3, LottieComposition lottieComposition, ValueParser valueParser) {
        return KeyframesParser.m44213a(jsonReader, lottieComposition, f3, valueParser, false);
    }

    /* JADX INFO: renamed from: b */
    private static List m44163b(JsonReader jsonReader, LottieComposition lottieComposition, ValueParser valueParser) {
        return KeyframesParser.m44213a(jsonReader, lottieComposition, 1.0f, valueParser, false);
    }

    /* JADX INFO: renamed from: c */
    static AnimatableColorValue m44164c(JsonReader jsonReader, LottieComposition lottieComposition) {
        return new AnimatableColorValue(m44163b(jsonReader, lottieComposition, ColorParser.f51675a));
    }

    /* JADX INFO: renamed from: d */
    static AnimatableTextFrame m44165d(JsonReader jsonReader, LottieComposition lottieComposition) {
        return new AnimatableTextFrame(m44163b(jsonReader, lottieComposition, DocumentDataParser.f51677a));
    }

    /* JADX INFO: renamed from: e */
    public static AnimatableFloatValue m44166e(JsonReader jsonReader, LottieComposition lottieComposition) {
        return m44167f(jsonReader, lottieComposition, true);
    }

    /* JADX INFO: renamed from: f */
    public static AnimatableFloatValue m44167f(JsonReader jsonReader, LottieComposition lottieComposition, boolean z2) {
        return new AnimatableFloatValue(m44162a(jsonReader, z2 ? Utils.m44350e() : 1.0f, lottieComposition, FloatParser.f51691a));
    }

    /* JADX INFO: renamed from: g */
    static AnimatableGradientColorValue m44168g(JsonReader jsonReader, LottieComposition lottieComposition, int i3) {
        return new AnimatableGradientColorValue(m44163b(jsonReader, lottieComposition, new GradientColorParser(i3)));
    }

    /* JADX INFO: renamed from: h */
    static AnimatableIntegerValue m44169h(JsonReader jsonReader, LottieComposition lottieComposition) {
        return new AnimatableIntegerValue(m44163b(jsonReader, lottieComposition, IntegerParser.f51701a));
    }

    /* JADX INFO: renamed from: i */
    static AnimatablePointValue m44170i(JsonReader jsonReader, LottieComposition lottieComposition) {
        return new AnimatablePointValue(KeyframesParser.m44213a(jsonReader, lottieComposition, Utils.m44350e(), PointFParser.f51719a, true));
    }

    /* JADX INFO: renamed from: j */
    static AnimatableScaleValue m44171j(JsonReader jsonReader, LottieComposition lottieComposition) {
        return new AnimatableScaleValue(m44163b(jsonReader, lottieComposition, ScaleXYParser.f51724a));
    }

    /* JADX INFO: renamed from: k */
    static AnimatableShapeValue m44172k(JsonReader jsonReader, LottieComposition lottieComposition) {
        return new AnimatableShapeValue(m44162a(jsonReader, Utils.m44350e(), lottieComposition, ShapeDataParser.f51725a));
    }
}
