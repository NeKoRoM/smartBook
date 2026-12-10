package org.jsoup.select;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.function.Supplier;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.NodeIterator;

/* JADX INFO: loaded from: classes7.dex */
abstract class StructuralEvaluator extends Evaluator {

    /* JADX INFO: renamed from: a */
    final Evaluator f186974a;

    /* JADX INFO: renamed from: b */
    final ThreadLocal f186975b = ThreadLocal.withInitial(new Supplier() { // from class: org.jsoup.select.h
        @Override // java.util.function.Supplier
        public final Object get() {
            return new IdentityHashMap();
        }
    });

    /* JADX INFO: loaded from: classes4.dex */
    static class Has extends StructuralEvaluator {

        /* JADX INFO: renamed from: c */
        static final ThreadLocal f186976c = ThreadLocal.withInitial(new Supplier() { // from class: org.jsoup.select.i
            @Override // java.util.function.Supplier
            public final Object get() {
                return StructuralEvaluator.Has.m164796i();
            }
        });

        public Has(Evaluator evaluator) {
            super(evaluator);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static /* synthetic */ NodeIterator m164796i() {
            return new NodeIterator(new Element("html"), Element.class);
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return this.f186974a.mo164748c() * 10;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            NodeIterator nodeIterator = (NodeIterator) f186976c.get();
            nodeIterator.m164366d(element2);
            while (nodeIterator.hasNext()) {
                Element element3 = (Element) nodeIterator.next();
                if (element3 != element2 && this.f186974a.m164764d(element2, element3)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format(":has(%s)", this.f186974a);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Deprecated
    static class ImmediateParent extends StructuralEvaluator {
        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return this.f186974a.mo164748c() + 1;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            Element elementMo164256L;
            return (element == element2 || (elementMo164256L = element2.mo164256L()) == null || !m164794g(element, elementMo164256L)) ? false : true;
        }

        public String toString() {
            return String.format("%s > ", this.f186974a);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class ImmediateParentRun extends Evaluator {

        /* JADX INFO: renamed from: a */
        final ArrayList f186977a;

        /* JADX INFO: renamed from: b */
        int f186978b;

        public ImmediateParentRun(Evaluator evaluator) {
            ArrayList arrayList = new ArrayList();
            this.f186977a = arrayList;
            this.f186978b = 2;
            arrayList.add(evaluator);
            this.f186978b += evaluator.mo164748c();
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return this.f186978b;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            if (element2 == element) {
                return false;
            }
            for (int size = this.f186977a.size() - 1; size >= 0; size--) {
                if (element2 == null || !((Evaluator) this.f186977a.get(size)).m164764d(element, element2)) {
                    return false;
                }
                element2 = element2.mo164256L();
            }
            return true;
        }

        /* JADX INFO: renamed from: g */
        void m164797g(Evaluator evaluator) {
            this.f186977a.add(evaluator);
            this.f186978b += evaluator.mo164748c();
        }

        public String toString() {
            return StringUtil.m164124j(this.f186977a, " > ");
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static class ImmediatePreviousSibling extends StructuralEvaluator {
        public ImmediatePreviousSibling(Evaluator evaluator) {
            super(evaluator);
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return this.f186974a.mo164748c() + 2;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            Element elementM164265Y0;
            return (element == element2 || (elementM164265Y0 = element2.m164265Y0()) == null || !m164794g(element, elementM164265Y0)) ? false : true;
        }

        public String toString() {
            return String.format("%s + ", this.f186974a);
        }
    }

    /* JADX INFO: renamed from: org.jsoup.select.StructuralEvaluator$Is */
    /* JADX INFO: loaded from: classes6.dex */
    static class C25919Is extends StructuralEvaluator {
        public C25919Is(Evaluator evaluator) {
            super(evaluator);
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return this.f186974a.mo164748c() + 2;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return this.f186974a.m164764d(element, element2);
        }

        public String toString() {
            return String.format(":is(%s)", this.f186974a);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class Not extends StructuralEvaluator {
        public Not(Evaluator evaluator) {
            super(evaluator);
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return this.f186974a.mo164748c() + 2;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return !m164794g(element, element2);
        }

        public String toString() {
            return String.format(":not(%s)", this.f186974a);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Parent extends StructuralEvaluator {
        public Parent(Evaluator evaluator) {
            super(evaluator);
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return this.f186974a.mo164748c() * 2;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            if (element == element2) {
                return false;
            }
            for (Element elementMo164256L = element2.mo164256L(); elementMo164256L != null; elementMo164256L = elementMo164256L.mo164256L()) {
                if (m164794g(element, elementMo164256L)) {
                    return true;
                }
                if (elementMo164256L == element) {
                    break;
                }
            }
            return false;
        }

        public String toString() {
            return String.format("%s ", this.f186974a);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class PreviousSibling extends StructuralEvaluator {
        public PreviousSibling(Evaluator evaluator) {
            super(evaluator);
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return this.f186974a.mo164748c() * 3;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            if (element == element2) {
                return false;
            }
            for (Element elementM164244A0 = element2.m164244A0(); elementM164244A0 != null && elementM164244A0 != element2; elementM164244A0 = elementM164244A0.m164258Q0()) {
                if (m164794g(element, elementM164244A0)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format("%s ~ ", this.f186974a);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static class Root extends Evaluator {
        Root() {
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return 1;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return element == element2;
        }

        public String toString() {
            return "";
        }
    }

    public StructuralEvaluator(Evaluator evaluator) {
        this.f186974a = evaluator;
    }

    @Override // org.jsoup.select.Evaluator
    /* JADX INFO: renamed from: f */
    protected void mo164749f() {
        ((IdentityHashMap) this.f186975b.get()).clear();
        super.mo164749f();
    }

    /* JADX INFO: renamed from: g */
    boolean m164794g(Element element, Element element2) {
        IdentityHashMap identityHashMap = (IdentityHashMap) this.f186975b.get();
        IdentityHashMap identityHashMap2 = (IdentityHashMap) identityHashMap.get(element);
        if (identityHashMap2 == null) {
            identityHashMap2 = new IdentityHashMap();
            identityHashMap.put(element, identityHashMap2);
        }
        Boolean boolValueOf = (Boolean) identityHashMap2.get(element2);
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(this.f186974a.m164764d(element, element2));
            identityHashMap2.put(element2, boolValueOf);
        }
        return boolValueOf.booleanValue();
    }
}
