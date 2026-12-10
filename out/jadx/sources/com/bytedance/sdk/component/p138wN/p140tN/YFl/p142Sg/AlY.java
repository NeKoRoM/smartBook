package com.bytedance.sdk.component.p138wN.p140tN.YFl.p142Sg;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.p138wN.Wwa;
import com.bytedance.sdk.component.p138wN.p140tN.YFl.InterfaceC6203Sg;

/* JADX INFO: loaded from: classes2.dex */
public class AlY implements Wwa {

    /* JADX INFO: renamed from: Sg */
    private final InterfaceC6203Sg f64826Sg;
    private final Wwa YFl;

    public AlY(Wwa wwa) {
        this(wwa, null);
    }

    public AlY(Wwa wwa, InterfaceC6203Sg interfaceC6203Sg) {
        this.YFl = wwa;
        this.f64826Sg = interfaceC6203Sg;
    }

    @Override // com.bytedance.sdk.component.p138wN.YFl
    /* JADX INFO: renamed from: Sg, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo57729Sg(String str) {
        return this.YFl.mo57729Sg(str);
    }

    @Override // com.bytedance.sdk.component.p138wN.YFl
    public Bitmap YFl(String str) {
        return this.YFl.YFl(str);
    }

    @Override // com.bytedance.sdk.component.p138wN.YFl
    public boolean YFl(String str, Bitmap bitmap) {
        return this.YFl.YFl(str, bitmap);
    }
}
