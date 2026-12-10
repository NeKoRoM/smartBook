package com.mbridge.msdk.video.module;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.webkit.URLUtil;
import android.webkit.WebView;
import com.mbridge.msdk.click.C16191c;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16493aj;
import com.mbridge.msdk.mbsignalcommon.base.InterfaceC16591a;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import com.mbridge.msdk.out.BaseTrackingListener;
import com.mbridge.msdk.video.signal.factory.C17503b;

/* JADX INFO: loaded from: classes14.dex */
public class MBridgeLandingPageView extends MBridgeH5EndCardView {

    /* JADX INFO: renamed from: com.mbridge.msdk.video.module.MBridgeLandingPageView$a */
    /* JADX INFO: loaded from: classes11.dex */
    private static final class C17320a implements InterfaceC16591a {
        private C17320a() {
        }

        @Override // com.mbridge.msdk.mbsignalcommon.base.InterfaceC16591a
        /* JADX INFO: renamed from: a */
        public final boolean mo113455a(String str) {
            if (TextUtils.isEmpty(str) || URLUtil.isNetworkUrl(str)) {
                return false;
            }
            C16493aj.m113003a(C16315c.m112030m().m111984c(), str, (BaseTrackingListener) null);
            return true;
        }
    }

    public MBridgeLandingPageView(Context context) {
        super(context);
    }

    public MBridgeLandingPageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    /* JADX INFO: renamed from: a */
    protected final String mo115305a() {
        CampaignEx campaignEx = this.f126295b;
        if (campaignEx != null) {
            return C16191c.m111601a(campaignEx.getClickURL(), "-999", "-999");
        }
        return null;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView, com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
        super.init(context);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    public void preLoadData(C17503b c17503b) {
        if (this.f126298e) {
            this.f126381p.setFilter(new C17320a());
        }
        super.preLoadData(c17503b);
        setVisibility(0);
        setCloseVisible(0);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    public void webviewshow() {
        try {
            C16489af.m112964a(MBridgeBaseView.TAG, "webviewshow");
            C16633g.m113557a().m113559a((WebView) this.f126381p, "webviewshow", "");
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }
}
