package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.state.helpers.AlignHorizontallyReference;
import androidx.constraintlayout.core.state.helpers.AlignVerticallyReference;
import androidx.constraintlayout.core.state.helpers.BarrierReference;
import androidx.constraintlayout.core.state.helpers.FlowReference;
import androidx.constraintlayout.core.state.helpers.GridReference;
import androidx.constraintlayout.core.state.helpers.GuidelineReference;
import androidx.constraintlayout.core.state.helpers.HorizontalChainReference;
import androidx.constraintlayout.core.state.helpers.VerticalChainReference;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.HelperWidget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class State {

    /* JADX INFO: renamed from: k */
    public static final Integer f32730k = 0;

    /* JADX INFO: renamed from: a */
    private CorePixelDp f32731a;

    /* JADX INFO: renamed from: b */
    private boolean f32732b = true;

    /* JADX INFO: renamed from: c */
    protected HashMap f32733c = new HashMap();

    /* JADX INFO: renamed from: d */
    protected HashMap f32734d = new HashMap();

    /* JADX INFO: renamed from: e */
    HashMap f32735e = new HashMap();

    /* JADX INFO: renamed from: f */
    public final ConstraintReference f32736f;

    /* JADX INFO: renamed from: g */
    private int f32737g;

    /* JADX INFO: renamed from: h */
    ArrayList f32738h;

    /* JADX INFO: renamed from: i */
    ArrayList f32739i;

    /* JADX INFO: renamed from: j */
    boolean f32740j;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 androidx.constraintlayout.core.state.State$Chain, still in use, count: 1, list:
      (r0v0 androidx.constraintlayout.core.state.State$Chain) from 0x0044: INVOKE 
      (wrap java.util.Map:0x0040: SGET  A[WRAPPED] androidx.constraintlayout.core.state.State.Chain.f java.util.Map)
      ("spread")
      (r0v0 androidx.constraintlayout.core.state.State$Chain)
     INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class Chain {
        SPREAD,
        SPREAD_INSIDE,
        PACKED;


        /* JADX INFO: renamed from: f */
        public static Map f32744f = new HashMap();

        /* JADX INFO: renamed from: g */
        public static Map f32745g = new HashMap();

        static {
            f32744f.put("packed", new Chain());
            f32744f.put("spread_inside", new Chain());
            f32744f.put("spread", new Chain());
            f32745g.put("packed", 2);
            f32745g.put("spread_inside", 1);
            f32745g.put("spread", 0);
        }

        private Chain() {
            super(str, i);
        }

        /* JADX INFO: renamed from: b */
        public static int m24978b(String str) {
            if (f32745g.containsKey(str)) {
                return ((Integer) f32745g.get(str)).intValue();
            }
            return -1;
        }

        public static Chain valueOf(String str) {
            return (Chain) Enum.valueOf(Chain.class, str);
        }

        public static Chain[] values() {
            return (Chain[]) f32746h.clone();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public enum Constraint {
        LEFT_TO_LEFT,
        LEFT_TO_RIGHT,
        RIGHT_TO_LEFT,
        RIGHT_TO_RIGHT,
        START_TO_START,
        START_TO_END,
        END_TO_START,
        END_TO_END,
        TOP_TO_TOP,
        TOP_TO_BOTTOM,
        TOP_TO_BASELINE,
        BOTTOM_TO_TOP,
        BOTTOM_TO_BOTTOM,
        BOTTOM_TO_BASELINE,
        BASELINE_TO_BASELINE,
        BASELINE_TO_TOP,
        BASELINE_TO_BOTTOM,
        CENTER_HORIZONTALLY,
        CENTER_VERTICALLY,
        CIRCULAR_CONSTRAINT
    }

    /* JADX INFO: loaded from: classes10.dex */
    public enum Direction {
        LEFT,
        RIGHT,
        START,
        END,
        TOP,
        BOTTOM
    }

    /* JADX INFO: loaded from: classes3.dex */
    public enum Helper {
        HORIZONTAL_CHAIN,
        VERTICAL_CHAIN,
        ALIGN_HORIZONTALLY,
        ALIGN_VERTICALLY,
        BARRIER,
        LAYER,
        HORIZONTAL_FLOW,
        VERTICAL_FLOW,
        GRID,
        ROW,
        COLUMN,
        FLOW
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 androidx.constraintlayout.core.state.State$Wrap, still in use, count: 1, list:
      (r0v0 androidx.constraintlayout.core.state.State$Wrap) from 0x0036: INVOKE 
      (wrap java.util.Map:0x0032: SGET  A[WRAPPED] androidx.constraintlayout.core.state.State.Wrap.f java.util.Map)
      ("none")
      (r0v0 androidx.constraintlayout.core.state.State$Wrap)
     INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class Wrap {
        NONE,
        CHAIN,
        ALIGNED;


        /* JADX INFO: renamed from: f */
        public static Map f32791f = new HashMap();

        /* JADX INFO: renamed from: g */
        public static Map f32792g = new HashMap();

        static {
            f32791f.put("none", new Wrap());
            f32791f.put("chain", new Wrap());
            f32791f.put("aligned", new Wrap());
            f32792g.put("none", 0);
            f32792g.put("chain", 3);
            f32792g.put("aligned", 2);
        }

        private Wrap() {
            super(str, i);
        }

        /* JADX INFO: renamed from: b */
        public static int m24983b(String str) {
            if (f32792g.containsKey(str)) {
                return ((Integer) f32792g.get(str)).intValue();
            }
            return -1;
        }

        public static Wrap valueOf(String str) {
            return (Wrap) Enum.valueOf(Wrap.class, str);
        }

        public static Wrap[] values() {
            return (Wrap[]) f32793h.clone();
        }
    }

    public State() {
        ConstraintReference constraintReference = new ConstraintReference(this);
        this.f32736f = constraintReference;
        this.f32737g = 0;
        this.f32738h = new ArrayList();
        this.f32739i = new ArrayList();
        this.f32740j = true;
        Integer num = f32730k;
        constraintReference.mo24840c(num);
        this.f32733c.put(num, constraintReference);
    }

    /* JADX INFO: renamed from: g */
    private String m24947g() {
        StringBuilder sb = new StringBuilder();
        sb.append("__HELPER_KEY_");
        int i3 = this.f32737g;
        this.f32737g = i3 + 1;
        sb.append(i3);
        sb.append("__");
        return sb.toString();
    }

    /* JADX INFO: renamed from: A */
    public void m24948A(String str, String str2) {
        ArrayList arrayList;
        ConstraintReference constraintReferenceM24956d = m24956d(str);
        if (constraintReferenceM24956d instanceof ConstraintReference) {
            constraintReferenceM24956d.m24839b0(str2);
            if (this.f32735e.containsKey(str2)) {
                arrayList = (ArrayList) this.f32735e.get(str2);
            } else {
                arrayList = new ArrayList();
                this.f32735e.put(str2, arrayList);
            }
            arrayList.add(str);
        }
    }

    /* JADX INFO: renamed from: B */
    public State m24949B(Dimension dimension) {
        this.f32736f.m24847f0(dimension);
        return this;
    }

    /* JADX INFO: renamed from: C */
    public VerticalChainReference m24950C() {
        return (VerticalChainReference) m24964n(null, Helper.VERTICAL_CHAIN);
    }

    /* JADX INFO: renamed from: D */
    public GuidelineReference m24951D(Object obj) {
        return m24962l(obj, 1);
    }

    /* JADX INFO: renamed from: E */
    public State m24952E(Dimension dimension) {
        return m24949B(dimension);
    }

    /* JADX INFO: renamed from: a */
    public void m24953a(ConstraintWidgetContainer constraintWidgetContainer) {
        HelperReference helperReference;
        HelperWidget helperWidgetMo24943u0;
        HelperWidget helperWidgetMo24943u1;
        constraintWidgetContainer.m25462C1();
        this.f32736f.m24814E().m24927a(this, constraintWidgetContainer, 0);
        this.f32736f.m24813C().m24927a(this, constraintWidgetContainer, 1);
        for (Object obj : this.f32734d.keySet()) {
            HelperWidget helperWidgetMo24943u2 = ((HelperReference) this.f32734d.get(obj)).mo24943u0();
            if (helperWidgetMo24943u2 != null) {
                Reference referenceM24956d = (Reference) this.f32733c.get(obj);
                if (referenceM24956d == null) {
                    referenceM24956d = m24956d(obj);
                }
                referenceM24956d.mo24838b(helperWidgetMo24943u2);
            }
        }
        for (Object obj2 : this.f32733c.keySet()) {
            Reference reference = (Reference) this.f32733c.get(obj2);
            if (reference != this.f32736f && (reference.mo24842d() instanceof HelperReference) && (helperWidgetMo24943u1 = ((HelperReference) reference.mo24842d()).mo24943u0()) != null) {
                Reference referenceM24956d2 = (Reference) this.f32733c.get(obj2);
                if (referenceM24956d2 == null) {
                    referenceM24956d2 = m24956d(obj2);
                }
                referenceM24956d2.mo24838b(helperWidgetMo24943u1);
            }
        }
        Iterator it = this.f32733c.keySet().iterator();
        while (it.hasNext()) {
            Reference reference2 = (Reference) this.f32733c.get(it.next());
            if (reference2 != this.f32736f) {
                ConstraintWidget constraintWidgetMo24836a = reference2.mo24836a();
                constraintWidgetMo24836a.m25236J0(reference2.getKey().toString());
                constraintWidgetMo24836a.m25288j1(null);
                if (reference2.mo24842d() instanceof GuidelineReference) {
                    reference2.apply();
                }
                constraintWidgetContainer.m25463a(constraintWidgetMo24836a);
            } else {
                reference2.mo24838b(constraintWidgetContainer);
            }
        }
        Iterator it2 = this.f32734d.keySet().iterator();
        while (it2.hasNext()) {
            HelperReference helperReference2 = (HelperReference) this.f32734d.get(it2.next());
            if (helperReference2.mo24943u0() != null) {
                Iterator it3 = helperReference2.f32726o0.iterator();
                while (it3.hasNext()) {
                    helperReference2.mo24943u0().mo25433a(((Reference) this.f32733c.get(it3.next())).mo24836a());
                }
                helperReference2.apply();
            } else {
                helperReference2.apply();
            }
        }
        Iterator it4 = this.f32733c.keySet().iterator();
        while (it4.hasNext()) {
            Reference reference3 = (Reference) this.f32733c.get(it4.next());
            if (reference3 != this.f32736f && (reference3.mo24842d() instanceof HelperReference) && (helperWidgetMo24943u0 = (helperReference = (HelperReference) reference3.mo24842d()).mo24943u0()) != null) {
                for (Object obj3 : helperReference.f32726o0) {
                    Reference reference4 = (Reference) this.f32733c.get(obj3);
                    if (reference4 != null) {
                        helperWidgetMo24943u0.mo25433a(reference4.mo24836a());
                    } else if (obj3 instanceof Reference) {
                        helperWidgetMo24943u0.mo25433a(((Reference) obj3).mo24836a());
                    } else {
                        System.out.println("couldn't find reference for " + obj3);
                    }
                }
                reference3.apply();
            }
        }
        for (Object obj4 : this.f32733c.keySet()) {
            Reference reference5 = (Reference) this.f32733c.get(obj4);
            reference5.apply();
            ConstraintWidget constraintWidgetMo24836a2 = reference5.mo24836a();
            if (constraintWidgetMo24836a2 != null && obj4 != null) {
                constraintWidgetMo24836a2.f33078o = obj4.toString();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public BarrierReference m24954b(Object obj, Direction direction) {
        ConstraintReference constraintReferenceM24956d = m24956d(obj);
        if (constraintReferenceM24956d.mo24842d() == null || !(constraintReferenceM24956d.mo24842d() instanceof BarrierReference)) {
            BarrierReference barrierReference = new BarrierReference(this);
            barrierReference.m25084w0(direction);
            constraintReferenceM24956d.m24833X(barrierReference);
        }
        return (BarrierReference) constraintReferenceM24956d.mo24842d();
    }

    /* JADX INFO: renamed from: c */
    public void m24955c(Object obj) {
        this.f32738h.add(obj);
        this.f32740j = true;
    }

    /* JADX INFO: renamed from: d */
    public ConstraintReference m24956d(Object obj) {
        Reference referenceM24957f = (Reference) this.f32733c.get(obj);
        if (referenceM24957f == null) {
            referenceM24957f = m24957f(obj);
            this.f32733c.put(obj, referenceM24957f);
            referenceM24957f.mo24840c(obj);
        }
        if (referenceM24957f instanceof ConstraintReference) {
            return (ConstraintReference) referenceM24957f;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public int mo24260e(Object obj) {
        if (obj instanceof Float) {
            return Math.round(((Float) obj).floatValue());
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public ConstraintReference m24957f(Object obj) {
        return new ConstraintReference(this);
    }

    /* JADX INFO: renamed from: h */
    CorePixelDp m24958h() {
        return this.f32731a;
    }

    /* JADX INFO: renamed from: i */
    public FlowReference m24959i(Object obj, boolean z2) {
        ConstraintReference constraintReferenceM24956d = m24956d(obj);
        if (constraintReferenceM24956d.mo24842d() == null || !(constraintReferenceM24956d.mo24842d() instanceof FlowReference)) {
            constraintReferenceM24956d.m24833X(z2 ? new FlowReference(this, Helper.VERTICAL_FLOW) : new FlowReference(this, Helper.HORIZONTAL_FLOW));
        }
        return (FlowReference) constraintReferenceM24956d.mo24842d();
    }

    /* JADX INFO: renamed from: j */
    public GridReference m24960j(Object obj, String str) {
        ConstraintReference constraintReferenceM24956d = m24956d(obj);
        if (constraintReferenceM24956d.mo24842d() == null || !(constraintReferenceM24956d.mo24842d() instanceof GridReference)) {
            Helper helper = Helper.GRID;
            if (str.charAt(0) == 'r') {
                helper = Helper.ROW;
            } else if (str.charAt(0) == 'c') {
                helper = Helper.COLUMN;
            }
            constraintReferenceM24956d.m24833X(new GridReference(this, helper));
        }
        return (GridReference) constraintReferenceM24956d.mo24842d();
    }

    /* JADX INFO: renamed from: k */
    public ArrayList m24961k(String str) {
        if (this.f32735e.containsKey(str)) {
            return (ArrayList) this.f32735e.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public GuidelineReference m24962l(Object obj, int i3) {
        ConstraintReference constraintReferenceM24956d = m24956d(obj);
        if (constraintReferenceM24956d.mo24842d() == null || !(constraintReferenceM24956d.mo24842d() instanceof GuidelineReference)) {
            GuidelineReference guidelineReference = new GuidelineReference(this);
            guidelineReference.m25132g(i3);
            guidelineReference.mo24840c(obj);
            constraintReferenceM24956d.m24833X(guidelineReference);
        }
        return (GuidelineReference) constraintReferenceM24956d.mo24842d();
    }

    /* JADX INFO: renamed from: m */
    public State m24963m(Dimension dimension) {
        return m24975y(dimension);
    }

    /* JADX INFO: renamed from: n */
    public HelperReference m24964n(Object obj, Helper helper) {
        HelperReference horizontalChainReference;
        if (obj == null) {
            obj = m24947g();
        }
        HelperReference flowReference = (HelperReference) this.f32734d.get(obj);
        if (flowReference == null) {
            switch (helper) {
                case HORIZONTAL_CHAIN:
                    horizontalChainReference = new HorizontalChainReference(this);
                    flowReference = horizontalChainReference;
                    break;
                case VERTICAL_CHAIN:
                    horizontalChainReference = new VerticalChainReference(this);
                    flowReference = horizontalChainReference;
                    break;
                case ALIGN_HORIZONTALLY:
                    horizontalChainReference = new AlignHorizontallyReference(this);
                    flowReference = horizontalChainReference;
                    break;
                case ALIGN_VERTICALLY:
                    horizontalChainReference = new AlignVerticallyReference(this);
                    flowReference = horizontalChainReference;
                    break;
                case BARRIER:
                    horizontalChainReference = new BarrierReference(this);
                    flowReference = horizontalChainReference;
                    break;
                case LAYER:
                default:
                    flowReference = new HelperReference(this, helper);
                    break;
                case HORIZONTAL_FLOW:
                case VERTICAL_FLOW:
                    flowReference = new FlowReference(this, helper);
                    break;
                case GRID:
                case ROW:
                case COLUMN:
                    flowReference = new GridReference(this, helper);
                    break;
            }
            flowReference.mo24840c(obj);
            this.f32734d.put(obj, flowReference);
        }
        return flowReference;
    }

    /* JADX INFO: renamed from: o */
    public HorizontalChainReference m24965o() {
        return (HorizontalChainReference) m24964n(null, Helper.HORIZONTAL_CHAIN);
    }

    /* JADX INFO: renamed from: p */
    public GuidelineReference m24966p(Object obj) {
        return m24962l(obj, 0);
    }

    /* JADX INFO: renamed from: q */
    public boolean m24967q(ConstraintWidget constraintWidget) {
        if (this.f32740j) {
            this.f32739i.clear();
            Iterator it = this.f32738h.iterator();
            while (it.hasNext()) {
                ConstraintWidget constraintWidgetMo24836a = ((Reference) this.f32733c.get(it.next())).mo24836a();
                if (constraintWidgetMo24836a != null) {
                    this.f32739i.add(constraintWidgetMo24836a);
                }
            }
            this.f32740j = false;
        }
        return this.f32739i.contains(constraintWidget);
    }

    /* JADX INFO: renamed from: r */
    public boolean m24968r() {
        return !this.f32732b;
    }

    /* JADX INFO: renamed from: s */
    public void m24969s(Object obj, Object obj2) {
        ConstraintReference constraintReferenceM24956d = m24956d(obj);
        if (constraintReferenceM24956d != null) {
            constraintReferenceM24956d.m24845e0(obj2);
        }
    }

    /* JADX INFO: renamed from: t */
    Reference m24970t(Object obj) {
        return (Reference) this.f32733c.get(obj);
    }

    /* JADX INFO: renamed from: u */
    public void m24971u() {
        Iterator it = this.f32733c.keySet().iterator();
        while (it.hasNext()) {
            ((Reference) this.f32733c.get(it.next())).mo24836a().mo25326x0();
        }
        this.f32733c.clear();
        this.f32733c.put(f32730k, this.f32736f);
        this.f32734d.clear();
        this.f32735e.clear();
        this.f32738h.clear();
        this.f32740j = true;
    }

    /* JADX INFO: renamed from: v */
    public boolean m24972v(int i3) {
        return this.f32736f.m24813C().m24928i(i3);
    }

    /* JADX INFO: renamed from: w */
    public boolean m24973w(int i3) {
        return this.f32736f.m24814E().m24928i(i3);
    }

    /* JADX INFO: renamed from: x */
    public void m24974x(CorePixelDp corePixelDp) {
        this.f32731a = corePixelDp;
    }

    /* JADX INFO: renamed from: y */
    public State m24975y(Dimension dimension) {
        this.f32736f.m24834Y(dimension);
        return this;
    }

    /* JADX INFO: renamed from: z */
    public void m24976z(boolean z2) {
        this.f32732b = !z2;
    }
}
