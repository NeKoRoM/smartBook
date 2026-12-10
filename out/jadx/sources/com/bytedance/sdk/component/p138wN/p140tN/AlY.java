package com.bytedance.sdk.component.p138wN.p140tN;

import com.bytedance.sdk.component.p138wN.DSW;
import com.bytedance.sdk.component.p138wN.InterfaceC6197eT;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class AlY<T> implements InterfaceC6197eT {
    private T AlY;
    private Map<String, String> DSW;
    private boolean NjR;

    /* JADX INFO: renamed from: Sg */
    private String f64813Sg;
    private String YFl;

    /* JADX INFO: renamed from: eT */
    private int f64814eT;

    /* JADX INFO: renamed from: nc */
    private DSW f64815nc;
    private boolean qsH;

    /* JADX INFO: renamed from: tN */
    private T f64816tN;

    /* JADX INFO: renamed from: vc */
    private int f64817vc;

    /* JADX INFO: renamed from: wN */
    private int f64818wN;

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6197eT
    public Map<String, String> AlY() {
        return this.DSW;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6197eT
    public int DSW() {
        return this.f64814eT;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6197eT
    /* JADX INFO: renamed from: Sg */
    public T mo57732Sg() {
        return this.f64816tN;
    }

    public AlY YFl(C6214tN c6214tN, T t2) {
        this.f64816tN = t2;
        this.YFl = c6214tN.mo57716wN();
        this.f64813Sg = c6214tN.YFl();
        this.f64818wN = c6214tN.mo57713Sg();
        this.f64817vc = c6214tN.mo57714tN();
        this.NjR = c6214tN.m57773EH();
        this.f64815nc = c6214tN.rkt();
        this.f64814eT = c6214tN.m57778lG();
        return this;
    }

    public AlY YFl(C6214tN c6214tN, T t2, Map<String, String> map, boolean z2) {
        this.DSW = map;
        this.qsH = z2;
        return YFl(c6214tN, t2);
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6197eT
    public String YFl() {
        return this.f64813Sg;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6197eT
    public void YFl(Object obj) {
        this.AlY = this.f64816tN;
        this.f64816tN = obj;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6197eT
    /* JADX INFO: renamed from: tN */
    public T mo57733tN() {
        return this.AlY;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6197eT
    /* JADX INFO: renamed from: vc */
    public boolean mo57734vc() {
        return this.NjR;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6197eT
    /* JADX INFO: renamed from: wN */
    public boolean mo57735wN() {
        return this.qsH;
    }
}
