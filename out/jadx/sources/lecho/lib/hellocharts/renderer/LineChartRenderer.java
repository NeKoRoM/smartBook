package lecho.lib.hellocharts.renderer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Shader;
import java.util.Iterator;
import lecho.lib.hellocharts.computator.ChartComputator;
import lecho.lib.hellocharts.model.Line;
import lecho.lib.hellocharts.model.LineChartData;
import lecho.lib.hellocharts.model.PointValue;
import lecho.lib.hellocharts.model.SelectedValue;
import lecho.lib.hellocharts.model.ValueShape;
import lecho.lib.hellocharts.model.Viewport;
import lecho.lib.hellocharts.provider.LineChartDataProvider;
import lecho.lib.hellocharts.util.ChartUtils;
import lecho.lib.hellocharts.view.Chart;

/* JADX INFO: loaded from: classes14.dex */
public class LineChartRenderer extends AbstractChartRenderer {

    /* JADX INFO: renamed from: q */
    private LineChartDataProvider f183375q;

    /* JADX INFO: renamed from: r */
    private int f183376r;

    /* JADX INFO: renamed from: s */
    private float f183377s;

    /* JADX INFO: renamed from: t */
    private int f183378t;

    /* JADX INFO: renamed from: u */
    private Path f183379u;

    /* JADX INFO: renamed from: v */
    private Paint f183380v;

    /* JADX INFO: renamed from: w */
    private Paint f183381w;

    /* JADX INFO: renamed from: x */
    private Bitmap f183382x;

    /* JADX INFO: renamed from: y */
    private Canvas f183383y;

    /* JADX INFO: renamed from: z */
    private Viewport f183384z;

    public LineChartRenderer(Context context, Chart chart, LineChartDataProvider lineChartDataProvider) {
        super(context, chart);
        this.f183379u = new Path();
        this.f183380v = new Paint();
        this.f183381w = new Paint();
        this.f183383y = new Canvas();
        this.f183384z = new Viewport();
        this.f183375q = lineChartDataProvider;
        this.f183378t = ChartUtils.m161142b(this.f183315i, 4);
        this.f183380v.setAntiAlias(true);
        this.f183380v.setStyle(Paint.Style.STROKE);
        this.f183380v.setStrokeCap(Paint.Cap.ROUND);
        this.f183380v.setStrokeWidth(ChartUtils.m161142b(this.f183315i, 3));
        this.f183381w.setAntiAlias(true);
        this.f183381w.setStyle(Paint.Style.FILL);
        this.f183376r = ChartUtils.m161142b(this.f183315i, 2);
    }

    /* JADX INFO: renamed from: A */
    private void m161107A(Canvas canvas) {
        int iM161011b = this.f183317k.m161011b();
        m161117w(canvas, (Line) this.f183375q.getLineChartData().m160981p().get(iM161011b), iM161011b, 1);
    }

    /* JADX INFO: renamed from: B */
    private boolean m161108B(float f3, float f4, float f5, float f6, float f7) {
        return Math.pow((double) (f5 - f3), 2.0d) + Math.pow((double) (f6 - f4), 2.0d) <= Math.pow((double) f7, 2.0d) * 2.0d;
    }

    /* JADX INFO: renamed from: C */
    private void m161109C(Line line) {
        this.f183380v.setStrokeWidth(ChartUtils.m161142b(this.f183315i, line.m160963k()));
        this.f183380v.setColor(line.m160955c());
        this.f183380v.setPathEffect(line.m160959g());
        this.f183380v.setShader(null);
    }

    /* JADX INFO: renamed from: p */
    private int m161110p() {
        int iM160961i;
        int i3 = 0;
        for (Line line : this.f183375q.getLineChartData().m160981p()) {
            if (m161112r(line) && (iM160961i = line.m160961i() + 4) > i3) {
                i3 = iM160961i;
            }
        }
        return ChartUtils.m161142b(this.f183315i, i3);
    }

    /* JADX INFO: renamed from: q */
    private void m161111q() {
        this.f183384z.m161036f(Float.MAX_VALUE, Float.MIN_VALUE, Float.MIN_VALUE, Float.MAX_VALUE);
        Iterator it = this.f183375q.getLineChartData().m160981p().iterator();
        while (it.hasNext()) {
            for (PointValue pointValue : ((Line) it.next()).m160964l()) {
                float fM161005c = pointValue.m161005c();
                Viewport viewport = this.f183384z;
                if (fM161005c < viewport.f183303b) {
                    viewport.f183303b = pointValue.m161005c();
                }
                float fM161005c2 = pointValue.m161005c();
                Viewport viewport2 = this.f183384z;
                if (fM161005c2 > viewport2.f183305d) {
                    viewport2.f183305d = pointValue.m161005c();
                }
                float fM161006d = pointValue.m161006d();
                Viewport viewport3 = this.f183384z;
                if (fM161006d < viewport3.f183306f) {
                    viewport3.f183306f = pointValue.m161006d();
                }
                float fM161006d2 = pointValue.m161006d();
                Viewport viewport4 = this.f183384z;
                if (fM161006d2 > viewport4.f183304c) {
                    viewport4.f183304c = pointValue.m161006d();
                }
            }
        }
    }

