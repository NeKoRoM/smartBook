package com.yandex.metrica.impl.p356ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.oc */
/* JADX INFO: loaded from: classes10.dex */
public class C20886oc implements InterfaceC20859nc {

    /* JADX INFO: renamed from: a */
    private final int f148332a;

    /* JADX INFO: renamed from: b */
    private final int f148333b;

    /* JADX INFO: renamed from: c */
    private int f148334c = 0;

    public C20886oc(int i3, int i4) {
        this.f148332a = i3;
        this.f148333b = i4;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20859nc
    /* JADX INFO: renamed from: a */
    public int mo132675a() {
        return this.f148333b;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20859nc
    /* JADX INFO: renamed from: b */
    public boolean mo132676b() {
        int i3 = this.f148334c;
        this.f148334c = i3 + 1;
        return i3 < this.f148332a;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20859nc
    /* JADX INFO: renamed from: c */
    public void mo132677c() {
        this.f148334c = 0;
    }
}
