package com.bytedance.sdk.component.p138wN.p139Sg;

import com.bytedance.sdk.component.p138wN.DSW;
import com.bytedance.sdk.component.p138wN.InterfaceC6219vc;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class AlY<T> implements InterfaceC6219vc {
    private String AlY;

    /* JADX INFO: renamed from: Sg */
    private int f64805Sg;
    Map<String, String> YFl;

    /* JADX INFO: renamed from: tN */
    private T f64806tN;

    /* JADX INFO: renamed from: wN */
    private DSW f64807wN;

    public AlY(int i3, T t2, String str) {
        this.f64805Sg = i3;
        this.f64806tN = t2;
        this.AlY = str;
    }

    public AlY(int i3, T t2, String str, Map<String, String> map) {
        this(i3, t2, str);
        this.YFl = map;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6219vc
    public String AlY() {
        return this.AlY;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6219vc
    /* JADX INFO: renamed from: Sg */
    public int mo57721Sg() {
        return this.f64805Sg;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6219vc
    public DSW YFl() {
        return this.f64807wN;
    }

    public void YFl(DSW dsw) {
        this.f64807wN = dsw;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6219vc
    /* JADX INFO: renamed from: tN */
    public T mo57722tN() {
        return this.f64806tN;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6219vc
    /* JADX INFO: renamed from: wN */
    public Map<String, String> mo57723wN() {
        return this.YFl;
    }
}
