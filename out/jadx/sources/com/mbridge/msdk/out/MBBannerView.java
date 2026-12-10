package com.mbridge.msdk.out;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.p250d.C16320b;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.mbbanner.common.p278d.C16571a;
import com.mbridge.msdk.mbbanner.p274a.C16551a;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public class MBBannerView extends RelativeLayout implements BaseExtraInterfaceForHandler {
    private String bidToken;
    private C16551a controller;
    private boolean hadAttached;
    private boolean isVisible;
    private BannerAdListener mBannerAdListener;
    private MBridgeIds mBridgeIds;
    private String unitId;

    public MBBannerView(Context context) {
        this(context, null);
    }

    public MBBannerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MBBannerView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.hadAttached = false;
        this.isVisible = false;
        C16315c.m112030m().m111973a(context);
    }

    private void callbackAndReportFail(C16456c c16456c, C16309b c16309b) {
        String strM111952b = "";
        if (c16309b != null) {
            try {
                strM111952b = c16309b.m111952b();
            } catch (Throwable th) {
                C16489af.m112967b("BannerView", th.getMessage());
            }
        }
        c16456c.m112683a(c16309b);
        c16456c.m112699c(true);
        C16571a.m113402a("2000047", c16456c, null);
        BannerAdListener bannerAdListener = this.mBannerAdListener;
        if (bannerAdListener != null) {
            bannerAdListener.onLoadFailed(this.mBridgeIds, strM111952b);
        }
    }

    private void delayedNotify() {
        postDelayed(new Runnable() { // from class: com.mbridge.msdk.out.MBBannerView.1
            @Override // java.lang.Runnable
            public void run() {
                if (MBBannerView.this.controller == null || C16320b.f122820c) {
                    return;
                }
                MBBannerView.this.controller.m113257c(true);
            }
        }, 200L);
    }

    private void updateAttachedState(boolean z2) {
        this.hadAttached = z2;
        C16551a c16551a = this.controller;
        if (c16551a != null) {
            c16551a.m113255b(z2);
        }
    }

    public String getCreativeIdWithUnitId() {
        C16551a c16551a = this.controller;
        return c16551a != null ? c16551a.m113254b() : "";
    }

    public String getRequestId() {
        C16551a c16551a = this.controller;
        return c16551a != null ? c16551a.m113247a() : "";
    }

    public void init(BannerSize bannerSize, String str, String str2) {
        this.unitId = str2;
        this.mBridgeIds = new MBridgeIds(TextUtils.isEmpty(str) ? "" : str, str2);
        String strM113065e = C16494ak.m113065e(str2);
        if (!TextUtils.isEmpty(strM113065e)) {
            C16494ak.m113050b(str2, strM113065e);
        }
        C16551a c16551a = new C16551a(this, bannerSize, str, str2);
        this.controller = c16551a;
        c16551a.m113257c(this.isVisible);
        this.controller.m113255b(this.hadAttached);
    }

    public void load() {
        String strM113401a = C16571a.m113401a(this.bidToken);
        C16456c c16456cM113400a = C16571a.m113400a(this.unitId, strM113401a);
        c16456cM113400a.m112716i("0");
        C16551a c16551a = this.controller;
        if (c16551a != null) {
            c16551a.m113255b(this.hadAttached);
            this.controller.m113252a("", strM113401a);
        } else {
            C16309b c16309b = new C16309b(880042);
            c16309b.m111953b(strM113401a);
            callbackAndReportFail(c16456cM113400a, c16309b);
        }
    }

    public void loadFromBid(String str) {
        this.bidToken = str;
        String strM113401a = C16571a.m113401a(str);
        C16456c c16456cM113400a = C16571a.m113400a(this.unitId, strM113401a);
        c16456cM113400a.m112716i("1");
        if (this.controller == null) {
            C16309b c16309b = new C16309b(880042);
            c16309b.m111953b(strM113401a);
            callbackAndReportFail(c16456cM113400a, c16309b);
        } else if (TextUtils.isEmpty(str)) {
            C16309b c16309b2 = new C16309b(880035);
            c16309b2.m111953b(strM113401a);
            callbackAndReportFail(c16456cM113400a, c16309b2);
        } else {
            this.controller.m113255b(this.hadAttached);
            this.controller.m113248a(0);
            this.controller.m113252a(str, strM113401a);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        updateAttachedState(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        updateAttachedState(false);
    }

    public void onPause() {
        if (this.controller == null || !TextUtils.isEmpty(this.bidToken)) {
            return;
        }
        this.controller.m113259e();
    }

    public void onResume() {
        if (this.controller == null || !TextUtils.isEmpty(this.bidToken) || C16320b.f122820c) {
            return;
        }
        this.controller.m113260f();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        C16551a c16551a = this.controller;
        if (c16551a != null) {
            c16551a.m113249a(i3, i4, i5, i6);
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i3) {
        super.onVisibilityChanged(view, i3);
        this.isVisible = i3 == 0;
        C16551a c16551a = this.controller;
        if (c16551a != null) {
            if (i3 == 0) {
                delayedNotify();
            } else {
                c16551a.m113257c(false);
            }
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i3) {
        super.onWindowVisibilityChanged(i3);
        this.isVisible = i3 == 0;
        if (this.controller != null) {
            if (i3 == 0) {
                delayedNotify();
            } else {
                if (C16320b.f122820c) {
                    return;
                }
                this.controller.m113257c(false);
            }
        }
    }

    public void release() {
        if (this.mBannerAdListener != null) {
            this.mBannerAdListener = null;
        }
        C16551a c16551a = this.controller;
        if (c16551a != null) {
            c16551a.m113250a((BannerAdListener) null);
            this.controller.m113256c();
        }
        removeAllViews();
    }

    public void setAllowShowCloseBtn(boolean z2) {
        C16551a c16551a = this.controller;
        if (c16551a != null) {
            c16551a.m113253a(z2);
        }
    }

    public void setBannerAdListener(BannerAdListener bannerAdListener) {
        this.mBannerAdListener = bannerAdListener;
        C16551a c16551a = this.controller;
        if (c16551a != null) {
            c16551a.m113250a(bannerAdListener);
        }
    }

    @Override // com.mbridge.msdk.out.BaseExtraInterfaceForHandler
    public void setExtraInfo(JSONObject jSONObject) {
        C16315c.m112030m().m111977a(this.unitId, jSONObject);
    }

    public void setRefreshTime(int i3) {
        C16551a c16551a = this.controller;
        if (c16551a == null || i3 < 0) {
            return;
        }
        c16551a.m113248a(i3);
    }

    public void updateBannerSize(BannerSize bannerSize) {
        C16551a c16551a = this.controller;
        if (c16551a != null) {
            c16551a.m113251a(bannerSize);
        }
    }
}
