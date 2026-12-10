package lecho.lib.hellocharts.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import lecho.lib.hellocharts.formatter.ColumnChartValueFormatter;
import lecho.lib.hellocharts.formatter.SimpleColumnChartValueFormatter;

/* JADX INFO: loaded from: classes3.dex */
public class Column {

    /* JADX INFO: renamed from: a */
    private boolean f183225a = false;

    /* JADX INFO: renamed from: b */
    private boolean f183226b = false;

    /* JADX INFO: renamed from: c */
    private ColumnChartValueFormatter f183227c = new SimpleColumnChartValueFormatter();

    /* JADX INFO: renamed from: d */
    private List f183228d = new ArrayList();

    public Column(List list) {
        m160943f(list);
    }

    /* JADX INFO: renamed from: a */
    public void m160938a() {
        Iterator it = this.f183228d.iterator();
        while (it.hasNext()) {
            ((SubcolumnValue) it.next()).m161025a();
        }
    }

    /* JADX INFO: renamed from: b */
    public ColumnChartValueFormatter m160939b() {
        return this.f183227c;
    }

    /* JADX INFO: renamed from: c */
    public List m160940c() {
        return this.f183228d;
    }

    /* JADX INFO: renamed from: d */
    public boolean m160941d() {
        return this.f183225a;
    }

    /* JADX INFO: renamed from: e */
    public boolean m160942e() {
        return this.f183226b;
    }

    /* JADX INFO: renamed from: f */
    public Column m160943f(List list) {
        if (list == null) {
            this.f183228d = new ArrayList();
        } else {
            this.f183228d = list;
        }
        return this;
    }

    /* JADX INFO: renamed from: g */
    public void m160944g(float f3) {
        Iterator it = this.f183228d.iterator();
        while (it.hasNext()) {
            ((SubcolumnValue) it.next()).m161031g(f3);
        }
    }
}
