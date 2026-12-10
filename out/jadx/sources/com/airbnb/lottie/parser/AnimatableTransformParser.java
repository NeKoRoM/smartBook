package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePathValue;
import com.airbnb.lottie.model.animatable.AnimatableScaleValue;
import com.airbnb.lottie.model.animatable.AnimatableSplitDimensionPathValue;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.ScaleXY;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes.dex */
public class AnimatableTransformParser {

    /* JADX INFO: renamed from: a */
    private static final JsonReader.Options f51670a = JsonReader.Options.m44259a("a", TtmlNode.TAG_P, "s", "rz", "r", "o", "so", "eo", "sk", "sa");

    /* JADX INFO: renamed from: b */
    private static final JsonReader.Options f51671b = JsonReader.Options.m44259a(CampaignEx.JSON_KEY_AD_K);

    /* JADX INFO: renamed from: a */
    private static boolean m44155a(AnimatablePathValue animatablePathValue) {
        return animatablePathValue == null || (animatablePathValue.mo43943l() && ((PointF) ((Keyframe) animatablePathValue.mo43945n().get(0)).f51825b).equals(0.0f, 0.0f));
    }

    /* JADX INFO: renamed from: b */
    private static boolean m44156b(AnimatableValue animatableValue) {
        return animatableValue == null || (!(animatableValue instanceof AnimatableSplitDimensionPathValue) && animatableValue.mo43943l() && ((PointF) ((Keyframe) animatableValue.mo43945n().get(0)).f51825b).equals(0.0f, 0.0f));
    }

    /* JADX INFO: renamed from: c */
    private static boolean m44157c(AnimatableFloatValue animatableFloatValue) {
        return animatableFloatValue == null || (animatableFloatValue.mo43943l() && ((Float) ((Keyframe) animatableFloatValue.mo43945n().get(0)).f51825b).floatValue() == 0.0f);
    }

    /* JADX INFO: renamed from: d */
    private static boolean m44158d(AnimatableScaleValue animatableScaleValue) {
        return animatableScaleValue == null || (animatableScaleValue.mo43943l() && ((ScaleXY) ((Keyframe) animatableScaleValue.mo43945n().get(0)).f51825b).m44394a(1.0f, 1.0f));
    }

    /* JADX INFO: renamed from: e */
    private static boolean m44159e(AnimatableFloatValue animatableFloatValue) {
        return animatableFloatValue == null || (animatableFloatValue.mo43943l() && ((Float) ((Keyframe) animatableFloatValue.mo43945n().get(0)).f51825b).floatValue() == 0.0f);
    }

