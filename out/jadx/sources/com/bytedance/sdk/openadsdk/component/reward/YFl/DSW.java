package com.bytedance.sdk.openadsdk.component.reward.YFl;

import android.os.Handler;
import android.os.Message;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.YoT.InterfaceC6321wN;
import com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.widget.DialogC6829Sg;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* JADX INFO: loaded from: classes13.dex */
public class DSW extends C6536nc implements Handler.Callback {
    int AlY;

    /* JADX INFO: renamed from: Sg */
    long f65725Sg;
    boolean YFl;

    /* JADX INFO: renamed from: qO */
    private final Handler f65726qO;

    /* JADX INFO: renamed from: tN */
    int f65727tN;

    /* JADX INFO: renamed from: vc */
    boolean f65728vc;

    /* JADX INFO: renamed from: wN */
    int f65729wN;

    public DSW(YFl yFl) {
        super(yFl);
        this.f65726qO = new Handler(this);
        this.YFl = false;
        this.f65725Sg = 0L;
        this.f65727tN = 0;
        this.AlY = 0;
        this.f65729wN = 0;
        this.f65728vc = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YoT() {
        boolean z2 = false;
        boolean z3 = (1.0f - (((float) this.f65727tN) / ((float) this.AlY))) * 100.0f >= ((float) C6707lG.AlY().mo59630Ga(String.valueOf(this.f65862eT.f65834vc)).f66990vc);
        int iYFl = C6707lG.AlY().YFl(String.valueOf(this.f65862eT.f65834vc));
        if (iYFl == 0) {
            com.bytedance.sdk.openadsdk.p185qO.YFl.YFl yFl = this.f65863lG;
            boolean zM59919vc = yFl != null ? yFl.m59919vc() : false;
            if (this.pDU) {
                zM59919vc = true;
            }
            if (z3 && zM59919vc) {
                z2 = true;
            }
        } else if (iYFl == 1) {
            z2 = z3;
        }
        if (z2) {
            this.f65862eT.f65815ZU.YFl(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.YFl.C6536nc
    public void AlY() {
        DialogC6829Sg dialogC6829Sg;
        if (this.f65861GA) {
            super.AlY();
            if (DeviceUtils.DSW() == 0) {
                this.f65862eT.f65820iY = true;
            }
            YFl yFl = this.f65862eT;
            if (yFl.f65820iY) {
                yFl.Sco.m58497Sg(true);
                m58493Sg(true);
            }
            AbstractC6491Sg abstractC6491Sg = this.f65862eT.Vmj;
            if ((abstractC6491Sg == null || (dialogC6829Sg = abstractC6491Sg.f65710GA) == null || !dialogC6829Sg.isShowing()) && DSW() > 0) {
                YFl(0L);
            }
        }
    }

    public int DSW() {
        return this.f65727tN;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.YFl.C6536nc
    public boolean NjR() {
        return this.f65728vc;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.YFl.C6536nc
    /* JADX INFO: renamed from: Sg */
    protected InterfaceC6321wN mo58352Sg() {
        return new InterfaceC6321wN() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.DSW.1
            @Override // com.bytedance.sdk.openadsdk.YoT.InterfaceC6321wN
            public void YFl() {
                DSW.this.YoT();
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.YFl.C6536nc
    /* JADX INFO: renamed from: Sg */
    public void mo58353Sg(int i3) {
        this.f65727tN = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.YFl.C6536nc
    public void YFl() {
        if (this.f65861GA && !this.YoT) {
            super.YFl();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.YFl.C6536nc
    public void YFl(long j3) {
        if (this.f65861GA && this.DSW) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 900;
            messageObtain.arg1 = DSW();
            this.f65726qO.sendMessageDelayed(messageObtain, j3);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 900 && this.DSW && C6711Ne.m59219tN(this.f65862eT.f65809Sg) && !this.Wwa.get()) {
            int i3 = message.arg1;
            if (i3 > 0) {
                this.f65862eT.Sco.AlY(true);
                int i4 = this.f65729wN - (this.AlY - i3);
                if (i4 == i3) {
                    this.f65862eT.Sco.YFl(String.valueOf(i3), null);
                } else if (i4 > 0) {
                    this.f65862eT.Sco.YFl(String.valueOf(i3), String.format(C6133qO.YFl(this.f65862eT.f65810UI.getApplicationContext(), "tt_skip_ad_time_text"), Integer.valueOf(i4)));
                } else {
                    this.f65728vc = true;
                    if (C6711Ne.m59217nc(this.f65862eT.f65809Sg)) {
                        this.f65862eT.Sco.m58498tN();
                        this.f65862eT.Sco.m58502wN(true);
                    } else {
                        this.f65862eT.f65831qO.set(true);
                        this.f65862eT.Vmj.m58334EH();
                    }
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = 900;
                int i5 = i3 - 1;
                messageObtain.arg1 = i5;
                this.f65726qO.sendMessageDelayed(messageObtain, 1000L);
                this.f65727tN = i5;
            } else {
                this.f65728vc = true;
                if (!C6711Ne.m59217nc(this.NjR) || (C6711Ne.VOe(this.NjR) && this.f65863lG.m59920wN())) {
                    this.f65862eT.Sco.AlY(false);
                    this.f65862eT.f65831qO.set(true);
                    this.f65862eT.Vmj.m58334EH();
                } else {
                    this.f65862eT.Sco.m58498tN();
                    this.f65862eT.Sco.m58502wN(true);
                }
                com.bytedance.sdk.openadsdk.p185qO.YFl.YFl yFl = this.f65863lG;
                if (yFl == null || yFl.m59920wN()) {
                    this.pDU = true;
                }
            }
            YoT();
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.YFl.C6536nc
    public void qsH() {
        if (this.f65861GA) {
            this.f65726qO.removeMessages(900);
            this.f65726qO.removeMessages(600);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.YFl.C6536nc
    /* JADX INFO: renamed from: tN */
    public void mo58354tN() {
        if (this.f65861GA) {
            this.DSW = true;
            this.f65863lG.YFl();
            this.f65862eT.f65828mn.m58450vc();
            this.AlY = this.NjR.VJb();
            this.f65729wN = C6707lG.AlY().YFl(String.valueOf(this.f65862eT.f65834vc), this.NjR.TMt());
            this.f65725Sg = System.currentTimeMillis();
            Handler handler = this.f65726qO;
            handler.sendMessage(handler.obtainMessage(900, this.AlY, 0));
            this.f65862eT.f65815ZU.mo58116eT();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.YFl.C6536nc
    /* JADX INFO: renamed from: vc */
    public void mo58355vc() {
        if (this.f65861GA && !this.f65860EH) {
            super.mo58355vc();
            this.f65726qO.removeCallbacksAndMessages(null);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.YFl.C6536nc
    /* JADX INFO: renamed from: wN */
    public void mo58356wN() {
        if (this.f65861GA) {
            super.mo58356wN();
            if (C6711Ne.m59219tN(this.f65862eT.f65809Sg)) {
                this.f65862eT.f65837zG.removeMessages(600);
            }
            this.f65726qO.removeMessages(900);
        }
    }
}
