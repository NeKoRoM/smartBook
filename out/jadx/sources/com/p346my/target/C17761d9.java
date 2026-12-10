package com.p346my.target;

import android.content.Context;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.my.target.d9 */
/* JADX INFO: loaded from: classes8.dex */
public class C17761d9 {

    /* JADX INFO: renamed from: b */
    public WeakReference f127994b;

    /* JADX INFO: renamed from: d */
    public long f127996d;

    /* JADX INFO: renamed from: c */
    public float f127995c = -1.0f;

    /* JADX INFO: renamed from: a */
    public final ArrayList f127993a = new ArrayList();

    public C17761d9(C17762da c17762da) {
        for (C17700a6 c17700a6 : c17762da.m116682a(2)) {
            if (c17700a6 instanceof C17742c9) {
                this.f127993a.add((C17742c9) c17700a6);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C17761d9 m116672a(C17762da c17762da) {
        return new C17761d9(c17762da);
    }

    /* JADX INFO: renamed from: a */
    public final void m116673a() {
        Iterator it = this.f127993a.iterator();
        while (it.hasNext()) {
            ((C17742c9) it.next()).m116428a(-1.0f);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m116674a(double d3, int i3, Context context) {
        float f3;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f127993a.iterator();
        while (it.hasNext()) {
            C17742c9 c17742c9 = (C17742c9) it.next();
            int iM116619g = c17742c9.m116619g();
            int iM116618f = c17742c9.m116618f();
            if (iM116619g > i3 || ((iM116618f != 0 && iM116618f < i3) || c17742c9.f127857d > d3)) {
                f3 = -1.0f;
                c17742c9.m116428a(f3);
            } else {
                if (c17742c9.m116429e() >= 0.0f) {
                    float f4 = i3;
                    if (f4 > c17742c9.m116429e()) {
                        if (f4 - c17742c9.m116429e() >= c17742c9.f127850f) {
                            arrayList.add(c17742c9);
                            it.remove();
                        }
                    }
                }
                f3 = i3;
                c17742c9.m116428a(f3);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        C17779ea.m116730a(arrayList, context);
    }

    /* JADX INFO: renamed from: a */
    public void m116675a(View view) {
        WeakReference weakReference;
        if (view != null || (weakReference = this.f127994b) == null) {
            this.f127994b = new WeakReference(view);
        } else {
            weakReference.clear();
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m116676a(int i3) {
        float f3 = i3;
        float f4 = this.f127995c;
        if (f3 < f4) {
            return false;
        }
        return this.f127996d <= 0 || (((long) (f3 - f4)) * 1000) - (System.currentTimeMillis() - this.f127996d) <= 1000;
    }

    /* JADX INFO: renamed from: b */
    public final void m116677b(double d3, int i3, Context context) {
        if (this.f127993a.isEmpty()) {
            return;
        }
        if (context != null) {
            m116674a(d3, i3, context);
            return;
        }
        Iterator it = this.f127993a.iterator();
        while (it.hasNext()) {
            ((C17700a6) it.next()).m116428a(-1.0f);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m116678b(int i3) {
        Context context;
        double dM116524a;
        View view;
        float f3 = i3;
        if (f3 == this.f127995c) {
            return;
        }
        if (!m116676a(i3)) {
            m116673a();
        }
        WeakReference weakReference = this.f127994b;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            context = null;
            dM116524a = 0.0d;
        } else {
            dM116524a = C17727bb.m116524a(view);
            context = view.getContext();
        }
        m116677b(dM116524a, i3, context);
        this.f127995c = f3;
        this.f127996d = System.currentTimeMillis();
    }
}
