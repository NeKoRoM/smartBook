package com.bytedance.adsdk.p085Sg.p092wN;

import android.util.JsonReader;
import android.util.JsonToken;
import com.bytedance.adsdk.p085Sg.DSW.C5676tN;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public class Sco implements InterfaceC5795zG<C5676tN> {
    public static final Sco YFl = new Sco();

    private Sco() {
    }

    @Override // com.bytedance.adsdk.p085Sg.p092wN.InterfaceC5795zG
    /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
    public C5676tN mo56430Sg(JsonReader jsonReader, float f3) throws IOException {
        boolean z2 = jsonReader.peek() == JsonToken.BEGIN_ARRAY;
        if (z2) {
            jsonReader.beginArray();
        }
        float fNextDouble = (float) jsonReader.nextDouble();
        float fNextDouble2 = (float) jsonReader.nextDouble();
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        if (z2) {
            jsonReader.endArray();
        }
        return new C5676tN((fNextDouble / 100.0f) * f3, (fNextDouble2 / 100.0f) * f3);
    }
}
