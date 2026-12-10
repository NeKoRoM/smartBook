package lecho.lib.hellocharts.model;

import android.graphics.Typeface;
import lecho.lib.hellocharts.util.ChartUtils;

/* JADX INFO: loaded from: classes14.dex */
public abstract class AbstractChartData implements ChartData {

    /* JADX INFO: renamed from: a */
    protected Axis f183181a;

    /* JADX INFO: renamed from: b */
    protected Axis f183182b;

    /* JADX INFO: renamed from: c */
    protected Axis f183183c;

    /* JADX INFO: renamed from: d */
    protected Axis f183184d;

    /* JADX INFO: renamed from: g */
    protected Typeface f183187g;

    /* JADX INFO: renamed from: e */
    protected int f183185e = -1;

    /* JADX INFO: renamed from: f */
    protected int f183186f = 12;

    /* JADX INFO: renamed from: h */
    protected boolean f183188h = true;

    /* JADX INFO: renamed from: i */
    protected boolean f183189i = true;

    /* JADX INFO: renamed from: j */
    protected int f183190j = ChartUtils.m161141a(ChartUtils.f183415b);

    @Override // lecho.lib.hellocharts.model.ChartData
    /* JADX INFO: renamed from: a */
    public Axis mo160886a() {
        return this.f183184d;
    }

    @Override // lecho.lib.hellocharts.model.ChartData
    /* JADX INFO: renamed from: b */
    public boolean mo160887b() {
        return this.f183189i;
    }

    @Override // lecho.lib.hellocharts.model.ChartData
    /* JADX INFO: renamed from: c */
    public Typeface mo160888c() {
        return this.f183187g;
    }

    @Override // lecho.lib.hellocharts.model.ChartData
    /* JADX INFO: renamed from: d */
    public int mo160889d() {
        return this.f183186f;
    }

    @Override // lecho.lib.hellocharts.model.ChartData
    /* JADX INFO: renamed from: e */
    public boolean mo160890e() {
        return this.f183188h;
    }

    @Override // lecho.lib.hellocharts.model.ChartData
    /* JADX INFO: renamed from: g */
    public int mo160891g() {
        return this.f183185e;
    }

    @Override // lecho.lib.hellocharts.model.ChartData
    /* JADX INFO: renamed from: h */
    public Axis mo160892h() {
        return this.f183181a;
    }

    @Override // lecho.lib.hellocharts.model.ChartData
    /* JADX INFO: renamed from: i */
    public int mo160893i() {
        return this.f183190j;
    }

    @Override // lecho.lib.hellocharts.model.ChartData
    /* JADX INFO: renamed from: j */
    public Axis mo160894j() {
        return this.f183183c;
    }

    @Override // lecho.lib.hellocharts.model.ChartData
    /* JADX INFO: renamed from: k */
    public Axis mo160895k() {
        return this.f183182b;
    }

    /* JADX INFO: renamed from: l */
    public void mo160896l(Axis axis) {
        this.f183181a = axis;
    }

    /* JADX INFO: renamed from: m */
    public void mo160897m(Axis axis) {
        this.f183182b = axis;
    }
}
