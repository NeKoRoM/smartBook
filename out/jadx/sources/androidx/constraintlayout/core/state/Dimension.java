package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.widgets.ConstraintWidget;

/* JADX INFO: loaded from: classes11.dex */
public class Dimension {

    /* JADX INFO: renamed from: i */
    public static final Object f32705i = new String("FIXED_DIMENSION");

    /* JADX INFO: renamed from: j */
    public static final Object f32706j = new String("WRAP_DIMENSION");

    /* JADX INFO: renamed from: k */
    public static final Object f32707k = new String("SPREAD_DIMENSION");

    /* JADX INFO: renamed from: l */
    public static final Object f32708l = new String("PARENT_DIMENSION");

    /* JADX INFO: renamed from: m */
    public static final Object f32709m = new String("PERCENT_DIMENSION");

    /* JADX INFO: renamed from: n */
    public static final Object f32710n = new String("RATIO_DIMENSION");

    /* JADX INFO: renamed from: a */
    private final int f32711a;

    /* JADX INFO: renamed from: b */
    int f32712b;

    /* JADX INFO: renamed from: c */
    int f32713c;

    /* JADX INFO: renamed from: d */
    float f32714d;

    /* JADX INFO: renamed from: e */
    int f32715e;

    /* JADX INFO: renamed from: f */
    String f32716f;

    /* JADX INFO: renamed from: g */
    Object f32717g;

    /* JADX INFO: renamed from: h */
    boolean f32718h;

    /* JADX INFO: loaded from: classes6.dex */
    public enum Type {
        FIXED,
        WRAP,
        MATCH_PARENT,
        MATCH_CONSTRAINT
    }

    private Dimension() {
        this.f32711a = -2;
        this.f32712b = 0;
        this.f32713c = Integer.MAX_VALUE;
        this.f32714d = 1.0f;
        this.f32715e = 0;
        this.f32716f = null;
        this.f32717g = f32706j;
        this.f32718h = false;
    }

    private Dimension(Object obj) {
        this.f32711a = -2;
        this.f32712b = 0;
        this.f32713c = Integer.MAX_VALUE;
        this.f32714d = 1.0f;
        this.f32715e = 0;
        this.f32716f = null;
        this.f32718h = false;
        this.f32717g = obj;
    }

    /* JADX INFO: renamed from: b */
    public static Dimension m24920b(int i3) {
        Dimension dimension = new Dimension(f32705i);
        dimension.m24929j(i3);
        return dimension;
    }

    /* JADX INFO: renamed from: c */
    public static Dimension m24921c(Object obj) {
        Dimension dimension = new Dimension(f32705i);
        dimension.m24930k(obj);
        return dimension;
    }

    /* JADX INFO: renamed from: d */
    public static Dimension m24922d() {
        return new Dimension(f32708l);
    }

    /* JADX INFO: renamed from: e */
    public static Dimension m24923e(Object obj, float f3) {
        Dimension dimension = new Dimension(f32709m);
        dimension.m24936q(obj, f3);
        return dimension;
    }

    /* JADX INFO: renamed from: f */
    public static Dimension m24924f(String str) {
        Dimension dimension = new Dimension(f32710n);
        dimension.m24937r(str);
        return dimension;
    }

    /* JADX INFO: renamed from: g */
    public static Dimension m24925g(Object obj) {
        Dimension dimension = new Dimension();
        dimension.m24939t(obj);
        return dimension;
    }

    /* JADX INFO: renamed from: h */
    public static Dimension m24926h() {
        return new Dimension(f32706j);
    }

