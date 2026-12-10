package com.p346my.target;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.my.target.o9 */
/* JADX INFO: loaded from: classes8.dex */
public class C17961o9 extends AbstractC17804g1 {

    /* JADX INFO: renamed from: f */
    public C17762da f128762f;

    public C17961o9(InterfaceC17873k2 interfaceC17873k2, ArrayList arrayList, long j3, C17762da c17762da) {
        super(interfaceC17873k2, arrayList, j3);
        this.f128762f = c17762da;
    }

    /* JADX INFO: renamed from: a */
    public static C17961o9 m117557a(InterfaceC17873k2 interfaceC17873k2, ArrayList arrayList, long j3, C17762da c17762da) {
        return new C17961o9(interfaceC17873k2, arrayList, j3, c17762da);
    }

    /* JADX INFO: renamed from: a */
    public final void m117558a(Context context) {
        m117559b(context);
        m117560c(context);
        C17727bb.a aVarM116802a = m116802a();
        if (aVarM116802a != null) {
            aVarM116802a.mo116421a();
        }
        AbstractC17864ja.m117089b("ViewabilityTracker: ShowStatTracker", "Show tracked, kill self");
        mo116805b();
    }

    @Override // com.p346my.target.AbstractC17796fa
    /* JADX INFO: renamed from: a */
    public void mo116803a(View view) {
    }

    @Override // com.p346my.target.AbstractC17796fa
    /* JADX INFO: renamed from: a */
    public void mo116804a(boolean z2, float f3, View view) {
        if (m116823a(z2)) {
            m117558a(view.getContext());
        }
    }

    @Override // com.p346my.target.AbstractC17796fa
    /* JADX INFO: renamed from: b */
    public void mo116805b() {
        super.mo116805b();
        this.f128762f = null;
    }

    /* JADX INFO: renamed from: b */
    public final void m117559b(Context context) {
        String strM117177d = C17881ka.m117177d(context);
        if (strM117177d != null) {
            C17779ea.m116730a(this.f128762f.m116683a(strM117177d), context);
        }
    }

    @Override // com.p346my.target.AbstractC17796fa
    /* JADX INFO: renamed from: c */
    public void mo116806c() {
        this.f128131e = 0L;
    }

    /* JADX INFO: renamed from: c */
    public final void m117560c(Context context) {
        C17779ea.m116730a(this.f128109a, context);
    }
}
