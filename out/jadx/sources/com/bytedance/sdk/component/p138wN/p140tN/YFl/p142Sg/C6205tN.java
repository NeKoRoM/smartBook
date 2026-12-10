package com.bytedance.sdk.component.p138wN.p140tN.YFl.p142Sg;

import com.bytedance.sdk.component.p138wN.InterfaceC6200qO;
import com.bytedance.sdk.component.p138wN.p140tN.YFl.C6213tN;

/* JADX INFO: renamed from: com.bytedance.sdk.component.wN.tN.YFl.Sg.tN */
/* JADX INFO: loaded from: classes5.dex */
public class C6205tN implements InterfaceC6200qO {

    /* JADX INFO: renamed from: Sg */
    private int f64829Sg;
    private int YFl;

    /* JADX INFO: renamed from: tN */
    private C6213tN<String, byte[]> f64830tN;

    public C6205tN(int i3, int i4) {
        this.f64829Sg = i3;
        this.YFl = i4;
        this.f64830tN = new C6213tN<String, byte[]>(i3) { // from class: com.bytedance.sdk.component.wN.tN.YFl.Sg.tN.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.bytedance.sdk.component.p138wN.p140tN.YFl.C6213tN
            /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
            public int mo57743Sg(String str, byte[] bArr) {
                if (bArr == null) {
                    return 0;
                }
                return bArr.length;
            }
        };
    }

    @Override // com.bytedance.sdk.component.p138wN.YFl
    /* JADX INFO: renamed from: Sg, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo57729Sg(String str) {
        return this.f64830tN.YFl(str) != null;
    }

    @Override // com.bytedance.sdk.component.p138wN.YFl
    public boolean YFl(String str, byte[] bArr) {
        if (str == null || bArr == null) {
            return false;
        }
        this.f64830tN.YFl(str, bArr);
        return true;
    }

    @Override // com.bytedance.sdk.component.p138wN.YFl
    public byte[] YFl(String str) {
        return this.f64830tN.YFl(str);
    }
}
