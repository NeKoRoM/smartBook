package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.value.ScaleXY;

/* JADX INFO: loaded from: classes12.dex */
public class ScaleXYParser implements ValueParser<ScaleXY> {

    /* JADX INFO: renamed from: a */
    public static final ScaleXYParser f51724a = new ScaleXYParser();

    private ScaleXYParser() {
    }

    @Override // com.airbnb.lottie.parser.ValueParser
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScaleXY mo44176a(JsonReader jsonReader, float f3) {
        boolean z2 = jsonReader.mo44253n() == JsonReader.Token.BEGIN_ARRAY;
        if (z2) {
            jsonReader.mo44243b();
        }
        float fMo44249i = (float) jsonReader.mo44249i();
        float fMo44249i2 = (float) jsonReader.mo44249i();
        while (jsonReader.mo44247g()) {
            jsonReader.mo44257s();
        }
        if (z2) {
            jsonReader.mo44245d();
        }
        return new ScaleXY((fMo44249i / 100.0f) * f3, (fMo44249i2 / 100.0f) * f3);
    }
}
