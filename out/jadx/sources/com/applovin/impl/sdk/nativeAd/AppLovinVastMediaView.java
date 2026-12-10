package com.applovin.impl.sdk.nativeAd;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.exoplayer2.p036ui.C4102d;
import com.applovin.exoplayer2.p036ui.C4103e;
import com.applovin.impl.AbstractC4370fo;
import com.applovin.impl.AbstractC4593lq;
import com.applovin.impl.AbstractC4731mq;
import com.applovin.impl.AbstractC4815p;
import com.applovin.impl.AbstractC4895r;
import com.applovin.impl.AbstractC5140tp;
import com.applovin.impl.AbstractC5288xp;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.AbstractC5340z3;
import com.applovin.impl.AbstractC5363zq;
import com.applovin.impl.C4186aq;
import com.applovin.impl.C4215bi;
import com.applovin.impl.C4253ck;
import com.applovin.impl.C4409gq;
import com.applovin.impl.C4556kq;
import com.applovin.impl.C4759nh;
import com.applovin.impl.C4805oq;
import com.applovin.impl.C4833ph;
import com.applovin.impl.C4840po;
import com.applovin.impl.C4946sd;
import com.applovin.impl.C5097sj;
import com.applovin.impl.C5139to;
import com.applovin.impl.C5156u4;
import com.applovin.impl.C5165ud;
import com.applovin.impl.C5194v5;
import com.applovin.impl.EnumC4372fq;
import com.applovin.impl.InterfaceC4174ae;
import com.applovin.impl.InterfaceC4876qh;
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.u10;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C5388R;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"ViewConstructor"})
public class AppLovinVastMediaView extends AppLovinMediaView implements AppLovinCommunicatorSubscriber {
    private static final String COUNTDOWN_IDENTIFIER_PROGRESS_TRACKING = "PROGRESS_TRACKING";
    private static final long FADE_ANIMATION_DURATION_MILLIS = 250;
    private static final String TAG = "AppLovinVastMediaView";
    private final AtomicBoolean automaticPauseHandled;
    private final AtomicBoolean automaticResumeHandled;
    private final Handler countdownHandler;
    private final C5156u4 countdownManager;

    @Nullable
    private ImageView industryIconImageView;
    private final AtomicBoolean initialOnAttachedToWindowHandled;
    private boolean isVideoMuted;
    private boolean isVideoPausedByUser;
    private final boolean isVideoStream;
    private long lastVideoPositionFromPauseMillis;
    private final AbstractC4815p lifecycleCallbacksAdapter;
    private final AtomicBoolean mediaErrorHandled;
    private final C4253ck mediaPlayer;

    @Nullable
    private ImageView muteButtonImageView;

    @Nullable
    private ImageView playPauseButtonImageView;

    @Nullable
    private FrameLayout replayIconContainer;
    private int savedVideoPercentViewed;
    private long startTimeMillis;
    private final C4186aq vastAd;
    private long videoDurationMillis;
    private final AtomicBoolean videoEndListenerNotified;
    private final Set<C4556kq> videoProgressTrackers;
    private final C4103e videoView;
    private boolean videoWasCompleted;

    @Nullable
    private LinearLayout videoWidgetLinearLayout;
    private Activity viewActivity;

    /* JADX INFO: renamed from: com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView$a */
    /* JADX INFO: loaded from: classes5.dex */
    class C5036a extends AbstractC4815p {
        C5036a() {
        }

