package com.airbnb.lottie.parser;

import com.airbnb.lottie.model.content.MergePaths;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes4.dex */
class MergePathsParser {

    /* JADX INFO: renamed from: a */
    private static final JsonReader.Options f51717a = JsonReader.Options.m44259a("nm", "mm", "hd");

    /* JADX INFO: renamed from: a */
    static MergePaths m44224a(JsonReader jsonReader) {
        String strMo44252l = null;
        MergePaths.MergePathsMode mergePathsModeM43997a = null;
        boolean zMo44248h = false;
        while (jsonReader.mo44247g()) {
            int iMo44255q = jsonReader.mo44255q(f51717a);
            if (iMo44255q == 0) {
                strMo44252l = jsonReader.mo44252l();
            } else if (iMo44255q == 1) {
                mergePathsModeM43997a = MergePaths.MergePathsMode.m43997a(jsonReader.mo44250j());
            } else if (iMo44255q != 2) {
                jsonReader.mo44256r();
                jsonReader.mo44257s();
            } else {
                zMo44248h = jsonReader.mo44248h();
            }
        }
        return new MergePaths(strMo44252l, mergePathsModeM43997a, zMo44248h);
    }
}
