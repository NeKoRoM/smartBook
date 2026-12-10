package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes.dex */
public class PathParser implements ValueParser<PointF> {

    /* JADX INFO: renamed from: a */
    public static final PathParser f51718a = new PathParser();

    private PathParser() {
    }

    @Override // com.airbnb.lottie.parser.ValueParser
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF mo44176a(JsonReader jsonReader, float f3) {
        return JsonUtils.m44202e(jsonReader, f3);
    }
}
