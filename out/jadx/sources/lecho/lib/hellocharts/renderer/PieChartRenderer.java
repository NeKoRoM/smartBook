package lecho.lib.hellocharts.renderer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import java.util.Iterator;
import lecho.lib.hellocharts.computator.ChartComputator;
import lecho.lib.hellocharts.formatter.PieChartValueFormatter;
import lecho.lib.hellocharts.model.PieChartData;
import lecho.lib.hellocharts.model.SelectedValue;
import lecho.lib.hellocharts.model.SliceValue;
import lecho.lib.hellocharts.model.Viewport;
import lecho.lib.hellocharts.provider.PieChartDataProvider;
import lecho.lib.hellocharts.util.ChartUtils;

/* JADX INFO: loaded from: classes8.dex */
public class PieChartRenderer extends AbstractChartRenderer {

    /* JADX INFO: renamed from: A */
    private float f183385A;

    /* JADX INFO: renamed from: B */
    private Paint f183386B;

    /* JADX INFO: renamed from: C */
    private Paint f183387C;

    /* JADX INFO: renamed from: D */
    private Paint.FontMetricsInt f183388D;

    /* JADX INFO: renamed from: E */
    private Paint f183389E;

    /* JADX INFO: renamed from: F */
    private Paint.FontMetricsInt f183390F;

    /* JADX INFO: renamed from: G */
    private Paint f183391G;

    /* JADX INFO: renamed from: H */
    private boolean f183392H;

    /* JADX INFO: renamed from: I */
    private boolean f183393I;

    /* JADX INFO: renamed from: J */
    private boolean f183394J;

    /* JADX INFO: renamed from: K */
    private PieChartValueFormatter f183395K;

    /* JADX INFO: renamed from: L */
    private Viewport f183396L;

    /* JADX INFO: renamed from: M */
    private Bitmap f183397M;

    /* JADX INFO: renamed from: N */
    private Canvas f183398N;

    /* JADX INFO: renamed from: q */
    private int f183399q;

    /* JADX INFO: renamed from: r */
    private PieChartDataProvider f183400r;

    /* JADX INFO: renamed from: s */
    private Paint f183401s;

    /* JADX INFO: renamed from: t */
    private float f183402t;

    /* JADX INFO: renamed from: u */
    private RectF f183403u;

    /* JADX INFO: renamed from: v */
    private RectF f183404v;

    /* JADX INFO: renamed from: w */
    private PointF f183405w;

    /* JADX INFO: renamed from: x */
    private int f183406x;

    /* JADX INFO: renamed from: y */
    private float f183407y;

    /* JADX INFO: renamed from: z */
    private boolean f183408z;

    /* JADX INFO: renamed from: A */
    private void m161121A(PointF pointF) {
        float length = pointF.length();
        pointF.set(pointF.x / length, pointF.y / length);
    }

    /* JADX INFO: renamed from: B */
    private float m161122B(float f3, float f4, float f5, float f6) {
        return ((((float) Math.toDegrees(Math.atan2(-(f3 - f5), f4 - f6))) + 360.0f) % 360.0f) + 90.0f;
    }

    /* JADX INFO: renamed from: p */
    private void m161123p() {
        Rect rectM160810j = this.f183309c.m160810j();
        float fMin = Math.min(rectM160810j.width() / 2.0f, rectM160810j.height() / 2.0f);
        float fCenterX = rectM160810j.centerX();
        float fCenterY = rectM160810j.centerY();
        int i3 = this.f183406x;
        this.f183403u.set((fCenterX - fMin) + i3, (fCenterY - fMin) + i3, (fCenterX + fMin) - i3, (fCenterY + fMin) - i3);
        float fWidth = this.f183403u.width() * 0.5f * (1.0f - this.f183407y);
        this.f183403u.inset(fWidth, fWidth);
    }

    /* JADX INFO: renamed from: q */
    private void m161124q() {
        this.f183396L.m161036f(0.0f, 100.0f, 100.0f, 0.0f);
        this.f183402t = 0.0f;
        Iterator it = this.f183400r.getPieChartData().m160985A().iterator();
        while (it.hasNext()) {
            this.f183402t += Math.abs(((SliceValue) it.next()).m161022e());
        }
    }

