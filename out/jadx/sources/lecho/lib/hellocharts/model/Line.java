package lecho.lib.hellocharts.model;

import android.graphics.PathEffect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import lecho.lib.hellocharts.formatter.LineChartValueFormatter;
import lecho.lib.hellocharts.formatter.SimpleLineChartValueFormatter;
import lecho.lib.hellocharts.util.ChartUtils;

/* JADX INFO: loaded from: classes13.dex */
public class Line {

    /* JADX INFO: renamed from: p */
    private PathEffect f183250p;

    /* JADX INFO: renamed from: a */
    private int f183235a = ChartUtils.f183414a;

    /* JADX INFO: renamed from: b */
    private int f183236b = 0;

    /* JADX INFO: renamed from: c */
    private int f183237c = ChartUtils.f183415b;

    /* JADX INFO: renamed from: d */
    private int f183238d = 64;

    /* JADX INFO: renamed from: e */
    private int f183239e = 3;

    /* JADX INFO: renamed from: f */
    private int f183240f = 6;

    /* JADX INFO: renamed from: g */
    private boolean f183241g = false;

    /* JADX INFO: renamed from: h */
    private boolean f183242h = true;

    /* JADX INFO: renamed from: i */
    private boolean f183243i = true;

    /* JADX INFO: renamed from: j */
    private boolean f183244j = false;

    /* JADX INFO: renamed from: k */
    private boolean f183245k = false;

    /* JADX INFO: renamed from: l */
    private boolean f183246l = false;

    /* JADX INFO: renamed from: m */
    private boolean f183247m = false;

    /* JADX INFO: renamed from: n */
    private boolean f183248n = false;

    /* JADX INFO: renamed from: o */
    private ValueShape f183249o = ValueShape.CIRCLE;

    /* JADX INFO: renamed from: q */
    private LineChartValueFormatter f183251q = new SimpleLineChartValueFormatter();

    /* JADX INFO: renamed from: r */
    private List f183252r = new ArrayList();

    public Line(List list) {
        m160977y(list);
    }

    /* JADX INFO: renamed from: a */
    public void m160953a() {
        Iterator it = this.f183252r.iterator();
        while (it.hasNext()) {
            ((PointValue) it.next()).m161003a();
        }
    }

    /* JADX INFO: renamed from: b */
    public int m160954b() {
        return this.f183238d;
    }

    /* JADX INFO: renamed from: c */
    public int m160955c() {
        return this.f183235a;
    }

    /* JADX INFO: renamed from: d */
    public int m160956d() {
        return this.f183237c;
    }

    /* JADX INFO: renamed from: e */
    public LineChartValueFormatter m160957e() {
        return this.f183251q;
    }

    /* JADX INFO: renamed from: f */
    public boolean m160958f() {
        return this.f183241g;
    }

    /* JADX INFO: renamed from: g */
    public PathEffect m160959g() {
        return this.f183250p;
    }

    /* JADX INFO: renamed from: h */
    public int m160960h() {
        int i3 = this.f183236b;
        return i3 == 0 ? this.f183235a : i3;
    }

    /* JADX INFO: renamed from: i */
    public int m160961i() {
        return this.f183240f;
    }

    /* JADX INFO: renamed from: j */
    public ValueShape m160962j() {
        return this.f183249o;
    }

    /* JADX INFO: renamed from: k */
    public int m160963k() {
        return this.f183239e;
    }

    /* JADX INFO: renamed from: l */
    public List m160964l() {
        return this.f183252r;
    }

    /* JADX INFO: renamed from: m */
    public boolean m160965m() {
        return this.f183244j;
    }

    /* JADX INFO: renamed from: n */
    public boolean m160966n() {
        return this.f183245k;
    }

    /* JADX INFO: renamed from: o */
    public boolean m160967o() {
        return this.f183243i;
    }

    /* JADX INFO: renamed from: p */
    public boolean m160968p() {
        return this.f183242h;
    }

    /* JADX INFO: renamed from: q */
    public boolean m160969q() {
        return this.f183246l;
    }

    /* JADX INFO: renamed from: r */
    public boolean m160970r() {
        return this.f183248n;
    }

    /* JADX INFO: renamed from: s */
    public boolean m160971s() {
        return this.f183247m;
    }

    /* JADX INFO: renamed from: t */
    public Line m160972t(int i3) {
        this.f183235a = i3;
        if (this.f183236b == 0) {
            this.f183237c = ChartUtils.m161141a(i3);
        }
        return this;
    }

    /* JADX INFO: renamed from: u */
    public Line m160973u(boolean z2) {
        this.f183246l = z2;
        if (this.f183247m) {
            m160976x(false);
        }
        return this;
    }

    /* JADX INFO: renamed from: v */
    public Line m160974v(boolean z2) {
        this.f183248n = z2;
        return this;
    }

    /* JADX INFO: renamed from: w */
    public Line m160975w(boolean z2) {
        this.f183242h = z2;
        return this;
    }

    /* JADX INFO: renamed from: x */
    public Line m160976x(boolean z2) {
        this.f183247m = z2;
        if (this.f183246l) {
            m160973u(false);
        }
        return this;
    }

    /* JADX INFO: renamed from: y */
    public void m160977y(List list) {
        if (list == null) {
            this.f183252r = new ArrayList();
        } else {
            this.f183252r = list;
        }
    }

    /* JADX INFO: renamed from: z */
    public void m160978z(float f3) {
        Iterator it = this.f183252r.iterator();
        while (it.hasNext()) {
            ((PointValue) it.next()).m161009g(f3);
        }
    }
}
