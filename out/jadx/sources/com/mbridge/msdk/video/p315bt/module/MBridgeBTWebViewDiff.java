package com.mbridge.msdk.video.p315bt.module;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.mbridge.msdk.click.C16185a;
import com.mbridge.msdk.click.InterfaceC16199i;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C16465h;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.video.signal.p338a.C17397k;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MBridgeBTWebViewDiff extends BTBaseView implements InterfaceC16199i, InterfaceC16621b {
    public C17397k jsCommon;
    public WindVaneWebView webView;

    public MBridgeBTWebViewDiff(Context context) {
        super(context);
    }

    public MBridgeBTWebViewDiff(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void open(String str) {
        try {
            String clickURL = this.f125804b.getClickURL();
            if (!TextUtils.isEmpty(str)) {
                this.f125804b.setClickURL(str);
                reportOpen(str);
            }
            C16185a c16185a = new C16185a(getContext(), this.f125805c);
            c16185a.m111554a(this);
            c16185a.m111555a(this.f125804b);
            this.f125804b.setClickURL(clickURL);
        } catch (Throwable th) {
            C16489af.m112967b(BTBaseView.TAG, th.getMessage());
        }
    }

    public void reportOpen(String str) {
        try {
            CampaignEx mraidCampaign = getMraidCampaign();
            if (mraidCampaign != null) {
                new C16465h(getContext()).m112810a(mraidCampaign.getRequestId(), mraidCampaign.getRequestIdNotice(), mraidCampaign.getId(), this.f125805c, str, this.f125804b.isBidCampaign());
            }
        } catch (Throwable th) {
            C16489af.m112964a(BTBaseView.TAG, th.getMessage());
        }
    }

    public void setChinaAlertInstallState(C17397k c17397k) {
    }
}
