package com.mbridge.msdk.video.module;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.mbridge.msdk.click.C16185a;
import com.mbridge.msdk.click.InterfaceC16199i;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C16465h;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b;
import com.mbridge.msdk.video.signal.InterfaceC17505h;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes7.dex */
public abstract class MBridgeH5EndCardViewDiff extends MBridgeBaseView implements InterfaceC16199i, InterfaceC16621b, InterfaceC17505h {
    public String unitId;

    public MBridgeH5EndCardViewDiff(Context context) {
        super(context);
    }

    public MBridgeH5EndCardViewDiff(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void open(String str) {
        try {
            String clickURL = this.f126295b.getClickURL();
            if (!TextUtils.isEmpty(str)) {
                this.f126295b.setClickURL(str);
                reportOpen(str);
            }
            C16185a c16185a = new C16185a(getContext(), this.unitId);
            c16185a.m111554a(this);
            c16185a.m111555a(this.f126295b);
            this.f126295b.setClickURL(clickURL);
            this.notifyListener.mo115024a(WebSocketProtocol.PAYLOAD_SHORT, "");
        } catch (Exception e3) {
            C16489af.m112967b(MBridgeBaseView.TAG, e3.getMessage());
        }
    }

    public void reportOpen(String str) {
        CampaignEx mraidCampaign = getMraidCampaign();
        if (mraidCampaign != null) {
            new C16465h(getContext()).m112810a(mraidCampaign.getRequestId(), mraidCampaign.getRequestIdNotice(), mraidCampaign.getId(), this.unitId, str, this.f126295b.isBidCampaign());
        }
    }
}
