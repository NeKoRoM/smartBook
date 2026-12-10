package com.airbnb.lottie.parser;

import android.graphics.Color;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.MiscUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class GradientColorParser implements ValueParser<GradientColor> {

    /* JADX INFO: renamed from: a */
    private int f51695a;

    public GradientColorParser(int i3) {
        this.f51695a = i3;
    }

    /* JADX INFO: renamed from: b */
    private GradientColor m44190b(GradientColor gradientColor, List list) {
        int i3 = this.f51695a * 4;
        if (list.size() <= i3) {
            return gradientColor;
        }
        float[] fArrM43966b = gradientColor.m43966b();
        int[] iArrM43965a = gradientColor.m43965a();
        int size = (list.size() - i3) / 2;
        float[] fArr = new float[size];
        float[] fArr2 = new float[size];
        int i4 = 0;
        while (i3 < list.size()) {
            if (i3 % 2 == 0) {
                fArr[i4] = ((Float) list.get(i3)).floatValue();
            } else {
                fArr2[i4] = ((Float) list.get(i3)).floatValue();
                i4++;
            }
            i3++;
        }
        float[] fArrM44193e = m44193e(gradientColor.m43966b(), fArr);
        int length = fArrM44193e.length;
        int[] iArr = new int[length];
        for (int i5 = 0; i5 < length; i5++) {
            float f3 = fArrM44193e[i5];
            int iBinarySearch = Arrays.binarySearch(fArrM43966b, f3);
            int iBinarySearch2 = Arrays.binarySearch(fArr, f3);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                iArr[i5] = m44191c(f3, fArr2[iBinarySearch2], fArrM43966b, iArrM43965a);
            } else {
                iArr[i5] = m44192d(f3, iArrM43965a[iBinarySearch], fArr, fArr2);
            }
        }
        return new GradientColor(fArrM44193e, iArr);
    }

    /* JADX INFO: renamed from: c */
    private int m44191c(float f3, float f4, float[] fArr, int[] iArr) {
        if (iArr.length < 2 || f3 == fArr[0]) {
            return iArr[0];
        }
        for (int i3 = 1; i3 < fArr.length; i3++) {
            float f5 = fArr[i3];
            if (f5 >= f3 || i3 == fArr.length - 1) {
                int i4 = i3 - 1;
                float f6 = fArr[i4];
                float f7 = (f3 - f6) / (f5 - f6);
                int i5 = iArr[i3];
                int i6 = iArr[i4];
                return Color.argb((int) (f4 * 255.0f), MiscUtils.m44344j(Color.red(i6), Color.red(i5), f7), MiscUtils.m44344j(Color.green(i6), Color.green(i5), f7), MiscUtils.m44344j(Color.blue(i6), Color.blue(i5), f7));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* JADX INFO: renamed from: d */
    private int m44192d(float f3, int i3, float[] fArr, float[] fArr2) {
        float fM44343i;
        if (fArr2.length < 2 || f3 <= fArr[0]) {
            return Color.argb((int) (fArr2[0] * 255.0f), Color.red(i3), Color.green(i3), Color.blue(i3));
        }
        for (int i4 = 1; i4 < fArr.length; i4++) {
            float f4 = fArr[i4];
            if (f4 >= f3 || i4 == fArr.length - 1) {
                if (f4 <= f3) {
                    fM44343i = fArr2[i4];
                } else {
                    int i5 = i4 - 1;
                    float f5 = fArr[i5];
                    fM44343i = MiscUtils.m44343i(fArr2[i5], fArr2[i4], (f3 - f5) / (f4 - f5));
                }
                return Color.argb((int) (fM44343i * 255.0f), Color.red(i3), Color.green(i3), Color.blue(i3));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* JADX INFO: renamed from: e */
    protected static float[] m44193e(float[] fArr, float[] fArr2) {
        if (fArr.length == 0) {
            return fArr2;
        }
        if (fArr2.length == 0) {
            return fArr;
        }
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6++) {
            float f3 = i4 < fArr.length ? fArr[i4] : Float.NaN;
            float f4 = i5 < fArr2.length ? fArr2[i5] : Float.NaN;
            if (Float.isNaN(f4) || f3 < f4) {
                fArr3[i6] = f3;
                i4++;
            } else if (Float.isNaN(f3) || f4 < f3) {
                fArr3[i6] = f4;
                i5++;
            } else {
                fArr3[i6] = f3;
                i4++;
                i5++;
                i3++;
            }
        }
        return i3 == 0 ? fArr3 : Arrays.copyOf(fArr3, length - i3);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d3  */
    @Override // com.airbnb.lottie.parser.ValueParser
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public GradientColor mo44176a(JsonReader jsonReader, float f3) {
        ArrayList arrayList = new ArrayList();
        boolean z2 = jsonReader.mo44253n() == JsonReader.Token.BEGIN_ARRAY;
        if (z2) {
            jsonReader.mo44243b();
        }
        while (jsonReader.mo44247g()) {
            arrayList.add(Float.valueOf((float) jsonReader.mo44249i()));
        }
        if (arrayList.size() == 4 && ((Float) arrayList.get(0)).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add((Float) arrayList.get(1));
            arrayList.add((Float) arrayList.get(2));
            arrayList.add((Float) arrayList.get(3));
            this.f51695a = 2;
        }
        if (z2) {
            jsonReader.mo44245d();
        }
        if (this.f51695a == -1) {
            this.f51695a = arrayList.size() / 4;
        }
        int i3 = this.f51695a;
        float[] fArr = new float[i3];
        int[] iArr = new int[i3];
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < this.f51695a * 4; i6++) {
            int i7 = i6 / 4;
            double dFloatValue = ((Float) arrayList.get(i6)).floatValue();
            int i8 = i6 % 4;
            if (i8 != 0) {
                if (i8 == 1) {
                    i4 = (int) (dFloatValue * 255.0d);
                } else if (i8 == 2) {
                    i5 = (int) (dFloatValue * 255.0d);
                } else if (i8 == 3) {
                    iArr[i7] = Color.argb(255, i4, i5, (int) (dFloatValue * 255.0d));
                }
            } else if (i7 > 0) {
                float f4 = (float) dFloatValue;
                if (fArr[i7 - 1] >= f4) {
                    fArr[i7] = f4 + 0.01f;
                } else {
                    fArr[i7] = (float) dFloatValue;
                }
            } else {
                fArr[i7] = (float) dFloatValue;
            }
        }
        return m44190b(new GradientColor(fArr, iArr), arrayList);
    }
}