    /* JADX INFO: renamed from: r */
    private boolean m161112r(Line line) {
        return line.m160968p() || line.m160964l().size() == 1;
    }

    /* JADX INFO: renamed from: s */
    private void m161113s(Canvas canvas, Line line) {
        int size = line.m160964l().size();
        if (size < 2) {
            return;
        }
        Rect rectM160810j = this.f183309c.m160810j();
        float fMin = Math.min(rectM160810j.bottom, Math.max(this.f183309c.mo160805e(this.f183377s), rectM160810j.top));
        float fMax = Math.max(this.f183309c.mo160804d(((PointValue) line.m160964l().get(0)).m161005c()), rectM160810j.left);
        this.f183379u.lineTo(Math.min(this.f183309c.mo160804d(((PointValue) line.m160964l().get(size - 1)).m161005c()), rectM160810j.right), fMin);
        this.f183379u.lineTo(fMax, fMin);
        this.f183379u.close();
        this.f183380v.setStyle(Paint.Style.FILL);
        this.f183380v.setAlpha(line.m160954b());
        this.f183380v.setShader(line.m160958f() ? new LinearGradient(0.0f, 0.0f, 0.0f, canvas.getHeight(), line.m160955c(), line.m160955c() & 16777215, Shader.TileMode.MIRROR) : null);
        canvas.drawPath(this.f183379u, this.f183380v);
        this.f183380v.setStyle(Paint.Style.STROKE);
    }

    /* JADX INFO: renamed from: t */
    private void m161114t(Canvas canvas, Line line, PointValue pointValue, float f3, float f4, float f5) {
        float f6;
        float f7;
        Rect rectM160810j = this.f183309c.m160810j();
        int iMo160831a = line.m160957e().mo160831a(this.f183318l, pointValue);
        if (iMo160831a == 0) {
            return;
        }
        Paint paint = this.f183310d;
        char[] cArr = this.f183318l;
        float fMeasureText = paint.measureText(cArr, cArr.length - iMo160831a, iMo160831a);
        int iAbs = Math.abs(this.f183313g.ascent);
        float f8 = fMeasureText / 2.0f;
        int i3 = this.f183320n;
        float f9 = (f3 - f8) - i3;
        float f10 = f8 + f3 + i3;
        if (pointValue.m161006d() >= this.f183377s) {
            f7 = f4 - f5;
            f6 = (f7 - iAbs) - (this.f183320n * 2);
        } else {
            f6 = f4 + f5;
            f7 = iAbs + f6 + (this.f183320n * 2);
        }
        if (f6 < rectM160810j.top) {
            f6 = f4 + f5;
            f7 = iAbs + f6 + (this.f183320n * 2);
        }
        if (f7 > rectM160810j.bottom) {
            f7 = f4 - f5;
            f6 = (f7 - iAbs) - (this.f183320n * 2);
        }
        if (f9 < rectM160810j.left) {
            f10 = f3 + fMeasureText + (this.f183320n * 2);
            f9 = f3;
        }
        if (f10 > rectM160810j.right) {
            f9 = (f3 - fMeasureText) - (this.f183320n * 2);
        } else {
            f3 = f10;
        }
        this.f183312f.set(f9, f6, f3, f7);
        char[] cArr2 = this.f183318l;
        m161052o(canvas, cArr2, cArr2.length - iMo160831a, iMo160831a, line.m160956d());
    }

    /* JADX INFO: renamed from: u */
    private void m161115u(Canvas canvas, Line line) {
        m161109C(line);
        int i3 = 0;
        for (PointValue pointValue : line.m160964l()) {
            float fMo160804d = this.f183309c.mo160804d(pointValue.m161005c());
            float fMo160805e = this.f183309c.mo160805e(pointValue.m161006d());
            if (i3 == 0) {
                this.f183379u.moveTo(fMo160804d, fMo160805e);
            } else {
                this.f183379u.lineTo(fMo160804d, fMo160805e);
            }
            i3++;
        }
        canvas.drawPath(this.f183379u, this.f183380v);
        if (line.m160970r()) {
            m161113s(canvas, line);
        }
        this.f183379u.reset();
    }

