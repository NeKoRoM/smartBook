package com.json.adqualitysdk.sdk.p209i;

import android.view.View;
import androidx.annotation.MainThread;
import com.json.adqualitysdk.sdk.p209i.C13243jd.AnonymousClass1;
import com.json.adqualitysdk.sdk.p209i.C13243jd.AnonymousClass2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jb */
/* JADX INFO: loaded from: classes13.dex */
public final class C13241jb {

    /* JADX INFO: renamed from: ﻐ */
    private static C13241jb f98796;

    /* JADX INFO: renamed from: ｋ */
    private List<View> f98798 = new ArrayList();

    /* JADX INFO: renamed from: ﾇ */
    private List<InterfaceC13246jg> f98799 = new ArrayList();

    /* JADX INFO: renamed from: ﻛ */
    private List<View> f98797 = new ArrayList();

    /* JADX INFO: renamed from: ﾒ */
    private InterfaceC13225im f98800 = new InterfaceC13225im() { // from class: com.ironsource.adqualitysdk.sdk.i.jb.1
        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13225im
        /* JADX INFO: renamed from: ﾒ */
        public final void mo92251() {
            List<View> listM93144 = C13257jr.m93144();
            C13241jb.this.f98797.clear();
            C13241jb.this.f98797.addAll(C13241jb.this.f98798);
            for (int i3 = 0; i3 < listM93144.size(); i3++) {
                View view = listM93144.get(i3);
                C13241jb.this.f98797.remove(view);
                if (!C13241jb.this.f98798.contains(view)) {
                    C13241jb.this.f98798.add(view);
                    C13241jb.this.m93022(view);
                }
            }
            for (int i4 = 0; i4 < C13241jb.this.f98797.size(); i4++) {
                View view2 = (View) C13241jb.this.f98797.get(i4);
                C13241jb.this.f98798.remove(view2);
                C13241jb.this.m93025(view2);
            }
            C13241jb.this.f98797.clear();
        }
    };

    private C13241jb() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    /* JADX INFO: renamed from: ﻐ */
    public synchronized void m93022(View view) {
        Iterator<InterfaceC13246jg> it = this.f98799.iterator();
        while (it.hasNext()) {
            it.next().mo90751(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    /* JADX INFO: renamed from: ｋ */
    public synchronized void m93025(View view) {
        Iterator<InterfaceC13246jg> it = this.f98799.iterator();
        while (it.hasNext()) {
            it.next().mo90753(view);
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public static synchronized C13241jb m93026() {
        try {
            if (f98796 == null) {
                f98796 = new C13241jb();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f98796;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final void m93028(final InterfaceC13246jg interfaceC13246jg) {
        synchronized (this) {
            this.f98799.add(interfaceC13246jg);
        }
        C13278t.m93387(C13243jd.m93059().new AnonymousClass1(this.f98800));
        C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.jb.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                Iterator it = C13241jb.this.f98798.iterator();
                while (it.hasNext()) {
                    interfaceC13246jg.mo90751((View) it.next());
                }
            }
        });
    }

    /* JADX INFO: renamed from: ﻛ */
    public final void m93029(InterfaceC13246jg interfaceC13246jg) {
        synchronized (this) {
            try {
                this.f98799.remove(interfaceC13246jg);
                if (this.f98799.size() == 0) {
                    C13278t.m93387(C13243jd.m93059().new AnonymousClass2(this.f98800));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
