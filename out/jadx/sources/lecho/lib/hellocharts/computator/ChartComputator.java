package lecho.lib.hellocharts.computator;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import lecho.lib.hellocharts.listener.DummyVieportChangeListener;
import lecho.lib.hellocharts.listener.ViewportChangeListener;
import lecho.lib.hellocharts.model.Viewport;

/* JADX INFO: loaded from: classes10.dex */
public class ChartComputator {

    /* JADX INFO: renamed from: b */
    protected int f183115b;

    /* JADX INFO: renamed from: c */
    protected int f183116c;

    /* JADX INFO: renamed from: i */
    protected float f183122i;

    /* JADX INFO: renamed from: j */
    protected float f183123j;

    /* JADX INFO: renamed from: a */
    protected float f183114a = 20.0f;

    /* JADX INFO: renamed from: d */
    protected Rect f183117d = new Rect();

    /* JADX INFO: renamed from: e */
    protected Rect f183118e = new Rect();

    /* JADX INFO: renamed from: f */
    protected Rect f183119f = new Rect();

    /* JADX INFO: renamed from: g */
    protected Viewport f183120g = new Viewport();

    /* JADX INFO: renamed from: h */
    protected Viewport f183121h = new Viewport();

    /* JADX INFO: renamed from: k */
    protected ViewportChangeListener f183124k = new DummyVieportChangeListener();

    /* JADX INFO: renamed from: a */
    private void m160799a() {
        this.f183122i = this.f183121h.m161040j() / this.f183114a;
        this.f183123j = this.f183121h.m161033c() / this.f183114a;
    }

    /* JADX INFO: renamed from: A */
    public void m160800A(ViewportChangeListener viewportChangeListener) {
        if (viewportChangeListener == null) {
            this.f183124k = new DummyVieportChangeListener();
        } else {
            this.f183124k = viewportChangeListener;
        }
    }

    /* JADX INFO: renamed from: B */
    public void m160801B(float f3, float f4) {
        float fM161040j = this.f183120g.m161040j();
        float fM161033c = this.f183120g.m161033c();
        Viewport viewport = this.f183121h;
        float fMax = Math.max(viewport.f183303b, Math.min(f3, viewport.f183305d - fM161040j));
        Viewport viewport2 = this.f183121h;
        float fMax2 = Math.max(viewport2.f183306f + fM161033c, Math.min(f4, viewport2.f183304c));
        mo160807g(fMax, fMax2, fM161040j + fMax, fMax2 - fM161033c);
    }

    /* JADX INFO: renamed from: b */
    public float m160802b(float f3) {
        return f3 * (this.f183117d.width() / this.f183120g.m161040j());
    }

    /* JADX INFO: renamed from: c */
    public float m160803c(float f3) {
        return f3 * (this.f183117d.height() / this.f183120g.m161033c());
    }

    /* JADX INFO: renamed from: d */
    public float mo160804d(float f3) {
        return this.f183117d.left + ((f3 - this.f183120g.f183303b) * (this.f183117d.width() / this.f183120g.m161040j()));
    }

    /* JADX INFO: renamed from: e */
    public float mo160805e(float f3) {
        return this.f183117d.bottom - ((f3 - this.f183120g.f183306f) * (this.f183117d.height() / this.f183120g.m161033c()));
    }

    /* JADX INFO: renamed from: f */
    public void m160806f(Point point) {
        point.set((int) ((this.f183121h.m161040j() * this.f183117d.width()) / this.f183120g.m161040j()), (int) ((this.f183121h.m161033c() * this.f183117d.height()) / this.f183120g.m161033c()));
    }

    /* JADX INFO: renamed from: g */
    public void mo160807g(float f3, float f4, float f5, float f6) {
        float f7 = f5 - f3;
        float f8 = this.f183122i;
        if (f7 < f8) {
            f5 = f3 + f8;
            Viewport viewport = this.f183121h;
            float f9 = viewport.f183303b;
            if (f3 < f9) {
                f5 = f9 + f8;
                f3 = f9;
            } else {
                float f10 = viewport.f183305d;
                if (f5 > f10) {
                    f3 = f10 - f8;
                    f5 = f10;
                }
            }
        }
        float f11 = f4 - f6;
        float f12 = this.f183123j;
        if (f11 < f12) {
            f6 = f4 - f12;
            Viewport viewport2 = this.f183121h;
            float f13 = viewport2.f183304c;
            if (f4 > f13) {
                f6 = f13 - f12;
                f4 = f13;
            } else {
                float f14 = viewport2.f183306f;
                if (f6 < f14) {
                    f4 = f14 + f12;
                    f6 = f14;
                }
            }
        }
        this.f183120g.f183303b = Math.max(this.f183121h.f183303b, f3);
        this.f183120g.f183304c = Math.min(this.f183121h.f183304c, f4);
        this.f183120g.f183305d = Math.min(this.f183121h.f183305d, f5);
        this.f183120g.f183306f = Math.max(this.f183121h.f183306f, f6);
        this.f183124k.mo160885a(this.f183120g);
    }

