package com.bytedance.sdk.openadsdk.component.reward.p157Sg;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.component.reward.YFl.YFl;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.C6719qO;
import com.bytedance.sdk.openadsdk.core.model.Wwa;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.Sg.vc */
/* JADX INFO: loaded from: classes8.dex */
public class C6494vc {
    @NonNull
    public static AbstractC6491Sg YFl(YFl yFl) {
        Wwa wwa = yFl.f65809Sg;
        if ((wwa instanceof C6719qO) && ((C6719qO) wwa).m59469Wm()) {
            return new C6495wN(yFl);
        }
        if (C6711Ne.Wwa(wwa)) {
            return new NjR(yFl);
        }
        if (DSW.YFl(wwa)) {
            return new DSW(yFl);
        }
        if (qsH.YFl(wwa)) {
            return new qsH(yFl);
        }
        if (NjR.YFl(wwa)) {
            return new NjR(yFl);
        }
        return C6493tN.YFl(wwa) ? new C6493tN(yFl) : new AlY(yFl);
    }
}
