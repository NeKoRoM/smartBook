package com.bytedance.sdk.openadsdk.core.p168eT.p169Sg;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.eT.Sg.tN */
/* JADX INFO: loaded from: classes13.dex */
public class C6689tN extends AbstractViewOnTouchListenerC5858Sg<FrameLayout> {
    public C6689tN(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: Sg */
    public void mo56466Sg() {
        super.mo56466Sg();
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
    public FrameLayout AlY() {
        FrameLayout frameLayout = new FrameLayout(this.f63523Sg);
        frameLayout.addView(new PAGLogoView(this.f63523Sg));
        return frameLayout;
    }
}
