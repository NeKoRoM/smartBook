package com.applovin.impl;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.applovin.impl.adview.C4149g;
import com.applovin.impl.adview.C4157k;
import com.applovin.impl.adview.C4159l;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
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

/* JADX INFO: renamed from: com.applovin.impl.s9 */
/* JADX INFO: loaded from: classes9.dex */
public class C4942s9 extends C5161u9 {

    /* JADX INFO: renamed from: m0 */
    private final C4186aq f57969m0;

    /* JADX INFO: renamed from: n0 */
    private final Set f57970n0;

    /* JADX INFO: renamed from: com.applovin.impl.s9$a */
    /* JADX INFO: loaded from: classes4.dex */
    class a implements C5156u4.b {
        a() {
        }

        @Override // com.applovin.impl.C5156u4.b
        /* JADX INFO: renamed from: a */
        public void mo51207a() {
            long seconds = TimeUnit.MILLISECONDS.toSeconds(C4942s9.this.f59463d0 - ((long) (C4942s9.this.f59446M.getDuration() - C4942s9.this.f59446M.getCurrentPosition())));
            int iM52894A = C4942s9.this.m52894A();
            HashSet hashSet = new HashSet();
            for (C4556kq c4556kq : new HashSet(C4942s9.this.f57970n0)) {
                if (c4556kq.m49332a(seconds, iM52894A)) {
                    hashSet.add(c4556kq);
                    C4942s9.this.f57970n0.remove(c4556kq);
                }
            }
            C4942s9.this.m51441a(hashSet);
            if (iM52894A >= 25 && iM52894A < 50) {
                C4942s9.this.f57969m0.getAdEventTracker().m51260x();
                return;
            }
            if (iM52894A >= 50 && iM52894A < 75) {
                C4942s9.this.f57969m0.getAdEventTracker().m51261y();
            } else if (iM52894A >= 75) {
                C4942s9.this.f57969m0.getAdEventTracker().m51253C();
            }
        }

        @Override // com.applovin.impl.C5156u4.b
        /* JADX INFO: renamed from: b */
        public boolean mo51208b() {
            return !C4942s9.this.f59466g0;
        }
    }

