package com.applovin.impl;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.applovin.impl.adview.C4149g;
import com.applovin.impl.adview.C4157k;
import com.applovin.impl.adview.C4159l;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.applovin.impl.r9 */
/* JADX INFO: loaded from: classes9.dex */
public class C4905r9 extends C5124t9 {

    /* JADX INFO: renamed from: k0 */
    private final C4186aq f57771k0;

    /* JADX INFO: renamed from: l0 */
    private final Set f57772l0;

    /* JADX INFO: renamed from: com.applovin.impl.r9$a */
    /* JADX INFO: loaded from: classes13.dex */
    class a implements C5156u4.b {
        a() {
        }

        @Override // com.applovin.impl.C5156u4.b
        /* JADX INFO: renamed from: a */
        public void mo51207a() {
            long seconds = TimeUnit.MILLISECONDS.toSeconds(C4905r9.this.f59207b0 - (C4905r9.this.f59192M.getDuration() - C4905r9.this.f59192M.getCurrentPosition()));
            int iM52601A = C4905r9.this.m52601A();
            HashSet hashSet = new HashSet();
            for (C4556kq c4556kq : new HashSet(C4905r9.this.f57772l0)) {
                if (c4556kq.m49332a(seconds, iM52601A)) {
                    hashSet.add(c4556kq);
                    C4905r9.this.f57772l0.remove(c4556kq);
                }
            }
            C4905r9.this.m51195a(hashSet);
            if (iM52601A >= 25 && iM52601A < 50) {
                C4905r9.this.f57771k0.getAdEventTracker().m51260x();
                return;
            }
            if (iM52601A >= 50 && iM52601A < 75) {
                C4905r9.this.f57771k0.getAdEventTracker().m51261y();
            } else if (iM52601A >= 75) {
                C4905r9.this.f57771k0.getAdEventTracker().m51253C();
            }
        }

        @Override // com.applovin.impl.C5156u4.b
        /* JADX INFO: renamed from: b */
        public boolean mo51208b() {
            return !C4905r9.this.f59209d0;
        }
    }

