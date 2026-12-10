package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes14.dex */
class ShapeGroupParser {

    /* JADX INFO: renamed from: a */
    private static final JsonReader.Options f51728a = JsonReader.Options.m44259a("nm", "hd", "it");

    /* JADX INFO: renamed from: a */
    static ShapeGroup m44235a(JsonReader jsonReader, LottieComposition lottieComposition) {
        ArrayList arrayList = new ArrayList();
        String strMo44252l = null;
        boolean zMo44248h = false;
        while (jsonReader.mo44247g()) {
            int iMo44255q = jsonReader.mo44255q(f51728a);
            if (iMo44255q == 0) {
                strMo44252l = jsonReader.mo44252l();
            } else if (iMo44255q == 1) {
                zMo44248h = jsonReader.mo44248h();
            } else if (iMo44255q != 2) {
                jsonReader.mo44257s();
            } else {
                jsonReader.mo44243b();
                while (jsonReader.mo44247g()) {
                    ContentModel contentModelM44178a = ContentModelParser.m44178a(jsonReader, lottieComposition);
                    if (contentModelM44178a != null) {
                        arrayList.add(contentModelM44178a);
                    }
                }
                jsonReader.mo44245d();
            }
        }
        return new ShapeGroup(strMo44252l, arrayList, zMo44248h);
    }
}