    /* JADX INFO: renamed from: r */
    private void m161125r(Canvas canvas) {
        PieChartData pieChartData = this.f183400r.getPieChartData();
        float fWidth = (this.f183403u.width() / 2.0f) * pieChartData.m160992p();
        float fCenterX = this.f183403u.centerX();
        float fCenterY = this.f183403u.centerY();
        canvas.drawCircle(fCenterX, fCenterY, fWidth, this.f183386B);
        if (TextUtils.isEmpty(pieChartData.m160993q())) {
            return;
        }
        int iAbs = Math.abs(this.f183388D.ascent);
        if (TextUtils.isEmpty(pieChartData.m160997u())) {
            canvas.drawText(pieChartData.m160993q(), fCenterX, fCenterY + (iAbs / 4), this.f183387C);
            return;
        }
        int iAbs2 = Math.abs(this.f183390F.ascent);
        canvas.drawText(pieChartData.m160993q(), fCenterX, fCenterY - (iAbs * 0.2f), this.f183387C);
        canvas.drawText(pieChartData.m160997u(), fCenterX, fCenterY + iAbs2, this.f183389E);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0079  */
    /* JADX WARN: Code duplicated, block: B:17:0x007d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0087  */
    /* JADX WARN: Code duplicated, block: B:21:0x0096  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:23:0x00ae  */
    /* JADX INFO: renamed from: s */
    private void m161126s(Canvas canvas, SliceValue sliceValue, float f3, float f4) {
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        double d3 = f3 + (f4 / 2.0f);
        this.f183405w.set((float) Math.cos(Math.toRadians(d3)), (float) Math.sin(Math.toRadians(d3)));
        m161121A(this.f183405w);
        int iMo160832a = this.f183395K.mo160832a(this.f183318l, sliceValue);
        if (iMo160832a == 0) {
            return;
        }
        Paint paint = this.f183310d;
        char[] cArr = this.f183318l;
        float fMeasureText = paint.measureText(cArr, cArr.length - iMo160832a, iMo160832a);
        int iAbs = Math.abs(this.f183313g.ascent);
        float fCenterX = this.f183403u.centerX();
        float fCenterY = this.f183403u.centerY();
        float fWidth = this.f183403u.width() / 2.0f;
        boolean z2 = this.f183392H;
        if (!z2) {
            if (this.f183408z) {
                f6 = fWidth - ((fWidth - (this.f183385A * fWidth)) / 2.0f);
            } else {
                f5 = 0.7f;
            }
            PointF pointF = this.f183405w;
            f7 = (pointF.x * f6) + fCenterX;
            f8 = (f6 * pointF.y) + fCenterY;
            if (z2) {
                if (f7 > fCenterX) {
                    int i3 = this.f183320n;
                    f11 = i3 + f7;
                    f9 = f7 + fMeasureText + (i3 * 3);
                } else {
                    int i4 = this.f183320n;
                    f11 = (f7 - fMeasureText) - (i4 * 3);
                    f9 = f7 - i4;
                }
                if (f8 > fCenterY) {
                    int i5 = this.f183320n;
                    f12 = i5 + f8;
                    f10 = f8 + iAbs + (i5 * 3);
                } else {
                    float f13 = f8 - iAbs;
                    int i6 = this.f183320n;
                    f12 = f13 - (i6 * 3);
                    f10 = f8 - i6;
                }
            } else {
                float f14 = fMeasureText / 2.0f;
                int i7 = this.f183320n;
                float f15 = (f7 - f14) - i7;
                f9 = f7 + f14 + i7;
                float f16 = iAbs / 2;
                float f17 = (f8 - f16) - i7;
                f10 = f8 + f16 + i7;
                f11 = f15;
                f12 = f17;
            }
            this.f183312f.set(f11, f12, f9, f10);
            char[] cArr2 = this.f183318l;
            m161052o(canvas, cArr2, cArr2.length - iMo160832a, iMo160832a, sliceValue.m161020c());
        }
        f5 = 1.0f;
        f6 = fWidth * f5;
        PointF pointF2 = this.f183405w;
        f7 = (pointF2.x * f6) + fCenterX;
        f8 = (f6 * pointF2.y) + fCenterY;
        if (z2) {
            if (f7 > fCenterX) {
                int i8 = this.f183320n;
                f11 = i8 + f7;
                f9 = f7 + fMeasureText + (i8 * 3);
            } else {
                int i9 = this.f183320n;
                f11 = (f7 - fMeasureText) - (i9 * 3);
                f9 = f7 - i9;
            }
            if (f8 > fCenterY) {
                int i10 = this.f183320n;
                f12 = i10 + f8;
                f10 = f8 + iAbs + (i10 * 3);
            } else {
                float f18 = f8 - iAbs;
                int i11 = this.f183320n;
                f12 = f18 - (i11 * 3);
                f10 = f8 - i11;
            }
        } else {
            float f19 = fMeasureText / 2.0f;
            int i12 = this.f183320n;
            float f110 = (f7 - f19) - i12;
            f9 = f7 + f19 + i12;
            float f111 = iAbs / 2;
            float f112 = (f8 - f111) - i12;
            f10 = f8 + f111 + i12;
            f11 = f110;
            f12 = f112;
        }
        this.f183312f.set(f11, f12, f9, f10);
        char[] cArr3 = this.f183318l;
        m161052o(canvas, cArr3, cArr3.length - iMo160832a, iMo160832a, sliceValue.m161020c());
    }

    /* JADX INFO: renamed from: u */
    private void m161127u(Canvas canvas) {
        int iM161142b;
        PieChartData pieChartData = this.f183400r.getPieChartData();
        if (pieChartData.m160985A().size() >= 2 && (iM161142b = ChartUtils.m161142b(this.f183315i, pieChartData.m161002z())) >= 1) {
            float f3 = 360.0f / this.f183402t;
            float f4 = this.f183399q;
            float fWidth = this.f183403u.width() / 2.0f;
            this.f183391G.setStrokeWidth(iM161142b);
            Iterator it = pieChartData.m160985A().iterator();
            while (it.hasNext()) {
                float fAbs = Math.abs(((SliceValue) it.next()).m161022e()) * f3;
                double d3 = f4;
                this.f183405w.set((float) Math.cos(Math.toRadians(d3)), (float) Math.sin(Math.toRadians(d3)));
                m161121A(this.f183405w);
                canvas.drawLine(this.f183403u.centerX(), this.f183403u.centerY(), (this.f183405w.x * (this.f183406x + fWidth)) + this.f183403u.centerX(), (this.f183405w.y * (this.f183406x + fWidth)) + this.f183403u.centerY(), this.f183391G);
                f4 += fAbs;
            }
        }
    }

    /* JADX INFO: renamed from: v */
    private void m161128v(Canvas canvas, SliceValue sliceValue, float f3, float f4, int i3) {
        double d3 = (f4 / 2.0f) + f3;
        this.f183405w.set((float) Math.cos(Math.toRadians(d3)), (float) Math.sin(Math.toRadians(d3)));
        m161121A(this.f183405w);
        this.f183404v.set(this.f183403u);
        if (1 != i3) {
            this.f183401s.setColor(sliceValue.m161019b());
            canvas.drawArc(this.f183404v, f3, f4, true, this.f183401s);
            return;
        }
        RectF rectF = this.f183404v;
        int i4 = this.f183406x;
        rectF.inset(-i4, -i4);
        this.f183401s.setColor(sliceValue.m161020c());
        canvas.drawArc(this.f183404v, f3, f4, true, this.f183401s);
    }

    /* JADX INFO: renamed from: w */
    private void m161129w(Canvas canvas) {
        PieChartData pieChartData = this.f183400r.getPieChartData();
        float f3 = 360.0f / this.f183402t;
        float f4 = this.f183399q;
        int i3 = 0;
        for (SliceValue sliceValue : pieChartData.m160985A()) {
            float fAbs = Math.abs(sliceValue.m161022e()) * f3;
            if (mo161046e() && this.f183317k.m161011b() == i3) {
                m161128v(canvas, sliceValue, f4, fAbs, 1);
            } else {
                m161128v(canvas, sliceValue, f4, fAbs, 0);
            }
            f4 += fAbs;
            i3++;
        }
    }

    /* JADX INFO: renamed from: C */
    public void m161130C(int i3) {
        this.f183399q = ((i3 % 360) + 360) % 360;
    }

    /* JADX INFO: renamed from: D */
    public void m161131D(float f3) {
        if (f3 < 0.0f) {
            f3 = 0.0f;
        } else if (f3 > 1.0f) {
            f3 = 1.0f;
        }
        this.f183407y = f3;
        m161123p();
    }

    /* JADX INFO: renamed from: E */
    public void m161132E(RectF rectF) {
        this.f183403u = rectF;
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: b */
    public boolean mo161085b(float f3, float f4) {
        this.f183317k.m161010a();
        PieChartData pieChartData = this.f183400r.getPieChartData();
        float fCenterX = this.f183403u.centerX();
        float fCenterY = this.f183403u.centerY();
        float fWidth = this.f183403u.width() / 2.0f;
        this.f183405w.set(f3 - fCenterX, f4 - fCenterY);
        int i3 = 0;
        if (this.f183405w.length() > this.f183406x + fWidth) {
            return false;
        }
        if (pieChartData.m160986B() && this.f183405w.length() < fWidth * pieChartData.m160992p()) {
            return false;
        }
        float fM161122B = ((m161122B(f3, f4, fCenterX, fCenterY) - this.f183399q) + 360.0f) % 360.0f;
        float f5 = 360.0f / this.f183402t;
        Iterator it = pieChartData.m160985A().iterator();
        float f6 = 0.0f;
        while (it.hasNext()) {
            float fAbs = Math.abs(((SliceValue) it.next()).m161022e()) * f5;
            if (fM161122B >= f6) {
                this.f183317k.m161015f(i3, i3, SelectedValue.SelectedValueType.NONE);
            }
            f6 += fAbs;
            i3++;
        }
        return mo161046e();
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: f */
    public void mo161086f() {
        if (this.f183314h) {
            m161124q();
            this.f183309c.m160825y(this.f183396L);
            ChartComputator chartComputator = this.f183309c;
            chartComputator.m160823w(chartComputator.m160814n());
        }
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: i */
    public void mo161087i(Canvas canvas) {
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: j */
    public void mo161088j(Canvas canvas) {
        Canvas canvas2;
        if (this.f183397M != null) {
            canvas2 = this.f183398N;
            canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
        } else {
            canvas2 = canvas;
        }
        m161129w(canvas2);
        m161127u(canvas2);
        if (this.f183408z) {
            m161125r(canvas2);
        }
        m161133t(canvas2);
        Bitmap bitmap = this.f183397M;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: k */
    public void mo161089k() {
        m161123p();
        if (this.f183309c.m160809i() <= 0 || this.f183309c.m160808h() <= 0) {
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f183309c.m160809i(), this.f183309c.m160808h(), Bitmap.Config.ARGB_8888);
        this.f183397M = bitmapCreateBitmap;
        this.f183398N.setBitmap(bitmapCreateBitmap);
    }

    @Override // lecho.lib.hellocharts.renderer.AbstractChartRenderer, lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: l */
    public void mo161049l() {
        super.mo161049l();
        PieChartData pieChartData = this.f183400r.getPieChartData();
        this.f183392H = pieChartData.m160989E();
        this.f183393I = pieChartData.m160987C();
        this.f183394J = pieChartData.m160988D();
        this.f183395K = pieChartData.m161001y();
        this.f183408z = pieChartData.m160986B();
        this.f183385A = pieChartData.m160992p();
        this.f183386B.setColor(pieChartData.m160991o());
        if (pieChartData.m160996t() != null) {
            this.f183387C.setTypeface(pieChartData.m160996t());
        }
        this.f183387C.setTextSize(ChartUtils.m161143c(this.f183316j, pieChartData.m160995s()));
        this.f183387C.setColor(pieChartData.m160994r());
        this.f183387C.getFontMetricsInt(this.f183388D);
        if (pieChartData.m161000x() != null) {
            this.f183389E.setTypeface(pieChartData.m161000x());
        }
        this.f183389E.setTextSize(ChartUtils.m161143c(this.f183316j, pieChartData.m160999w()));
        this.f183389E.setColor(pieChartData.m160998v());
        this.f183389E.getFontMetricsInt(this.f183390F);
        mo161086f();
    }

    /* JADX INFO: renamed from: t */
    public void m161133t(Canvas canvas) {
        PieChartData pieChartData = this.f183400r.getPieChartData();
        float f3 = 360.0f / this.f183402t;
        float f4 = this.f183399q;
        int i3 = 0;
        for (SliceValue sliceValue : pieChartData.m160985A()) {
            float fAbs = Math.abs(sliceValue.m161022e()) * f3;
            if (mo161046e()) {
                if (this.f183393I) {
                    m161126s(canvas, sliceValue, f4, fAbs);
                } else if (this.f183394J && this.f183317k.m161011b() == i3) {
                    m161126s(canvas, sliceValue, f4, fAbs);
                }
            } else if (this.f183393I) {
                m161126s(canvas, sliceValue, f4, fAbs);
            }
            f4 += fAbs;
            i3++;
        }
    }

    /* JADX INFO: renamed from: x */
    public int m161134x() {
        return this.f183399q;
    }

    /* JADX INFO: renamed from: y */
    public float m161135y() {
        return this.f183407y;
    }

    /* JADX INFO: renamed from: z */
    public RectF m161136z() {
        return this.f183403u;
    }
}