    public C4942s9(AbstractC4963b abstractC4963b, final Activity activity, Map map, final C5018j c5018j, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(abstractC4963b, activity, map, c5018j, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        HashSet hashSet = new HashSet();
        this.f57970n0 = hashSet;
        C4186aq c4186aq = (C4186aq) abstractC4963b;
        this.f57969m0 = c4186aq;
        if (c4186aq.m46274x1()) {
            ImageView imageViewM48345a = C4409gq.m48345a(c4186aq.m46268r1().m48351e(), activity, c5018j);
            this.f59454U = imageViewM48345a;
            imageViewM48345a.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.h50
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f54873b.m51435a(activity, c5018j, view);
                }
            });
        }
        C4186aq.d dVar = C4186aq.d.VIDEO;
        hashSet.addAll(c4186aq.m46258a(dVar, AbstractC4593lq.f56144a));
        m51436a(C4186aq.d.IMPRESSION);
        m51438a(dVar, "creativeView");
        c4186aq.getAdEventTracker().m49567g();
    }

    /* JADX INFO: renamed from: W */
    private boolean m51432W() {
        return this.f59454U != null && this.f57969m0.m46274x1();
    }

    /* JADX INFO: renamed from: X */
    private void m51433X() {
        if (!m52896E() || this.f57970n0.isEmpty()) {
            return;
        }
        if (C5030n.m52216a()) {
            this.f57115c.m52234k("AppLovinFullscreenActivity", "Firing " + this.f57970n0.size() + " un-fired video progress trackers when video was completed.");
        }
        m51441a(this.f57970n0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m51435a(Activity activity, C5018j c5018j, View view) {
        Uri uriM48349c = this.f57969m0.m46268r1().m48349c();
        if (uriM48349c != null) {
            if (C5030n.m52216a()) {
                this.f57115c.m52227a("AppLovinFullscreenActivity", "Industry Icon clicked, opening URL: " + uriM48349c);
            }
            m51436a(C4186aq.d.INDUSTRY_ICON_CLICK);
            AbstractC5140tp.m52723a(uriM48349c, activity, c5018j);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m51436a(C4186aq.d dVar) {
        m51437a(dVar, EnumC4372fq.UNSPECIFIED);
    }

    /* JADX INFO: renamed from: a */
    private void m51437a(C4186aq.d dVar, EnumC4372fq enumC4372fq) {
        m51439a(dVar, "", enumC4372fq);
    }

    /* JADX INFO: renamed from: a */
    private void m51438a(C4186aq.d dVar, String str) {
        m51439a(dVar, str, EnumC4372fq.UNSPECIFIED);
    }

    /* JADX INFO: renamed from: a */
    private void m51439a(C4186aq.d dVar, String str, EnumC4372fq enumC4372fq) {
        m51442a(this.f57969m0.m46257a(dVar, str), enumC4372fq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m51441a(Set set) {
        m51442a(set, EnumC4372fq.UNSPECIFIED);
    }

    /* JADX INFO: renamed from: a */
    private void m51442a(Set set, EnumC4372fq enumC4372fq) {
        if (set == null || set.isEmpty()) {
            return;
        }
        long seconds = TimeUnit.MILLISECONDS.toSeconds(this.f59446M.getCurrentPosition());
        C4805oq c4805oqM46273w1 = this.f57969m0.m46273w1();
        Uri uriM50614d = c4805oqM46273w1 != null ? c4805oqM46273w1.m50614d() : null;
        if (C5030n.m52216a()) {
            this.f57115c.m52227a("AppLovinFullscreenActivity", "Firing " + set.size() + " tracker(s): " + set);
        }
        AbstractC4731mq.m50174a(set, seconds, uriM50614d, enumC4372fq, this.f57114b);
    }

    @Override // com.applovin.impl.C5161u9
    /* JADX INFO: renamed from: B */
    public void mo51444B() {
        m51438a(C4186aq.d.VIDEO, "skip");
        this.f57969m0.getAdEventTracker().m51252B();
        super.mo51444B();
    }

    @Override // com.applovin.impl.C5161u9
    /* JADX INFO: renamed from: C */
    protected void mo51445C() {
        super.mo51445C();
        C4186aq c4186aq = this.f57969m0;
        if (c4186aq != null) {
            c4186aq.getAdEventTracker().m51256i();
        }
    }

    @Override // com.applovin.impl.C5161u9
    /* JADX INFO: renamed from: N */
    protected void mo51446N() {
        long jM51727W;
        int iM51781p;
        long millis = 0;
        if (this.f57969m0.m51725V() >= 0 || this.f57969m0.m51727W() >= 0) {
            if (this.f57969m0.m51725V() >= 0) {
                jM51727W = this.f57969m0.m51725V();
            } else {
                C4186aq c4186aq = this.f57969m0;
                C4768nq c4768nqM46272v1 = c4186aq.m46272v1();
                if (c4768nqM46272v1 == null || c4768nqM46272v1.m50327d() <= 0) {
                    long j3 = this.f59463d0;
                    if (j3 > 0) {
                        millis = j3;
                    }
                } else {
                    millis = TimeUnit.SECONDS.toMillis(c4768nqM46272v1.m50327d());
                }
                if (c4186aq.m51734Z0() && (iM51781p = (int) c4186aq.m51781p()) > 0) {
                    millis += TimeUnit.SECONDS.toMillis(iM51781p);
                }
                jM51727W = (long) (millis * (((double) this.f57969m0.m51727W()) / 100.0d));
            }
            m50412b(jM51727W);
        }
    }

    @Override // com.applovin.impl.C5161u9
    /* JADX INFO: renamed from: S */
    protected void mo51447S() {
        super.mo51447S();
        C4186aq c4186aq = this.f57969m0;
        if (c4186aq != null) {
            c4186aq.getAdEventTracker().m51257j();
        }
    }

    @Override // com.applovin.impl.C5161u9
    /* JADX INFO: renamed from: T */
    public void mo51448T() {
        m51433X();
        if (!AbstractC4731mq.m50177a(this.f57969m0)) {
            if (C5030n.m52216a()) {
                this.f57115c.m52227a("AppLovinFullscreenActivity", "VAST ad does not have valid companion ad - dismissing...");
            }
            mo50417f();
        } else {
            if (this.f59466g0) {
                return;
            }
            m51438a(C4186aq.d.COMPANION, "creativeView");
            this.f57969m0.getAdEventTracker().m51259w();
            super.mo51448T();
        }
    }

    @Override // com.applovin.impl.C5161u9
    /* JADX INFO: renamed from: V */
    public void mo51449V() {
        super.mo51449V();
        m51438a(C4186aq.d.VIDEO, this.f59462c0 ? CampaignEx.JSON_NATIVE_VIDEO_MUTE : CampaignEx.JSON_NATIVE_VIDEO_UNMUTE);
        this.f57969m0.getAdEventTracker().m51255b(this.f59462c0);
    }

    @Override // com.applovin.impl.C5161u9
    /* JADX INFO: renamed from: a */
    public void mo51450a(MotionEvent motionEvent, Bundle bundle) {
        m51436a(C4186aq.d.VIDEO_CLICK);
        this.f57969m0.getAdEventTracker().m51258v();
        super.mo51450a(motionEvent, bundle);
    }

    @Override // com.applovin.impl.C5161u9, com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: a */
    public void mo50406a(ViewGroup viewGroup) {
        super.mo50406a(viewGroup);
        if (m51432W()) {
            m51436a(C4186aq.d.INDUSTRY_ICON_IMPRESSION);
            this.f59454U.setVisibility(0);
        }
        this.f59459Z.m52825a("PROGRESS_TRACKING", TimeUnit.SECONDS.toMillis(1L), new a());
        ArrayList arrayList = new ArrayList();
        C4778o c4778o = this.f59447N;
        if (c4778o != null) {
            arrayList.add(new C4758ng(c4778o, FriendlyObstructionPurpose.OTHER, "video stream buffering indicator"));
        }
        C4149g c4149g = this.f59448O;
        if (c4149g != null) {
            arrayList.add(new C4758ng(c4149g, FriendlyObstructionPurpose.CLOSE_AD, "skip button"));
        }
        C4423h3 c4423h3 = this.f59449P;
        if (c4423h3 != null) {
            arrayList.add(new C4758ng(c4423h3, FriendlyObstructionPurpose.OTHER, "countdown clock"));
        }
        ProgressBar progressBar = this.f59452S;
        if (progressBar != null) {
            arrayList.add(new C4758ng(progressBar, FriendlyObstructionPurpose.OTHER, "progress bar"));
        }
        ProgressBar progressBar2 = this.f59453T;
        if (progressBar2 != null) {
            arrayList.add(new C4758ng(progressBar2, FriendlyObstructionPurpose.OTHER, "postitial progress bar"));
        }
        ImageView imageView = this.f59450Q;
        if (imageView != null) {
            arrayList.add(new C4758ng(imageView, FriendlyObstructionPurpose.VIDEO_CONTROLS, "mute button"));
        }
        C4159l c4159l = this.f59451R;
        if (c4159l != null) {
            arrayList.add(new C4758ng(c4159l, FriendlyObstructionPurpose.VIDEO_CONTROLS, "generic webview overlay containing HTML controls"));
        }
        C4157k c4157k = this.f57121j;
        if (c4157k != null && c4157k.m46020a()) {
            C4157k c4157k2 = this.f57121j;
            arrayList.add(new C4758ng(c4157k2, FriendlyObstructionPurpose.NOT_VISIBLE, c4157k2.getIdentifier()));
        }
        this.f57969m0.getAdEventTracker().m49561b(this.f59446M, arrayList);
    }

    @Override // com.applovin.impl.C5161u9
    /* JADX INFO: renamed from: c */
    protected void mo51451c(long j3) {
        super.mo51451c(j3);
        this.f57969m0.getAdEventTracker().m51254b(TimeUnit.MILLISECONDS.toSeconds(j3), AbstractC5325yp.m54273e(this.f57114b));
    }

    @Override // com.applovin.impl.C5161u9
    /* JADX INFO: renamed from: d */
    public void mo51452d(String str) {
        m51437a(C4186aq.d.ERROR, EnumC4372fq.MEDIA_FILE_ERROR);
        this.f57969m0.getAdEventTracker().m49562b(str);
        super.mo51452d(str);
    }

    @Override // com.applovin.impl.C5161u9, com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: f */
    public void mo50417f() {
        if (this.f57969m0 != null) {
            m51438a(C4186aq.d.VIDEO, CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
            m51438a(C4186aq.d.COMPANION, CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
        }
        super.mo50417f();
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: u */
    public void mo50431u() {
        super.mo50431u();
        m51438a(this.f59466g0 ? C4186aq.d.COMPANION : C4186aq.d.VIDEO, CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
        this.f57969m0.getAdEventTracker().m51262z();
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: v */
    public void mo50432v() {
        super.mo50432v();
        m51438a(this.f59466g0 ? C4186aq.d.COMPANION : C4186aq.d.VIDEO, CampaignEx.JSON_NATIVE_VIDEO_RESUME);
        this.f57969m0.getAdEventTracker().m51251A();
    }

    @Override // com.applovin.impl.C5161u9, com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: x */
    public void mo50434x() {
        this.f59459Z.m52827c();
        super.mo50434x();
    }

    @Override // com.applovin.impl.C5161u9, com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: y */
    public void mo50435y() {
        mo50406a((ViewGroup) null);
    }
}
