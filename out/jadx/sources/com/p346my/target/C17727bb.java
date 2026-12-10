package com.p346my.target;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.json.C13467f5;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.my.target.bb */
/* JADX INFO: loaded from: classes8.dex */
public final class C17727bb implements InterfaceC17873k2 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f127896a;

    /* JADX INFO: renamed from: b */
    public final C18124y8 f127897b;

    /* JADX INFO: renamed from: c */
    public final float f127898c;

    /* JADX INFO: renamed from: d */
    public final boolean f127899d;

    /* JADX INFO: renamed from: h */
    public WeakReference f127903h;

    /* JADX INFO: renamed from: i */
    public WeakReference f127904i;

    /* JADX INFO: renamed from: j */
    public a f127905j;

    /* JADX INFO: renamed from: f */
    public boolean f127901f = false;

    /* JADX INFO: renamed from: g */
    public boolean f127902g = false;

    /* JADX INFO: renamed from: e */
    public final Runnable f127900e = new Runnable() { // from class: com.my.target.mb
        @Override // java.lang.Runnable
        public final void run() {
            this.f128547b.m116534b();
        }
    };

    /* JADX INFO: renamed from: com.my.target.bb$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public void mo116421a() {
        }

        /* JADX INFO: renamed from: a */
        public void mo116538a(boolean z2) {
        }
    }

    public C17727bb(C18110xa c18110xa, C17762da c17762da, boolean z2) {
        float fM118257b = c18110xa.m118257b();
        this.f127897b = fM118257b == 1.0f ? C18124y8.f129618d : C18124y8.m118361a((int) (fM118257b * 1000.0f));
        this.f127896a = new ArrayList();
        m116531a(c18110xa, c17762da);
        this.f127898c = c18110xa.m118259c() * 100.0f;
        this.f127899d = z2;
    }

    /* JADX INFO: renamed from: a */
    public static float m116524a(View view) {
        if (view != null && view.getParent() != null && view.getWindowVisibility() == 0 && view.getVisibility() == 0 && view.getAlpha() >= 0.5f) {
            int width = view.getWidth();
            int height = view.getHeight();
            if (height > 0 && width > 0) {
                Rect rect = new Rect();
                if (view.getGlobalVisibleRect(rect)) {
                    return (rect.width() * rect.height()) / ((width * height) / 100.0f);
                }
            }
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: a */
    public static C17727bb m116525a(C18110xa c18110xa, C17762da c17762da, boolean z2) {
        return new C17727bb(c18110xa, c17762da, z2);
    }

    /* JADX INFO: renamed from: b */
    public static C17727bb m116526b(C18110xa c18110xa, C17762da c17762da) {
        return new C17727bb(c18110xa, c17762da, true);
    }

    @Override // com.p346my.target.InterfaceC17873k2
    /* JADX INFO: renamed from: a */
    public a mo116527a() {
        return this.f127905j;
    }

    /* JADX INFO: renamed from: a */
    public void m116528a(ViewGroup viewGroup) {
        m116536c();
        try {
            C17763db c17763db = new C17763db(viewGroup.getContext());
            C17881ka.m117172b(c17763db, "viewability_view");
            viewGroup.addView(c17763db);
            AbstractC17864ja.m117089b("ViewabilityTracker", "help view added");
            c17763db.setStateChangedListener(new C17763db.a() { // from class: com.my.target.lb
                @Override // com.p346my.target.C17763db.a
                /* JADX INFO: renamed from: a */
                public final void mo116697a(boolean z2) {
                    this.f128486a.m116532a(z2);
                }
            });
            this.f127904i = new WeakReference(c17763db);
        } catch (Throwable th) {
            AbstractC17864ja.m117091c("ViewabilityTracker", "Unable to add Viewability View - " + th.getMessage());
            this.f127904i = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m116529a(a aVar) {
        this.f127905j = aVar;
    }

    @Override // com.p346my.target.InterfaceC17873k2
    /* JADX INFO: renamed from: a */
    public void mo116530a(AbstractC17796fa abstractC17796fa) {
        for (int size = this.f127896a.size() - 1; size >= 0; size--) {
            if (this.f127896a.get(size) == abstractC17796fa) {
                this.f127896a.remove(size);
                break;
            }
        }
        if (this.f127896a.isEmpty() && this.f127899d) {
            AbstractC17864ja.m117089b("ViewabilityTracker", "statTrackers are empty and shouldStopOnShow = true, stop tracking");
            m116537d();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m116531a(C18110xa c18110xa, C17762da c17762da) {
        long jM118255a = (long) (c18110xa.m118255a() * 1000.0f);
        ArrayList arrayListM116690b = c17762da.m116690b("viewabilityDuration");
        AbstractC17864ja.m117089b("ViewabilityTracker", "ViewabilityDuration stats count = " + arrayListM116690b.size());
        if (!arrayListM116690b.isEmpty()) {
            this.f127896a.add(C18142za.m118415a(this, arrayListM116690b, jM118255a));
        }
        ArrayList arrayListM116690b2 = c17762da.m116690b(C13467f5.f100134u);
        AbstractC17864ja.m117089b("ViewabilityTracker", "Show stats count = " + arrayListM116690b2.size());
        this.f127896a.add(C17961o9.m117557a(this, arrayListM116690b2, jM118255a, c17762da));
        ArrayList arrayListM116690b3 = c17762da.m116690b("viewin");
        AbstractC17864ja.m117089b("ViewabilityTracker", "View In stats count = " + arrayListM116690b2.size());
        this.f127896a.add(C18094wa.m118188a(this, arrayListM116690b3));
        ArrayList arrayListM116690b4 = c17762da.m116690b("render");
        ArrayList arrayListM116690b5 = c17762da.m116690b("viewabilityMeasurable");
        AbstractC17864ja.m117089b("ViewabilityTracker", "Render stats count = " + arrayListM116690b4.size());
        AbstractC17864ja.m117089b("ViewabilityTracker", "ViewabilityMeasurable stats count = " + arrayListM116690b5.size());
        this.f127896a.add(C18108x8.m118251a(this, arrayListM116690b4, arrayListM116690b5));
    }

    /* JADX INFO: renamed from: a */
    public void m116532a(boolean z2) {
        WeakReference weakReference = this.f127904i;
        C17763db c17763db = weakReference == null ? null : (C17763db) weakReference.get();
        if (c17763db == null) {
            AbstractC17864ja.m117089b("ViewabilityTracker", "help view is null");
        } else {
            ViewParent parent = c17763db.getParent();
            WeakReference weakReference2 = this.f127903h;
            View view = weakReference2 == null ? null : (View) weakReference2.get();
            if (parent != null && parent == view) {
                AbstractC17864ja.m117089b("ViewabilityTracker", "onViewVisibilityChanged = " + z2);
                if (!z2) {
                    this.f127897b.m118365b(this.f127900e);
                    m116533a(false, 0.0f, view);
                    return;
                } else {
                    m116534b();
                    if (this.f127901f) {
                        this.f127897b.m118363a(this.f127900e);
                        return;
                    }
                    return;
                }
            }
            AbstractC17864ja.m117089b("ViewabilityTracker", "onStateChanged viewParent is null or not equals to rootView");
            c17763db.setStateChangedListener(null);
            this.f127904i.clear();
        }
        this.f127904i = null;
    }

    /* JADX INFO: renamed from: a */
    public void m116533a(boolean z2, float f3, View view) {
        boolean z3 = this.f127902g;
        for (int size = this.f127896a.size() - 1; size >= 0; size--) {
            ((AbstractC17796fa) this.f127896a.get(size)).mo116804a(z2, f3, view);
        }
        if (z3 == z2) {
            return;
        }
        this.f127902g = this.f127901f && z2;
        a aVar = this.f127905j;
        if (aVar != null) {
            aVar.mo116538a(z2);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m116534b() {
        WeakReference weakReference = this.f127903h;
        View view = weakReference == null ? null : (View) weakReference.get();
        if (view == null) {
            AbstractC17864ja.m117089b("ViewabilityTracker", "Tracking view disappeared");
            m116537d();
            return;
        }
        float fM116524a = m116524a(view);
        boolean z2 = AbstractC18020s1.m117868a(fM116524a, this.f127898c) != -1;
        AbstractC17864ja.m117089b("ViewabilityTracker", "View visibility " + fM116524a + "% (isVisible = " + z2 + ")");
        m116533a(z2, fM116524a, view);
    }

    /* JADX INFO: renamed from: b */
    public void m116535b(View view) {
        if (this.f127901f) {
            return;
        }
        if (this.f127896a.isEmpty() && this.f127899d) {
            return;
        }
        AbstractC17864ja.m117089b("ViewabilityTracker", "start tracking");
        this.f127901f = true;
        this.f127903h = new WeakReference(view);
        for (int size = this.f127896a.size() - 1; size >= 0; size--) {
            ((AbstractC17796fa) this.f127896a.get(size)).mo116803a(view);
        }
        m116534b();
        if (this.f127901f) {
            this.f127897b.m118363a(this.f127900e);
            if (view instanceof ViewGroup) {
                m116528a((ViewGroup) view);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m116536c() {
        WeakReference weakReference = this.f127904i;
        C17763db c17763db = weakReference == null ? null : (C17763db) weakReference.get();
        this.f127904i = null;
        if (c17763db == null) {
            return;
        }
        c17763db.setStateChangedListener(null);
        ViewParent parent = c17763db.getParent();
        if (parent == null) {
            return;
        }
        ((ViewGroup) parent).removeView(c17763db);
        AbstractC17864ja.m117089b("ViewabilityTracker", "help view removed");
    }

    /* JADX INFO: renamed from: d */
    public void m116537d() {
        if (this.f127901f) {
            this.f127901f = false;
            AbstractC17864ja.m117089b("ViewabilityTracker", "stop tracking");
            m116536c();
            this.f127897b.m118365b(this.f127900e);
            this.f127902g = false;
            this.f127903h = null;
            for (int size = this.f127896a.size() - 1; size >= 0; size--) {
                ((AbstractC17796fa) this.f127896a.get(size)).mo116806c();
            }
        }
    }
}
