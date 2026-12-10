package com.p346my.target;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.u4 */
/* JADX INFO: loaded from: classes.dex */
public class C18056u4 implements InterfaceC18104x4, InterfaceC17794f8.a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC17794f8 f129263a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18104x4.a f129264b;

    /* JADX INFO: renamed from: c */
    public final boolean[] f129265c;

    /* JADX INFO: renamed from: d */
    public final List f129266d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final List f129267e;

    public C18056u4(InterfaceC17794f8 interfaceC17794f8, List list, InterfaceC18104x4.a aVar) {
        this.f129263a = interfaceC17794f8;
        this.f129264b = aVar;
        this.f129267e = new ArrayList(list);
        this.f129265c = new boolean[list.size()];
        interfaceC17794f8.setListener(this);
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC18104x4 m118006a(InterfaceC17794f8 interfaceC17794f8, List list, InterfaceC18104x4.a aVar) {
        return new C18056u4(interfaceC17794f8, list, aVar);
    }

    @Override // com.p346my.target.InterfaceC17973p4.a
    /* JADX INFO: renamed from: a */
    public void mo117595a(AbstractC17715b abstractC17715b) {
        if (this.f129266d.contains(abstractC17715b)) {
            return;
        }
        this.f129264b.mo117958b(abstractC17715b);
        this.f129266d.add(abstractC17715b);
    }

    @Override // com.p346my.target.InterfaceC17973p4.a
    /* JADX INFO: renamed from: a */
    public void mo117596a(AbstractC17715b abstractC17715b, boolean z2, int i3, int i4) {
        if (!this.f129263a.mo116788a(i3)) {
            this.f129263a.mo116789b(i3);
        } else if (z2) {
            this.f129264b.mo117346a(abstractC17715b, i4);
        }
    }

    @Override // com.p346my.target.InterfaceC17794f8.a
    /* JADX INFO: renamed from: a */
    public void mo116790a(int[] iArr) {
        for (int i3 : iArr) {
            if (i3 >= 0) {
                boolean[] zArr = this.f129265c;
                if (i3 < zArr.length && !zArr[i3]) {
                    zArr[i3] = true;
                    this.f129264b.mo117956a((AbstractC17715b) this.f129267e.get(i3));
                }
            }
        }
    }
}
