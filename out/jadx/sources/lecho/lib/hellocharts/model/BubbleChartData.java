package lecho.lib.hellocharts.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import lecho.lib.hellocharts.formatter.BubbleChartValueFormatter;
import lecho.lib.hellocharts.formatter.SimpleBubbleChartValueFormatter;

/* JADX INFO: loaded from: classes5.dex */
public class BubbleChartData extends AbstractChartData {

    /* JADX INFO: renamed from: k */
    private BubbleChartValueFormatter f183206k = new SimpleBubbleChartValueFormatter();

    /* JADX INFO: renamed from: l */
    private boolean f183207l = false;

    /* JADX INFO: renamed from: m */
    private boolean f183208m = false;

    /* JADX INFO: renamed from: n */
    private int f183209n = 6;

    /* JADX INFO: renamed from: o */
    private float f183210o = 1.0f;

    /* JADX INFO: renamed from: p */
    private List f183211p = new ArrayList();

    /* JADX INFO: renamed from: n */
    public static BubbleChartData m160919n() {
        BubbleChartData bubbleChartData = new BubbleChartData();
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new BubbleValue(0.0f, 20.0f, 15000.0f));
        arrayList.add(new BubbleValue(3.0f, 22.0f, 20000.0f));
        arrayList.add(new BubbleValue(5.0f, 25.0f, 5000.0f));
        arrayList.add(new BubbleValue(7.0f, 30.0f, 30000.0f));
        arrayList.add(new BubbleValue(11.0f, 22.0f, 10.0f));
        bubbleChartData.m160927u(arrayList);
        return bubbleChartData;
    }

    @Override // lecho.lib.hellocharts.model.ChartData
    /* JADX INFO: renamed from: f */
    public void mo160920f(float f3) {
        Iterator it = this.f183211p.iterator();
        while (it.hasNext()) {
            ((BubbleValue) it.next()).m160937j(f3);
        }
    }

    @Override // lecho.lib.hellocharts.model.ChartData
    public void finish() {
        Iterator it = this.f183211p.iterator();
        while (it.hasNext()) {
            ((BubbleValue) it.next()).m160928a();
        }
    }

    /* JADX INFO: renamed from: o */
    public float m160921o() {
        return this.f183210o;
    }

    /* JADX INFO: renamed from: p */
    public BubbleChartValueFormatter m160922p() {
        return this.f183206k;
    }

    /* JADX INFO: renamed from: q */
    public int m160923q() {
        return this.f183209n;
    }

    /* JADX INFO: renamed from: r */
    public List m160924r() {
        return this.f183211p;
    }

    /* JADX INFO: renamed from: s */
    public boolean m160925s() {
        return this.f183207l;
    }

    /* JADX INFO: renamed from: t */
    public boolean m160926t() {
        return this.f183208m;
    }

    /* JADX INFO: renamed from: u */
    public BubbleChartData m160927u(List list) {
        if (list == null) {
            this.f183211p = new ArrayList();
        } else {
            this.f183211p = list;
        }
        return this;
    }
}
