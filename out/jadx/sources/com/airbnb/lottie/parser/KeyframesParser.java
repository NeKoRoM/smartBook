package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.animation.keyframe.PathKeyframe;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.value.Keyframe;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
class KeyframesParser {

    /* JADX INFO: renamed from: a */
    static JsonReader.Options f51708a = JsonReader.Options.m44259a(CampaignEx.JSON_KEY_AD_K);

    /* JADX INFO: renamed from: a */
    static List m44213a(JsonReader jsonReader, LottieComposition lottieComposition, float f3, ValueParser valueParser, boolean z2) {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.mo44253n() == JsonReader.Token.STRING) {
            lottieComposition.m43601a("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.mo44244c();
        while (jsonReader.mo44247g()) {
            if (jsonReader.mo44255q(f51708a) != 0) {
                jsonReader.mo44257s();
            } else if (jsonReader.mo44253n() == JsonReader.Token.BEGIN_ARRAY) {
                jsonReader.mo44243b();
                if (jsonReader.mo44253n() == JsonReader.Token.NUMBER) {
                    arrayList.add(KeyframeParser.m44207c(jsonReader, lottieComposition, f3, valueParser, false, z2));
                } else {
                    while (jsonReader.mo44247g()) {
                        arrayList.add(KeyframeParser.m44207c(jsonReader, lottieComposition, f3, valueParser, true, z2));
                    }
                }
                jsonReader.mo44245d();
            } else {
                arrayList.add(KeyframeParser.m44207c(jsonReader, lottieComposition, f3, valueParser, false, z2));
            }
        }
        jsonReader.mo44246e();
        m44214b(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static void m44214b(List list) {
        int i3;
        Object obj;
        int size = list.size();
        int i4 = 0;
        while (true) {
            i3 = size - 1;
            if (i4 >= i3) {
                break;
            }
            Keyframe keyframe = (Keyframe) list.get(i4);
            i4++;
            Keyframe keyframe2 = (Keyframe) list.get(i4);
            keyframe.f51831h = Float.valueOf(keyframe2.f51830g);
            if (keyframe.f51826c == null && (obj = keyframe2.f51825b) != null) {
                keyframe.f51826c = obj;
                if (keyframe instanceof PathKeyframe) {
                    ((PathKeyframe) keyframe).m43881i();
                }
            }
        }
        Keyframe keyframe3 = (Keyframe) list.get(i3);
        if ((keyframe3.f51825b == null || keyframe3.f51826c == null) && list.size() > 1) {
            list.remove(keyframe3);
        }
    }
}
