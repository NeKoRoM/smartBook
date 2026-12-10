package com.p346my.target;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.my.target.s0 */
/* JADX INFO: loaded from: classes5.dex */
public class C18019s0 extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a */
    public final InterfaceC17969p0 f129108a;

    /* JADX INFO: renamed from: b */
    public InterfaceC17973p4 f129109b;

    public C18019s0(InterfaceC17969p0 interfaceC17969p0) {
        super(interfaceC17969p0.mo117564a());
        this.f129108a = interfaceC17969p0;
    }

    /* JADX INFO: renamed from: a */
    public void m117866a() {
        InterfaceC17973p4 interfaceC17973p4 = this.f129109b;
        if (interfaceC17973p4 != null) {
            interfaceC17973p4.mo117593a(this.f129108a);
        }
        this.f129109b = null;
    }

    /* JADX INFO: renamed from: a */
    public void m117867a(InterfaceC17973p4 interfaceC17973p4, int i3) {
        this.f129109b = interfaceC17973p4;
        interfaceC17973p4.mo117594a(this.f129108a, i3);
    }
}
