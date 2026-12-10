package com.airbnb.lottie.parser;

import android.graphics.Color;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes3.dex */
public class ColorParser implements ValueParser<Integer> {

    /* JADX INFO: renamed from: a */
    public static final ColorParser f51675a = new ColorParser();

    private ColorParser() {
    }

    @Override // com.airbnb.lottie.parser.ValueParser
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer mo44176a(JsonReader jsonReader, float f3) {
        boolean z2 = jsonReader.mo44253n() == JsonReader.Token.BEGIN_ARRAY;
        if (z2) {
            jsonReader.mo44243b();
        }
        double dMo44249i = jsonReader.mo44249i();
        double dMo44249i2 = jsonReader.mo44249i();
        double dMo44249i3 = jsonReader.mo44249i();
        double dMo44249i4 = jsonReader.mo44253n() == JsonReader.Token.NUMBER ? jsonReader.mo44249i() : 1.0d;
        if (z2) {
            jsonReader.mo44245d();
        }
        if (dMo44249i <= 1.0d && dMo44249i2 <= 1.0d && dMo44249i3 <= 1.0d) {
            dMo44249i *= 255.0d;
            dMo44249i2 *= 255.0d;
            dMo44249i3 *= 255.0d;
            if (dMo44249i4 <= 1.0d) {
                dMo44249i4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dMo44249i4, (int) dMo44249i, (int) dMo44249i2, (int) dMo44249i3));
    }
}
