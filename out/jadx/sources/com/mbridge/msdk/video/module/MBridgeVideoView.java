package com.mbridge.msdk.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.google.android.gms.drive.MetadataChangeSet;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.mmadbridge.adsession.media.InteractionType;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C16185a;
import com.mbridge.msdk.click.p232a.C16186a;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeSegmentsProgressBar;
import com.mbridge.msdk.dycreator.baseview.cusview.SoundImageView;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewBehaviourListener;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewParameters;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p250d.C16320b;
import com.mbridge.msdk.foundation.p250d.InterfaceC16318a;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.p256c.C16404b;
import com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.same.report.C16466i;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16491ah;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16499ap;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.foundation.tools.C16518p;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.mbsignalcommon.commonwebview.CollapsibleWebView;
import com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;
import com.mbridge.msdk.p244e.C16299b;
import com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener;
import com.mbridge.msdk.playercommon.PlayerView;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.video.dynview.C17247a;
import com.mbridge.msdk.video.dynview.C17249b;
import com.mbridge.msdk.video.dynview.C17252c;
import com.mbridge.msdk.video.dynview.moffer.C17286a;
import com.mbridge.msdk.video.dynview.p321c.EnumC17253a;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17255a;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17260f;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h;
import com.mbridge.msdk.video.dynview.p328i.C17269a;
import com.mbridge.msdk.video.dynview.p332j.C17276c;
import com.mbridge.msdk.video.module.p334a.InterfaceC17366a;
import com.mbridge.msdk.video.module.p334a.p335a.C17375i;
import com.mbridge.msdk.video.module.p336b.C17383b;
import com.mbridge.msdk.video.signal.InterfaceC17507j;
import com.mbridge.msdk.video.signal.factory.C17503b;
import com.mbridge.msdk.videocommon.download.C17520a;
import com.mbridge.msdk.videocommon.download.C17521b;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import com.mbridge.msdk.widget.AbstractViewOnClickListenerC17534a;
import com.mbridge.msdk.widget.FeedBackButton;
import com.mbridge.msdk.widget.dialog.InterfaceC17541a;
import com.mbridge.msdk.widget.dialog.MBAlertDialog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class MBridgeVideoView extends MBridgeBaseView implements InterfaceC17507j {

    /* JADX INFO: renamed from: aQ */
    private static long f126485aQ;

    /* JADX INFO: renamed from: m */
    private static int f126486m;

    /* JADX INFO: renamed from: n */
    private static int f126487n;

    /* JADX INFO: renamed from: o */
    private static int f126488o;

    /* JADX INFO: renamed from: p */
    private static int f126489p;

    /* JADX INFO: renamed from: q */
    private static int f126490q;

    /* JADX INFO: renamed from: r */
    private static boolean f126491r;

    /* JADX INFO: renamed from: A */
    private InterfaceC17366a f126492A;

    /* JADX INFO: renamed from: B */
    private InterfaceC17363a f126493B;

    /* JADX INFO: renamed from: C */
    private boolean f126494C;

    /* JADX INFO: renamed from: D */
    private InterfaceC17255a f126495D;

    /* JADX INFO: renamed from: E */
    private InterfaceC17260f f126496E;

    /* JADX INFO: renamed from: F */
    private int f126497F;

    /* JADX INFO: renamed from: G */
    private boolean f126498G;

    /* JADX INFO: renamed from: H */
    private FrameLayout f126499H;

    /* JADX INFO: renamed from: I */
    private MBridgeClickCTAView f126500I;

    /* JADX INFO: renamed from: J */
    private C17503b f126501J;

    /* JADX INFO: renamed from: K */
    private int f126502K;

    /* JADX INFO: renamed from: L */
    private int f126503L;

    /* JADX INFO: renamed from: M */
    private RelativeLayout f126504M;

    /* JADX INFO: renamed from: N */
    private boolean f126505N;

    /* JADX INFO: renamed from: O */
    private boolean f126506O;

    /* JADX INFO: renamed from: P */
    private boolean f126507P;

    /* JADX INFO: renamed from: Q */
    private String f126508Q;

    /* JADX INFO: renamed from: R */
    private int f126509R;

    /* JADX INFO: renamed from: S */
    private int f126510S;

    /* JADX INFO: renamed from: T */
    private int f126511T;

    /* JADX INFO: renamed from: U */
    private MBAlertDialog f126512U;

    /* JADX INFO: renamed from: V */
    private InterfaceC17541a f126513V;

    /* JADX INFO: renamed from: W */
    private String f126514W;

    /* JADX INFO: renamed from: aA */
    private boolean f126515aA;

    /* JADX INFO: renamed from: aB */
    private boolean f126516aB;

    /* JADX INFO: renamed from: aC */
    private boolean f126517aC;

    /* JADX INFO: renamed from: aD */
    private AlphaAnimation f126518aD;

    /* JADX INFO: renamed from: aE */
    private MBridgeBaitClickView f126519aE;

    /* JADX INFO: renamed from: aF */
    private int f126520aF;

    /* JADX INFO: renamed from: aG */
    private int f126521aG;

    /* JADX INFO: renamed from: aH */
    private int f126522aH;

    /* JADX INFO: renamed from: aI */
    private int f126523aI;

    /* JADX INFO: renamed from: aJ */
    private AcquireRewardPopViewParameters f126524aJ;

    /* JADX INFO: renamed from: aK */
    private MBAcquireRewardPopView f126525aK;

    /* JADX INFO: renamed from: aL */
    private boolean f126526aL;

    /* JADX INFO: renamed from: aM */
    private RelativeLayout f126527aM;

    /* JADX INFO: renamed from: aN */
    private CollapsibleWebView f126528aN;

    /* JADX INFO: renamed from: aO */
    private RelativeLayout f126529aO;

    /* JADX INFO: renamed from: aP */
    private boolean f126530aP;

    /* JADX INFO: renamed from: aR */
    private int f126531aR;

    /* JADX INFO: renamed from: aS */
    private boolean f126532aS;

    /* JADX INFO: renamed from: aT */
    private boolean f126533aT;

    /* JADX INFO: renamed from: aU */
    private C17365c f126534aU;

    /* JADX INFO: renamed from: aV */
    private boolean f126535aV;

    /* JADX INFO: renamed from: aW */
    private Runnable f126536aW;

    /* JADX INFO: renamed from: aX */
    private final Runnable f126537aX;

    /* JADX INFO: renamed from: aa */
    private double f126538aa;

    /* JADX INFO: renamed from: ab */
    private double f126539ab;

    /* JADX INFO: renamed from: ac */
    private boolean f126540ac;

    /* JADX INFO: renamed from: ad */
    private boolean f126541ad;

    /* JADX INFO: renamed from: ae */
    private boolean f126542ae;

    /* JADX INFO: renamed from: af */
    private boolean f126543af;

    /* JADX INFO: renamed from: ag */
    private boolean f126544ag;

    /* JADX INFO: renamed from: ah */
    private boolean f126545ah;

    /* JADX INFO: renamed from: ai */
    private boolean f126546ai;

    /* JADX INFO: renamed from: aj */
    private boolean f126547aj;

    /* JADX INFO: renamed from: ak */
    private boolean f126548ak;

    /* JADX INFO: renamed from: al */
    private int f126549al;

    /* JADX INFO: renamed from: am */
    private boolean f126550am;

    /* JADX INFO: renamed from: an */
    private int f126551an;

    /* JADX INFO: renamed from: ao */
    private AdSession f126552ao;

    /* JADX INFO: renamed from: ap */
    private MediaEvents f126553ap;

    /* JADX INFO: renamed from: aq */
    private String f126554aq;

    /* JADX INFO: renamed from: ar */
    private int f126555ar;

    /* JADX INFO: renamed from: as */
    private int f126556as;

    /* JADX INFO: renamed from: at */
    private int f126557at;

    /* JADX INFO: renamed from: au */
    private boolean f126558au;

    /* JADX INFO: renamed from: av */
    private boolean f126559av;

    /* JADX INFO: renamed from: aw */
    private boolean f126560aw;

    /* JADX INFO: renamed from: ax */
    private boolean f126561ax;

    /* JADX INFO: renamed from: ay */
    private boolean f126562ay;

    /* JADX INFO: renamed from: az */
    private boolean f126563az;
    public List<CampaignEx> mCampOrderViewData;
    public int mCampaignSize;
    public int mCurrPlayNum;
    public int mCurrentPlayProgressTime;
    public int mMuteSwitch;
    public PlayerView mPlayerView;
    public SoundImageView mSoundImageView;

    /* JADX INFO: renamed from: s */
    private TextView f126564s;

    /* JADX INFO: renamed from: t */
    private View f126565t;
    public TextView tvFlag;

    /* JADX INFO: renamed from: u */
    private RelativeLayout f126566u;

    /* JADX INFO: renamed from: v */
    private ImageView f126567v;

    /* JADX INFO: renamed from: w */
    private ProgressBar f126568w;

    /* JADX INFO: renamed from: x */
    private FeedBackButton f126569x;

    /* JADX INFO: renamed from: y */
    private ImageView f126570y;

    /* JADX INFO: renamed from: z */
    private MBridgeSegmentsProgressBar f126571z;

    /* JADX INFO: renamed from: com.mbridge.msdk.video.module.MBridgeVideoView$4 */
    /* JADX INFO: loaded from: classes10.dex */
    final class C173574 implements InterfaceC16405c {
        C173574() {
        }

        @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
        public final void onFailedLoad(String str, String str2) {
            C16489af.m112967b(MBridgeBaseView.TAG, str);
        }

        @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
        public final void onSuccessLoad(final Bitmap bitmap, String str) {
            if (bitmap != null) {
                try {
                    if (bitmap.isRecycled() || MBridgeVideoView.this.f126567v == null) {
                        return;
                    }
                    C16416a.m112552a().execute(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.4.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                final Bitmap bitmapM113151a = C16518p.m113151a(bitmap, 10);
                                MBridgeVideoView.this.f126567v.post(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.4.1.1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MBridgeVideoView.this.f126567v.setVisibility(0);
                                        MBridgeVideoView.this.f126567v.setImageBitmap(bitmapM113151a);
                                    }
                                });
                            } catch (Exception e3) {
                                C16489af.m112967b(MBridgeBaseView.TAG, e3.getMessage());
                            }
                        }
                    });
                } catch (Throwable th) {
                    C16489af.m112967b(MBridgeBaseView.TAG, th.getMessage());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.video.module.MBridgeVideoView$a */
    /* JADX INFO: loaded from: classes14.dex */
    public interface InterfaceC17363a {
        /* JADX INFO: renamed from: a */
        void mo115020a();
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.video.module.MBridgeVideoView$b */
    /* JADX INFO: loaded from: classes13.dex */
    public static class C17364b {

        /* JADX INFO: renamed from: a */
        public int f126603a;

        /* JADX INFO: renamed from: b */
        public int f126604b;

        /* JADX INFO: renamed from: c */
        public boolean f126605c;

        public final String toString() {
            return "ProgressData{curPlayPosition=" + this.f126603a + ", allDuration=" + this.f126604b + '}';
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.video.module.MBridgeVideoView$c */
    /* JADX INFO: loaded from: classes14.dex */
    private static final class C17365c extends DefaultVideoPlayerStatusListener {

        /* JADX INFO: renamed from: a */
        private MBridgeVideoView f126606a;

        /* JADX INFO: renamed from: b */
        private int f126607b;

        /* JADX INFO: renamed from: c */
        private int f126608c;

        /* JADX INFO: renamed from: d */
        private int f126609d;

        /* JADX INFO: renamed from: e */
        private boolean f126610e;

        /* JADX INFO: renamed from: f */
        private MediaEvents f126611f;

        /* JADX INFO: renamed from: k */
        private boolean f126616k;

        /* JADX INFO: renamed from: l */
        private String f126617l;

        /* JADX INFO: renamed from: m */
        private CampaignEx f126618m;

        /* JADX INFO: renamed from: n */
        private int f126619n;

        /* JADX INFO: renamed from: o */
        private int f126620o;

        /* JADX INFO: renamed from: g */
        private C17364b f126612g = new C17364b();

        /* JADX INFO: renamed from: h */
        private boolean f126613h = false;

        /* JADX INFO: renamed from: i */
        private boolean f126614i = false;

        /* JADX INFO: renamed from: j */
        private boolean f126615j = false;

        /* JADX INFO: renamed from: p */
        private boolean f126621p = false;

        public C17365c(MBridgeVideoView mBridgeVideoView) {
            this.f126606a = mBridgeVideoView;
            if (mBridgeVideoView != null) {
                this.f126617l = mBridgeVideoView.getUnitId();
                this.f126618m = mBridgeVideoView.getCampaign();
            }
        }

        /* JADX INFO: renamed from: d */
        private void m115471d() {
            MBridgeVideoView mBridgeVideoView = this.f126606a;
            if (mBridgeVideoView == null) {
                return;
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) mBridgeVideoView.f126564s.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -2;
                layoutParams.height = C16494ak.m113019a(C16315c.m112030m().m111984c(), 25.0f);
                this.f126606a.f126564s.setLayoutParams(layoutParams);
            }
            int iM113019a = C16494ak.m113019a(C16315c.m112030m().m111984c(), 5.0f);
            this.f126606a.f126564s.setPadding(iM113019a, 0, iM113019a, 0);
        }

        /* JADX INFO: renamed from: a */
        public final int m115472a() {
            return this.f126607b;
        }

        /* JADX INFO: renamed from: a */
        public final void m115473a(int i3, int i4) {
            int i5;
            CampaignEx campaignEx;
            String str;
            this.f126619n = i3;
            this.f126620o = i4;
            if (!C16491ah.m112977a().m112988a("h_c_r_w_p_c", false) || (i5 = this.f126619n) == 100 || this.f126620o != 0 || this.f126621p || i5 == 0 || (campaignEx = this.f126618m) == null) {
                return;
            }
            try {
                if (campaignEx.getAdType() == 94 || this.f126618m.getAdType() == 287) {
                    str = this.f126618m.getRequestId() + this.f126618m.getId() + this.f126618m.getVideoUrlEncode();
                } else {
                    str = this.f126618m.getId() + this.f126618m.getVideoUrlEncode() + this.f126618m.getBidToken();
                }
                C17520a c17520aM115946a = C17521b.getInstance().m115946a(this.f126617l, str);
                if (c17520aM115946a != null) {
                    c17520aM115946a.m115941p();
                    this.f126621p = true;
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

        /* JADX INFO: renamed from: a */
        public final void m115474a(CampaignEx campaignEx) {
            this.f126618m = campaignEx;
        }

        /* JADX INFO: renamed from: a */
        public final void m115475a(String str) {
            this.f126617l = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m115476a(boolean z2) {
            this.f126616k = z2;
        }

        /* JADX INFO: renamed from: b */
        public final int m115477b() {
            return this.f126609d;
        }

        /* JADX INFO: renamed from: c */
        public final void m115478c() {
            this.f126606a = null;
            boolean unused = MBridgeVideoView.f126491r = false;
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onBufferingEnd() {
            try {
                super.onBufferingEnd();
                MediaEvents mediaEvents = this.f126611f;
                if (mediaEvents != null) {
                    mediaEvents.bufferFinish();
                    C16489af.m112964a("omsdk", "play:  videoEvents.bufferFinish()");
                }
                this.f126606a.notifyListener.mo115024a(14, "");
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onBufferingStart(String str) {
            try {
                super.onBufferingStart(str);
                if (this.f126611f != null) {
                    C16489af.m112964a("omsdk", "play:  videoEvents.bufferStart()");
                    this.f126611f.bufferStart();
                }
                this.f126606a.notifyListener.mo115024a(13, "");
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlayCompleted() {
            MBridgeVideoView mBridgeVideoView;
            super.onPlayCompleted();
            this.f126606a.f126562ay = true;
            CampaignEx campaignEx = this.f126618m;
            if (campaignEx != null) {
                if (this.f126616k && campaignEx.getRewardTemplateMode() != null && this.f126618m.getRewardTemplateMode().m112256f() == 5002010) {
                    this.f126606a.f126564s.setText("0");
                } else {
                    this.f126606a.f126564s.setText(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_video_view_reward_time_complete", "string"));
                }
                this.f126618m.setVideoPlayProgress(100);
                if (this.f126618m.getAdSpaceT() == 2) {
                    this.f126606a.f126565t.setVisibility(4);
                    if (this.f126606a.f126569x != null) {
                        this.f126606a.f126569x.setClickable(false);
                    }
                    SoundImageView soundImageView = this.f126606a.mSoundImageView;
                    if (soundImageView != null) {
                        soundImageView.setClickable(false);
                    }
                }
            } else {
                this.f126606a.f126564s.setText("0");
            }
            MediaEvents mediaEvents = this.f126611f;
            if (mediaEvents != null) {
                mediaEvents.complete();
                C16489af.m112964a("omsdk", "play:  videoEvents.complete()");
            }
            this.f126606a.mPlayerView.setClickable(false);
            String strM115416b = this.f126606a.m115416b(true);
            CampaignEx campaignEx2 = this.f126618m;
            if (campaignEx2 != null && campaignEx2.getRewardTemplateMode() != null && this.f126618m.getRewardTemplateMode().m112256f() == 5002010) {
                this.f126606a.m115439j();
            }
            CampaignEx campaignEx3 = this.f126618m;
            if (campaignEx3 != null && campaignEx3.getDynamicTempCode() == 5 && (mBridgeVideoView = this.f126606a) != null && mBridgeVideoView.f126495D != null) {
                MBridgeVideoView mBridgeVideoView2 = this.f126606a;
                if (mBridgeVideoView2.mCampaignSize > mBridgeVideoView2.mCurrPlayNum) {
                    HashMap map = new HashMap();
                    map.put(C14170v8.h.f104147L, Integer.valueOf(this.f126606a.mCurrPlayNum));
                    int i3 = this.f126606a.mMuteSwitch;
                    if (i3 != 0) {
                        map.put(CampaignEx.JSON_NATIVE_VIDEO_MUTE, Integer.valueOf(i3));
                    }
                    this.f126606a.f126495D.mo114531a(map);
                    return;
                }
            }
            MBridgeVideoView mBridgeVideoView3 = this.f126606a;
            if (mBridgeVideoView3 != null) {
                mBridgeVideoView3.notifyListener.mo115024a(121, "");
                this.f126606a.notifyListener.mo115024a(11, strM115416b);
            }
            int i4 = this.f126608c;
            this.f126607b = i4;
            this.f126606a.mCurrentPlayProgressTime = i4;
            boolean unused = MBridgeVideoView.f126491r = true;
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlayError(String str) {
            C16489af.m112967b("DefaultVideoPlayerStatusListener", "errorStr" + str);
            super.onPlayError(str);
            MBridgeVideoView mBridgeVideoView = this.f126606a;
            if (mBridgeVideoView != null) {
                mBridgeVideoView.notifyListener.mo115024a(12, str);
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlayProgress(int i3, int i4) {
            int i5;
            String str;
            CampaignEx campaignEx;
            int videoCompleteTime;
            StringBuilder sb;
            String str2;
            int i6;
            StringBuilder sb2;
            int i7 = 0;
            super.onPlayProgress(i3, i4);
            if (MBridgeVideoView.f126485aQ == 0) {
                long unused = MBridgeVideoView.f126485aQ = System.currentTimeMillis();
            }
            if (!this.f126606a.f126533aT && this.f126606a.f126496E != null) {
                this.f126606a.f126533aT = true;
                this.f126606a.f126496E.mo115021a();
            }
            if (this.f126606a.f126298e) {
                CampaignEx campaignEx2 = this.f126618m;
                if (campaignEx2 != null) {
                    videoCompleteTime = campaignEx2.getVideoCompleteTime();
                    if (videoCompleteTime <= 0) {
                        videoCompleteTime = i4;
                    }
                    C16320b.m112084a().m112101b(this.f126618m.getCampaignUnitId() + "_1", i3);
                } else {
                    videoCompleteTime = 0;
                }
                CampaignEx campaignEx3 = this.f126618m;
                String string = "0";
                if (campaignEx3 != null && campaignEx3.isDynamicView() && this.f126618m.getDynamicTempCode() == 5) {
                    try {
                        int i8 = this.f126606a.f126497F;
                        MBridgeVideoView mBridgeVideoView = this.f126606a;
                        if (mBridgeVideoView != null) {
                            String string2 = (String) mBridgeVideoView.getContext().getResources().getText(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_video_view_reward_time_complete", "string"));
                            String str3 = (String) this.f126606a.getContext().getResources().getText(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_video_view_reward_time_left", "string"));
                            if (videoCompleteTime >= 0) {
                                if (this.f126618m.getUseSkipTime() == 1) {
                                    int iMin = Math.min(this.f126606a.f126509R, videoCompleteTime);
                                    if (iMin >= videoCompleteTime || iMin <= 0) {
                                        i6 = videoCompleteTime - i3;
                                        if (this.f126616k) {
                                            if (i6 <= 0) {
                                                this.f126606a.f126564s.setVisibility(4);
                                            } else {
                                                str3 = (String) this.f126606a.getContext().getResources().getText(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_video_view_reward_time_left_skip_time", "string"));
                                            }
                                        }
                                    } else {
                                        i6 = iMin - i3;
                                        if (i6 <= 0) {
                                            i6 = videoCompleteTime - i3;
                                            if (this.f126616k) {
                                                this.f126606a.f126564s.setVisibility(4);
                                            }
                                        } else {
                                            str3 = (String) this.f126606a.getContext().getResources().getText(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_video_view_reward_time_left_skip_time", "string"));
                                        }
                                    }
                                } else {
                                    i6 = videoCompleteTime - i3;
                                }
                                if (i6 > 0) {
                                    string2 = i6 + str3;
                                }
                            } else {
                                i6 = i8 - i3;
                                if (i6 <= 0) {
                                    if (videoCompleteTime <= 0) {
                                    }
                                    this.f126612g.f126603a = i3;
                                    this.f126606a.f126564s.setText(string);
                                    if (this.f126606a.f126568w != null && this.f126606a.f126568w.getVisibility() == 0) {
                                        this.f126606a.f126568w.setProgress(i3);
                                    }
                                    if (i6 < this.f126606a.f126523aI && this.f126606a.f126525aK != null && this.f126606a.f126507P) {
                                        this.f126606a.f126525aK.onTimeLessThanReduce(i6);
                                    }
                                } else {
                                    if (videoCompleteTime <= 0) {
                                        sb2 = new StringBuilder();
                                        sb2.append(i6);
                                        sb2.append("");
                                    } else {
                                        sb2 = new StringBuilder();
                                        sb2.append(i6);
                                        sb2.append(str3);
                                    }
                                    string2 = sb2.toString();
                                }
                            }
                            string = string2;
                            this.f126612g.f126603a = i3;
                            this.f126606a.f126564s.setText(string);
                            if (this.f126606a.f126568w != null) {
                                this.f126606a.f126568w.setProgress(i3);
                            }
                            if (i6 < this.f126606a.f126523aI) {
                                this.f126606a.f126525aK.onTimeLessThanReduce(i6);
                            }
                        }
                    } catch (Exception e3) {
                        C16489af.m112967b("DefaultVideoPlayerStatusListener", e3.getMessage());
                    }
                } else {
                    MBridgeVideoView mBridgeVideoView2 = this.f126606a;
                    if (mBridgeVideoView2 != null) {
                        if (this.f126616k) {
                            str2 = String.format("%s", Integer.valueOf(i4 - i3));
                        } else {
                            if (videoCompleteTime > i4) {
                                videoCompleteTime = i4;
                            }
                            int i9 = videoCompleteTime <= 0 ? i4 - i3 : videoCompleteTime - i3;
                            if (i9 > 0) {
                                if (videoCompleteTime <= 0) {
                                    sb = new StringBuilder();
                                    sb.append(i9);
                                    sb.append("");
                                } else {
                                    sb = new StringBuilder();
                                    sb.append(i9);
                                    sb.append((String) this.f126606a.getContext().getResources().getText(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_video_view_reward_time_left", "string")));
                                }
                                string = sb.toString();
                                i7 = i9;
                            } else if (videoCompleteTime > 0) {
                                string = (String) mBridgeVideoView2.getContext().getResources().getText(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_video_view_reward_time_complete", "string"));
                            }
                            if (i7 < this.f126606a.f126523aI && this.f126606a.f126525aK != null && this.f126606a.f126507P) {
                                this.f126606a.f126525aK.onTimeLessThanReduce(i7);
                            }
                            str2 = string;
                        }
                        CampaignEx campaignEx4 = this.f126618m;
                        if (campaignEx4 != null && campaignEx4.getUseSkipTime() == 1) {
                            int iMin2 = Math.min(this.f126606a.f126509R, i4);
                            if (iMin2 >= videoCompleteTime || iMin2 < 0) {
                                int i10 = videoCompleteTime - i3;
                                if (this.f126616k) {
                                    if (i10 > 0) {
                                        str2 = i10 + ((String) this.f126606a.getContext().getResources().getText(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_video_view_reward_time_left_skip_time", "string")));
                                    } else if (i10 == 0) {
                                        this.f126606a.f126564s.setVisibility(4);
                                    }
                                }
                            } else {
                                int i11 = iMin2 - i3;
                                if (i11 > 0) {
                                    str2 = i11 + ((String) this.f126606a.getContext().getResources().getText(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_video_view_reward_time_left_skip_time", "string")));
                                } else if (this.f126616k && i11 == 0) {
                                    this.f126606a.f126564s.setVisibility(4);
                                }
                            }
                        }
                        this.f126606a.f126564s.setText(str2);
                        if (this.f126606a.f126568w != null && this.f126606a.f126568w.getVisibility() == 0) {
                            this.f126606a.f126568w.setProgress(i3);
                        }
                    }
                    this.f126612g.f126603a = i3;
                }
            }
            this.f126608c = i4;
            C17364b c17364b = this.f126612g;
            c17364b.f126604b = i4;
            c17364b.f126605c = this.f126606a.f126515aA;
            this.f126607b = i3;
            if (this.f126606a.f126570y != null) {
                this.f126606a.f126570y.setTag("" + this.f126607b);
            }
            MBridgeVideoView mBridgeVideoView3 = this.f126606a;
            mBridgeVideoView3.mCurrentPlayProgressTime = i3;
            mBridgeVideoView3.notifyListener.mo115024a(15, this.f126612g);
            MediaEvents mediaEvents = this.f126611f;
            if (mediaEvents != null) {
                int i12 = (i3 * 100) / i4;
                int i13 = ((i3 + 1) * 100) / i4;
                if (i12 <= 25 && 25 < i13 && !this.f126613h) {
                    this.f126613h = true;
                    mediaEvents.firstQuartile();
                    C16489af.m112964a("omsdk", "play:  videoEvents.firstQuartile()");
                } else if (i12 <= 50 && 50 < i13 && !this.f126614i) {
                    this.f126614i = true;
                    mediaEvents.midpoint();
                    C16489af.m112964a("omsdk", "play:  videoEvents.midpoint()");
                } else if (i12 <= 75 && 75 < i13 && !this.f126615j) {
                    this.f126615j = true;
                    mediaEvents.thirdQuartile();
                    C16489af.m112964a("omsdk", "play:  videoEvents.thirdQuartile()");
                }
            }
            if (this.f126606a.f126550am && !this.f126606a.f126558au && this.f126606a.f126555ar == C16393a.f123061I) {
                this.f126606a.m115425e();
            }
            try {
                MBridgeVideoView mBridgeVideoView4 = this.f126606a;
                if (mBridgeVideoView4 != null && mBridgeVideoView4.f126571z != null) {
                    int i14 = (i3 * 100) / i4;
                    this.f126606a.f126571z.setProgress(i14, this.f126606a.mCurrPlayNum - 1);
                    this.f126618m.setVideoPlayProgress(i14);
                }
                MBridgeVideoView mBridgeVideoView5 = this.f126606a;
                if (mBridgeVideoView5 != null) {
                    int i15 = mBridgeVideoView5.f126503L != -5 ? this.f126606a.f126503L : this.f126606a.f126502K;
                    if (i15 != -1 && i3 == i15 && (campaignEx = this.f126606a.f126295b) != null && campaignEx.isDynamicView()) {
                        this.f126606a.setCTALayoutVisibleOrGone();
                    }
                }
            } catch (Throwable th) {
                C16489af.m112967b("DefaultVideoPlayerStatusListener", th.getMessage());
            }
            int i16 = this.f126619n;
            if (i16 == 100 || this.f126621p || i16 == 0) {
                return;
            }
            if (this.f126620o > i16) {
                this.f126620o = i16 / 2;
            }
            int i17 = this.f126620o;
            if (i17 < 0 || i3 < (i5 = (i17 * i4) / 100)) {
                return;
            }
            if (this.f126618m.getAdType() == 94 || this.f126618m.getAdType() == 287) {
                str = this.f126618m.getRequestId() + this.f126618m.getId() + this.f126618m.getVideoUrlEncode();
            } else {
                str = this.f126618m.getId() + this.f126618m.getVideoUrlEncode() + this.f126618m.getBidToken();
            }
            C17520a c17520aM115946a = C17521b.getInstance().m115946a(this.f126617l, str);
            if (c17520aM115946a != null) {
                c17520aM115946a.m115941p();
                this.f126621p = true;
                C16489af.m112967b("DefaultVideoPlayerStatusListener", "CDRate is : " + i5 + " and start download !");
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlaySetDataSourceError(String str) {
            super.onPlaySetDataSourceError(str);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0076  */
        /* JADX WARN: Code duplicated, block: B:30:0x0078  */
        /* JADX WARN: Code duplicated, block: B:34:0x0084  */
        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlayStarted(int i3) {
            PlayerView playerView;
            CampaignEx campaignEx;
            CampaignEx campaignEx2;
            super.onPlayStarted(i3);
            MBridgeVideoView mBridgeVideoView = this.f126606a;
            if (mBridgeVideoView != null) {
                MBridgeVideoView.m115381C(mBridgeVideoView);
            }
            if (!this.f126610e) {
                MBridgeVideoView mBridgeVideoView2 = this.f126606a;
                if (mBridgeVideoView2 != null) {
                    mBridgeVideoView2.f126498G = true;
                    this.f126606a.notifyListener.mo115024a(10, this.f126612g);
                }
                this.f126610e = true;
            }
            this.f126609d = i3;
            CampaignEx campaignEx3 = this.f126618m;
            if (campaignEx3 != null) {
                int videoCompleteTime = campaignEx3.getVideoCompleteTime();
                if (videoCompleteTime <= 0) {
                    videoCompleteTime = i3;
                }
                String str = "mbridge_reward_shape_progress";
                if (this.f126618m.isDynamicView()) {
                    MBridgeVideoView mBridgeVideoView3 = this.f126606a;
                    if (mBridgeVideoView3 != null && mBridgeVideoView3.f126564s != null) {
                        if (this.f126618m.getDynamicTempCode() == 5) {
                            MBridgeVideoView mBridgeVideoView4 = this.f126606a;
                            if (mBridgeVideoView4.mCurrPlayNum <= 1 || videoCompleteTime > 0) {
                                if (videoCompleteTime > 0) {
                                    if (this.f126616k || this.f126618m.getDynamicTempCode() == 5) {
                                        m115471d();
                                    }
                                    str = "mbridge_reward_video_time_count_num_bg";
                                }
                                campaignEx2 = this.f126618m;
                                if (campaignEx2 != null && campaignEx2.getUseSkipTime() == 1 && this.f126616k) {
                                    m115471d();
                                }
                                this.f126606a.f126564s.setBackgroundResource(C16526x.m113181a(C16315c.m112030m().m111984c(), str, "drawable"));
                            } else {
                                mBridgeVideoView4.f126564s.setBackgroundResource(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_video_time_count_num_bg", "drawable"));
                                m115471d();
                            }
                        } else {
                            if (videoCompleteTime > 0) {
                                if (this.f126616k) {
                                    m115471d();
                                } else {
                                    m115471d();
                                }
                                str = "mbridge_reward_video_time_count_num_bg";
                            }
                            campaignEx2 = this.f126618m;
                            if (campaignEx2 != null) {
                                m115471d();
                            }
                            this.f126606a.f126564s.setBackgroundResource(C16526x.m113181a(C16315c.m112030m().m111984c(), str, "drawable"));
                        }
                    }
                } else if (videoCompleteTime > 0) {
                    this.f126606a.f126564s.setBackgroundResource(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_video_time_count_num_bg", "drawable"));
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, C16494ak.m113019a(C16315c.m112030m().m111984c(), 30.0f));
                    int iM113019a = C16494ak.m113019a(C16315c.m112030m().m111984c(), 5.0f);
                    layoutParams.addRule(1, C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_native_endcard_feed_btn", "id"));
                    layoutParams.setMargins(iM113019a, 0, 0, 0);
                    this.f126606a.f126564s.setPadding(iM113019a, 0, iM113019a, 0);
                    this.f126606a.f126564s.setLayoutParams(layoutParams);
                } else {
                    this.f126606a.f126564s.setBackgroundResource(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_shape_progress", "drawable"));
                }
            }
            MBridgeVideoView mBridgeVideoView5 = this.f126606a;
            if (mBridgeVideoView5 != null && mBridgeVideoView5.f126568w != null) {
                this.f126606a.f126568w.setMax(i3);
            }
            MBridgeVideoView mBridgeVideoView6 = this.f126606a;
            if (mBridgeVideoView6 != null && mBridgeVideoView6.f126566u != null && (campaignEx = this.f126618m) != null && campaignEx.getAdSpaceT() == 2) {
                this.f126606a.f126566u.setVisibility(0);
            }
            MBridgeVideoView mBridgeVideoView7 = this.f126606a;
            if (mBridgeVideoView7 != null && mBridgeVideoView7.f126564s != null && this.f126606a.f126564s.getVisibility() == 0) {
                this.f126606a.m115451n();
            }
            boolean unused = MBridgeVideoView.f126491r = false;
            if (this.f126606a != null && this.f126618m.isDynamicView()) {
                if (this.f126606a.f126503L != -5) {
                    if (this.f126606a.f126503L == 0) {
                        this.f126606a.setCTALayoutVisibleOrGone();
                    }
                } else if (this.f126606a.f126502K == 0) {
                    this.f126606a.setCTALayoutVisibleOrGone();
                }
            }
            MBridgeVideoView mBridgeVideoView8 = this.f126606a;
            if (mBridgeVideoView8 != null) {
                mBridgeVideoView8.showMoreOfferInPlayTemplate();
                this.f126606a.showBaitClickView();
                MBridgeVideoView.m115387I(this.f126606a);
            }
            if (this.f126611f != null) {
                try {
                    MBridgeVideoView mBridgeVideoView9 = this.f126606a;
                    this.f126611f.start(i3, (mBridgeVideoView9 == null || (playerView = mBridgeVideoView9.mPlayerView) == null) ? 0.0f : playerView.getVolume());
                    C16489af.m112964a("omsdk", "play video view:  videoEvents.start");
                } catch (Exception e3) {
                    C16489af.m112967b("omsdk", e3.getMessage());
                }
            }
        }
    }

    public MBridgeVideoView(Context context) {
        super(context);
        this.mCampaignSize = 1;
        this.mCurrPlayNum = 1;
        this.mCurrentPlayProgressTime = 0;
        this.mMuteSwitch = 0;
        this.f126494C = false;
        this.f126497F = 0;
        this.f126505N = false;
        this.f126506O = false;
        this.f126507P = false;
        this.f126514W = "";
        this.f126540ac = false;
        this.f126541ad = false;
        this.f126542ae = false;
        this.f126543af = false;
        this.f126544ag = false;
        this.f126545ah = false;
        this.f126546ai = false;
        this.f126547aj = false;
        this.f126548ak = false;
        this.f126550am = false;
        this.f126551an = 2;
        this.f126558au = false;
        this.f126559av = false;
        this.f126560aw = false;
        this.f126561ax = true;
        this.f126562ay = false;
        this.f126563az = false;
        this.f126515aA = false;
        this.f126516aB = false;
        this.f126517aC = false;
        this.f126520aF = 0;
        this.f126521aG = 5;
        this.f126522aH = 5;
        this.f126523aI = 5;
        this.f126526aL = false;
        this.f126530aP = false;
        this.f126531aR = 0;
        this.f126532aS = false;
        this.f126533aT = false;
        this.f126534aU = new C17365c(this);
        this.f126535aV = false;
        this.f126536aW = new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.1
            @Override // java.lang.Runnable
            public final void run() {
                if (MBridgeVideoView.this.f126499H != null) {
                    MBridgeVideoView.this.f126499H.setVisibility(8);
                }
            }
        };
        this.f126537aX = new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.13
            @Override // java.lang.Runnable
            public final void run() {
                if (MBridgeVideoView.this.f126521aG <= 0) {
                    MBridgeVideoView.this.showRewardPopView();
                    MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                    mBridgeVideoView.removeCallbacks(mBridgeVideoView.f126537aX);
                } else {
                    MBridgeVideoView.m115414aa(MBridgeVideoView.this);
                    MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                    mBridgeVideoView2.postDelayed(mBridgeVideoView2.f126537aX, 1000L);
                }
            }
        };
    }

    public MBridgeVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mCampaignSize = 1;
        this.mCurrPlayNum = 1;
        this.mCurrentPlayProgressTime = 0;
        this.mMuteSwitch = 0;
        this.f126494C = false;
        this.f126497F = 0;
        this.f126505N = false;
        this.f126506O = false;
        this.f126507P = false;
        this.f126514W = "";
        this.f126540ac = false;
        this.f126541ad = false;
        this.f126542ae = false;
        this.f126543af = false;
        this.f126544ag = false;
        this.f126545ah = false;
        this.f126546ai = false;
        this.f126547aj = false;
        this.f126548ak = false;
        this.f126550am = false;
        this.f126551an = 2;
        this.f126558au = false;
        this.f126559av = false;
        this.f126560aw = false;
        this.f126561ax = true;
        this.f126562ay = false;
        this.f126563az = false;
        this.f126515aA = false;
        this.f126516aB = false;
        this.f126517aC = false;
        this.f126520aF = 0;
        this.f126521aG = 5;
        this.f126522aH = 5;
        this.f126523aI = 5;
        this.f126526aL = false;
        this.f126530aP = false;
        this.f126531aR = 0;
        this.f126532aS = false;
        this.f126533aT = false;
        this.f126534aU = new C17365c(this);
        this.f126535aV = false;
        this.f126536aW = new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.1
            @Override // java.lang.Runnable
            public final void run() {
                if (MBridgeVideoView.this.f126499H != null) {
                    MBridgeVideoView.this.f126499H.setVisibility(8);
                }
            }
        };
        this.f126537aX = new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.13
            @Override // java.lang.Runnable
            public final void run() {
                if (MBridgeVideoView.this.f126521aG <= 0) {
                    MBridgeVideoView.this.showRewardPopView();
                    MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                    mBridgeVideoView.removeCallbacks(mBridgeVideoView.f126537aX);
                } else {
                    MBridgeVideoView.m115414aa(MBridgeVideoView.this);
                    MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                    mBridgeVideoView2.postDelayed(mBridgeVideoView2.f126537aX, 1000L);
                }
            }
        };
    }

    /* JADX INFO: renamed from: C */
    static /* synthetic */ void m115381C(MBridgeVideoView mBridgeVideoView) {
        CollapsibleWebView collapsibleWebView = mBridgeVideoView.f126528aN;
        if (collapsibleWebView == null || mBridgeVideoView.f126295b == null || !TextUtils.isEmpty(collapsibleWebView.getUrl())) {
            return;
        }
        mBridgeVideoView.f126528aN.loadUrl(mBridgeVideoView.f126295b.getClickURL());
        mBridgeVideoView.f126528aN.setToolBarTitle(mBridgeVideoView.f126295b.getAppName());
        C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
        if (c16180gM111490b == null) {
            C16181h.m111482a();
            c16180gM111490b = C16182i.m111503a();
        }
        mBridgeVideoView.f126528aN.setPageLoadTimtout((int) c16180gM111490b.m111321ar());
        mBridgeVideoView.f126528aN.setPageLoadListener(new CollapsibleWebView.InterfaceC16601a() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.5
            /* JADX INFO: renamed from: a */
            private void m115469a(String str, String str2) {
                if (MBridgeVideoView.this.f126530aP) {
                    return;
                }
                MBridgeVideoView.this.f126530aP = true;
                if (str == null) {
                    str = "";
                }
                if (MBridgeVideoView.this.f126527aM != null && MBridgeVideoView.this.f126527aM.getVisibility() == 0) {
                    MBridgeVideoView.this.f126527aM.setVisibility(8);
                }
                C16458e c16458e = new C16458e();
                c16458e.m112758a("result", 2);
                c16458e.m112758a("url", str);
                if (Build.VERSION.SDK_INT >= 23) {
                    c16458e.m112758a("reason", str2);
                }
                C16457d.m112733a().m112742a("m_webview_render", MBridgeVideoView.this.f126295b, c16458e);
            }

            @Override // com.mbridge.msdk.mbsignalcommon.commonwebview.CollapsibleWebView.InterfaceC16601a
            /* JADX INFO: renamed from: a */
            public final void mo113476a(View view, String str) {
                JSONObject jSONObject;
                if (MBridgeVideoView.this.f126530aP) {
                    return;
                }
                MBridgeVideoView.this.f126530aP = true;
                if (MBridgeVideoView.this.f126527aM != null && MBridgeVideoView.this.f126527aM.getVisibility() != 0) {
                    MBridgeVideoView.this.f126527aM.setVisibility(0);
                }
                Context context = MBridgeVideoView.this.getContext();
                MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                C16185a.m111528a(context, mBridgeVideoView2.f126295b, mBridgeVideoView2.getUnitId(), MBridgeVideoView.this.f126295b.getNoticeUrl(), true, false, C16186a.f121945i);
                C17383b.m115511d(C16315c.m112030m().m111984c().getApplicationContext(), MBridgeVideoView.this.f126295b);
                C16458e c16458e = new C16458e();
                c16458e.m112758a("result", 1);
                if (MBridgeVideoView.this.f126492A != null) {
                    JSONObject jSONObject2 = null;
                    try {
                        jSONObject = new JSONObject();
                        try {
                            jSONObject.put(C16393a.f123086j, MBridgeVideoView.this.m115307a(0));
                        } catch (JSONException e3) {
                            e = e3;
                            jSONObject2 = jSONObject;
                            e.printStackTrace();
                            jSONObject = jSONObject2;
                        }
                    } catch (JSONException e4) {
                        e = e4;
                    }
                    MBridgeVideoView.this.f126492A.mo115024a(131, jSONObject);
                    MBridgeVideoView.this.f126295b.setClickType(1);
                    MBridgeVideoView.this.f126295b.setClickTempSource(1);
                    MBridgeVideoView.this.f126295b.setTriggerClickSource(2);
                    C16457d.m112733a().m112741a("2000149", MBridgeVideoView.this.f126295b);
                    c16458e.m112758a("type", 9);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("web_view");
                    c16458e.m112758a("click_path", arrayList.toString());
                    C16457d.m112733a().m112742a("2000150", MBridgeVideoView.this.f126295b, c16458e);
                }
                c16458e.m112758a("url", str);
                C16457d.m112733a().m112742a("m_webview_render", MBridgeVideoView.this.f126295b, c16458e);
            }

            @Override // com.mbridge.msdk.mbsignalcommon.commonwebview.CollapsibleWebView.InterfaceC16601a
            /* JADX INFO: renamed from: a */
            public final void mo113477a(View view, Map<String, String> map) {
                String str;
                String str2 = "";
                if (map != null) {
                    String str3 = map.get("url");
                    str2 = str3 != null ? str3 : "";
                    str = map.get("description");
                } else {
                    str = "";
                }
                m115469a(str2, str);
            }

            @Override // com.mbridge.msdk.mbsignalcommon.commonwebview.CollapsibleWebView.InterfaceC16601a
            /* JADX INFO: renamed from: b */
            public final void mo113478b(View view, String str) {
                m115469a(str, "timeout");
            }

            @Override // com.mbridge.msdk.mbsignalcommon.commonwebview.CollapsibleWebView.InterfaceC16601a
            /* JADX INFO: renamed from: b */
            public final void mo113479b(View view, Map<String, String> map) {
            }
        });
        mBridgeVideoView.f126528aN.setWebViewClient(new WebViewClient() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.6
            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str) {
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            }
        });
        mBridgeVideoView.f126528aN.setCollapseListener(new CommonWebView.InterfaceC16609a() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.7
            @Override // com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView.InterfaceC16609a
            /* JADX INFO: renamed from: a */
            public final void mo113497a() {
                if (MBridgeVideoView.this.f126529aO != null) {
                    MBridgeVideoView.this.f126529aO.setVisibility(0);
                    C16458e c16458e = new C16458e();
                    c16458e.m112758a("status", 1);
                    C16457d.m112733a().m112742a("m_webview_zoom", MBridgeVideoView.this.f126295b, c16458e);
                }
                if (MBridgeVideoView.this.f126528aN != null) {
                    MBridgeVideoView.this.f126528aN.setCustomizedToolBarMarginWidthPixel(0, 0, 0, 0);
                }
                MBridgeVideoView.this.m115433h();
            }
        });
        mBridgeVideoView.f126528aN.setExpandListener(new CommonWebView.InterfaceC16609a() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.8
            @Override // com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView.InterfaceC16609a
            /* JADX INFO: renamed from: a */
            public final void mo113497a() {
                if (MBridgeVideoView.this.f126529aO != null) {
                    MBridgeVideoView.this.f126529aO.setVisibility(8);
                    C16458e c16458e = new C16458e();
                    c16458e.m112758a("status", 2);
                    C16457d.m112733a().m112742a("m_webview_zoom", MBridgeVideoView.this.f126295b, c16458e);
                }
                if (MBridgeVideoView.this.f126528aN != null) {
                    MBridgeVideoView.this.f126528aN.setCustomizedToolBarMarginWidthPixel(0, MBridgeVideoView.this.f126531aR, 0, 0);
                }
                MBridgeVideoView.this.m115431g();
            }
        });
        mBridgeVideoView.f126528aN.setExitsClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (MBridgeVideoView.this.f126529aO != null) {
                    MBridgeVideoView.this.f126529aO.setVisibility(0);
                }
                if (MBridgeVideoView.this.f126527aM != null) {
                    MBridgeVideoView.this.f126527aM.setVisibility(8);
                }
                if (MBridgeVideoView.this.f126562ay) {
                    return;
                }
                MBridgeVideoView.this.m115433h();
            }
        });
    }

    /* JADX INFO: renamed from: I */
    static /* synthetic */ void m115387I(MBridgeVideoView mBridgeVideoView) {
        String strM112255e;
        CampaignEx campaignEx = mBridgeVideoView.f126295b;
        if (campaignEx == null || !campaignEx.isDynamicView() || mBridgeVideoView.f126505N) {
            return;
        }
        if (!TextUtils.isEmpty(mBridgeVideoView.f126295b.getMof_template_url())) {
            strM112255e = mBridgeVideoView.f126295b.getMof_template_url();
        } else if (mBridgeVideoView.f126295b.getRewardTemplateMode() == null) {
            return;
        } else {
            strM112255e = mBridgeVideoView.f126295b.getRewardTemplateMode().m112255e();
        }
        if (TextUtils.isEmpty(strM112255e)) {
            return;
        }
        try {
            String strM113098a = C16500aq.m113098a(strM112255e, "guideShow");
            String strM113098a2 = C16500aq.m113098a(strM112255e, "guideDelay");
            String strM113098a3 = C16500aq.m113098a(strM112255e, "guideTime");
            String strM113098a4 = C16500aq.m113098a(strM112255e, "guideRewardTime");
            if (!TextUtils.isEmpty(strM113098a)) {
                mBridgeVideoView.f126520aF = Integer.parseInt(strM113098a);
            }
            if (!TextUtils.isEmpty(strM113098a2)) {
                int i3 = Integer.parseInt(strM113098a2);
                mBridgeVideoView.f126521aG = i3;
                if (i3 > 10 || i3 < 3) {
                    mBridgeVideoView.f126521aG = 5;
                }
            }
            if (!TextUtils.isEmpty(strM113098a3)) {
                int i4 = Integer.parseInt(strM113098a3);
                mBridgeVideoView.f126522aH = i4;
                if (i4 > 10 || i4 < 3) {
                    mBridgeVideoView.f126522aH = 5;
                }
            }
            if (!TextUtils.isEmpty(strM113098a4)) {
                int i5 = Integer.parseInt(strM113098a4);
                mBridgeVideoView.f126523aI = i5;
                if (i5 > 10 || i5 < 5) {
                    mBridgeVideoView.f126523aI = 5;
                }
            }
            int i6 = mBridgeVideoView.f126520aF;
            if (i6 > 0 && i6 <= 2) {
                int iM115454o = mBridgeVideoView.m115454o();
                if (iM115454o == 0 || iM115454o > mBridgeVideoView.f126521aG) {
                    int i7 = iM115454o - mBridgeVideoView.f126521aG;
                    if (i7 >= 0 && mBridgeVideoView.f126523aI > i7) {
                        mBridgeVideoView.f126523aI = i7;
                    }
                    int iM115457p = mBridgeVideoView.m115457p();
                    if (mBridgeVideoView.f126523aI >= iM115457p) {
                        mBridgeVideoView.f126523aI = iM115457p - mBridgeVideoView.f126521aG;
                    }
                    if (mBridgeVideoView.f126521aG >= iM115457p) {
                        return;
                    }
                    ArrayList<String> arrayList = new ArrayList<>();
                    arrayList.add(mBridgeVideoView.f126295b.getAppName());
                    C16180g c16180gM111485a = C16181h.m111482a().m111485a(C16315c.m112030m().m111997k());
                    mBridgeVideoView.f126524aJ = new AcquireRewardPopViewParameters.Builder("", mBridgeVideoView.f126514W, mBridgeVideoView.f126520aF, c16180gM111485a != null ? c16180gM111485a.m111375r() : "US").setAutoDismissTime(mBridgeVideoView.f126522aH).setReduceTime(mBridgeVideoView.f126523aI).setBehaviourListener(new AcquireRewardPopViewBehaviourListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.11
                        @Override // com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewBehaviourListener
                        public final void onOutOfContentClicked(float f3, float f4) {
                            if (MBridgeVideoView.this.f126492A != null) {
                                MBridgeVideoView.this.f126492A.mo115024a(105, "");
                            }
                        }

                        @Override // com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewBehaviourListener
                        public final void onReceivedFail(String str) {
                            MBridgeVideoView.this.f126507P = false;
                            if (C16299b.m111873b()) {
                                MBridgeVideoView.this.setCover(false);
                            }
                            MBridgeVideoView.this.m115433h();
                            MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                            C16466i.m112826a(mBridgeVideoView2.f126295b, mBridgeVideoView2.f126514W, MBridgeVideoView.this.f126520aF, 2, str);
                        }

                        @Override // com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewBehaviourListener
                        public final void onReceivedSuccess(int i8) {
                            MBridgeVideoView.this.f126507P = false;
                            if (C16299b.m111873b()) {
                                MBridgeVideoView.this.setCover(false);
                            }
                            int iM115454o2 = MBridgeVideoView.this.m115454o() - i8;
                            MBridgeVideoView.this.f126295b.setVideoCompleteTime(iM115454o2);
                            MBridgeVideoView.this.m115433h();
                            InterfaceC17366a interfaceC17366a = MBridgeVideoView.this.notifyListener;
                            if (interfaceC17366a != null) {
                                interfaceC17366a.mo115024a(TsExtractor.TS_STREAM_TYPE_HDMV_DTS, Integer.valueOf(iM115454o2));
                            }
                            MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                            C16466i.m112826a(mBridgeVideoView2.f126295b, mBridgeVideoView2.f126514W, MBridgeVideoView.this.f126520aF, 1, "");
                        }
                    }).setRightAnswerList(arrayList).build();
                    mBridgeVideoView.postDelayed(mBridgeVideoView.f126537aX, 1000L);
                }
            }
        } catch (Throwable th) {
            C16489af.m112967b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private String m115409a(int i3, int i4) {
        if (i4 != 0) {
            try {
                return C16494ak.m113016a(Double.valueOf(i3 / i4)) + "";
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return i4 + "";
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m115410a(MBridgeVideoView mBridgeVideoView, String str) {
        JSONObject jSONObject;
        JSONException e3;
        if (mBridgeVideoView.f126492A != null) {
            CampaignEx campaignEx = mBridgeVideoView.f126295b;
            if (campaignEx != null) {
                campaignEx.setClickTempSource(1);
                try {
                    CampaignEx.C16376c rewardTemplateMode = mBridgeVideoView.f126295b.getRewardTemplateMode();
                    String str2 = "";
                    if (rewardTemplateMode != null) {
                        str2 = rewardTemplateMode.m112256f() + "";
                    }
                    C16466i.m112824a(mBridgeVideoView.f126294a, str, mBridgeVideoView.f126295b.getCampaignUnitId(), mBridgeVideoView.f126295b.isBidCampaign(), mBridgeVideoView.f126295b.getRequestId(), mBridgeVideoView.f126295b.getRequestIdNotice(), mBridgeVideoView.f126295b.getId(), str2);
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
            try {
                jSONObject = new JSONObject();
                try {
                    jSONObject.put(C16393a.f123086j, mBridgeVideoView.m115307a(0));
                } catch (JSONException e5) {
                    e3 = e5;
                    e3.printStackTrace();
                }
            } catch (JSONException e6) {
                jSONObject = null;
                e3 = e6;
            }
            mBridgeVideoView.f126492A.mo115024a(105, jSONObject);
            if (C16315c.m112030m().m111984c() != null) {
                try {
                    C17383b.m115511d(C16315c.m112030m().m111984c().getApplicationContext(), mBridgeVideoView.f126295b);
                } catch (Exception e7) {
                    C16489af.m112967b(MBridgeBaseView.TAG, e7.getMessage());
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m115411a(String str) {
        C16404b.m112516a(C16315c.m112030m().m111984c()).m112518a(str, new C173574());
    }

    /* JADX INFO: renamed from: aa */
    static /* synthetic */ int m115414aa(MBridgeVideoView mBridgeVideoView) {
        int i3 = mBridgeVideoView.f126521aG;
        mBridgeVideoView.f126521aG = i3 - 1;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public String m115416b(boolean z2) {
        if (!this.f126550am) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (!this.f126558au) {
                jSONObject.put("Alert_window_status", C16393a.f123058F);
            }
            if (this.f126560aw) {
                jSONObject.put("Alert_window_status", C16393a.f123056D);
            }
            if (this.f126559av) {
                jSONObject.put("Alert_window_status", C16393a.f123057E);
            }
            jSONObject.put("complete_info", z2 ? 1 : 2);
            return jSONObject.toString();
        } catch (Exception unused) {
            C16489af.m112967b(MBridgeBaseView.TAG, "getIVRewardStatusString ERROR");
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m115417b() {
        PlayerView playerView;
        boolean zM115428f = m115428f();
        this.f126298e = zM115428f;
        if (!zM115428f) {
            C16489af.m112967b(MBridgeBaseView.TAG, "MBridgeVideoView init fail");
        }
        if (C16491ah.m112977a().m112988a("i_l_s_t_r_i", false) && (playerView = this.mPlayerView) != null) {
            playerView.setNotifyListener(new PlayerView.OnPlayerViewVisibleListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.14
                @Override // com.mbridge.msdk.playercommon.PlayerView.OnPlayerViewVisibleListener
                public final void playerViewVisibleCallback() {
                    if (MBridgeVideoView.this.f126494C) {
                        return;
                    }
                    MBridgeVideoView.this.f126494C = true;
                    MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                    if (mBridgeVideoView.notifyListener == null || mBridgeVideoView.f126493B == null) {
                        return;
                    }
                    MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                    mBridgeVideoView2.notifyListener.mo115024a(20, mBridgeVideoView2.f126493B);
                }
            });
        }
        mo115308c();
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 100.0f);
        this.f126518aD = alphaAnimation;
        alphaAnimation.setDuration(200L);
    }

    /* JADX INFO: renamed from: b */
    static /* synthetic */ void m115418b(MBridgeVideoView mBridgeVideoView) {
        CampaignEx campaignEx = mBridgeVideoView.f126295b;
        if (campaignEx == null || !campaignEx.isDynamicView() || mBridgeVideoView.f126499H == null) {
            return;
        }
        if (mBridgeVideoView.f126500I == null) {
            mBridgeVideoView.addCTAView();
        }
        if (mBridgeVideoView.f126499H.getVisibility() != 0) {
            mBridgeVideoView.f126499H.setVisibility(0);
            mBridgeVideoView.postDelayed(mBridgeVideoView.f126536aW, 3000L);
        } else {
            mBridgeVideoView.f126499H.setVisibility(8);
            mBridgeVideoView.getHandler().removeCallbacks(mBridgeVideoView.f126536aW);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:108:0x0150 A[Catch: Exception -> 0x0031, TryCatch #0 {Exception -> 0x0031, blocks: (B:2:0x0000, B:4:0x0006, B:6:0x000c, B:8:0x001b, B:10:0x001f, B:12:0x0023, B:14:0x0027, B:18:0x0035, B:21:0x003d, B:23:0x0043, B:25:0x0047, B:27:0x004b, B:29:0x004f, B:31:0x0053, B:33:0x005f, B:35:0x0063, B:37:0x0067, B:39:0x006b, B:41:0x0077, B:43:0x007b, B:45:0x008b, B:47:0x0098, B:49:0x00a6, B:51:0x00af, B:53:0x00b3, B:55:0x00b7, B:57:0x00c3, B:59:0x00c7, B:61:0x00cb, B:63:0x00cf, B:65:0x00db, B:67:0x00df, B:68:0x00e2, B:70:0x00e8, B:72:0x00ee, B:74:0x00f2, B:76:0x00f9, B:78:0x00fd, B:80:0x0101, B:82:0x0105, B:84:0x010c, B:46:0x0092, B:86:0x0110, B:88:0x0114, B:90:0x011a, B:92:0x012f, B:109:0x0154, B:111:0x0158, B:102:0x0141, B:104:0x0145, B:106:0x0149, B:108:0x0150, B:112:0x015e, B:114:0x0162), top: B:118:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public void m115425e() {
        InterfaceC17366a interfaceC17366a;
        int i3;
        InterfaceC17366a interfaceC17366a2;
        boolean z2;
        try {
            CampaignEx campaignEx = this.f126295b;
            if (campaignEx != null && campaignEx.getRewardTemplateMode() != null && this.f126295b.getRewardTemplateMode().m112256f() == 5002010 && this.f126532aS && !(z2 = this.f126562ay)) {
                InterfaceC17366a interfaceC17366a3 = this.notifyListener;
                if (interfaceC17366a3 != null) {
                    this.f126532aS = true;
                    interfaceC17366a3.mo115024a(2, m115416b(z2));
                    return;
                }
                return;
            }
            if (!this.f126550am || ((i3 = this.f126555ar) != C16393a.f123060H && i3 != C16393a.f123061I)) {
                CampaignEx campaignEx2 = this.f126295b;
                if (campaignEx2 == null || campaignEx2.getAdSpaceT() == 2) {
                    InterfaceC17366a interfaceC17366a4 = this.notifyListener;
                    if (interfaceC17366a4 != null) {
                        this.f126532aS = true;
                        interfaceC17366a4.mo115024a(2, "");
                        return;
                    }
                    return;
                }
                int iM115454o = m115454o();
                int curPosition = this.mPlayerView.getCurPosition() / 1000;
                if (this.f126295b.getDynamicTempCode() != 5 || this.mCurrPlayNum <= 1) {
                    if ((iM115454o > 0 && curPosition < iM115454o) || iM115454o == 0) {
                        if (this.f126511T == 1 && !this.f126548ak) {
                            m115431g();
                            interfaceC17366a = this.notifyListener;
                            if (interfaceC17366a != null) {
                                interfaceC17366a.mo115024a(8, "");
                                return;
                            }
                            return;
                        }
                    }
                } else if (iM115454o != 0 && iM115454o > 0 && curPosition < iM115454o) {
                    if (this.f126511T == 1) {
                        m115431g();
                        interfaceC17366a = this.notifyListener;
                        if (interfaceC17366a != null) {
                            interfaceC17366a.mo115024a(8, "");
                            return;
                        }
                        return;
                    }
                }
                InterfaceC17366a interfaceC17366a5 = this.notifyListener;
                if (interfaceC17366a5 != null) {
                    this.f126532aS = true;
                    interfaceC17366a5.mo115024a(2, "");
                    return;
                }
                return;
            }
            if (this.f126558au) {
                if (i3 != C16393a.f123061I || (interfaceC17366a2 = this.notifyListener) == null) {
                    return;
                }
                this.f126532aS = true;
                interfaceC17366a2.mo115024a(2, m115416b(this.f126562ay));
                return;
            }
            if (i3 == C16393a.f123061I && this.f126516aB) {
                InterfaceC17366a interfaceC17366a6 = this.notifyListener;
                if (interfaceC17366a6 != null) {
                    this.f126532aS = true;
                    interfaceC17366a6.mo115024a(2, m115416b(this.f126562ay));
                    return;
                }
                return;
            }
            if (this.f126561ax) {
                int curPosition2 = this.mPlayerView.getCurPosition() / 1000;
                int videoLength = (int) ((curPosition2 / (this.mPlayerView.getDuration() == 0 ? this.f126295b.getVideoLength() : this.mPlayerView.getDuration())) * 100.0f);
                if (this.f126555ar == C16393a.f123060H) {
                    m115431g();
                    int i4 = this.f126556as;
                    if (i4 == C16393a.f123062J && videoLength >= this.f126557at) {
                        InterfaceC17366a interfaceC17366a7 = this.notifyListener;
                        if (interfaceC17366a7 != null) {
                            this.f126532aS = true;
                            interfaceC17366a7.mo115024a(2, m115416b(this.f126562ay));
                            return;
                        }
                        return;
                    }
                    if (i4 == C16393a.f123063K && curPosition2 >= this.f126557at) {
                        InterfaceC17366a interfaceC17366a8 = this.notifyListener;
                        if (interfaceC17366a8 != null) {
                            this.f126532aS = true;
                            interfaceC17366a8.mo115024a(2, m115416b(this.f126562ay));
                            return;
                        }
                        return;
                    }
                    InterfaceC17366a interfaceC17366a9 = this.notifyListener;
                    if (interfaceC17366a9 != null) {
                        interfaceC17366a9.mo115024a(8, "");
                    }
                }
                if (this.f126555ar == C16393a.f123061I) {
                    int i5 = this.f126556as;
                    if (i5 == C16393a.f123062J && videoLength >= this.f126557at) {
                        m115431g();
                        InterfaceC17366a interfaceC17366a10 = this.notifyListener;
                        if (interfaceC17366a10 != null) {
                            interfaceC17366a10.mo115024a(8, "");
                            return;
                        }
                        return;
                    }
                    if (i5 != C16393a.f123063K || curPosition2 < this.f126557at) {
                        return;
                    }
                    m115431g();
                    InterfaceC17366a interfaceC17366a11 = this.notifyListener;
                    if (interfaceC17366a11 != null) {
                        interfaceC17366a11.mo115024a(8, "");
                    }
                }
            }
        } catch (Exception e3) {
            C16489af.m112967b(MBridgeBaseView.TAG, e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: f */
    private boolean m115428f() {
        try {
            this.mPlayerView = (PlayerView) findViewById(filterFindViewId(this.f126517aC, "mbridge_vfpv"));
            this.mSoundImageView = (SoundImageView) findViewById(filterFindViewId(this.f126517aC, "mbridge_sound_switch"));
            this.f126564s = (TextView) findViewById(filterFindViewId(this.f126517aC, "mbridge_tv_count"));
            View viewFindViewById = findViewById(filterFindViewId(this.f126517aC, "mbridge_rl_playing_close"));
            this.f126565t = viewFindViewById;
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(4);
            }
            this.f126566u = (RelativeLayout) findViewById(filterFindViewId(this.f126517aC, "mbridge_top_control"));
            this.f126567v = (ImageView) findViewById(filterFindViewId(this.f126517aC, "mbridge_videoview_bg"));
            this.f126568w = (ProgressBar) findViewById(filterFindViewId(this.f126517aC, "mbridge_video_progress_bar"));
            this.f126569x = (FeedBackButton) findViewById(filterFindViewId(this.f126517aC, "mbridge_native_endcard_feed_btn"));
            this.f126570y = (ImageView) findViewById(filterFindViewId(this.f126517aC, "mbridge_iv_link"));
            this.f126527aM = (RelativeLayout) findViewById(filterFindViewId(this.f126517aC, "mbridge_reward_scale_webview_layout"));
            this.f126529aO = (RelativeLayout) findViewById(filterFindViewId(this.f126517aC, "mbridge_reward_header_layout"));
            if (this.f126527aM != null) {
                CollapsibleWebView collapsibleWebView = new CollapsibleWebView(getContext());
                this.f126528aN = collapsibleWebView;
                this.f126527aM.addView(collapsibleWebView, new RelativeLayout.LayoutParams(-1, -1));
            }
            C16494ak.m113033a(1, this.f126570y, this.f126295b, this.f126294a, false, new InterfaceC16318a() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.20
                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void close() {
                    MBridgeVideoView.this.m115433h();
                }

                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void showed() {
                    MBridgeVideoView.this.m115431g();
                }

                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void summit(String str) {
                    MBridgeVideoView.this.m115433h();
                }
            });
            this.f126571z = (MBridgeSegmentsProgressBar) findViewById(filterFindViewId(this.f126517aC, "mbridge_reward_segment_progressbar"));
            this.f126499H = (FrameLayout) findViewById(filterFindViewId(this.f126517aC, "mbridge_reward_cta_layout"));
            this.f126519aE = (MBridgeBaitClickView) findViewById(filterFindViewId(this.f126517aC, "mbridge_animation_click_view"));
            this.f126504M = (RelativeLayout) findViewById(filterFindViewId(this.f126517aC, "mbridge_reward_moreoffer_layout"));
            this.f126525aK = (MBAcquireRewardPopView) findViewById(filterFindViewId(this.f126517aC, "mbridge_reward_popview"));
            this.tvFlag = (TextView) findViewById(filterFindViewId(this.f126517aC, "mbridge_tv_flag"));
            return isNotNULL(this.mPlayerView, this.mSoundImageView, this.f126564s, this.f126565t);
        } catch (Throwable th) {
            C16489af.m112968b(MBridgeBaseView.TAG, th.getMessage(), th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m115431g() {
        try {
            PlayerView playerView = this.mPlayerView;
            if (playerView != null) {
                playerView.onPause();
                CampaignEx campaignEx = this.f126295b;
                if (campaignEx != null && !campaignEx.isRewardPopViewShowed) {
                    removeCallbacks(this.f126537aX);
                }
                if (C16299b.m111872a()) {
                    this.mPlayerView.setIsCovered(this.f126526aL || this.f126506O || this.f126507P);
                }
                CampaignEx campaignEx2 = this.f126295b;
                if (campaignEx2 == null || campaignEx2.getNativeVideoTracking() == null || this.f126295b.isHasReportAdTrackPause()) {
                    return;
                }
                this.f126295b.setHasReportAdTrackPause(true);
                Context contextM111984c = C16315c.m112030m().m111984c();
                CampaignEx campaignEx3 = this.f126295b;
                C16185a.m111529a(contextM111984c, campaignEx3, this.f126514W, campaignEx3.getNativeVideoTracking().m112369m(), false, false);
            }
        } catch (Throwable th) {
            C16489af.m112968b(MBridgeBaseView.TAG, th.getMessage(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m115433h() {
        C17365c c17365c;
        RelativeLayout relativeLayout;
        try {
            CampaignEx campaignEx = this.f126295b;
            if (campaignEx == null || campaignEx.getRewardTemplateMode() == null || this.f126295b.getRewardTemplateMode().m112256f() != 5002010 || (relativeLayout = this.f126529aO) == null || relativeLayout.getVisibility() == 0) {
                if (!this.f126541ad) {
                    boolean zPlayVideo = this.mPlayerView.playVideo();
                    CampaignEx campaignEx2 = this.f126295b;
                    if (campaignEx2 != null && campaignEx2.getPlayable_ads_without_video() != 2 && !zPlayVideo && (c17365c = this.f126534aU) != null) {
                        c17365c.onPlayError("play video failed");
                    }
                    this.f126541ad = true;
                    return;
                }
                MBAcquireRewardPopView mBAcquireRewardPopView = this.f126525aK;
                if (mBAcquireRewardPopView != null && this.f126507P) {
                    mBAcquireRewardPopView.onResume();
                }
                if (this.f126507P) {
                    return;
                }
                if (!C16299b.m111872a()) {
                    m115436i();
                } else {
                    if (this.f126526aL || this.f126506O) {
                        return;
                    }
                    this.mPlayerView.setIsCovered(false);
                    m115436i();
                }
            }
        } catch (Exception e3) {
            C16489af.m112968b(MBridgeBaseView.TAG, e3.getMessage(), e3);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m115436i() {
        if (this.f126562ay) {
            if (!this.f126563az) {
                this.mPlayerView.seekToEndFrame();
            }
            this.f126563az = true;
        } else {
            this.mPlayerView.onResume();
        }
        CampaignEx campaignEx = this.f126295b;
        if (campaignEx == null || campaignEx.isRewardPopViewShowed) {
            return;
        }
        post(this.f126537aX);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m115439j() {
        if (!this.f126298e || this.f126565t.getVisibility() == 0) {
            return;
        }
        if (!this.f126301h || this.f126498G) {
            this.f126565t.setVisibility(0);
        }
        this.f126544ag = true;
    }

    /* JADX INFO: renamed from: k */
    private void m115442k() {
        CampaignEx campaignEx = this.f126295b;
        if (campaignEx == null || campaignEx.getAdSpaceT() == 2) {
            return;
        }
        m115445l();
    }

    /* JADX INFO: renamed from: l */
    private void m115445l() {
        int iM112251b;
        int iM112256f;
        float fM113066f = C16494ak.m113066f(this.f126294a);
        float fM113064e = C16494ak.m113064e(this.f126294a);
        double d3 = this.f126538aa;
        if (d3 > 0.0d) {
            double d4 = this.f126539ab;
            if (d4 > 0.0d && fM113066f > 0.0f && fM113064e > 0.0f) {
                double d5 = d3 / d4;
                double d6 = fM113066f / fM113064e;
                C16489af.m112969c(MBridgeBaseView.TAG, "videoWHDivide:" + d5 + "  screenWHDivide:" + d6);
                double dM113016a = C16494ak.m113016a(Double.valueOf(d5));
                double dM113016a2 = C16494ak.m113016a(Double.valueOf(d6));
                C16489af.m112969c(MBridgeBaseView.TAG, "videoWHDivideFinal:" + dM113016a + "  screenWHDivideFinal:" + dM113016a2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mPlayerView.getLayoutParams();
                if (dM113016a > dM113016a2) {
                    double d7 = (((double) fM113066f) * this.f126539ab) / this.f126538aa;
                    layoutParams.width = -1;
                    layoutParams.height = (int) d7;
                    layoutParams.gravity = 17;
                } else if (dM113016a < dM113016a2) {
                    layoutParams.width = (int) (((double) fM113064e) * d5);
                    layoutParams.height = -1;
                    layoutParams.gravity = 17;
                } else {
                    layoutParams.width = -1;
                    layoutParams.height = -1;
                }
                try {
                    CampaignEx campaignEx = this.f126295b;
                    if (campaignEx != null && campaignEx.isDynamicView()) {
                        if (this.f126295b.getRewardTemplateMode() != null) {
                            iM112256f = this.f126295b.getRewardTemplateMode().m112256f();
                            iM112251b = this.f126295b.getRewardTemplateMode().m112251b();
                        } else {
                            iM112251b = this.f126294a.getResources().getConfiguration().orientation;
                            iM112256f = 904;
                        }
                        if (iM112256f == 102 || iM112256f == 202) {
                            if (iM112251b == 1) {
                                layoutParams.width = -1;
                                layoutParams.gravity = 17;
                                layoutParams.height = (int) (this.f126539ab / (this.f126538aa / ((double) fM113066f)));
                            } else {
                                layoutParams.height = -1;
                                layoutParams.gravity = 17;
                                layoutParams.width = (int) (((double) fM113064e) * d5);
                            }
                        }
                        if (iM112256f == 202 && !TextUtils.isEmpty(this.f126295b.getImageUrl())) {
                            m115411a(this.f126295b.getImageUrl());
                        }
                        if (iM112256f == 302 || iM112256f == 802 || iM112256f == 5002010) {
                            double d8 = this.f126538aa;
                            double d9 = this.f126539ab;
                            if (d8 / d9 > 1.0d) {
                                layoutParams.width = -1;
                                layoutParams.height = (int) ((d9 * ((double) fM113066f)) / d8);
                            } else {
                                int iM113019a = C16494ak.m113019a(getContext(), 220.0f);
                                layoutParams.width = (int) ((this.f126538aa * ((double) iM113019a)) / this.f126539ab);
                                layoutParams.height = iM113019a;
                            }
                        }
                    }
                } catch (Throwable th) {
                    C16489af.m112967b(MBridgeBaseView.TAG, th.getMessage());
                }
                this.mPlayerView.setLayoutParams(layoutParams);
                setMatchParent();
                return;
            }
        }
        m115449m();
    }

    /* JADX INFO: renamed from: m */
    private void m115449m() {
        try {
            setLayoutParam(0, 0, -1, -1);
            if (isLandscape() || !this.f126298e) {
                return;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mPlayerView.getLayoutParams();
            int iM113066f = C16494ak.m113066f(this.f126294a);
            layoutParams.width = -1;
            layoutParams.height = (iM113066f * 9) / 16;
            layoutParams.gravity = 17;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public void m115451n() {
        CampaignEx campaignEx = this.f126295b;
        if (campaignEx != null) {
            campaignEx.setCampaignUnitId(this.f126514W);
            C16320b.m112084a().m112096a(this.f126514W + "_1", this.f126295b);
        }
        if (!C16320b.m112084a().m112102b()) {
            FeedBackButton feedBackButton = this.f126569x;
            if (feedBackButton != null) {
                feedBackButton.setVisibility(8);
                return;
            }
            return;
        }
        if (this.f126569x != null) {
            C16320b.m112084a().m112097a(this.f126514W + "_1", this.f126569x);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public int m115454o() {
        int videoCompleteTime = 0;
        try {
            int iM115457p = m115457p();
            CampaignEx campaignEx = this.f126295b;
            if (campaignEx == null) {
                return iM115457p;
            }
            videoCompleteTime = campaignEx.getVideoCompleteTime();
            if (this.f126295b.getDynamicTempCode() != 5 && videoCompleteTime > iM115457p) {
                videoCompleteTime = iM115457p;
            }
            if (videoCompleteTime <= 0) {
                return iM115457p;
            }
        } catch (Throwable th) {
            C16489af.m112967b(MBridgeBaseView.TAG, th.getMessage());
        }
        return videoCompleteTime;
    }

    /* JADX INFO: renamed from: p */
    private int m115457p() {
        try {
            C17365c c17365c = this.f126534aU;
            int iM115477b = c17365c != null ? c17365c.m115477b() : 0;
            return iM115477b == 0 ? this.f126295b.getVideoLength() : iM115477b;
        } catch (Throwable th) {
            C16489af.m112967b(MBridgeBaseView.TAG, th.getMessage());
            return 0;
        }
    }

    public void addCTAView() {
        if (this.f126499H == null) {
            return;
        }
        if (this.f126500I == null) {
            MBridgeClickCTAView mBridgeClickCTAView = new MBridgeClickCTAView(getContext());
            this.f126500I = mBridgeClickCTAView;
            mBridgeClickCTAView.setCampaign(this.f126295b);
            this.f126500I.setUnitId(this.f126514W);
            InterfaceC17366a interfaceC17366a = this.f126492A;
            if (interfaceC17366a != null) {
                this.f126500I.setNotifyListener(new C17375i(interfaceC17366a));
            }
            this.f126500I.preLoadData(this.f126501J);
        }
        this.f126499H.addView(this.f126500I);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void alertWebViewShowed() {
        this.f126506O = true;
        setShowingAlertViewCover(true);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    /* JADX INFO: renamed from: c */
    protected final void mo115308c() {
        super.mo115308c();
        if (this.f126298e) {
            if (!this.f126301h) {
                this.mPlayerView.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.16
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        MBridgeVideoView.this.f126295b.setClickTempSource(1);
                        MBridgeVideoView.this.f126295b.setTriggerClickSource(2);
                        C16457d.m112733a().m112741a("m_player_click", MBridgeVideoView.this.f126295b);
                        if (MBridgeVideoView.this.notifyListener != null) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put(C16393a.f123086j, MBridgeVideoView.this.mPlayerView.buildH5JsonObject(0));
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                            MBridgeVideoView.this.notifyListener.mo115024a(1, jSONObject);
                        }
                    }
                });
            } else if (C17269a.m115217a(this.f126295b) == -1 || C17269a.m115217a(this.f126295b) == 100) {
                this.mPlayerView.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.15
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (MBridgeVideoView.this.notifyListener != null) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put(C16393a.f123086j, MBridgeVideoView.this.mPlayerView.buildH5JsonObject(0));
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                            MBridgeVideoView.this.f126295b.setClickTempSource(1);
                            MBridgeVideoView.this.f126295b.setTriggerClickSource(2);
                            MBridgeVideoView.this.notifyListener.mo115024a(1, jSONObject);
                        }
                        if (MBridgeVideoView.this.f126553ap != null) {
                            try {
                                MBridgeVideoView.this.f126553ap.adUserInteraction(InteractionType.CLICK);
                                C16489af.m112964a("omsdk", "play video view:  click");
                            } catch (Exception e4) {
                                C16489af.m112967b("omsdk", e4.getMessage());
                            }
                        }
                        MBridgeVideoView.this.setCTALayoutVisibleOrGone();
                    }
                });
            }
            SoundImageView soundImageView = this.mSoundImageView;
            if (soundImageView != null) {
                soundImageView.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.17
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C16458e c16458e = new C16458e();
                        Integer num = 2;
                        PlayerView playerView = MBridgeVideoView.this.mPlayerView;
                        if (playerView != null) {
                            c16458e.m112758a("mute_state", Boolean.valueOf(playerView.isSilent()));
                            if (MBridgeVideoView.this.mPlayerView.isSilent()) {
                                num = 1;
                            }
                        }
                        if (num.intValue() == 1) {
                            MBridgeVideoView.this.mMuteSwitch = 2;
                        } else {
                            MBridgeVideoView.this.mMuteSwitch = 1;
                        }
                        InterfaceC17366a interfaceC17366a = MBridgeVideoView.this.notifyListener;
                        if (interfaceC17366a != null) {
                            interfaceC17366a.mo115024a(5, num);
                        }
                        C16457d.m112733a().m112742a("m_sound_click", MBridgeVideoView.this.f126295b, c16458e);
                    }
                });
            }
            this.f126565t.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.18
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    try {
                        C16458e c16458e = new C16458e();
                        c16458e.m112758a("type", 1);
                        C16457d.m112733a().m112746a("2000152", c16458e);
                        C16457d.m112733a().m112742a("2000148", MBridgeVideoView.this.f126295b, c16458e);
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            e3.printStackTrace();
                        }
                    }
                    if (!MBridgeVideoView.this.f126550am) {
                        CampaignEx campaignEx = MBridgeVideoView.this.f126295b;
                        if (campaignEx == null || campaignEx.getRewardTemplateMode() == null || MBridgeVideoView.this.f126295b.getRewardTemplateMode().m112256f() != 5002010 || !MBridgeVideoView.this.f126562ay) {
                            MBridgeVideoView.this.m115425e();
                            return;
                        }
                        MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                        if (mBridgeVideoView.notifyListener != null) {
                            mBridgeVideoView.f126532aS = true;
                            MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                            mBridgeVideoView2.notifyListener.mo115024a(2, mBridgeVideoView2.m115416b(mBridgeVideoView2.f126562ay));
                            return;
                        }
                        return;
                    }
                    MBridgeVideoView.this.f126516aB = true;
                    CampaignEx campaignEx2 = MBridgeVideoView.this.f126295b;
                    if (campaignEx2 != null && campaignEx2.getRewardTemplateMode() != null && MBridgeVideoView.this.f126295b.getRewardTemplateMode().m112256f() == 5002010 && MBridgeVideoView.this.f126562ay) {
                        MBridgeVideoView mBridgeVideoView3 = MBridgeVideoView.this;
                        if (mBridgeVideoView3.notifyListener != null) {
                            mBridgeVideoView3.f126532aS = true;
                            MBridgeVideoView mBridgeVideoView4 = MBridgeVideoView.this;
                            mBridgeVideoView4.notifyListener.mo115024a(2, mBridgeVideoView4.m115416b(mBridgeVideoView4.f126562ay));
                            return;
                        }
                        return;
                    }
                    if (MBridgeVideoView.this.f126561ax) {
                        MBridgeVideoView.this.m115425e();
                        return;
                    }
                    InterfaceC17366a interfaceC17366a = MBridgeVideoView.this.notifyListener;
                    if (interfaceC17366a != null) {
                        interfaceC17366a.mo115024a(123, "");
                    }
                }
            });
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void closeVideoOperate(int i3, int i4) {
        if (i3 == 1) {
            this.f126516aB = true;
            if (getVisibility() == 0) {
                m115425e();
            }
            try {
                C16458e c16458e = new C16458e();
                c16458e.m112758a("type", 1);
                C16457d.m112733a().m112746a("2000152", c16458e);
                C16457d.m112733a().m112742a("2000148", this.f126295b, c16458e);
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    th.printStackTrace();
                }
            }
        }
        if (i4 == 1) {
            gonePlayingCloseView();
        } else if (i4 == 2) {
            if (this.f126515aA && getVisibility() == 0) {
                return;
            }
            m115439j();
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void defaultShow() {
        super.defaultShow();
        this.f126540ac = true;
        showVideoLocation(0, 0, C16494ak.m113066f(this.f126294a), C16494ak.m113064e(this.f126294a), 0, 0, 0, 0, 0);
        videoOperate(1);
        if (this.f126509R == 0) {
            closeVideoOperate(-1, 2);
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void dismissAllAlert() {
        MBAlertDialog mBAlertDialog = this.f126512U;
        if (mBAlertDialog != null) {
            mBAlertDialog.dismiss();
        }
        InterfaceC17366a interfaceC17366a = this.notifyListener;
        if (interfaceC17366a != null) {
            interfaceC17366a.mo115024a(125, "");
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public int getBorderViewHeight() {
        return f126490q;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public int getBorderViewLeft() {
        return f126488o;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public int getBorderViewRadius() {
        return f126486m;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public int getBorderViewTop() {
        return f126487n;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public int getBorderViewWidth() {
        return f126489p;
    }

    public int getCloseAlert() {
        return this.f126511T;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public String getCurrentProgress() {
        try {
            int iM115472a = this.f126534aU.m115472a();
            CampaignEx campaignEx = this.f126295b;
            int videoLength = campaignEx != null ? campaignEx.getVideoLength() : 0;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(NotificationCompat.CATEGORY_PROGRESS, m115409a(iM115472a, videoLength));
            jSONObject.put("time", iM115472a);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, videoLength + "");
            return jSONObject.toString();
        } catch (Throwable th) {
            C16489af.m112968b(MBridgeBaseView.TAG, th.getMessage(), th);
            return JsonUtils.EMPTY_JSON;
        }
    }

    public int getMute() {
        return this.f126551an;
    }

    public String getUnitId() {
        return this.f126514W;
    }

    public int getVideoSkipTime() {
        return this.f126509R;
    }

    public void gonePlayingCloseView() {
        if (this.f126298e && this.f126565t.getVisibility() != 8) {
            this.f126565t.setVisibility(8);
            this.f126544ag = false;
        }
        if (this.f126535aV || this.f126547aj || this.f126545ah) {
            return;
        }
        this.f126535aV = true;
        int i3 = this.f126509R;
        if (i3 < 0) {
            return;
        }
        if (i3 == 0) {
            this.f126547aj = true;
        } else {
            new Handler().postDelayed(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.2
                @Override // java.lang.Runnable
                public final void run() {
                    MBridgeVideoView.this.f126547aj = true;
                }
            }, this.f126509R * 1000);
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void hideAlertView(int i3) {
        if (this.f126506O) {
            this.f126506O = false;
            this.f126558au = true;
            setShowingAlertViewCover(false);
            C17518b.m115780a().m115786a(C16315c.m112030m().m111997k(), this.f126514W, false);
            C16466i.m112820a(this.f126294a, this.f126295b, C17519c.f127097a, this.f126514W, 1, i3, 1);
            if (i3 == 0) {
                m115433h();
                if (this.f126550am) {
                    int i4 = this.f126555ar;
                    if (i4 == C16393a.f123061I || i4 == C16393a.f123060H) {
                        this.f126559av = true;
                        InterfaceC17366a interfaceC17366a = this.notifyListener;
                        if (interfaceC17366a != null) {
                            interfaceC17366a.mo115024a(MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, "");
                        }
                        CampaignEx campaignEx = this.f126295b;
                        if (campaignEx != null && campaignEx.getRewardTemplateMode() != null && this.f126295b.getRewardTemplateMode().m112256f() == 5002010) {
                            m115439j();
                            return;
                        } else {
                            this.f126515aA = true;
                            gonePlayingCloseView();
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            this.f126560aw = true;
            boolean z2 = this.f126550am;
            if (z2 && this.f126555ar == C16393a.f123061I) {
                m115433h();
                return;
            }
            if (z2 && this.f126555ar == C16393a.f123060H) {
                InterfaceC17366a interfaceC17366a2 = this.notifyListener;
                if (interfaceC17366a2 != null) {
                    this.f126532aS = true;
                    interfaceC17366a2.mo115024a(2, m115416b(this.f126562ay));
                    return;
                }
                return;
            }
            InterfaceC17366a interfaceC17366a3 = this.notifyListener;
            if (interfaceC17366a3 != null) {
                this.f126532aS = true;
                interfaceC17366a3.mo115024a(2, "");
            }
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public boolean isH5Canvas() {
        return getLayoutParams().height < C16494ak.m113064e(this.f126294a.getApplicationContext());
    }

    public boolean isInstDialogShowing() {
        return this.f126526aL;
    }

    public boolean isMiniCardShowing() {
        return this.f126543af;
    }

    public boolean isRewardPopViewShowing() {
        return this.f126507P;
    }

    public boolean isShowingAlertView() {
        return this.f126506O;
    }

    public boolean isShowingTransparent() {
        return this.f126548ak;
    }

    public boolean isfront() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return false;
        }
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int childCount = viewGroup.getChildCount();
        int i3 = iIndexOfChild + 1;
        boolean z2 = false;
        while (i3 <= childCount - 1) {
            if (viewGroup.getChildAt(i3).getVisibility() == 0 && this.f126543af) {
                return false;
            }
            i3++;
            z2 = true;
        }
        return z2;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void notifyCloseBtn(int i3) {
        if (i3 == 0) {
            this.f126545ah = true;
            this.f126547aj = false;
        } else if (i3 == 1) {
            this.f126546ai = true;
        }
    }

    public void notifyVideoClose() {
        this.f126532aS = true;
        this.notifyListener.mo115024a(2, "");
    }

    public void onActivityPause() {
        try {
            MBAcquireRewardPopView mBAcquireRewardPopView = this.f126525aK;
            if (mBAcquireRewardPopView != null) {
                mBAcquireRewardPopView.onPause();
            }
        } catch (Throwable th) {
            C16489af.m112967b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    public void onActivityResume() {
        try {
            MBAcquireRewardPopView mBAcquireRewardPopView = this.f126525aK;
            if (mBAcquireRewardPopView != null) {
                mBAcquireRewardPopView.onResume();
            }
        } catch (Throwable th) {
            C16489af.m112967b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    public void onActivityStop() {
        try {
            MBAcquireRewardPopView mBAcquireRewardPopView = this.f126525aK;
            if (mBAcquireRewardPopView != null) {
                mBAcquireRewardPopView.onStop();
            }
        } catch (Throwable th) {
            C16489af.m112967b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    public void onBackPress() {
        boolean z2;
        if (this.f126543af || this.f126506O || this.f126559av) {
            return;
        }
        CampaignEx campaignEx = this.f126295b;
        if (campaignEx != null && campaignEx.getRewardTemplateMode() != null && this.f126295b.getRewardTemplateMode().m112256f() == 5002010 && (z2 = this.f126562ay)) {
            InterfaceC17366a interfaceC17366a = this.notifyListener;
            if (interfaceC17366a != null) {
                this.f126532aS = true;
                interfaceC17366a.mo115024a(2, m115416b(z2));
                return;
            }
            return;
        }
        if (this.f126544ag) {
            m115425e();
            return;
        }
        boolean z3 = this.f126545ah;
        if (z3 && this.f126546ai) {
            m115425e();
        } else {
            if (z3 || !this.f126547aj) {
                return;
            }
            m115425e();
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        CampaignEx campaignEx = this.f126295b;
        if ((campaignEx == null || !campaignEx.isDynamicView()) && this.f126298e && this.f126540ac) {
            m115442k();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            if (this.f126536aW != null) {
                getHandler().removeCallbacks(this.f126536aW);
            }
            if (this.f126520aF != 0) {
                removeCallbacks(this.f126537aX);
            }
        } catch (Throwable th) {
            C16489af.m112967b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    public void preLoadData(C17503b c17503b) {
        this.f126501J = c17503b;
        if (!this.f126298e) {
            InterfaceC17366a interfaceC17366a = this.notifyListener;
            if (interfaceC17366a != null) {
                interfaceC17366a.mo115024a(12, "MBridgeVideoView initSuccess false");
            }
        } else if (!TextUtils.isEmpty(this.f126508Q) && this.f126295b != null) {
            AdSession adSession = this.f126552ao;
            if (adSession != null) {
                adSession.registerAdView(this.mPlayerView);
                SoundImageView soundImageView = this.mSoundImageView;
                if (soundImageView != null) {
                    this.f126552ao.addFriendlyObstruction(soundImageView, FriendlyObstructionPurpose.OTHER, null);
                }
                this.f126552ao.addFriendlyObstruction(this.f126564s, FriendlyObstructionPurpose.OTHER, null);
                this.f126552ao.addFriendlyObstruction(this.f126565t, FriendlyObstructionPurpose.VIDEO_CONTROLS, null);
            }
            CampaignEx campaignEx = this.f126295b;
            if (campaignEx != null && C16499ap.m113096b(campaignEx.getVideoResolution())) {
                String videoResolution = this.f126295b.getVideoResolution();
                C16489af.m112969c(MBridgeBaseView.TAG, "MBridgeBaseView videoResolution:" + videoResolution);
                String[] strArrSplit = videoResolution.split("x");
                if (strArrSplit.length == 2) {
                    if (C16494ak.m113085m(strArrSplit[0]) > 0.0d) {
                        this.f126538aa = C16494ak.m113085m(strArrSplit[0]);
                    }
                    if (C16494ak.m113085m(strArrSplit[1]) > 0.0d) {
                        this.f126539ab = C16494ak.m113085m(strArrSplit[1]);
                    }
                    C16489af.m112969c(MBridgeBaseView.TAG, "MBridgeBaseView mVideoW:" + this.f126538aa + "  mVideoH:" + this.f126539ab);
                }
                if (this.f126538aa <= 0.0d) {
                    this.f126538aa = 1280.0d;
                }
                if (this.f126539ab <= 0.0d) {
                    this.f126539ab = 720.0d;
                }
            }
            this.mPlayerView.initBufferIngParam(this.f126510S);
            this.mPlayerView.initVFPData(this.f126508Q, this.f126295b.getVideoUrlEncode(), this.f126534aU);
            soundOperate(this.f126551an, -1, null);
        }
        f126491r = false;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void progressBarOperate(int i3) {
        ProgressBar progressBar;
        if (this.f126298e) {
            if (i3 == 1) {
                ProgressBar progressBar2 = this.f126568w;
                if (progressBar2 != null) {
                    progressBar2.setVisibility(8);
                    return;
                }
                return;
            }
            if (i3 != 2 || (progressBar = this.f126568w) == null) {
                return;
            }
            progressBar.setVisibility(0);
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void progressOperate(int i3, int i4) {
        if (this.f126298e) {
            C16489af.m112969c(MBridgeBaseView.TAG, "progressOperate progress:" + i3);
            CampaignEx campaignEx = this.f126295b;
            int videoLength = campaignEx != null ? campaignEx.getVideoLength() : 0;
            if (i3 > 0 && i3 <= videoLength && this.mPlayerView != null) {
                C16489af.m112969c(MBridgeBaseView.TAG, "progressOperate progress:" + i3);
                this.mPlayerView.seekTo(i3 * 1000);
            }
            if (i4 == 1) {
                this.f126564s.setVisibility(8);
            } else if (i4 == 2) {
                this.f126564s.setVisibility(0);
            }
            if (this.f126564s.getVisibility() == 0) {
                m115451n();
            }
        }
    }

    public void releasePlayer() {
        try {
            PlayerView playerView = this.mPlayerView;
            if (playerView != null && !this.f126542ae) {
                playerView.release();
                C16458e c16458e = new C16458e();
                c16458e.m112758a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(System.currentTimeMillis() - f126485aQ));
                C16457d.m112733a().m112742a("2000146", this.f126295b, c16458e);
            }
            C17365c c17365c = this.f126534aU;
            if (c17365c != null) {
                c17365c.m115478c();
            }
            if (this.f126492A != null) {
                this.f126492A = null;
            }
        } catch (Exception e3) {
            C16489af.m112967b(MBridgeBaseView.TAG, e3.getMessage());
        }
    }

    public void setAdSession(AdSession adSession) {
        this.f126552ao = adSession;
    }

    public void setBufferTimeout(int i3) {
        this.f126510S = i3;
    }

    public void setCTALayoutVisibleOrGone() {
        CampaignEx campaignEx = this.f126295b;
        if (campaignEx == null || this.f126499H == null) {
            return;
        }
        if (campaignEx.getRewardTemplateMode() == null || this.f126295b.getRewardTemplateMode().m112256f() != 902) {
            int i3 = this.f126503L;
            if (i3 != -5) {
                if (i3 == -3) {
                    return;
                }
                if (this.f126500I == null) {
                    addCTAView();
                }
                if (this.f126503L == -1) {
                    if (this.f126499H.getVisibility() != 0) {
                        this.f126499H.setVisibility(0);
                        postDelayed(this.f126536aW, 3000L);
                    } else {
                        this.f126499H.setVisibility(8);
                        getHandler().removeCallbacks(this.f126536aW);
                    }
                }
                if (this.f126503L >= 0) {
                    this.f126499H.setVisibility(0);
                    return;
                }
                return;
            }
            if (this.f126502K < -1) {
                return;
            }
            if (this.f126500I == null) {
                addCTAView();
            }
            int i4 = this.f126502K;
            if (i4 >= 0) {
                this.f126499H.setVisibility(0);
                return;
            }
            if (i4 == -1) {
                if (this.f126499H.getVisibility() != 0) {
                    this.f126499H.setVisibility(0);
                    postDelayed(this.f126536aW, 3000L);
                } else {
                    this.f126499H.setVisibility(8);
                    getHandler().removeCallbacks(this.f126536aW);
                }
            }
        }
    }

    public void setCamPlayOrderCallback(InterfaceC17255a interfaceC17255a, List<CampaignEx> list, int i3, int i4) {
        MBridgeSegmentsProgressBar mBridgeSegmentsProgressBar;
        this.f126495D = interfaceC17255a;
        this.mCampaignSize = list.size();
        this.mCurrPlayNum = i3;
        this.f126497F = i4;
        this.mCampOrderViewData = list;
        CampaignEx campaignEx = this.f126295b;
        if (campaignEx == null || campaignEx.getDynamicTempCode() != 5) {
            CampaignEx campaignEx2 = this.f126295b;
            if (campaignEx2 == null || campaignEx2.getProgressBarShow() != 1 || (mBridgeSegmentsProgressBar = this.f126571z) == null) {
                return;
            }
            mBridgeSegmentsProgressBar.init(1, 3);
            this.f126571z.setVisibility(0);
            return;
        }
        MBridgeSegmentsProgressBar mBridgeSegmentsProgressBar2 = this.f126571z;
        if (mBridgeSegmentsProgressBar2 == null || this.mCampOrderViewData == null) {
            return;
        }
        if (this.mCampaignSize > 1) {
            mBridgeSegmentsProgressBar2.setVisibility(0);
            this.f126571z.init(this.mCampaignSize, 2);
            for (int i5 = 0; i5 < this.mCampOrderViewData.size(); i5++) {
                int videoPlayProgress = this.mCampOrderViewData.get(i5).getVideoPlayProgress();
                if (videoPlayProgress > 0) {
                    this.f126571z.setProgress(videoPlayProgress, i5);
                }
                if (this.mCampOrderViewData.get(i5).isRewardPopViewShowed) {
                    this.f126505N = true;
                }
            }
            return;
        }
        CampaignEx campaignEx3 = this.f126295b;
        if (campaignEx3 == null || campaignEx3.getProgressBarShow() != 1) {
            this.f126571z.setVisibility(8);
            return;
        }
        MBridgeSegmentsProgressBar mBridgeSegmentsProgressBar3 = this.f126571z;
        if (mBridgeSegmentsProgressBar3 != null) {
            mBridgeSegmentsProgressBar3.init(1, 3);
            this.f126571z.setVisibility(0);
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void setCampaign(CampaignEx campaignEx) {
        super.setCampaign(campaignEx);
        C17365c c17365c = this.f126534aU;
        if (c17365c != null) {
            c17365c.m115474a(campaignEx);
            C17365c c17365c2 = this.f126534aU;
            int iM115856r = (campaignEx == null || campaignEx.getReady_rate() == -1) ? C17518b.m115780a().m115786a(C16315c.m112030m().m111997k(), this.f126514W, false).m115856r() : campaignEx.getReady_rate();
            c17365c2.m115473a(iM115856r, C17518b.m115780a().m115786a(C16315c.m112030m().m111997k(), this.f126514W, false).m115858s());
        }
    }

    public void setCloseAlert(int i3) {
        this.f126511T = i3;
    }

    public void setContainerViewOnNotifyListener(InterfaceC17366a interfaceC17366a) {
        this.f126492A = interfaceC17366a;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void setCover(boolean z2) {
        if (this.f126298e) {
            this.mPlayerView.setIsCovered(z2);
        }
    }

    public void setDialogRole(int i3) {
        this.f126561ax = i3 == 1;
        C16489af.m112967b(MBridgeBaseView.TAG, i3 + " " + this.f126561ax);
    }

    public void setIPlayVideoViewLayoutCallBack(InterfaceC17260f interfaceC17260f) {
        this.f126496E = interfaceC17260f;
    }

    public void setIVRewardEnable(int i3, int i4, int i5) {
        this.f126555ar = i3;
        this.f126556as = i4;
        this.f126557at = i5;
    }

    public void setInstDialogState(boolean z2) {
        PlayerView playerView;
        this.f126526aL = z2;
        if (!C16299b.m111872a() || (playerView = this.mPlayerView) == null) {
            return;
        }
        playerView.setIsCovered(z2);
    }

    public void setIsIV(boolean z2) {
        this.f126550am = z2;
        C17365c c17365c = this.f126534aU;
        if (c17365c != null) {
            c17365c.m115476a(z2);
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void setMiniEndCardState(boolean z2) {
        this.f126543af = z2;
    }

    public void setNotchPadding(final int i3, final int i4, final int i5, final int i6) {
        RelativeLayout relativeLayout;
        try {
            C16489af.m112967b(MBridgeBaseView.TAG, "NOTCH VideoView " + String.format("%1s-%2s-%3s-%4s", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
            int i7 = layoutParams.leftMargin;
            int i8 = layoutParams.rightMargin;
            int i9 = layoutParams.topMargin;
            int i10 = layoutParams.bottomMargin;
            this.f126531aR = i5;
            if (Math.max(Math.max(i7, i8), Math.max(i9, i10)) <= Math.max(Math.max(i3, i4), Math.max(i5, i6)) && (relativeLayout = this.f126566u) != null) {
                relativeLayout.postDelayed(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (MBridgeVideoView.this.f126566u == null) {
                            return;
                        }
                        MBridgeVideoView.this.f126566u.setVisibility(0);
                        CampaignEx campaignEx = MBridgeVideoView.this.f126295b;
                        if (campaignEx == null || campaignEx.getAdSpaceT() == 2) {
                            return;
                        }
                        MBridgeVideoView.this.f126566u.setPadding(i3, i5, i4, i6);
                        MBridgeVideoView.this.f126566u.startAnimation(MBridgeVideoView.this.f126518aD);
                    }
                }, 200L);
            }
            if (this.f126564s.getVisibility() == 0) {
                m115451n();
            }
        } catch (Exception e3) {
            C16489af.m112967b(MBridgeBaseView.TAG, e3.getMessage());
        }
    }

    public void setPlayURL(String str) {
        this.f126508Q = str;
    }

    public void setPlayerViewAttachListener(InterfaceC17363a interfaceC17363a) {
        this.f126493B = interfaceC17363a;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void setScaleFitXY(int i3) {
        this.f126549al = i3;
    }

    public void setShowingAlertViewCover(boolean z2) {
        MBAcquireRewardPopView mBAcquireRewardPopView;
        if (z2 && (mBAcquireRewardPopView = this.f126525aK) != null && this.f126507P && this.f126506O) {
            mBAcquireRewardPopView.onPause();
        }
        this.mPlayerView.setIsCovered(z2);
    }

    public void setShowingTransparent(boolean z2) {
        this.f126548ak = z2;
    }

    public void setSoundState(int i3) {
        this.f126551an = i3;
    }

    public void setUnitId(String str) {
        this.f126514W = str;
        C17365c c17365c = this.f126534aU;
        if (c17365c != null) {
            c17365c.m115475a(str);
        }
    }

    public void setVideoEvents(MediaEvents mediaEvents) {
        this.f126553ap = mediaEvents;
        C17365c c17365c = this.f126534aU;
        if (c17365c != null) {
            c17365c.f126611f = mediaEvents;
        }
        PlayerView playerView = this.mPlayerView;
        if (playerView != null) {
            playerView.setVideoEvents(mediaEvents);
        }
    }

    public void setVideoLayout(CampaignEx campaignEx) {
        if (campaignEx != null) {
            this.f126295b = campaignEx;
            this.f126301h = campaignEx.isDynamicView();
        }
        if (this.f126301h) {
            final C17252c c17252cM115272a = new C17276c().m115272a(this, campaignEx);
            C17249b.m115109a().m115110a(c17252cM115272a, new InterfaceC17262h() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.12
                @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h
                public final void viewInflaterFail(EnumC17253a enumC17253a) {
                    C16489af.m112967b(MBridgeBaseView.TAG, "errorMsg：" + enumC17253a.m115168b());
                }

                @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h
                public final void viewInflaterSuccess(C17247a c17247a) {
                    if (c17247a != null) {
                        if (this != null && c17247a.m115103a() != null) {
                            c17247a.m115103a().setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                            this.addView(c17247a.m115103a());
                        }
                        if (c17247a.m115107b() != null) {
                            Iterator<View> it = c17247a.m115107b().iterator();
                            while (it.hasNext()) {
                                it.next().setOnClickListener(new AbstractViewOnClickListenerC17534a() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.12.1
                                    @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC17534a
                                    protected final void onNoDoubleClick(View view) {
                                        if (view instanceof TextView) {
                                            MBridgeVideoView.this.f126295b.setTriggerClickSource(1);
                                        } else {
                                            MBridgeVideoView.this.f126295b.setTriggerClickSource(2);
                                        }
                                        if (MBridgeVideoView.this.f126295b.getRewardTemplateMode() == null || MBridgeVideoView.this.f126295b.getRewardTemplateMode().m112256f() != 902) {
                                            MBridgeVideoView.m115410a(MBridgeVideoView.this, "video_play_click");
                                        } else {
                                            MBridgeVideoView.m115418b(MBridgeVideoView.this);
                                        }
                                    }
                                });
                            }
                        }
                        MBridgeVideoView.this.f126517aC = c17247a.m115108c();
                        MBridgeVideoView.this.m115417b();
                        boolean unused = MBridgeVideoView.f126491r = false;
                        MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                        CampaignEx campaignEx2 = mBridgeVideoView.f126295b;
                        if (campaignEx2 != null) {
                            campaignEx2.setTemplateRenderSucc(mBridgeVideoView.f126517aC);
                        }
                        MBridgeVideoView.this.f126502K = c17252cM115272a.m115126j();
                        MBridgeVideoView.this.f126503L = c17252cM115272a.m115129m();
                    }
                }
            });
            return;
        }
        int iFindLayout = findLayout("mbridge_reward_videoview_item");
        if (iFindLayout > 0) {
            this.f126296c.inflate(iFindLayout, this);
            m115417b();
        }
        f126491r = false;
        CampaignEx campaignEx2 = this.f126295b;
        if (campaignEx2 == null || campaignEx2.getAdSpaceT() != 2 || this.tvFlag == null) {
            return;
        }
        String language = Locale.getDefault().getLanguage();
        if (TextUtils.isEmpty(language) || !language.equals("zh")) {
            this.tvFlag.setText("AD");
        } else {
            this.tvFlag.setText("广告");
        }
    }

    public void setVideoSkipTime(int i3) {
        this.f126509R = i3;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void setVisible(int i3) {
        setVisibility(i3);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void showAlertView() {
        CampaignEx campaignEx;
        if (this.f126543af) {
            return;
        }
        if (this.f126513V == null) {
            this.f126513V = new InterfaceC17541a() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.19
                @Override // com.mbridge.msdk.widget.dialog.InterfaceC17541a
                /* JADX INFO: renamed from: a */
                public final void mo112080a() {
                    MBridgeVideoView.this.f126506O = false;
                    MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                    mBridgeVideoView.setShowingAlertViewCover(mBridgeVideoView.f126506O);
                    if (MBridgeVideoView.this.f126550am && (MBridgeVideoView.this.f126555ar == C16393a.f123061I || MBridgeVideoView.this.f126555ar == C16393a.f123060H)) {
                        MBridgeVideoView.this.f126559av = true;
                        InterfaceC17366a interfaceC17366a = MBridgeVideoView.this.notifyListener;
                        if (interfaceC17366a != null) {
                            interfaceC17366a.mo115024a(MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, "");
                        }
                        MBridgeVideoView.this.f126515aA = true;
                        MBridgeVideoView.this.gonePlayingCloseView();
                    }
                    MBridgeVideoView.this.m115433h();
                    MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                    C16466i.m112820a(mBridgeVideoView2.f126294a, mBridgeVideoView2.f126295b, mBridgeVideoView2.f126554aq, MBridgeVideoView.this.f126514W, 1, 0, 1);
                }

                @Override // com.mbridge.msdk.widget.dialog.InterfaceC17541a
                /* JADX INFO: renamed from: b */
                public final void mo112081b() {
                    MBridgeVideoView.this.f126506O = false;
                    MBridgeVideoView.this.f126560aw = true;
                    MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                    mBridgeVideoView.setShowingAlertViewCover(mBridgeVideoView.f126506O);
                    MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                    C16466i.m112820a(mBridgeVideoView2.f126294a, mBridgeVideoView2.f126295b, mBridgeVideoView2.f126554aq, MBridgeVideoView.this.f126514W, 1, 1, 1);
                    if (MBridgeVideoView.this.f126550am && MBridgeVideoView.this.f126555ar == C16393a.f123060H) {
                        MBridgeVideoView mBridgeVideoView3 = MBridgeVideoView.this;
                        if (mBridgeVideoView3.notifyListener != null) {
                            mBridgeVideoView3.f126532aS = true;
                            MBridgeVideoView mBridgeVideoView4 = MBridgeVideoView.this;
                            mBridgeVideoView4.notifyListener.mo115024a(2, mBridgeVideoView4.m115416b(mBridgeVideoView4.f126562ay));
                            return;
                        }
                        return;
                    }
                    if (MBridgeVideoView.this.f126550am && MBridgeVideoView.this.f126555ar == C16393a.f123061I) {
                        MBridgeVideoView.this.m115433h();
                        return;
                    }
                    MBridgeVideoView mBridgeVideoView5 = MBridgeVideoView.this;
                    if (mBridgeVideoView5.notifyListener != null) {
                        mBridgeVideoView5.f126532aS = true;
                        MBridgeVideoView.this.notifyListener.mo115024a(2, "");
                    }
                }

                @Override // com.mbridge.msdk.widget.dialog.InterfaceC17541a
                /* JADX INFO: renamed from: c */
                public final void mo112082c() {
                }
            };
        }
        if (this.f126512U == null) {
            MBAlertDialog mBAlertDialog = new MBAlertDialog(getContext(), this.f126513V);
            this.f126512U = mBAlertDialog;
            AdSession adSession = this.f126552ao;
            if (adSession != null) {
                adSession.addFriendlyObstruction(mBAlertDialog.getWindow().getDecorView(), FriendlyObstructionPurpose.NOT_VISIBLE, null);
            }
        }
        if (this.f126550am) {
            this.f126512U.makeIVAlertView(this.f126555ar, this.f126514W);
        } else {
            this.f126512U.makeRVAlertView(this.f126514W);
        }
        PlayerView playerView = this.mPlayerView;
        if (playerView != null) {
            if (playerView.isComplete() && ((campaignEx = this.f126295b) == null || campaignEx.getRewardTemplateMode() == null || this.f126295b.getRewardTemplateMode().m112256f() != 5002010)) {
                return;
            }
            this.f126512U.show();
            this.f126558au = true;
            this.f126506O = true;
            setShowingAlertViewCover(true);
            C17518b.m115780a().m115786a(C16315c.m112030m().m111997k(), this.f126514W, false);
            String str = C17519c.f127097a;
            this.f126554aq = str;
            C16466i.m112819a(this.f126294a, this.f126295b, str, this.f126514W, 1, 1);
        }
    }

    public void showBaitClickView() {
        int i3;
        MBridgeBaitClickView mBridgeBaitClickView;
        CampaignEx campaignEx = this.f126295b;
        if (campaignEx == null || !campaignEx.isDynamicView() || this.f126295b.getRewardTemplateMode() == null) {
            return;
        }
        String strM112255e = this.f126295b.getRewardTemplateMode().m112255e();
        if (TextUtils.isEmpty(strM112255e)) {
            return;
        }
        try {
            String strM113098a = C16500aq.m113098a(strM112255e, "bait_click");
            if (TextUtils.isEmpty(strM113098a) || (i3 = Integer.parseInt(strM113098a)) == 0 || (mBridgeBaitClickView = this.f126519aE) == null) {
                return;
            }
            mBridgeBaitClickView.setVisibility(0);
            this.f126519aE.init(i3);
            this.f126519aE.startAnimation();
            this.f126519aE.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.10
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                    if (mBridgeVideoView.notifyListener != null) {
                        mBridgeVideoView.f126295b.setTriggerClickSource(2);
                        MBridgeVideoView.m115410a(MBridgeVideoView.this, "bait_click_clicked");
                    }
                }
            });
        } catch (Exception e3) {
            C16489af.m112967b(MBridgeBaseView.TAG, e3.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void showIVRewardAlertView(String str) {
        this.notifyListener.mo115024a(8, "");
    }

    public void showMoreOfferInPlayTemplate() {
        CampaignEx campaignEx = this.f126295b;
        if (campaignEx == null || this.f126504M == null || !campaignEx.isDynamicView() || this.f126295b.getRewardTemplateMode() == null) {
            return;
        }
        String strM112255e = this.f126295b.getRewardTemplateMode().m112255e();
        if (TextUtils.isEmpty(strM112255e)) {
            return;
        }
        try {
            String strM113098a = C16500aq.m113098a(strM112255e, "mof");
            if (TextUtils.isEmpty(strM113098a) || Integer.parseInt(strM113098a) != 1) {
                return;
            }
            C17286a.m115280a().m115285a(this.f126295b, this, new C17375i(this.f126492A), 1);
        } catch (Exception e3) {
            C16489af.m112967b(MBridgeBaseView.TAG, e3.getMessage());
        }
    }

    public void showRewardPopView() {
        AcquireRewardPopViewParameters acquireRewardPopViewParameters;
        MBAcquireRewardPopView mBAcquireRewardPopView = this.f126525aK;
        if (mBAcquireRewardPopView == null || (acquireRewardPopViewParameters = this.f126524aJ) == null) {
            return;
        }
        try {
            mBAcquireRewardPopView.init(acquireRewardPopViewParameters);
            this.f126525aK.setVisibility(0);
            setCover(true);
            m115431g();
            this.f126507P = true;
            CampaignEx campaignEx = this.f126295b;
            if (campaignEx != null) {
                campaignEx.isRewardPopViewShowed = true;
            }
        } catch (Exception e3) {
            C16489af.m112967b(MBridgeBaseView.TAG, e3.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void showVideoLocation(int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        float f3;
        C16489af.m112969c(MBridgeBaseView.TAG, "showVideoLocation marginTop:" + i3 + " marginLeft:" + i4 + " width:" + i5 + "  height:" + i6 + " radius:" + i7 + " borderTop:" + i8 + " borderLeft:" + i9 + " borderWidth:" + i10 + " borderHeight:" + i11);
        if (this.f126298e) {
            this.f126566u.setPadding(0, 0, 0, 0);
            setVisibility(0);
            if (this.f126566u.getVisibility() != 0) {
                this.f126566u.setVisibility(0);
            }
            if (this.f126564s.getVisibility() == 0) {
                m115451n();
            }
            int iM113066f = C16494ak.m113066f(this.f126294a);
            int iM113064e = C16494ak.m113064e(this.f126294a);
            if (i5 <= 0 || i6 <= 0 || iM113066f < i5 || iM113064e < i6 || this.f126540ac) {
                m115442k();
                return;
            }
            f126487n = i8;
            f126488o = i9;
            f126489p = i10 + 4;
            f126490q = i11 + 4;
            float f4 = i5 / i6;
            try {
                f3 = (float) (this.f126538aa / this.f126539ab);
            } catch (Throwable th) {
                C16489af.m112968b(MBridgeBaseView.TAG, th.getMessage(), th);
                f3 = 0.0f;
            }
            if (i7 > 0) {
                f126486m = i7;
                if (i7 > 0) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setCornerRadius(C16494ak.m113019a(getContext(), i7));
                    gradientDrawable.setColor(-1);
                    gradientDrawable.setStroke(1, 0);
                    setBackground(gradientDrawable);
                    this.mPlayerView.setBackground(gradientDrawable);
                    setClipToOutline(true);
                    this.mPlayerView.setClipToOutline(true);
                }
            }
            if (Math.abs(f4 - f3) > 0.1f && this.f126549al != 1) {
                m115442k();
                videoOperate(1);
                return;
            }
            m115442k();
            if (!this.f126548ak) {
                setLayoutParam(i4, i3, i5, i6);
                return;
            }
            setLayoutCenter(i5, i6);
            if (f126491r) {
                this.notifyListener.mo115024a(IronSourceConstants.FIRST_INSTANCE_RESULT, "");
            } else {
                this.notifyListener.mo115024a(116, "");
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void soundOperate(int i3, int i4) {
        soundOperate(i3, i4, "2");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void soundOperate(int i3, int i4, String str) {
        InterfaceC17366a interfaceC17366a;
        SoundImageView soundImageView;
        if (this.f126298e) {
            this.f126551an = i3;
            if (i3 == 1) {
                SoundImageView soundImageView2 = this.mSoundImageView;
                if (soundImageView2 != null) {
                    soundImageView2.setSoundStatus(false);
                }
                this.mPlayerView.closeSound();
                try {
                    MediaEvents mediaEvents = this.f126553ap;
                    if (mediaEvents != null) {
                        mediaEvents.volumeChange(0.0f);
                        C16489af.m112964a("omsdk", "play video view:  mute");
                    }
                } catch (Exception e3) {
                    C16489af.m112964a("OMSDK", e3.getMessage());
                }
            } else if (i3 == 2) {
                SoundImageView soundImageView3 = this.mSoundImageView;
                if (soundImageView3 != null) {
                    soundImageView3.setSoundStatus(true);
                }
                this.mPlayerView.openSound();
                try {
                    MediaEvents mediaEvents2 = this.f126553ap;
                    if (mediaEvents2 != null) {
                        mediaEvents2.volumeChange(1.0f);
                        C16489af.m112964a("omsdk", "play video view:  unmute");
                    }
                } catch (Exception e4) {
                    C16489af.m112964a("OMSDK", e4.getMessage());
                }
            }
            CampaignEx campaignEx = this.f126295b;
            if (campaignEx != null && campaignEx.isDynamicView()) {
                SoundImageView soundImageView4 = this.mSoundImageView;
                if (soundImageView4 != null) {
                    soundImageView4.setVisibility(0);
                }
            } else if (i4 == 1) {
                SoundImageView soundImageView5 = this.mSoundImageView;
                if (soundImageView5 != null) {
                    soundImageView5.setVisibility(8);
                }
            } else if (i4 == 2 && (soundImageView = this.mSoundImageView) != null) {
                soundImageView.setVisibility(0);
            }
        }
        if (str == null || !str.equals("2") || (interfaceC17366a = this.notifyListener) == null) {
            return;
        }
        interfaceC17366a.mo115024a(7, Integer.valueOf(i3));
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void videoOperate(int i3) {
        C16489af.m112964a(MBridgeBaseView.TAG, "VideoView videoOperate:" + i3);
        if (this.f126298e) {
            if (i3 == 1) {
                if (getVisibility() == 0 && isfront()) {
                    C16489af.m112964a(MBridgeBaseView.TAG, "VideoView videoOperate:play");
                    RelativeLayout relativeLayout = this.f126529aO;
                    if ((relativeLayout != null && relativeLayout.getVisibility() != 0) || this.f126506O || C16320b.f122820c) {
                        return;
                    }
                    if (!C16299b.m111872a()) {
                        m115433h();
                        return;
                    } else {
                        if (this.f126543af || this.f126526aL) {
                            return;
                        }
                        m115433h();
                        return;
                    }
                }
                return;
            }
            if (i3 == 2) {
                if (getVisibility() == 0 && isfront()) {
                    C16489af.m112964a(MBridgeBaseView.TAG, "VideoView videoOperate:pause");
                    m115431g();
                    return;
                }
                return;
            }
            if (i3 == 3) {
                if (this.f126542ae) {
                    return;
                }
                this.mPlayerView.stop();
                CampaignEx campaignEx = this.f126295b;
                if (campaignEx == null || campaignEx.getRewardTemplateMode() == null || this.f126295b.getRewardTemplateMode().m112256f() != 5002010) {
                    this.mPlayerView.release();
                    this.f126542ae = true;
                    C16458e c16458e = new C16458e();
                    c16458e.m112758a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(System.currentTimeMillis() - f126485aQ));
                    C16457d.m112733a().m112742a("2000146", this.f126295b, c16458e);
                    return;
                }
                return;
            }
            if (i3 == 5) {
                if (C16299b.m111872a()) {
                    this.f126526aL = true;
                    if (this.f126542ae) {
                        return;
                    }
                    m115431g();
                    return;
                }
                return;
            }
            if (i3 == 4) {
                if (C16299b.m111872a()) {
                    this.f126526aL = false;
                    if (this.f126542ae || isMiniCardShowing()) {
                        return;
                    }
                    m115433h();
                    return;
                }
                return;
            }
            if (i3 != 6 || this.f126542ae) {
                return;
            }
            this.mPlayerView.release();
            this.f126542ae = true;
            C16458e c16458e2 = new C16458e();
            c16458e2.m112758a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(System.currentTimeMillis() - f126485aQ));
            C16457d.m112733a().m112742a("2000146", this.f126295b, c16458e2);
        }
    }
}
