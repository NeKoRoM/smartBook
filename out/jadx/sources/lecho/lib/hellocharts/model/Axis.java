package lecho.lib.hellocharts.model;

import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.List;
import lecho.lib.hellocharts.formatter.AxisValueFormatter;
import lecho.lib.hellocharts.formatter.SimpleAxisValueFormatter;
import lecho.lib.hellocharts.util.ChartUtils;

/* JADX INFO: loaded from: classes7.dex */
public class Axis {

    /* JADX INFO: renamed from: d */
    private String f183194d;

    /* JADX INFO: renamed from: j */
    private Typeface f183200j;

    /* JADX INFO: renamed from: a */
    private int f183191a = 12;

    /* JADX INFO: renamed from: b */
    private int f183192b = 3;

    /* JADX INFO: renamed from: c */
    private List f183193c = new ArrayList();

    /* JADX INFO: renamed from: e */
    private boolean f183195e = true;

    /* JADX INFO: renamed from: f */
    private boolean f183196f = false;

    /* JADX INFO: renamed from: g */
    private boolean f183197g = false;

    /* JADX INFO: renamed from: h */
    private int f183198h = -3355444;

    /* JADX INFO: renamed from: i */
    private int f183199i = ChartUtils.f183415b;

    /* JADX INFO: renamed from: k */
    private AxisValueFormatter f183201k = new SimpleAxisValueFormatter();

    /* JADX INFO: renamed from: l */
    private boolean f183202l = true;

    /* JADX INFO: renamed from: m */
    private boolean f183203m = false;

    /* JADX INFO: renamed from: a */
    public AxisValueFormatter m160898a() {
        return this.f183201k;
    }

    /* JADX INFO: renamed from: b */
    public int m160899b() {
        return this.f183199i;
    }

    /* JADX INFO: renamed from: c */
    public int m160900c() {
        return this.f183192b;
    }

    /* JADX INFO: renamed from: d */
    public String m160901d() {
        return this.f183194d;
    }

    /* JADX INFO: renamed from: e */
    public int m160902e() {
        return this.f183198h;
    }

    /* JADX INFO: renamed from: f */
    public int m160903f() {
        return this.f183191a;
    }

    /* JADX INFO: renamed from: g */
    public Typeface m160904g() {
        return this.f183200j;
    }

    /* JADX INFO: renamed from: h */
    public List m160905h() {
        return this.f183193c;
    }

    /* JADX INFO: renamed from: i */
    public boolean m160906i() {
        return this.f183196f;
    }

    /* JADX INFO: renamed from: j */
    public boolean m160907j() {
        return this.f183202l;
    }

    /* JADX INFO: renamed from: k */
    public boolean m160908k() {
        return this.f183203m;
    }

    /* JADX INFO: renamed from: l */
    public boolean m160909l() {
        return this.f183195e;
    }

    /* JADX INFO: renamed from: m */
    public boolean m160910m() {
        return this.f183197g;
    }

    /* JADX INFO: renamed from: n */
    public Axis m160911n(boolean z2) {
        this.f183196f = z2;
        return this;
    }

    /* JADX INFO: renamed from: o */
    public Axis m160912o(int i3) {
        this.f183199i = i3;
        return this;
    }

    /* JADX INFO: renamed from: p */
    public Axis m160913p(int i3) {
        this.f183198h = i3;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public Axis m160914q(List list) {
        if (list == null) {
            this.f183193c = new ArrayList();
        } else {
            this.f183193c = list;
        }
        this.f183195e = false;
        return this;
    }
}
