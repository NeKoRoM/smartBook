package com.bytedance.adsdk.p085Sg.p092wN;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.SparseArray;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.adsdk.p085Sg.C5724lG;
import com.bytedance.adsdk.p085Sg.C5772wN;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.DSW.YFl;
import com.bytedance.adsdk.p085Sg.p091vc.C5770vc;
import com.bytedance.adsdk.p085Sg.p091vc.C5771wN;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.BuildConfig;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes9.dex */
class aIu {

    /* JADX INFO: renamed from: Sg */
    private static SparseArray<WeakReference<Interpolator>> f63371Sg;
    private static final Interpolator YFl = new LinearInterpolator();

    aIu() {
    }

    /* JADX WARN: Code duplicated, block: B:131:0x02c3  */
    /* JADX INFO: renamed from: Sg */
    private static <T> YFl<T> m56435Sg(DSW dsw, JsonReader jsonReader, float f3, InterfaceC5795zG<T> interfaceC5795zG) throws IOException {
        Interpolator interpolatorYFl;
        Interpolator interpolatorYFl2;
        T t2;
        Interpolator interpolatorYFl3;
        YFl<T> yFl;
        PointF pointF;
        String str;
        String str2;
        String str3;
        PointF pointF2;
        T t3;
        String str4 = "y";
        String str5 = "x";
        jsonReader.beginObject();
        PointF pointF3 = null;
        PointF pointFM56441Sg = null;
        PointF pointFM56441Sg2 = null;
        boolean z2 = false;
        PointF pointFM56441Sg3 = null;
        PointF pointFM56441Sg4 = null;
        PointF pointF4 = null;
        T tMo56430Sg = null;
        PointF pointF5 = null;
        PointF pointF6 = null;
        float fNextDouble = 0.0f;
        T tMo56430Sg2 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            byte b3 = -1;
            switch (strNextName.hashCode()) {
                case 101:
                    pointF = pointFM56441Sg2;
                    if (strNextName.equals("e")) {
                        b3 = 0;
                    }
                    break;
                case 104:
                    pointF = pointFM56441Sg2;
                    if (strNextName.equals("h")) {
                        b3 = 1;
                    }
                    break;
                case 105:
                    pointF = pointFM56441Sg2;
                    if (strNextName.equals("i")) {
                        b3 = 2;
                    }
                    break;
                case InterfaceC13347c3.d.b.f99518i /* 111 */:
                    pointF = pointFM56441Sg2;
                    if (strNextName.equals("o")) {
                        b3 = 3;
                    }
                    break;
                case BuildConfig.API_LEVEL /* 115 */:
                    pointF = pointFM56441Sg2;
                    if (strNextName.equals("s")) {
                        b3 = 4;
                    }
                    break;
                case 116:
                    pointF = pointFM56441Sg2;
                    if (strNextName.equals("t")) {
                        b3 = 5;
                    }
                    break;
                case 3701:
                    pointF = pointFM56441Sg2;
                    if (strNextName.equals("ti")) {
                        b3 = 6;
                    }
                    break;
                case 3707:
                    pointF = pointFM56441Sg2;
                    if (strNextName.equals("to")) {
                        b3 = 7;
                    }
                    break;
                default:
                    pointF = pointFM56441Sg2;
                    break;
            }
            switch (b3) {
                case 0:
                    str = str4;
                    tMo56430Sg2 = interfaceC5795zG.mo56430Sg(jsonReader, f3);
                    pointFM56441Sg2 = pointF;
                    tMo56430Sg = tMo56430Sg;
                    str4 = str;
                    break;
                case 1:
                    String str6 = str4;
                    String str7 = str5;
                    PointF pointF7 = pointFM56441Sg;
                    T t4 = tMo56430Sg;
                    PointF pointF8 = pointF5;
                    PointF pointF9 = pointF3;
                    z2 = jsonReader.nextInt() == 1;
                    pointF5 = pointF8;
                    pointF3 = pointF9;
                    pointFM56441Sg = pointF7;
                    pointFM56441Sg2 = pointF;
                    tMo56430Sg = t4;
                    str4 = str6;
                    str5 = str7;
                    break;
                case 2:
                    PointF pointF10 = pointFM56441Sg;
                    PointF pointF11 = pointF3;
                    if (jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                        jsonReader.beginObject();
                        float fNextDouble2 = 0.0f;
                        float fNextDouble3 = 0.0f;
                        float fNextDouble4 = 0.0f;
                        float fNextDouble5 = 0.0f;
                        while (jsonReader.hasNext()) {
                            String strNextName2 = jsonReader.nextName();
                            strNextName2.hashCode();
                            if (strNextName2.equals(str5)) {
                                str2 = str4;
                                str3 = str5;
                                JsonToken jsonTokenPeek = jsonReader.peek();
                                JsonToken jsonToken = JsonToken.NUMBER;
                                if (jsonTokenPeek == jsonToken) {
                                    fNextDouble4 = (float) jsonReader.nextDouble();
                                    fNextDouble2 = fNextDouble4;
                                } else {
                                    jsonReader.beginArray();
                                    PointF pointF12 = pointF5;
                                    fNextDouble2 = (float) jsonReader.nextDouble();
                                    fNextDouble4 = jsonReader.peek() == jsonToken ? (float) jsonReader.nextDouble() : fNextDouble2;
                                    jsonReader.endArray();
                                    pointF5 = pointF12;
                                }
                            } else if (strNextName2.equals(str4)) {
                                JsonToken jsonTokenPeek2 = jsonReader.peek();
                                JsonToken jsonToken2 = JsonToken.NUMBER;
                                if (jsonTokenPeek2 == jsonToken2) {
                                    str2 = str4;
                                    str3 = str5;
                                    fNextDouble5 = (float) jsonReader.nextDouble();
                                    fNextDouble3 = fNextDouble5;
                                } else {
                                    str2 = str4;
                                    str3 = str5;
                                    jsonReader.beginArray();
                                    fNextDouble3 = (float) jsonReader.nextDouble();
                                    fNextDouble5 = jsonReader.peek() == jsonToken2 ? (float) jsonReader.nextDouble() : fNextDouble3;
                                    jsonReader.endArray();
                                }
                            } else {
                                jsonReader.skipValue();
                            }
                            str4 = str2;
                            str5 = str3;
                        }
                        str = str4;
                        pointF6 = new PointF(fNextDouble2, fNextDouble3);
                        pointF3 = new PointF(fNextDouble4, fNextDouble5);
                        jsonReader.endObject();
                    } else {
                        str = str4;
                        pointFM56441Sg4 = C5790qO.m56441Sg(jsonReader, f3);
                        pointF3 = pointF11;
                    }
                    pointFM56441Sg = pointF10;
                    pointFM56441Sg2 = pointF;
                    tMo56430Sg = tMo56430Sg;
                    str4 = str;
                    break;
                case 3:
                    PointF pointF13 = pointFM56441Sg;
                    if (jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                        jsonReader.beginObject();
                        float fNextDouble6 = 0.0f;
                        float f4 = 0.0f;
                        float fNextDouble7 = 0.0f;
                        float fNextDouble8 = 0.0f;
                        while (jsonReader.hasNext()) {
                            pointF13 = pointF13;
                            String strNextName3 = jsonReader.nextName();
                            strNextName3.hashCode();
                            if (strNextName3.equals(str5)) {
                                T t5 = tMo56430Sg;
                                JsonToken jsonTokenPeek3 = jsonReader.peek();
                                JsonToken jsonToken3 = JsonToken.NUMBER;
                                if (jsonTokenPeek3 == jsonToken3) {
                                    fNextDouble7 = (float) jsonReader.nextDouble();
                                    tMo56430Sg = t5;
                                    fNextDouble6 = fNextDouble7;
                                } else {
                                    jsonReader.beginArray();
                                    PointF pointF14 = pointF3;
                                    fNextDouble6 = (float) jsonReader.nextDouble();
                                    fNextDouble7 = jsonReader.peek() == jsonToken3 ? (float) jsonReader.nextDouble() : fNextDouble6;
                                    jsonReader.endArray();
                                    pointF3 = pointF14;
                                    tMo56430Sg = t5;
                                }
                            } else if (strNextName3.equals(str4)) {
                                JsonToken jsonTokenPeek4 = jsonReader.peek();
                                JsonToken jsonToken4 = JsonToken.NUMBER;
                                if (jsonTokenPeek4 == jsonToken4) {
                                    fNextDouble8 = (float) jsonReader.nextDouble();
                                    tMo56430Sg = tMo56430Sg;
                                    f4 = fNextDouble8;
                                } else {
                                    T t6 = tMo56430Sg;
                                    jsonReader.beginArray();
                                    float fNextDouble9 = (float) jsonReader.nextDouble();
                                    if (jsonReader.peek() == jsonToken4) {
                                        f4 = fNextDouble9;
                                        fNextDouble8 = (float) jsonReader.nextDouble();
                                    } else {
                                        f4 = fNextDouble9;
                                        fNextDouble8 = f4;
                                    }
                                    jsonReader.endArray();
                                    tMo56430Sg = t6;
                                }
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        pointF2 = pointF13;
                        t3 = tMo56430Sg;
                        PointF pointF15 = pointF3;
                        PointF pointF16 = new PointF(fNextDouble6, f4);
                        PointF pointF17 = new PointF(fNextDouble7, fNextDouble8);
                        jsonReader.endObject();
                        pointF4 = pointF16;
                        pointF5 = pointF17;
                        pointF3 = pointF15;
                    } else {
                        pointF2 = pointF13;
                        t3 = tMo56430Sg;
                        pointFM56441Sg3 = C5790qO.m56441Sg(jsonReader, f3);
                    }
                    pointFM56441Sg = pointF2;
                    pointFM56441Sg2 = pointF;
                    tMo56430Sg = t3;
                    break;
                case 4:
                    tMo56430Sg = interfaceC5795zG.mo56430Sg(jsonReader, f3);
                    pointFM56441Sg2 = pointF;
                    break;
                case 5:
                    fNextDouble = (float) jsonReader.nextDouble();
                    pointFM56441Sg2 = pointF;
                    pointFM56441Sg = pointFM56441Sg;
                    break;
                case 6:
                    pointFM56441Sg2 = C5790qO.m56441Sg(jsonReader, f3);
                    break;
                case 7:
                    pointFM56441Sg = C5790qO.m56441Sg(jsonReader, f3);
                    pointFM56441Sg2 = pointF;
                    break;
                default:
                    jsonReader.skipValue();
                    pointFM56441Sg2 = pointF;
                    break;
            }
        }
        PointF pointF18 = pointFM56441Sg;
        PointF pointF19 = pointFM56441Sg2;
        T t7 = tMo56430Sg;
        PointF pointF20 = pointF5;
        PointF pointF21 = pointF3;
        jsonReader.endObject();
        if (!z2) {
            if (pointFM56441Sg3 != null && pointFM56441Sg4 != null) {
                interpolatorYFl3 = YFl(pointFM56441Sg3, pointFM56441Sg4);
                t2 = tMo56430Sg2;
                interpolatorYFl = null;
                interpolatorYFl2 = null;
            } else if (pointF4 != null && pointF20 != null && pointF6 != null && pointF21 != null) {
                interpolatorYFl = YFl(pointF4, pointF6);
                interpolatorYFl2 = YFl(pointF20, pointF21);
                t2 = tMo56430Sg2;
                interpolatorYFl3 = null;
            }
            if (interpolatorYFl != null || interpolatorYFl2 == null) {
                yFl = new YFl<>(dsw, t7, t2, interpolatorYFl3, fNextDouble, null);
            } else {
                yFl = new YFl<>(dsw, t7, t2, interpolatorYFl, interpolatorYFl2, fNextDouble, null);
            }
            yFl.qsH = pointF18;
            yFl.NjR = pointF19;
            return yFl;
        }
        tMo56430Sg2 = t7;
        interpolatorYFl3 = YFl;
        t2 = tMo56430Sg2;
        interpolatorYFl = null;
        interpolatorYFl2 = null;
        if (interpolatorYFl != null) {
            yFl = new YFl<>(dsw, t7, t2, interpolatorYFl3, fNextDouble, null);
        } else {
            yFl = new YFl<>(dsw, t7, t2, interpolatorYFl3, fNextDouble, null);
        }
        yFl.qsH = pointF18;
        yFl.NjR = pointF19;
        return yFl;
    }

    private static SparseArray<WeakReference<Interpolator>> YFl() {
        if (f63371Sg == null) {
            f63371Sg = new SparseArray<>();
        }
        return f63371Sg;
    }

    private static Interpolator YFl(PointF pointF, PointF pointF2) {
        Interpolator interpolatorYFl;
        pointF.x = C5771wN.m56421Sg(pointF.x, -1.0f, 1.0f);
        pointF.y = C5771wN.m56421Sg(pointF.y, -100.0f, 100.0f);
        pointF2.x = C5771wN.m56421Sg(pointF2.x, -1.0f, 1.0f);
        float fM56421Sg = C5771wN.m56421Sg(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fM56421Sg;
        int iYFl = C5770vc.YFl(pointF.x, pointF.y, pointF2.x, fM56421Sg);
        WeakReference<Interpolator> weakReferenceYFl = C5772wN.YFl() ? null : YFl(iYFl);
        Interpolator interpolator = weakReferenceYFl != null ? weakReferenceYFl.get() : null;
        if (weakReferenceYFl == null || interpolator == null) {
            try {
                interpolatorYFl = C5724lG.YFl(pointF.x, pointF.y, pointF2.x, pointF2.y);
            } catch (IllegalArgumentException e3) {
                interpolatorYFl = "The Path cannot loop back on itself.".equals(e3.getMessage()) ? C5724lG.YFl(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
            }
            interpolator = interpolatorYFl;
            if (!C5772wN.YFl()) {
                try {
                    YFl(iYFl, (WeakReference<Interpolator>) new WeakReference(interpolator));
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
        }
        return interpolator;
    }

    private static <T> YFl<T> YFl(JsonReader jsonReader, float f3, InterfaceC5795zG<T> interfaceC5795zG) throws IOException {
        return new YFl<>(interfaceC5795zG.mo56430Sg(jsonReader, f3));
    }

    static <T> YFl<T> YFl(JsonReader jsonReader, DSW dsw, float f3, InterfaceC5795zG<T> interfaceC5795zG, boolean z2, boolean z3) throws IOException {
        if (z2 && z3) {
            return m56435Sg(dsw, jsonReader, f3, interfaceC5795zG);
        }
        return z2 ? YFl(dsw, jsonReader, f3, interfaceC5795zG) : YFl(jsonReader, f3, interfaceC5795zG);
    }

    private static <T> YFl<T> YFl(DSW dsw, JsonReader jsonReader, float f3, InterfaceC5795zG<T> interfaceC5795zG) throws IOException {
        Interpolator interpolatorYFl;
        jsonReader.beginObject();
        PointF pointFM56441Sg = null;
        PointF pointFM56441Sg2 = null;
        T tMo56430Sg = null;
        T tMo56430Sg2 = null;
        PointF pointFM56441Sg3 = null;
        PointF pointFM56441Sg4 = null;
        boolean z2 = false;
        float fNextDouble = 0.0f;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "e":
                    tMo56430Sg = interfaceC5795zG.mo56430Sg(jsonReader, f3);
                    break;
                case "h":
                    if (jsonReader.nextInt() != 1) {
                        z2 = false;
                        break;
                    } else {
                        z2 = true;
                        break;
                    }
                    break;
                case "i":
                    pointFM56441Sg2 = C5790qO.m56441Sg(jsonReader, 1.0f);
                    break;
                case "o":
                    pointFM56441Sg = C5790qO.m56441Sg(jsonReader, 1.0f);
                    break;
                case "s":
                    tMo56430Sg2 = interfaceC5795zG.mo56430Sg(jsonReader, f3);
                    break;
                case "t":
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case "ti":
                    pointFM56441Sg4 = C5790qO.m56441Sg(jsonReader, f3);
                    break;
                case "to":
                    pointFM56441Sg3 = C5790qO.m56441Sg(jsonReader, f3);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (!z2) {
            if (pointFM56441Sg != null && pointFM56441Sg2 != null) {
                interpolatorYFl = YFl(pointFM56441Sg, pointFM56441Sg2);
            }
            YFl<T> yFl = new YFl<>(dsw, tMo56430Sg2, tMo56430Sg, interpolatorYFl, fNextDouble, null);
            yFl.qsH = pointFM56441Sg3;
            yFl.NjR = pointFM56441Sg4;
            return yFl;
        }
        tMo56430Sg = tMo56430Sg2;
        interpolatorYFl = YFl;
        YFl<T> yFl2 = new YFl<>(dsw, tMo56430Sg2, tMo56430Sg, interpolatorYFl, fNextDouble, null);
        yFl2.qsH = pointFM56441Sg3;
        yFl2.NjR = pointFM56441Sg4;
        return yFl2;
    }

    private static WeakReference<Interpolator> YFl(int i3) {
        WeakReference<Interpolator> weakReference;
        synchronized (aIu.class) {
            weakReference = YFl().get(i3);
        }
        return weakReference;
    }

    private static void YFl(int i3, WeakReference<Interpolator> weakReference) {
        synchronized (aIu.class) {
            f63371Sg.put(i3, weakReference);
        }
    }
}