    /* JADX INFO: renamed from: v */
    private void m161116v(Canvas canvas, Line line, PointValue pointValue, float f3, float f4, float f5) {
        if (ValueShape.SQUARE.equals(line.m160962j())) {
            canvas.drawRect(f3 - f5, f4 - f5, f3 + f5, f4 + f5, this.f183381w);
            return;
        }
        if (ValueShape.CIRCLE.equals(line.m160962j())) {
            canvas.drawCircle(f3, f4, f5, this.f183381w);
            return;
        }
        if (!ValueShape.DIAMOND.equals(line.m160962j())) {
            throw new IllegalArgumentException("Invalid point shape: " + line.m160962j());
        }
        canvas.save();
        canvas.rotate(45.0f, f3, f4);
        canvas.drawRect(f3 - f5, f4 - f5, f3 + f5, f4 + f5, this.f183381w);
        canvas.restore();
    }

    /* JADX INFO: renamed from: w */
    private void m161117w(Canvas canvas, Line line, int i3, int i4) {
        this.f183381w.setColor(line.m160960h());
        int i5 = 0;
        for (PointValue pointValue : line.m160964l()) {
            int iM161142b = ChartUtils.m161142b(this.f183315i, line.m160961i());
            float fMo160804d = this.f183309c.mo160804d(pointValue.m161005c());
            float fMo160805e = this.f183309c.mo160805e(pointValue.m161006d());
            if (this.f183309c.m160818r(fMo160804d, fMo160805e, this.f183376r)) {
                if (i4 == 0) {
                    m161116v(canvas, line, pointValue, fMo160804d, fMo160805e, iM161142b);
                    if (line.m160965m()) {
                        m161114t(canvas, line, pointValue, fMo160804d, fMo160805e, iM161142b + this.f183319m);
                    }
                } else {
                    if (1 != i4) {
                        throw new IllegalStateException("Cannot process points in mode: " + i4);
                    }
                    m161120z(canvas, line, pointValue, fMo160804d, fMo160805e, i3, i5);
                }
            }
            i5++;
        }
    }

    /* JADX INFO: renamed from: x */
    private void m161118x(Canvas canvas, Line line) {
        float f3;
        float fMo160805e;
        m161109C(line);
        int size = line.m160964l().size();
        float f4 = Float.NaN;
        float f5 = Float.NaN;
        float fMo160805e2 = Float.NaN;
        float f6 = Float.NaN;
        float fMo160805e3 = Float.NaN;
        float fMo160805e4 = Float.NaN;
        int i3 = 0;
        while (i3 < size) {
            if (Float.isNaN(f4)) {
                PointValue pointValue = (PointValue) line.m160964l().get(i3);
                float fMo160804d = this.f183309c.mo160804d(pointValue.m161005c());
                fMo160805e2 = this.f183309c.mo160805e(pointValue.m161006d());
                f4 = fMo160804d;
            }
            if (Float.isNaN(f5)) {
                if (i3 > 0) {
                    PointValue pointValue2 = (PointValue) line.m160964l().get(i3 - 1);
                    float fMo160804d2 = this.f183309c.mo160804d(pointValue2.m161005c());
                    fMo160805e3 = this.f183309c.mo160805e(pointValue2.m161006d());
                    f5 = fMo160804d2;
                } else {
                    f5 = f4;
                    fMo160805e3 = fMo160805e2;
                }
            }
            if (Float.isNaN(f6)) {
                if (i3 > 1) {
                    PointValue pointValue3 = (PointValue) line.m160964l().get(i3 - 2);
                    float fMo160804d3 = this.f183309c.mo160804d(pointValue3.m161005c());
                    fMo160805e4 = this.f183309c.mo160805e(pointValue3.m161006d());
                    f6 = fMo160804d3;
                } else {
                    f6 = f5;
                    fMo160805e4 = fMo160805e3;
                }
            }
            if (i3 < size - 1) {
                PointValue pointValue4 = (PointValue) line.m160964l().get(i3 + 1);
                float fMo160804d4 = this.f183309c.mo160804d(pointValue4.m161005c());
                fMo160805e = this.f183309c.mo160805e(pointValue4.m161006d());
                f3 = fMo160804d4;
            } else {
                f3 = f4;
                fMo160805e = fMo160805e2;
            }
            if (i3 == 0) {
                this.f183379u.moveTo(f4, fMo160805e2);
            } else {
                this.f183379u.cubicTo(((f4 - f6) * 0.16f) + f5, ((fMo160805e2 - fMo160805e4) * 0.16f) + fMo160805e3, f4 - ((f3 - f5) * 0.16f), fMo160805e2 - ((fMo160805e - fMo160805e3) * 0.16f), f4, fMo160805e2);
            }
            i3++;
            f6 = f5;
            fMo160805e4 = fMo160805e3;
            f5 = f4;
            fMo160805e3 = fMo160805e2;
            f4 = f3;
            fMo160805e2 = fMo160805e;
        }
        canvas.drawPath(this.f183379u, this.f183380v);
        if (line.m160970r()) {
            m161113s(canvas, line);
        }
        this.f183379u.reset();
    }

