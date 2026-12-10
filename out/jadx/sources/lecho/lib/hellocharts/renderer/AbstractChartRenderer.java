package lecho.lib.hellocharts.renderer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import lecho.lib.hellocharts.computator.ChartComputator;
import lecho.lib.hellocharts.model.ChartData;
import lecho.lib.hellocharts.model.SelectedValue;
import lecho.lib.hellocharts.model.Viewport;
import lecho.lib.hellocharts.util.ChartUtils;
import lecho.lib.hellocharts.view.Chart;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractChartRenderer implements ChartRenderer {

    /* JADX INFO: renamed from: b */
    protected Chart f183308b;

    /* JADX INFO: renamed from: c */
    protected ChartComputator f183309c;

    /* JADX INFO: renamed from: i */
    protected float f183315i;

    /* JADX INFO: renamed from: j */
    protected float f183316j;

    /* JADX INFO: renamed from: m */
    protected int f183319m;

    /* JADX INFO: renamed from: n */
    protected int f183320n;

    /* JADX INFO: renamed from: o */
    protected boolean f183321o;

    /* JADX INFO: renamed from: p */
    protected boolean f183322p;

    /* JADX INFO: renamed from: a */
    public int f183307a = 4;

    /* JADX INFO: renamed from: d */
    protected Paint f183310d = new Paint();

    /* JADX INFO: renamed from: e */
    protected Paint f183311e = new Paint();

    /* JADX INFO: renamed from: f */
    protected RectF f183312f = new RectF();

    /* JADX INFO: renamed from: g */
    protected Paint.FontMetricsInt f183313g = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: h */
    protected boolean f183314h = true;

    /* JADX INFO: renamed from: k */
    protected SelectedValue f183317k = new SelectedValue();

    /* JADX INFO: renamed from: l */
    protected char[] f183318l = new char[64];

    public AbstractChartRenderer(Context context, Chart chart) {
        this.f183315i = context.getResources().getDisplayMetrics().density;
        this.f183316j = context.getResources().getDisplayMetrics().scaledDensity;
        this.f183308b = chart;
        this.f183309c = chart.getChartComputator();
        int iM161142b = ChartUtils.m161142b(this.f183315i, this.f183307a);
        this.f183320n = iM161142b;
        this.f183319m = iM161142b;
        this.f183310d.setAntiAlias(true);
        Paint paint = this.f183310d;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.f183310d.setTextAlign(Paint.Align.LEFT);
        this.f183310d.setTypeface(Typeface.defaultFromStyle(1));
        this.f183310d.setColor(-1);
        this.f183311e.setAntiAlias(true);
        this.f183311e.setStyle(style);
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: a */
    public void mo161043a() {
        this.f183309c = this.f183308b.getChartComputator();
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: c */
    public void mo161044c() {
        this.f183317k.m161010a();
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: d */
    public Viewport mo161045d() {
        return this.f183309c.m160812l();
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: e */
    public boolean mo161046e() {
        return this.f183317k.m161014e();
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: g */
    public void mo161047g(Viewport viewport) {
        if (viewport != null) {
            this.f183309c.m160825y(viewport);
        }
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: h */
    public SelectedValue mo161048h() {
        return this.f183317k;
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: l */
    public void mo161049l() {
        ChartData chartData = this.f183308b.getChartData();
        Typeface typefaceMo160888c = this.f183308b.getChartData().mo160888c();
        if (typefaceMo160888c != null) {
            this.f183310d.setTypeface(typefaceMo160888c);
        }
        this.f183310d.setColor(chartData.mo160891g());
        this.f183310d.setTextSize(ChartUtils.m161143c(this.f183316j, chartData.mo160889d()));
        this.f183310d.getFontMetricsInt(this.f183313g);
        this.f183321o = chartData.mo160890e();
        this.f183322p = chartData.mo160887b();
        this.f183311e.setColor(chartData.mo160893i());
        this.f183317k.m161010a();
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: m */
    public void mo161050m(boolean z2) {
        this.f183314h = z2;
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: n */
    public Viewport mo161051n() {
        return this.f183309c.m160814n();
    }

    /* JADX INFO: renamed from: o */
    protected void m161052o(Canvas canvas, char[] cArr, int i3, int i4, int i5) {
        float f3;
        float f4;
        if (this.f183321o) {
            if (this.f183322p) {
                this.f183311e.setColor(i5);
            }
            canvas.drawRect(this.f183312f, this.f183311e);
            RectF rectF = this.f183312f;
            float f5 = rectF.left;
            int i6 = this.f183320n;
            f3 = f5 + i6;
            f4 = rectF.bottom - i6;
        } else {
            RectF rectF2 = this.f183312f;
            f3 = rectF2.left;
            f4 = rectF2.bottom;
        }
        canvas.drawText(cArr, i3, i4, f3, f4, this.f183310d);
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    public void setCurrentViewport(Viewport viewport) {
        if (viewport != null) {
            this.f183309c.m160823w(viewport);
        }
    }
}