    /* JADX INFO: renamed from: f */
    private static boolean m44160f(AnimatableFloatValue animatableFloatValue) {
        return animatableFloatValue == null || (animatableFloatValue.mo43943l() && ((Float) ((Keyframe) animatableFloatValue.mo43945n().get(0)).f51825b).floatValue() == 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    /* JADX WARN: Code duplicated, block: B:24:0x0090  */
    /* JADX WARN: Code duplicated, block: B:26:0x009f  */
    /* JADX INFO: renamed from: g */
    public static AnimatableTransform m44161g(JsonReader jsonReader, LottieComposition lottieComposition) {
        AnimatableFloatValue animatableFloatValueM44167f;
        boolean z2 = false;
        boolean z3 = jsonReader.mo44253n() == JsonReader.Token.BEGIN_OBJECT;
        if (z3) {
            jsonReader.mo44244c();
        }
        AnimatableFloatValue animatableFloatValue = null;
        AnimatablePathValue animatablePathValueM44151a = null;
        AnimatableValue animatableValueM44152b = null;
        AnimatableScaleValue animatableScaleValueM44171j = null;
        AnimatableFloatValue animatableFloatValueM44167f2 = null;
        AnimatableFloatValue animatableFloatValueM44167f3 = null;
        AnimatableIntegerValue animatableIntegerValueM44169h = null;
        AnimatableFloatValue animatableFloatValueM44167f4 = null;
        AnimatableFloatValue animatableFloatValueM44167f5 = null;
        while (jsonReader.mo44247g()) {
            switch (jsonReader.mo44255q(f51670a)) {
                case 0:
                    jsonReader.mo44244c();
                    while (jsonReader.mo44247g()) {
                        if (jsonReader.mo44255q(f51671b) != 0) {
                            jsonReader.mo44256r();
                            jsonReader.mo44257s();
                        } else {
                            animatablePathValueM44151a = AnimatablePathValueParser.m44151a(jsonReader, lottieComposition);
                        }
                    }
                    jsonReader.mo44246e();
                    z2 = false;
                    break;
                case 1:
                    animatableValueM44152b = AnimatablePathValueParser.m44152b(jsonReader, lottieComposition);
                    z2 = false;
                    break;
                case 2:
                    animatableScaleValueM44171j = AnimatableValueParser.m44171j(jsonReader, lottieComposition);
                    z2 = false;
                    break;
                case 3:
                    lottieComposition.m43601a("Lottie doesn't support 3D layers.");
                    animatableFloatValueM44167f = AnimatableValueParser.m44167f(jsonReader, lottieComposition, z2);
                    if (animatableFloatValueM44167f.mo43945n().isEmpty()) {
                        if (((Keyframe) animatableFloatValueM44167f.mo43945n().get(0)).f51825b == null) {
                            animatableFloatValueM44167f.mo43945n().set(0, new Keyframe(lottieComposition, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(lottieComposition.m43606f())));
                        }
                        animatableFloatValue = animatableFloatValueM44167f;
                        z2 = false;
                    } else {
                        animatableFloatValueM44167f.mo43945n().add(new Keyframe(lottieComposition, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(lottieComposition.m43606f())));
                    }
                    animatableFloatValue = animatableFloatValueM44167f;
                    z2 = false;
                    break;
                case 4:
                    animatableFloatValueM44167f = AnimatableValueParser.m44167f(jsonReader, lottieComposition, z2);
                    if (animatableFloatValueM44167f.mo43945n().isEmpty()) {
                        if (((Keyframe) animatableFloatValueM44167f.mo43945n().get(0)).f51825b == null) {
                            animatableFloatValueM44167f.mo43945n().set(0, new Keyframe(lottieComposition, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(lottieComposition.m43606f())));
                        }
                        animatableFloatValue = animatableFloatValueM44167f;
                        z2 = false;
                    } else {
                        animatableFloatValueM44167f.mo43945n().add(new Keyframe(lottieComposition, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(lottieComposition.m43606f())));
                    }
                    animatableFloatValue = animatableFloatValueM44167f;
                    z2 = false;
                    break;
                case 5:
                    animatableIntegerValueM44169h = AnimatableValueParser.m44169h(jsonReader, lottieComposition);
                    break;
                case 6:
                    animatableFloatValueM44167f4 = AnimatableValueParser.m44167f(jsonReader, lottieComposition, z2);
                    break;
                case 7:
                    animatableFloatValueM44167f5 = AnimatableValueParser.m44167f(jsonReader, lottieComposition, z2);
                    break;
                case 8:
                    animatableFloatValueM44167f2 = AnimatableValueParser.m44167f(jsonReader, lottieComposition, z2);
                    break;
                case 9:
                    animatableFloatValueM44167f3 = AnimatableValueParser.m44167f(jsonReader, lottieComposition, z2);
                    break;
                default:
                    jsonReader.mo44256r();
                    jsonReader.mo44257s();
                    break;
            }
        }
        if (z3) {
            jsonReader.mo44246e();
        }
        AnimatablePathValue animatablePathValue = m44155a(animatablePathValueM44151a) ? null : animatablePathValueM44151a;
        AnimatableValue animatableValue = m44156b(animatableValueM44152b) ? null : animatableValueM44152b;
        AnimatableFloatValue animatableFloatValue2 = m44157c(animatableFloatValue) ? null : animatableFloatValue;
        if (m44158d(animatableScaleValueM44171j)) {
            animatableScaleValueM44171j = null;
        }
        return new AnimatableTransform(animatablePathValue, animatableValue, animatableScaleValueM44171j, animatableFloatValue2, animatableIntegerValueM44169h, animatableFloatValueM44167f4, animatableFloatValueM44167f5, m44160f(animatableFloatValueM44167f2) ? null : animatableFloatValueM44167f2, m44159e(animatableFloatValueM44167f3) ? null : animatableFloatValueM44167f3);
    }
}
