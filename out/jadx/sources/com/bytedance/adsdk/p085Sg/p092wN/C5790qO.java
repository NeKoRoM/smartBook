package com.bytedance.adsdk.p085Sg.p092wN;

import android.graphics.Color;
import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import com.bytedance.component.sdk.annotation.ColorInt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.wN.qO */
/* JADX INFO: loaded from: classes7.dex */
class C5790qO {

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.wN.qO$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes10.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] YFl;

        static {
            int[] iArr = new int[JsonToken.values().length];
            YFl = iArr;
            try {
                iArr[JsonToken.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                YFl[JsonToken.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                YFl[JsonToken.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static PointF AlY(JsonReader jsonReader, float f3) throws IOException {
        jsonReader.beginArray();
        float fNextDouble = (float) jsonReader.nextDouble();
        float fNextDouble2 = (float) jsonReader.nextDouble();
        while (jsonReader.peek() != JsonToken.END_ARRAY) {
            jsonReader.skipValue();
        }
        jsonReader.endArray();
        return new PointF(fNextDouble * f3, fNextDouble2 * f3);
    }

    /* JADX INFO: renamed from: Sg */
    static float m56440Sg(JsonReader jsonReader) throws IOException {
        JsonToken jsonTokenPeek = jsonReader.peek();
        int i3 = AnonymousClass1.YFl[jsonTokenPeek.ordinal()];
        if (i3 == 1) {
            return (float) jsonReader.nextDouble();
        }
        if (i3 != 2) {
            throw new IllegalArgumentException("Unknown value for token of type ".concat(String.valueOf(jsonTokenPeek)));
        }
        jsonReader.beginArray();
        float fNextDouble = (float) jsonReader.nextDouble();
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        jsonReader.endArray();
        return fNextDouble;
    }

    /* JADX INFO: renamed from: Sg */
    static PointF m56441Sg(JsonReader jsonReader, float f3) throws IOException {
        int i3 = AnonymousClass1.YFl[jsonReader.peek().ordinal()];
        if (i3 == 1) {
            return m56442tN(jsonReader, f3);
        }
        if (i3 == 2) {
            return AlY(jsonReader, f3);
        }
        if (i3 == 3) {
            return m56443wN(jsonReader, f3);
        }
        throw new IllegalArgumentException("Unknown point starts with " + jsonReader.peek());
    }

    @ColorInt
    static int YFl(JsonReader jsonReader) throws IOException {
        jsonReader.beginArray();
        int iNextDouble = (int) (jsonReader.nextDouble() * 255.0d);
        int iNextDouble2 = (int) (jsonReader.nextDouble() * 255.0d);
        int iNextDouble3 = (int) (jsonReader.nextDouble() * 255.0d);
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        jsonReader.endArray();
        return Color.argb(255, iNextDouble, iNextDouble2, iNextDouble3);
    }

    static List<PointF> YFl(JsonReader jsonReader, float f3) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
            arrayList.add(m56441Sg(jsonReader, f3));
            jsonReader.endArray();
        }
        jsonReader.endArray();
        return arrayList;
    }

    /* JADX INFO: renamed from: tN */
    private static PointF m56442tN(JsonReader jsonReader, float f3) throws IOException {
        float fNextDouble = (float) jsonReader.nextDouble();
        float fNextDouble2 = (float) jsonReader.nextDouble();
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        return new PointF(fNextDouble * f3, fNextDouble2 * f3);
    }

    /* JADX INFO: renamed from: wN */
    private static PointF m56443wN(JsonReader jsonReader, float f3) throws IOException {
        jsonReader.beginObject();
        float fM56440Sg = 0.0f;
        float fM56440Sg2 = 0.0f;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("x")) {
                fM56440Sg = m56440Sg(jsonReader);
            } else if (strNextName.equals("y")) {
                fM56440Sg2 = m56440Sg(jsonReader);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return new PointF(fM56440Sg * f3, fM56440Sg2 * f3);
    }
}
