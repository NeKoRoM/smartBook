package com.mbridge.msdk.mbbanner.common.p277c;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.click.C16185a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C16465h;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16493aj;
import com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16558c;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.p229c.C16184k;

/* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.common.c.c */
/* JADX INFO: loaded from: classes14.dex */
public final class C16563c extends C16564d {
    public C16563c(MBBannerView mBBannerView, InterfaceC16558c interfaceC16558c, String str, String str2, boolean z2, C16184k c16184k) {
        super(mBBannerView, interfaceC16558c, str, str2, z2, c16184k);
    }

    @Override // com.mbridge.msdk.mbbanner.common.p277c.C16564d
    /* JADX INFO: renamed from: a */
    public final void mo113326a(CampaignEx campaignEx, boolean z2, String str) {
        if (this.f123890d) {
            if (this.f123892f == null) {
                this.f123892f = new C16185a(C16315c.m112030m().m111984c(), this.f123891e);
            }
            this.f123892f.m111558a(new NativeListener.TrackingExListener() { // from class: com.mbridge.msdk.mbbanner.common.c.c.1
                @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
                public final void onDismissLoading(Campaign campaign) {
                }

                @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
                public final void onDownloadFinish(Campaign campaign) {
                }

                @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
                public final void onDownloadProgress(int i3) {
                }

                @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
                public final void onDownloadStart(Campaign campaign) {
                }

                @Override // com.mbridge.msdk.out.BaseTrackingListener
                public final void onFinishRedirection(Campaign campaign, String str2) {
                    C16493aj.m113007a(campaign, C16563c.this.f123889c);
                }

                @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
                public final boolean onInterceptDefaultLoadingDialog() {
                    return false;
                }

                @Override // com.mbridge.msdk.out.NativeListener.TrackingExListener
                public final void onLeaveApp() {
                    InterfaceC16558c interfaceC16558c = C16563c.this.f123887a;
                    if (interfaceC16558c != null) {
                        interfaceC16558c.mo113265b();
                    }
                }

                @Override // com.mbridge.msdk.out.BaseTrackingListener
                public final void onRedirectionFailed(Campaign campaign, String str2) {
                    C16493aj.m113007a(campaign, C16563c.this.f123889c);
                }

                @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
                public final void onShowLoading(Campaign campaign) {
                }

                @Override // com.mbridge.msdk.out.BaseTrackingListener
                public final void onStartRedirection(Campaign campaign, String str2) {
                    C16493aj.m113009b(campaign, C16563c.this.f123889c);
                }
            });
            campaignEx.setCampaignUnitId(this.f123891e);
            this.f123892f.m111555a(campaignEx);
            if (!this.f123888b.isReportClick()) {
                this.f123888b.setReportClick(true);
                Context contextM111984c = C16315c.m112030m().m111984c();
                if (campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().m112367l() != null) {
                    C16185a.m111529a(contextM111984c, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().m112367l(), false, false);
                }
            }
            InterfaceC16558c interfaceC16558c = this.f123887a;
            if (interfaceC16558c != null) {
                interfaceC16558c.mo113261a();
            }
            if (!z2 || TextUtils.isEmpty(str)) {
                return;
            }
            String str2 = this.f123891e;
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                new C16465h(C16315c.m112030m().m111984c()).m112810a(campaignEx.getRequestId(), campaignEx.getRequestIdNotice(), campaignEx.getId(), str2, str, campaignEx.isBidCampaign());
            } catch (Exception e3) {
                C16489af.m112967b("BannerReport", e3.getMessage());
            }
        }
    }
}
