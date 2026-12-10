package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultItemAnimator extends SimpleItemAnimator {

    /* JADX INFO: renamed from: s */
    private static TimeInterpolator f46495s;

    /* JADX INFO: renamed from: h */
    private ArrayList f46496h = new ArrayList();

    /* JADX INFO: renamed from: i */
    private ArrayList f46497i = new ArrayList();

    /* JADX INFO: renamed from: j */
    private ArrayList f46498j = new ArrayList();

    /* JADX INFO: renamed from: k */
    private ArrayList f46499k = new ArrayList();

    /* JADX INFO: renamed from: l */
    ArrayList f46500l = new ArrayList();

    /* JADX INFO: renamed from: m */
    ArrayList f46501m = new ArrayList();

    /* JADX INFO: renamed from: n */
    ArrayList f46502n = new ArrayList();

    /* JADX INFO: renamed from: o */
    ArrayList f46503o = new ArrayList();

    /* JADX INFO: renamed from: p */
    ArrayList f46504p = new ArrayList();

    /* JADX INFO: renamed from: q */
    ArrayList f46505q = new ArrayList();

    /* JADX INFO: renamed from: r */
    ArrayList f46506r = new ArrayList();

    /* JADX INFO: loaded from: classes10.dex */
    private static class ChangeInfo {

        /* JADX INFO: renamed from: a */
        public RecyclerView.ViewHolder f46535a;

        /* JADX INFO: renamed from: b */
        public RecyclerView.ViewHolder f46536b;

        /* JADX INFO: renamed from: c */
        public int f46537c;

        /* JADX INFO: renamed from: d */
        public int f46538d;

        /* JADX INFO: renamed from: e */
        public int f46539e;

        /* JADX INFO: renamed from: f */
        public int f46540f;

        private ChangeInfo(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
            this.f46535a = viewHolder;
            this.f46536b = viewHolder2;
        }

        ChangeInfo(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i3, int i4, int i5, int i6) {
            this(viewHolder, viewHolder2);
            this.f46537c = i3;
            this.f46538d = i4;
            this.f46539e = i5;
            this.f46540f = i6;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f46535a + ", newHolder=" + this.f46536b + ", fromX=" + this.f46537c + ", fromY=" + this.f46538d + ", toX=" + this.f46539e + ", toY=" + this.f46540f + '}';
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static class MoveInfo {

        /* JADX INFO: renamed from: a */
        public RecyclerView.ViewHolder f46541a;

        /* JADX INFO: renamed from: b */
        public int f46542b;

        /* JADX INFO: renamed from: c */
        public int f46543c;

        /* JADX INFO: renamed from: d */
        public int f46544d;

        /* JADX INFO: renamed from: e */
        public int f46545e;

        MoveInfo(RecyclerView.ViewHolder viewHolder, int i3, int i4, int i5, int i6) {
            this.f46541a = viewHolder;
            this.f46542b = i3;
            this.f46543c = i4;
            this.f46544d = i5;
            this.f46545e = i6;
        }
    }

    /* JADX INFO: renamed from: U */
    private void m39690U(final RecyclerView.ViewHolder viewHolder) {
        final View view = viewHolder.itemView;
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f46505q.add(viewHolder);
        viewPropertyAnimatorAnimate.setDuration(m40016o()).alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                viewPropertyAnimatorAnimate.setListener(null);
                view.setAlpha(1.0f);
                DefaultItemAnimator.this.m40140H(viewHolder);
                DefaultItemAnimator.this.f46505q.remove(viewHolder);
                DefaultItemAnimator.this.m39700W();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                DefaultItemAnimator.this.m40141I(viewHolder);
            }
        }).start();
    }

    /* JADX INFO: renamed from: X */
    private void m39691X(List list, RecyclerView.ViewHolder viewHolder) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ChangeInfo changeInfo = (ChangeInfo) list.get(size);
            if (m39693Z(changeInfo, viewHolder) && changeInfo.f46535a == null && changeInfo.f46536b == null) {
                list.remove(changeInfo);
            }
        }
    }

    /* JADX INFO: renamed from: Y */
    private void m39692Y(ChangeInfo changeInfo) {
        RecyclerView.ViewHolder viewHolder = changeInfo.f46535a;
        if (viewHolder != null) {
            m39693Z(changeInfo, viewHolder);
        }
        RecyclerView.ViewHolder viewHolder2 = changeInfo.f46536b;
        if (viewHolder2 != null) {
            m39693Z(changeInfo, viewHolder2);
        }
    }

    /* JADX INFO: renamed from: Z */
    private boolean m39693Z(ChangeInfo changeInfo, RecyclerView.ViewHolder viewHolder) {
        boolean z2 = false;
        if (changeInfo.f46536b == viewHolder) {
            changeInfo.f46536b = null;
        } else {
            if (changeInfo.f46535a != viewHolder) {
                return false;
            }
            changeInfo.f46535a = null;
            z2 = true;
        }
        viewHolder.itemView.setAlpha(1.0f);
        viewHolder.itemView.setTranslationX(0.0f);
        viewHolder.itemView.setTranslationY(0.0f);
        m40136D(viewHolder, z2);
        return true;
    }

    /* JADX INFO: renamed from: a0 */
    private void m39694a0(RecyclerView.ViewHolder viewHolder) {
        if (f46495s == null) {
            f46495s = new ValueAnimator().getInterpolator();
        }
        viewHolder.itemView.animate().setInterpolator(f46495s);
        mo39702j(viewHolder);
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    /* JADX INFO: renamed from: A */
    public boolean mo39695A(RecyclerView.ViewHolder viewHolder) {
        m39694a0(viewHolder);
        this.f46496h.add(viewHolder);
        return true;
    }

    /* JADX INFO: renamed from: R */
    void m39696R(final RecyclerView.ViewHolder viewHolder) {
        final View view = viewHolder.itemView;
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f46503o.add(viewHolder);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(m40013l()).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                view.setAlpha(1.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                viewPropertyAnimatorAnimate.setListener(null);
                DefaultItemAnimator.this.m40134B(viewHolder);
                DefaultItemAnimator.this.f46503o.remove(viewHolder);
                DefaultItemAnimator.this.m39700W();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                DefaultItemAnimator.this.m40135C(viewHolder);
            }
        }).start();
    }

    /* JADX INFO: renamed from: S */
    void m39697S(final ChangeInfo changeInfo) {
        RecyclerView.ViewHolder viewHolder = changeInfo.f46535a;
        final View view = viewHolder == null ? null : viewHolder.itemView;
        RecyclerView.ViewHolder viewHolder2 = changeInfo.f46536b;
        final View view2 = viewHolder2 != null ? viewHolder2.itemView : null;
        if (view != null) {
            final ViewPropertyAnimator duration = view.animate().setDuration(m40014m());
            this.f46506r.add(changeInfo.f46535a);
            duration.translationX(changeInfo.f46539e - changeInfo.f46537c);
            duration.translationY(changeInfo.f46540f - changeInfo.f46538d);
            duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.7
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    duration.setListener(null);
                    view.setAlpha(1.0f);
                    view.setTranslationX(0.0f);
                    view.setTranslationY(0.0f);
                    DefaultItemAnimator.this.m40136D(changeInfo.f46535a, true);
                    DefaultItemAnimator.this.f46506r.remove(changeInfo.f46535a);
                    DefaultItemAnimator.this.m39700W();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    DefaultItemAnimator.this.m40137E(changeInfo.f46535a, true);
                }
            }).start();
        }
        if (view2 != null) {
            final ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.f46506r.add(changeInfo.f46536b);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(m40014m()).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.8
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    viewPropertyAnimatorAnimate.setListener(null);
                    view2.setAlpha(1.0f);
                    view2.setTranslationX(0.0f);
                    view2.setTranslationY(0.0f);
                    DefaultItemAnimator.this.m40136D(changeInfo.f46536b, false);
                    DefaultItemAnimator.this.f46506r.remove(changeInfo.f46536b);
                    DefaultItemAnimator.this.m39700W();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    DefaultItemAnimator.this.m40137E(changeInfo.f46536b, false);
                }
            }).start();
        }
    }

    /* JADX INFO: renamed from: T */
    void m39698T(final RecyclerView.ViewHolder viewHolder, int i3, int i4, int i5, int i6) {
        final View view = viewHolder.itemView;
        final int i7 = i5 - i3;
        final int i8 = i6 - i4;
        if (i7 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i8 != 0) {
            view.animate().translationY(0.0f);
        }
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f46504p.add(viewHolder);
        viewPropertyAnimatorAnimate.setDuration(m40015n()).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                if (i7 != 0) {
                    view.setTranslationX(0.0f);
                }
                if (i8 != 0) {
                    view.setTranslationY(0.0f);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                viewPropertyAnimatorAnimate.setListener(null);
                DefaultItemAnimator.this.m40138F(viewHolder);
                DefaultItemAnimator.this.f46504p.remove(viewHolder);
                DefaultItemAnimator.this.m39700W();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                DefaultItemAnimator.this.m40139G(viewHolder);
            }
        }).start();
    }

    /* JADX INFO: renamed from: V */
    void m39699V(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ((RecyclerView.ViewHolder) list.get(size)).itemView.animate().cancel();
        }
    }

    /* JADX INFO: renamed from: W */
    void m39700W() {
        if (mo39704p()) {
            return;
        }
        m40012i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* JADX INFO: renamed from: g */
    public boolean mo39701g(RecyclerView.ViewHolder viewHolder, List list) {
        return !list.isEmpty() || super.mo39701g(viewHolder, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* JADX INFO: renamed from: j */
    public void mo39702j(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        view.animate().cancel();
        int size = this.f46498j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((MoveInfo) this.f46498j.get(size)).f46541a == viewHolder) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                m40138F(viewHolder);
                this.f46498j.remove(size);
            }
        }
        m39691X(this.f46499k, viewHolder);
        if (this.f46496h.remove(viewHolder)) {
            view.setAlpha(1.0f);
            m40140H(viewHolder);
        }
        if (this.f46497i.remove(viewHolder)) {
            view.setAlpha(1.0f);
            m40134B(viewHolder);
        }
        for (int size2 = this.f46502n.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList = (ArrayList) this.f46502n.get(size2);
            m39691X(arrayList, viewHolder);
            if (arrayList.isEmpty()) {
                this.f46502n.remove(size2);
            }
        }
        for (int size3 = this.f46501m.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList2 = (ArrayList) this.f46501m.get(size3);
            for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
                if (((MoveInfo) arrayList2.get(size4)).f46541a == viewHolder) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    m40138F(viewHolder);
                    arrayList2.remove(size4);
                    if (!arrayList2.isEmpty()) {
                        break;
                    }
                    this.f46501m.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = this.f46500l.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList3 = (ArrayList) this.f46500l.get(size5);
            if (arrayList3.remove(viewHolder)) {
                view.setAlpha(1.0f);
                m40134B(viewHolder);
                if (arrayList3.isEmpty()) {
                    this.f46500l.remove(size5);
                }
            }
        }
        this.f46505q.remove(viewHolder);
        this.f46503o.remove(viewHolder);
        this.f46506r.remove(viewHolder);
        this.f46504p.remove(viewHolder);
        m39700W();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* JADX INFO: renamed from: k */
    public void mo39703k() {
        int size = this.f46498j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            MoveInfo moveInfo = (MoveInfo) this.f46498j.get(size);
            View view = moveInfo.f46541a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            m40138F(moveInfo.f46541a);
            this.f46498j.remove(size);
        }
        for (int size2 = this.f46496h.size() - 1; size2 >= 0; size2--) {
            m40140H((RecyclerView.ViewHolder) this.f46496h.get(size2));
            this.f46496h.remove(size2);
        }
        int size3 = this.f46497i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) this.f46497i.get(size3);
            viewHolder.itemView.setAlpha(1.0f);
            m40134B(viewHolder);
            this.f46497i.remove(size3);
        }
        for (int size4 = this.f46499k.size() - 1; size4 >= 0; size4--) {
            m39692Y((ChangeInfo) this.f46499k.get(size4));
        }
        this.f46499k.clear();
        if (mo39704p()) {
            for (int size5 = this.f46501m.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList = (ArrayList) this.f46501m.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    MoveInfo moveInfo2 = (MoveInfo) arrayList.get(size6);
                    View view2 = moveInfo2.f46541a.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    m40138F(moveInfo2.f46541a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f46501m.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f46500l.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList2 = (ArrayList) this.f46500l.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.ViewHolder viewHolder2 = (RecyclerView.ViewHolder) arrayList2.get(size8);
                    viewHolder2.itemView.setAlpha(1.0f);
                    m40134B(viewHolder2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f46500l.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f46502n.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList3 = (ArrayList) this.f46502n.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    m39692Y((ChangeInfo) arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f46502n.remove(arrayList3);
                    }
                }
            }
            m39699V(this.f46505q);
            m39699V(this.f46504p);
            m39699V(this.f46503o);
            m39699V(this.f46506r);
            m40012i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* JADX INFO: renamed from: p */
    public boolean mo39704p() {
        return (this.f46497i.isEmpty() && this.f46499k.isEmpty() && this.f46498j.isEmpty() && this.f46496h.isEmpty() && this.f46504p.isEmpty() && this.f46505q.isEmpty() && this.f46503o.isEmpty() && this.f46506r.isEmpty() && this.f46501m.isEmpty() && this.f46500l.isEmpty() && this.f46502n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* JADX INFO: renamed from: v */
    public void mo39705v() {
        boolean zIsEmpty = this.f46496h.isEmpty();
        boolean zIsEmpty2 = this.f46498j.isEmpty();
        boolean zIsEmpty3 = this.f46499k.isEmpty();
        boolean zIsEmpty4 = this.f46497i.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        Iterator it = this.f46496h.iterator();
        while (it.hasNext()) {
            m39690U((RecyclerView.ViewHolder) it.next());
        }
        this.f46496h.clear();
        if (!zIsEmpty2) {
            final ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f46498j);
            this.f46501m.add(arrayList);
            this.f46498j.clear();
            Runnable runnable = new Runnable() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.1
                @Override // java.lang.Runnable
                public void run() {
                    for (MoveInfo moveInfo : arrayList) {
                        DefaultItemAnimator.this.m39698T(moveInfo.f46541a, moveInfo.f46542b, moveInfo.f46543c, moveInfo.f46544d, moveInfo.f46545e);
                    }
                    arrayList.clear();
                    DefaultItemAnimator.this.f46501m.remove(arrayList);
                }
            };
            if (zIsEmpty) {
                runnable.run();
            } else {
                ViewCompat.m27942o0(((MoveInfo) arrayList.get(0)).f46541a.itemView, runnable, m40016o());
            }
        }
        if (!zIsEmpty3) {
            final ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(this.f46499k);
            this.f46502n.add(arrayList2);
            this.f46499k.clear();
            Runnable runnable2 = new Runnable() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.2
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        DefaultItemAnimator.this.m39697S((ChangeInfo) it2.next());
                    }
                    arrayList2.clear();
                    DefaultItemAnimator.this.f46502n.remove(arrayList2);
                }
            };
            if (zIsEmpty) {
                runnable2.run();
            } else {
                ViewCompat.m27942o0(((ChangeInfo) arrayList2.get(0)).f46535a.itemView, runnable2, m40016o());
            }
        }
        if (zIsEmpty4) {
            return;
        }
        final ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(this.f46497i);
        this.f46500l.add(arrayList3);
        this.f46497i.clear();
        Runnable runnable3 = new Runnable() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.3
            @Override // java.lang.Runnable
            public void run() {
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    DefaultItemAnimator.this.m39696R((RecyclerView.ViewHolder) it2.next());
                }
                arrayList3.clear();
                DefaultItemAnimator.this.f46500l.remove(arrayList3);
            }
        };
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            runnable3.run();
        } else {
            ViewCompat.m27942o0(((RecyclerView.ViewHolder) arrayList3.get(0)).itemView, runnable3, (!zIsEmpty ? m40016o() : 0L) + Math.max(!zIsEmpty2 ? m40015n() : 0L, zIsEmpty3 ? 0L : m40014m()));
        }
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    /* JADX INFO: renamed from: x */
    public boolean mo39706x(RecyclerView.ViewHolder viewHolder) {
        m39694a0(viewHolder);
        viewHolder.itemView.setAlpha(0.0f);
        this.f46497i.add(viewHolder);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    /* JADX INFO: renamed from: y */
    public boolean mo39707y(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i3, int i4, int i5, int i6) {
        if (viewHolder == viewHolder2) {
            return mo39708z(viewHolder, i3, i4, i5, i6);
        }
        float translationX = viewHolder.itemView.getTranslationX();
        float translationY = viewHolder.itemView.getTranslationY();
        float alpha = viewHolder.itemView.getAlpha();
        m39694a0(viewHolder);
        int i7 = (int) ((i5 - i3) - translationX);
        int i8 = (int) ((i6 - i4) - translationY);
        viewHolder.itemView.setTranslationX(translationX);
        viewHolder.itemView.setTranslationY(translationY);
        viewHolder.itemView.setAlpha(alpha);
        if (viewHolder2 != null) {
            m39694a0(viewHolder2);
            viewHolder2.itemView.setTranslationX(-i7);
            viewHolder2.itemView.setTranslationY(-i8);
            viewHolder2.itemView.setAlpha(0.0f);
        }
        this.f46499k.add(new ChangeInfo(viewHolder, viewHolder2, i3, i4, i5, i6));
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    /* JADX INFO: renamed from: z */
    public boolean mo39708z(RecyclerView.ViewHolder viewHolder, int i3, int i4, int i5, int i6) {
        View view = viewHolder.itemView;
        int translationX = i3 + ((int) view.getTranslationX());
        int translationY = i4 + ((int) viewHolder.itemView.getTranslationY());
        m39694a0(viewHolder);
        int i7 = i5 - translationX;
        int i8 = i6 - translationY;
        if (i7 == 0 && i8 == 0) {
            m40138F(viewHolder);
            return false;
        }
        if (i7 != 0) {
            view.setTranslationX(-i7);
        }
        if (i8 != 0) {
            view.setTranslationY(-i8);
        }
        this.f46498j.add(new MoveInfo(viewHolder, translationX, translationY, i5, i6));
        return true;
    }
}
