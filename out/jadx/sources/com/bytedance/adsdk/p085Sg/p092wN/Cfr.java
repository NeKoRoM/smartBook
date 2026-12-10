package com.bytedance.adsdk.p085Sg.p092wN;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
public class Cfr implements InterfaceC5795zG<PointF> {
    public static final Cfr YFl = new Cfr();

    private Cfr() {
    }

    @Override // com.bytedance.adsdk.p085Sg.p092wN.InterfaceC5795zG
    /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
    public PointF mo56430Sg(JsonReader jsonReader, float f3) throws IOException {
        JsonToken jsonTokenPeek = jsonReader.peek();
        if (jsonTokenPeek != JsonToken.BEGIN_ARRAY && jsonTokenPeek != JsonToken.BEGIN_OBJECT) {
            if (jsonTokenPeek != JsonToken.NUMBER) {
                throw new IllegalArgumentException("Cannot convert json to point. Next token is ".concat(String.valueOf(jsonTokenPeek)));
            }
            PointF pointF = new PointF(((float) jsonReader.nextDouble()) * f3, ((float) jsonReader.nextDouble()) * f3);
            while (jsonReader.hasNext()) {
                jsonReader.skipValue();
            }
            return pointF;
        }
        return C5790qO.m56441Sg(jsonReader, f3);
    }
}
