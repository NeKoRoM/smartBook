package lecho.lib.hellocharts.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ColumnChartData extends AbstractChartData {

    /* JADX INFO: renamed from: k */
    private float f183229k = 0.75f;

    /* JADX INFO: renamed from: l */
    private float f183230l = 0.0f;

    /* JADX INFO: renamed from: m */
    private List f183231m = new ArrayList();

    /* JADX INFO: renamed from: n */
    private boolean f183232n = false;

    /* JADX INFO: renamed from: n */
    public static ColumnChartData m160945n() {
        ColumnChartData columnChartData = new ColumnChartData();
        ArrayList arrayList = new ArrayList(4);
        for (int i3 = 1; i3 <= 4; i3++) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(new SubcolumnValue(i3));
            arrayList.add(new Column(arrayList2));
        }
        columnChartData.m160950s(arrayList);
        return columnChartData;
    }

    @Override // lecho.lib.hellocharts.model.ChartData
    /* JADX INFO: renamed from: f */
    public void mo160920f(float f3) {
        Iterator it = this.f183231m.iterator();
        while (it.hasNext()) {
            ((Column) it.next()).m160944g(f3);
        }
    }

    @Override // lecho.lib.hellocharts.model.ChartData
    public void finish() {
        Iterator it = this.f183231m.iterator();
        while (it.hasNext()) {
            ((Column) it.next()).m160938a();
        }
    }

    /* JADX INFO: renamed from: o */
    public float m160946o() {
        return this.f183230l;
    }

    /* JADX INFO: renamed from: p */
    public List m160947p() {
        return this.f183231m;
    }

    /* JADX INFO: renamed from: q */
    public float m160948q() {
        return this.f183229k;
    }

    /* JADX INFO: renamed from: r */
    public boolean m160949r() {
        return this.f183232n;
    }

    /* JADX INFO: renamed from: s */
    public ColumnChartData m160950s(List list) {
        if (list == null) {
            this.f183231m = new ArrayList();
        } else {
            this.f183231m = list;
        }
        return this;
    }
}
