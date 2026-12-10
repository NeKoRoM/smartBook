package com.p346my.target;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.my.target.fa */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC17796fa {

    /* JADX INFO: renamed from: a */
    public final ArrayList f128109a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC17873k2 f128110b;

    /* JADX INFO: renamed from: c */
    public boolean f128111c = false;

    public AbstractC17796fa(InterfaceC17873k2 interfaceC17873k2, ArrayList arrayList) {
        this.f128110b = interfaceC17873k2;
        this.f128109a = arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final C17727bb.a m116802a() {
        if (this.f128111c) {
            return null;
        }
        return this.f128110b.mo116527a();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo116803a(View view);

    /* JADX INFO: renamed from: a */
    public abstract void mo116804a(boolean z2, float f3, View view);

    /* JADX INFO: renamed from: b */
    public void mo116805b() {
        if (this.f128111c) {
            return;
        }
        this.f128110b.mo116530a(this);
        this.f128111c = true;
        AbstractC17864ja.m117089b("ViewabilityTracker: StatTracker", "i'm killed");
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo116806c();
}
