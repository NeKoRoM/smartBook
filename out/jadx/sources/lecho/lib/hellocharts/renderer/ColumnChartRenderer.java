package lecho.lib.hellocharts.renderer;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.Iterator;
import lecho.lib.hellocharts.computator.ChartComputator;
import lecho.lib.hellocharts.model.Column;
import lecho.lib.hellocharts.model.ColumnChartData;
import lecho.lib.hellocharts.model.SelectedValue;
import lecho.lib.hellocharts.model.SubcolumnValue;
import lecho.lib.hellocharts.model.Viewport;
import lecho.lib.hellocharts.provider.ColumnChartDataProvider;

/* JADX INFO: loaded from: classes3.dex */
public class ColumnChartRenderer extends AbstractChartRenderer {

    /* JADX INFO: renamed from: q */
    private ColumnChartDataProvider f183364q;

    /* JADX INFO: renamed from: r */
    private int f183365r;

    /* JADX INFO: renamed from: s */
    private int f183366s;

    /* JADX INFO: renamed from: t */
    private Paint f183367t;

    /* JADX INFO: renamed from: u */
    private RectF f183368u;

    /* JADX INFO: renamed from: v */
    private PointF f183369v;

    /* JADX INFO: renamed from: w */
    private float f183370w;

    /* JADX INFO: renamed from: x */
    private float f183371x;

    /* JADX INFO: renamed from: y */
    private Viewport f183372y;

    /* JADX INFO: renamed from: A */
    private void m161090A(Canvas canvas, Column column, SubcolumnValue subcolumnValue, boolean z2) {
        canvas.drawRect(this.f183368u, this.f183367t);
        if (column.m160941d()) {
            m161106z(canvas, column, subcolumnValue, z2, this.f183319m);
        }
    }

    /* JADX INFO: renamed from: B */
    private void m161091B(Canvas canvas) {
        ColumnChartData columnChartData = this.f183364q.getColumnChartData();
        m161094E(canvas, (Column) columnChartData.m160947p().get(this.f183317k.m161011b()), m161096p(), this.f183317k.m161011b(), 2);
    }

    /* JADX INFO: renamed from: C */
    private void m161092C(Canvas canvas) {
        ColumnChartData columnChartData = this.f183364q.getColumnChartData();
        m161095F(canvas, (Column) columnChartData.m160947p().get(this.f183317k.m161011b()), m161096p(), this.f183317k.m161011b(), 2);
    }

