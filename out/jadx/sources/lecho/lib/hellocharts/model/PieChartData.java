package lecho.lib.hellocharts.model;

import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import lecho.lib.hellocharts.formatter.PieChartValueFormatter;
import lecho.lib.hellocharts.formatter.SimplePieChartValueFormatter;

/* JADX INFO: loaded from: classes.dex */
public class PieChartData extends AbstractChartData {

    /* JADX INFO: renamed from: v */
    private Typeface f183267v;

    /* JADX INFO: renamed from: w */
    private String f183268w;

    /* JADX INFO: renamed from: y */
    private Typeface f183270y;

    /* JADX INFO: renamed from: z */
    private String f183271z;

    /* JADX INFO: renamed from: k */
    private int f183256k = 42;

    /* JADX INFO: renamed from: l */
    private int f183257l = 16;

    /* JADX INFO: renamed from: m */
    private float f183258m = 0.6f;

    /* JADX INFO: renamed from: n */
    private int f183259n = 2;

    /* JADX INFO: renamed from: o */
    private PieChartValueFormatter f183260o = new SimplePieChartValueFormatter();

    /* JADX INFO: renamed from: p */
    private boolean f183261p = false;

    /* JADX INFO: renamed from: q */
    private boolean f183262q = false;

    /* JADX INFO: renamed from: r */
    private boolean f183263r = false;

    /* JADX INFO: renamed from: s */
    private boolean f183264s = false;

    /* JADX INFO: renamed from: t */
    private int f183265t = 0;

    /* JADX INFO: renamed from: u */
    private int f183266u = -16777216;

    /* JADX INFO: renamed from: x */
    private int f183269x = -16777216;

    /* JADX INFO: renamed from: A */
    private List f183255A = new ArrayList();

    public PieChartData() {
        mo160896l(null);
        mo160897m(null);
    }

    /* JADX INFO: renamed from: n */
    public static PieChartData m160984n() {
        PieChartData pieChartData = new PieChartData();
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new SliceValue(40.0f));
        arrayList.add(new SliceValue(20.0f));
        arrayList.add(new SliceValue(30.0f));
        arrayList.add(new SliceValue(50.0f));
        pieChartData.m160990F(arrayList);
        return pieChartData;
    }

    /* JADX INFO: renamed from: A */
    public List m160985A() {
        return this.f183255A;
    }

    /* JADX INFO: renamed from: B */
    public boolean m160986B() {
        return this.f183264s;
    }

    /* JADX INFO: renamed from: C */
    public boolean m160987C() {
        return this.f183261p;
    }

    /* JADX INFO: renamed from: D */
    public boolean m160988D() {
        return this.f183262q;
    }

    /* JADX INFO: renamed from: E */
    public boolean m160989E() {
        return this.f183263r;
    }

    /* JADX INFO: renamed from: F */
    public PieChartData m160990F(List list) {
        if (list == null) {
            this.f183255A = new ArrayList();
        } else {
            this.f183255A = list;
        }
        return this;
    }

    @Override // lecho.lib.hellocharts.model.ChartData
    /* JADX INFO: renamed from: f */
    public void mo160920f(float f3) {
        Iterator it = this.f183255A.iterator();
        while (it.hasNext()) {
            ((SliceValue) it.next()).m161024g(f3);
        }
    }

    @Override // lecho.lib.hellocharts.model.ChartData
    public void finish() {
        Iterator it = this.f183255A.iterator();
        while (it.hasNext()) {
            ((SliceValue) it.next()).m161018a();
        }
    }

    @Override // lecho.lib.hellocharts.model.AbstractChartData
    /* JADX INFO: renamed from: l */
    public void mo160896l(Axis axis) {
        super.mo160896l(null);
    }

    @Override // lecho.lib.hellocharts.model.AbstractChartData
    /* JADX INFO: renamed from: m */
    public void mo160897m(Axis axis) {
        super.mo160897m(null);
    }

    /* JADX INFO: renamed from: o */
    public int m160991o() {
        return this.f183265t;
    }

    /* JADX INFO: renamed from: p */
    public float m160992p() {
        return this.f183258m;
    }

    /* JADX INFO: renamed from: q */
    public String m160993q() {
        return this.f183268w;
    }

    /* JADX INFO: renamed from: r */
    public int m160994r() {
        return this.f183266u;
    }

    /* JADX INFO: renamed from: s */
    public int m160995s() {
        return this.f183256k;
    }

    /* JADX INFO: renamed from: t */
    public Typeface m160996t() {
        return this.f183267v;
    }

    /* JADX INFO: renamed from: u */
    public String m160997u() {
        return this.f183271z;
    }

    /* JADX INFO: renamed from: v */
    public int m160998v() {
        return this.f183269x;
    }

    /* JADX INFO: renamed from: w */
    public int m160999w() {
        return this.f183257l;
    }

    /* JADX INFO: renamed from: x */
    public Typeface m161000x() {
        return this.f183270y;
    }

    /* JADX INFO: renamed from: y */
    public PieChartValueFormatter m161001y() {
        return this.f183260o;
    }

    /* JADX INFO: renamed from: z */
    public int m161002z() {
        return this.f183259n;
    }
}
