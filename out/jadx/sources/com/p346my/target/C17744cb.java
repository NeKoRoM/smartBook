package com.p346my.target;

import android.content.Context;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.my.target.cb */
/* JADX INFO: loaded from: classes6.dex */
public final class C17744cb {

    /* JADX INFO: renamed from: a */
    public final ArrayList f127963a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f127964b;

    /* JADX INFO: renamed from: c */
    public WeakReference f127965c;

    /* JADX INFO: renamed from: d */
    public float f127966d = -1.0f;

    public C17744cb(ArrayList arrayList, ArrayList arrayList2) {
        this.f127964b = arrayList2;
        this.f127963a = arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static C17744cb m116625a(C17762da c17762da) {
        return new C17744cb(c17762da.m116689b(2), c17762da.m116682a(2));
    }

    /* JADX INFO: renamed from: a */
    public void m116626a() {
        WeakReference weakReference = this.f127965c;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f127964b.clear();
        this.f127963a.clear();
        this.f127965c = null;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00d1  */
    /* JADX INFO: renamed from: a */
    public final void m116627a(double d3, float f3, float f4, Context context) {
        if (this.f127963a.isEmpty() && this.f127964b.isEmpty()) {
            return;
        }
        if (context == null) {
            Iterator it = this.f127964b.iterator();
            while (it.hasNext()) {
                ((C17700a6) it.next()).m116428a(-1.0f);
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (this.f127963a.isEmpty()) {
                break;
            }
            int size = this.f127963a.size() - 1;
            if (AbstractC18020s1.m117868a(((C18059u7) this.f127963a.get(size)).m118037f(), f3) == 1) {
                break;
            }
            C18059u7 c18059u7 = (C18059u7) this.f127963a.remove(size);
            int i3 = c18059u7.f127857d;
            boolean zM118038g = c18059u7.m118038g();
            boolean z2 = ((double) i3) <= d3;
            if ((z2 && zM118038g) || (!z2 && !zM118038g)) {
                arrayList.add(c18059u7);
            }
        }
        float f5 = f4 - f3;
        Iterator it2 = this.f127964b.iterator();
        while (it2.hasNext()) {
            C17700a6 c17700a6 = (C17700a6) it2.next();
            int i4 = c17700a6.f127857d;
            float fM116429e = c17700a6.m116429e();
            boolean z3 = d3 < ((double) i4);
            boolean z4 = fM116429e < 0.0f;
            if (AbstractC18020s1.m117868a(f5, c17700a6.f127850f) == -1 && (z3 || z4)) {
                if (!c17700a6.f127851g) {
                    arrayList.add(c17700a6);
                }
                it2.remove();
            } else if (z3) {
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
    public void m116628a(float f3, float f4) {
        Context context;
        double dM116524a;
        View view;
        if (AbstractC18020s1.m117868a(f3, f4) != -1 || Math.abs(f3 - this.f127966d) >= 1.0f) {
            WeakReference weakReference = this.f127965c;
            if (weakReference == null || (view = (View) weakReference.get()) == null) {
                context = null;
                dM116524a = 0.0d;
            } else {
                dM116524a = C17727bb.m116524a(view);
                context = view.getContext();
            }
            m116627a(dM116524a, f3, f4, context);
            this.f127966d = f3;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m116629a(View view) {
        WeakReference weakReference;
        if (view != null || (weakReference = this.f127965c) == null) {
            this.f127965c = new WeakReference(view);
        } else {
            weakReference.clear();
        }
    }
}
