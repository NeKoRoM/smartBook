package com.mbridge.msdk.click;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.scheme.applet.AppletSchemeCallBack;
import com.mbridge.msdk.scheme.applet.AppletsModel;

/* JADX INFO: renamed from: com.mbridge.msdk.click.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C16197g extends AppletSchemeCallBack {

    /* JADX INFO: renamed from: a */
    private final NativeListener.NativeTrackingListener f122007a;

    /* JADX INFO: renamed from: b */
    private final CampaignEx f122008b;

    /* JADX INFO: renamed from: c */
    private final AppletsModel f122009c;

    /* JADX INFO: renamed from: d */
    private final C16185a f122010d;

    public C16197g(NativeListener.NativeTrackingListener nativeTrackingListener, CampaignEx campaignEx, AppletsModel appletsModel, C16185a c16185a) {
        this.f122007a = nativeTrackingListener;
        this.f122008b = campaignEx;
        this.f122009c = appletsModel;
        this.f122010d = c16185a;
    }

    @Override // com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
    protected final void onRequestFailed(int i3, String str, String str2) {
        CampaignEx campaignEx = this.f122008b;
        if (campaignEx == null || this.f122009c == null) {
            return;
        }
        try {
            NativeListener.NativeTrackingListener nativeTrackingListener = this.f122007a;
            if (nativeTrackingListener != null) {
                try {
                    nativeTrackingListener.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("DefaultAppletSchemeCallBack", e3.getMessage());
                    }
                }
            }
            this.f122009c.setUserClick(false);
            this.f122009c.setRequestingFinish();
            this.f122008b.setClickURL(str2);
            C16185a c16185a = this.f122010d;
            if (c16185a != null) {
                try {
                    c16185a.m111555a(this.f122008b);
                } catch (Exception e4) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("DefaultAppletSchemeCallBack", e4.getMessage());
                    }
                }
            }
        } catch (Exception e5) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("DefaultAppletSchemeCallBack", e5.getMessage());
            }
        }
    }

    @Override // com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
    protected final void onRequestStart() {
    }

    @Override // com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
    protected final void onRequestSuccess(String str) {
        CampaignEx campaignEx = this.f122008b;
        if (campaignEx == null || this.f122009c == null) {
            return;
        }
        try {
            NativeListener.NativeTrackingListener nativeTrackingListener = this.f122007a;
            if (nativeTrackingListener != null) {
                try {
                    nativeTrackingListener.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("DefaultAppletSchemeCallBack", e3.getMessage());
                    }
                }
            }
            this.f122009c.setUserClick(false);
            this.f122009c.setRequestingFinish();
            this.f122008b.setDeepLinkUrl(str);
            C16185a c16185a = this.f122010d;
            if (c16185a != null) {
                try {
                    c16185a.m111555a(this.f122008b);
                } catch (Exception e4) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("DefaultAppletSchemeCallBack", e4.getMessage());
                    }
                }
            }
        } catch (Exception e5) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("DefaultAppletSchemeCallBack", e5.getMessage());
            }
        }
    }
}
