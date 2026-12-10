package com.mbridge.msdk.video.module;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.json.C14170v8;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.download.download.HTMLResourceManager;
import com.mbridge.msdk.foundation.entity.C16390n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p250d.C16320b;
import com.mbridge.msdk.foundation.p250d.InterfaceC16318a;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.C16396b;
import com.mbridge.msdk.foundation.same.p260g.C16417a;
import com.mbridge.msdk.foundation.same.report.C16464g;
import com.mbridge.msdk.foundation.same.report.C16465h;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16493aj;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16499ap;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.mbsignalcommon.mraid.C16620a;
import com.mbridge.msdk.mbsignalcommon.mraid.C16623d;
import com.mbridge.msdk.mbsignalcommon.p285b.C16588b;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.video.signal.factory.C17503b;
import com.mbridge.msdk.videocommon.p342d.C17517a;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import java.io.File;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class MBridgeH5EndCardView extends MBridgeH5EndCardViewDiff {

    /* JADX INFO: renamed from: A */
    private boolean f126363A;

    /* JADX INFO: renamed from: B */
    private boolean f126364B;

    /* JADX INFO: renamed from: C */
    private int f126365C;

    /* JADX INFO: renamed from: D */
    private long f126366D;

    /* JADX INFO: renamed from: E */
    private boolean f126367E;

    /* JADX INFO: renamed from: F */
    private boolean f126368F;

    /* JADX INFO: renamed from: G */
    private boolean f126369G;

    /* JADX INFO: renamed from: H */
    private boolean f126370H;

    /* JADX INFO: renamed from: I */
    private boolean f126371I;

    /* JADX INFO: renamed from: J */
    private boolean f126372J;

    /* JADX INFO: renamed from: K */
    private boolean f126373K;

    /* JADX INFO: renamed from: L */
    private boolean f126374L;

    /* JADX INFO: renamed from: M */
    private String f126375M;

    /* JADX INFO: renamed from: N */
    private boolean f126376N;

    /* JADX INFO: renamed from: O */
    private boolean f126377O;

    /* JADX INFO: renamed from: m */
    protected View f126378m;

    /* JADX INFO: renamed from: n */
    protected RelativeLayout f126379n;

    /* JADX INFO: renamed from: o */
    protected ImageView f126380o;

    /* JADX INFO: renamed from: p */
    protected WindVaneWebView f126381p;

    /* JADX INFO: renamed from: q */
    protected Handler f126382q;

    /* JADX INFO: renamed from: r */
    protected String f126383r;

    /* JADX INFO: renamed from: s */
    protected boolean f126384s;

    /* JADX INFO: renamed from: t */
    protected boolean f126385t;

    /* JADX INFO: renamed from: u */
    Handler f126386u;

    /* JADX INFO: renamed from: v */
    boolean f126387v;

    /* JADX INFO: renamed from: w */
    private boolean f126388w;

    /* JADX INFO: renamed from: x */
    private boolean f126389x;

    /* JADX INFO: renamed from: y */
    private int f126390y;

    /* JADX INFO: renamed from: z */
    private int f126391z;

    /* JADX INFO: renamed from: com.mbridge.msdk.video.module.MBridgeH5EndCardView$a */
    /* JADX INFO: loaded from: classes9.dex */
    private class RunnableC17313a implements Runnable {

        /* JADX INFO: renamed from: b */
        private MBridgeH5EndCardView f126399b;

        public RunnableC17313a(MBridgeH5EndCardView mBridgeH5EndCardView) {
            this.f126399b = mBridgeH5EndCardView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Handler handler;
            try {
                Thread.sleep(300L);
            } catch (InterruptedException e3) {
                C16489af.m112967b("CloseRunnable", e3.getMessage());
            }
            MBridgeH5EndCardView mBridgeH5EndCardView = this.f126399b;
            if (mBridgeH5EndCardView == null || (handler = mBridgeH5EndCardView.f126386u) == null) {
                return;
            }
            handler.sendEmptyMessage(100);
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.video.module.MBridgeH5EndCardView$b */
    /* JADX INFO: loaded from: classes9.dex */
    private class RunnableC17314b implements Runnable {

        /* JADX INFO: renamed from: b */
        private MBridgeH5EndCardView f126401b;

        public RunnableC17314b(MBridgeH5EndCardView mBridgeH5EndCardView) {
            this.f126401b = mBridgeH5EndCardView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MBridgeH5EndCardView mBridgeH5EndCardView = this.f126401b;
            if (mBridgeH5EndCardView == null || mBridgeH5EndCardView.f126364B) {
                return;
            }
            this.f126401b.f126364B = true;
            this.f126401b.f126384s = false;
            MBridgeH5EndCardView.this.reportRenderResult("timeout", 5);
            this.f126401b.notifyListener.mo115024a(127, "");
            C16489af.m112964a(MBridgeBaseView.TAG, "notify TYPE_NOTIFY_SHOW_NATIVE_ENDCARD");
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.video.module.MBridgeH5EndCardView$c */
    /* JADX INFO: loaded from: classes.dex */
    private static class RunnableC17315c implements Runnable {

        /* JADX INFO: renamed from: a */
        private MBridgeH5EndCardView f126402a;

        /* JADX INFO: renamed from: b */
        private int f126403b;

        public RunnableC17315c(MBridgeH5EndCardView mBridgeH5EndCardView, int i3) {
            this.f126402a = mBridgeH5EndCardView;
            this.f126403b = i3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MBridgeH5EndCardView mBridgeH5EndCardView = this.f126402a;
            if (mBridgeH5EndCardView == null || mBridgeH5EndCardView.f126295b == null) {
                return;
            }
            try {
                if (mBridgeH5EndCardView.f126363A) {
                    C16489af.m112969c(MBridgeBaseView.TAG, "insertEndCardReadyState hasInsertLoadEndCardReport true return");
                    return;
                }
                this.f126402a.f126363A = true;
                C16390n c16390n = new C16390n("m_download_end", 12, (this.f126403b * 1000) + "", this.f126402a.f126295b.getendcard_url(), this.f126402a.f126295b.getId(), this.f126402a.unitId, "ready timeout", (C16499ap.m113096b(this.f126402a.f126295b.getendcard_url()) && this.f126402a.f126295b.getendcard_url().contains(".zip")) ? "1" : "2");
                try {
                    if (this.f126402a.f126295b.getAdType() == 287) {
                        c16390n.m112429d("3");
                    } else if (this.f126402a.f126295b.getAdType() == 94) {
                        c16390n.m112429d("1");
                    } else if (this.f126402a.f126295b.getAdType() == 42) {
                        c16390n.m112429d("2");
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                c16390n.m112434f(this.f126402a.f126295b.getRequestId());
                c16390n.m112460s(this.f126402a.f126295b.getCurrentLocalRid());
                c16390n.m112436g(this.f126402a.f126295b.getRequestIdNotice());
                c16390n.m112425c(this.f126402a.f126295b.getAdSpaceT());
                this.f126402a.isLoadSuccess();
            } catch (Throwable th) {
                C16489af.m112968b(MBridgeBaseView.TAG, th.getMessage(), th);
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.video.module.MBridgeH5EndCardView$d */
    /* JADX INFO: loaded from: classes11.dex */
    private class RunnableC17316d implements Runnable {

        /* JADX INFO: renamed from: b */
        private MBridgeH5EndCardView f126405b;

        public RunnableC17316d(MBridgeH5EndCardView mBridgeH5EndCardView) {
            this.f126405b = mBridgeH5EndCardView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MBridgeH5EndCardView mBridgeH5EndCardView = this.f126405b;
            if (mBridgeH5EndCardView != null) {
                mBridgeH5EndCardView.f126371I = true;
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.video.module.MBridgeH5EndCardView$e */
    /* JADX INFO: loaded from: classes9.dex */
    private class RunnableC17317e implements Runnable {

        /* JADX INFO: renamed from: b */
        private MBridgeH5EndCardView f126407b;

        public RunnableC17317e(MBridgeH5EndCardView mBridgeH5EndCardView) {
            this.f126407b = mBridgeH5EndCardView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MBridgeH5EndCardView mBridgeH5EndCardView = this.f126407b;
            if (mBridgeH5EndCardView != null) {
                mBridgeH5EndCardView.f126372J = true;
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.video.module.MBridgeH5EndCardView$f */
    /* JADX INFO: loaded from: classes13.dex */
    private class RunnableC17318f implements Runnable {

        /* JADX INFO: renamed from: b */
        private MBridgeH5EndCardView f126409b;

        public RunnableC17318f(MBridgeH5EndCardView mBridgeH5EndCardView) {
            this.f126409b = mBridgeH5EndCardView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MBridgeH5EndCardView mBridgeH5EndCardView = this.f126409b;
            if (mBridgeH5EndCardView != null) {
                if (!mBridgeH5EndCardView.f126373K) {
                    MBridgeH5EndCardView.this.setCloseVisible(0);
                }
                this.f126409b.f126368F = true;
            }
        }
    }

    public MBridgeH5EndCardView(Context context) {
        super(context);
        this.f126388w = false;
        this.f126382q = new Handler();
        this.f126384s = false;
        this.f126385t = false;
        this.f126389x = false;
        this.f126390y = 1;
        this.f126391z = 1;
        this.f126363A = false;
        this.f126364B = false;
        this.f126365C = 1;
        this.f126366D = 0L;
        this.f126367E = false;
        this.f126368F = false;
        this.f126369G = false;
        this.f126370H = false;
        this.f126371I = false;
        this.f126372J = false;
        this.f126373K = false;
        this.f126374L = false;
        this.f126375M = "";
        this.f126386u = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.video.module.MBridgeH5EndCardView.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                super.handleMessage(message);
                if (message.what != 100) {
                    return;
                }
                if (MBridgeH5EndCardView.this.f126367E) {
                    MBridgeH5EndCardView.this.notifyListener.mo115024a(122, "");
                }
                MBridgeH5EndCardView.this.notifyListener.mo115024a(InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS, "");
            }
        };
        this.f126376N = false;
        this.f126377O = false;
        this.f126387v = false;
    }

    public MBridgeH5EndCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f126388w = false;
        this.f126382q = new Handler();
        this.f126384s = false;
        this.f126385t = false;
        this.f126389x = false;
        this.f126390y = 1;
        this.f126391z = 1;
        this.f126363A = false;
        this.f126364B = false;
        this.f126365C = 1;
        this.f126366D = 0L;
        this.f126367E = false;
        this.f126368F = false;
        this.f126369G = false;
        this.f126370H = false;
        this.f126371I = false;
        this.f126372J = false;
        this.f126373K = false;
        this.f126374L = false;
        this.f126375M = "";
        this.f126386u = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.video.module.MBridgeH5EndCardView.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                super.handleMessage(message);
                if (message.what != 100) {
                    return;
                }
                if (MBridgeH5EndCardView.this.f126367E) {
                    MBridgeH5EndCardView.this.notifyListener.mo115024a(122, "");
                }
                MBridgeH5EndCardView.this.notifyListener.mo115024a(InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS, "");
            }
        };
        this.f126376N = false;
        this.f126377O = false;
        this.f126387v = false;
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m115331a(MBridgeH5EndCardView mBridgeH5EndCardView, long j3, boolean z2) {
        String str;
        int i3;
        int i4;
        try {
            if (mBridgeH5EndCardView.f126363A) {
                return;
            }
            mBridgeH5EndCardView.f126363A = true;
            String str2 = (C16499ap.m113096b(mBridgeH5EndCardView.f126295b.getendcard_url()) && mBridgeH5EndCardView.f126295b.getendcard_url().contains(".zip")) ? "1" : "2";
            if (z2) {
                str = "ready timeout";
                i3 = 12;
                i4 = 2;
            } else if (mBridgeH5EndCardView.f126365C == 2) {
                str = "ready no";
                i3 = 11;
                i4 = 3;
            } else {
                str = "ready yes";
                i3 = 10;
                i4 = 1;
            }
            int i5 = i4;
            String str3 = str;
            C16390n c16390n = new C16390n("m_download_end", i3, j3 + "", mBridgeH5EndCardView.f126295b.getendcard_url(), mBridgeH5EndCardView.f126295b.getId(), mBridgeH5EndCardView.unitId, str, str2);
            try {
                if (mBridgeH5EndCardView.f126295b.getAdType() == 287) {
                    c16390n.m112429d("3");
                } else if (mBridgeH5EndCardView.f126295b.getAdType() == 94) {
                    c16390n.m112429d("1");
                } else if (mBridgeH5EndCardView.f126295b.getAdType() == 42) {
                    c16390n.m112429d("2");
                }
            } catch (NullPointerException e3) {
                e3.printStackTrace();
            }
            c16390n.m112434f(mBridgeH5EndCardView.f126295b.getRequestId());
            c16390n.m112460s(mBridgeH5EndCardView.f126295b.getCurrentLocalRid());
            c16390n.m112436g(mBridgeH5EndCardView.f126295b.getRequestIdNotice());
            c16390n.m112425c(mBridgeH5EndCardView.f126295b.getAdSpaceT());
            try {
                C17519c c17519cM115785a = C17518b.m115780a().m115785a(C16315c.m112030m().m111997k(), mBridgeH5EndCardView.f126295b.getCampaignUnitId());
                if (c17519cM115785a != null) {
                    c16390n.m112466v(c17519cM115785a.m115844l());
                }
                C17517a c17517aM115791b = C17518b.m115780a().m115791b();
                if (c17517aM115791b != null) {
                    c16390n.m112464u(c17517aM115791b.m115768c());
                }
            } catch (Exception e4) {
                C16489af.m112967b(MBridgeBaseView.TAG, e4.getMessage());
            }
            if (mBridgeH5EndCardView.isLoadSuccess() || i5 != 1) {
                return;
            }
            c16390n.m112422b(i5);
            c16390n.m112446l(String.valueOf(j3));
            c16390n.m112432e(mBridgeH5EndCardView.f126295b.getId());
            c16390n.m112438h(str3);
            if (mBridgeH5EndCardView.f126295b.isMraid()) {
                c16390n.m112428d(C16390n.f123011a);
            } else {
                c16390n.m112450n(mBridgeH5EndCardView.f126295b.getendcard_url());
                c16390n.m112452o(str2);
                c16390n.m112428d(C16390n.f123012b);
            }
            C16464g.m112800b(c16390n, mBridgeH5EndCardView.unitId, mBridgeH5EndCardView.f126295b);
        } catch (Throwable th) {
            C16489af.m112968b(MBridgeBaseView.TAG, th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: d */
    static /* synthetic */ void m115338d(MBridgeH5EndCardView mBridgeH5EndCardView) {
        CampaignEx campaignEx = mBridgeH5EndCardView.f126295b;
        if (campaignEx == null || !campaignEx.isMraid()) {
            return;
        }
        int i3 = mBridgeH5EndCardView.getResources().getConfiguration().orientation;
        String str = "undefined";
        if (i3 != 0) {
            if (i3 == 1) {
                str = C14170v8.h.f104131D;
            } else if (i3 == 2) {
                str = C14170v8.h.f104129C;
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("orientation", str);
            jSONObject.put("locked", C13781a.f101796g);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        HashMap map = new HashMap();
        map.put(MRAIDCommunicatorUtil.KEY_PLACEMENTTYPE, "Interstitial");
        map.put("state", "default");
        map.put(MRAIDCommunicatorUtil.KEY_VIEWABLE, C13781a.f101796g);
        map.put(MRAIDCommunicatorUtil.KEY_CURRENTORIENTATION, jSONObject);
        if (mBridgeH5EndCardView.getContext() instanceof Activity) {
            float fM112908j = C16485ab.m112908j(mBridgeH5EndCardView.getContext());
            float fM112904h = C16485ab.m112904h(mBridgeH5EndCardView.getContext());
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((Activity) mBridgeH5EndCardView.getContext()).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            float f3 = displayMetrics.widthPixels;
            float f4 = displayMetrics.heightPixels;
            C16620a.m113518a().m113527b(mBridgeH5EndCardView.f126381p, fM112908j, fM112904h);
            C16620a.m113518a().m113530c(mBridgeH5EndCardView.f126381p, f3, f4);
        }
        C16620a c16620aM113518a = C16620a.m113518a();
        WindVaneWebView windVaneWebView = mBridgeH5EndCardView.f126381p;
        c16620aM113518a.m113523a(windVaneWebView, windVaneWebView.getLeft(), mBridgeH5EndCardView.f126381p.getTop(), mBridgeH5EndCardView.f126381p.getWidth(), mBridgeH5EndCardView.f126381p.getHeight());
        C16620a c16620aM113518a2 = C16620a.m113518a();
        WindVaneWebView windVaneWebView2 = mBridgeH5EndCardView.f126381p;
        c16620aM113518a2.m113528b(windVaneWebView2, windVaneWebView2.getLeft(), mBridgeH5EndCardView.f126381p.getTop(), mBridgeH5EndCardView.f126381p.getWidth(), mBridgeH5EndCardView.f126381p.getHeight());
        C16620a.m113518a().m113526a(mBridgeH5EndCardView.f126381p, map);
        C16620a.m113518a().m113521a(mBridgeH5EndCardView.f126381p, C16623d.f124110a);
        C16620a.m113518a().m113520a(mBridgeH5EndCardView.f126381p);
    }

    /* JADX INFO: renamed from: f */
    static /* synthetic */ void m115342f(MBridgeH5EndCardView mBridgeH5EndCardView) {
        try {
            CampaignEx campaignEx = mBridgeH5EndCardView.f126295b;
            if (campaignEx != null) {
                campaignEx.setCampaignUnitId(mBridgeH5EndCardView.unitId);
                C16320b.m112084a().m112103c(mBridgeH5EndCardView.unitId + "_1");
                C16320b.m112084a().m112096a(mBridgeH5EndCardView.unitId + "_2", mBridgeH5EndCardView.f126295b);
            }
            CampaignEx campaignEx2 = mBridgeH5EndCardView.f126295b;
            if (campaignEx2 == null || !campaignEx2.isMraid()) {
                return;
            }
            ImageView imageView = new ImageView(C16315c.m112030m().m111984c());
            imageView.setBackgroundResource(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_notice", "drawable"));
            ImageView imageView2 = mBridgeH5EndCardView.f126380o;
            RelativeLayout.LayoutParams layoutParams = imageView2 != null ? (RelativeLayout.LayoutParams) imageView2.getLayoutParams() : null;
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(C16494ak.m113019a(C16315c.m112030m().m111984c(), 12.0f), C16494ak.m113019a(C16315c.m112030m().m111984c(), 12.0f));
            layoutParams2.addRule(9);
            layoutParams2.addRule(10);
            if (layoutParams != null) {
                layoutParams2.leftMargin = layoutParams.rightMargin;
                layoutParams2.topMargin = layoutParams.topMargin;
                layoutParams2.width = layoutParams.width;
                layoutParams2.height = layoutParams.height;
            } else {
                layoutParams2.leftMargin = C16494ak.m113019a(C16315c.m112030m().m111984c(), 12.0f);
                layoutParams2.topMargin = C16494ak.m113019a(C16315c.m112030m().m111984c(), 12.0f);
            }
            mBridgeH5EndCardView.addView(imageView, layoutParams2);
            C16494ak.m113033a(4, imageView, mBridgeH5EndCardView.f126295b, C16315c.m112030m().m111984c(), false, new InterfaceC16318a() { // from class: com.mbridge.msdk.video.module.MBridgeH5EndCardView.5
                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void close() {
                    String string;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (C16315c.m112030m().m111984c() != null) {
                            jSONObject.put("status", 2);
                        }
                        string = jSONObject.toString();
                    } catch (Throwable th) {
                        C16489af.m112968b(MBridgeBaseView.TAG, th.getMessage(), th);
                        string = "";
                    }
                    C16633g.m113557a().m113559a((WebView) MBridgeH5EndCardView.this.f126381p, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
                }

                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void showed() {
                    String string;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (C16315c.m112030m().m111984c() != null) {
                            jSONObject.put("status", 1);
                        }
                        string = jSONObject.toString();
                    } catch (Throwable th) {
                        C16489af.m112968b(MBridgeBaseView.TAG, th.getMessage(), th);
                        string = "";
                    }
                    C16633g.m113557a().m113559a((WebView) MBridgeH5EndCardView.this.f126381p, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
                }

                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void summit(String str) {
                    String string;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (C16315c.m112030m().m111984c() != null) {
                            jSONObject.put("status", 2);
                        }
                        string = jSONObject.toString();
                    } catch (Throwable th) {
                        C16489af.m112968b(MBridgeBaseView.TAG, th.getMessage(), th);
                        string = "";
                    }
                    C16633g.m113557a().m113559a((WebView) MBridgeH5EndCardView.this.f126381p, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
                }
            });
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    protected String mo115305a() {
        CampaignEx campaignEx = this.f126295b;
        if (campaignEx == null) {
            this.f126367E = false;
            return null;
        }
        this.f126367E = true;
        if (campaignEx.isMraid()) {
            this.f126389x = false;
            String mraid = this.f126295b.getMraid();
            if (TextUtils.isEmpty(mraid)) {
                return this.f126295b.getEndScreenUrl();
            }
            File file = new File(mraid);
            try {
                if (file.exists() && file.isFile() && file.canRead()) {
                    mraid = "file:////" + mraid;
                } else {
                    mraid = this.f126295b.getEndScreenUrl();
                }
                return mraid;
            } catch (Throwable th) {
                if (!MBridgeConstans.DEBUG) {
                    return mraid;
                }
                th.printStackTrace();
                return mraid;
            }
        }
        String str = this.f126295b.getendcard_url();
        if (C16499ap.m113095a(str)) {
            this.f126389x = false;
            return this.f126295b.getEndScreenUrl();
        }
        this.f126389x = true;
        String h5ResAddress = H5DownLoadManager.getInstance().getH5ResAddress(str);
        if (!TextUtils.isEmpty(h5ResAddress)) {
            return h5ResAddress + "&native_adtype=" + this.f126295b.getAdType();
        }
        try {
            String path = Uri.parse(str).getPath();
            if (!TextUtils.isEmpty(path) && path.toLowerCase().endsWith(".zip")) {
                String endScreenUrl = this.f126295b.getEndScreenUrl();
                if (TextUtils.isEmpty(endScreenUrl)) {
                    return null;
                }
                this.f126389x = false;
                excuteTask();
                return endScreenUrl;
            }
        } catch (Throwable th2) {
            C16489af.m112967b(MBridgeBaseView.TAG, th2.getMessage());
        }
        return str + "&native_adtype=" + this.f126295b.getAdType();
    }

    /* JADX INFO: renamed from: b */
    protected RelativeLayout.LayoutParams mo115306b() {
        return new RelativeLayout.LayoutParams(-1, -1);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    /* JADX INFO: renamed from: c */
    protected final void mo115308c() {
        super.mo115308c();
        if (this.f126298e) {
            this.f126380o.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeH5EndCardView.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MBridgeH5EndCardView.this.onCloseViewClick();
                }
            });
        }
    }

    public boolean canBackPress() {
        ImageView imageView = this.f126380o;
        return imageView != null && imageView.getVisibility() == 0;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b
    public void close() {
        try {
            onCloseViewClick();
        } catch (Exception e3) {
            C16489af.m112967b(MBridgeBaseView.TAG, e3.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void defaultShow() {
        super.defaultShow();
    }

    /* JADX INFO: renamed from: e */
    protected void mo115317e() {
        if (this.f126298e) {
            setMatchParent();
        }
    }

    public void excuteEndCardShowTask(int i3) {
        this.f126382q.postDelayed(new RunnableC17315c(this, i3), i3 * 1000);
    }

    public void excuteTask() {
        if (this.f126389x || this.f126390y <= -1) {
            return;
        }
        this.f126382q.postDelayed(new RunnableC17318f(this), this.f126390y * 1000);
    }

    public void executeEndCardShow(int i3) {
        this.f126382q.postDelayed(new RunnableC17314b(this), i3 * 1000);
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b
    public void expand(String str, boolean z2) {
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b
    public CampaignEx getMraidCampaign() {
        return this.f126295b;
    }

    public void handlerPlayableException(String str) {
        if (this.f126385t) {
            return;
        }
        this.f126385t = true;
        this.f126384s = false;
        if (this.f126295b != null) {
            C16390n c16390n = new C16390n();
            c16390n.m112434f(this.f126295b.getRequestId());
            c16390n.m112436g(this.f126295b.getRequestIdNotice());
            c16390n.m112432e(this.f126295b.getId());
            c16390n.m112438h(str);
            C16464g.m112797a(c16390n, this.f126294a.getApplicationContext(), this.unitId);
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
        int iFindLayout = findLayout("mbridge_reward_endcard_h5");
        if (iFindLayout >= 0) {
            View viewInflate = this.f126296c.inflate(iFindLayout, (ViewGroup) null);
            this.f126378m = viewInflate;
            try {
                this.f126380o = (ImageView) viewInflate.findViewById(findID("mbridge_windwv_close"));
                this.f126379n = (RelativeLayout) viewInflate.findViewById(findID("mbridge_windwv_content_rl"));
                WindVaneWebView windVaneWebView = new WindVaneWebView(getContext());
                this.f126381p = windVaneWebView;
                CampaignEx campaignEx = this.f126295b;
                if (campaignEx != null) {
                    windVaneWebView.setLocalRequestId(campaignEx.getCurrentLocalRid());
                }
                this.f126381p.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                this.f126379n.addView(this.f126381p);
                this.f126298e = isNotNULL(this.f126380o, this.f126381p);
            } catch (Exception unused) {
                this.f126298e = false;
            }
            addView(this.f126378m, mo115306b());
            mo115308c();
            mo115317e();
        }
    }

    public void install(CampaignEx campaignEx) {
    }

    public boolean isLoadSuccess() {
        return this.f126384s;
    }

    public boolean isPlayable() {
        return this.f126389x;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17505h
    public void notifyCloseBtn(int i3) {
        if (i3 == 0) {
            this.f126369G = true;
        } else {
            if (i3 != 1) {
                return;
            }
            this.f126370H = true;
        }
    }

    public void onBackPress() {
        boolean z2;
        if (this.f126368F || (((z2 = this.f126369G) && this.f126370H) || (!(z2 || !this.f126371I || this.f126387v) || (!z2 && this.f126372J && this.f126387v)))) {
            onCloseViewClick();
        }
    }

    public void onCloseViewClick() {
        try {
            if (this.f126381p != null) {
                C16633g.m113557a().m113559a((WebView) this.f126381p, "onSystemDestory", "");
                new Thread(new RunnableC17313a(this)).start();
            } else {
                this.notifyListener.mo115024a(InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS, "");
                this.notifyListener.mo115024a(119, "webview is null when closing webview");
            }
        } catch (Exception e3) {
            this.notifyListener.mo115024a(InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS, "");
            this.notifyListener.mo115024a(119, "close webview exception" + e3.getMessage());
            C16489af.m112964a(MBridgeBaseView.TAG, e3.getMessage());
        }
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
    }

    @Override // com.mbridge.msdk.out.BaseTrackingListener
    public void onFinishRedirection(Campaign campaign, String str) {
        if (campaign == null) {
            return;
        }
        C16493aj.m113007a(campaign, this);
    }

    @Override // com.mbridge.msdk.out.BaseTrackingListener
    public void onRedirectionFailed(Campaign campaign, String str) {
        if (campaign == null) {
            return;
        }
        C16493aj.m113007a(campaign, this);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        orientation(configuration);
    }

    @Override // com.mbridge.msdk.out.BaseTrackingListener
    public void onStartRedirection(Campaign campaign, String str) {
        C16493aj.m113009b(campaign, this);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i3) {
        super.onVisibilityChanged(view, i3);
        if (i3 != 0 || this.f126374L) {
            return;
        }
        this.f126374L = true;
        setFocusableInTouchMode(true);
        requestFocus();
        requestFocusFromTouch();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        CampaignEx campaignEx = this.f126295b;
        if (campaignEx == null || !campaignEx.isMraid()) {
            return;
        }
        if (z2) {
            C16620a.m113518a().m113529b(this.f126381p, C13781a.f101796g);
        } else {
            C16620a.m113518a().m113529b(this.f126381p, "false");
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff, com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b
    public void open(String str) {
        super.open(str);
    }

    public void orientation(Configuration configuration) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (configuration.orientation == 2) {
                jSONObject.put("orientation", C14170v8.h.f104129C);
            } else {
                jSONObject.put("orientation", C14170v8.h.f104131D);
            }
            C16633g.m113557a().m113559a((WebView) this.f126381p, "orientation", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x014d A[EDGE_INSN: B:70:0x014d->B:71:0x014f BREAK  A[LOOP:0: B:55:0x0113->B:65:0x013d]] */
    public void preLoadData(C17503b c17503b) {
        int iM115850o;
        CampaignEx campaignEx;
        if (C16396b.m112487a().m112488a("new_bridge_reward_video") && (campaignEx = this.f126295b) != null && campaignEx.getAdSpaceT() == 2) {
            reportRenderResult("PL URL IS NULL", 3);
            this.notifyListener.mo115024a(127, "");
            this.notifyListener.mo115024a(TsExtractor.TS_STREAM_TYPE_AC3, "");
            return;
        }
        String strMo115305a = mo115305a();
        if (!this.f126298e || this.f126295b == null || TextUtils.isEmpty(strMo115305a) || this.f126381p == null) {
            reportRenderResult("PL URL IS NULL", 3);
            this.notifyListener.mo115024a(127, "");
            this.notifyListener.mo115024a(TsExtractor.TS_STREAM_TYPE_AC3, "");
        } else {
            this.f126366D = System.currentTimeMillis();
            try {
                reportRenderResult("start", 0);
            } catch (Exception unused) {
            }
            C16417a c16417a = new C16417a(this.f126295b);
            c16417a.m112558a(this.f126295b.getAppName());
            this.f126381p.setDownloadListener(c16417a);
            this.f126381p.setCampaignId(this.f126295b.getId());
            this.f126381p.setTempTypeForMetrics(3);
            CampaignEx campaignEx2 = this.f126295b;
            if (campaignEx2 != null) {
                this.f126381p.setCampaignEx(campaignEx2);
            }
            setCloseVisible(8);
            this.f126381p.setApiManagerJSFactory(c17503b);
            if (this.f126295b.isMraid()) {
                this.f126381p.setMraidObject(this);
            }
            final boolean z2 = strMo115305a.contains("wfr=1") || strMo115305a.contains("wfl=1");
            this.f126381p.setWebViewListener(new C16588b() { // from class: com.mbridge.msdk.video.module.MBridgeH5EndCardView.3
                @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16588b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
                /* JADX INFO: renamed from: a */
                public final void mo113374a(WebView webView) {
                    super.mo113374a(webView);
                    MBridgeH5EndCardView.this.setCloseVisible(0);
                }

                @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16588b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
                /* JADX INFO: renamed from: a */
                public final void mo113442a(WebView webView, int i3) {
                    super.mo113442a(webView, i3);
                    C16489af.m112969c("WindVaneWebView", "h5EncardView readyStatus:" + i3 + "- isError" + MBridgeH5EndCardView.this.f126385t);
                    MBridgeH5EndCardView.this.f126365C = i3;
                    if (!MBridgeH5EndCardView.this.f126385t) {
                        MBridgeH5EndCardView.m115331a(MBridgeH5EndCardView.this, System.currentTimeMillis() - MBridgeH5EndCardView.this.f126366D, false);
                    }
                    if (z2) {
                        try {
                            C16458e c16458e = new C16458e();
                            c16458e.m112758a("type", 3);
                            c16458e.m112758a("result", Integer.valueOf(i3));
                            C16457d.m112733a().m112742a("2000155", MBridgeH5EndCardView.this.f126295b, c16458e);
                        } catch (Throwable th) {
                            C16489af.m112967b("WindVaneWebView", th.getMessage());
                        }
                    }
                }

                @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16588b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
                /* JADX INFO: renamed from: a */
                public final void mo113375a(WebView webView, int i3, String str, String str2) {
                    super.mo113375a(webView, i3, str, str2);
                    MBridgeH5EndCardView mBridgeH5EndCardView = MBridgeH5EndCardView.this;
                    if (mBridgeH5EndCardView.f126385t) {
                        return;
                    }
                    mBridgeH5EndCardView.notifyListener.mo115024a(118, "onReceivedError " + i3 + str);
                    MBridgeH5EndCardView.this.reportRenderResult(str, 3);
                    MBridgeH5EndCardView.this.notifyListener.mo115024a(127, "");
                    MBridgeH5EndCardView.this.notifyListener.mo115024a(TsExtractor.TS_STREAM_TYPE_AC3, "");
                    MBridgeH5EndCardView.this.f126385t = true;
                }

                @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16588b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
                /* JADX INFO: renamed from: a */
                public final void mo113376a(WebView webView, String str) {
                    super.mo113376a(webView, str);
                    MBridgeH5EndCardView mBridgeH5EndCardView = MBridgeH5EndCardView.this;
                    if (mBridgeH5EndCardView.f126385t) {
                        return;
                    }
                    mBridgeH5EndCardView.f126384s = true;
                    mBridgeH5EndCardView.notifyListener.mo115024a(100, "");
                    if (MBridgeH5EndCardView.this.f126295b != null) {
                        C16390n c16390n = new C16390n();
                        c16390n.m112434f(MBridgeH5EndCardView.this.f126295b.getRequestId());
                        c16390n.m112436g(MBridgeH5EndCardView.this.f126295b.getRequestIdNotice());
                        c16390n.m112432e(MBridgeH5EndCardView.this.f126295b.getId());
                        c16390n.m112422b(1);
                        c16390n.m112446l(String.valueOf(System.currentTimeMillis() - MBridgeH5EndCardView.this.f126366D));
                        c16390n.m112438h("onPageFinished");
                        String str2 = "2";
                        if (MBridgeH5EndCardView.this.f126295b.getAdType() == 287) {
                            c16390n.m112429d("3");
                        } else if (MBridgeH5EndCardView.this.f126295b.getAdType() == 94) {
                            c16390n.m112429d("1");
                        } else if (MBridgeH5EndCardView.this.f126295b.getAdType() == 42) {
                            c16390n.m112429d("2");
                        }
                        if (MBridgeH5EndCardView.this.f126295b.isMraid()) {
                            c16390n.m112428d(C16390n.f123011a);
                        } else {
                            c16390n.m112450n(MBridgeH5EndCardView.this.f126295b.getendcard_url());
                            if (C16499ap.m113096b(MBridgeH5EndCardView.this.f126295b.getendcard_url()) && MBridgeH5EndCardView.this.f126295b.getendcard_url().contains(".zip")) {
                                str2 = "1";
                            }
                            c16390n.m112452o(str2);
                            c16390n.m112428d(C16390n.f123012b);
                        }
                        MBridgeH5EndCardView mBridgeH5EndCardView2 = MBridgeH5EndCardView.this;
                        C16464g.m112800b(c16390n, mBridgeH5EndCardView2.unitId, mBridgeH5EndCardView2.f126295b);
                    }
                    MBridgeH5EndCardView.this.notifyListener.mo115024a(120, "");
                    if (z2) {
                        return;
                    }
                    try {
                        C16458e c16458e = new C16458e();
                        c16458e.m112758a("type", 3);
                        c16458e.m112758a("result", 1);
                        C16457d.m112733a().m112742a("2000155", MBridgeH5EndCardView.this.f126295b, c16458e);
                    } catch (Throwable th) {
                        C16489af.m112967b("WindVaneWebView", th.getMessage());
                    }
                }

                @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16588b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
                /* JADX INFO: renamed from: c */
                public final void mo113450c(WebView webView, int i3) {
                    super.mo113450c(webView, i3);
                    MBridgeH5EndCardView.this.f126365C = i3;
                    if (MBridgeH5EndCardView.this.f126364B) {
                        return;
                    }
                    MBridgeH5EndCardView.this.f126364B = true;
                    if (i3 == 1) {
                        MBridgeH5EndCardView.this.reportRenderResult("success", 4);
                    } else {
                        MBridgeH5EndCardView.this.notifyListener.mo115024a(127, "");
                        MBridgeH5EndCardView.this.reportRenderResult(C14170v8.h.f104200t, 6);
                    }
                }
            });
            if (TextUtils.isEmpty(this.f126295b.getMraid())) {
                try {
                    this.f126366D = System.currentTimeMillis();
                    String str = this.f126295b.getendcard_url();
                    C17519c c17519cM115785a = C17518b.m115780a().m115785a(C16315c.m112030m().m111997k(), this.unitId);
                    if (this.f126389x && C16499ap.m113096b(str) && (str.contains("wfr=1") || (c17519cM115785a != null && c17519cM115785a.m115850o() > 0))) {
                        if (str.contains("wfr=1")) {
                            String[] strArrSplit = str.split(C14170v8.i.f104244c);
                            if (strArrSplit != null && strArrSplit.length > 0) {
                                int length = strArrSplit.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= length) {
                                        iM115850o = 20;
                                        break;
                                    }
                                    String str2 = strArrSplit[i3];
                                    if (C16499ap.m113096b(str2) && str2.contains("to") && str2.split(C14170v8.i.f104242b) != null && str2.split(C14170v8.i.f104242b).length > 0) {
                                        iM115850o = C16494ak.m113020a((Object) str2.split(C14170v8.i.f104242b)[1]);
                                        break;
                                    }
                                    i3++;
                                }
                            } else {
                                iM115850o = 20;
                                break;
                            }
                        } else {
                            if (c17519cM115785a == null || c17519cM115785a.m115850o() <= 0) {
                                iM115850o = 20;
                                break;
                            }
                            iM115850o = c17519cM115785a.m115850o();
                        }
                        if (iM115850o >= 0) {
                            excuteEndCardShowTask(iM115850o);
                        } else {
                            excuteEndCardShowTask(20);
                        }
                    }
                } catch (Throwable th) {
                    C16489af.m112968b(MBridgeBaseView.TAG, th.getMessage(), th);
                }
            }
            setHtmlSource(HTMLResourceManager.getInstance().getHtmlContentFromUrl(strMo115305a));
            if (TextUtils.isEmpty(this.f126383r)) {
                this.f126381p.loadUrl(strMo115305a);
            } else {
                this.f126381p.loadDataWithBaseURL(strMo115305a, this.f126383r, "text/html", C16907C.UTF8_NAME, null);
            }
        }
        this.f126387v = false;
    }

    public void readyStatus(int i3) {
    }

    public void release() {
        Handler handler = this.f126382q;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f126382q = null;
        }
        Handler handler2 = this.f126386u;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
            this.f126386u = null;
        }
        this.f126379n.removeAllViews();
        this.f126381p.release();
        this.f126381p = null;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff
    public void reportOpen(String str) {
        CampaignEx mraidCampaign = getMraidCampaign();
        if (mraidCampaign != null) {
            new C16465h(getContext()).m112810a(mraidCampaign.getRequestId(), mraidCampaign.getRequestIdNotice(), mraidCampaign.getId(), this.unitId, str, this.f126295b.isBidCampaign());
        }
    }

    public void reportRenderResult(String str, int i3) {
        if (this.f126295b == null || this.f126385t) {
            return;
        }
        C16390n c16390n = new C16390n();
        c16390n.m112434f(this.f126295b.getRequestId());
        c16390n.m112436g(this.f126295b.getRequestIdNotice());
        c16390n.m112432e(this.f126295b.getId());
        c16390n.m112422b(i3);
        c16390n.m112446l(String.valueOf(System.currentTimeMillis() - this.f126366D));
        c16390n.m112438h(str);
        String str2 = "2";
        if (this.f126295b.getAdType() == 287) {
            c16390n.m112429d("3");
        } else if (this.f126295b.getAdType() == 94) {
            c16390n.m112429d("1");
        } else if (this.f126295b.getAdType() == 42) {
            c16390n.m112429d("2");
        }
        if (this.f126295b.isMraid()) {
            c16390n.m112428d(C16390n.f123011a);
        } else {
            c16390n.m112450n(this.f126295b.getendcard_url());
            if (C16499ap.m113096b(this.f126295b.getendcard_url()) && this.f126295b.getendcard_url().contains(".zip")) {
                str2 = "1";
            }
            c16390n.m112452o(str2);
            c16390n.m112428d(C16390n.f123012b);
        }
        C16464g.m112800b(c16390n, this.unitId, this.f126295b);
    }

    public void setCloseDelayShowTime(int i3) {
        this.f126390y = i3;
    }

    public void setCloseVisible(int i3) {
        if (this.f126298e) {
            this.f126380o.setVisibility(i3);
        }
    }

    public void setCloseVisibleForMraid(int i3) {
        if (this.f126298e) {
            this.f126373K = true;
            if (i3 == 4) {
                this.f126380o.setImageDrawable(new ColorDrawable(16711680));
            } else {
                this.f126380o.setImageResource(findDrawable("mbridge_reward_close"));
            }
            this.f126380o.setVisibility(0);
        }
    }

    public void setError(boolean z2) {
        this.f126385t = z2;
    }

    public void setHtmlSource(String str) {
        this.f126383r = str;
    }

    public void setLoadPlayable(boolean z2) {
        this.f126387v = z2;
    }

    public void setNotchValue(String str, int i3, int i4, int i5, int i6) {
        this.f126375M = str;
        CampaignEx campaignEx = this.f126295b;
        if (campaignEx == null || campaignEx.getAdSpaceT() == 2) {
            return;
        }
        C16489af.m112967b(MBridgeBaseView.TAG, "NOTCH H5ENDCARD " + String.format("%1s-%2s-%3s-%4s", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f126380o.getLayoutParams();
        int iM113019a = C16494ak.m113019a(getContext(), 20.0f);
        layoutParams.setMargins(i3 + iM113019a, i5 + iM113019a, i4 + iM113019a, i6 + iM113019a);
        this.f126380o.setLayoutParams(layoutParams);
    }

    public void setPlayCloseBtnTm(int i3) {
        this.f126391z = i3;
    }

    public void setUnitId(String str) {
        this.unitId = str;
    }

    public void startCounterEndCardShowTimer() {
        try {
            String str = this.f126295b.getendcard_url();
            if (C16499ap.m113096b(str) && str.contains("wfl=1")) {
                String[] strArrSplit = str.split(C14170v8.i.f104244c);
                int iM113020a = 15;
                if (strArrSplit != null && strArrSplit.length > 0) {
                    for (String str2 : strArrSplit) {
                        if (C16499ap.m113096b(str2) && str2.contains("timeout") && str2.split(C14170v8.i.f104242b) != null && str2.split(C14170v8.i.f104242b).length > 0) {
                            iM113020a = C16494ak.m113020a((Object) str2.split(C14170v8.i.f104242b)[1]);
                        }
                    }
                }
                executeEndCardShow(iM113020a);
            }
        } catch (Throwable th) {
            C16489af.m112964a(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17505h
    public void toggleCloseBtn(int i3) {
        int visibility = this.f126380o.getVisibility();
        if (i3 == 1) {
            this.f126368F = true;
            visibility = 0;
        } else if (i3 == 2) {
            this.f126368F = false;
            if (this.f126387v) {
                if (!this.f126377O && !this.f126369G) {
                    this.f126377O = true;
                    int i4 = this.f126391z;
                    if (i4 == 0) {
                        this.f126372J = true;
                    } else {
                        this.f126372J = false;
                        if (i4 > -1) {
                            this.f126382q.postDelayed(new RunnableC17317e(this), this.f126391z * 1000);
                        }
                    }
                }
            } else if (!this.f126376N && !this.f126369G) {
                this.f126376N = true;
                int i5 = this.f126390y;
                if (i5 == 0) {
                    this.f126371I = true;
                } else {
                    this.f126371I = false;
                    if (i5 > -1) {
                        this.f126382q.postDelayed(new RunnableC17316d(this), this.f126390y * 1000);
                    }
                }
            }
            visibility = 8;
        }
        setCloseVisible(visibility);
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b
    public void unload() {
        close();
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b
    public void useCustomClose(boolean z2) {
        try {
            setCloseVisibleForMraid(z2 ? 4 : 0);
        } catch (Exception e3) {
            C16489af.m112967b(MBridgeBaseView.TAG, e3.getMessage());
        }
    }

    public void volumeChange(double d3) {
        C16620a.m113518a().m113521a(this.f126381p, d3);
    }

    public void webviewshow() {
        WindVaneWebView windVaneWebView = this.f126381p;
        if (windVaneWebView != null) {
            windVaneWebView.post(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeH5EndCardView.4
                @Override // java.lang.Runnable
                public final void run() {
                    String string;
                    try {
                        C16489af.m112964a(MBridgeBaseView.TAG, "webviewshow");
                        try {
                            int[] iArr = new int[2];
                            MBridgeH5EndCardView.this.f126381p.getLocationOnScreen(iArr);
                            C16489af.m112967b(MBridgeBaseView.TAG, "coordinate:" + iArr[0] + "--" + iArr[1]);
                            JSONObject jSONObject = new JSONObject();
                            Context contextM111984c = C16315c.m112030m().m111984c();
                            if (contextM111984c != null) {
                                jSONObject.put("startX", C16494ak.m113043b(contextM111984c, iArr[0]));
                                jSONObject.put("startY", C16494ak.m113043b(contextM111984c, iArr[1]));
                                jSONObject.put(C16393a.f123088l, C16494ak.m113059d(contextM111984c));
                            }
                            string = jSONObject.toString();
                        } catch (Throwable th) {
                            C16489af.m112968b(MBridgeBaseView.TAG, th.getMessage(), th);
                            string = "";
                        }
                        C16633g.m113557a().m113559a((WebView) MBridgeH5EndCardView.this.f126381p, "webviewshow", Base64.encodeToString(string.toString().getBytes(), 2));
                        MBridgeH5EndCardView.this.notifyListener.mo115024a(InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR, "");
                        MBridgeH5EndCardView.m115338d(MBridgeH5EndCardView.this);
                        MBridgeH5EndCardView.this.startCounterEndCardShowTimer();
                        C16633g c16633gM113557a = C16633g.m113557a();
                        MBridgeH5EndCardView mBridgeH5EndCardView = MBridgeH5EndCardView.this;
                        c16633gM113557a.m113559a((WebView) mBridgeH5EndCardView.f126381p, "oncutoutfetched", Base64.encodeToString(mBridgeH5EndCardView.f126375M.getBytes(), 0));
                        MBridgeH5EndCardView.m115342f(MBridgeH5EndCardView.this);
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
            });
        }
    }
}
