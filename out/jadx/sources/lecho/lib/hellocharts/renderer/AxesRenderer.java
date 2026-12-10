package lecho.lib.hellocharts.renderer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextUtils;
import java.lang.reflect.Array;
import lecho.lib.hellocharts.computator.ChartComputator;
import lecho.lib.hellocharts.model.Axis;
import lecho.lib.hellocharts.model.AxisValue;
import lecho.lib.hellocharts.model.Viewport;
import lecho.lib.hellocharts.util.AxisAutoValues;
import lecho.lib.hellocharts.util.ChartUtils;
import lecho.lib.hellocharts.util.FloatUtils;
import lecho.lib.hellocharts.view.Chart;

/* JADX INFO: loaded from: classes7.dex */
public class AxesRenderer {

    /* JADX INFO: renamed from: A */
    private static final char[] f183323A = {'0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '0'};

    /* JADX INFO: renamed from: a */
    private Chart f183324a;

    /* JADX INFO: renamed from: b */
    private ChartComputator f183325b;

    /* JADX INFO: renamed from: c */
    private int f183326c;

    /* JADX INFO: renamed from: d */
    private float f183327d;

    /* JADX INFO: renamed from: e */
    private float f183328e;

    /* JADX INFO: renamed from: f */
    private Paint[] f183329f = {new Paint(), new Paint(), new Paint(), new Paint()};

    /* JADX INFO: renamed from: g */
    private Paint[] f183330g = {new Paint(), new Paint(), new Paint(), new Paint()};

    /* JADX INFO: renamed from: h */
    private Paint[] f183331h = {new Paint(), new Paint(), new Paint(), new Paint()};

    /* JADX INFO: renamed from: i */
    private float[] f183332i = new float[4];

    /* JADX INFO: renamed from: j */
    private float[] f183333j = new float[4];

    /* JADX INFO: renamed from: k */
    private float[] f183334k = new float[4];

    /* JADX INFO: renamed from: l */
    private int[] f183335l = new int[4];

    /* JADX INFO: renamed from: m */
    private int[] f183336m = new int[4];

    /* JADX INFO: renamed from: n */
    private int[] f183337n = new int[4];

    /* JADX INFO: renamed from: o */
    private int[] f183338o = new int[4];

    /* JADX INFO: renamed from: p */
    private int[] f183339p = new int[4];

    /* JADX INFO: renamed from: q */
    private int[] f183340q = new int[4];

    /* JADX INFO: renamed from: r */
    private int[] f183341r = new int[4];

    /* JADX INFO: renamed from: s */
    private Paint.FontMetricsInt[] f183342s = {new Paint.FontMetricsInt(), new Paint.FontMetricsInt(), new Paint.FontMetricsInt(), new Paint.FontMetricsInt()};

    /* JADX INFO: renamed from: t */
    private char[] f183343t = new char[64];

    /* JADX INFO: renamed from: u */
    private int[] f183344u = new int[4];

    /* JADX INFO: renamed from: v */
    private float[][] f183345v;

    /* JADX INFO: renamed from: w */
    private float[][] f183346w;

    /* JADX INFO: renamed from: x */
    private AxisValue[][] f183347x;

    /* JADX INFO: renamed from: y */
    private float[][] f183348y;

    /* JADX INFO: renamed from: z */
    private AxisAutoValues[] f183349z;

    public AxesRenderer(Context context, Chart chart) {
        Class cls = Float.TYPE;
        this.f183345v = (float[][]) Array.newInstance((Class<?>) cls, 4, 0);
        this.f183346w = (float[][]) Array.newInstance((Class<?>) cls, 4, 0);
        this.f183347x = (AxisValue[][]) Array.newInstance((Class<?>) AxisValue.class, 4, 0);
        this.f183348y = (float[][]) Array.newInstance((Class<?>) cls, 4, 0);
        this.f183349z = new AxisAutoValues[]{new AxisAutoValues(), new AxisAutoValues(), new AxisAutoValues(), new AxisAutoValues()};
        this.f183324a = chart;
        this.f183325b = chart.getChartComputator();
        this.f183327d = context.getResources().getDisplayMetrics().density;
        this.f183328e = context.getResources().getDisplayMetrics().scaledDensity;
        this.f183326c = ChartUtils.m161142b(this.f183327d, 2);
        for (int i3 = 0; i3 < 4; i3++) {
            Paint paint = this.f183329f[i3];
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            this.f183329f[i3].setAntiAlias(true);
            this.f183330g[i3].setStyle(style);
            this.f183330g[i3].setAntiAlias(true);
            this.f183331h[i3].setStyle(Paint.Style.STROKE);
            this.f183331h[i3].setAntiAlias(true);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m161053a(Rect rect, float f3, boolean z2, int i3, boolean z3) {
        if (!z2) {
            return true;
        }
        if (!z3) {
            float f4 = this.f183335l[i3] / 2;
            return f3 >= ((float) rect.left) + f4 && f3 <= ((float) rect.right) - f4;
        }
        int[] iArr = this.f183336m;
        int i4 = iArr[3];
        int i5 = this.f183326c;
        return f3 <= ((float) rect.bottom) - ((float) (i4 + i5)) && f3 >= ((float) rect.top) + ((float) (iArr[0] + i5));
    }

    /* JADX INFO: renamed from: b */
    private void m161054b(Canvas canvas, Axis axis, int i3) {
        float f3;
        boolean zM161067q = m161067q(i3);
        float f4 = 0.0f;
        if (1 == i3 || 2 == i3) {
            f3 = this.f183333j[i3];
        } else {
            f4 = (i3 == 0 || 3 == i3) ? this.f183333j[i3] : 0.0f;
            f3 = 0.0f;
        }
        for (int i4 = 0; i4 < this.f183344u[i3]; i4++) {
            int iMo160828b = axis.m160909l() ? axis.m160898a().mo160828b(this.f183343t, this.f183346w[i3][i4], this.f183349z[i3].f183413c) : axis.m160898a().mo160827a(this.f183343t, this.f183347x[i3][i4]);
            if (zM161067q) {
                f4 = this.f183345v[i3][i4];
            } else {
                f3 = this.f183345v[i3][i4];
            }
            if (axis.m160908k()) {
                canvas.save();
                canvas.translate(this.f183340q[i3], this.f183341r[i3]);
                canvas.rotate(-45.0f, f3, f4);
                char[] cArr = this.f183343t;
                canvas.drawText(cArr, cArr.length - iMo160828b, iMo160828b, f3, f4, this.f183329f[i3]);
                canvas.restore();
            } else {
                char[] cArr2 = this.f183343t;
                canvas.drawText(cArr2, cArr2.length - iMo160828b, iMo160828b, f3, f4, this.f183329f[i3]);
            }
        }
        Rect rectM160811k = this.f183325b.m160811k();
        if (TextUtils.isEmpty(axis.m160901d())) {
            return;
        }
        if (!zM161067q) {
            canvas.drawText(axis.m160901d(), rectM160811k.centerX(), this.f183332i[i3], this.f183330g[i3]);
            return;
        }
        canvas.save();
        canvas.rotate(-90.0f, rectM160811k.centerY(), rectM160811k.centerY());
        canvas.drawText(axis.m160901d(), rectM160811k.centerY(), this.f183332i[i3], this.f183330g[i3]);
        canvas.restore();
    }

    /* JADX INFO: renamed from: c */
    private void m161055c(Canvas canvas, Axis axis, int i3) {
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        Rect rectM160811k = this.f183325b.m160811k();
        boolean zM161067q = m161067q(i3);
        float f10 = 0.0f;
        if (1 == i3 || 2 == i3) {
            float f11 = this.f183334k[i3];
            float f12 = rectM160811k.bottom;
            float f13 = rectM160811k.top;
            float f14 = rectM160811k.left;
            f3 = rectM160811k.right;
            f4 = f11;
            f5 = f4;
            f6 = f12;
            f7 = f13;
            f8 = f14;
            f9 = 0.0f;
        } else if (i3 == 0 || 3 == i3) {
            float f15 = rectM160811k.left;
            float f16 = rectM160811k.right;
            float f17 = this.f183334k[i3];
            f9 = rectM160811k.top;
            f10 = rectM160811k.bottom;
            f4 = f15;
            f5 = f16;
            f6 = f17;
            f7 = f6;
            f3 = 0.0f;
            f8 = 0.0f;
        } else {
            f3 = 0.0f;
            f8 = 0.0f;
            f9 = 0.0f;
            f4 = 0.0f;
            f6 = 0.0f;
            f5 = 0.0f;
            f7 = 0.0f;
        }
        if (axis.m160907j()) {
            canvas.drawLine(f4, f6, f5, f7, this.f183329f[i3]);
        }
        if (axis.m160906i()) {
            int i4 = 0;
            while (i4 < this.f183344u[i3]) {
                if (zM161067q) {
                    f10 = this.f183345v[i3][i4];
                    f9 = f10;
                } else {
                    f3 = this.f183345v[i3][i4];
                    f8 = f3;
                }
                float[] fArr = this.f183348y[i3];
                int i5 = i4 * 4;
                fArr[i5] = f8;
                fArr[i5 + 1] = f9;
                fArr[i5 + 2] = f3;
                fArr[i5 + 3] = f10;
                i4++;
            }
            canvas.drawLines(this.f183348y[i3], 0, i4 * 4, this.f183331h[i3]);
        }
    }

    /* JADX INFO: renamed from: f */
    private int m161056f(Axis axis, int i3) {
        if (TextUtils.isEmpty(axis.m160901d())) {
            return 0;
        }
        return this.f183336m[i3] + this.f183337n[i3] + this.f183326c;
    }

    /* JADX INFO: renamed from: g */
    private void m161057g(Axis axis, int i3) {
        if (axis == null) {
            return;
        }
        m161058h(axis, i3);
        m161061k(axis, i3);
        m161062l(axis, i3);
    }

    /* JADX INFO: renamed from: h */
    private void m161058h(Axis axis, int i3) {
        m161063m(axis, i3);
        m161064n(axis, i3);
        if (!axis.m160908k()) {
            m161059i(i3);
        } else {
            m161060j(i3);
            m161066p(axis, i3);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m161059i(int i3) {
        if (1 == i3 || 2 == i3) {
            this.f183338o[i3] = this.f183335l[i3];
            this.f183339p[i3] = this.f183336m[i3];
        } else if (i3 == 0 || 3 == i3) {
            this.f183338o[i3] = this.f183336m[i3] + this.f183337n[i3];
            this.f183339p[i3] = this.f183335l[i3];
        }
    }

    /* JADX INFO: renamed from: j */
    private void m161060j(int i3) {
        int iSqrt = ((int) Math.sqrt(Math.pow(this.f183336m[i3], 2.0d) / 2.0d)) + ((int) Math.sqrt(Math.pow(this.f183335l[i3], 2.0d) / 2.0d));
        this.f183338o[i3] = iSqrt;
        this.f183339p[i3] = Math.round(iSqrt * 0.75f);
    }

    /* JADX INFO: renamed from: k */
    private void m161061k(Axis axis, int i3) {
        m161065o(((axis.m160910m() || (!axis.m160909l() && axis.m160905h().isEmpty())) ? 0 : this.f183326c + this.f183338o[i3]) + m161056f(axis, i3), i3);
    }

    /* JADX INFO: renamed from: l */
    private void m161062l(Axis axis, int i3) {
        if (1 == i3) {
            if (axis.m160910m()) {
                this.f183333j[i3] = this.f183325b.m160810j().left + this.f183326c;
                this.f183332i[i3] = (this.f183325b.m160811k().left - this.f183326c) - this.f183337n[i3];
            } else {
                float[] fArr = this.f183333j;
                int i4 = this.f183325b.m160811k().left;
                int i5 = this.f183326c;
                fArr[i3] = i4 - i5;
                this.f183332i[i3] = ((this.f183333j[i3] - i5) - this.f183337n[i3]) - this.f183338o[i3];
            }
            this.f183334k[i3] = this.f183325b.m160810j().left;
            return;
        }
        if (2 == i3) {
            if (axis.m160910m()) {
                this.f183333j[i3] = this.f183325b.m160810j().right - this.f183326c;
                this.f183332i[i3] = this.f183325b.m160811k().right + this.f183326c + this.f183336m[i3];
            } else {
                float[] fArr2 = this.f183333j;
                int i6 = this.f183325b.m160811k().right;
                int i7 = this.f183326c;
                fArr2[i3] = i6 + i7;
                this.f183332i[i3] = this.f183333j[i3] + i7 + this.f183336m[i3] + this.f183338o[i3];
            }
            this.f183334k[i3] = this.f183325b.m160810j().right;
            return;
        }
        if (3 == i3) {
            if (axis.m160910m()) {
                this.f183333j[i3] = (this.f183325b.m160810j().bottom - this.f183326c) - this.f183337n[i3];
                this.f183332i[i3] = this.f183325b.m160811k().bottom + this.f183326c + this.f183336m[i3];
            } else {
                float[] fArr3 = this.f183333j;
                int i8 = this.f183325b.m160811k().bottom;
                int i9 = this.f183326c;
                fArr3[i3] = i8 + i9 + this.f183336m[i3];
                this.f183332i[i3] = this.f183333j[i3] + i9 + this.f183338o[i3];
            }
            this.f183334k[i3] = this.f183325b.m160810j().bottom;
            return;
        }
        if (i3 != 0) {
            throw new IllegalArgumentException("Invalid axis position: " + i3);
        }
        if (axis.m160910m()) {
            this.f183333j[i3] = this.f183325b.m160810j().top + this.f183326c + this.f183336m[i3];
            this.f183332i[i3] = (this.f183325b.m160811k().top - this.f183326c) - this.f183337n[i3];
        } else {
            float[] fArr4 = this.f183333j;
            int i10 = this.f183325b.m160811k().top;
            int i11 = this.f183326c;
            fArr4[i3] = (i10 - i11) - this.f183337n[i3];
            this.f183332i[i3] = (this.f183333j[i3] - i11) - this.f183338o[i3];
        }
        this.f183334k[i3] = this.f183325b.m160810j().top;
    }

    /* JADX INFO: renamed from: m */
    private void m161063m(Axis axis, int i3) {
        Typeface typefaceM160904g = axis.m160904g();
        if (typefaceM160904g != null) {
            this.f183329f[i3].setTypeface(typefaceM160904g);
            this.f183330g[i3].setTypeface(typefaceM160904g);
        }
        this.f183329f[i3].setColor(axis.m160902e());
        this.f183329f[i3].setTextSize(ChartUtils.m161143c(this.f183328e, axis.m160903f()));
        this.f183329f[i3].getFontMetricsInt(this.f183342s[i3]);
        this.f183330g[i3].setColor(axis.m160902e());
        this.f183330g[i3].setTextSize(ChartUtils.m161143c(this.f183328e, axis.m160903f()));
        this.f183331h[i3].setColor(axis.m160899b());
        this.f183336m[i3] = Math.abs(this.f183342s[i3].ascent);
        this.f183337n[i3] = Math.abs(this.f183342s[i3].descent);
        this.f183335l[i3] = (int) this.f183329f[i3].measureText(f183323A, 0, axis.m160900c());
    }

    /* JADX INFO: renamed from: n */
    private void m161064n(Axis axis, int i3) {
        Paint paint = this.f183330g[i3];
        Paint.Align align = Paint.Align.CENTER;
        paint.setTextAlign(align);
        if (i3 == 0 || 3 == i3) {
            this.f183329f[i3].setTextAlign(align);
            return;
        }
        if (1 == i3) {
            if (axis.m160910m()) {
                this.f183329f[i3].setTextAlign(Paint.Align.LEFT);
                return;
            } else {
                this.f183329f[i3].setTextAlign(Paint.Align.RIGHT);
                return;
            }
        }
        if (2 == i3) {
            if (axis.m160910m()) {
                this.f183329f[i3].setTextAlign(Paint.Align.RIGHT);
            } else {
                this.f183329f[i3].setTextAlign(Paint.Align.LEFT);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    private void m161065o(int i3, int i4) {
        if (1 == i4) {
            this.f183324a.getChartComputator().m160816p(i3, 0, 0, 0);
            return;
        }
        if (2 == i4) {
            this.f183324a.getChartComputator().m160816p(0, 0, i3, 0);
        } else if (i4 == 0) {
            this.f183324a.getChartComputator().m160816p(0, i3, 0, 0);
        } else if (3 == i4) {
            this.f183324a.getChartComputator().m160816p(0, 0, 0, i3);
        }
    }

    /* JADX INFO: renamed from: p */
    private void m161066p(Axis axis, int i3) {
        int i4;
        int i5;
        int i6;
        int iSqrt = (int) Math.sqrt(Math.pow(this.f183335l[i3], 2.0d) / 2.0d);
        int iSqrt2 = (int) Math.sqrt(Math.pow(this.f183336m[i3], 2.0d) / 2.0d);
        int i7 = 0;
        if (!axis.m160910m()) {
            if (1 == i3) {
                i6 = (-iSqrt) / 2;
            } else if (2 != i3) {
                if (i3 == 0) {
                    i6 = (-iSqrt) / 2;
                } else if (3 == i3) {
                    i4 = iSqrt2 + (iSqrt / 2);
                    i5 = this.f183336m[i3];
                    i7 = i4 - i5;
                }
                iSqrt2 = 0;
            }
            i7 = i6;
            iSqrt2 = 0;
        } else if (1 != i3) {
            if (2 == i3) {
                i6 = (-iSqrt) / 2;
            } else {
                if (i3 == 0) {
                    i4 = iSqrt2 + (iSqrt / 2);
                    i5 = this.f183336m[i3];
                    i7 = i4 - i5;
                } else if (3 == i3) {
                    i6 = (-iSqrt) / 2;
                }
                iSqrt2 = 0;
            }
            i7 = i6;
            iSqrt2 = 0;
        }
        this.f183340q[i3] = iSqrt2;
        this.f183341r[i3] = i7;
    }

    /* JADX INFO: renamed from: q */
    private boolean m161067q(int i3) {
        if (1 == i3 || 2 == i3) {
            return true;
        }
        if (i3 == 0 || 3 == i3) {
            return false;
        }
        throw new IllegalArgumentException("Invalid axis position " + i3);
    }

    /* JADX INFO: renamed from: s */
    private void m161068s() {
        m161057g(this.f183324a.getChartData().mo160894j(), 0);
        m161057g(this.f183324a.getChartData().mo160892h(), 3);
        m161057g(this.f183324a.getChartData().mo160895k(), 1);
        m161057g(this.f183324a.getChartData().mo160886a(), 2);
    }

    /* JADX INFO: renamed from: u */
    private void m161069u(Axis axis, int i3) {
        float f3;
        float f4;
        int iWidth;
        Viewport viewportMo160815o = this.f183325b.mo160815o();
        Rect rectM160810j = this.f183325b.m160810j();
        boolean zM161067q = m161067q(i3);
        if (zM161067q) {
            f3 = viewportMo160815o.f183306f;
            f4 = viewportMo160815o.f183304c;
            iWidth = rectM160810j.height();
        } else {
            f3 = viewportMo160815o.f183303b;
            f4 = viewportMo160815o.f183305d;
            iWidth = rectM160810j.width();
        }
        FloatUtils.m161144a(f3, f4, (Math.abs(iWidth) / this.f183339p[i3]) / 2, this.f183349z[i3]);
        if (axis.m160906i()) {
            float[][] fArr = this.f183348y;
            int length = fArr[i3].length;
            int i4 = this.f183349z[i3].f183412b;
            if (length < i4 * 4) {
                fArr[i3] = new float[i4 * 4];
            }
        }
        float[][] fArr2 = this.f183345v;
        int length2 = fArr2[i3].length;
        AxisAutoValues[] axisAutoValuesArr = this.f183349z;
        int i5 = axisAutoValuesArr[i3].f183412b;
        if (length2 < i5) {
            fArr2[i3] = new float[i5];
        }
        float[][] fArr3 = this.f183346w;
        int length3 = fArr3[i3].length;
        int i6 = axisAutoValuesArr[i3].f183412b;
        if (length3 < i6) {
            fArr3[i3] = new float[i6];
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            AxisAutoValues axisAutoValues = this.f183349z[i3];
            if (i7 >= axisAutoValues.f183412b) {
                this.f183344u[i3] = i8;
                return;
            }
            float fMo160805e = zM161067q ? this.f183325b.mo160805e(axisAutoValues.f183411a[i7]) : this.f183325b.mo160804d(axisAutoValues.f183411a[i7]);
            if (m161053a(rectM160810j, fMo160805e, axis.m160910m(), i3, zM161067q)) {
                this.f183345v[i3][i8] = fMo160805e;
                this.f183346w[i3][i8] = this.f183349z[i3].f183411a[i7];
                i8++;
            }
            i7++;
        }
    }

    /* JADX INFO: renamed from: v */
    private void m161070v(Axis axis, int i3) {
        if (axis.m160909l()) {
            m161069u(axis, i3);
        } else {
            m161071w(axis, i3);
        }
    }

    /* JADX INFO: renamed from: w */
    private void m161071w(Axis axis, int i3) {
        float fWidth;
        float f3;
        float f4;
        Viewport viewportM160814n = this.f183325b.m160814n();
        Viewport viewportMo160815o = this.f183325b.mo160815o();
        Rect rectM160810j = this.f183325b.m160810j();
        boolean zM161067q = m161067q(i3);
        if (zM161067q) {
            fWidth = (viewportM160814n.m161033c() <= 0.0f || viewportMo160815o.m161033c() <= 0.0f) ? 1.0f : rectM160810j.height() * (viewportM160814n.m161033c() / viewportMo160815o.m161033c());
            f3 = viewportMo160815o.f183306f;
            f4 = viewportMo160815o.f183304c;
        } else {
            fWidth = (viewportM160814n.m161040j() <= 0.0f || viewportMo160815o.m161040j() <= 0.0f) ? 1.0f : rectM160810j.width() * (viewportM160814n.m161040j() / viewportMo160815o.m161040j());
            f3 = viewportMo160815o.f183303b;
            f4 = viewportMo160815o.f183305d;
        }
        float f5 = f3;
        float f6 = f4;
        int iMax = (int) Math.max(1.0d, Math.ceil((((double) (axis.m160905h().size() * this.f183339p[i3])) * 1.5d) / ((double) (fWidth != 0.0f ? fWidth : 1.0f))));
        if (axis.m160906i() && this.f183348y[i3].length < axis.m160905h().size() * 4) {
            this.f183348y[i3] = new float[axis.m160905h().size() * 4];
        }
        if (this.f183345v[i3].length < axis.m160905h().size()) {
            this.f183345v[i3] = new float[axis.m160905h().size()];
        }
        if (this.f183347x[i3].length < axis.m160905h().size()) {
            this.f183347x[i3] = new AxisValue[axis.m160905h().size()];
        }
        int i4 = 0;
        int i5 = 0;
        for (AxisValue axisValue : axis.m160905h()) {
            float fM160916b = axisValue.m160916b();
            if (fM160916b >= f5 && fM160916b <= f6) {
                if (i5 % iMax == 0) {
                    float fMo160805e = zM161067q ? this.f183325b.mo160805e(fM160916b) : this.f183325b.mo160804d(fM160916b);
                    if (m161053a(rectM160810j, fMo160805e, axis.m160910m(), i3, zM161067q)) {
                        this.f183345v[i3][i4] = fMo160805e;
                        this.f183347x[i3][i4] = axisValue;
                        i4++;
                    }
                }
                i5++;
            }
        }
        this.f183344u[i3] = i4;
    }

    /* JADX INFO: renamed from: d */
    public void m161072d(Canvas canvas) {
        Axis axisMo160895k = this.f183324a.getChartData().mo160895k();
        if (axisMo160895k != null) {
            m161070v(axisMo160895k, 1);
            m161055c(canvas, axisMo160895k, 1);
        }
        Axis axisMo160886a = this.f183324a.getChartData().mo160886a();
        if (axisMo160886a != null) {
            m161070v(axisMo160886a, 2);
            m161055c(canvas, axisMo160886a, 2);
        }
        Axis axisMo160892h = this.f183324a.getChartData().mo160892h();
        if (axisMo160892h != null) {
            m161070v(axisMo160892h, 3);
            m161055c(canvas, axisMo160892h, 3);
        }
        Axis axisMo160894j = this.f183324a.getChartData().mo160894j();
        if (axisMo160894j != null) {
            m161070v(axisMo160894j, 0);
            m161055c(canvas, axisMo160894j, 0);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m161073e(Canvas canvas) {
        Axis axisMo160895k = this.f183324a.getChartData().mo160895k();
        if (axisMo160895k != null) {
            m161054b(canvas, axisMo160895k, 1);
        }
        Axis axisMo160886a = this.f183324a.getChartData().mo160886a();
        if (axisMo160886a != null) {
            m161054b(canvas, axisMo160886a, 2);
        }
        Axis axisMo160892h = this.f183324a.getChartData().mo160892h();
        if (axisMo160892h != null) {
            m161054b(canvas, axisMo160892h, 3);
        }
        Axis axisMo160894j = this.f183324a.getChartData().mo160894j();
        if (axisMo160894j != null) {
            m161054b(canvas, axisMo160894j, 0);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m161074r() {
        m161068s();
    }

    /* JADX INFO: renamed from: t */
    public void m161075t() {
        m161068s();
    }

    /* JADX INFO: renamed from: x */
    public void m161076x() {
        this.f183325b = this.f183324a.getChartComputator();
    }
}
