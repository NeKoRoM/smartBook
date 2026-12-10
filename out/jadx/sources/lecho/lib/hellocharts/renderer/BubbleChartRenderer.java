package lecho.lib.hellocharts.renderer;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.Iterator;
import lecho.lib.hellocharts.computator.ChartComputator;
import lecho.lib.hellocharts.formatter.BubbleChartValueFormatter;
import lecho.lib.hellocharts.model.BubbleChartData;
import lecho.lib.hellocharts.model.BubbleValue;
import lecho.lib.hellocharts.model.SelectedValue;
import lecho.lib.hellocharts.model.ValueShape;
import lecho.lib.hellocharts.model.Viewport;
import lecho.lib.hellocharts.provider.BubbleChartDataProvider;
import lecho.lib.hellocharts.util.ChartUtils;

/* JADX INFO: loaded from: classes10.dex */
public class BubbleChartRenderer extends AbstractChartRenderer {

    /* JADX INFO: renamed from: A */
    private boolean f183350A;

    /* JADX INFO: renamed from: B */
    private boolean f183351B;

    /* JADX INFO: renamed from: C */
    private BubbleChartValueFormatter f183352C;

    /* JADX INFO: renamed from: D */
    private Viewport f183353D;

    /* JADX INFO: renamed from: q */
    private BubbleChartDataProvider f183354q;

    /* JADX INFO: renamed from: r */
    private int f183355r;

    /* JADX INFO: renamed from: s */
    private float f183356s;

    /* JADX INFO: renamed from: t */
    private float f183357t;

    /* JADX INFO: renamed from: u */
    private boolean f183358u;

    /* JADX INFO: renamed from: v */
    private float f183359v;

    /* JADX INFO: renamed from: w */
    private float f183360w;

    /* JADX INFO: renamed from: x */
    private PointF f183361x;

    /* JADX INFO: renamed from: y */
    private Paint f183362y;

    /* JADX INFO: renamed from: z */
    private RectF f183363z;

    /* JADX INFO: renamed from: p */
    private void m161077p() {
        float fAbs = Float.MIN_VALUE;
        this.f183353D.m161036f(Float.MAX_VALUE, Float.MIN_VALUE, Float.MIN_VALUE, Float.MAX_VALUE);
        BubbleChartData bubbleChartData = this.f183354q.getBubbleChartData();
        for (BubbleValue bubbleValue : bubbleChartData.m160924r()) {
            if (Math.abs(bubbleValue.m160935h()) > fAbs) {
                fAbs = Math.abs(bubbleValue.m160935h());
            }
            float fM160933f = bubbleValue.m160933f();
            Viewport viewport = this.f183353D;
            if (fM160933f < viewport.f183303b) {
                viewport.f183303b = bubbleValue.m160933f();
            }
            float fM160933f2 = bubbleValue.m160933f();
            Viewport viewport2 = this.f183353D;
            if (fM160933f2 > viewport2.f183305d) {
                viewport2.f183305d = bubbleValue.m160933f();
            }
            float fM160934g = bubbleValue.m160934g();
            Viewport viewport3 = this.f183353D;
            if (fM160934g < viewport3.f183306f) {
                viewport3.f183306f = bubbleValue.m160934g();
            }
            float fM160934g2 = bubbleValue.m160934g();
            Viewport viewport4 = this.f183353D;
            if (fM160934g2 > viewport4.f183304c) {
                viewport4.f183304c = bubbleValue.m160934g();
            }
        }
        this.f183359v = (float) Math.sqrt(((double) fAbs) / 3.141592653589793d);
        float fM161040j = this.f183353D.m161040j() / (this.f183359v * 4.0f);
        this.f183356s = fM161040j;
        if (fM161040j == 0.0f) {
            this.f183356s = 1.0f;
        }
        float fM161033c = this.f183353D.m161033c() / (this.f183359v * 4.0f);
        this.f183357t = fM161033c;
        if (fM161033c == 0.0f) {
            this.f183357t = 1.0f;
        }
        this.f183356s *= bubbleChartData.m160921o();
        float fM160921o = this.f183357t * bubbleChartData.m160921o();
        this.f183357t = fM160921o;
        Viewport viewport5 = this.f183353D;
        float f3 = this.f183359v;
        viewport5.m161034d((-f3) * this.f183356s, (-f3) * fM160921o);
        this.f183360w = ChartUtils.m161142b(this.f183315i, this.f183354q.getBubbleChartData().m160923q());
    }

