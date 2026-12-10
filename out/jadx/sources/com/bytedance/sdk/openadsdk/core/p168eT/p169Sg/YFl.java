package com.bytedance.sdk.openadsdk.core.p168eT.p169Sg;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.NjR.p101vc.C5855Sg;
import com.bytedance.sdk.component.utils.C6133qO;

/* JADX INFO: loaded from: classes10.dex */
public class YFl extends C5855Sg {
    public YFl(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.NjR.p101vc.C5855Sg
    /* JADX INFO: renamed from: wN */
    public void mo56514wN(String str) {
        super.mo56514wN(str);
        if (TextUtils.isEmpty(str) || TextUtils.equals("null", str)) {
            return;
        }
        try {
            String str2 = String.format(C6133qO.YFl(this.f63523Sg, "tt_comment_num"), Integer.valueOf(Integer.parseInt(str)));
            ((TextView) this.f63561wN).setText("(" + str2 + ")");
        } catch (Exception unused) {
        }
    }
}
