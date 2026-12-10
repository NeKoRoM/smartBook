package com.airbnb.lottie.parser;

import android.graphics.Path;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.content.ShapeFill;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.value.Keyframe;
import java.util.Collections;

/* JADX INFO: loaded from: classes13.dex */
class ShapeFillParser {

    /* JADX INFO: renamed from: a */
    private static final JsonReader.Options f51727a = JsonReader.Options.m44259a("nm", "c", "o", "fillEnabled", "r", "hd");

    /* JADX INFO: renamed from: a */
    static ShapeFill m44234a(JsonReader jsonReader, LottieComposition lottieComposition) {
        AnimatableIntegerValue animatableIntegerValue = null;
        String strMo44252l = null;
        AnimatableColorValue animatableColorValueM44164c = null;
        int iMo44250j = 1;
        boolean zMo44248h = false;
        boolean zMo44248h2 = false;
        while (jsonReader.mo44247g()) {
            int iMo44255q = jsonReader.mo44255q(f51727a);
            if (iMo44255q == 0) {
                strMo44252l = jsonReader.mo44252l();
            } else if (iMo44255q == 1) {
                animatableColorValueM44164c = AnimatableValueParser.m44164c(jsonReader, lottieComposition);
            } else if (iMo44255q == 2) {
                animatableIntegerValue = AnimatableValueParser.m44169h(jsonReader, lottieComposition);
            } else if (iMo44255q == 3) {
                zMo44248h = jsonReader.mo44248h();
            } else if (iMo44255q == 4) {
                iMo44250j = jsonReader.mo44250j();
            } else if (iMo44255q != 5) {
                jsonReader.mo44256r();
                jsonReader.mo44257s();
            } else {
                zMo44248h2 = jsonReader.mo44248h();
            }
        }
        if (animatableIntegerValue == null) {
            animatableIntegerValue = new AnimatableIntegerValue(Collections.singletonList(new Keyframe(100)));
        }
        return new ShapeFill(strMo44252l, zMo44248h, iMo44250j == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, animatableColorValueM44164c, animatableIntegerValue, zMo44248h2);
    }
}
