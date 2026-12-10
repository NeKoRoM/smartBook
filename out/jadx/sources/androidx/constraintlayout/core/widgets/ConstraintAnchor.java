package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.Cache;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.analyzer.Grouping;
import androidx.constraintlayout.core.widgets.analyzer.WidgetGroup;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class ConstraintAnchor {

    /* JADX INFO: renamed from: b */
    private int f32985b;

    /* JADX INFO: renamed from: c */
    private boolean f32986c;

    /* JADX INFO: renamed from: d */
    public final ConstraintWidget f32987d;

    /* JADX INFO: renamed from: e */
    public final Type f32988e;

    /* JADX INFO: renamed from: f */
    public ConstraintAnchor f32989f;

    /* JADX INFO: renamed from: i */
    SolverVariable f32992i;

    /* JADX INFO: renamed from: a */
    private HashSet f32984a = null;

    /* JADX INFO: renamed from: g */
    public int f32990g = 0;

    /* JADX INFO: renamed from: h */
    int f32991h = Integer.MIN_VALUE;

    /* JADX INFO: loaded from: classes12.dex */
    public enum Type {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public ConstraintAnchor(ConstraintWidget constraintWidget, Type type) {
        this.f32987d = constraintWidget;
        this.f32988e = type;
    }

    /* JADX INFO: renamed from: a */
    public boolean m25190a(ConstraintAnchor constraintAnchor, int i3) {
        return m25191b(constraintAnchor, i3, Integer.MIN_VALUE, false);
    }

    /* JADX INFO: renamed from: b */
    public boolean m25191b(ConstraintAnchor constraintAnchor, int i3, int i4, boolean z2) {
        if (constraintAnchor == null) {
            m25206q();
            return true;
        }
        if (!z2 && !m25205p(constraintAnchor)) {
            return false;
        }
        this.f32989f = constraintAnchor;
        if (constraintAnchor.f32984a == null) {
            constraintAnchor.f32984a = new HashSet();
        }
        HashSet hashSet = this.f32989f.f32984a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f32990g = i3;
        this.f32991h = i4;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public void m25192c(int i3, ArrayList arrayList, WidgetGroup widgetGroup) {
        HashSet hashSet = this.f32984a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                Grouping.m25507a(((ConstraintAnchor) it.next()).f32987d, i3, arrayList, widgetGroup);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public HashSet m25193d() {
        return this.f32984a;
    }

    /* JADX INFO: renamed from: e */
    public int m25194e() {
        if (this.f32986c) {
            return this.f32985b;
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public int m25195f() {
        ConstraintAnchor constraintAnchor;
        if (this.f32987d.m25265Z() == 8) {
            return 0;
        }
        return (this.f32991h == Integer.MIN_VALUE || (constraintAnchor = this.f32989f) == null || constraintAnchor.f32987d.m25265Z() != 8) ? this.f32990g : this.f32991h;
    }

    /* JADX INFO: renamed from: g */
    public final ConstraintAnchor m25196g() {
        switch (this.f32988e) {
            case NONE:
            case BASELINE:
            case CENTER:
            case CENTER_X:
            case CENTER_Y:
                return null;
            case LEFT:
                return this.f32987d.f33040S;
            case TOP:
                return this.f32987d.f33042T;
            case RIGHT:
                return this.f32987d.f33036Q;
            case BOTTOM:
                return this.f32987d.f33038R;
            default:
                throw new AssertionError(this.f32988e.name());
        }
    }

    /* JADX INFO: renamed from: h */
    public ConstraintWidget m25197h() {
        return this.f32987d;
    }

    /* JADX INFO: renamed from: i */
    public SolverVariable m25198i() {
        return this.f32992i;
    }

    /* JADX INFO: renamed from: j */
    public ConstraintAnchor m25199j() {
        return this.f32989f;
    }

    /* JADX INFO: renamed from: k */
    public Type m25200k() {
        return this.f32988e;
    }

    /* JADX INFO: renamed from: l */
    public boolean m25201l() {
        HashSet hashSet = this.f32984a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((ConstraintAnchor) it.next()).m25196g().m25204o()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public boolean m25202m() {
        HashSet hashSet = this.f32984a;
        return hashSet != null && hashSet.size() > 0;
    }

    /* JADX INFO: renamed from: n */
    public boolean m25203n() {
        return this.f32986c;
    }

    /* JADX INFO: renamed from: o */
    public boolean m25204o() {
        return this.f32989f != null;
    }

    /* JADX INFO: renamed from: p */
    public boolean m25205p(ConstraintAnchor constraintAnchor) {
        if (constraintAnchor == null) {
            return false;
        }
        Type typeM25200k = constraintAnchor.m25200k();
        Type type = this.f32988e;
        if (typeM25200k == type) {
            return type != Type.BASELINE || (constraintAnchor.m25197h().m25273d0() && m25197h().m25273d0());
        }
        switch (type) {
            case NONE:
            case CENTER_X:
            case CENTER_Y:
                return false;
            case LEFT:
            case RIGHT:
                boolean z2 = typeM25200k == Type.LEFT || typeM25200k == Type.RIGHT;
                if (constraintAnchor.m25197h() instanceof Guideline) {
                    return z2 || typeM25200k == Type.CENTER_X;
                }
                return z2;
            case TOP:
            case BOTTOM:
                boolean z3 = typeM25200k == Type.TOP || typeM25200k == Type.BOTTOM;
                if (constraintAnchor.m25197h() instanceof Guideline) {
                    return z3 || typeM25200k == Type.CENTER_Y;
                }
                return z3;
            case BASELINE:
                return (typeM25200k == Type.LEFT || typeM25200k == Type.RIGHT) ? false : true;
            case CENTER:
                return (typeM25200k == Type.BASELINE || typeM25200k == Type.CENTER_X || typeM25200k == Type.CENTER_Y) ? false : true;
            default:
                throw new AssertionError(this.f32988e.name());
        }
    }

    /* JADX INFO: renamed from: q */
    public void m25206q() {
        HashSet hashSet;
        ConstraintAnchor constraintAnchor = this.f32989f;
        if (constraintAnchor != null && (hashSet = constraintAnchor.f32984a) != null) {
            hashSet.remove(this);
            if (this.f32989f.f32984a.size() == 0) {
                this.f32989f.f32984a = null;
            }
        }
        this.f32984a = null;
        this.f32989f = null;
        this.f32990g = 0;
        this.f32991h = Integer.MIN_VALUE;
        this.f32986c = false;
        this.f32985b = 0;
    }

    /* JADX INFO: renamed from: r */
    public void m25207r() {
        this.f32986c = false;
        this.f32985b = 0;
    }

    /* JADX INFO: renamed from: s */
    public void m25208s(Cache cache) {
        SolverVariable solverVariable = this.f32992i;
        if (solverVariable == null) {
            this.f32992i = new SolverVariable(SolverVariable.Type.UNRESTRICTED, null);
        } else {
            solverVariable.m24454e();
        }
    }

    /* JADX INFO: renamed from: t */
    public void m25209t(int i3) {
        this.f32985b = i3;
        this.f32986c = true;
    }

    public String toString() {
        return this.f32987d.m25319v() + StringUtils.PROCESS_POSTFIX_DELIMITER + this.f32988e.toString();
    }

    /* JADX INFO: renamed from: u */
    public void m25210u(int i3) {
        if (m25204o()) {
            this.f32991h = i3;
        }
    }
}