    public C4905r9(AbstractC4963b abstractC4963b, Activity activity, Map map, C5018j c5018j, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(abstractC4963b, activity, map, c5018j, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        HashSet hashSet = new HashSet();
        this.f57772l0 = hashSet;
        C4186aq c4186aq = (C4186aq) abstractC4963b;
        this.f57771k0 = c4186aq;
        C4186aq.d dVar = C4186aq.d.VIDEO;
        hashSet.addAll(c4186aq.m46258a(dVar, AbstractC4593lq.f56144a));
        m51190a(C4186aq.d.IMPRESSION);
        m51192a(dVar, "creativeView");
        c4186aq.getAdEventTracker().m49567g();
    }

    /* JADX INFO: renamed from: X */
    private void m51188X() {
        if (!m52603E() || this.f57772l0.isEmpty()) {
            return;
        }
        if (C5030n.m52216a()) {
            this.f57115c.m52234k("AppLovinFullscreenActivity", "Firing " + this.f57772l0.size() + " un-fired video progress trackers when video was completed.");
        }
        m51195a(this.f57772l0);
    }

    /* JADX INFO: renamed from: a */
    private void m51190a(C4186aq.d dVar) {
        m51191a(dVar, EnumC4372fq.UNSPECIFIED);
    }

    /* JADX INFO: renamed from: a */
    private void m51191a(C4186aq.d dVar, EnumC4372fq enumC4372fq) {
        m51193a(dVar, "", enumC4372fq);
    }

    /* JADX INFO: renamed from: a */
    private void m51192a(C4186aq.d dVar, String str) {
        m51193a(dVar, str, EnumC4372fq.UNSPECIFIED);
    }

    /* JADX INFO: renamed from: a */
    private void m51193a(C4186aq.d dVar, String str, EnumC4372fq enumC4372fq) {
        m51196a(this.f57771k0.m46257a(dVar, str), enumC4372fq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m51195a(Set set) {
        m51196a(set, EnumC4372fq.UNSPECIFIED);
    }

    /* JADX INFO: renamed from: a */
    private void m51196a(Set set, EnumC4372fq enumC4372fq) {
        if (set == null || set.isEmpty()) {
            return;
        }
        long seconds = TimeUnit.MILLISECONDS.toSeconds(this.f59192M.getCurrentPosition());
        C4805oq c4805oqM46273w1 = this.f57771k0.m46273w1();
        Uri uriM50614d = c4805oqM46273w1 != null ? c4805oqM46273w1.m50614d() : null;
        if (C5030n.m52216a()) {
            this.f57115c.m52227a("AppLovinFullscreenActivity", "Firing " + set.size() + " tracker(s): " + set);
        }
        AbstractC4731mq.m50174a(set, seconds, uriM50614d, enumC4372fq, this.f57114b);
    }

    @Override // com.applovin.impl.C5124t9
    /* JADX INFO: renamed from: B */
    public void mo51198B() {
        m51192a(C4186aq.d.VIDEO, "skip");
        this.f57771k0.getAdEventTracker().m51252B();
        super.mo51198B();
    }

    @Override // com.applovin.impl.C5124t9
    /* JADX INFO: renamed from: C */
    protected void mo51199C() {
        super.mo51199C();
        C4186aq c4186aq = this.f57771k0;
        if (c4186aq != null) {
            c4186aq.getAdEventTracker().m51256i();
        }
    }

    @Override // com.applovin.impl.C5124t9
    /* JADX INFO: renamed from: M */
    protected void mo51200M() {
        long jM51727W;
        int iM51781p;
        long millis = 0;
        if (this.f57771k0.m51725V() >= 0 || this.f57771k0.m51727W() >= 0) {
            if (this.f57771k0.m51725V() >= 0) {
                jM51727W = this.f57771k0.m51725V();
            } else {
                C4186aq c4186aq = this.f57771k0;
                C4768nq c4768nqM46272v1 = c4186aq.m46272v1();
                if (c4768nqM46272v1 == null || c4768nqM46272v1.m50327d() <= 0) {
                    long j3 = this.f59207b0;
                    if (j3 > 0) {
                        millis = j3;
                    }
                } else {
                    millis = TimeUnit.SECONDS.toMillis(c4768nqM46272v1.m50327d());
                }
                if (c4186aq.m51734Z0() && (iM51781p = (int) c4186aq.m51781p()) > 0) {
                    millis += TimeUnit.SECONDS.toMillis(iM51781p);
                }
                jM51727W = (long) (millis * (((double) this.f57771k0.m51727W()) / 100.0d));
            }
            m50412b(jM51727W);
        }
    }

    @Override // com.applovin.impl.C5124t9
    /* JADX INFO: renamed from: S */
    protected void mo51201S() {
        super.mo51201S();
        C4186aq c4186aq = this.f57771k0;
        if (c4186aq != null) {
            c4186aq.getAdEventTracker().m51257j();
        }
    }

    @Override // com.applovin.impl.C5124t9
    /* JADX INFO: renamed from: T */
    public void mo51202T() {
        m51188X();
        if (!AbstractC4731mq.m50177a(this.f57771k0)) {
            if (C5030n.m52216a()) {
                this.f57115c.m52227a("AppLovinFullscreenActivity", "VAST ad does not have valid companion ad - dismissing...");
            }
            mo50417f();
        } else {
            if (this.f59209d0) {
                return;
            }
            m51192a(C4186aq.d.COMPANION, "creativeView");
            this.f57771k0.getAdEventTracker().m51259w();
            super.mo51202T();
        }
    }

    @Override // com.applovin.impl.C5124t9
    /* JADX INFO: renamed from: W */
    public void mo51203W() {
        super.mo51203W();
        m51192a(C4186aq.d.VIDEO, this.f59206a0 ? CampaignEx.JSON_NATIVE_VIDEO_MUTE : CampaignEx.JSON_NATIVE_VIDEO_UNMUTE);
        this.f57771k0.getAdEventTracker().m51255b(this.f59206a0);
    }

    @Override // com.applovin.impl.C5124t9
    /* JADX INFO: renamed from: a */
    public void mo51204a(MotionEvent motionEvent, Bundle bundle) {
        m51190a(C4186aq.d.VIDEO_CLICK);
        this.f57771k0.getAdEventTracker().m51258v();
        super.mo51204a(motionEvent, bundle);
    }

    @Override // com.applovin.impl.C5124t9, com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: a */
    public void mo50406a(ViewGroup viewGroup) {
        super.mo50406a(viewGroup);
        this.f59203X.m52825a("PROGRESS_TRACKING", TimeUnit.SECONDS.toMillis(1L), new a());
        ArrayList arrayList = new ArrayList();
        C4778o c4778o = this.f59193N;
        if (c4778o != null) {
            arrayList.add(new C4758ng(c4778o, FriendlyObstructionPurpose.OTHER, "video stream buffering indicator"));
        }
        C4149g c4149g = this.f59194O;
        if (c4149g != null) {
            arrayList.add(new C4758ng(c4149g, FriendlyObstructionPurpose.CLOSE_AD, "skip button"));
        }
        C4423h3 c4423h3 = this.f59195P;
        if (c4423h3 != null) {
            arrayList.add(new C4758ng(c4423h3, FriendlyObstructionPurpose.OTHER, "countdown clock"));
        }
        ProgressBar progressBar = this.f59198S;
        if (progressBar != null) {
            arrayList.add(new C4758ng(progressBar, FriendlyObstructionPurpose.OTHER, "progress bar"));
        }
        ProgressBar progressBar2 = this.f59199T;
        if (progressBar2 != null) {
            arrayList.add(new C4758ng(progressBar2, FriendlyObstructionPurpose.OTHER, "postitial progress bar"));
        }
        ImageView imageView = this.f59196Q;
        if (imageView != null) {
            arrayList.add(new C4758ng(imageView, FriendlyObstructionPurpose.VIDEO_CONTROLS, "mute button"));
        }
        C4159l c4159l = this.f59197R;
        if (c4159l != null) {
            arrayList.add(new C4758ng(c4159l, FriendlyObstructionPurpose.VIDEO_CONTROLS, "generic webview overlay containing HTML controls"));
        }
        C4157k c4157k = this.f57121j;
        if (c4157k != null && c4157k.m46020a()) {
            C4157k c4157k2 = this.f57121j;
            arrayList.add(new C4758ng(c4157k2, FriendlyObstructionPurpose.NOT_VISIBLE, c4157k2.getIdentifier()));
        }
        this.f57771k0.getAdEventTracker().m49561b(this.f59191L, arrayList);
    }

    @Override // com.applovin.impl.C5124t9
    /* JADX INFO: renamed from: c */
    protected void mo51205c(long j3) {
        super.mo51205c(j3);
        this.f57771k0.getAdEventTracker().m51254b(TimeUnit.MILLISECONDS.toSeconds(j3), AbstractC5325yp.m54273e(this.f57114b));
    }

    @Override // com.applovin.impl.C5124t9
    /* JADX INFO: renamed from: d */
    public void mo51206d(String str) {
        if (!StringUtils.containsAtLeastOneSubstring(str, this.f57114b.m52049c(C5097sj.f58889X4))) {
            m51191a(C4186aq.d.ERROR, EnumC4372fq.MEDIA_FILE_ERROR);
            this.f57771k0.getAdEventTracker().m49562b(str);
        } else if (C5030n.m52216a()) {
            this.f57115c.m52227a("AppLovinFullscreenActivity", "Not firing trackers for media error: " + str);
        }
        super.mo51206d(str);
    }

    @Override // com.applovin.impl.C5124t9, com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: f */
    public void mo50417f() {
        if (this.f57771k0 != null) {
            m51192a(C4186aq.d.VIDEO, CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
            m51192a(C4186aq.d.COMPANION, CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
        }
        super.mo50417f();
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: u */
    public void mo50431u() {
        super.mo50431u();
        m51192a(this.f59209d0 ? C4186aq.d.COMPANION : C4186aq.d.VIDEO, CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
        this.f57771k0.getAdEventTracker().m51262z();
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: v */
    public void mo50432v() {
        super.mo50432v();
        m51192a(this.f59209d0 ? C4186aq.d.COMPANION : C4186aq.d.VIDEO, CampaignEx.JSON_NATIVE_VIDEO_RESUME);
        this.f57771k0.getAdEventTracker().m51251A();
    }

    @Override // com.applovin.impl.C5124t9, com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: x */
    public void mo50434x() {
        this.f59203X.m52827c();
        super.mo50434x();
    }

    @Override // com.applovin.impl.C5124t9, com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: y */
    public void mo50435y() {
        mo50406a((ViewGroup) null);
    }
}
