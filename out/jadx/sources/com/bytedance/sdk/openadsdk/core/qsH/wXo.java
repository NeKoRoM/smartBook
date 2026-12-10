package com.bytedance.sdk.openadsdk.core.qsH;

import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.core.p168eT.p172wN.InterfaceC6705tN;
import com.json.C14170v8;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class wXo implements InterfaceC6705tN {

    /* JADX INFO: renamed from: vc */
    private String f66938vc;
    private long YFl = 0;

    /* JADX INFO: renamed from: Sg */
    private long f66936Sg = 0;

    /* JADX INFO: renamed from: tN */
    private int f66937tN = 0;
    private String AlY = null;

    /* JADX INFO: renamed from: wN */
    private String f66939wN = null;
    private final AtomicBoolean DSW = new AtomicBoolean(false);

    @Override // com.bytedance.sdk.openadsdk.core.p168eT.p172wN.InterfaceC6705tN
    /* JADX INFO: renamed from: Sg */
    public void mo58371Sg(String str) {
        this.f66939wN = str;
        this.f66936Sg = SystemClock.elapsedRealtime();
        this.DSW.set(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p168eT.p172wN.InterfaceC6705tN
    public void YFl(int i3, String str, String str2) {
        this.f66937tN = i3;
        this.AlY = str;
        this.f66939wN = str2;
        this.f66936Sg = SystemClock.elapsedRealtime();
        this.DSW.set(false);
    }

    public void YFl(com.bytedance.sdk.openadsdk.core.model.Wwa wwa, String str) {
        if (this.DSW.get()) {
            C6247tN.YFl(wwa, false, str, "success", this.f66936Sg - this.YFl, this.f66939wN, this.f66938vc, 0, null);
        } else {
            C6247tN.YFl(wwa, false, str, C14170v8.f.f104067e, this.f66936Sg - this.YFl, this.f66939wN, this.f66938vc, this.f66937tN, this.AlY);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p168eT.p172wN.InterfaceC6705tN
    public void YFl(String str) {
        this.f66938vc = str;
        this.YFl = SystemClock.elapsedRealtime();
    }
}
