package com.group_ib.sdk;

import java.util.LinkedList;

/* JADX INFO: renamed from: com.group_ib.sdk.g1 */
/* JADX INFO: loaded from: classes11.dex */
public final class C12539g1 implements InterfaceC12576o1 {

    /* JADX INFO: renamed from: b */
    public final MobileSdkService f94248b;

    /* JADX INFO: renamed from: c */
    public final C12568m1 f94249c = new C12568m1();

    /* JADX INFO: renamed from: d */
    public final C12529e1 f94250d;

    /* JADX INFO: renamed from: f */
    public final C12509a1 f94251f;

    /* JADX INFO: renamed from: g */
    public final LinkedList f94252g;

    public C12539g1(MobileSdkService mobileSdkService) {
        this.f94248b = mobileSdkService;
        this.f94250d = new C12529e1(mobileSdkService);
        C12509a1 c12509a1 = new C12509a1(mobileSdkService);
        this.f94251f = c12509a1;
        LinkedList linkedList = new LinkedList();
        this.f94252g = linkedList;
        linkedList.add(new C12509a1(mobileSdkService));
        linkedList.add(new C12554j1(mobileSdkService));
        linkedList.add(new C12514b1(mobileSdkService));
        linkedList.add(new C12611x0(mobileSdkService));
        linkedList.add(new C12599u0(mobileSdkService));
        linkedList.add(new C12544h1(mobileSdkService));
        linkedList.add(c12509a1);
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88987a() {
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88988a(int i3) {
        if (i3 == 4 || i3 == 8 || i3 == 16 || i3 == 32 || i3 == 256) {
            for (AbstractC12595t0 abstractC12595t0 : this.f94252g) {
                C12568m1 c12568m1 = this.f94249c;
                if (abstractC12595t0.mo89150b(i3)) {
                    abstractC12595t0.mo88982a(c12568m1);
                    abstractC12595t0.f94435d = System.currentTimeMillis();
                }
            }
            this.f94248b.m88973w(this.f94249c, false);
        }
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    public final void run() {
        this.f94250d.mo88982a(this.f94249c);
        this.f94251f.mo88982a(this.f94249c);
        this.f94248b.m88973w(this.f94249c, true);
    }
}
