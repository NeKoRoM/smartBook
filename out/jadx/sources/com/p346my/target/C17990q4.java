package com.p346my.target;

/* JADX INFO: renamed from: com.my.target.q4 */
/* JADX INFO: loaded from: classes4.dex */
public class C17990q4 implements InterfaceC17973p4, InterfaceC17969p0.a {

    /* JADX INFO: renamed from: a */
    public final C18039t3 f128897a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC17973p4.a f128898b;

    /* JADX INFO: renamed from: c */
    public int f128899c;

    public C17990q4(C18039t3 c18039t3, InterfaceC17973p4.a aVar) {
        this.f128897a = c18039t3;
        this.f128898b = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC17973p4 m117667a(C18039t3 c18039t3, InterfaceC17973p4.a aVar) {
        return new C17990q4(c18039t3, aVar);
    }

    @Override // com.p346my.target.InterfaceC17973p4
    /* JADX INFO: renamed from: a */
    public void mo117593a(InterfaceC17969p0 interfaceC17969p0) {
        interfaceC17969p0.setBanner(null);
        interfaceC17969p0.setListener(null);
    }

    @Override // com.p346my.target.InterfaceC17973p4
    /* JADX INFO: renamed from: a */
    public void mo117594a(InterfaceC17969p0 interfaceC17969p0, int i3) {
        this.f128899c = i3;
        this.f128898b.mo117595a(this.f128897a);
        interfaceC17969p0.setBanner(this.f128897a);
        interfaceC17969p0.setListener(this);
    }

    @Override // com.p346my.target.InterfaceC17969p0.a
    /* JADX INFO: renamed from: a */
    public void mo117565a(boolean z2, int i3) {
        this.f128898b.mo117596a(this.f128897a, z2, this.f128899c, i3);
    }
}
