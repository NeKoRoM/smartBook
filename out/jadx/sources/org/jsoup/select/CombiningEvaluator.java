package org.jsoup.select;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Element;

/* JADX INFO: loaded from: classes7.dex */
public abstract class CombiningEvaluator extends Evaluator {

    /* JADX INFO: renamed from: e */
    private static final Comparator f186934e = new Comparator() { // from class: org.jsoup.select.c
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return CombiningEvaluator.m164747h((Evaluator) obj, (Evaluator) obj2);
        }
    };

    /* JADX INFO: renamed from: a */
    final ArrayList f186935a;

    /* JADX INFO: renamed from: b */
    final ArrayList f186936b;

    /* JADX INFO: renamed from: c */
    int f186937c;

    /* JADX INFO: renamed from: d */
    int f186938d;

    /* JADX INFO: loaded from: classes2.dex */
    public static final class And extends CombiningEvaluator {
        And(Collection collection) {
            super(collection);
        }

        And(Evaluator... evaluatorArr) {
            this(Arrays.asList(evaluatorArr));
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            for (int i3 = 0; i3 < this.f186937c; i3++) {
                if (!((Evaluator) this.f186936b.get(i3)).m164764d(element, element2)) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return StringUtil.m164124j(this.f186935a, "");
        }
    }

    /* JADX INFO: renamed from: org.jsoup.select.CombiningEvaluator$Or */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C25917Or extends CombiningEvaluator {
        C25917Or() {
        }

        C25917Or(Collection collection) {
            if (this.f186937c > 1) {
                this.f186935a.add(new And(collection));
            } else {
                this.f186935a.addAll(collection);
            }
            m164752k();
        }

        C25917Or(Evaluator... evaluatorArr) {
            this(Arrays.asList(evaluatorArr));
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            for (int i3 = 0; i3 < this.f186937c; i3++) {
                if (((Evaluator) this.f186936b.get(i3)).m164764d(element, element2)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: l */
        public void m164754l(Evaluator evaluator) {
            this.f186935a.add(evaluator);
            m164752k();
        }

        public String toString() {
            return StringUtil.m164124j(this.f186935a, ", ");
        }
    }

    CombiningEvaluator() {
        this.f186937c = 0;
        this.f186938d = 0;
        this.f186935a = new ArrayList();
        this.f186936b = new ArrayList();
    }

    CombiningEvaluator(Collection collection) {
        this();
        this.f186935a.addAll(collection);
        m164752k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static /* synthetic */ int m164747h(Evaluator evaluator, Evaluator evaluator2) {
        return evaluator.mo164748c() - evaluator2.mo164748c();
    }

    @Override // org.jsoup.select.Evaluator
    /* JADX INFO: renamed from: c */
    protected int mo164748c() {
        return this.f186938d;
    }

    @Override // org.jsoup.select.Evaluator
    /* JADX INFO: renamed from: f */
    protected void mo164749f() {
        Iterator it = this.f186935a.iterator();
        while (it.hasNext()) {
            ((Evaluator) it.next()).mo164749f();
        }
        super.mo164749f();
    }

    /* JADX INFO: renamed from: i */
    void m164750i(Evaluator evaluator) {
        this.f186935a.set(this.f186937c - 1, evaluator);
        m164752k();
    }

    /* JADX INFO: renamed from: j */
    Evaluator m164751j() {
        int i3 = this.f186937c;
        if (i3 > 0) {
            return (Evaluator) this.f186935a.get(i3 - 1);
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    void m164752k() {
        this.f186937c = this.f186935a.size();
        this.f186938d = 0;
        Iterator it = this.f186935a.iterator();
        while (it.hasNext()) {
            this.f186938d += ((Evaluator) it.next()).mo164748c();
        }
        this.f186936b.clear();
        this.f186936b.addAll(this.f186935a);
        Collections.sort(this.f186936b, f186934e);
    }
}
