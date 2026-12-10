package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.Button;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.common.vc */
/* JADX INFO: loaded from: classes3.dex */
public class C6462vc extends Button {
    public C6462vc(Context context) {
        super(context);
        YFl();
    }

    private void YFl() {
        setId(C6956GA.AfY);
        Context context = getContext();
        setLayoutParams(new ViewGroup.LayoutParams(-1, C6957GS.m60090tN(context, 48.0f)));
        setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(context, "tt_browser_download_selector"));
        setText(C6133qO.YFl(context, "tt_video_download_apk"));
        setTextColor(-1);
        setTextSize(2, 16.0f);
    }
}