    /* JADX INFO: renamed from: D */
    private void m161093D(Canvas canvas, Column column, SubcolumnValue subcolumnValue, int i3, boolean z2) {
        if (this.f183317k.m161012c() == i3) {
            this.f183367t.setColor(subcolumnValue.m161027c());
            RectF rectF = this.f183368u;
            float f3 = rectF.left;
            int i4 = this.f183365r;
            canvas.drawRect(f3 - i4, rectF.top, rectF.right + i4, rectF.bottom, this.f183367t);
            if (column.m160941d() || column.m160942e()) {
                m161106z(canvas, column, subcolumnValue, z2, this.f183319m);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    private void m161094E(Canvas canvas, Column column, float f3, int i3, int i4) {
        float fM161029e;
        float fM161029e2;
        float fMo160804d = this.f183309c.mo160804d(i3);
        float f4 = f3 / 2.0f;
        float f5 = this.f183371x;
        float f6 = f5;
        int i5 = 0;
        for (SubcolumnValue subcolumnValue : column.m160940c()) {
            this.f183367t.setColor(subcolumnValue.m161026b());
            if (subcolumnValue.m161029e() >= this.f183371x) {
                fM161029e2 = f5;
                f5 = f6;
                fM161029e = subcolumnValue.m161029e() + f6;
            } else {
                fM161029e = f6;
                fM161029e2 = subcolumnValue.m161029e() + f5;
            }
            m161100t(subcolumnValue, fMo160804d - f4, fMo160804d + f4, this.f183309c.mo160805e(f5), this.f183309c.mo160805e(f5 + subcolumnValue.m161029e()));
            if (i4 == 0) {
                m161090A(canvas, column, subcolumnValue, true);
            } else if (i4 == 1) {
                m161101u(i3, i5);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("Cannot process column in mode: " + i4);
                }
                m161093D(canvas, column, subcolumnValue, i5, true);
            }
            i5++;
            f5 = fM161029e2;
            f6 = fM161029e;
        }
    }

    /* JADX INFO: renamed from: F */
    private void m161095F(Canvas canvas, Column column, float f3, int i3, int i4) {
        int i5;
        float size = (f3 - (this.f183366s * (column.m160940c().size() - 1))) / column.m160940c().size();
        float f4 = size < 1.0f ? 1.0f : size;
        float fMo160804d = this.f183309c.mo160804d(i3);
        float f5 = f3 / 2.0f;
        float fMo160805e = this.f183309c.mo160805e(this.f183371x);
        float f6 = fMo160804d - f5;
        int i6 = 0;
        for (SubcolumnValue subcolumnValue : column.m160940c()) {
            this.f183367t.setColor(subcolumnValue.m161026b());
            if (f6 > fMo160804d + f5) {
                return;
            }
            int i7 = i6;
            m161100t(subcolumnValue, f6, f6 + f4, fMo160805e, this.f183309c.mo160805e(subcolumnValue.m161029e()));
            if (i4 == 0) {
                i5 = i7;
                m161090A(canvas, column, subcolumnValue, false);
            } else if (i4 == 1) {
                i5 = i7;
                m161101u(i3, i5);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("Cannot process column in mode: " + i4);
                }
                m161093D(canvas, column, subcolumnValue, i7, false);
                i5 = i7;
            }
            f6 += this.f183366s + f4;
            i6 = i5 + 1;
        }
    }

    /* JADX INFO: renamed from: p */
    private float m161096p() {
        float fWidth = (this.f183370w * this.f183309c.m160810j().width()) / this.f183309c.mo160815o().m161040j();
        if (fWidth < 2.0f) {
            return 2.0f;
        }
        return fWidth;
    }

    /* JADX INFO: renamed from: q */
    private void m161097q() {
        ColumnChartData columnChartData = this.f183364q.getColumnChartData();
        this.f183372y.m161036f(-0.5f, this.f183371x, columnChartData.m160947p().size() - 0.5f, this.f183371x);
        if (columnChartData.m160949r()) {
            m161098r(columnChartData);
        } else {
            m161099s(columnChartData);
        }
    }

    /* JADX INFO: renamed from: r */
    private void m161098r(ColumnChartData columnChartData) {
        for (Column column : columnChartData.m160947p()) {
            float fM161029e = this.f183371x;
            float fM161029e2 = fM161029e;
            for (SubcolumnValue subcolumnValue : column.m160940c()) {
                if (subcolumnValue.m161029e() >= this.f183371x) {
                    fM161029e += subcolumnValue.m161029e();
                } else {
                    fM161029e2 += subcolumnValue.m161029e();
                }
            }
            Viewport viewport = this.f183372y;
            if (fM161029e > viewport.f183304c) {
                viewport.f183304c = fM161029e;
            }
            if (fM161029e2 < viewport.f183306f) {
                viewport.f183306f = fM161029e2;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    private void m161099s(ColumnChartData columnChartData) {
        Iterator it = columnChartData.m160947p().iterator();
        while (it.hasNext()) {
            for (SubcolumnValue subcolumnValue : ((Column) it.next()).m160940c()) {
                if (subcolumnValue.m161029e() >= this.f183371x) {
                    float fM161029e = subcolumnValue.m161029e();
                    Viewport viewport = this.f183372y;
                    if (fM161029e > viewport.f183304c) {
                        viewport.f183304c = subcolumnValue.m161029e();
                    }
                }
                if (subcolumnValue.m161029e() < this.f183371x) {
                    float fM161029e2 = subcolumnValue.m161029e();
                    Viewport viewport2 = this.f183372y;
                    if (fM161029e2 < viewport2.f183306f) {
                        viewport2.f183306f = subcolumnValue.m161029e();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private void m161100t(SubcolumnValue subcolumnValue, float f3, float f4, float f5, float f6) {
        RectF rectF = this.f183368u;
        rectF.left = f3;
        rectF.right = f4;
        if (subcolumnValue.m161029e() >= this.f183371x) {
            RectF rectF2 = this.f183368u;
            rectF2.top = f6;
            rectF2.bottom = f5 - this.f183366s;
        } else {
            RectF rectF3 = this.f183368u;
            rectF3.bottom = f6;
            rectF3.top = f5 + this.f183366s;
        }
    }

    /* JADX INFO: renamed from: u */
    private void m161101u(int i3, int i4) {
        RectF rectF = this.f183368u;
        PointF pointF = this.f183369v;
        if (rectF.contains(pointF.x, pointF.y)) {
            this.f183317k.m161015f(i3, i4, SelectedValue.SelectedValueType.COLUMN);
        }
    }

    /* JADX INFO: renamed from: v */
    private void m161102v(float f3, float f4) {
        PointF pointF = this.f183369v;
        pointF.x = f3;
        pointF.y = f4;
        ColumnChartData columnChartData = this.f183364q.getColumnChartData();
        float fM161096p = m161096p();
        Iterator it = columnChartData.m160947p().iterator();
        int i3 = 0;
        while (it.hasNext()) {
            m161094E(null, (Column) it.next(), fM161096p, i3, 1);
            i3++;
        }
    }

    /* JADX INFO: renamed from: w */
    private void m161103w(float f3, float f4) {
        PointF pointF = this.f183369v;
        pointF.x = f3;
        pointF.y = f4;
        ColumnChartData columnChartData = this.f183364q.getColumnChartData();
        float fM161096p = m161096p();
        Iterator it = columnChartData.m160947p().iterator();
        int i3 = 0;
        while (it.hasNext()) {
            m161095F(null, (Column) it.next(), fM161096p, i3, 1);
            i3++;
        }
    }

    /* JADX INFO: renamed from: x */
    private void m161104x(Canvas canvas) {
        ColumnChartData columnChartData = this.f183364q.getColumnChartData();
        float fM161096p = m161096p();
        Iterator it = columnChartData.m160947p().iterator();
        int i3 = 0;
        while (it.hasNext()) {
            m161094E(canvas, (Column) it.next(), fM161096p, i3, 0);
            i3++;
        }
    }

    /* JADX INFO: renamed from: y */
    private void m161105y(Canvas canvas) {
        ColumnChartData columnChartData = this.f183364q.getColumnChartData();
        float fM161096p = m161096p();
        Iterator it = columnChartData.m160947p().iterator();
        int i3 = 0;
        while (it.hasNext()) {
            m161095F(canvas, (Column) it.next(), fM161096p, i3, 0);
            i3++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0074  */
    /* JADX WARN: Code duplicated, block: B:17:0x007e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0098  */
    /* JADX WARN: Code duplicated, block: B:20:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:21:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:23:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:24:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: z */
    private void m161106z(Canvas canvas, Column column, SubcolumnValue subcolumnValue, boolean z2, float f3) {
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        int iMo160830a = column.m160939b().mo160830a(this.f183318l, subcolumnValue);
        if (iMo160830a == 0) {
            return;
        }
        Paint paint = this.f183310d;
        char[] cArr = this.f183318l;
        float fMeasureText = paint.measureText(cArr, cArr.length - iMo160830a, iMo160830a);
        int iAbs = Math.abs(this.f183313g.ascent);
        float f10 = fMeasureText / 2.0f;
        float fCenterX = (this.f183368u.centerX() - f10) - this.f183320n;
        float fCenterX2 = this.f183368u.centerX() + f10 + this.f183320n;
        if (z2) {
            float f11 = iAbs;
            if (f11 < this.f183368u.height() - (this.f183320n * 2)) {
                if (subcolumnValue.m161029e() >= this.f183371x) {
                    f6 = this.f183368u.top;
                    f5 = f11 + f6 + (this.f183320n * 2);
                } else {
                    f9 = this.f183368u.bottom;
                    f8 = (f9 - f11) - (this.f183320n * 2);
                    float f12 = f9;
                    f6 = f8;
                    f5 = f12;
                }
            } else {
                if (!z2) {
                    return;
                }
                if (subcolumnValue.m161029e() >= this.f183371x) {
                    f7 = iAbs;
                    f8 = ((this.f183368u.top - f3) - f7) - (this.f183320n * 2);
                    if (f8 < this.f183309c.m160810j().top) {
                        float f13 = this.f183368u.top;
                        float f14 = f13 + f3;
                        f5 = f13 + f3 + f7 + (this.f183320n * 2);
                        f6 = f14;
                    } else {
                        f9 = this.f183368u.top - f3;
                        float f15 = f9;
                        f6 = f8;
                        f5 = f15;
                    }
                } else {
                    f4 = iAbs;
                    f5 = this.f183368u.bottom + f3 + f4 + (this.f183320n * 2);
                    if (f5 > this.f183309c.m160810j().bottom) {
                        float f16 = this.f183368u.bottom;
                        f6 = ((f16 - f3) - f4) - (this.f183320n * 2);
                        f5 = f16 - f3;
                    } else {
                        f6 = this.f183368u.bottom + f3;
                    }
                }
            }
        } else {
            if (!z2) {
                return;
            }
            if (subcolumnValue.m161029e() >= this.f183371x) {
                f7 = iAbs;
                f8 = ((this.f183368u.top - f3) - f7) - (this.f183320n * 2);
                if (f8 < this.f183309c.m160810j().top) {
                    float f17 = this.f183368u.top;
                    float f18 = f17 + f3;
                    f5 = f17 + f3 + f7 + (this.f183320n * 2);
                    f6 = f18;
                } else {
                    f9 = this.f183368u.top - f3;
                    float f19 = f9;
                    f6 = f8;
                    f5 = f19;
                }
            } else {
                f4 = iAbs;
                f5 = this.f183368u.bottom + f3 + f4 + (this.f183320n * 2);
                if (f5 > this.f183309c.m160810j().bottom) {
                    float f110 = this.f183368u.bottom;
                    f6 = ((f110 - f3) - f4) - (this.f183320n * 2);
                    f5 = f110 - f3;
                } else {
                    f6 = this.f183368u.bottom + f3;
                }
            }
        }
        this.f183312f.set(fCenterX, f6, fCenterX2, f5);
        char[] cArr2 = this.f183318l;
        m161052o(canvas, cArr2, cArr2.length - iMo160830a, iMo160830a, subcolumnValue.m161027c());
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: b */
    public boolean mo161085b(float f3, float f4) {
        this.f183317k.m161010a();
        if (this.f183364q.getColumnChartData().m160949r()) {
            m161102v(f3, f4);
        } else {
            m161103w(f3, f4);
        }
        return mo161046e();
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: f */
    public void mo161086f() {
        if (this.f183314h) {
            m161097q();
            this.f183309c.m160825y(this.f183372y);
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
        if (this.f183364q.getColumnChartData().m160949r()) {
            m161104x(canvas);
            if (mo161046e()) {
                m161091B(canvas);
                return;
            }
            return;
        }
        m161105y(canvas);
        if (mo161046e()) {
            m161092C(canvas);
        }
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: k */
    public void mo161089k() {
    }

    @Override // lecho.lib.hellocharts.renderer.AbstractChartRenderer, lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: l */
    public void mo161049l() {
        super.mo161049l();
        ColumnChartData columnChartData = this.f183364q.getColumnChartData();
        this.f183370w = columnChartData.m160948q();
        this.f183371x = columnChartData.m160946o();
        mo161086f();
    }
}
