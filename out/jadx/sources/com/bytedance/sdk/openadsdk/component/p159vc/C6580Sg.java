package com.bytedance.sdk.openadsdk.component.p159vc;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.component.qsH.YFl;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.vc.Sg */
/* JADX INFO: loaded from: classes10.dex */
public class C6580Sg implements Handler.Callback {
    private boolean DSW;

    /* JADX INFO: renamed from: Sg */
    private final YFl f66053Sg;

    /* JADX INFO: renamed from: tN */
    private YFl f66054tN;
    private Handler YFl = new Handler(Looper.myLooper(), this);
    private int AlY = 0;

    /* JADX INFO: renamed from: wN */
    private int f66056wN = 5;

    /* JADX INFO: renamed from: vc */
    private int f66055vc = 0;

    public C6580Sg(YFl yFl) {
        this.f66053Sg = yFl;
    }

    public void AlY() {
        Handler handler = this.YFl;
        if (handler != null) {
            handler.removeMessages(100);
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m58628Sg() {
        Handler handler = this.YFl;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(100, this.f66056wN, 0));
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m58629Sg(int i3) {
        this.f66055vc = i3;
    }

    public int YFl() {
        return this.f66055vc;
    }

    public void YFl(float f3) {
        int i3 = (int) f3;
        this.f66056wN = i3;
        if (i3 <= 0) {
            this.f66056wN = 5;
        }
    }

    public void YFl(int i3) {
        this.AlY = i3;
        int i4 = this.f66056wN - i3;
        this.f66053Sg.YFl(i4);
        if (i3 <= 0) {
            YFl yFl = this.f66054tN;
            if (yFl != null && !this.DSW) {
                yFl.mo58106Sg();
                this.DSW = true;
            }
            i3 = 0;
        }
        boolean z2 = i4 >= this.f66055vc;
        YFl yFl2 = this.f66054tN;
        if (yFl2 != null) {
            yFl2.YFl(i3, i4, z2);
        }
    }

    public void YFl(YFl yFl) {
        this.f66054tN = yFl;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        if (message.what == 100 && this.YFl != null) {
            int i3 = message.arg1;
            YFl(i3);
            if (i3 > 0) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 100;
                messageObtain.arg1 = i3 - 1;
                this.YFl.sendMessageDelayed(messageObtain, 1000L);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: tN */
    public void m58630tN() {
        if (this.YFl != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 100;
            messageObtain.arg1 = this.AlY;
            this.YFl.sendMessage(messageObtain);
        }
    }

    /* JADX INFO: renamed from: wN */
    public void m58631wN() {
        this.YFl.removeCallbacksAndMessages(null);
        this.YFl = null;
    }
}