    /* JADX INFO: renamed from: a */
    public void m24927a(State state, ConstraintWidget constraintWidget, int i3) {
        String str = this.f32716f;
        if (str != null) {
            constraintWidget.m25238K0(str);
        }
        int i4 = 2;
        if (i3 == 0) {
            if (this.f32718h) {
                constraintWidget.m25260W0(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                Object obj = this.f32717g;
                if (obj == f32706j) {
                    i4 = 1;
                } else if (obj != f32709m) {
                    i4 = 0;
                }
                constraintWidget.m25262X0(i4, this.f32712b, this.f32713c, this.f32714d);
                return;
            }
            int i5 = this.f32712b;
            if (i5 > 0) {
                constraintWidget.m25284h1(i5);
            }
            int i6 = this.f32713c;
            if (i6 < Integer.MAX_VALUE) {
                constraintWidget.m25277e1(i6);
            }
            Object obj2 = this.f32717g;
            if (obj2 == f32706j) {
                constraintWidget.m25260W0(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
                return;
            }
            if (obj2 == f32708l) {
                constraintWidget.m25260W0(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
                return;
            } else {
                if (obj2 == null) {
                    constraintWidget.m25260W0(ConstraintWidget.DimensionBehaviour.FIXED);
                    constraintWidget.m25310r1(this.f32715e);
                    return;
                }
                return;
            }
        }
        if (this.f32718h) {
            constraintWidget.m25299n1(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            Object obj3 = this.f32717g;
            if (obj3 == f32706j) {
                i4 = 1;
            } else if (obj3 != f32709m) {
                i4 = 0;
            }
            constraintWidget.m25302o1(i4, this.f32712b, this.f32713c, this.f32714d);
            return;
        }
        int i7 = this.f32712b;
        if (i7 > 0) {
            constraintWidget.m25282g1(i7);
        }
        int i8 = this.f32713c;
        if (i8 < Integer.MAX_VALUE) {
            constraintWidget.m25274d1(i8);
        }
        Object obj4 = this.f32717g;
        if (obj4 == f32706j) {
            constraintWidget.m25299n1(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            return;
        }
        if (obj4 == f32708l) {
            constraintWidget.m25299n1(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
        } else if (obj4 == null) {
            constraintWidget.m25299n1(ConstraintWidget.DimensionBehaviour.FIXED);
            constraintWidget.m25253S0(this.f32715e);
        }
    }

    /* JADX INFO: renamed from: i */
    public boolean m24928i(int i3) {
        return this.f32717g == null && this.f32715e == i3;
    }

    /* JADX INFO: renamed from: j */
    public Dimension m24929j(int i3) {
        this.f32717g = null;
        this.f32715e = i3;
        return this;
    }

    /* JADX INFO: renamed from: k */
    public Dimension m24930k(Object obj) {
        this.f32717g = obj;
        if (obj instanceof Integer) {
            this.f32715e = ((Integer) obj).intValue();
            this.f32717g = null;
        }
        return this;
    }

    /* JADX INFO: renamed from: l */
    int m24931l() {
        return this.f32715e;
    }

    /* JADX INFO: renamed from: m */
    public Dimension m24932m(int i3) {
        if (this.f32713c >= 0) {
            this.f32713c = i3;
        }
        return this;
    }

    /* JADX INFO: renamed from: n */
    public Dimension m24933n(Object obj) {
        Object obj2 = f32706j;
        if (obj == obj2 && this.f32718h) {
            this.f32717g = obj2;
            this.f32713c = Integer.MAX_VALUE;
        }
        return this;
    }

    /* JADX INFO: renamed from: o */
    public Dimension m24934o(int i3) {
        if (i3 >= 0) {
            this.f32712b = i3;
        }
        return this;
    }

    /* JADX INFO: renamed from: p */
    public Dimension m24935p(Object obj) {
        if (obj == f32706j) {
            this.f32712b = -2;
        }
        return this;
    }

    /* JADX INFO: renamed from: q */
    public Dimension m24936q(Object obj, float f3) {
        this.f32714d = f3;
        return this;
    }

    /* JADX INFO: renamed from: r */
    public Dimension m24937r(String str) {
        this.f32716f = str;
        return this;
    }

    /* JADX INFO: renamed from: s */
    public Dimension m24938s(int i3) {
        this.f32718h = true;
        if (i3 >= 0) {
            this.f32713c = i3;
        }
        return this;
    }

    /* JADX INFO: renamed from: t */
    public Dimension m24939t(Object obj) {
        this.f32717g = obj;
        this.f32718h = true;
        return this;
    }
}
