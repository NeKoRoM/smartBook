package com.mbridge.msdk.video.p315bt.module;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.mmadbridge.adsession.media.InteractionType;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.dycreator.baseview.cusview.SoundImageView;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p250d.C16320b;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16491ah;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16499ap;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener;
import com.mbridge.msdk.playercommon.PlayerErrorConstant;
import com.mbridge.msdk.playercommon.PlayerView;
import com.mbridge.msdk.video.p315bt.p316a.C17200d;
import com.mbridge.msdk.videocommon.download.C17520a;
import com.mbridge.msdk.videocommon.download.C17521b;
import com.mbridge.msdk.videocommon.p342d.C17517a;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import com.mbridge.msdk.widget.FeedBackButton;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class MBridgeBTVideoView extends BTBaseView {

    /* JADX INFO: renamed from: K */
    private static boolean f125952K;

    /* JADX INFO: renamed from: Q */
    private static long f125953Q;

    /* JADX INFO: renamed from: A */
    private AdSession f125954A;

    /* JADX INFO: renamed from: B */
    private AdEvents f125955B;

    /* JADX INFO: renamed from: C */
    private MediaEvents f125956C;

    /* JADX INFO: renamed from: D */
    private C17232a f125957D;

    /* JADX INFO: renamed from: E */
    private int f125958E;

    /* JADX INFO: renamed from: F */
    private int f125959F;

    /* JADX INFO: renamed from: G */
    private boolean f125960G;

    /* JADX INFO: renamed from: H */
    private int f125961H;

    /* JADX INFO: renamed from: I */
    private int f125962I;

    /* JADX INFO: renamed from: J */
    private String f125963J;

    /* JADX INFO: renamed from: L */
    private boolean f125964L;

    /* JADX INFO: renamed from: M */
    private boolean f125965M;

    /* JADX INFO: renamed from: N */
    private boolean f125966N;

    /* JADX INFO: renamed from: O */
    private RelativeLayout f125967O;

    /* JADX INFO: renamed from: P */
    private ProgressBar f125968P;

    /* JADX INFO: renamed from: p */
    private PlayerView f125969p;

    /* JADX INFO: renamed from: q */
    private SoundImageView f125970q;

    /* JADX INFO: renamed from: r */
    private TextView f125971r;

    /* JADX INFO: renamed from: s */
    private View f125972s;

    /* JADX INFO: renamed from: t */
    private FeedBackButton f125973t;

    /* JADX INFO: renamed from: u */
    private ImageView f125974u;

    /* JADX INFO: renamed from: v */
    private WebView f125975v;

    /* JADX INFO: renamed from: w */
    private C17520a f125976w;

    /* JADX INFO: renamed from: x */
    private int f125977x;

    /* JADX INFO: renamed from: y */
    private int f125978y;

    /* JADX INFO: renamed from: z */
    private int f125979z;

    /* JADX INFO: renamed from: com.mbridge.msdk.video.bt.module.MBridgeBTVideoView$a */
    /* JADX INFO: loaded from: classes14.dex */
    private static final class C17232a extends DefaultVideoPlayerStatusListener {

        /* JADX INFO: renamed from: a */
        private MBridgeBTVideoView f125983a;

        /* JADX INFO: renamed from: b */
        private WebView f125984b;

        /* JADX INFO: renamed from: c */
        private MediaEvents f125985c;

        /* JADX INFO: renamed from: d */
        private String f125986d;

        /* JADX INFO: renamed from: e */
        private String f125987e;

        /* JADX INFO: renamed from: f */
        private int f125988f;

        /* JADX INFO: renamed from: g */
        private int f125989g;

        /* JADX INFO: renamed from: h */
        private boolean f125990h;

        /* JADX INFO: renamed from: l */
        private int f125994l;

        /* JADX INFO: renamed from: m */
        private int f125995m;

        /* JADX INFO: renamed from: i */
        private boolean f125991i = false;

        /* JADX INFO: renamed from: j */
        private boolean f125992j = false;

        /* JADX INFO: renamed from: k */
        private boolean f125993k = false;

        /* JADX INFO: renamed from: n */
        private boolean f125996n = false;

        /* JADX INFO: renamed from: o */
        private boolean f125997o = false;

        public C17232a(MBridgeBTVideoView mBridgeBTVideoView, WebView webView, MediaEvents mediaEvents) {
            this.f125983a = mBridgeBTVideoView;
            this.f125984b = webView;
            this.f125985c = mediaEvents;
            if (mBridgeBTVideoView != null) {
                this.f125986d = mBridgeBTVideoView.f125806d;
                this.f125987e = mBridgeBTVideoView.f125805c;
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m115091a(int i3, int i4) {
            int i5;
            MBridgeBTVideoView mBridgeBTVideoView;
            CampaignEx campaignEx;
            String str;
            this.f125994l = i3;
            this.f125995m = i4;
            if (!C16491ah.m112977a().m112988a("h_c_r_w_p_c", false) || (i5 = this.f125994l) == 100 || this.f125995m != 0 || this.f125996n || i5 == 0 || (mBridgeBTVideoView = this.f125983a) == null || (campaignEx = mBridgeBTVideoView.f125804b) == null) {
                return;
            }
            try {
                if (campaignEx.getAdType() == 94 || this.f125983a.f125804b.getAdType() == 287) {
                    str = this.f125983a.f125804b.getRequestId() + this.f125983a.f125804b.getId() + this.f125983a.f125804b.getVideoUrlEncode();
                } else {
                    str = this.f125983a.f125804b.getId() + this.f125983a.f125804b.getVideoUrlEncode() + this.f125983a.f125804b.getBidToken();
                }
                C17520a c17520aM115946a = C17521b.getInstance().m115946a(this.f125987e, str);
                if (c17520aM115946a != null) {
                    c17520aM115946a.m115941p();
                    this.f125996n = true;
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("DefaultVideoPlayerStatusListener", "CDRate is : 0  and start download when player create!");
                    }
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b("DefaultVideoPlayerStatusListener", e3.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onBufferingEnd() {
            try {
                super.onBufferingEnd();
                if (this.f125985c == null || !this.f125997o) {
                    return;
                }
                C16489af.m112967b("omsdk", "bt onBufferingEnd");
                this.f125997o = false;
                this.f125985c.bufferFinish();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onBufferingStart(String str) {
            try {
                C16489af.m112967b("omsdk", "bt onBufferingStart1");
                super.onBufferingStart(str);
                if (this.f125985c != null) {
                    C16489af.m112967b("omsdk", "bt onBufferingStart");
                    this.f125985c.bufferStart();
                    this.f125997o = true;
                }
                if ((str.equals(PlayerErrorConstant.PREPARE_TIMEOUT) || str.equals(PlayerErrorConstant.PLAYERING_TIMEOUT)) && this.f125984b != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", BTBaseView.f125801n);
                        jSONObject.put("id", this.f125986d);
                        jSONObject.put("data", new JSONObject());
                        C16633g.m113557a().m113559a(this.f125984b, "onPlayerTimeout", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    } catch (Exception e3) {
                        C17200d.m114947c().m114900a(this.f125984b, e3.getMessage());
                    }
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlayCompleted() {
            super.onPlayCompleted();
            MBridgeBTVideoView mBridgeBTVideoView = this.f125983a;
            CampaignEx campaignEx = mBridgeBTVideoView.f125804b;
            if (campaignEx == null) {
                mBridgeBTVideoView.f125971r.setText("0");
            } else if (campaignEx.getVideoCompleteTime() > 0) {
                this.f125983a.f125971r.setText(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_video_view_reward_time_complete", "string"));
            } else {
                this.f125983a.f125971r.setText("0");
            }
            this.f125983a.f125969p.setClickable(false);
            WebView webView = this.f125984b;
            if (webView != null) {
                BTBaseView.m114949a(webView, "onPlayerFinish", this.f125986d);
            }
            MediaEvents mediaEvents = this.f125985c;
            if (mediaEvents != null) {
                mediaEvents.complete();
                C16489af.m112964a("omsdk", "play:  videoEvents.complete()");
            }
            this.f125988f = this.f125989g;
            boolean unused = MBridgeBTVideoView.f125952K = true;
            this.f125983a.stop();
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlayError(String str) {
            super.onPlayError(str);
            if (this.f125984b != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", BTBaseView.f125802o);
                    jSONObject.put("id", this.f125986d);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("error", str);
                    jSONObject2.put("id", this.f125986d);
                    jSONObject.put("data", jSONObject2);
                    C16633g.m113557a().m113559a(this.f125984b, "onPlayerFailed", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e3) {
                    C17200d.m114947c().m114900a(this.f125984b, e3.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlayProgress(int i3, int i4) {
            int i5;
            int i6;
            String str;
            int videoCompleteTime;
            StringBuilder sb;
            String str2;
            String string;
            super.onPlayProgress(i3, i4);
            if (MBridgeBTVideoView.f125953Q == 0) {
                long unused = MBridgeBTVideoView.f125953Q = System.currentTimeMillis();
            }
            MBridgeBTVideoView mBridgeBTVideoView = this.f125983a;
            if (mBridgeBTVideoView.f125810h) {
                CampaignEx campaignEx = mBridgeBTVideoView.f125804b;
                if (campaignEx != null) {
                    videoCompleteTime = campaignEx.getVideoCompleteTime();
                    C16320b.m112084a().m112101b(this.f125983a.f125804b.getCampaignUnitId() + "_1", i3);
                } else {
                    videoCompleteTime = 0;
                }
                if (videoCompleteTime > i4 || videoCompleteTime <= 0) {
                    videoCompleteTime = i4;
                }
                int i7 = videoCompleteTime <= 0 ? i4 - i3 : videoCompleteTime - i3;
                if (i7 <= 0) {
                    string = videoCompleteTime <= 0 ? "0" : (String) this.f125983a.getContext().getResources().getText(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_video_view_reward_time_complete", "string"));
                } else {
                    if (videoCompleteTime <= 0) {
                        sb = new StringBuilder();
                        sb.append(i7);
                        str2 = "";
                    } else {
                        sb = new StringBuilder();
                        sb.append(i7);
                        str2 = (String) this.f125983a.getContext().getResources().getText(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_video_view_reward_time_left", "string"));
                    }
                    sb.append(str2);
                    string = sb.toString();
                }
                CampaignEx campaignEx2 = this.f125983a.f125804b;
                if (campaignEx2 != null && campaignEx2.getUseSkipTime() == 1) {
                    int iMin = Math.min(this.f125983a.f125804b.getVst(), i4);
                    if (iMin >= videoCompleteTime || iMin < 0) {
                        int i8 = videoCompleteTime - i3;
                        if (this.f125983a.f125804b.getAdType() == 287) {
                            if (i8 > 0) {
                                string = i8 + ((String) this.f125983a.getContext().getResources().getText(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_video_view_reward_time_left_skip_time", "string")));
                            } else if (i8 == 0) {
                                this.f125983a.f125971r.setVisibility(4);
                            }
                        }
                    } else {
                        int i9 = iMin - i3;
                        if (i9 > 0) {
                            string = i9 + ((String) this.f125983a.getContext().getResources().getText(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_video_view_reward_time_left_skip_time", "string")));
                        } else if (this.f125983a.f125804b.getAdType() == 287 && i9 == 0) {
                            this.f125983a.f125971r.setVisibility(4);
                        }
                    }
                }
                this.f125983a.f125971r.setText(string);
            }
            this.f125989g = i4;
            this.f125988f = i3;
            this.f125983a.f125968P.setMax(this.f125989g);
            this.f125983a.f125968P.setProgress(this.f125988f);
            if (this.f125984b != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", BTBaseView.f125801n);
                    jSONObject.put("id", this.f125986d);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("id", this.f125986d);
                    jSONObject2.put(NotificationCompat.CATEGORY_PROGRESS, MBridgeBTVideoView.m115082b(i3, i4));
                    jSONObject2.put("time", String.valueOf(i3));
                    jSONObject2.put(IronSourceConstants.EVENTS_DURATION, String.valueOf(i4));
                    jSONObject.put("data", jSONObject2);
                    C16633g.m113557a().m113559a(this.f125984b, "onPlayerProgressChanged", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e3) {
                    C17200d.m114947c().m114900a(this.f125984b, e3.getMessage());
                }
            }
            MediaEvents mediaEvents = this.f125985c;
            if (mediaEvents != null) {
                int i10 = (i3 * 100) / i4;
                int i11 = ((i3 + 1) * 100) / i4;
                if (i10 <= 25 && 25 < i11 && !this.f125991i) {
                    this.f125991i = true;
                    mediaEvents.firstQuartile();
                    C16489af.m112964a("omsdk", "play:  videoEvents.firstQuartile()");
                } else if (i10 <= 50 && 50 < i11 && !this.f125992j) {
                    this.f125992j = true;
                    mediaEvents.midpoint();
                    C16489af.m112964a("omsdk", "play:  videoEvents.midpoint()");
                } else if (i10 <= 75 && 75 < i11 && !this.f125993k) {
                    this.f125993k = true;
                    mediaEvents.thirdQuartile();
                    C16489af.m112964a("omsdk", "play:  videoEvents.thirdQuartile()");
                }
            }
            try {
                int i12 = this.f125994l;
                if (i12 == 100 || this.f125996n || i12 == 0 || (i5 = this.f125995m) < 0 || i3 < (i6 = (i4 * i5) / 100)) {
                    return;
                }
                if (this.f125983a.f125804b.getAdType() == 94 || this.f125983a.f125804b.getAdType() == 287) {
                    str = this.f125983a.f125804b.getRequestId() + this.f125983a.f125804b.getId() + this.f125983a.f125804b.getVideoUrlEncode();
                } else {
                    str = this.f125983a.f125804b.getId() + this.f125983a.f125804b.getVideoUrlEncode() + this.f125983a.f125804b.getBidToken();
                }
                C17520a c17520aM115946a = C17521b.getInstance().m115946a(this.f125987e, str);
                if (c17520aM115946a != null) {
                    c17520aM115946a.m115941p();
                    this.f125996n = true;
                    C16489af.m112967b("DefaultVideoPlayerStatusListener", "CDRate is : " + i6 + " and start download !");
                }
            } catch (Exception e4) {
                C16489af.m112967b("DefaultVideoPlayerStatusListener", e4.getMessage());
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlaySetDataSourceError(String str) {
            super.onPlaySetDataSourceError(str);
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlayStarted(int i3) {
            super.onPlayStarted(i3);
            if (!this.f125990h) {
                this.f125983a.f125968P.setMax(i3);
                WebView webView = this.f125984b;
                if (webView != null) {
                    BTBaseView.m114949a(webView, "onPlayerPlay", this.f125986d);
                }
                this.f125990h = true;
                if (this.f125985c != null) {
                    try {
                        MBridgeBTVideoView mBridgeBTVideoView = this.f125983a;
                        this.f125985c.start(i3, (mBridgeBTVideoView == null || mBridgeBTVideoView.f125969p == null) ? 0.0f : this.f125983a.f125969p.getVolume());
                        C16489af.m112964a("omsdk", "play2: videoEvents.start()");
                    } catch (Exception e3) {
                        C16489af.m112967b("omsdk", e3.getMessage());
                    }
                }
            }
            boolean unused = MBridgeBTVideoView.f125952K = false;
        }
    }

    public MBridgeBTVideoView(Context context) {
        super(context);
        this.f125977x = 0;
        this.f125978y = 0;
        this.f125979z = 0;
        this.f125958E = 2;
        this.f125960G = false;
        this.f125961H = 2;
        this.f125962I = 1;
        this.f125964L = false;
        this.f125965M = false;
        this.f125966N = false;
    }

    public MBridgeBTVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f125977x = 0;
        this.f125978y = 0;
        this.f125979z = 0;
        this.f125958E = 2;
        this.f125960G = false;
        this.f125961H = 2;
        this.f125962I = 1;
        this.f125964L = false;
        this.f125965M = false;
        this.f125966N = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static String m115082b(int i3, int i4) {
        if (i4 != 0) {
            try {
                return C16494ak.m113016a(Double.valueOf(i3 / i4)) + "";
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return i4 + "";
    }

    /* JADX INFO: renamed from: c */
    private boolean m115084c() {
        try {
            this.f125969p = (PlayerView) findViewById(findID("mbridge_vfpv"));
            this.f125970q = (SoundImageView) findViewById(findID("mbridge_sound_switch"));
            this.f125971r = (TextView) findViewById(findID("mbridge_tv_count"));
            this.f125972s = findViewById(findID("mbridge_rl_playing_close"));
            this.f125967O = (RelativeLayout) findViewById(findID("mbridge_top_control"));
            this.f125968P = (ProgressBar) findViewById(findID("mbridge_video_progress_bar"));
            this.f125969p.setIsBTVideo(true);
            this.f125973t = (FeedBackButton) findViewById(findID("mbridge_native_endcard_feed_btn"));
            this.f125974u = (ImageView) findViewById(findID("mbridge_iv_link"));
            return isNotNULL(this.f125969p, this.f125970q, this.f125971r, this.f125972s);
        } catch (Throwable th) {
            C16489af.m112968b(BTBaseView.TAG, th.getMessage(), th);
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    private String m115086d() {
        String videoUrlEncode = "";
        try {
            videoUrlEncode = this.f125804b.getVideoUrlEncode();
            C17520a c17520a = this.f125976w;
            if (c17520a == null) {
                return videoUrlEncode;
            }
            String strM115933h = c17520a.m115933h();
            return (C16499ap.m113095a(strM115933h) || !new File(strM115933h).exists()) ? videoUrlEncode : strM115933h;
        } catch (Throwable th) {
            C16489af.m112968b(BTBaseView.TAG, th.getMessage(), th);
            return videoUrlEncode;
        }
    }

    /* JADX INFO: renamed from: e */
    private int m115087e() {
        int iM115776h = 5;
        try {
            C17517a c17517aM115791b = C17518b.m115780a().m115791b();
            if (c17517aM115791b == null) {
                C17518b.m115780a().m115795c();
            }
            iM115776h = c17517aM115791b != null ? (int) c17517aM115791b.m115776h() : 5;
            C16489af.m112969c(BTBaseView.TAG, "MBridgeBaseView buffetTimeout:" + iM115776h);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return iM115776h;
    }

    @Override // com.mbridge.msdk.video.p315bt.module.BTBaseView
    /* JADX INFO: renamed from: a */
    protected final void mo114951a() {
        super.mo114951a();
        if (this.f125810h) {
            this.f125970q.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTVideoView.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    boolean zIsSilent = MBridgeBTVideoView.this.f125969p.isSilent();
                    if (MBridgeBTVideoView.this.f125975v != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("code", BTBaseView.f125801n);
                            jSONObject.put("id", MBridgeBTVideoView.this.f125806d);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(CampaignEx.JSON_NATIVE_VIDEO_MUTE, MBridgeBTVideoView.this.f125958E);
                            jSONObject.put("data", jSONObject2);
                            C16633g.m113557a().m113559a(MBridgeBTVideoView.this.f125975v, "onPlayerMuteBtnClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                            C16489af.m112964a("OperateViews", "onPlayerMuteBtnClicked isMute = " + zIsSilent + " mute = " + MBridgeBTVideoView.this.f125958E);
                        } catch (Exception e3) {
                            C17200d.m114947c().m114900a(MBridgeBTVideoView.this.f125975v, e3.getMessage());
                        }
                    }
                }
            });
            this.f125972s.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTVideoView.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (MBridgeBTVideoView.this.f125975v != null) {
                        BTBaseView.m114949a(MBridgeBTVideoView.this.f125975v, "onPlayerCloseBtnClicked", MBridgeBTVideoView.this.f125806d);
                    }
                }
            });
            setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTVideoView.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (MBridgeBTVideoView.this.f125956C != null) {
                        try {
                            MBridgeBTVideoView.this.f125956C.adUserInteraction(InteractionType.CLICK);
                            C16489af.m112964a("omsdk", "btv adUserInteraction click");
                        } catch (Exception e3) {
                            C16489af.m112967b("omsdk", e3.getMessage());
                        }
                    }
                    if (MBridgeBTVideoView.this.f125975v != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("code", BTBaseView.f125801n);
                            jSONObject.put("id", MBridgeBTVideoView.this.f125806d);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("x", String.valueOf(view.getX()));
                            jSONObject2.put("y", String.valueOf(view.getY()));
                            jSONObject.put("data", jSONObject2);
                            C16633g.m113557a().m113559a(MBridgeBTVideoView.this.f125975v, "onClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                        } catch (Exception unused) {
                            C17200d.m114947c().m114901a(MBridgeBTVideoView.this.f125975v, "onClicked", MBridgeBTVideoView.this.f125806d);
                        }
                    }
                }
            });
        }
    }

    public AdEvents getAdEvents() {
        return this.f125955B;
    }

    public AdSession getAdSession() {
        return this.f125954A;
    }

    public int getMute() {
        return this.f125958E;
    }

    public MediaEvents getVideoEvents() {
        return this.f125956C;
    }

    @Override // com.mbridge.msdk.video.p315bt.module.BTBaseView
    public void init(Context context) {
        int iFindLayout = findLayout("mbridge_reward_videoview_item");
        if (iFindLayout > 0) {
            this.f125808f.inflate(iFindLayout, this);
            boolean zM115084c = m115084c();
            this.f125810h = zM115084c;
            if (!zM115084c) {
                C16489af.m112967b(BTBaseView.TAG, "MBridgeVideoView init fail");
            }
            mo114951a();
        }
        f125952K = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        View rootView;
        super.onAttachedToWindow();
        if (!this.f125966N) {
            this.f125961H = C17200d.m114947c().m114917e(this.f125805c);
        }
        View view = this.f125972s;
        if (view != null) {
            view.setVisibility(this.f125978y == 0 ? 8 : 0);
        }
        SoundImageView soundImageView = this.f125970q;
        if (soundImageView != null) {
            soundImageView.setVisibility(this.f125979z == 0 ? 8 : 0);
        }
        CampaignEx campaignEx = this.f125804b;
        if (campaignEx != null) {
            campaignEx.setCampaignUnitId(this.f125805c);
            C16320b.m112084a().m112096a(this.f125805c + "_1", this.f125804b);
        }
        TextView textView = this.f125971r;
        if (textView != null) {
            textView.setVisibility(this.f125977x == 0 ? 8 : 0);
            if (this.f125971r.getVisibility() == 0 && C16320b.m112084a().m112102b()) {
                C16320b.m112084a().m112097a(this.f125805c + "_1", this.f125973t);
            }
        }
        if (this.f125954A == null || (rootView = getRootView()) == null) {
            return;
        }
        this.f125954A.removeFriendlyObstruction(rootView);
    }

    @Override // com.mbridge.msdk.video.p315bt.module.BTBaseView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.mbridge.msdk.video.p315bt.module.BTBaseView
    public void onDestory() {
        try {
            if (this.f125969p != null) {
                AdSession adSession = this.f125954A;
                if (adSession != null) {
                    adSession.finish();
                }
                this.f125969p.setOnClickListener(null);
                this.f125969p.release();
                this.f125969p = null;
                C16458e c16458e = new C16458e();
                c16458e.m112758a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(System.currentTimeMillis() - f125953Q));
                C16457d.m112733a().m112742a("2000146", this.f125804b, c16458e);
            }
            SoundImageView soundImageView = this.f125970q;
            if (soundImageView != null) {
                soundImageView.setOnClickListener(null);
            }
            View view = this.f125972s;
            if (view != null) {
                view.setOnClickListener(null);
            }
            if (this.f125975v != null) {
                this.f125975v = null;
            }
            if (this.f125954A != null) {
                this.f125954A = null;
            }
            if (this.f125956C != null) {
                this.f125956C = null;
            }
            setOnClickListener(null);
        } catch (Throwable th) {
            C16489af.m112964a(BTBaseView.TAG, th.getMessage());
        }
    }

    public void onPause() {
        PlayerView playerView = this.f125969p;
        if (playerView != null) {
            boolean zIsPlayIng = playerView.isPlayIng();
            this.f125965M = zIsPlayIng;
            this.f125969p.setIsBTVideoPlaying(zIsPlayIng);
            MediaEvents mediaEvents = this.f125956C;
            if (mediaEvents != null) {
                this.f125969p.setVideoEvents(mediaEvents);
            }
            this.f125969p.onPause();
        }
    }

    public void onResume() {
        PlayerView playerView = this.f125969p;
        if (playerView != null) {
            playerView.setDesk(true);
            this.f125969p.setIsCovered(false);
            if (this.f125965M) {
                this.f125969p.start(true);
            }
            this.f125969p.resumeOMSDK();
        }
    }

    public void onStop() {
        PlayerView playerView = this.f125969p;
        if (playerView != null) {
            playerView.setIsCovered(true);
        }
    }

    public void pause() {
        try {
            PlayerView playerView = this.f125969p;
            if (playerView != null) {
                playerView.pause();
                WebView webView = this.f125975v;
                if (webView != null) {
                    BTBaseView.m114949a(webView, "onPlayerPause", this.f125806d);
                }
            }
        } catch (Exception e3) {
            C16489af.m112968b(BTBaseView.TAG, e3.getMessage(), e3);
        }
    }

    public void play() {
        C17232a c17232a;
        try {
            if (this.f125966N) {
                if (this.f125960G) {
                    this.f125969p.playVideo(0);
                    this.f125960G = false;
                } else {
                    this.f125969p.start(false);
                }
                try {
                    MediaEvents mediaEvents = this.f125956C;
                    if (mediaEvents != null) {
                        mediaEvents.resume();
                        C16489af.m112964a("omsdk", "btv play2:  videoEvents.resume()");
                    }
                } catch (Throwable th) {
                    C16489af.m112964a(BTBaseView.TAG, th.getMessage());
                }
                WebView webView = this.f125975v;
                if (webView != null) {
                    BTBaseView.m114949a(webView, "onPlayerPlay", this.f125806d);
                    return;
                }
                return;
            }
            String strM115086d = m115086d();
            this.f125963J = strM115086d;
            this.f125969p.initVFPData(strM115086d, this.f125804b.getVideoUrlEncode(), this.f125957D);
            if (this.f125961H == 1) {
                playMute();
            } else {
                playUnMute();
            }
            try {
                if (this.f125955B != null) {
                    C16489af.m112967b("omsdk", "bt impressionOccurred");
                    this.f125955B.impressionOccurred();
                }
            } catch (Throwable th2) {
                C16489af.m112964a(BTBaseView.TAG, th2.getMessage());
            }
            if (!this.f125969p.playVideo() && (c17232a = this.f125957D) != null) {
                c17232a.onPlayError("play video failed");
            }
            this.f125966N = true;
            return;
        } catch (Exception e3) {
            C16489af.m112968b(BTBaseView.TAG, e3.getMessage(), e3);
        }
        C16489af.m112968b(BTBaseView.TAG, e3.getMessage(), e3);
    }

    public boolean playMute() {
        try {
            PlayerView playerView = this.f125969p;
            if (playerView != null && this.f125975v != null) {
                playerView.closeSound();
                this.f125970q.setSoundStatus(false);
                this.f125958E = 1;
                try {
                    MediaEvents mediaEvents = this.f125956C;
                    if (mediaEvents != null) {
                        mediaEvents.volumeChange(0.0f);
                    }
                } catch (Exception e3) {
                    C16489af.m112964a("OMSDK", e3.getMessage());
                }
                BTBaseView.m114949a(this.f125975v, "onPlayerMute", this.f125806d);
                return true;
            }
        } catch (Exception e4) {
            C16489af.m112967b(BTBaseView.TAG, e4.getMessage());
        }
        return false;
    }

    public boolean playUnMute() {
        try {
            PlayerView playerView = this.f125969p;
            if (playerView == null || this.f125975v == null) {
                return false;
            }
            playerView.openSound();
            this.f125970q.setSoundStatus(true);
            this.f125958E = 2;
            try {
                MediaEvents mediaEvents = this.f125956C;
                if (mediaEvents != null) {
                    mediaEvents.volumeChange(1.0f);
                }
            } catch (Exception e3) {
                C16489af.m112964a("OMSDK", e3.getMessage());
            }
            BTBaseView.m114949a(this.f125975v, "onUnmute", this.f125806d);
            return true;
        } catch (Exception e4) {
            C16489af.m112967b(BTBaseView.TAG, e4.getMessage());
            return false;
        }
    }

    public void preLoadData() {
        String str;
        if (this.f125804b.getAdType() == 94 || this.f125804b.getAdType() == 287) {
            str = this.f125804b.getRequestId() + this.f125804b.getId() + this.f125804b.getVideoUrlEncode();
        } else {
            str = this.f125804b.getId() + this.f125804b.getVideoUrlEncode() + this.f125804b.getBidToken();
        }
        C17520a c17520aM115946a = C17521b.getInstance().m115946a(this.f125805c, str);
        if (c17520aM115946a != null) {
            this.f125976w = c17520aM115946a;
        }
        this.f125959F = m115087e();
        String strM115086d = m115086d();
        this.f125963J = strM115086d;
        if (this.f125810h && !TextUtils.isEmpty(strM115086d) && this.f125804b != null) {
            AdSession adSession = this.f125954A;
            if (adSession != null) {
                adSession.registerAdView(this.f125969p);
                AdSession adSession2 = this.f125954A;
                SoundImageView soundImageView = this.f125970q;
                FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                adSession2.addFriendlyObstruction(soundImageView, friendlyObstructionPurpose, null);
                this.f125954A.addFriendlyObstruction(this.f125971r, friendlyObstructionPurpose, null);
                this.f125954A.addFriendlyObstruction(this.f125972s, FriendlyObstructionPurpose.VIDEO_CONTROLS, null);
            }
            C17232a c17232a = new C17232a(this, this.f125975v, this.f125956C);
            this.f125957D = c17232a;
            CampaignEx campaignEx = this.f125804b;
            int iM115856r = (campaignEx == null || campaignEx.getReady_rate() == -1) ? C17518b.m115780a().m115786a(C16315c.m112030m().m111997k(), this.f125805c, false).m115856r() : campaignEx.getReady_rate();
            c17232a.m115091a(iM115856r, C17518b.m115780a().m115786a(C16315c.m112030m().m111997k(), this.f125805c, false).m115858s());
            this.f125969p.setDesk(false);
            this.f125969p.initBufferIngParam(this.f125959F);
            soundOperate(this.f125958E, -1, null);
        }
        f125952K = false;
    }

    public void resume() {
        try {
            PlayerView playerView = this.f125969p;
            if (playerView != null) {
                if (this.f125960G) {
                    playerView.playVideo(0);
                    this.f125960G = false;
                } else {
                    playerView.onResume();
                }
                try {
                    MediaEvents mediaEvents = this.f125956C;
                    if (mediaEvents != null) {
                        mediaEvents.resume();
                        C16489af.m112964a("omsdk", "btv play3:  videoEvents.resume()");
                    }
                } catch (Throwable th) {
                    C16489af.m112964a(BTBaseView.TAG, th.getMessage());
                }
                WebView webView = this.f125975v;
                if (webView != null) {
                    BTBaseView.m114949a(webView, "onPlayerResume", this.f125806d);
                }
            }
        } catch (Exception e3) {
            C16489af.m112967b(BTBaseView.TAG, e3.getMessage());
        }
    }

    public void setAdEvents(AdEvents adEvents) {
        this.f125955B = adEvents;
    }

    public void setAdSession(AdSession adSession) {
        this.f125954A = adSession;
    }

    @Override // com.mbridge.msdk.video.p315bt.module.BTBaseView
    public void setCampaign(CampaignEx campaignEx) {
        super.setCampaign(campaignEx);
        if (campaignEx == null || campaignEx.getVideoCompleteTime() <= 0) {
            this.f125971r.setBackgroundResource(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_shape_progress", "drawable"));
            this.f125971r.setWidth(C16494ak.m113019a(C16315c.m112030m().m111984c(), 30.0f));
            return;
        }
        this.f125971r.setBackgroundResource(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_video_time_count_num_bg", "drawable"));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, C16494ak.m113019a(C16315c.m112030m().m111984c(), 30.0f));
        int iM113019a = C16494ak.m113019a(C16315c.m112030m().m111984c(), 5.0f);
        layoutParams.setMargins(iM113019a, 0, 0, 0);
        this.f125971r.setPadding(iM113019a, 0, iM113019a, 0);
        this.f125971r.setLayoutParams(layoutParams);
    }

    public void setCloseViewVisable(int i3) {
        this.f125972s.setVisibility(i3 == 0 ? 4 : 0);
    }

    public void setCountDownTextViewVisable(int i3) {
        this.f125971r.setVisibility(i3 == 0 ? 4 : 0);
    }

    public void setCreateWebView(WebView webView) {
        this.f125975v = webView;
    }

    public void setNotchPadding(int i3, int i4, int i5, int i6) {
        if (i3 <= 0) {
            i3 = this.f125967O.getPaddingLeft();
        }
        if (i4 <= 0) {
            i4 = this.f125967O.getPaddingRight();
        }
        if (i5 <= 0) {
            i5 = this.f125967O.getPaddingTop();
        }
        if (i6 <= 0) {
            i6 = this.f125967O.getPaddingBottom();
        }
        C16489af.m112967b(BTBaseView.TAG, "NOTCH BTVideoView " + String.format("%1s-%2s-%3s-%4s", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)));
        this.f125967O.setPadding(i3, i5, i4, i6);
    }

    public void setOrientation(int i3) {
        this.f125962I = i3;
    }

    public void setPlaybackParams(float f3) {
        PlayerView playerView = this.f125969p;
        if (playerView != null) {
            playerView.setPlaybackParams(f3);
        }
    }

    public void setProgressBarState(int i3) {
        ProgressBar progressBar = this.f125968P;
        if (progressBar != null) {
            progressBar.setVisibility(i3 == 0 ? 8 : 0);
            CampaignEx campaignEx = this.f125804b;
            if (campaignEx == null || campaignEx.getProgressBarShow() != 1) {
                return;
            }
            this.f125968P.setVisibility(0);
        }
    }

    public void setShowClose(int i3) {
        this.f125978y = i3;
    }

    public void setShowMute(int i3) {
        this.f125979z = i3;
    }

    public void setShowTime(int i3) {
        this.f125977x = i3;
    }

    public void setSoundImageViewVisble(int i3) {
        this.f125970q.setVisibility(i3 == 0 ? 4 : 0);
    }

    public void setVideoEvents(MediaEvents mediaEvents) {
        this.f125956C = mediaEvents;
        C17232a c17232a = this.f125957D;
        if (c17232a != null) {
            c17232a.f125985c = mediaEvents;
        }
        PlayerView playerView = this.f125969p;
        if (playerView != null) {
            playerView.setVideoEvents(mediaEvents);
        }
    }

    public void setVolume(float f3, float f4) {
        PlayerView playerView = this.f125969p;
        if (playerView != null) {
            playerView.setVolume(f3, f4);
        }
    }

    public void soundOperate(int i3, int i4, String str) {
        if (this.f125810h) {
            this.f125958E = i3;
            if (i3 == 1) {
                this.f125970q.setSoundStatus(false);
                this.f125969p.closeSound();
            } else if (i3 == 2) {
                this.f125970q.setSoundStatus(true);
                this.f125969p.openSound();
            }
            if (i4 == 1) {
                this.f125970q.setVisibility(8);
            } else if (i4 == 2) {
                this.f125970q.setVisibility(0);
            }
            MediaEvents mediaEvents = this.f125956C;
            if (mediaEvents != null) {
                try {
                    mediaEvents.volumeChange(this.f125969p.getVolume());
                } catch (Exception e3) {
                    C16489af.m112967b("omsdk", e3.getMessage());
                }
            }
        }
    }

    public void stop() {
        try {
            PlayerView playerView = this.f125969p;
            if (playerView != null) {
                playerView.pause();
                this.f125969p.stop();
                this.f125960G = true;
                WebView webView = this.f125975v;
                if (webView != null) {
                    BTBaseView.m114949a(webView, "onPlayerStop", this.f125806d);
                }
            }
        } catch (Exception e3) {
            C16489af.m112968b(BTBaseView.TAG, e3.getMessage(), e3);
        }
    }
}