    /* JADX INFO: renamed from: h */
    public int m160808h() {
        return this.f183116c;
    }

    /* JADX INFO: renamed from: i */
    public int m160809i() {
        return this.f183115b;
    }

    /* JADX INFO: renamed from: j */
    public Rect m160810j() {
        return this.f183117d;
    }

    /* JADX INFO: renamed from: k */
    public Rect m160811k() {
        return this.f183118e;
    }

    /* JADX INFO: renamed from: l */
    public Viewport m160812l() {
        return this.f183120g;
    }

    /* JADX INFO: renamed from: m */
    public float m160813m() {
        return this.f183114a;
    }

    /* JADX INFO: renamed from: n */
    public Viewport m160814n() {
        return this.f183121h;
    }

    /* JADX INFO: renamed from: o */
    public Viewport mo160815o() {
        return this.f183120g;
    }

    /* JADX INFO: renamed from: p */
    public void m160816p(int i3, int i4, int i5, int i6) {
        Rect rect = this.f183118e;
        rect.left += i3;
        rect.top += i4;
        rect.right -= i5;
        rect.bottom -= i6;
        m160817q(i3, i4, i5, i6);
    }

    /* JADX INFO: renamed from: q */
    public void m160817q(int i3, int i4, int i5, int i6) {
        Rect rect = this.f183117d;
        rect.left += i3;
        rect.top += i4;
        rect.right -= i5;
        rect.bottom -= i6;
    }

    /* JADX INFO: renamed from: r */
    public boolean m160818r(float f3, float f4, float f5) {
        Rect rect = this.f183117d;
        return f3 >= ((float) rect.left) - f5 && f3 <= ((float) rect.right) + f5 && f4 <= ((float) rect.bottom) + f5 && f4 >= ((float) rect.top) - f5;
    }

    /* JADX INFO: renamed from: s */
    public boolean m160819s(float f3, float f4, PointF pointF) {
        if (!this.f183117d.contains((int) f3, (int) f4)) {
            return false;
        }
        Viewport viewport = this.f183120g;
        float fM161040j = viewport.f183303b + (((f3 - this.f183117d.left) * viewport.m161040j()) / this.f183117d.width());
        Viewport viewport2 = this.f183120g;
        pointF.set(fM161040j, viewport2.f183306f + (((f4 - this.f183117d.bottom) * viewport2.m161033c()) / (-this.f183117d.height())));
        return true;
    }

    /* JADX INFO: renamed from: t */
    public void m160820t() {
        this.f183118e.set(this.f183119f);
        this.f183117d.set(this.f183119f);
    }

    /* JADX INFO: renamed from: u */
    public void m160821u(int i3, int i4, int i5, int i6, int i7, int i8) {
        this.f183115b = i3;
        this.f183116c = i4;
        this.f183119f.set(i5, i6, i3 - i7, i4 - i8);
        this.f183118e.set(this.f183119f);
        this.f183117d.set(this.f183119f);
    }

    /* JADX INFO: renamed from: v */
    public void m160822v(float f3, float f4, float f5, float f6) {
        mo160807g(f3, f4, f5, f6);
    }

    /* JADX INFO: renamed from: w */
    public void m160823w(Viewport viewport) {
        mo160807g(viewport.f183303b, viewport.f183304c, viewport.f183305d, viewport.f183306f);
    }

    /* JADX INFO: renamed from: x */
    public void m160824x(float f3, float f4, float f5, float f6) {
        this.f183121h.m161036f(f3, f4, f5, f6);
        m160799a();
    }

    /* JADX INFO: renamed from: y */
    public void m160825y(Viewport viewport) {
        m160824x(viewport.f183303b, viewport.f183304c, viewport.f183305d, viewport.f183306f);
    }

    /* JADX INFO: renamed from: z */
    public void m160826z(float f3) {
        if (f3 < 1.0f) {
            f3 = 1.0f;
        }
        this.f183114a = f3;
        m160799a();
        m160823w(this.f183120g);
    }
}
