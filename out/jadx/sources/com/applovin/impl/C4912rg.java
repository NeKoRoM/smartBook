package com.applovin.impl;

import android.text.TextUtils;
import android.webkit.WebView;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.StringUtils;
import com.iab.omid.library.applovin.adsession.AdSession;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.CreativeType;
import com.iab.omid.library.applovin.adsession.ImpressionType;
import com.iab.omid.library.applovin.adsession.Owner;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.iab.omid.library.applovin.adsession.media.InteractionType;
import com.iab.omid.library.applovin.adsession.media.MediaEvents;
import com.iab.omid.library.applovin.adsession.media.Position;
import com.iab.omid.library.applovin.adsession.media.VastProperties;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.applovin.impl.rg */
/* JADX INFO: loaded from: classes13.dex */
public class C4912rg extends AbstractC4583lg {

    /* JADX INFO: renamed from: p */
    static final /* synthetic */ boolean f57795p = true;

    /* JADX INFO: renamed from: h */
    private final C4186aq f57796h;

    /* JADX INFO: renamed from: i */
    private final AtomicBoolean f57797i;

    /* JADX INFO: renamed from: j */
    private MediaEvents f57798j;

    /* JADX INFO: renamed from: k */
    private final VastProperties f57799k;

    /* JADX INFO: renamed from: l */
    private final AtomicBoolean f57800l;

    /* JADX INFO: renamed from: m */
    private final AtomicBoolean f57801m;

    /* JADX INFO: renamed from: n */
    private final AtomicBoolean f57802n;

    /* JADX INFO: renamed from: o */
    private final AtomicBoolean f57803o;

