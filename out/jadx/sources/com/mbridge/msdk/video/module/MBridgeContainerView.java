package com.mbridge.msdk.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.C16390n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C16464g;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.foundation.tools.C16521s;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import com.mbridge.msdk.video.dynview.moffer.C17286a;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17256b;
import com.mbridge.msdk.video.dynview.p328i.C17269a;
import com.mbridge.msdk.video.dynview.widget.MBridgeOrderCampView;
import com.mbridge.msdk.video.module.p334a.InterfaceC17366a;
import com.mbridge.msdk.video.module.p334a.p335a.C17373g;
import com.mbridge.msdk.video.module.p334a.p335a.C17375i;
import com.mbridge.msdk.video.module.p334a.p335a.C17377k;
import com.mbridge.msdk.video.module.p334a.p335a.C17378l;
import com.mbridge.msdk.video.module.p336b.C17383b;
import com.mbridge.msdk.video.signal.InterfaceC17501f;
import com.mbridge.msdk.video.signal.InterfaceC17505h;
import com.mbridge.msdk.video.signal.factory.C17503b;
import io.appmetrica.analytics.BuildConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class MBridgeContainerView extends MBridgeBaseView implements InterfaceC17501f, InterfaceC17505h {

    /* JADX INFO: renamed from: A */
    private int f126323A;

    /* JADX INFO: renamed from: B */
    private boolean f126324B;

    /* JADX INFO: renamed from: C */
    private boolean f126325C;

    /* JADX INFO: renamed from: D */
    private boolean f126326D;

    /* JADX INFO: renamed from: E */
    private boolean f126327E;

    /* JADX INFO: renamed from: F */
    private boolean f126328F;

    /* JADX INFO: renamed from: G */
    private boolean f126329G;

    /* JADX INFO: renamed from: H */
    private int f126330H;

    /* JADX INFO: renamed from: I */
    private boolean f126331I;

    /* JADX INFO: renamed from: J */
    private boolean f126332J;

    /* JADX INFO: renamed from: K */
    private int f126333K;

    /* JADX INFO: renamed from: L */
    private int f126334L;

    /* JADX INFO: renamed from: M */
    private int f126335M;

    /* JADX INFO: renamed from: N */
    private int f126336N;

    /* JADX INFO: renamed from: O */
    private int f126337O;

    /* JADX INFO: renamed from: P */
    private String f126338P;

    /* JADX INFO: renamed from: Q */
    private C17503b f126339Q;

    /* JADX INFO: renamed from: R */
    private boolean f126340R;

    /* JADX INFO: renamed from: S */
    private boolean f126341S;

    /* JADX INFO: renamed from: T */
    private List<CampaignEx> f126342T;

    /* JADX INFO: renamed from: m */
    private MBridgePlayableView f126343m;

    /* JADX INFO: renamed from: n */
    private MBridgeClickCTAView f126344n;

    /* JADX INFO: renamed from: o */
    private MBridgeClickMiniCardView f126345o;

    /* JADX INFO: renamed from: p */
    private MBridgeNativeEndCardView f126346p;

    /* JADX INFO: renamed from: q */
    private MBridgeH5EndCardView f126347q;

    /* JADX INFO: renamed from: r */
    private MBridgeVastEndCardView f126348r;

    /* JADX INFO: renamed from: s */
    private MBridgeLandingPageView f126349s;

    /* JADX INFO: renamed from: t */
    private MBridgeVideoEndCoverView f126350t;

    /* JADX INFO: renamed from: u */
    private MBridgeAlertWebview f126351u;

    /* JADX INFO: renamed from: v */
    private MBridgeOrderCampView f126352v;

    /* JADX INFO: renamed from: w */
    private String f126353w;

    /* JADX INFO: renamed from: x */
    private int f126354x;

    /* JADX INFO: renamed from: y */
    private int f126355y;

    /* JADX INFO: renamed from: z */
    private int f126356z;

    public MBridgeContainerView(Context context) {
        super(context);
        this.f126355y = 1;
        this.f126356z = 1;
        this.f126323A = 1;
        this.f126324B = false;
        this.f126325C = false;
        this.f126326D = false;
        this.f126327E = true;
        this.f126328F = false;
        this.f126329G = false;
        this.f126331I = false;
        this.f126332J = false;
        this.f126340R = false;
        this.f126341S = false;
        this.f126342T = new ArrayList();
    }

    public MBridgeContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f126355y = 1;
        this.f126356z = 1;
        this.f126323A = 1;
        this.f126324B = false;
        this.f126325C = false;
        this.f126326D = false;
        this.f126327E = true;
        this.f126328F = false;
        this.f126329G = false;
        this.f126331I = false;
        this.f126332J = false;
        this.f126340R = false;
        this.f126341S = false;
        this.f126342T = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    private void m115319a() {
        CampaignEx campaignEx = this.f126295b;
        if (campaignEx != null) {
            boolean zIsDynamicView = campaignEx.isDynamicView();
            boolean zM113084l = C16494ak.m113084l(this.f126295b.getendcard_url());
            if (zIsDynamicView && !zM113084l && !this.f126295b.isMraid()) {
                m115325e();
                return;
            }
        }
        if (this.f126355y != 2 || this.f126331I) {
            m115325e();
        } else {
            m115323b();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m115320a(View view) {
        if (view != null) {
            try {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(view);
                }
            } catch (Throwable th) {
                C16489af.m112968b(MBridgeBaseView.TAG, th.getMessage(), th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m115322a(C17503b c17503b, Integer num) {
        CampaignEx campaignEx;
        InterfaceC17366a interfaceC17366a;
        CampaignEx campaignEx2;
        this.f126339Q = c17503b;
        CampaignEx campaignEx3 = this.f126295b;
        if (campaignEx3 != null) {
            if (num == null) {
                num = Integer.valueOf(campaignEx3.getVideo_end_type());
            }
            if (!isLast()) {
                m115328h();
            }
            int iIntValue = num.intValue();
            if (iIntValue != 1) {
                if (iIntValue == 3) {
                    if (this.f126348r == null) {
                        this.f126348r = new MBridgeVastEndCardView(this.f126294a);
                    }
                    this.f126348r.setCampaign(this.f126295b);
                    this.f126348r.setNotifyListener(new C17378l(this.notifyListener));
                    this.f126348r.preLoadData(c17503b);
                    return;
                }
                if (iIntValue == 4) {
                    if (this.f126349s == null) {
                        this.f126349s = new MBridgeLandingPageView(this.f126294a);
                    }
                    this.f126349s.setCampaign(this.f126295b);
                    this.f126349s.setNotifyListener(new C17375i(this.notifyListener));
                    return;
                }
                if (iIntValue != 5) {
                    if (this.f126355y == 2) {
                        boolean zIsDynamicView = this.f126295b.isDynamicView();
                        boolean zM113084l = C16494ak.m113084l(this.f126295b.getendcard_url());
                        if ((zIsDynamicView && !zM113084l && (campaignEx2 = this.f126295b) != null && !campaignEx2.isMraid()) || (campaignEx = this.f126295b) == null || campaignEx.getAdSpaceT() == 2) {
                            return;
                        }
                        if (this.f126347q == null) {
                            this.f126347q = new MBridgeH5EndCardView(this.f126294a);
                            try {
                                C16458e c16458e = new C16458e();
                                c16458e.m112758a("type", 3);
                                C16457d.m112733a().m112742a("2000154", this.f126295b, c16458e);
                            } catch (Throwable th) {
                                C16489af.m112967b(MBridgeBaseView.TAG, th.getMessage());
                            }
                        }
                        if (this.f126295b.getDynamicTempCode() == 5 && (interfaceC17366a = this.notifyListener) != null && (interfaceC17366a instanceof C17377k)) {
                            ((C17377k) interfaceC17366a).m115484a(this.f126295b);
                        }
                        this.f126347q.setCampaign(this.f126295b);
                        this.f126347q.setCloseDelayShowTime(this.f126356z);
                        this.f126347q.setNotifyListener(new C17375i(this.notifyListener));
                        this.f126347q.setUnitId(this.f126353w);
                        this.f126347q.setNotchValue(this.f126338P, this.f126333K, this.f126334L, this.f126335M, this.f126336N);
                        this.f126347q.preLoadData(c17503b);
                        if (this.f126326D) {
                            return;
                        }
                        addView(this.f126347q);
                        return;
                    }
                    CampaignEx campaignEx4 = this.f126295b;
                    int iM112251b = (campaignEx4 == null || campaignEx4.getRewardTemplateMode() == null) ? 0 : this.f126295b.getRewardTemplateMode().m112251b();
                    if (this.f126346p == null) {
                        CampaignEx campaignEx5 = this.f126295b;
                        if (campaignEx5 == null || !campaignEx5.isDynamicView()) {
                            Context context = this.f126294a;
                            CampaignEx campaignEx6 = this.f126295b;
                            boolean z2 = campaignEx6 != null && campaignEx6.getAdSpaceT() == 2;
                            CampaignEx campaignEx7 = this.f126295b;
                            MBridgeNativeEndCardView mBridgeNativeEndCardView = new MBridgeNativeEndCardView(context, null, false, -1, z2, iM112251b, campaignEx7 == null ? 0 : campaignEx7.getMof_tplid());
                            this.f126346p = mBridgeNativeEndCardView;
                            mBridgeNativeEndCardView.setCampaign(this.f126295b);
                        } else {
                            m115329i();
                        }
                    }
                    this.f126346p.setLayout();
                    if (this.f126295b.isDynamicView()) {
                        if (C17286a.m115280a().m115286a(this.f126295b.getRequestId() + "_" + this.f126295b.getId())) {
                            try {
                                C17286a.m115280a().m115283a(this.f126346p, this.f126295b.getRequestId() + "_" + this.f126295b.getId(), new C17375i(this.notifyListener));
                            } catch (Exception e3) {
                                C16489af.m112967b(MBridgeBaseView.TAG, e3.getMessage());
                            }
                        } else {
                            try {
                                String strM113098a = C16500aq.m113098a(this.f126295b.getendcard_url(), "mof");
                                if (!TextUtils.isEmpty(strM113098a) && Integer.parseInt(strM113098a) == 1) {
                                    C17286a.m115280a().m115285a(this.f126295b, this.f126346p, new C17375i(this.notifyListener), 2);
                                }
                            } catch (Exception e4) {
                                C16489af.m112967b(MBridgeBaseView.TAG, e4.getMessage());
                            }
                        }
                    }
                    this.f126346p.setUnitId(this.f126353w);
                    this.f126346p.setCloseBtnDelay(this.f126356z);
                    this.f126346p.setNotifyListener(new C17375i(this.notifyListener));
                    this.f126346p.preLoadData(c17503b);
                    this.f126346p.setNotchPadding(this.f126333K, this.f126334L, this.f126335M, this.f126336N);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m115323b() {
        if (this.f126347q == null) {
            m115322a(this.f126339Q, 2);
        }
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f126347q;
        if (mBridgeH5EndCardView == null || !mBridgeH5EndCardView.isLoadSuccess()) {
            m115325e();
            MBridgeH5EndCardView mBridgeH5EndCardView2 = this.f126347q;
            if (mBridgeH5EndCardView2 != null) {
                mBridgeH5EndCardView2.reportRenderResult("timeout", 3);
                this.f126347q.setError(true);
            }
        } else {
            this.f126331I = true;
            addView(this.f126347q);
            webviewshow();
            onConfigurationChanged(getResources().getConfiguration());
            this.f126347q.excuteTask();
            this.f126347q.setNotchValue(this.f126338P, this.f126333K, this.f126334L, this.f126335M, this.f126336N);
            C16390n c16390n = new C16390n();
            c16390n.m112434f(this.f126295b.getRequestId());
            c16390n.m112436g(this.f126295b.getRequestIdNotice());
            c16390n.m112432e(this.f126295b.getId());
            c16390n.m112428d(this.f126295b.isMraid() ? C16390n.f123011a : C16390n.f123012b);
            C16464g.m112802d(c16390n, this.f126294a, this.f126353w);
        }
        MBridgeH5EndCardView mBridgeH5EndCardView3 = this.f126347q;
        if (mBridgeH5EndCardView3 != null) {
            mBridgeH5EndCardView3.setUnitId(this.f126353w);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m115324b(int i3) {
        if (i3 != -3) {
            if (i3 != -2) {
                if (this.f126344n == null) {
                    this.f126344n = new MBridgeClickCTAView(this.f126294a);
                }
                this.f126344n.setCampaign(this.f126295b);
                this.f126344n.setUnitId(this.f126353w);
                this.f126344n.setNotifyListener(new C17375i(this.notifyListener));
                this.f126344n.preLoadData(this.f126339Q);
                return;
            }
            CampaignEx campaignEx = this.f126295b;
            if (campaignEx == null || campaignEx.getVideo_end_type() != 2) {
                return;
            }
            if (this.f126345o == null) {
                this.f126345o = new MBridgeClickMiniCardView(this.f126294a);
            }
            this.f126345o.setCampaign(this.f126295b);
            MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f126345o;
            mBridgeClickMiniCardView.setNotifyListener(new C17373g(mBridgeClickMiniCardView, this.notifyListener));
            this.f126345o.preLoadData(this.f126339Q);
            setMatchParent();
            m115326f();
            m115328h();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m115325e() {
        this.f126355y = 1;
        if (this.f126346p == null) {
            m115322a(this.f126339Q, 2);
        }
        addView(this.f126346p);
        onConfigurationChanged(getResources().getConfiguration());
        this.f126346p.notifyShowListener();
        this.f126341S = true;
        bringToFront();
    }

    /* JADX INFO: renamed from: f */
    private void m115326f() {
        if (this.f126345o == null) {
            m115324b(-2);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13, -1);
        if (this.f126326D && this.f126327E) {
            this.f126327E = false;
            layoutParams.width = 1;
            layoutParams.height = 1;
        }
        addView(this.f126345o, layoutParams);
    }

    /* JADX INFO: renamed from: g */
    private void m115327g() {
        if (this.f126351u == null) {
            MBridgeAlertWebview mBridgeAlertWebview = new MBridgeAlertWebview(this.f126294a);
            this.f126351u = mBridgeAlertWebview;
            mBridgeAlertWebview.setUnitId(this.f126353w);
            this.f126351u.setCampaign(this.f126295b);
        }
        this.f126351u.preLoadData(this.f126339Q);
    }

    /* JADX INFO: renamed from: h */
    private void m115328h() {
        this.f126325C = false;
        this.f126341S = false;
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            int i3 = 0;
            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                View childAt = viewGroup.getChildAt(i3);
                if (childAt instanceof MBridgeContainerView) {
                    i3++;
                } else {
                    viewGroup.bringChildToFront(childAt);
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m115329i() {
        int i3;
        CampaignEx campaignEx = this.f126295b;
        if (campaignEx == null) {
            return;
        }
        String str = campaignEx.getendcard_url();
        if (TextUtils.isEmpty(str)) {
            i3 = 404;
        } else {
            try {
                i3 = Integer.parseInt(C16500aq.m113098a(str, "ecid"));
            } catch (Throwable th) {
                C16489af.m112967b(MBridgeBaseView.TAG, th.getMessage());
                i3 = 404;
            }
        }
        this.f126346p = new MBridgeNativeEndCardView(this.f126294a, null, true, i3, this.f126295b.getAdSpaceT() == 2, this.f126304k, this.f126295b.getMof_tplid());
        if (this.f126295b.getDynamicTempCode() != 5) {
            this.f126346p.setCampaign(this.f126295b);
            return;
        }
        InterfaceC17366a interfaceC17366a = this.notifyListener;
        if (interfaceC17366a != null && (interfaceC17366a instanceof C17377k)) {
            ((C17377k) interfaceC17366a).m115484a(this.f126295b);
        }
        this.f126346p.setCampaign(this.f126295b);
    }

    public void addOrderViewData(List<CampaignEx> list) {
        if (list == null) {
            return;
        }
        this.f126342T = list;
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (view == null) {
            C16489af.m112967b(MBridgeBaseView.TAG, "view is null");
        } else {
            m115320a(view);
            super.addView(view);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (view == null) {
            C16489af.m112967b(MBridgeBaseView.TAG, "view is null");
        } else {
            m115320a(view);
            super.addView(view, layoutParams);
        }
    }

    public boolean canBackPress() {
        if (this.f126346p != null) {
            return false;
        }
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f126347q;
        if (mBridgeH5EndCardView != null) {
            return mBridgeH5EndCardView.canBackPress();
        }
        MBridgeLandingPageView mBridgeLandingPageView = this.f126349s;
        if (mBridgeLandingPageView != null) {
            return mBridgeLandingPageView.canBackPress();
        }
        MBridgePlayableView mBridgePlayableView = this.f126343m;
        if (mBridgePlayableView != null) {
            return mBridgePlayableView.canBackPress();
        }
        return false;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17501f
    public void configurationChanged(int i3, int i4, int i5) {
        MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f126345o;
        if (mBridgeClickMiniCardView == null || mBridgeClickMiniCardView.getVisibility() != 0) {
            return;
        }
        this.f126345o.resizeMiniCard(i3, i4);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void defaultShow() {
        super.defaultShow();
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17501f
    public boolean endCardShowing() {
        return this.f126324B;
    }

    public boolean endcardIsPlayable() {
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f126347q;
        return mBridgeH5EndCardView != null && mBridgeH5EndCardView.isPlayable();
    }

    public MBridgeH5EndCardView getH5EndCardView() {
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f126347q;
        return mBridgeH5EndCardView == null ? this.f126343m : mBridgeH5EndCardView;
    }

    public CampaignEx getReSetCampaign() {
        if (!this.f126295b.isDynamicView() || !TextUtils.isEmpty(this.f126295b.getendcard_url())) {
            return null;
        }
        int size = this.f126342T.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            if (this.f126342T.get(i4) != null && this.f126342T.get(i4).getId() == this.f126295b.getId()) {
                i3 = i4 - 1;
                break;
            }
        }
        if (i3 < 0 || i3 >= size || this.f126342T.get(i3) == null) {
            return null;
        }
        return this.f126342T.get(i3);
    }

    public boolean getShowingTransparent() {
        return this.f126326D;
    }

    public String getUnitID() {
        return this.f126353w;
    }

    public int getVideoInteractiveType() {
        return this.f126354x;
    }

    public int getVideoSkipTime() {
        return this.f126330H;
    }

    public void handlerPlayableException(String str) {
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f126347q;
        if (mBridgeH5EndCardView != null) {
            mBridgeH5EndCardView.handlerPlayableException(str);
            if (!this.f126331I) {
                return;
            }
        }
        m115319a();
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17501f
    public void hideAlertWebview() {
        if (isLast()) {
            return;
        }
        if (this.f126340R && !this.f126341S) {
            m115328h();
            this.f126340R = false;
        }
        MBridgeAlertWebview mBridgeAlertWebview = this.f126351u;
        if (mBridgeAlertWebview == null || mBridgeAlertWebview.getParent() == null) {
            return;
        }
        removeView(this.f126351u);
        MBridgeClickCTAView mBridgeClickCTAView = this.f126344n;
        if (mBridgeClickCTAView == null || mBridgeClickCTAView.getParent() == null) {
            return;
        }
        setWrapContent();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams).addRule(12, -1);
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
        setVisibility(0);
    }

    public void install(CampaignEx campaignEx) {
        this.notifyListener.mo115024a(105, campaignEx);
    }

    public boolean isLast() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        return viewGroup != null && viewGroup.indexOfChild(this) == 0;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17501f
    public void ivRewardAdsWithoutVideo(String str) {
        this.notifyListener.mo115024a(InterfaceC13347c3.d.b.f99513d, str);
    }

    public boolean miniCardLoaded() {
        MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f126345o;
        return mBridgeClickMiniCardView != null && mBridgeClickMiniCardView.isLoadSuccess();
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17501f
    public boolean miniCardShowing() {
        return this.f126325C;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17505h
    public void notifyCloseBtn(int i3) {
        MBridgePlayableView mBridgePlayableView = this.f126343m;
        if (mBridgePlayableView != null) {
            mBridgePlayableView.notifyCloseBtn(i3);
        }
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f126347q;
        if (mBridgeH5EndCardView != null) {
            mBridgeH5EndCardView.notifyCloseBtn(i3);
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        MBridgeBaseView[] mBridgeBaseViewArr = {this.f126343m, this.f126344n, this.f126345o, this.f126346p, this.f126347q, this.f126348r, this.f126349s, this.f126350t};
        for (int i3 = 0; i3 < 8; i3++) {
            MBridgeBaseView mBridgeBaseView = mBridgeBaseViewArr[i3];
            if (mBridgeBaseView != null && (mBridgeBaseView instanceof MBridgeClickMiniCardView)) {
                mBridgeBaseView.onSelfConfigurationChanged(configuration);
            } else if (mBridgeBaseView != null && mBridgeBaseView.getVisibility() == 0 && mBridgeBaseView.getParent() != null && !isLast()) {
                mBridgeBaseView.onSelfConfigurationChanged(configuration);
            }
        }
    }

    public void onEndcardBackPress() {
        if (this.f126346p != null || this.f126348r != null) {
            this.notifyListener.mo115024a(104, "");
            try {
                C17286a.m115280a().m115287b();
                return;
            } catch (Exception e3) {
                C16489af.m112967b(MBridgeBaseView.TAG, e3.getMessage());
                return;
            }
        }
        if (this.f126349s != null) {
            this.notifyListener.mo115024a(InterfaceC13347c3.d.b.f99513d, "");
            return;
        }
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f126347q;
        if (mBridgeH5EndCardView != null) {
            mBridgeH5EndCardView.onBackPress();
        }
    }

    public void onMiniEndcardBackPress() {
        if (this.f126325C) {
            this.notifyListener.mo115024a(107, "");
        }
    }

    public void onPlayableBackPress() {
        MBridgePlayableView mBridgePlayableView = this.f126343m;
        if (mBridgePlayableView != null) {
            mBridgePlayableView.onBackPress();
        }
    }

    public void orientation(Configuration configuration) {
        MBridgeH5EndCardView[] mBridgeH5EndCardViewArr = {this.f126343m, this.f126345o, this.f126347q, this.f126351u};
        for (int i3 = 0; i3 < 4; i3++) {
            MBridgeH5EndCardView mBridgeH5EndCardView = mBridgeH5EndCardViewArr[i3];
            if (mBridgeH5EndCardView != null && mBridgeH5EndCardView.getVisibility() == 0) {
                mBridgeH5EndCardView.orientation(getResources().getConfiguration());
            }
        }
    }

    public void preLoadData(final C17503b c17503b) {
        this.f126339Q = c17503b;
        CampaignEx campaignEx = this.f126295b;
        if (campaignEx != null) {
            if (campaignEx.getPlayable_ads_without_video() == 2) {
                if (this.f126343m == null) {
                    this.f126343m = new MBridgePlayableView(this.f126294a);
                }
                this.f126343m.setCloseDelayShowTime(this.f126356z);
                this.f126343m.setPlayCloseBtnTm(this.f126323A);
                this.f126343m.setCampaign(this.f126295b);
                this.f126343m.setNotifyListener(new C17375i(this.notifyListener) { // from class: com.mbridge.msdk.video.module.MBridgeContainerView.4
                    @Override // com.mbridge.msdk.video.module.p334a.p335a.C17375i, com.mbridge.msdk.video.module.p334a.p335a.C17372f, com.mbridge.msdk.video.module.p334a.InterfaceC17366a
                    /* JADX INFO: renamed from: a */
                    public final void mo115024a(int i3, Object obj) {
                        super.mo115024a(i3, obj);
                        if (i3 == 100) {
                            MBridgeContainerView.this.webviewshow();
                            MBridgeContainerView mBridgeContainerView = MBridgeContainerView.this;
                            mBridgeContainerView.onConfigurationChanged(mBridgeContainerView.getResources().getConfiguration());
                            C16390n c16390n = new C16390n();
                            c16390n.m112434f(MBridgeContainerView.this.f126295b.getRequestId());
                            c16390n.m112436g(MBridgeContainerView.this.f126295b.getRequestIdNotice());
                            c16390n.m112432e(MBridgeContainerView.this.f126295b.getId());
                            c16390n.m112428d(MBridgeContainerView.this.f126295b.isMraid() ? C16390n.f123011a : C16390n.f123012b);
                            MBridgeContainerView mBridgeContainerView2 = MBridgeContainerView.this;
                            C16464g.m112802d(c16390n, mBridgeContainerView2.f126294a, mBridgeContainerView2.f126353w);
                        }
                    }
                });
                this.f126343m.preLoadData(c17503b);
            } else {
                m115324b(this.f126354x);
                if (this.f126295b.isDynamicView()) {
                    try {
                        m115322a(c17503b, Integer.valueOf(this.f126295b.getVideo_end_type()));
                    } catch (Throwable th) {
                        C16489af.m112967b(MBridgeBaseView.TAG, th.getMessage());
                        new Handler(Looper.getMainLooper()).postAtFrontOfQueue(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeContainerView.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                MBridgeContainerView mBridgeContainerView = MBridgeContainerView.this;
                                mBridgeContainerView.m115322a(c17503b, Integer.valueOf(mBridgeContainerView.f126295b.getVideo_end_type()));
                            }
                        });
                    }
                    if (!C16494ak.m113084l(this.f126295b.getendcard_url())) {
                        try {
                            String strM113098a = C16500aq.m113098a(this.f126295b.getendcard_url(), "mof");
                            if (!TextUtils.isEmpty(strM113098a) && Integer.parseInt(strM113098a) == 1) {
                                C17286a.m115280a().m115284a(this.f126295b, 2);
                            }
                        } catch (Exception e3) {
                            C16489af.m112967b(MBridgeBaseView.TAG, e3.getMessage());
                        }
                    }
                } else {
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeContainerView.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            MBridgeContainerView mBridgeContainerView = MBridgeContainerView.this;
                            mBridgeContainerView.m115322a(c17503b, Integer.valueOf(mBridgeContainerView.f126295b.getVideo_end_type()));
                        }
                    }, getVideoSkipTime());
                }
            }
            m115327g();
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17501f
    public void readyStatus(int i3) {
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f126347q;
        if (mBridgeH5EndCardView != null) {
            mBridgeH5EndCardView.readyStatus(i3);
        }
    }

    public void release() {
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f126347q;
        if (mBridgeH5EndCardView != null) {
            mBridgeH5EndCardView.release();
            this.f126347q = null;
        }
        MBridgePlayableView mBridgePlayableView = this.f126343m;
        if (mBridgePlayableView != null) {
            mBridgePlayableView.release();
        }
        MBridgeLandingPageView mBridgeLandingPageView = this.f126349s;
        if (mBridgeLandingPageView != null) {
            mBridgeLandingPageView.release();
        }
        MBridgeNativeEndCardView mBridgeNativeEndCardView = this.f126346p;
        if (mBridgeNativeEndCardView != null) {
            mBridgeNativeEndCardView.clearMoreOfferBitmap();
            this.f126346p.release();
        }
        if (this.notifyListener != null) {
            this.notifyListener = null;
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17501f
    public void resizeMiniCard(int i3, int i4, int i5) {
        MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f126345o;
        if (mBridgeClickMiniCardView != null) {
            mBridgeClickMiniCardView.resizeMiniCard(i3, i4);
            this.f126345o.setRadius(i5);
            removeAllViews();
            setMatchParent();
            this.f126341S = true;
            bringToFront();
            m115326f();
        }
    }

    public void setCloseDelayTime(int i3) {
        this.f126356z = i3;
    }

    public void setEndscreenType(int i3) {
        this.f126355y = i3;
    }

    public void setJSFactory(C17503b c17503b) {
        this.f126339Q = c17503b;
    }

    public void setMBridgeClickMiniCardViewTransparent() {
        MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f126345o;
        if (mBridgeClickMiniCardView != null) {
            mBridgeClickMiniCardView.setMBridgeClickMiniCardViewTransparent();
            this.f126345o.setMBridgeClickMiniCardViewClickable(false);
        }
    }

    public void setNotchPadding(int i3, int i4, int i5, int i6, int i7) {
        C16489af.m112967b(MBridgeBaseView.TAG, "NOTCH ContainerView " + String.format("%1s-%2s-%3s-%4s-%5s", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i3)));
        this.f126337O = i3;
        this.f126333K = i4;
        this.f126334L = i5;
        this.f126335M = i6;
        this.f126336N = i7;
        this.f126338P = C16521s.m113169a(i3, i4, i5, i6, i7);
        MBridgeNativeEndCardView mBridgeNativeEndCardView = this.f126346p;
        if (mBridgeNativeEndCardView != null) {
            mBridgeNativeEndCardView.setNotchPadding(i4, i5, i6, i7);
        }
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f126347q;
        if (mBridgeH5EndCardView != null && mBridgeH5EndCardView.f126381p != null) {
            mBridgeH5EndCardView.setNotchValue(this.f126338P, i4, i5, i6, i7);
            C16633g.m113557a().m113559a((WebView) this.f126347q.f126381p, "oncutoutfetched", Base64.encodeToString(this.f126338P.getBytes(), 0));
        }
        MBridgePlayableView mBridgePlayableView = this.f126343m;
        if (mBridgePlayableView != null && mBridgePlayableView.f126381p != null) {
            mBridgePlayableView.setNotchValue(this.f126338P, i4, i5, i6, i7);
            C16633g.m113557a().m113559a((WebView) this.f126343m.f126381p, "oncutoutfetched", Base64.encodeToString(this.f126338P.getBytes(), 0));
        }
        MBridgeOrderCampView mBridgeOrderCampView = this.f126352v;
        if (mBridgeOrderCampView != null) {
            mBridgeOrderCampView.setNotchPadding(i4, i5, i6, i7);
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void setNotifyListener(InterfaceC17366a interfaceC17366a) {
        super.setNotifyListener(interfaceC17366a);
        MBridgeBaseView[] mBridgeBaseViewArr = {this.f126343m, this.f126344n, this.f126345o, this.f126346p, this.f126347q, this.f126348r, this.f126349s, this.f126350t};
        for (int i3 = 0; i3 < 8; i3++) {
            MBridgeBaseView mBridgeBaseView = mBridgeBaseViewArr[i3];
            if (mBridgeBaseView != null) {
                if (mBridgeBaseView instanceof MBridgeClickMiniCardView) {
                    mBridgeBaseView.setNotifyListener(new C17373g(this.f126345o, interfaceC17366a));
                } else {
                    mBridgeBaseView.setNotifyListener(new C17375i(interfaceC17366a));
                }
            }
        }
    }

    public void setOnPause() {
        MBridgeNativeEndCardView mBridgeNativeEndCardView = this.f126346p;
        if (mBridgeNativeEndCardView != null) {
            mBridgeNativeEndCardView.setOnPause();
        }
    }

    public void setOnResume() {
        MBridgeNativeEndCardView mBridgeNativeEndCardView = this.f126346p;
        if (mBridgeNativeEndCardView != null) {
            mBridgeNativeEndCardView.setOnResume();
        }
    }

    public void setPlayCloseBtnTm(int i3) {
        this.f126323A = i3;
    }

    public void setRewardStatus(boolean z2) {
        this.f126332J = z2;
    }

    public void setShowingTransparent(boolean z2) {
        this.f126326D = z2;
    }

    public void setUnitID(String str) {
        this.f126353w = str;
    }

    public void setVideoInteractiveType(int i3) {
        CampaignEx campaignEx = this.f126295b;
        if (campaignEx == null || !campaignEx.isDynamicView()) {
            this.f126354x = i3;
            return;
        }
        int iM115217a = C17269a.m115217a(this.f126295b);
        if (iM115217a == 100) {
            this.f126354x = i3;
        } else {
            this.f126354x = iM115217a;
        }
    }

    public void setVideoSkipTime(int i3) {
        this.f126330H = i3;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17501f
    public boolean showAlertWebView() {
        MBridgeAlertWebview mBridgeAlertWebview = this.f126351u;
        if (mBridgeAlertWebview == null || !mBridgeAlertWebview.isLoadSuccess()) {
            return false;
        }
        setMatchParent();
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup.indexOfChild(this) != viewGroup.getChildCount() - 1 && !this.f126341S) {
            removeAllViews();
            bringToFront();
            this.f126340R = true;
        }
        MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f126345o;
        if (mBridgeClickMiniCardView != null && mBridgeClickMiniCardView.getParent() != null) {
            return false;
        }
        if (this.f126351u == null) {
            m115327g();
        }
        MBridgeAlertWebview mBridgeAlertWebview2 = this.f126351u;
        if (mBridgeAlertWebview2 != null && mBridgeAlertWebview2.getParent() != null) {
            removeView(this.f126351u);
        }
        addView(this.f126351u);
        setBackgroundColor(0);
        this.f126351u.webviewshow();
        return true;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17501f
    public void showEndcard(int i3) {
        CampaignEx campaignEx = this.f126295b;
        if (campaignEx != null) {
            if (i3 == 1) {
                this.notifyListener.mo115024a(104, "");
            } else if (i3 == 100) {
                if (campaignEx.getPlayable_ads_without_video() == 2) {
                    this.f126329G = true;
                }
                m115320a(this.f126343m);
                setMatchParent();
                m115325e();
            } else if (i3 == 3) {
                removeAllViews();
                setMatchParent();
                if (this.f126348r == null) {
                    m115322a(this.f126339Q, 3);
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(13, -1);
                addView(this.f126348r, layoutParams);
                this.f126348r.notifyShowListener();
                this.f126341S = true;
                bringToFront();
            } else if (i3 == 4) {
                this.notifyListener.mo115024a(113, "");
                removeAllViews();
                setMatchParent();
                if (this.f126349s == null) {
                    m115322a(this.f126339Q, 4);
                }
                this.f126349s.setUnitId(this.f126353w);
                this.f126349s.preLoadData(this.f126339Q);
                addView(this.f126349s);
                this.f126341S = true;
                bringToFront();
            } else if (i3 != 5) {
                removeAllViews();
                setMatchParent();
                this.f126341S = true;
                bringToFront();
                m115319a();
                this.notifyListener.mo115024a(117, "");
            } else {
                this.notifyListener.mo115024a(106, "");
            }
        }
        this.f126324B = true;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17501f
    public void showMiniCard(int i3, int i4, int i5, int i6, int i7) {
        MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f126345o;
        if (mBridgeClickMiniCardView != null) {
            mBridgeClickMiniCardView.setMiniCardLocation(i3, i4, i5, i6);
            this.f126345o.setRadius(i7);
            this.f126345o.setCloseVisible(8);
            this.f126345o.setClickable(false);
            removeAllViews();
            setMatchParent();
            this.f126341S = true;
            bringToFront();
            m115326f();
            if (this.f126328F) {
                return;
            }
            this.f126328F = true;
            this.notifyListener.mo115024a(InterfaceC13347c3.d.b.f99516g, "");
            this.notifyListener.mo115024a(117, "");
        }
    }

    public void showOrderCampView() {
        MBridgeOrderCampView mBridgeOrderCampView = new MBridgeOrderCampView(this.f126294a);
        this.f126352v = mBridgeOrderCampView;
        mBridgeOrderCampView.setCampaignExes(this.f126342T);
        InterfaceC17366a interfaceC17366a = this.notifyListener;
        if (interfaceC17366a != null && (interfaceC17366a instanceof C17377k)) {
            ((C17377k) interfaceC17366a).m115486a(this.f126342T);
        }
        this.f126352v.setNotifyListener(new C17375i(this.notifyListener));
        this.f126352v.setRewarded(this.f126332J);
        this.f126352v.setNotchPadding(this.f126333K, this.f126334L, this.f126335M, this.f126336N);
        this.f126352v.setCampOrderViewBuildCallback(new InterfaceC17256b() { // from class: com.mbridge.msdk.video.module.MBridgeContainerView.3
            @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17256b
            /* JADX INFO: renamed from: a */
            public final void mo115172a() {
                InterfaceC17366a interfaceC17366a2 = MBridgeContainerView.this.notifyListener;
                if (interfaceC17366a2 != null) {
                    interfaceC17366a2.mo115024a(117, "");
                }
            }

            @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17256b
            /* JADX INFO: renamed from: b */
            public final void mo115173b() {
                if (MBridgeContainerView.this.f126295b.getAdSpaceT() == 2) {
                    MBridgeContainerView.this.showVideoEndCover();
                } else {
                    MBridgeContainerView mBridgeContainerView = MBridgeContainerView.this;
                    mBridgeContainerView.showEndcard(mBridgeContainerView.f126295b.getVideo_end_type());
                }
            }
        });
        this.f126352v.createView(this);
    }

    public void showPlayableView() {
        if (this.f126295b == null || this.f126329G) {
            return;
        }
        removeAllViews();
        setMatchParent();
        if (this.f126343m == null) {
            preLoadData(this.f126339Q);
        }
        addView(this.f126343m);
        MBridgePlayableView mBridgePlayableView = this.f126343m;
        if (mBridgePlayableView != null) {
            mBridgePlayableView.setUnitId(this.f126353w);
            CampaignEx campaignEx = this.f126295b;
            if (campaignEx != null && campaignEx.isMraid() && this.f126295b.getPlayable_ads_without_video() == 2) {
                this.f126343m.setCloseVisible(0);
            }
            this.f126343m.setNotchValue(this.f126338P, this.f126333K, this.f126334L, this.f126335M, this.f126336N);
        }
        this.f126341S = true;
        bringToFront();
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17501f
    public void showVideoClickView(int i3) {
        CampaignEx campaignEx;
        if (this.f126295b != null) {
            if (i3 == -1) {
                if (isLast() || endCardShowing()) {
                    return;
                }
                m115328h();
                return;
            }
            if (i3 == 1) {
                if (this.f126324B) {
                    return;
                }
                MBridgeH5EndCardView mBridgeH5EndCardView = this.f126347q;
                if (mBridgeH5EndCardView != null && mBridgeH5EndCardView.getParent() != null) {
                    removeView(this.f126347q);
                }
                MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f126345o;
                if (mBridgeClickMiniCardView != null && mBridgeClickMiniCardView.getParent() != null) {
                    removeView(this.f126345o);
                }
                MBridgeClickCTAView mBridgeClickCTAView = this.f126344n;
                if (mBridgeClickCTAView == null || mBridgeClickCTAView.getParent() == null) {
                    try {
                        CampaignEx campaignEx2 = this.f126295b;
                        if (campaignEx2 != null && campaignEx2.getPlayable_ads_without_video() == 1) {
                            this.f126341S = true;
                            if (this.f126344n == null) {
                                m115324b(-1);
                            }
                            if (this.f126344n != null && ((campaignEx = this.f126295b) == null || !campaignEx.isDynamicView())) {
                                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                                layoutParams.addRule(12, -1);
                                addView(this.f126344n, 0, layoutParams);
                            }
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
                if (isLast()) {
                    bringToFront();
                    return;
                }
                return;
            }
            if (i3 != 2) {
                return;
            }
            MBridgeClickCTAView mBridgeClickCTAView2 = this.f126344n;
            if (mBridgeClickCTAView2 != null && mBridgeClickCTAView2.getParent() != null) {
                removeView(this.f126344n);
            }
            MBridgeAlertWebview mBridgeAlertWebview = this.f126351u;
            if (mBridgeAlertWebview == null || mBridgeAlertWebview.getParent() == null) {
                MBridgeClickMiniCardView mBridgeClickMiniCardView2 = this.f126345o;
                if (mBridgeClickMiniCardView2 == null || mBridgeClickMiniCardView2.getParent() == null) {
                    try {
                        CampaignEx campaignEx3 = this.f126295b;
                        if (campaignEx3 != null && campaignEx3.getPlayable_ads_without_video() == 1) {
                            setMatchParent();
                            m115326f();
                        }
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                }
                if (!miniCardLoaded()) {
                    m115328h();
                    return;
                }
                MBridgeH5EndCardView mBridgeH5EndCardView2 = this.f126347q;
                if (mBridgeH5EndCardView2 != null && mBridgeH5EndCardView2.getParent() != null) {
                    removeView(this.f126347q);
                }
                this.notifyListener.mo115024a(InterfaceC13347c3.d.b.f99519j, "");
                CampaignEx campaignEx4 = this.f126295b;
                if (campaignEx4 != null && !campaignEx4.isHasReportAdTrackPause()) {
                    this.f126295b.setHasReportAdTrackPause(true);
                    C17383b.m115513f(this.f126294a, this.f126295b);
                }
                if (this.f126326D) {
                    this.notifyListener.mo115024a(BuildConfig.API_LEVEL, "");
                } else {
                    this.f126341S = true;
                    bringToFront();
                    webviewshow();
                    onConfigurationChanged(getResources().getConfiguration());
                }
                this.f126325C = true;
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17501f
    public void showVideoEndCover() {
        removeAllViews();
        setMatchParent();
        MBridgeVideoEndCoverView mBridgeVideoEndCoverView = this.f126350t;
        if (mBridgeVideoEndCoverView == null) {
            C17503b c17503b = this.f126339Q;
            this.f126339Q = c17503b;
            if (mBridgeVideoEndCoverView == null) {
                MBridgeVideoEndCoverView mBridgeVideoEndCoverView2 = new MBridgeVideoEndCoverView(this.f126294a);
                this.f126350t = mBridgeVideoEndCoverView2;
                mBridgeVideoEndCoverView2.setCampaign(this.f126295b);
                this.f126350t.setNotifyListener(new C17375i(this.notifyListener));
                this.f126350t.preLoadData(c17503b);
            }
        }
        addView(this.f126350t);
        onConfigurationChanged(getResources().getConfiguration());
        this.f126341S = true;
        bringToFront();
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17505h
    public void toggleCloseBtn(int i3) {
        MBridgePlayableView mBridgePlayableView = this.f126343m;
        if (mBridgePlayableView != null) {
            mBridgePlayableView.toggleCloseBtn(i3);
        }
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f126347q;
        if (mBridgeH5EndCardView != null) {
            mBridgeH5EndCardView.toggleCloseBtn(i3);
        }
    }

    public void triggerCloseBtn(String str) {
        try {
            C16458e c16458e = new C16458e();
            c16458e.m112758a("type", 2);
            C16457d.m112733a().m112746a("2000152", c16458e);
            C16457d.m112733a().m112741a("2000134", this.f126295b);
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
            }
        }
        if (this.f126295b != null) {
            this.notifyListener.mo115024a(122, "");
            this.notifyListener.mo115024a(104, "");
        }
    }

    public void webviewshow() {
        try {
            C16458e c16458e = new C16458e();
            c16458e.m112758a("type", 3);
            C16457d.m112733a().m112742a("2000133", this.f126295b, c16458e);
        } catch (Exception unused) {
        }
        MBridgeH5EndCardView[] mBridgeH5EndCardViewArr = {this.f126343m, this.f126345o, this.f126347q, this.f126351u};
        for (int i3 = 0; i3 < 4; i3++) {
            MBridgeH5EndCardView mBridgeH5EndCardView = mBridgeH5EndCardViewArr[i3];
            if (mBridgeH5EndCardView != null && mBridgeH5EndCardView.getVisibility() == 0 && mBridgeH5EndCardView.getParent() != null && !isLast()) {
                mBridgeH5EndCardView.webviewshow();
            }
        }
    }
}
