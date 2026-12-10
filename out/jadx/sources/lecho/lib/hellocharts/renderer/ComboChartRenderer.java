package lecho.lib.hellocharts.renderer;

import android.graphics.Canvas;
import java.util.Iterator;
import java.util.List;
import lecho.lib.hellocharts.model.Viewport;

/* JADX INFO: loaded from: classes4.dex */
public class ComboChartRenderer extends AbstractChartRenderer {

    /* JADX INFO: renamed from: q */
    protected List f183373q;

    /* JADX INFO: renamed from: r */
    protected Viewport f183374r;

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: b */
    public boolean mo161085b(float f3, float f4) {
        this.f183317k.m161010a();
        int size = this.f183373q.size() - 1;
        while (size >= 0) {
            ChartRenderer chartRenderer = (ChartRenderer) this.f183373q.get(size);
            if (chartRenderer.mo161085b(f3, f4)) {
                this.f183317k.m161016g(chartRenderer.mo161048h());
                break;
            }
            size--;
        }
        while (true) {
            size--;
            if (size < 0) {
                return mo161046e();
            }
            ((ChartRenderer) this.f183373q.get(size)).mo161044c();
        }
    }

    @Override // lecho.lib.hellocharts.renderer.AbstractChartRenderer, lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: c */
    public void mo161044c() {
        Iterator it = this.f183373q.iterator();
        while (it.hasNext()) {
            ((ChartRenderer) it.next()).mo161044c();
        }
        this.f183317k.m161010a();
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: f */
    public void mo161086f() {
        if (this.f183314h) {
            int i3 = 0;
            for (ChartRenderer chartRenderer : this.f183373q) {
                chartRenderer.mo161086f();
                if (i3 == 0) {
                    this.f183374r.m161037g(chartRenderer.mo161051n());
                } else {
                    this.f183374r.m161039i(chartRenderer.mo161051n());
                }
                i3++;
            }
            this.f183309c.m160825y(this.f183374r);
            this.f183309c.m160823w(this.f183374r);
        }
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: i */
    public void mo161087i(Canvas canvas) {
        Iterator it = this.f183373q.iterator();
        while (it.hasNext()) {
            ((ChartRenderer) it.next()).mo161087i(canvas);
        }
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: j */
    public void mo161088j(Canvas canvas) {
        Iterator it = this.f183373q.iterator();
        while (it.hasNext()) {
            ((ChartRenderer) it.next()).mo161088j(canvas);
        }
    }

    @Override // lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: k */
    public void mo161089k() {
        Iterator it = this.f183373q.iterator();
        while (it.hasNext()) {
            ((ChartRenderer) it.next()).mo161089k();
        }
    }

    @Override // lecho.lib.hellocharts.renderer.AbstractChartRenderer, lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: l */
    public void mo161049l() {
        super.mo161049l();
        Iterator it = this.f183373q.iterator();
        while (it.hasNext()) {
            ((ChartRenderer) it.next()).mo161049l();
        }
        mo161086f();
    }
}
