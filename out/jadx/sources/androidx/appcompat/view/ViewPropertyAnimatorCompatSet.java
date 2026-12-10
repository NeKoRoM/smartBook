package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListener;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@RestrictTo
public class ViewPropertyAnimatorCompatSet {

    /* JADX INFO: renamed from: c */
    private Interpolator f2644c;

    /* JADX INFO: renamed from: d */
    ViewPropertyAnimatorListener f2645d;

    /* JADX INFO: renamed from: e */
    private boolean f2646e;

    /* JADX INFO: renamed from: b */
    private long f2643b = -1;

    /* JADX INFO: renamed from: f */
    private final ViewPropertyAnimatorListenerAdapter f2647f = new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.view.ViewPropertyAnimatorCompatSet.1

        /* JADX INFO: renamed from: a */
        private boolean f2648a = false;

        /* JADX INFO: renamed from: b */
        private int f2649b = 0;

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        /* JADX INFO: renamed from: b */
        public void mo724b(View view) {
            int i3 = this.f2649b + 1;
            this.f2649b = i3;
            if (i3 == ViewPropertyAnimatorCompatSet.this.f2642a.size()) {
                ViewPropertyAnimatorListener viewPropertyAnimatorListener = ViewPropertyAnimatorCompatSet.this.f2645d;
                if (viewPropertyAnimatorListener != null) {
                    viewPropertyAnimatorListener.mo724b(null);
                }
                m999d();
            }
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        /* JADX INFO: renamed from: c */
        public void mo725c(View view) {
            if (this.f2648a) {
                return;
            }
            this.f2648a = true;
            ViewPropertyAnimatorListener viewPropertyAnimatorListener = ViewPropertyAnimatorCompatSet.this.f2645d;
            if (viewPropertyAnimatorListener != null) {
                viewPropertyAnimatorListener.mo725c(null);
            }
        }

        /* JADX INFO: renamed from: d */
        void m999d() {
            this.f2649b = 0;
            this.f2648a = false;
            ViewPropertyAnimatorCompatSet.this.m992b();
        }
    };

    /* JADX INFO: renamed from: a */
    final ArrayList f2642a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public void m991a() {
        if (this.f2646e) {
            Iterator it = this.f2642a.iterator();
            while (it.hasNext()) {
                ((ViewPropertyAnimatorCompat) it.next()).m28125c();
            }
            this.f2646e = false;
        }
    }

    /* JADX INFO: renamed from: b */
    void m992b() {
        this.f2646e = false;
    }

    /* JADX INFO: renamed from: c */
    public ViewPropertyAnimatorCompatSet m993c(ViewPropertyAnimatorCompat viewPropertyAnimatorCompat) {
        if (!this.f2646e) {
            this.f2642a.add(viewPropertyAnimatorCompat);
        }
        return this;
    }

    /* JADX INFO: renamed from: d */
    public ViewPropertyAnimatorCompatSet m994d(ViewPropertyAnimatorCompat viewPropertyAnimatorCompat, ViewPropertyAnimatorCompat viewPropertyAnimatorCompat2) {
        this.f2642a.add(viewPropertyAnimatorCompat);
        viewPropertyAnimatorCompat2.m28130j(viewPropertyAnimatorCompat.m28126d());
        this.f2642a.add(viewPropertyAnimatorCompat2);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public ViewPropertyAnimatorCompatSet m995e(long j3) {
        if (!this.f2646e) {
            this.f2643b = j3;
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public ViewPropertyAnimatorCompatSet m996f(Interpolator interpolator) {
        if (!this.f2646e) {
            this.f2644c = interpolator;
        }
        return this;
    }

    /* JADX INFO: renamed from: g */
    public ViewPropertyAnimatorCompatSet m997g(ViewPropertyAnimatorListener viewPropertyAnimatorListener) {
        if (!this.f2646e) {
            this.f2645d = viewPropertyAnimatorListener;
        }
        return this;
    }

    /* JADX INFO: renamed from: h */
    public void m998h() {
        if (this.f2646e) {
            return;
        }
        for (ViewPropertyAnimatorCompat viewPropertyAnimatorCompat : this.f2642a) {
            long j3 = this.f2643b;
            if (j3 >= 0) {
                viewPropertyAnimatorCompat.m28127f(j3);
            }
            Interpolator interpolator = this.f2644c;
            if (interpolator != null) {
                viewPropertyAnimatorCompat.m28128g(interpolator);
            }
            if (this.f2645d != null) {
                viewPropertyAnimatorCompat.m28129h(this.f2647f);
            }
            viewPropertyAnimatorCompat.m28132l();
        }
        this.f2646e = true;
    }
}