    /* JADX INFO: renamed from: q */
    private void m161078q(Canvas canvas, BubbleValue bubbleValue) {
        float fM161084w = m161084w(bubbleValue, this.f183361x);
        int i3 = this.f183355r;
        this.f183363z.inset(i3, i3);
        this.f183362y.setColor(bubbleValue.m160929b());
        m161079r(canvas, bubbleValue, fM161084w - i3, 0);
    }

    /* JADX INFO: renamed from: r */
    private void m161079r(Canvas canvas, BubbleValue bubbleValue, float f3, int i3) {
        if (ValueShape.SQUARE.equals(bubbleValue.m160932e())) {
            canvas.drawRect(this.f183363z, this.f183362y);
        } else {
            if (!ValueShape.CIRCLE.equals(bubbleValue.m160932e())) {
                throw new IllegalArgumentException("Invalid bubble shape: " + bubbleValue.m160932e());
            }
            PointF pointF = this.f183361x;
            canvas.drawCircle(pointF.x, pointF.y, f3, this.f183362y);
        }
        if (1 == i3) {
            if (this.f183350A || this.f183351B) {
                PointF pointF2 = this.f183361x;
                m161081t(canvas, bubbleValue, pointF2.x, pointF2.y);
                return;
            }
            return;
        }
        if (i3 != 0) {
            throw new IllegalStateException("Cannot process bubble in mode: " + i3);
        }
        if (this.f183350A) {
            PointF pointF3 = this.f183361x;
            m161081t(canvas, bubbleValue, pointF3.x, pointF3.y);
        }
    }

    /* JADX INFO: renamed from: s */
    private void m161080s(Canvas canvas) {
        Iterator it = this.f183354q.getBubbleChartData().m160924r().iterator();
        while (it.hasNext()) {
            m161078q(canvas, (BubbleValue) it.next());
        }
    }

    /* JADX INFO: renamed from: t */
    private void m161081t(Canvas canvas, BubbleValue bubbleValue, float f3, float f4) {
        Rect rectM160810j = this.f183309c.m160810j();
        int iMo160829a = this.f183352C.mo160829a(this.f183318l, bubbleValue);
        if (iMo160829a == 0) {
            return;
        }
        Paint paint = this.f183310d;
        char[] cArr = this.f183318l;
        float fMeasureText = paint.measureText(cArr, cArr.length - iMo160829a, iMo160829a);
        int iAbs = Math.abs(this.f183313g.ascent);
        float f5 = fMeasureText / 2.0f;
        int i3 = this.f183320n;
        float f6 = (f3 - f5) - i3;
        float f7 = f5 + f3 + i3;
        float f8 = iAbs / 2;
        float f9 = (f4 - f8) - i3;
        float f10 = f8 + f4 + i3;
        if (f9 < rectM160810j.top) {
            f10 = iAbs + f4 + (i3 * 2);
            f9 = f4;
        }
        if (f10 > rectM160810j.bottom) {
            f9 = (f4 - iAbs) - (i3 * 2);
        } else {
            f4 = f10;
        }
        if (f6 < rectM160810j.left) {
            f7 = (i3 * 2) + f3 + fMeasureText;
            f6 = f3;
        }
        if (f7 > rectM160810j.right) {
            f6 = (f3 - fMeasureText) - (i3 * 2);
        } else {
            f3 = f7;
        }
        this.f183312f.set(f6, f9, f3, f4);
        char[] cArr2 = this.f183318l;
        m161052o(canvas, cArr2, cArr2.length - iMo160829a, iMo160829a, bubbleValue.m160930c());
    }

