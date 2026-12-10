package com.p346my.target;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.n0 */
/* JADX INFO: loaded from: classes13.dex */
public class C17922n0 extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a */
    public final List f128560a;

    /* JADX INFO: renamed from: b */
    public final C17879k8 f128561b;

    public C17922n0(List list, C17879k8 c17879k8) {
        this.f128560a = list;
        this.f128561b = c17879k8;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C18019s0 onCreateViewHolder(ViewGroup viewGroup, int i3) {
        InterfaceC17969p0 interfaceC17969p0M117142a = this.f128561b.m117142a();
        interfaceC17969p0M117142a.mo117564a().setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new C18019s0(interfaceC17969p0M117142a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C18019s0 c18019s0, int i3) {
        c18019s0.m117867a((InterfaceC17973p4) this.f128560a.get(i3), i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean onFailedToRecycleView(C18019s0 c18019s0) {
        c18019s0.m117866a();
        return super.onFailedToRecycleView(c18019s0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onViewRecycled(C18019s0 c18019s0) {
        c18019s0.m117866a();
        super.onViewRecycled(c18019s0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f128560a.size();
    }
}