    /* JADX INFO: renamed from: y */
    private void m161119y(Canvas canvas, Line line) {
        m161109C(line);
        int i3 = 0;
        float f3 = 0.0f;
        for (PointValue pointValue : line.m160964l()) {
            float fMo160804d = this.f183309c.mo160804d(pointValue.m161005c());
            float fMo160805e = this.f183309c.mo160805e(pointValue.m161006d());
            if (i3 == 0) {
                this.f183379u.moveTo(fMo160804d, fMo160805e);
            } else {
                this.f183379u.lineTo(fMo160804d, f3);
                this.f183379u.lineTo(fMo160804d, fMo160805e);
            }
            i3++;
            f3 = fMo160805e;
        }
        canvas.drawPath(this.f183379u, this.f183380v);
        if (line.m160970r()) {
            m161113s(canvas, line);
        }
        this.f183379u.reset();
    }

    /* JADX INFO: renamed from: z */
    private void m161120z(Canvas canvas, Line line, PointValue pointValue, float f3, float f4, int i3, int i4) {
        if (this.f183317k.m161011b() == i3 && this.f183317k.m161012c() == i4) {
            int iM161142b = ChartUtils.m161142b(this.f183315i, line.m160961i());
            this.f183381w.setColor(line.m160956d());
            m161116v(canvas, line, pointValue, f3, f4, this.f183378t + iM161142b);
            if (line.m160965m() || line.m160966n()) {
                m161114t(canvas, line, pointValue, f3, f4, iM161142b + this.f183319m);
            }
        }
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: b */
    public boolean mo161085b(float f3, float f4) {
        this.f183317k.m161010a();
        int i3 = 0;
        for (Line line : this.f183375q.getLineChartData().m160981p()) {
            if (m161112r(line)) {
                int iM161142b = ChartUtils.m161142b(this.f183315i, line.m160961i());
                int i4 = 0;
                for (PointValue pointValue : line.m160964l()) {
                    if (m161108B(this.f183309c.mo160804d(pointValue.m161005c()), this.f183309c.mo160805e(pointValue.m161006d()), f3, f4, this.f183378t + iM161142b)) {
                        this.f183317k.m161015f(i3, i4, SelectedValue.SelectedValueType.LINE);
                    }
                    i4++;
                }
            }
            i3++;
        }
        return mo161046e();
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: f */
    public void mo161086f() {
        if (this.f183314h) {
            m161111q();
            this.f183309c.m160825y(this.f183384z);
            ChartComputator chartComputator = this.f183309c;
            chartComputator.m160823w(chartComputator.m160814n());
        }
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: i */
    public void mo161087i(Canvas canvas) {
        int i3 = 0;
        for (Line line : this.f183375q.getLineChartData().m160981p()) {
            if (m161112r(line)) {
                m161117w(canvas, line, i3, 0);
            }
            i3++;
        }
        if (mo161046e()) {
            m161107A(canvas);
        }
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: j */
    public void mo161088j(Canvas canvas) {
        Canvas canvas2;
        LineChartData lineChartData = this.f183375q.getLineChartData();
        if (this.f183382x != null) {
            canvas2 = this.f183383y;
            canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
        } else {
            canvas2 = canvas;
        }
        for (Line line : lineChartData.m160981p()) {
            if (line.m160967o()) {
                if (line.m160969q()) {
                    m161118x(canvas2, line);
                } else if (line.m160971s()) {
                    m161119y(canvas2, line);
                } else {
                    m161115u(canvas2, line);
                }
            }
        }
        Bitmap bitmap = this.f183382x;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: k */
    public void mo161089k() {
        int iM161110p = m161110p();
        this.f183309c.m160817q(iM161110p, iM161110p, iM161110p, iM161110p);
        if (this.f183309c.m160809i() <= 0 || this.f183309c.m160808h() <= 0) {
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f183309c.m160809i(), this.f183309c.m160808h(), Bitmap.Config.ARGB_8888);
        this.f183382x = bitmapCreateBitmap;
        this.f183383y.setBitmap(bitmapCreateBitmap);
    }

    @Override // lecho.lib.hellocharts.renderer.AbstractChartRenderer, lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: l */
    public void mo161049l() {
        super.mo161049l();
        int iM161110p = m161110p();
        this.f183309c.m160817q(iM161110p, iM161110p, iM161110p, iM161110p);
        this.f183377s = this.f183375q.getLineChartData().m160980o();
        mo161086f();
    }
}
