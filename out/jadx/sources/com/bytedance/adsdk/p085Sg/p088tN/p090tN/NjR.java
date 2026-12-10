package com.bytedance.adsdk.p085Sg.p088tN.p090tN;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.LongSparseArray;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.C5697EH;
import com.bytedance.adsdk.p085Sg.aIu;
import com.bytedance.adsdk.p085Sg.p088tN.AlY;
import com.bytedance.adsdk.p085Sg.p088tN.C5735Sg;
import com.bytedance.adsdk.p085Sg.p088tN.C5755tN;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5749Sg;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5750eT;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.rkt;
import com.bytedance.adsdk.p085Sg.p091vc.C5770vc;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class NjR extends com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl {
    private final StringBuilder DSW;

    /* JADX INFO: renamed from: EH */
    private final C5697EH f63269EH;

    /* JADX INFO: renamed from: GA */
    private final LongSparseArray<String> f63270GA;

    /* JADX INFO: renamed from: Ga */
    private com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Typeface, Typeface> f63271Ga;

    /* JADX INFO: renamed from: Ne */
    private com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Float, Float> f63272Ne;
    private final Matrix NjR;
    private com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Float, Float> UZM;
    private com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Float, Float> VOe;
    private com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Integer, Integer> Wwa;

    /* JADX INFO: renamed from: YI */
    private com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Float, Float> f63273YI;
    private final Map<AlY, List<com.bytedance.adsdk.p085Sg.YFl.YFl.AlY>> YoT;
    private com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Integer, Integer> aIu;

    /* JADX INFO: renamed from: bZ */
    private com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Float, Float> f63274bZ;

    /* JADX INFO: renamed from: eT */
    private final Paint f63275eT;

    /* JADX INFO: renamed from: lG */
    private final DSW f63276lG;

    /* JADX INFO: renamed from: nc */
    private final Paint f63277nc;
    private final List<YFl> pDU;

    /* JADX INFO: renamed from: qO */
    private com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Integer, Integer> f63278qO;
    private final RectF qsH;
    private final com.bytedance.adsdk.p085Sg.NjR rkt;
    private com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Integer, Integer> wXo;

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.tN.NjR$3 */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class C57583 {
        static final /* synthetic */ int[] YFl;

        static {
            int[] iArr = new int[C5735Sg.YFl.values().length];
            YFl = iArr;
            try {
                iArr[C5735Sg.YFl.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                YFl[C5735Sg.YFl.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                YFl[C5735Sg.YFl.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class YFl {

        /* JADX INFO: renamed from: Sg */
        private float f63279Sg;
        private String YFl;

        private YFl() {
            this.YFl = "";
            this.f63279Sg = 0.0f;
        }

        void YFl(String str, float f3) {
            this.YFl = str;
            this.f63279Sg = f3;
        }
    }

    NjR(com.bytedance.adsdk.p085Sg.NjR njR, C5764wN c5764wN) {
        C5749Sg c5749Sg;
        C5749Sg c5749Sg2;
        com.bytedance.adsdk.p085Sg.p088tN.YFl.YFl yFl;
        com.bytedance.adsdk.p085Sg.p088tN.YFl.YFl yFl2;
        super(njR, c5764wN);
        this.DSW = new StringBuilder(2);
        this.qsH = new RectF();
        this.NjR = new Matrix();
        int i3 = 1;
        this.f63277nc = new Paint(i3) { // from class: com.bytedance.adsdk.Sg.tN.tN.NjR.1
            {
                setStyle(Paint.Style.FILL);
            }
        };
        this.f63275eT = new Paint(i3) { // from class: com.bytedance.adsdk.Sg.tN.tN.NjR.2
            {
                setStyle(Paint.Style.STROKE);
            }
        };
        this.YoT = new HashMap();
        this.f63270GA = new LongSparseArray<>();
        this.pDU = new ArrayList();
        this.rkt = njR;
        this.f63276lG = c5764wN.YFl();
        C5697EH c5697ehYFl = c5764wN.m56375qO().YFl();
        this.f63269EH = c5697ehYFl;
        c5697ehYFl.YFl(this);
        YFl(c5697ehYFl);
        C5750eT c5750eTAIu = c5764wN.aIu();
        if (c5750eTAIu != null && (yFl2 = c5750eTAIu.YFl) != null) {
            com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Integer, Integer> YFl2 = yFl2.YFl();
            this.Wwa = YFl2;
            YFl2.YFl(this);
            YFl(this.Wwa);
        }
        if (c5750eTAIu != null && (yFl = c5750eTAIu.f63262Sg) != null) {
            com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Integer, Integer> YFl3 = yFl.YFl();
            this.aIu = YFl3;
            YFl3.YFl(this);
            YFl(this.aIu);
        }
        if (c5750eTAIu != null && (c5749Sg2 = c5750eTAIu.f63263tN) != null) {
            com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Float, Float> YFl4 = c5749Sg2.YFl();
            this.f63272Ne = YFl4;
            YFl4.YFl(this);
            YFl(this.f63272Ne);
        }
        if (c5750eTAIu == null || (c5749Sg = c5750eTAIu.AlY) == null) {
            return;
        }
        com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Float, Float> YFl5 = c5749Sg.YFl();
        this.f63274bZ = YFl5;
        YFl5.YFl(this);
        YFl(this.f63274bZ);
    }

    /* JADX INFO: renamed from: Sg */
    private YFl m56347Sg(int i3) {
        for (int size = this.pDU.size(); size < i3; size++) {
            this.pDU.add(new YFl());
        }
        return this.pDU.get(i3 - 1);
    }

    private Typeface YFl(C5755tN c5755tN) {
        Typeface typefaceDSW;
        com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Typeface, Typeface> yFl = this.f63271Ga;
        if (yFl != null && (typefaceDSW = yFl.DSW()) != null) {
            return typefaceDSW;
        }
        Typeface typefaceYFl = this.rkt.YFl(c5755tN);
        return typefaceYFl != null ? typefaceYFl : c5755tN.AlY();
    }

    private String YFl(String str, int i3) {
        int iCodePointAt = str.codePointAt(i3);
        int iCharCount = Character.charCount(iCodePointAt) + i3;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!m56348tN(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j3 = iCodePointAt;
        if (this.f63270GA.indexOfKey(j3) >= 0) {
            return this.f63270GA.get(j3);
        }
        this.DSW.setLength(0);
        while (i3 < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i3);
            this.DSW.appendCodePoint(iCodePointAt3);
            i3 += Character.charCount(iCodePointAt3);
        }
        String string = this.DSW.toString();
        this.f63270GA.put(j3, string);
        return string;
    }

    private List<com.bytedance.adsdk.p085Sg.YFl.YFl.AlY> YFl(AlY alY) {
        if (this.YoT.containsKey(alY)) {
            return this.YoT.get(alY);
        }
        List<rkt> listYFl = alY.YFl();
        int size = listYFl.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(new com.bytedance.adsdk.p085Sg.YFl.YFl.AlY(this.rkt, this, listYFl.get(i3), this.f63276lG));
        }
        this.YoT.put(alY, arrayList);
        return arrayList;
    }

    private List<String> YFl(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    private List<YFl> YFl(String str, float f3, C5755tN c5755tN, float f4, float f5, boolean z2) {
        float fMeasureText;
        float f6 = 0.0f;
        int i3 = 0;
        int i4 = 0;
        boolean z3 = false;
        float f7 = 0.0f;
        int i5 = 0;
        float f8 = 0.0f;
        for (int i6 = 0; i6 < str.length(); i6++) {
            char cCharAt = str.charAt(i6);
            if (z2) {
                AlY alY = this.f63276lG.pDU().get(AlY.YFl(cCharAt, c5755tN.YFl(), c5755tN.m56343tN()));
                if (alY != null) {
                    fMeasureText = ((float) alY.m56278Sg()) * f4 * C5770vc.YFl();
                }
            } else {
                fMeasureText = this.f63277nc.measureText(str.substring(i6, i6 + 1));
            }
            float f9 = fMeasureText + f5;
            if (cCharAt == ' ') {
                z3 = true;
                f8 = f9;
            } else if (z3) {
                i5 = i6;
                f7 = f9;
                z3 = false;
            } else {
                f7 += f9;
            }
            f6 += f9;
            if (f3 > 0.0f && f6 >= f3 && cCharAt != ' ') {
                i3++;
                YFl yFlM56347Sg = m56347Sg(i3);
                if (i5 == i4) {
                    String strSubstring = str.substring(i4, i6);
                    String strTrim = strSubstring.trim();
                    yFlM56347Sg.YFl(strTrim, (f6 - f9) - ((strTrim.length() - strSubstring.length()) * f8));
                    i4 = i6;
                    i5 = i4;
                    f6 = f9;
                    f7 = f6;
                } else {
                    String strSubstring2 = str.substring(i4, i5 - 1);
                    String strTrim2 = strSubstring2.trim();
                    yFlM56347Sg.YFl(strTrim2, ((f6 - f7) - ((strSubstring2.length() - strTrim2.length()) * f8)) - f8);
                    f6 = f7;
                    i4 = i5;
                }
            }
        }
        if (f6 > 0.0f) {
            i3++;
            m56347Sg(i3).YFl(str.substring(i4), f6);
        }
        return this.pDU.subList(0, i3);
    }

    private void YFl(Canvas canvas, C5735Sg c5735Sg, int i3, float f3) {
        PointF pointF = c5735Sg.YoT;
        PointF pointF2 = c5735Sg.f63176GA;
        float fYFl = C5770vc.YFl();
        float f4 = (i3 * c5735Sg.f63181vc * fYFl) + (pointF == null ? 0.0f : (c5735Sg.f63181vc * 0.6f * fYFl) + pointF.y);
        float f5 = pointF == null ? 0.0f : pointF.x;
        float f6 = pointF2 != null ? pointF2.x : 0.0f;
        int i4 = C57583.YFl[c5735Sg.AlY.ordinal()];
        if (i4 == 1) {
            canvas.translate(f5, f4);
        } else if (i4 == 2) {
            canvas.translate((f5 + f6) - f3, f4);
        } else {
            if (i4 != 3) {
                return;
            }
            canvas.translate((f5 + (f6 / 2.0f)) - (f3 / 2.0f), f4);
        }
    }

    private void YFl(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    private void YFl(AlY alY, float f3, C5735Sg c5735Sg, Canvas canvas) {
        List<com.bytedance.adsdk.p085Sg.YFl.YFl.AlY> listYFl = YFl(alY);
        for (int i3 = 0; i3 < listYFl.size(); i3++) {
            Path pathAlY = listYFl.get(i3).AlY();
            pathAlY.computeBounds(this.qsH, false);
            this.NjR.reset();
            this.NjR.preTranslate(0.0f, (-c5735Sg.DSW) * C5770vc.YFl());
            this.NjR.preScale(f3, f3);
            pathAlY.transform(this.NjR);
            if (c5735Sg.f63178eT) {
                YFl(pathAlY, this.f63277nc, canvas);
                YFl(pathAlY, this.f63275eT, canvas);
            } else {
                YFl(pathAlY, this.f63275eT, canvas);
                YFl(pathAlY, this.f63277nc, canvas);
            }
        }
    }

    private void YFl(C5735Sg c5735Sg, Matrix matrix) {
        com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Integer, Integer> yFl = this.f63278qO;
        if (yFl != null) {
            this.f63277nc.setColor(yFl.DSW().intValue());
        } else {
            com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Integer, Integer> yFl2 = this.Wwa;
            if (yFl2 != null) {
                this.f63277nc.setColor(yFl2.DSW().intValue());
            } else {
                this.f63277nc.setColor(c5735Sg.qsH);
            }
        }
        com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Integer, Integer> yFl3 = this.wXo;
        if (yFl3 != null) {
            this.f63275eT.setColor(yFl3.DSW().intValue());
        } else {
            com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Integer, Integer> yFl4 = this.aIu;
            if (yFl4 != null) {
                this.f63275eT.setColor(yFl4.DSW().intValue());
            } else {
                this.f63275eT.setColor(c5735Sg.NjR);
            }
        }
        int iIntValue = ((this.AlY.YFl() == null ? 100 : this.AlY.YFl().DSW().intValue()) * 255) / 100;
        this.f63277nc.setAlpha(iIntValue);
        this.f63275eT.setAlpha(iIntValue);
        com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Float, Float> yFl5 = this.VOe;
        if (yFl5 != null) {
            this.f63275eT.setStrokeWidth(yFl5.DSW().floatValue());
            return;
        }
        com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Float, Float> yFl6 = this.f63272Ne;
        if (yFl6 != null) {
            this.f63275eT.setStrokeWidth(yFl6.DSW().floatValue());
        } else {
            this.f63275eT.setStrokeWidth(c5735Sg.f63179nc * C5770vc.YFl());
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    /* JADX WARN: Code duplicated, block: B:18:0x005e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    /* JADX WARN: Code duplicated, block: B:23:0x007b A[LOOP:1: B:21:0x0075->B:23:0x007b, LOOP_END] */
    private void YFl(C5735Sg c5735Sg, Matrix matrix, C5755tN c5755tN, Canvas canvas) {
        float fFloatValue;
        float f3;
        int i3;
        int i4;
        PointF pointF;
        float f4;
        List<YFl> listYFl;
        int i5;
        com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Float, Float> yFl = this.f63273YI;
        float fFloatValue2 = (yFl != null ? yFl.DSW().floatValue() : c5735Sg.f63180tN) / 100.0f;
        float fYFl = C5770vc.YFl(matrix);
        List<String> listYFl2 = YFl(c5735Sg.YFl);
        int size = listYFl2.size();
        float f5 = c5735Sg.f63182wN / 10.0f;
        com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Float, Float> yFl2 = this.UZM;
        if (yFl2 == null) {
            com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Float, Float> yFl3 = this.f63274bZ;
            if (yFl3 != null) {
                fFloatValue = yFl3.DSW().floatValue();
            }
            f3 = f5;
            i3 = 0;
            i4 = -1;
            while (i3 < size) {
                String str = listYFl2.get(i3);
                pointF = c5735Sg.f63176GA;
                if (pointF == null) {
                    f4 = 0.0f;
                } else {
                    f4 = pointF.x;
                }
                int i6 = i3;
                listYFl = YFl(str, f4, c5755tN, fFloatValue2, f3, true);
                i5 = 0;
                while (i5 < listYFl.size()) {
                    YFl yFl4 = listYFl.get(i5);
                    int i7 = i4 + 1;
                    canvas.save();
                    YFl(canvas, c5735Sg, i7, yFl4.f63279Sg);
                    YFl(yFl4.YFl, c5735Sg, c5755tN, canvas, fYFl, fFloatValue2, f3);
                    canvas.restore();
                    i5++;
                    listYFl = listYFl;
                    i4 = i7;
                }
                i3 = i6 + 1;
            }
        }
        fFloatValue = yFl2.DSW().floatValue();
        f5 += fFloatValue;
        f3 = f5;
        i3 = 0;
        i4 = -1;
        while (i3 < size) {
            String str2 = listYFl2.get(i3);
            pointF = c5735Sg.f63176GA;
            if (pointF == null) {
                f4 = 0.0f;
            } else {
                f4 = pointF.x;
            }
            int i8 = i3;
            listYFl = YFl(str2, f4, c5755tN, fFloatValue2, f3, true);
            i5 = 0;
            while (i5 < listYFl.size()) {
                YFl yFl5 = listYFl.get(i5);
                int i9 = i4 + 1;
                canvas.save();
                YFl(canvas, c5735Sg, i9, yFl5.f63279Sg);
                YFl(yFl5.YFl, c5735Sg, c5755tN, canvas, fYFl, fFloatValue2, f3);
                canvas.restore();
                i5++;
                listYFl = listYFl;
                i4 = i9;
            }
            i3 = i8 + 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0097  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bf A[LOOP:1: B:26:0x00b9->B:28:0x00bf, LOOP_END] */
    private void YFl(C5735Sg c5735Sg, C5755tN c5755tN, Canvas canvas) {
        float fFloatValue;
        float fYFl;
        List<String> listYFl;
        int size;
        int i3;
        int i4;
        PointF pointF;
        float f3;
        List<YFl> listYFl2;
        int i5;
        Typeface typefaceYFl = YFl(c5755tN);
        if (typefaceYFl == null) {
            return;
        }
        String strM56257Sg = c5735Sg.YFl;
        aIu aiuM56175Ne = this.rkt.m56175Ne();
        if (aiuM56175Ne != null) {
            strM56257Sg = aiuM56175Ne.m56257Sg(NjR(), strM56257Sg);
        }
        this.f63277nc.setTypeface(typefaceYFl);
        com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Float, Float> yFl = this.f63273YI;
        float fFloatValue2 = yFl != null ? yFl.DSW().floatValue() : c5735Sg.f63180tN;
        this.f63277nc.setTextSize(C5770vc.YFl() * fFloatValue2);
        this.f63275eT.setTypeface(this.f63277nc.getTypeface());
        this.f63275eT.setTextSize(this.f63277nc.getTextSize());
        float f4 = c5735Sg.f63182wN / 10.0f;
        com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Float, Float> yFl2 = this.UZM;
        if (yFl2 == null) {
            com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Float, Float> yFl3 = this.f63274bZ;
            if (yFl3 != null) {
                fFloatValue = yFl3.DSW().floatValue();
            }
            fYFl = ((f4 * C5770vc.YFl()) * fFloatValue2) / 100.0f;
            listYFl = YFl(strM56257Sg);
            size = listYFl.size();
            i3 = 0;
            i4 = -1;
            while (i3 < size) {
                String str = listYFl.get(i3);
                pointF = c5735Sg.f63176GA;
                if (pointF == null) {
                    f3 = 0.0f;
                } else {
                    f3 = pointF.x;
                }
                int i6 = i3;
                listYFl2 = YFl(str, f3, c5755tN, 0.0f, fYFl, false);
                for (i5 = 0; i5 < listYFl2.size(); i5++) {
                    YFl yFl4 = listYFl2.get(i5);
                    i4++;
                    canvas.save();
                    YFl(canvas, c5735Sg, i4, yFl4.f63279Sg);
                    YFl(yFl4.YFl, c5735Sg, canvas, fYFl);
                    canvas.restore();
                }
                i3 = i6 + 1;
            }
        }
        fFloatValue = yFl2.DSW().floatValue();
        f4 += fFloatValue;
        fYFl = ((f4 * C5770vc.YFl()) * fFloatValue2) / 100.0f;
        listYFl = YFl(strM56257Sg);
        size = listYFl.size();
        i3 = 0;
        i4 = -1;
        while (i3 < size) {
            String str2 = listYFl.get(i3);
            pointF = c5735Sg.f63176GA;
            if (pointF == null) {
                f3 = 0.0f;
            } else {
                f3 = pointF.x;
            }
            int i7 = i3;
            listYFl2 = YFl(str2, f3, c5755tN, 0.0f, fYFl, false);
            while (i5 < listYFl2.size()) {
                YFl yFl5 = listYFl2.get(i5);
                i4++;
                canvas.save();
                YFl(canvas, c5735Sg, i4, yFl5.f63279Sg);
                YFl(yFl5.YFl, c5735Sg, canvas, fYFl);
                canvas.restore();
            }
            i3 = i7 + 1;
        }
    }

    private void YFl(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    private void YFl(String str, C5735Sg c5735Sg, Canvas canvas) {
        if (c5735Sg.f63178eT) {
            YFl(str, this.f63277nc, canvas);
            YFl(str, this.f63275eT, canvas);
        } else {
            YFl(str, this.f63275eT, canvas);
            YFl(str, this.f63277nc, canvas);
        }
    }

    private void YFl(String str, C5735Sg c5735Sg, Canvas canvas, float f3) {
        int length = 0;
        while (length < str.length()) {
            String strYFl = YFl(str, length);
            length += strYFl.length();
            YFl(strYFl, c5735Sg, canvas);
            canvas.translate(this.f63277nc.measureText(strYFl) + f3, 0.0f);
        }
    }

    private void YFl(String str, C5735Sg c5735Sg, C5755tN c5755tN, Canvas canvas, float f3, float f4, float f5) {
        for (int i3 = 0; i3 < str.length(); i3++) {
            AlY alY = this.f63276lG.pDU().get(AlY.YFl(str.charAt(i3), c5755tN.YFl(), c5755tN.m56343tN()));
            if (alY != null) {
                YFl(alY, f4, c5735Sg, canvas);
                canvas.translate((((float) alY.m56278Sg()) * f4 * C5770vc.YFl()) + f5, 0.0f);
            }
        }
    }

    /* JADX INFO: renamed from: tN */
    private boolean m56348tN(int i3) {
        return Character.getType(i3) == 16 || Character.getType(i3) == 27 || Character.getType(i3) == 6 || Character.getType(i3) == 28 || Character.getType(i3) == 8 || Character.getType(i3) == 19;
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl
    /* JADX INFO: renamed from: Sg */
    public void mo56344Sg(Canvas canvas, Matrix matrix, int i3) {
        super.mo56344Sg(canvas, matrix, i3);
        C5735Sg c5735SgDSW = this.f63269EH.DSW();
        C5755tN c5755tN = this.f63276lG.m56142EH().get(c5735SgDSW.f63177Sg);
        if (c5755tN == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        YFl(c5735SgDSW, matrix);
        if (this.rkt.VOe()) {
            YFl(c5735SgDSW, matrix, c5755tN, canvas);
        } else {
            YFl(c5735SgDSW, c5755tN, canvas);
        }
        canvas.restore();
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl, com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5722wN
    public void YFl(RectF rectF, Matrix matrix, boolean z2) {
        super.YFl(rectF, matrix, z2);
        rectF.set(0.0f, 0.0f, this.f63276lG.AlY().width(), this.f63276lG.AlY().height());
    }
}
