package com.p346my.target;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.my.target.wa */
/* JADX INFO: loaded from: classes14.dex */
public final class C18094wa extends AbstractC17796fa {
    public C18094wa(InterfaceC17873k2 interfaceC17873k2, ArrayList arrayList) {
        super(interfaceC17873k2, arrayList);
    }

    /* JADX INFO: renamed from: a */
    public static C18094wa m118188a(InterfaceC17873k2 interfaceC17873k2, ArrayList arrayList) {
        return new C18094wa(interfaceC17873k2, arrayList);
    }

    @Override // com.p346my.target.AbstractC17796fa
    /* JADX INFO: renamed from: a */
    public void mo116803a(View view) {
    }

    @Override // com.p346my.target.AbstractC17796fa
    /* JADX INFO: renamed from: a */
    public void mo116804a(boolean z2, float f3, View view) {
        if (AbstractC18020s1.m117868a(f3, 0.0f) == 1) {
            C17779ea.m116730a(this.f128109a, view.getContext());
            AbstractC17864ja.m117089b("ViewabilityTracker: ShowStatTracker", "ViewIn tracked, kill self");
            mo116805b();
        }
    }

    @Override // com.p346my.target.AbstractC17796fa
    /* JADX INFO: renamed from: c */
    public void mo116806c() {
    }
}
