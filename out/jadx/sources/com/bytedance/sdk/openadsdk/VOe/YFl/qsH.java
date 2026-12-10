package com.bytedance.sdk.openadsdk.VOe.YFl;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.Wwa;

/* JADX INFO: loaded from: classes11.dex */
public class qsH extends AbstractC6284Sg {
    private int AlY;

    public qsH(Integer num, View view, Wwa wwa, C6287wN.YFl yFl) {
        super(num, view, wwa, 2000, yFl);
        this.AlY = 0;
    }

    @Override // com.bytedance.sdk.openadsdk.VOe.YFl.AbstractC6284Sg
    protected void AlY() {
        super.AlY();
    }

    @Override // com.bytedance.sdk.openadsdk.VOe.YFl.AbstractC6284Sg
    /* JADX INFO: renamed from: Sg */
    protected void mo57996Sg(int i3) {
        if (NjR()) {
            return;
        }
        if (i3 == 6 || i3 == 5) {
            this.AlY = 0;
            qsH();
        }
        if (i3 == 3 || i3 == 2) {
            this.AlY = 2;
            qsH();
        }
        if (this.AlY == 1 || i3 != 0) {
            return;
        }
        this.AlY = 1;
        YFl();
    }

    @Override // com.bytedance.sdk.openadsdk.VOe.YFl.AbstractC6284Sg
    public void YFl() {
        if (this.AlY != 1) {
            return;
        }
        super.YFl();
    }

    @Override // com.bytedance.sdk.openadsdk.VOe.YFl.AbstractC6284Sg
    public boolean YoT() {
        int i3 = this.AlY;
        boolean z2 = i3 == 2 || i3 == 0;
        if (z2) {
            this.f65260tN.set(false);
        }
        return !z2 || super.YoT();
    }

    @Override // com.bytedance.sdk.openadsdk.VOe.YFl.AbstractC6284Sg
    /* JADX INFO: renamed from: tN */
    protected boolean mo57999tN() {
        return C6286vc.YFl(this.YFl.get(), this.f65259Sg.JGG()) && this.AlY == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.VOe.YFl.AbstractC6284Sg
    /* JADX INFO: renamed from: vc */
    public int mo58000vc() {
        return 200;
    }
}
