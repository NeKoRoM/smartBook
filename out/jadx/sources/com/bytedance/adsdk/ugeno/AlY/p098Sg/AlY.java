package com.bytedance.adsdk.ugeno.AlY.p098Sg;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.adsdk.ugeno.DSW.C5843tN;
import com.bytedance.adsdk.ugeno.DSW.NjR;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public class AlY extends YFl implements NjR.YFl {
    private int NjR;

    /* JADX INFO: renamed from: eT */
    private Handler f63427eT;

    /* JADX INFO: renamed from: nc */
    private int f63428nc;

    public AlY(Context context) {
        super(context);
        this.f63428nc = 5000;
        this.f63427eT = new NjR(Looper.getMainLooper(), this);
    }

    @Override // com.bytedance.adsdk.ugeno.DSW.NjR.YFl
    public void YFl(Message message) {
        if (message.what != 1001) {
            return;
        }
        this.YFl.YFl(this.f63431Sg, this.f63433vc, this.f63432tN.m56471Sg());
        if (this.NjR <= 0) {
            this.f63427eT.sendEmptyMessageDelayed(1001, this.f63428nc);
        } else {
            this.f63427eT.removeMessages(1001);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.AlY.p098Sg.YFl
    public boolean YFl(Object... objArr) {
        Map<String, String> map = this.f63434wN;
        if (map != null) {
            this.NjR = C5843tN.YFl(map.get("loop"), 0);
            this.f63428nc = C5843tN.YFl(this.f63434wN.get(IronSourceConstants.EVENTS_DURATION), 5000);
        }
        this.f63427eT.sendEmptyMessageDelayed(1001, this.f63428nc);
        return true;
    }
}