        @Override // com.applovin.impl.AbstractC4815p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (activity.equals(AppLovinVastMediaView.this.viewActivity)) {
                AppLovinVastMediaView.this.maybeHandlePause();
            }
        }

        @Override // com.applovin.impl.AbstractC4815p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            if (!activity.equals(AppLovinVastMediaView.this.viewActivity) || AppLovinVastMediaView.this.isVideoPausedByUser) {
                return;
            }
            AppLovinVastMediaView.this.maybeHandleResume();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView$b */
    class C5037b implements C5156u4.b {
        C5037b() {
        }

        @Override // com.applovin.impl.C5156u4.b
        /* JADX INFO: renamed from: a */
        public void mo51207a() {
            long seconds = TimeUnit.MILLISECONDS.toSeconds(AppLovinVastMediaView.this.videoDurationMillis - (AppLovinVastMediaView.this.mediaPlayer.getDuration() - AppLovinVastMediaView.this.mediaPlayer.getCurrentPosition()));
            int videoPercentViewed = AppLovinVastMediaView.this.getVideoPercentViewed();
            HashSet hashSet = new HashSet();
            for (C4556kq c4556kq : new HashSet(AppLovinVastMediaView.this.videoProgressTrackers)) {
                if (c4556kq.m49332a(seconds, videoPercentViewed)) {
                    hashSet.add(c4556kq);
                    AppLovinVastMediaView.this.videoProgressTrackers.remove(c4556kq);
                }
            }
            AppLovinVastMediaView.this.maybeFireTrackers(hashSet);
            if (videoPercentViewed >= 25 && videoPercentViewed < 50) {
                AppLovinVastMediaView.this.vastAd.getAdEventTracker().m51260x();
                return;
            }
            if (videoPercentViewed >= 50 && videoPercentViewed < 75) {
                AppLovinVastMediaView.this.vastAd.getAdEventTracker().m51261y();
            } else if (videoPercentViewed >= 75) {
                AppLovinVastMediaView.this.vastAd.getAdEventTracker().m51253C();
            }
        }

        @Override // com.applovin.impl.C5156u4.b
        /* JADX INFO: renamed from: b */
        public boolean mo51208b() {
            return !AppLovinVastMediaView.this.videoWasCompleted;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView$c */
    /* JADX INFO: loaded from: classes11.dex */
    private class ViewOnClickListenerC5038c implements View.OnClickListener {
        private ViewOnClickListenerC5038c() {
        }

        /* synthetic */ ViewOnClickListenerC5038c(AppLovinVastMediaView appLovinVastMediaView, C5036a c5036a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Uri uriM48349c;
            C4409gq c4409gqM46268r1 = AppLovinVastMediaView.this.vastAd.m46268r1();
            if (c4409gqM46268r1 == null || (uriM48349c = c4409gqM46268r1.m48349c()) == null) {
                return;
            }
            C5030n c5030n = AppLovinVastMediaView.this.logger;
            if (C5030n.m52216a()) {
                AppLovinVastMediaView.this.logger.m52227a(AppLovinVastMediaView.TAG, "Industry icon clicked, opening URL: " + uriM48349c);
            }
            AppLovinVastMediaView.this.maybeFireTrackers(C4186aq.d.INDUSTRY_ICON_CLICK);
            AbstractC5140tp.m52723a(uriM48349c, view.getContext(), AppLovinVastMediaView.this.sdk);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView$d */
    /* JADX INFO: loaded from: classes12.dex */
    private class C5039d implements AppLovinTouchToClickListener.OnClickListener {

        /* JADX INFO: renamed from: a */
        private final AppLovinNativeAdImpl f58435a;

        public C5039d(AppLovinNativeAdImpl appLovinNativeAdImpl) {
            this.f58435a = appLovinNativeAdImpl;
        }

        @Override // com.applovin.impl.adview.AppLovinTouchToClickListener.OnClickListener
        public void onClick(View view, MotionEvent motionEvent) {
            Uri uriMo46263l0;
            AppLovinVastMediaView.this.maybeFireTrackers(C4186aq.d.VIDEO_CLICK);
            AppLovinVastMediaView.this.vastAd.getAdEventTracker().m51258v();
            if (AppLovinVastMediaView.this.vastAd.mo46253J0() && (uriMo46263l0 = AppLovinVastMediaView.this.vastAd.mo46263l0()) != null) {
                C5030n c5030n = AppLovinVastMediaView.this.logger;
                if (C5030n.m52216a()) {
                    AppLovinVastMediaView.this.logger.m52227a(AppLovinVastMediaView.TAG, "Clicking through video");
                }
                AppLovinVastMediaView.this.sdk.m52067j().maybeSubmitPersistentPostbacks(AppLovinVastMediaView.this.vastAd.m51736a(motionEvent, false));
                this.f58435a.handleNativeAdClick(uriMo46263l0, null, motionEvent, (!((Boolean) AppLovinVastMediaView.this.sdk.m52027a(C5097sj.f58728B)).booleanValue() || AppLovinVastMediaView.this.viewActivity == null) ? AppLovinVastMediaView.this.getContext() : AppLovinVastMediaView.this.viewActivity);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView$e */
    /* JADX INFO: loaded from: classes5.dex */
    class C5040e implements InterfaceC4876qh.c, C4102d.e {
        private C5040e() {
        }

        /* synthetic */ C5040e(AppLovinVastMediaView appLovinVastMediaView, C5036a c5036a) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void m52245c() {
            AppLovinVastMediaView.this.mediaPlayer.mo47055a(0L);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45524a(int i3) {
            u10.m52792a(this, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45527a(AbstractC4370fo abstractC4370fo, int i3) {
            u10.m52793b(this, abstractC4370fo, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public void mo45528a(C4759nh c4759nh) {
            AppLovinVastMediaView.this.handleMediaError("Video view error (" + AbstractC5325yp.m54207a(c4759nh) + ")");
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45529a(C4833ph c4833ph) {
            u10.m52795d(this, c4833ph);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45530a(C4840po c4840po, C5139to c5139to) {
            u10.m52796e(this, c4840po, c5139to);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45532a(InterfaceC4876qh.b bVar) {
            u10.m52797f(this, bVar);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45533a(InterfaceC4876qh.f fVar, InterfaceC4876qh.f fVar2, int i3) {
            u10.m52798g(this, fVar, fVar2, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45534a(InterfaceC4876qh interfaceC4876qh, InterfaceC4876qh.d dVar) {
            u10.m52799h(this, interfaceC4876qh, dVar);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45535a(C4946sd c4946sd, int i3) {
            u10.m52800i(this, c4946sd, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45536a(C5165ud c5165ud) {
            u10.m52801j(this, c5165ud);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45540a(boolean z2, int i3) {
            u10.m52802k(this, z2, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo45541b() {
            u10.m52803l(this);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: b */
        public void mo45542b(int i3) {
            C5030n c5030n = AppLovinVastMediaView.this.logger;
            if (C5030n.m52216a()) {
                AppLovinVastMediaView.this.logger.m52227a(AppLovinVastMediaView.TAG, "Player state changed to state " + i3 + " and will play when ready: " + AppLovinVastMediaView.this.mediaPlayer.mo46504l());
            }
            if (i3 != 3) {
                if (i3 == 4) {
                    C5030n c5030n2 = AppLovinVastMediaView.this.logger;
                    if (C5030n.m52216a()) {
                        AppLovinVastMediaView.this.logger.m52227a(AppLovinVastMediaView.TAG, "Video completed");
                    }
                    AppLovinVastMediaView.this.videoWasCompleted = true;
                    AppLovinVastMediaView.this.finishVideo();
                    if (AppLovinVastMediaView.this.replayIconContainer != null) {
                        AbstractC5363zq.m54537a(AppLovinVastMediaView.this.replayIconContainer, AppLovinVastMediaView.FADE_ANIMATION_DURATION_MILLIS, new Runnable() { // from class: com.applovin.impl.sdk.nativeAd.h
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f58468b.m52245c();
                            }
                        });
                        return;
                    } else {
                        AppLovinVastMediaView.this.showMediaImageView();
                        return;
                    }
                }
                return;
            }
            AppLovinVastMediaView.this.mediaPlayer.m46900a(!AppLovinVastMediaView.this.isVideoMuted ? 1 : 0);
            AppLovinVastMediaView appLovinVastMediaView = AppLovinVastMediaView.this;
            appLovinVastMediaView.videoDurationMillis = appLovinVastMediaView.mediaPlayer.getDuration();
            AppLovinVastMediaView.this.vastAd.getAdEventTracker().m51254b(TimeUnit.MILLISECONDS.toSeconds(AppLovinVastMediaView.this.videoDurationMillis), AbstractC5325yp.m54273e(AppLovinVastMediaView.this.sdk));
            C5030n c5030n3 = AppLovinVastMediaView.this.logger;
            if (C5030n.m52216a()) {
                AppLovinVastMediaView.this.logger.m52227a(AppLovinVastMediaView.TAG, "MediaPlayer prepared: " + AppLovinVastMediaView.this.mediaPlayer);
            }
            AppLovinVastMediaView.this.countdownManager.m52826b();
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo45544b(C4759nh c4759nh) {
            u10.m52804m(this, c4759nh);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo45545b(boolean z2) {
            u10.m52805n(this, z2);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo45546b(boolean z2, int i3) {
            u10.m52806o(this, z2, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo45548c(int i3) {
            u10.m52807p(this, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo45549c(boolean z2) {
            u10.m52808q(this, z2);
        }

        @Override // com.applovin.exoplayer2.p036ui.C4102d.e
        /* JADX INFO: renamed from: d */
        public void mo45635d(int i3) {
            if (i3 == 0) {
                AppLovinVastMediaView.this.videoView.m45674c();
            }
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void mo45551d(boolean z2) {
            u10.m52809r(this, z2);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo45552e(int i3) {
            u10.m52810s(this, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo45553e(boolean z2) {
            u10.m52811t(this, z2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView$f */
    /* JADX INFO: loaded from: classes11.dex */
    class ViewOnClickListenerC5041f implements View.OnClickListener {
        private ViewOnClickListenerC5041f() {
        }

        /* synthetic */ ViewOnClickListenerC5041f(AppLovinVastMediaView appLovinVastMediaView, C5036a c5036a) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m52246a() {
            AppLovinVastMediaView.this.videoWasCompleted = false;
            AppLovinVastMediaView.this.automaticResumeHandled.set(false);
            AppLovinVastMediaView.this.sdk.m52054e().m50753a(AppLovinVastMediaView.this.lifecycleCallbacksAdapter);
            AppLovinVastMediaView.this.maybeHandleResume();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view == AppLovinVastMediaView.this.playPauseButtonImageView) {
                if (AppLovinVastMediaView.this.mediaPlayer.isPlaying()) {
                    AppLovinVastMediaView.this.isVideoPausedByUser = true;
                    AppLovinVastMediaView.this.maybeHandlePause();
                    return;
                } else {
                    AppLovinVastMediaView.this.isVideoPausedByUser = false;
                    AppLovinVastMediaView.this.maybeHandleResume();
                    return;
                }
            }
            if (view != AppLovinVastMediaView.this.muteButtonImageView) {
                if (view == AppLovinVastMediaView.this.replayIconContainer) {
                    AbstractC5363zq.m54543b(AppLovinVastMediaView.this.replayIconContainer, AppLovinVastMediaView.FADE_ANIMATION_DURATION_MILLIS, new Runnable() { // from class: com.applovin.impl.sdk.nativeAd.i
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f58469b.m52246a();
                        }
                    });
                }
            } else {
                boolean z2 = AppLovinVastMediaView.this.isVideoMuted;
                boolean z3 = !z2;
                AppLovinVastMediaView.this.isVideoMuted = z3;
                AppLovinVastMediaView.this.mediaPlayer.m46900a(z2 ? 1.0f : 0.0f);
                AppLovinVastMediaView.this.populateMuteImage(z3);
            }
        }
    }

    public AppLovinVastMediaView(AppLovinNativeAdImpl appLovinNativeAdImpl, C5018j c5018j, Context context) {
        int iDpToPx;
        super(appLovinNativeAdImpl, c5018j, context);
        Handler handler = new Handler(Looper.getMainLooper());
        this.countdownHandler = handler;
        this.countdownManager = new C5156u4(handler, this.sdk);
        this.videoEndListenerNotified = new AtomicBoolean();
        this.mediaErrorHandled = new AtomicBoolean();
        this.initialOnAttachedToWindowHandled = new AtomicBoolean();
        this.automaticPauseHandled = new AtomicBoolean();
        this.automaticResumeHandled = new AtomicBoolean();
        this.isVideoMuted = true;
        this.lastVideoPositionFromPauseMillis = -1L;
        HashSet hashSet = new HashSet();
        this.videoProgressTrackers = hashSet;
        this.lifecycleCallbacksAdapter = new C5036a();
        C4186aq vastAd = appLovinNativeAdImpl.getVastAd();
        this.vastAd = vastAd;
        boolean zMo46254K0 = vastAd.mo46254K0();
        this.isVideoStream = zMo46254K0;
        if (zMo46254K0) {
            AppLovinCommunicator.getInstance(context).subscribe(this, "video_caching_failed");
        }
        C5036a c5036a = null;
        if (vastAd.m46274x1()) {
            this.industryIconImageView = C4409gq.m48345a(vastAd.m46268r1().m48351e(), context, c5018j);
            int iDpToPx2 = AppLovinSdkUtils.dpToPx(context, ((Integer) c5018j.m52027a(C5097sj.f58812M4)).intValue());
            this.industryIconImageView.setLayoutParams(new FrameLayout.LayoutParams(iDpToPx2, iDpToPx2, ((Integer) c5018j.m52027a(C5097sj.f58826O4)).intValue()));
            this.industryIconImageView.setOnClickListener(new ViewOnClickListenerC5038c(this, c5036a));
            addView(this.industryIconImageView);
        }
        if (((Boolean) c5018j.m52027a(C5097sj.f58861T4)).booleanValue()) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.videoWidgetLinearLayout = linearLayout;
            linearLayout.setOrientation(0);
            this.videoWidgetLinearLayout.setBackgroundResource(C5388R.drawable.applovin_rounded_black_background);
            this.videoWidgetLinearLayout.setAlpha(((Float) c5018j.m52027a(C5097sj.f58854S4)).floatValue());
            ImageView imageView = new ImageView(context);
            this.playPauseButtonImageView = imageView;
            imageView.setClickable(true);
            ViewOnClickListenerC5041f viewOnClickListenerC5041f = new ViewOnClickListenerC5041f(this, c5036a);
            this.playPauseButtonImageView.setOnClickListener(viewOnClickListenerC5041f);
            int iDpToPx3 = AppLovinSdkUtils.dpToPx(context, ((Integer) c5018j.m52027a(C5097sj.f58840Q4)).intValue());
            this.playPauseButtonImageView.setLayoutParams(new FrameLayout.LayoutParams(iDpToPx3, iDpToPx3));
            populatePlayPauseImage(false);
            this.videoWidgetLinearLayout.addView(this.playPauseButtonImageView);
            this.muteButtonImageView = new ImageView(context);
            if (populateMuteImage(this.isVideoMuted)) {
                iDpToPx = AppLovinSdkUtils.dpToPx(context, ((Integer) c5018j.m52027a(C5097sj.f58833P4)).intValue());
                this.muteButtonImageView.setClickable(true);
                this.muteButtonImageView.setOnClickListener(viewOnClickListenerC5041f);
                this.muteButtonImageView.setLayoutParams(new FrameLayout.LayoutParams(iDpToPx, iDpToPx));
                this.videoWidgetLinearLayout.addView(this.muteButtonImageView);
            } else {
                iDpToPx = 0;
            }
            int iDpToPx4 = AppLovinSdkUtils.dpToPx(context, ((Integer) c5018j.m52027a(C5097sj.f58847R4)).intValue());
            this.videoWidgetLinearLayout.setPadding(iDpToPx4, iDpToPx4, iDpToPx4, iDpToPx4);
            int i3 = iDpToPx4 * 2;
            this.videoWidgetLinearLayout.setLayoutParams(new FrameLayout.LayoutParams(iDpToPx3 + iDpToPx + i3, Math.max(iDpToPx3, iDpToPx) + i3, 8388691));
            addView(this.videoWidgetLinearLayout);
        }
        if (((Boolean) c5018j.m52027a(C5097sj.f58868U4)).booleanValue()) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            this.replayIconContainer = frameLayout;
            frameLayout.setBackgroundColor(-16777216);
            this.replayIconContainer.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.replayIconContainer.setVisibility(4);
            this.replayIconContainer.setOnClickListener(new ViewOnClickListenerC5041f(this, c5036a));
            ImageView imageView2 = new ImageView(getContext());
            int iDpToPx5 = AppLovinSdkUtils.dpToPx(context, ((Integer) c5018j.m52027a(C5097sj.f58875V4)).intValue());
            imageView2.setLayoutParams(new FrameLayout.LayoutParams(iDpToPx5, iDpToPx5, 17));
            imageView2.setImageResource(C5388R.drawable.applovin_ic_replay_icon);
            imageView2.setAdjustViewBounds(true);
            imageView2.setMaxHeight(this.replayIconContainer.getHeight());
            imageView2.setMaxWidth(this.replayIconContainer.getWidth());
            this.replayIconContainer.addView(imageView2);
            addView(this.replayIconContainer);
        }
        C4253ck c4253ckM46932a = new C4253ck.b(getContext()).m46932a();
        this.mediaPlayer = c4253ckM46932a;
        C5040e c5040e = new C5040e(this, c5036a);
        c4253ckM46932a.m46903a((InterfaceC4876qh.c) c5040e);
        c4253ckM46932a.mo46474a(0);
        C4103e c4103e = new C4103e(getContext());
        this.videoView = c4103e;
        c4103e.m45674c();
        c4103e.setControllerVisibilityListener(c5040e);
        c4103e.setPlayer(c4253ckM46932a);
        c4103e.setOnTouchListener(new AppLovinTouchToClickListener(c5018j, C5097sj.f58983k0, getContext(), new C5039d(appLovinNativeAdImpl)));
        addView(c4103e);
        bringChildToFront(this.industryIconImageView);
        bringChildToFront(this.videoWidgetLinearLayout);
        prepareMediaPlayer();
        appLovinNativeAdImpl.setVideoView(c4103e);
        hashSet.addAll(vastAd.m46258a(C4186aq.d.VIDEO, AbstractC4593lq.f56144a));
    }

    private void checkCachedAdResourcesImmediately(boolean z2) {
        if (AbstractC5325yp.m54215a(z2, this.vastAd, this.sdk, getContext()).isEmpty()) {
            return;
        }
        handleUnavailableCachedResources();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishVideo() {
        maybeFireTrackers(C4186aq.d.VIDEO, CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
        maybeHandlePause();
        this.sdk.m52054e().m50755b(this.lifecycleCallbacksAdapter);
        if (this.videoWasCompleted) {
            maybeFireRemainingCompletionTrackers();
            this.vastAd.getAdEventTracker().m51259w();
        }
        if (this.videoEndListenerNotified.compareAndSet(false, true)) {
            this.sdk.m52067j().trackVideoEnd(this.vastAd, TimeUnit.MILLISECONDS.toSeconds(SystemClock.elapsedRealtime() - this.startTimeMillis), getVideoPercentViewed(), this.isVideoStream);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getVideoPercentViewed() {
        long currentPosition = this.mediaPlayer.getCurrentPosition();
        if (this.videoWasCompleted) {
            return 100;
        }
        return currentPosition > 0 ? (int) ((currentPosition / this.videoDurationMillis) * 100.0f) : this.savedVideoPercentViewed;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleMediaError(String str) {
        if (C5030n.m52216a()) {
            this.logger.m52230b(TAG, str);
        }
        if (!StringUtils.containsAtLeastOneSubstring(str, this.sdk.m52049c(C5097sj.f58889X4))) {
            maybeFireTrackers(C4186aq.d.ERROR, EnumC4372fq.MEDIA_FILE_ERROR);
            this.vastAd.getAdEventTracker().m49562b(str);
        } else if (C5030n.m52216a()) {
            this.logger.m52227a(TAG, "Not firing trackers for media error: " + str);
        }
        if (!StringUtils.containsAtLeastOneSubstring(str, this.sdk.m52049c(C5097sj.f58775H2))) {
            if (this.mediaErrorHandled.compareAndSet(false, true)) {
                this.sdk.m51997D().m49516a("handleVastVideoError", str, this.vastAd);
                finishVideo();
                showMediaImageView();
                return;
            }
            return;
        }
        if (C5030n.m52216a()) {
            this.logger.m52227a(TAG, "Ignoring media error: " + str);
        }
    }

    private void handleUnavailableCachedResources() {
        if (C5030n.m52216a()) {
            this.logger.m52230b(TAG, "Video failed due to unavailable resources");
        }
        finishVideo();
        showMediaImageView();
    }

    private void maybeFireRemainingCompletionTrackers() {
        if (getVideoPercentViewed() < this.vastAd.m51780o0() || this.videoProgressTrackers.isEmpty()) {
            return;
        }
        if (C5030n.m52216a()) {
            this.logger.m52234k(TAG, "Firing " + this.videoProgressTrackers.size() + " un-fired video progress trackers when video was completed.");
        }
        maybeFireTrackers(this.videoProgressTrackers);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeFireTrackers(C4186aq.d dVar) {
        maybeFireTrackers(dVar, EnumC4372fq.UNSPECIFIED);
    }

    private void maybeFireTrackers(C4186aq.d dVar, EnumC4372fq enumC4372fq) {
        maybeFireTrackers(dVar, "", enumC4372fq);
    }

    private void maybeFireTrackers(C4186aq.d dVar, String str) {
        maybeFireTrackers(dVar, str, EnumC4372fq.UNSPECIFIED);
    }

    private void maybeFireTrackers(C4186aq.d dVar, String str, EnumC4372fq enumC4372fq) {
        maybeFireTrackers((Set<C4556kq>) this.vastAd.m46257a(dVar, str), enumC4372fq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeFireTrackers(Set<C4556kq> set) {
        maybeFireTrackers(set, EnumC4372fq.UNSPECIFIED);
    }

    private void maybeFireTrackers(Set<C4556kq> set, EnumC4372fq enumC4372fq) {
        if (set == null || set.isEmpty()) {
            return;
        }
        long seconds = TimeUnit.MILLISECONDS.toSeconds(this.mediaPlayer.getCurrentPosition());
        C4805oq c4805oqM46273w1 = this.vastAd.m46273w1();
        Uri uriM50614d = c4805oqM46273w1 != null ? c4805oqM46273w1.m50614d() : null;
        if (C5030n.m52216a()) {
            this.logger.m52227a(TAG, "Firing " + set.size() + " tracker(s): " + set);
        }
        AbstractC4731mq.m50174a(set, seconds, uriM50614d, enumC4372fq, this.sdk);
    }

    private void maybeHandleOnAttachedToWindow() {
        if (this.initialOnAttachedToWindowHandled.compareAndSet(false, true)) {
            if (this.industryIconImageView != null && this.vastAd.m46274x1()) {
                maybeFireTrackers(C4186aq.d.INDUSTRY_ICON_IMPRESSION);
                this.industryIconImageView.setVisibility(0);
            }
            this.startTimeMillis = SystemClock.elapsedRealtime();
            maybeFireTrackers(C4186aq.d.IMPRESSION);
            maybeFireTrackers(C4186aq.d.VIDEO, "creativeView");
            this.vastAd.getAdEventTracker().m49567g();
            this.vastAd.setHasShown(true);
            this.sdk.m52067j().trackImpression(this.vastAd);
            this.viewActivity = AbstractC4895r.m50932a(AbstractC5363zq.m54542b(this));
            this.sdk.m52054e().m50753a(this.lifecycleCallbacksAdapter);
            this.mediaPlayer.mo46485a(true);
            this.countdownManager.m52825a(COUNTDOWN_IDENTIFIER_PROGRESS_TRACKING, TimeUnit.SECONDS.toMillis(1L), new C5037b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeHandlePause() {
        if (this.automaticPauseHandled.compareAndSet(false, true)) {
            maybeFireTrackers(C4186aq.d.VIDEO, CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
            this.vastAd.getAdEventTracker().m51262z();
            pauseVideo();
            populatePlayPauseImage(true);
            this.automaticResumeHandled.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeHandleResume() {
        if (this.automaticResumeHandled.compareAndSet(false, true)) {
            maybeFireTrackers(C4186aq.d.VIDEO, CampaignEx.JSON_NATIVE_VIDEO_RESUME);
            this.vastAd.getAdEventTracker().m51251A();
            if (this.lastVideoPositionFromPauseMillis >= 0) {
                if (C5030n.m52216a()) {
                    this.logger.m52227a(TAG, "Resuming video at position " + this.lastVideoPositionFromPauseMillis);
                }
                this.mediaPlayer.mo46485a(true);
                this.countdownManager.m52826b();
                this.lastVideoPositionFromPauseMillis = -1L;
            } else if (C5030n.m52216a()) {
                this.logger.m52227a(TAG, "Invalid last video position, isVideoPlaying=" + this.mediaPlayer.isPlaying());
            }
            populatePlayPauseImage(false);
            this.automaticPauseHandled.set(false);
        }
    }

    private void pauseVideo() {
        if (C5030n.m52216a()) {
            this.logger.m52227a(TAG, "Pausing video");
        }
        this.savedVideoPercentViewed = getVideoPercentViewed();
        this.lastVideoPositionFromPauseMillis = this.mediaPlayer.getCurrentPosition();
        this.mediaPlayer.mo46485a(false);
        this.countdownManager.m52827c();
        if (C5030n.m52216a()) {
            this.logger.m52227a(TAG, "Paused video at position " + this.lastVideoPositionFromPauseMillis + " ms");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean populateMuteImage(boolean z2) {
        if (this.muteButtonImageView == null) {
            return false;
        }
        if (AbstractC5340z3.m54352f()) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) getContext().getDrawable(z2 ? C5388R.drawable.applovin_ic_unmute_to_mute : C5388R.drawable.applovin_ic_mute_to_unmute);
            if (animatedVectorDrawable != null) {
                this.muteButtonImageView.setImageDrawable(animatedVectorDrawable);
                animatedVectorDrawable.start();
                return true;
            }
        }
        Uri uriM51709M = z2 ? this.vastAd.m51709M() : this.vastAd.m51762g0();
        if (uriM51709M == null) {
            return false;
        }
        ImageViewUtils.setImageUri(this.muteButtonImageView, uriM51709M, this.sdk);
        return true;
    }

    private void populatePlayPauseImage(boolean z2) {
        ImageView imageView = this.playPauseButtonImageView;
        if (imageView == null) {
            return;
        }
        imageView.setImageResource(z2 ? C5388R.drawable.applovin_ic_play_icon : C5388R.drawable.applovin_ic_pause_icon);
    }

    private void prepareMediaPlayer() {
        checkCachedAdResourcesImmediately(!this.isVideoStream);
        C4215bi c4215biM46592a = new C4215bi.b(new C5194v5(getContext(), AbstractC5288xp.m53933a(getContext(), "com.applovin.sdk"))).m46592a(C4946sd.m51500a(this.vastAd.mo46271u0()));
        this.mediaPlayer.m46900a(!this.isVideoMuted ? 1 : 0);
        this.mediaPlayer.m46902a((InterfaceC4174ae) c4215biM46592a);
        this.mediaPlayer.mo46488b();
        this.mediaPlayer.mo46485a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMediaImageView() {
        if (this.imageView.getDrawable() == null) {
            return;
        }
        this.imageView.setVisibility(0);
        this.videoView.setVisibility(8);
        LinearLayout linearLayout = this.videoWidgetLinearLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        ImageView imageView = this.industryIconImageView;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinMediaView
    public void destroy() {
        finishVideo();
        ImageView imageView = this.industryIconImageView;
        if (imageView != null) {
            imageView.setOnClickListener(null);
        }
        ImageView imageView2 = this.playPauseButtonImageView;
        if (imageView2 != null) {
            imageView2.setOnClickListener(null);
        }
        ImageView imageView3 = this.muteButtonImageView;
        if (imageView3 != null) {
            imageView3.setOnClickListener(null);
        }
        FrameLayout frameLayout = this.replayIconContainer;
        if (frameLayout != null) {
            frameLayout.setOnClickListener(null);
        }
        this.videoView.setOnTouchListener(null);
        this.viewActivity = null;
        this.mediaPlayer.m46899V();
        this.vastAd.getAdEventTracker().m49566f();
        this.countdownManager.m52824a();
        this.countdownHandler.removeCallbacksAndMessages(null);
        if (this.isVideoStream) {
            AppLovinCommunicator.getInstance(getContext()).unsubscribe(this, "video_caching_failed");
        }
        super.destroy();
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return TAG;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        maybeHandleOnAttachedToWindow();
        if (this.isVideoPausedByUser) {
            return;
        }
        maybeHandleResume();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        maybeHandlePause();
        super.onDetachedFromWindow();
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("video_caching_failed".equals(appLovinCommunicatorMessage.getTopic())) {
            Bundle messageData = appLovinCommunicatorMessage.getMessageData();
            if (messageData.getLong("ad_id") == this.vastAd.getAdIdNumber() && this.isVideoStream) {
                int i3 = messageData.getInt("load_response_code");
                String string = messageData.getString("load_exception_message");
                if ((string == null && i3 >= 200 && i3 < 300) || this.videoWasCompleted || this.mediaPlayer.isPlaying()) {
                    return;
                }
                handleMediaError("Video cache error during stream. ResponseCode=" + i3 + ", exception=" + string);
            }
        }
    }
}
