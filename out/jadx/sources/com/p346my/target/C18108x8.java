package com.p346my.target;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.my.target.x8 */
/* JADX INFO: loaded from: classes13.dex */
public final class C18108x8 extends AbstractC17796fa {

    /* JADX INFO: renamed from: d */
    public final ArrayList f129545d;

    public C18108x8(InterfaceC17873k2 interfaceC17873k2, ArrayList arrayList, ArrayList arrayList2) {
        super(interfaceC17873k2, arrayList);
        this.f129545d = arrayList2;
    }

    /* JADX INFO: renamed from: a */
    public static C18108x8 m118251a(InterfaceC17873k2 interfaceC17873k2, ArrayList arrayList, ArrayList arrayList2) {
        return new C18108x8(interfaceC17873k2, arrayList, arrayList2);
    }

    @Override // com.p346my.target.AbstractC17796fa
    /* JADX INFO: renamed from: a */
    public void mo116803a(View view) {
        C17779ea.m116730a(this.f128109a, view.getContext());
        C17779ea.m116730a(this.f129545d, view.getContext());
        AbstractC17864ja.m117089b("ViewabilityTracker: RenderStatTracker", "Render tracked, kill self");
        mo116805b();
    }

    @Override // com.p346my.target.AbstractC17796fa
    /* JADX INFO: renamed from: a */
    public void mo116804a(boolean z2, float f3, View view) {
    }

    @Override // com.p346my.target.AbstractC17796fa
    /* JADX INFO: renamed from: c */
    public void mo116806c() {
    }
}
