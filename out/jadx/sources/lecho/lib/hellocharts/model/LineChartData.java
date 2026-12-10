package lecho.lib.hellocharts.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class LineChartData extends AbstractChartData {

    /* JADX INFO: renamed from: k */
    private List f183253k = new ArrayList();

    /* JADX INFO: renamed from: l */
    private float f183254l = 0.0f;

    public LineChartData() {
    }

    public LineChartData(List list) {
        m160983r(list);
    }

    /* JADX INFO: renamed from: n */
    public static LineChartData m160979n() {
        LineChartData lineChartData = new LineChartData();
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new PointValue(0.0f, 2.0f));
        arrayList.add(new PointValue(1.0f, 4.0f));
        arrayList.add(new PointValue(2.0f, 3.0f));
        arrayList.add(new PointValue(3.0f, 4.0f));
        Line line = new Line(arrayList);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList2.add(line);
        lineChartData.m160983r(arrayList2);
        return lineChartData;
    }

    @Override // lecho.lib.hellocharts.model.ChartData
    /* JADX INFO: renamed from: f */
    public void mo160920f(float f3) {
        Iterator it = this.f183253k.iterator();
        while (it.hasNext()) {
            ((Line) it.next()).m160978z(f3);
        }
    }

    @Override // lecho.lib.hellocharts.model.ChartData
    public void finish() {
        Iterator it = this.f183253k.iterator();
        while (it.hasNext()) {
            ((Line) it.next()).m160953a();
        }
    }

    /* JADX INFO: renamed from: o */
    public float m160980o() {
        return this.f183254l;
    }

    /* JADX INFO: renamed from: p */
    public List m160981p() {
        return this.f183253k;
    }

    /* JADX INFO: renamed from: q */
    public LineChartData m160982q(float f3) {
        this.f183254l = f3;
        return this;
    }

    /* JADX INFO: renamed from: r */
    public LineChartData m160983r(List list) {
        if (list == null) {
            this.f183253k = new ArrayList();
        } else {
            this.f183253k = list;
        }
        return this;
    }
}
