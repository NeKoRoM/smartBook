package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes2.dex */
public class FloatParser implements ValueParser<Float> {

    /* JADX INFO: renamed from: a */
    public static final FloatParser f51691a = new FloatParser();

    private FloatParser() {
    }

    @Override // com.airbnb.lottie.parser.ValueParser
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Float mo44176a(JsonReader jsonReader, float f3) {
        return Float.valueOf(JsonUtils.m44204g(jsonReader) * f3);
    }
}
