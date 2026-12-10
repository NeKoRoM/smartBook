package com.bytedance.adsdk.p085Sg.p092wN;

import android.graphics.Color;
import android.util.JsonReader;
import android.util.JsonToken;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.AlY;
import com.bytedance.adsdk.p085Sg.p091vc.C5768Sg;
import com.bytedance.adsdk.p085Sg.p091vc.C5771wN;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.wN.EH */
/* JADX INFO: loaded from: classes12.dex */
public class C5773EH implements InterfaceC5795zG<AlY> {
    private int YFl;

    public C5773EH(int i3) {
        this.YFl = i3;
    }

    private int YFl(float f3, int i3, float[] fArr, float[] fArr2) {
        float fYFl;
        if (fArr2.length < 2 || f3 <= fArr[0]) {
            return Color.argb((int) (fArr2[0] * 255.0f), Color.red(i3), Color.green(i3), Color.blue(i3));
        }
        for (int i4 = 1; i4 < fArr.length; i4++) {
            float f4 = fArr[i4];
            if (f4 >= f3 || i4 == fArr.length - 1) {
                if (f4 <= f3) {
                    fYFl = fArr2[i4];
                } else {
                    int i5 = i4 - 1;
                    float f5 = fArr[i5];
                    fYFl = C5771wN.YFl(fArr2[i5], fArr2[i4], (f3 - f5) / (f4 - f5));
                }
                return Color.argb((int) (fYFl * 255.0f), Color.red(i3), Color.green(i3), Color.blue(i3));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    private AlY YFl(AlY alY, List<Float> list) {
        int i3 = this.YFl * 4;
        if (list.size() <= i3) {
            return alY;
        }
        float[] fArrYFl = alY.YFl();
        int[] iArrM56280Sg = alY.m56280Sg();
        int size = (list.size() - i3) / 2;
        float[] fArr = new float[size];
        float[] fArr2 = new float[size];
        int i4 = 0;
        while (i3 < list.size()) {
            if (i3 % 2 == 0) {
                fArr[i4] = list.get(i3).floatValue();
            } else {
                fArr2[i4] = list.get(i3).floatValue();
                i4++;
            }
            i3++;
        }
        float[] fArrYFl2 = YFl(alY.YFl(), fArr);
        int length = fArrYFl2.length;
        int[] iArr = new int[length];
        for (int i5 = 0; i5 < length; i5++) {
            float f3 = fArrYFl2[i5];
            int iBinarySearch = Arrays.binarySearch(fArrYFl, f3);
            int iBinarySearch2 = Arrays.binarySearch(fArr, f3);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                iArr[i5] = YFl(f3, fArr2[iBinarySearch2], fArrYFl, iArrM56280Sg);
            } else {
                iArr[i5] = YFl(f3, iArrM56280Sg[iBinarySearch], fArr, fArr2);
            }
        }
        return new AlY(fArrYFl2, iArr);
    }

    protected static float[] YFl(float[] fArr, float[] fArr2) {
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

    int YFl(float f3, float f4, float[] fArr, int[] iArr) {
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
                return Color.argb((int) (f4 * 255.0f), C5768Sg.YFl(f7, Color.red(i6), Color.red(i5)), C5768Sg.YFl(f7, Color.green(i6), Color.green(i5)), C5768Sg.YFl(f7, Color.blue(i6), Color.blue(i5)));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
    @Override // com.bytedance.adsdk.p085Sg.p092wN.InterfaceC5795zG
    /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
    public AlY mo56430Sg(JsonReader jsonReader, float f3) throws IOException {
        ArrayList arrayList = new ArrayList();
        boolean z2 = jsonReader.peek() == JsonToken.BEGIN_ARRAY;
        if (z2) {
            jsonReader.beginArray();
        }
        while (jsonReader.hasNext()) {
            arrayList.add(Float.valueOf((float) jsonReader.nextDouble()));
        }
        if (arrayList.size() == 4 && arrayList.get(0).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add(arrayList.get(1));
            arrayList.add(arrayList.get(2));
            arrayList.add(arrayList.get(3));
            this.YFl = 2;
        }
        if (z2) {
            jsonReader.endArray();
        }
        if (this.YFl == -1) {
            this.YFl = arrayList.size() / 4;
        }
        int i3 = this.YFl;
        float[] fArr = new float[i3];
        int[] iArr = new int[i3];
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < this.YFl * 4; i6++) {
            int i7 = i6 / 4;
            double dFloatValue = arrayList.get(i6).floatValue();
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
        return YFl(new AlY(fArr, iArr), arrayList);
    }
}
