package com.bytedance.sdk.openadsdk.VOe.YFl;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.VOe.YFl.tN */
/* JADX INFO: loaded from: classes6.dex */
public class C6285tN extends AbstractC6284Sg {
    private int AlY;

    public C6285tN(Integer num, View view, Wwa wwa, C6287wN.YFl yFl) {
        super(num, view, wwa, 1000, yFl);
        this.AlY = -1;
        m58002Sg(view);
    }

    /* JADX INFO: renamed from: Sg */
    private void m58002Sg(View view) {
        if (view != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            this.AlY = width * height >= 242500 ? 1 : 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.VOe.YFl.AbstractC6284Sg
    protected void AlY() {
        super.AlY();
    }

    @Override // com.bytedance.sdk.openadsdk.VOe.YFl.AbstractC6284Sg
    /* JADX INFO: renamed from: Sg */
    protected void mo57996Sg(int i3) {
    }

    @Override // com.bytedance.sdk.openadsdk.VOe.YFl.AbstractC6284Sg
    /* JADX INFO: renamed from: tN */
    protected boolean mo57999tN() {
        WeakReference<View> weakReference = this.YFl;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        View view = this.YFl.get();
        if (this.AlY == -1) {
            m58002Sg(view);
        }
        return C6286vc.YFl(view, this.AlY == 1, this.f65259Sg.JGG());
    }

    @Override // com.bytedance.sdk.openadsdk.VOe.YFl.AbstractC6284Sg
    /* JADX INFO: renamed from: vc */
    public int mo58000vc() {
        return 100;
    }
}