    public C4912rg(C4186aq c4186aq) {
        super(c4186aq);
        this.f57797i = new AtomicBoolean();
        this.f57800l = new AtomicBoolean();
        this.f57801m = new AtomicBoolean();
        this.f57802n = new AtomicBoolean();
        this.f57803o = new AtomicBoolean();
        this.f57796h = c4186aq;
        float fM46269s1 = c4186aq.m46269s1();
        if (c4186aq.m46269s1() == -1) {
            this.f57799k = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
        } else {
            this.f57799k = VastProperties.createVastPropertiesForSkippableMedia(fM46269s1, true, Position.STANDALONE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m51225a(float f3, boolean z2) {
        this.f57798j.start(f3, z2 ? 0.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m51226a(boolean z2) {
        this.f57798j.volumeChange(z2 ? 0.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public /* synthetic */ void m51229k() {
        this.f57798j.bufferFinish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public /* synthetic */ void m51231l() {
        this.f57798j.bufferStart();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public /* synthetic */ void m51233m() {
        this.f57798j.adUserInteraction(InteractionType.CLICK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public /* synthetic */ void m51235n() {
        this.f57798j.complete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public /* synthetic */ void m51237o() {
        this.f57798j.firstQuartile();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public /* synthetic */ void m51239p() {
        this.f56097g.loaded(this.f57799k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public /* synthetic */ void m51241q() {
        this.f57798j.midpoint();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public /* synthetic */ void m51243r() {
        this.f57798j.pause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public /* synthetic */ void m51245s() {
        this.f57798j.resume();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public /* synthetic */ void m51247t() {
        this.f57798j.skipped();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public /* synthetic */ void m51249u() {
        this.f57798j.thirdQuartile();
    }

    /* JADX INFO: renamed from: A */
    public void m51251A() {
        m49563b("track resumed", new Runnable() { // from class: com.applovin.impl.b50
            @Override // java.lang.Runnable
            public final void run() {
                this.f53239b.m51245s();
            }
        });
    }

    /* JADX INFO: renamed from: B */
    public void m51252B() {
        m49563b("track skipped", new Runnable() { // from class: com.applovin.impl.s40
            @Override // java.lang.Runnable
            public final void run() {
                this.f57934b.m51247t();
            }
        });
    }

    /* JADX INFO: renamed from: C */
    public void m51253C() {
        if (this.f57803o.compareAndSet(false, true)) {
            m49563b("track third quartile", new Runnable() { // from class: com.applovin.impl.x40
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60231b.m51249u();
                }
            });
        }
    }

    @Override // com.applovin.impl.AbstractC4583lg
    /* JADX INFO: renamed from: a */
    protected AdSessionConfiguration mo49557a() {
        try {
            CreativeType creativeType = CreativeType.VIDEO;
            ImpressionType impressionType = ImpressionType.BEGIN_TO_RENDER;
            Owner owner = Owner.NATIVE;
            return AdSessionConfiguration.createAdSessionConfiguration(creativeType, impressionType, owner, owner, false);
        } catch (Throwable th) {
            if (C5030n.m52216a()) {
                this.f56093c.m52228a(this.f56094d, "Failed to create ad session configuration", th);
            }
            return null;
        }
    }

    @Override // com.applovin.impl.AbstractC4583lg
    /* JADX INFO: renamed from: a */
    protected AdSessionContext mo49558a(WebView webView) {
        if (!f57795p && this.f57796h.m46262k1() == null) {
            throw new AssertionError();
        }
        ArrayList arrayList = new ArrayList();
        for (C4223bq c4223bq : this.f57796h.m46262k1().m47019b()) {
            List<C4446hq> listM46723c = c4223bq.m46723c();
            if (listM46723c.isEmpty()) {
                AbstractC4731mq.m50175a(c4223bq.m46722b(), EnumC4372fq.FAILED_TO_LOAD_RESOURCE, this.f56092b);
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (C4446hq c4446hq : listM46723c) {
                    if (CampaignEx.KEY_OMID.equalsIgnoreCase(c4446hq.m48602b())) {
                        arrayList2.add(c4446hq);
                    }
                }
                if (arrayList2.isEmpty()) {
                    AbstractC4731mq.m50175a(c4223bq.m46722b(), EnumC4372fq.API_FRAMEWORK_OR_LANGUAGE_TYPE_NOT_SUPPORTED, this.f56092b);
                } else {
                    ArrayList<URL> arrayList3 = new ArrayList();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        try {
                            arrayList3.add(new URL(((C4446hq) it.next()).m48603c()));
                        } catch (Throwable th) {
                            if (C5030n.m52216a()) {
                                this.f56093c.m52228a(this.f56094d, "Failed to parse JavaScript resource url", th);
                            }
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        AbstractC4731mq.m50175a(c4223bq.m46722b(), EnumC4372fq.FAILED_TO_LOAD_RESOURCE, this.f56092b);
                    } else {
                        String strM46725e = c4223bq.m46725e();
                        String strM46724d = c4223bq.m46724d();
                        if (!StringUtils.isValidString(strM46725e) || StringUtils.isValidString(strM46724d)) {
                            for (URL url : arrayList3) {
                                arrayList.add(StringUtils.isValidString(strM46725e) ? VerificationScriptResource.createVerificationScriptResourceWithParameters(strM46724d, url, strM46725e) : VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url));
                            }
                        } else {
                            AbstractC4731mq.m50175a(c4223bq.m46722b(), EnumC4372fq.FAILED_TO_LOAD_RESOURCE, this.f56092b);
                        }
                    }
                }
            }
        }
        String strM50687a = this.f56092b.m52022V().m50687a();
        if (TextUtils.isEmpty(strM50687a)) {
            if (C5030n.m52216a()) {
                this.f56093c.m52230b(this.f56094d, "JavaScript SDK content not loaded successfully");
            }
            return null;
        }
        try {
            return AdSessionContext.createNativeAdSessionContext(this.f56092b.m52022V().m50689b(), strM50687a, arrayList, this.f57796h.getOpenMeasurementContentUrl(), this.f57796h.getOpenMeasurementCustomReferenceData());
        } catch (Throwable th2) {
            if (!C5030n.m52216a()) {
                return null;
            }
            this.f56093c.m52228a(this.f56094d, "Failed to create ad session context", th2);
            return null;
        }
    }

    @Override // com.applovin.impl.AbstractC4583lg
    /* JADX INFO: renamed from: a */
    protected void mo49560a(AdSession adSession) {
        try {
            this.f57798j = MediaEvents.createMediaEvents(adSession);
        } catch (Throwable th) {
            if (C5030n.m52216a()) {
                this.f56093c.m52228a(this.f56094d, "Failed to create media events", th);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m51254b(final float f3, final boolean z2) {
        if (this.f57800l.compareAndSet(false, true)) {
            m49563b("track started", new Runnable() { // from class: com.applovin.impl.c50
                @Override // java.lang.Runnable
                public final void run() {
                    this.f53533b.m51225a(f3, z2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public void m51255b(final boolean z2) {
        m49563b("track volume changed", new Runnable() { // from class: com.applovin.impl.a50
            @Override // java.lang.Runnable
            public final void run() {
                this.f52860b.m51226a(z2);
            }
        });
    }

    @Override // com.applovin.impl.AbstractC4583lg
    /* JADX INFO: renamed from: h */
    public void mo49568h() {
        m49563b("track loaded", new Runnable() { // from class: com.applovin.impl.v40
            @Override // java.lang.Runnable
            public final void run() {
                this.f59801b.m51239p();
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public void m51256i() {
        if (this.f57797i.compareAndSet(true, false)) {
            m49563b("buffer finished", new Runnable() { // from class: com.applovin.impl.w40
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59981b.m51229k();
                }
            });
        }
    }

    /* JADX INFO: renamed from: j */
    public void m51257j() {
        if (this.f57797i.compareAndSet(false, true)) {
            m49563b("buffer started", new Runnable() { // from class: com.applovin.impl.y40
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60619b.m51231l();
                }
            });
        }
    }

    /* JADX INFO: renamed from: v */
    public void m51258v() {
        m49563b("track clicked", new Runnable() { // from class: com.applovin.impl.u40
            @Override // java.lang.Runnable
            public final void run() {
                this.f59401b.m51233m();
            }
        });
    }

    /* JADX INFO: renamed from: w */
    public void m51259w() {
        m49563b("track completed", new Runnable() { // from class: com.applovin.impl.r40
            @Override // java.lang.Runnable
            public final void run() {
                this.f57674b.m51235n();
            }
        });
    }

    /* JADX INFO: renamed from: x */
    public void m51260x() {
        if (this.f57801m.compareAndSet(false, true)) {
            m49563b("track first quartile", new Runnable() { // from class: com.applovin.impl.q40
                @Override // java.lang.Runnable
                public final void run() {
                    this.f57496b.m51237o();
                }
            });
        }
    }

    /* JADX INFO: renamed from: y */
    public void m51261y() {
        if (this.f57802n.compareAndSet(false, true)) {
            m49563b("track midpoint", new Runnable() { // from class: com.applovin.impl.z40
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60831b.m51241q();
                }
            });
        }
    }

    /* JADX INFO: renamed from: z */
    public void m51262z() {
        m49563b("track paused", new Runnable() { // from class: com.applovin.impl.t40
            @Override // java.lang.Runnable
            public final void run() {
                this.f59172b.m51243r();
            }
        });
    }
}
