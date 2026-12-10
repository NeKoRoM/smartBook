package com.airbnb.lottie.parser;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
class JsonUtils {

    /* JADX INFO: renamed from: a */
    private static final JsonReader.Options f51702a = JsonReader.Options.m44259a("x", "y");

    /* JADX INFO: renamed from: com.airbnb.lottie.parser.JsonUtils$1 */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class C38671 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f51703a;

        static {
            int[] iArr = new int[JsonReader.Token.values().length];
            f51703a = iArr;
            try {
                iArr[JsonReader.Token.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f51703a[JsonReader.Token.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f51703a[JsonReader.Token.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static PointF m44198a(JsonReader jsonReader, float f3) {
        jsonReader.mo44243b();
        float fMo44249i = (float) jsonReader.mo44249i();
        float fMo44249i2 = (float) jsonReader.mo44249i();
        while (jsonReader.mo44253n() != JsonReader.Token.END_ARRAY) {
            jsonReader.mo44257s();
        }
        jsonReader.mo44245d();
        return new PointF(fMo44249i * f3, fMo44249i2 * f3);
    }

    /* JADX INFO: renamed from: b */
    private static PointF m44199b(JsonReader jsonReader, float f3) {
        float fMo44249i = (float) jsonReader.mo44249i();
        float fMo44249i2 = (float) jsonReader.mo44249i();
        while (jsonReader.mo44247g()) {
            jsonReader.mo44257s();
        }
        return new PointF(fMo44249i * f3, fMo44249i2 * f3);
    }

    /* JADX INFO: renamed from: c */
    private static PointF m44200c(JsonReader jsonReader, float f3) {
        jsonReader.mo44244c();
        float fM44204g = 0.0f;
        float fM44204g2 = 0.0f;
        while (jsonReader.mo44247g()) {
            int iMo44255q = jsonReader.mo44255q(f51702a);
            if (iMo44255q == 0) {
                fM44204g = m44204g(jsonReader);
            } else if (iMo44255q != 1) {
                jsonReader.mo44256r();
                jsonReader.mo44257s();
            } else {
                fM44204g2 = m44204g(jsonReader);
            }
        }
        jsonReader.mo44246e();
        return new PointF(fM44204g * f3, fM44204g2 * f3);
    }

    /* JADX INFO: renamed from: d */
    static int m44201d(JsonReader jsonReader) {
        jsonReader.mo44243b();
        int iMo44249i = (int) (jsonReader.mo44249i() * 255.0d);
        int iMo44249i2 = (int) (jsonReader.mo44249i() * 255.0d);
        int iMo44249i3 = (int) (jsonReader.mo44249i() * 255.0d);
        while (jsonReader.mo44247g()) {
            jsonReader.mo44257s();
        }
        jsonReader.mo44245d();
        return Color.argb(255, iMo44249i, iMo44249i2, iMo44249i3);
    }

    /* JADX INFO: renamed from: e */
    static PointF m44202e(JsonReader jsonReader, float f3) {
        int i3 = C38671.f51703a[jsonReader.mo44253n().ordinal()];
        if (i3 == 1) {
            return m44199b(jsonReader, f3);
        }
        if (i3 == 2) {
            return m44198a(jsonReader, f3);
        }
        if (i3 == 3) {
            return m44200c(jsonReader, f3);
        }
        throw new IllegalArgumentException("Unknown point starts with " + jsonReader.mo44253n());
    }

    /* JADX INFO: renamed from: f */
    static List m44203f(JsonReader jsonReader, float f3) {
        ArrayList arrayList = new ArrayList();
        jsonReader.mo44243b();
        while (jsonReader.mo44253n() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.mo44243b();
            arrayList.add(m44202e(jsonReader, f3));
            jsonReader.mo44245d();
        }
        jsonReader.mo44245d();
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    static float m44204g(JsonReader jsonReader) {
        JsonReader.Token tokenMo44253n = jsonReader.mo44253n();
        int i3 = C38671.f51703a[tokenMo44253n.ordinal()];
        if (i3 == 1) {
            return (float) jsonReader.mo44249i();
        }
        if (i3 != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + tokenMo44253n);
        }
        jsonReader.mo44243b();
        float fMo44249i = (float) jsonReader.mo44249i();
        while (jsonReader.mo44247g()) {
            jsonReader.mo44257s();
        }
        jsonReader.mo44245d();
        return fMo44249i;
    }
}
