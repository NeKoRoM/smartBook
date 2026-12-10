package com.airbnb.lottie.parser;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.collection.SparseArrayCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
class KeyframeParser {

    /* JADX INFO: renamed from: b */
    private static SparseArrayCompat f51705b;

    /* JADX INFO: renamed from: a */
    private static final Interpolator f51704a = new LinearInterpolator();

    /* JADX INFO: renamed from: c */
    static JsonReader.Options f51706c = JsonReader.Options.m44259a("t", "s", "e", "o", "i", "h", "to", "ti");

    /* JADX INFO: renamed from: d */
    static JsonReader.Options f51707d = JsonReader.Options.m44259a("x", "y");

    /* JADX INFO: renamed from: a */
    private static WeakReference m44205a(int i3) {
        WeakReference weakReference;
        synchronized (KeyframeParser.class) {
            weakReference = (WeakReference) m44211g().m2638e(i3);
        }
        return weakReference;
    }

    /* JADX INFO: renamed from: b */
    private static Interpolator m44206b(PointF pointF, PointF pointF2) {
        Interpolator interpolatorM28513a;
        pointF.x = MiscUtils.m44336b(pointF.x, -1.0f, 1.0f);
        pointF.y = MiscUtils.m44336b(pointF.y, -100.0f, 100.0f);
        pointF2.x = MiscUtils.m44336b(pointF2.x, -1.0f, 1.0f);
        float fM44336b = MiscUtils.m44336b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fM44336b;
        int iM44354i = Utils.m44354i(pointF.x, pointF.y, pointF2.x, fM44336b);
        WeakReference weakReferenceM44205a = m44205a(iM44354i);
        Interpolator interpolator = weakReferenceM44205a != null ? (Interpolator) weakReferenceM44205a.get() : null;
        if (weakReferenceM44205a == null || interpolator == null) {
            try {
                interpolatorM28513a = PathInterpolatorCompat.m28513a(pointF.x, pointF.y, pointF2.x, pointF2.y);
            } catch (IllegalArgumentException e3) {
                interpolatorM28513a = "The Path cannot loop back on itself.".equals(e3.getMessage()) ? PathInterpolatorCompat.m28513a(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
            }
            interpolator = interpolatorM28513a;
            try {
                m44212h(iM44354i, new WeakReference(interpolator));
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return interpolator;
    }

    /* JADX INFO: renamed from: c */
    static Keyframe m44207c(JsonReader jsonReader, LottieComposition lottieComposition, float f3, ValueParser valueParser, boolean z2, boolean z3) {
        if (z2 && z3) {
            return m44209e(lottieComposition, jsonReader, f3, valueParser);
        }
        return z2 ? m44208d(lottieComposition, jsonReader, f3, valueParser) : m44210f(jsonReader, f3, valueParser);
    }

    /* JADX INFO: renamed from: d */
    private static Keyframe m44208d(LottieComposition lottieComposition, JsonReader jsonReader, float f3, ValueParser valueParser) {
        Interpolator interpolatorM44206b;
        Object obj;
        jsonReader.mo44244c();
        PointF pointFM44202e = null;
        PointF pointFM44202e2 = null;
        Object objMo44176a = null;
        Object objMo44176a2 = null;
        PointF pointFM44202e3 = null;
        PointF pointFM44202e4 = null;
        boolean z2 = false;
        float fMo44249i = 0.0f;
        while (jsonReader.mo44247g()) {
            switch (jsonReader.mo44255q(f51706c)) {
                case 0:
                    fMo44249i = (float) jsonReader.mo44249i();
                    break;
                case 1:
                    objMo44176a2 = valueParser.mo44176a(jsonReader, f3);
                    break;
                case 2:
                    objMo44176a = valueParser.mo44176a(jsonReader, f3);
                    break;
                case 3:
                    pointFM44202e = JsonUtils.m44202e(jsonReader, 1.0f);
                    break;
                case 4:
                    pointFM44202e2 = JsonUtils.m44202e(jsonReader, 1.0f);
                    break;
                case 5:
                    z2 = jsonReader.mo44250j() == 1;
                    break;
                case 6:
                    pointFM44202e3 = JsonUtils.m44202e(jsonReader, f3);
                    break;
                case 7:
                    pointFM44202e4 = JsonUtils.m44202e(jsonReader, f3);
                    break;
                default:
                    jsonReader.mo44257s();
                    break;
            }
        }
        jsonReader.mo44246e();
        if (z2) {
            interpolatorM44206b = f51704a;
            obj = objMo44176a2;
        } else {
            interpolatorM44206b = (pointFM44202e == null || pointFM44202e2 == null) ? f51704a : m44206b(pointFM44202e, pointFM44202e2);
            obj = objMo44176a;
        }
        Keyframe keyframe = new Keyframe(lottieComposition, objMo44176a2, obj, interpolatorM44206b, fMo44249i, null);
        keyframe.f51838o = pointFM44202e3;
        keyframe.f51839p = pointFM44202e4;
        return keyframe;
    }

    /* JADX WARN: Code duplicated, block: B:93:0x01ea  */
    /* JADX INFO: renamed from: e */
    private static Keyframe m44209e(LottieComposition lottieComposition, JsonReader jsonReader, float f3, ValueParser valueParser) {
        Interpolator interpolatorM44206b;
        Interpolator interpolatorM44206b2;
        Interpolator interpolatorM44206b3;
        Object obj;
        Keyframe keyframe;
        PointF pointF;
        float f4;
        PointF pointF2;
        jsonReader.mo44244c();
        PointF pointFM44202e = null;
        boolean z2 = false;
        PointF pointFM44202e2 = null;
        PointF pointFM44202e3 = null;
        PointF pointF3 = null;
        Object objMo44176a = null;
        PointF pointF4 = null;
        PointF pointF5 = null;
        PointF pointF6 = null;
        float fMo44249i = 0.0f;
        PointF pointFM44202e4 = null;
        Object objMo44176a2 = null;
        while (jsonReader.mo44247g()) {
            switch (jsonReader.mo44255q(f51706c)) {
                case 0:
                    pointF = pointFM44202e;
                    fMo44249i = (float) jsonReader.mo44249i();
                    pointFM44202e = pointF;
                    break;
                case 1:
                    pointF = pointFM44202e;
                    objMo44176a = valueParser.mo44176a(jsonReader, f3);
                    pointFM44202e = pointF;
                    break;
                case 2:
                    pointF = pointFM44202e;
                    objMo44176a2 = valueParser.mo44176a(jsonReader, f3);
                    pointFM44202e = pointF;
                    break;
                case 3:
                    pointF = pointFM44202e;
                    f4 = fMo44249i;
                    PointF pointF7 = pointFM44202e4;
                    if (jsonReader.mo44253n() == JsonReader.Token.BEGIN_OBJECT) {
                        jsonReader.mo44244c();
                        float fMo44249i2 = 0.0f;
                        float fMo44249i3 = 0.0f;
                        float fMo44249i4 = 0.0f;
                        float fMo44249i5 = 0.0f;
                        while (jsonReader.mo44247g()) {
                            int iMo44255q = jsonReader.mo44255q(f51707d);
                            if (iMo44255q == 0) {
                                JsonReader.Token tokenMo44253n = jsonReader.mo44253n();
                                JsonReader.Token token = JsonReader.Token.NUMBER;
                                if (tokenMo44253n == token) {
                                    fMo44249i4 = (float) jsonReader.mo44249i();
                                    fMo44249i2 = fMo44249i4;
                                } else {
                                    jsonReader.mo44243b();
                                    fMo44249i2 = (float) jsonReader.mo44249i();
                                    fMo44249i4 = jsonReader.mo44253n() == token ? (float) jsonReader.mo44249i() : fMo44249i2;
                                    jsonReader.mo44245d();
                                }
                            } else if (iMo44255q != 1) {
                                jsonReader.mo44257s();
                            } else {
                                JsonReader.Token tokenMo44253n2 = jsonReader.mo44253n();
                                JsonReader.Token token2 = JsonReader.Token.NUMBER;
                                if (tokenMo44253n2 == token2) {
                                    fMo44249i5 = (float) jsonReader.mo44249i();
                                    fMo44249i3 = fMo44249i5;
                                } else {
                                    jsonReader.mo44243b();
                                    fMo44249i3 = (float) jsonReader.mo44249i();
                                    fMo44249i5 = jsonReader.mo44253n() == token2 ? (float) jsonReader.mo44249i() : fMo44249i3;
                                    jsonReader.mo44245d();
                                }
                            }
                        }
                        PointF pointF8 = new PointF(fMo44249i2, fMo44249i3);
                        PointF pointF9 = new PointF(fMo44249i4, fMo44249i5);
                        jsonReader.mo44246e();
                        pointF4 = pointF9;
                        pointF3 = pointF8;
                        pointFM44202e4 = pointF7;
                        fMo44249i = f4;
                    } else {
                        pointFM44202e2 = JsonUtils.m44202e(jsonReader, f3);
                        fMo44249i = f4;
                        pointFM44202e4 = pointF7;
                    }
                    pointFM44202e = pointF;
                    break;
                case 4:
                    if (jsonReader.mo44253n() == JsonReader.Token.BEGIN_OBJECT) {
                        jsonReader.mo44244c();
                        float fMo44249i6 = 0.0f;
                        float f5 = 0.0f;
                        float fMo44249i7 = 0.0f;
                        float fMo44249i8 = 0.0f;
                        while (jsonReader.mo44247g()) {
                            pointFM44202e4 = pointFM44202e4;
                            int iMo44255q2 = jsonReader.mo44255q(f51707d);
                            if (iMo44255q2 != 0) {
                                pointF2 = pointFM44202e;
                                if (iMo44255q2 != 1) {
                                    jsonReader.mo44257s();
                                } else {
                                    JsonReader.Token tokenMo44253n3 = jsonReader.mo44253n();
                                    JsonReader.Token token3 = JsonReader.Token.NUMBER;
                                    if (tokenMo44253n3 == token3) {
                                        fMo44249i8 = (float) jsonReader.mo44249i();
                                        fMo44249i = fMo44249i;
                                        f5 = fMo44249i8;
                                    } else {
                                        float f6 = fMo44249i;
                                        jsonReader.mo44243b();
                                        float fMo44249i9 = (float) jsonReader.mo44249i();
                                        float fMo44249i10 = jsonReader.mo44253n() == token3 ? (float) jsonReader.mo44249i() : fMo44249i9;
                                        jsonReader.mo44245d();
                                        fMo44249i = f6;
                                        pointFM44202e = pointF2;
                                        fMo44249i8 = fMo44249i10;
                                        f5 = fMo44249i9;
                                    }
                                }
                            } else {
                                pointF2 = pointFM44202e;
                                float f7 = fMo44249i;
                                JsonReader.Token tokenMo44253n4 = jsonReader.mo44253n();
                                JsonReader.Token token4 = JsonReader.Token.NUMBER;
                                if (tokenMo44253n4 == token4) {
                                    fMo44249i7 = (float) jsonReader.mo44249i();
                                    fMo44249i = f7;
                                    fMo44249i6 = fMo44249i7;
                                } else {
                                    jsonReader.mo44243b();
                                    fMo44249i6 = (float) jsonReader.mo44249i();
                                    fMo44249i7 = jsonReader.mo44253n() == token4 ? (float) jsonReader.mo44249i() : fMo44249i6;
                                    jsonReader.mo44245d();
                                    fMo44249i = f7;
                                }
                            }
                            pointFM44202e = pointF2;
                        }
                        pointF = pointFM44202e;
                        f4 = fMo44249i;
                        PointF pointF10 = new PointF(fMo44249i6, f5);
                        PointF pointF11 = new PointF(fMo44249i7, fMo44249i8);
                        jsonReader.mo44246e();
                        pointF6 = pointF11;
                        pointF5 = pointF10;
                        fMo44249i = f4;
                    } else {
                        pointF = pointFM44202e;
                        pointFM44202e3 = JsonUtils.m44202e(jsonReader, f3);
                    }
                    pointFM44202e = pointF;
                    break;
                case 5:
                    z2 = jsonReader.mo44250j() == 1;
                    break;
                case 6:
                    pointFM44202e4 = JsonUtils.m44202e(jsonReader, f3);
                    break;
                case 7:
                    pointFM44202e = JsonUtils.m44202e(jsonReader, f3);
                    break;
                default:
                    jsonReader.mo44257s();
                    break;
            }
        }
        PointF pointF12 = pointFM44202e;
        float f8 = fMo44249i;
        PointF pointF13 = pointFM44202e4;
        jsonReader.mo44246e();
        if (z2) {
            interpolatorM44206b = f51704a;
            obj = objMo44176a;
        } else {
            if (pointFM44202e2 == null || pointFM44202e3 == null) {
                if (pointF3 == null || pointF4 == null || pointF5 == null || pointF6 == null) {
                    interpolatorM44206b = f51704a;
                } else {
                    interpolatorM44206b2 = m44206b(pointF3, pointF5);
                    interpolatorM44206b3 = m44206b(pointF4, pointF6);
                    obj = objMo44176a2;
                    interpolatorM44206b = null;
                }
                if (interpolatorM44206b2 != null || interpolatorM44206b3 == null) {
                    keyframe = new Keyframe(lottieComposition, objMo44176a, obj, interpolatorM44206b, f8, null);
                } else {
                    keyframe = new Keyframe(lottieComposition, objMo44176a, obj, interpolatorM44206b2, interpolatorM44206b3, f8, null);
                }
                keyframe.f51838o = pointF13;
                keyframe.f51839p = pointF12;
                return keyframe;
            }
            interpolatorM44206b = m44206b(pointFM44202e2, pointFM44202e3);
            obj = objMo44176a2;
        }
        interpolatorM44206b2 = null;
        interpolatorM44206b3 = null;
        if (interpolatorM44206b2 != null) {
            keyframe = new Keyframe(lottieComposition, objMo44176a, obj, interpolatorM44206b, f8, null);
        } else {
            keyframe = new Keyframe(lottieComposition, objMo44176a, obj, interpolatorM44206b, f8, null);
        }
        keyframe.f51838o = pointF13;
        keyframe.f51839p = pointF12;
        return keyframe;
    }

    /* JADX INFO: renamed from: f */
    private static Keyframe m44210f(JsonReader jsonReader, float f3, ValueParser valueParser) {
        return new Keyframe(valueParser.mo44176a(jsonReader, f3));
    }

    /* JADX INFO: renamed from: g */
    private static SparseArrayCompat m44211g() {
        if (f51705b == null) {
            f51705b = new SparseArrayCompat();
        }
        return f51705b;
    }

    /* JADX INFO: renamed from: h */
    private static void m44212h(int i3, WeakReference weakReference) {
        synchronized (KeyframeParser.class) {
            f51705b.m2645o(i3, weakReference);
        }
    }
}