    /* JADX INFO: renamed from: u */
    private void m161082u(Canvas canvas, BubbleValue bubbleValue) {
        float fM161084w = m161084w(bubbleValue, this.f183361x);
        this.f183362y.setColor(bubbleValue.m160930c());
        m161079r(canvas, bubbleValue, fM161084w, 1);
    }

    /* JADX INFO: renamed from: v */
    private void m161083v(Canvas canvas) {
        m161082u(canvas, (BubbleValue) this.f183354q.getBubbleChartData().m160924r().get(this.f183317k.m161011b()));
    }

    /* JADX INFO: renamed from: w */
    private float m161084w(BubbleValue bubbleValue, PointF pointF) {
        float fM160803c;
        float fMo160804d = this.f183309c.mo160804d(bubbleValue.m160933f());
        float fMo160805e = this.f183309c.mo160805e(bubbleValue.m160934g());
        float fSqrt = (float) Math.sqrt(((double) Math.abs(bubbleValue.m160935h())) / 3.141592653589793d);
        if (this.f183358u) {
            fM160803c = this.f183309c.m160802b(fSqrt * this.f183356s);
        } else {
            fM160803c = this.f183309c.m160803c(fSqrt * this.f183357t);
        }
        float f3 = this.f183360w;
        int i3 = this.f183355r;
        if (fM160803c < i3 + f3) {
            fM160803c = i3 + f3;
        }
        this.f183361x.set(fMo160804d, fMo160805e);
        if (ValueShape.SQUARE.equals(bubbleValue.m160932e())) {
            this.f183363z.set(fMo160804d - fM160803c, fMo160805e - fM160803c, fMo160804d + fM160803c, fMo160805e + fM160803c);
        }
        return fM160803c;
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: b */
    public boolean mo161085b(float f3, float f4) {
        this.f183317k.m161010a();
        int i3 = 0;
        for (BubbleValue bubbleValue : this.f183354q.getBubbleChartData().m160924r()) {
            float fM161084w = m161084w(bubbleValue, this.f183361x);
            if (!ValueShape.SQUARE.equals(bubbleValue.m160932e())) {
                if (!ValueShape.CIRCLE.equals(bubbleValue.m160932e())) {
                    throw new IllegalArgumentException("Invalid bubble shape: " + bubbleValue.m160932e());
                }
                PointF pointF = this.f183361x;
                float f5 = f3 - pointF.x;
                float f6 = f4 - pointF.y;
                if (((float) Math.sqrt((f5 * f5) + (f6 * f6))) <= fM161084w) {
                    this.f183317k.m161015f(i3, i3, SelectedValue.SelectedValueType.NONE);
                }
            } else if (this.f183363z.contains(f3, f4)) {
                this.f183317k.m161015f(i3, i3, SelectedValue.SelectedValueType.NONE);
            }
            i3++;
        }
        return mo161046e();
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: f */
    public void mo161086f() {
        if (this.f183314h) {
            m161077p();
            this.f183309c.m160825y(this.f183353D);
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
        m161080s(canvas);
        if (mo161046e()) {
            m161083v(canvas);
        }
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: k */
    public void mo161089k() {
        Rect rectM160810j = this.f183308b.getChartComputator().m160810j();
        if (rectM160810j.width() < rectM160810j.height()) {
            this.f183358u = true;
        } else {
            this.f183358u = false;
        }
    }

    @Override // lecho.lib.hellocharts.renderer.AbstractChartRenderer, lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: l */
    public void mo161049l() {
        super.mo161049l();
        BubbleChartData bubbleChartData = this.f183354q.getBubbleChartData();
        this.f183350A = bubbleChartData.m160925s();
        this.f183351B = bubbleChartData.m160926t();
        this.f183352C = bubbleChartData.m160922p();
        mo161086f();
    }
}
