package com.bytedance.sdk.openadsdk.component.reward.view;

import android.graphics.Color;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: loaded from: classes14.dex */
public class NjR extends C6572nc {
    public NjR(com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl) {
        super(yFl);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.view.C6572nc
    public void YFl(int i3, int i4) {
        super.YFl(i3, i4);
        if (Wwa.m59383wN(this.AlY) && this.AlY.dXO() == 3 && this.AlY.Cfr() == 0) {
            try {
                FrameLayout frameLayout = (FrameLayout) this.f65968tN.f65827mB.findViewById(C6956GA.f67495nc);
                frameLayout.setBackgroundColor(Color.parseColor("#000000"));
                if (this.AlY.SVa() == 1) {
                    int iM60090tN = C6957GS.m60090tN(C6707lG.YFl(), 90.0f);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                    layoutParams.bottomMargin = iM60090tN;
                    frameLayout.setLayoutParams(layoutParams);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.view.C6572nc
    protected boolean YFl() {
        return false;
    }
}
