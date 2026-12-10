package com.p346my.target;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.my.target.ya */
/* JADX INFO: loaded from: classes8.dex */
public final class C18126ya {

    /* JADX INFO: renamed from: b */
    public long f129626b;

    /* JADX INFO: renamed from: d */
    public final ArrayList f129628d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f129629e;

    /* JADX INFO: renamed from: g */
    public WeakReference f129631g;

    /* JADX INFO: renamed from: a */
    public boolean f129625a = false;

    /* JADX INFO: renamed from: c */
    public final C18124y8 f129627c = C18124y8.f129618d;

    /* JADX INFO: renamed from: f */
    public final Runnable f129630f = new Runnable() { // from class: com.my.target.of
        @Override // java.lang.Runnable
        public final void run() {
            this.f128772b.m118372a();
        }
    };

    public C18126ya(ArrayList arrayList, ArrayList arrayList2) {
        this.f129629e = arrayList2;
        this.f129628d = arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static C18126ya m118371a(C17762da c17762da) {
        return new C18126ya(c17762da.m116689b(1), c17762da.m116682a(1));
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m118372a() {
        m118374a((SystemClock.elapsedRealtime() - this.f129626b) / 1000.0f);
    }

    /* JADX INFO: renamed from: a */
    public final void m118373a(double d3, float f3, Context context) {
        if (this.f129628d.isEmpty() && this.f129629e.isEmpty()) {
            return;
        }
        if (context == null) {
            Iterator it = this.f129629e.iterator();
            while (it.hasNext()) {
                ((C17700a6) it.next()).m116428a(-1.0f);
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (this.f129628d.isEmpty()) {
                break;
            }
            int size = this.f129628d.size() - 1;
            if (AbstractC18020s1.m117868a(((C18059u7) this.f129628d.get(size)).m118037f(), f3) == 1) {
                break;
            }
            C18059u7 c18059u7 = (C18059u7) this.f129628d.remove(size);
            int i3 = c18059u7.f127857d;
            boolean zM118038g = c18059u7.m118038g();
            boolean z2 = ((double) i3) <= d3;
            if ((z2 && zM118038g) || (!z2 && !zM118038g)) {
                arrayList.add(c18059u7);
            }
        }
        Iterator it2 = this.f129629e.iterator();
        while (it2.hasNext()) {
            C17700a6 c17700a6 = (C17700a6) it2.next();
            int i4 = c17700a6.f127857d;
            float fM116429e = c17700a6.m116429e();
            boolean z3 = d3 < ((double) i4);
            boolean z4 = fM116429e < 0.0f;
            if (z3) {
                c17700a6.m116428a(-1.0f);
            } else if (z4) {
                c17700a6.m116428a(f3);
            } else if (AbstractC18020s1.m117868a(f3 - fM116429e, c17700a6.f127850f) != -1) {
                if (c17700a6.f127851g) {
                    arrayList.add(c17700a6);
                }
                it2.remove();
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        C17779ea.m116730a(arrayList, context);
    }

    /* JADX INFO: renamed from: a */
    public void m118374a(float f3) {
        Context context;
        double dM116524a;
        View view;
        WeakReference weakReference = this.f129631g;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            context = null;
            dM116524a = 0.0d;
        } else {
            dM116524a = C17727bb.m116524a(view);
            context = view.getContext();
        }
        m118373a(dM116524a, f3, context);
    }

    /* JADX INFO: renamed from: a */
    public void m118375a(View view) {
        WeakReference weakReference;
        if (view != null || (weakReference = this.f129631g) == null) {
            this.f129631g = new WeakReference(view);
        } else {
            weakReference.clear();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m118376b() {
        if (this.f129625a) {
            AbstractC17864ja.m117089b("ViewabilityBannerTracker", "banner viewability already tracking");
            return;
        }
        this.f129625a = true;
        this.f129626b = SystemClock.elapsedRealtime();
        this.f129627c.m118363a(this.f129630f);
    }

    /* JADX INFO: renamed from: c */
    public void m118377c() {
        this.f129627c.m118365b(this.f129630f);
        WeakReference weakReference = this.f129631g;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f129629e.clear();
        this.f129628d.clear();
        this.f129631g = null;
    }
}
