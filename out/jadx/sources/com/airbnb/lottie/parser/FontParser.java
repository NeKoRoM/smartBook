package com.airbnb.lottie.parser;

import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes9.dex */
class FontParser {

    /* JADX INFO: renamed from: a */
    private static final JsonReader.Options f51694a = JsonReader.Options.m44259a("fFamily", "fName", "fStyle", "ascent");

    /* JADX INFO: renamed from: a */
    static Font m44189a(JsonReader jsonReader) {
        jsonReader.mo44244c();
        String strMo44252l = null;
        String strMo44252l2 = null;
        String strMo44252l3 = null;
        float fMo44249i = 0.0f;
        while (jsonReader.mo44247g()) {
            int iMo44255q = jsonReader.mo44255q(f51694a);
            if (iMo44255q == 0) {
                strMo44252l = jsonReader.mo44252l();
            } else if (iMo44255q == 1) {
                strMo44252l2 = jsonReader.mo44252l();
            } else if (iMo44255q == 2) {
                strMo44252l3 = jsonReader.mo44252l();
            } else if (iMo44255q != 3) {
                jsonReader.mo44256r();
                jsonReader.mo44257s();
            } else {
                fMo44249i = (float) jsonReader.mo44249i();
            }
        }
        jsonReader.mo44246e();
        return new Font(strMo44252l, strMo44252l2, strMo44252l3, fMo44249i);
    }
}
