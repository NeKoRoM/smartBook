package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes2.dex */
public class IntegerParser implements ValueParser<Integer> {

    /* JADX INFO: renamed from: a */
    public static final IntegerParser f51701a = new IntegerParser();

    private IntegerParser() {
    }

    @Override // com.airbnb.lottie.parser.ValueParser
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer mo44176a(JsonReader jsonReader, float f3) {
        return Integer.valueOf(Math.round(JsonUtils.m44204g(jsonReader) * f3));
    }
}
