package com.bytedance.sdk.component.p138wN.AlY;

import android.text.TextUtils;
import com.bytedance.sdk.component.p138wN.YoT;
import com.bytedance.sdk.component.p138wN.p140tN.C6214tN;

/* JADX INFO: renamed from: com.bytedance.sdk.component.wN.AlY.tN */
/* JADX INFO: loaded from: classes2.dex */
public class C6186tN extends YFl {
    @Override // com.bytedance.sdk.component.p138wN.AlY.NjR
    public String YFl() {
        return "generate_key";
    }

    @Override // com.bytedance.sdk.component.p138wN.AlY.NjR
    public void YFl(C6214tN c6214tN) {
        if (TextUtils.isEmpty(c6214tN.mo57716wN())) {
            YoT yoTM57803wN = c6214tN.m57780qO().m57803wN();
            c6214tN.m57776Sg(yoTM57803wN.YFl(c6214tN));
            c6214tN.YFl(yoTM57803wN.mo57730Sg(c6214tN));
        }
        c6214tN.YFl(new DSW());
    }
}
