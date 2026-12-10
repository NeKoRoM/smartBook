package lecho.lib.hellocharts.computator;

import lecho.lib.hellocharts.model.Viewport;

/* JADX INFO: loaded from: classes9.dex */
public class PreviewChartComputator extends ChartComputator {
    @Override // lecho.lib.hellocharts.computator.ChartComputator
    /* JADX INFO: renamed from: d */
    public float mo160804d(float f3) {
        return this.f183117d.left + ((f3 - this.f183121h.f183303b) * (this.f183117d.width() / this.f183121h.m161040j()));
    }

    @Override // lecho.lib.hellocharts.computator.ChartComputator
    /* JADX INFO: renamed from: e */
    public float mo160805e(float f3) {
        return this.f183117d.bottom - ((f3 - this.f183121h.f183306f) * (this.f183117d.height() / this.f183121h.m161033c()));
    }

    @Override // lecho.lib.hellocharts.computator.ChartComputator
    /* JADX INFO: renamed from: g */
    public void mo160807g(float f3, float f4, float f5, float f6) {
        super.mo160807g(f3, f4, f5, f6);
        this.f183124k.mo160885a(this.f183120g);
    }

    @Override // lecho.lib.hellocharts.computator.ChartComputator
    /* JADX INFO: renamed from: o */
    public Viewport mo160815o() {
        return this.f183121h;
    }
}
