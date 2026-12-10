package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes3.dex */
public class PointFParser implements ValueParser<PointF> {

    /* JADX INFO: renamed from: a */
    public static final PointFParser f51719a = new PointFParser();

    private PointFParser() {
    }

    @Override // com.airbnb.lottie.parser.ValueParser
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF mo44176a(JsonReader jsonReader, float f3) {
        JsonReader.Token tokenMo44253n = jsonReader.mo44253n();
        if (tokenMo44253n != JsonReader.Token.BEGIN_ARRAY && tokenMo44253n != JsonReader.Token.BEGIN_OBJECT) {
            if (tokenMo44253n == JsonReader.Token.NUMBER) {
                PointF pointF = new PointF(((float) jsonReader.mo44249i()) * f3, ((float) jsonReader.mo44249i()) * f3);
                while (jsonReader.mo44247g()) {
                    jsonReader.mo44257s();
                }
                return pointF;
            }
            throw new IllegalArgumentException("Cannot convert json to point. Next token is " + tokenMo44253n);
        }
        return JsonUtils.m44202e(jsonReader, f3);
    }
}
