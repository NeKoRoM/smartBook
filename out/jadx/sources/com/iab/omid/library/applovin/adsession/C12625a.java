package com.iab.omid.library.applovin.adsession;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.applovin.internal.C12633a;
import com.iab.omid.library.applovin.internal.C12635c;
import com.iab.omid.library.applovin.internal.C12637e;
import com.iab.omid.library.applovin.internal.C12638f;
import com.iab.omid.library.applovin.internal.C12641i;
import com.iab.omid.library.applovin.publisher.AdSessionStatePublisher;
import com.iab.omid.library.applovin.publisher.C12647a;
import com.iab.omid.library.applovin.publisher.C12648b;
import com.iab.omid.library.applovin.utils.C12655g;
import com.iab.omid.library.applovin.weakreference.C12670a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.adsession.a */
/* JADX INFO: loaded from: classes9.dex */
public class C12625a extends AdSession {

    /* JADX INFO: renamed from: a */
    private final AdSessionContext f94534a;

    /* JADX INFO: renamed from: b */
    private final AdSessionConfiguration f94535b;

    /* JADX INFO: renamed from: c */
    private final C12638f f94536c;

    /* JADX INFO: renamed from: d */
    private C12670a f94537d;

    /* JADX INFO: renamed from: e */
    private AdSessionStatePublisher f94538e;

    /* JADX INFO: renamed from: f */
    private boolean f94539f;

    /* JADX INFO: renamed from: g */
    private boolean f94540g;

    /* JADX INFO: renamed from: h */
    private final String f94541h;

    /* JADX INFO: renamed from: i */
    private boolean f94542i;

    /* JADX INFO: renamed from: j */
    private boolean f94543j;

    /* JADX INFO: renamed from: k */
    private PossibleObstructionListener f94544k;

    C12625a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this(adSessionConfiguration, adSessionContext, UUID.randomUUID().toString());
    }

    C12625a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext, String str) {
        this.f94536c = new C12638f();
        this.f94539f = false;
        this.f94540g = false;
        this.f94535b = adSessionConfiguration;
        this.f94534a = adSessionContext;
        this.f94541h = str;
        m89205b(null);
        this.f94538e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new C12647a(str, adSessionContext.getWebView()) : new C12648b(str, adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f94538e.mo89332i();
        C12635c.m89249c().m89251a(this);
        this.f94538e.m89313a(adSessionConfiguration);
    }

    /* JADX INFO: renamed from: a */
    private void m89202a() {
        if (this.f94542i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m89203a(View view) {
        Collection<C12625a> collectionM89252b = C12635c.m89249c().m89252b();
        if (collectionM89252b == null || collectionM89252b.isEmpty()) {
            return;
        }
        for (C12625a c12625a : collectionM89252b) {
            if (c12625a != this && c12625a.m89208c() == view) {
                c12625a.f94537d.clear();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m89204b() {
        if (this.f94543j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    /* JADX INFO: renamed from: b */
    private void m89205b(View view) {
        this.f94537d = new C12670a(view);
    }

    /* JADX INFO: renamed from: a */
    public void m89206a(List<C12670a> list) {
        if (m89210e()) {
            ArrayList arrayList = new ArrayList();
            Iterator<C12670a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f94544k.onPossibleObstructionsDetected(this.f94541h, arrayList);
        }
    }

    /* JADX INFO: renamed from: a */
    void m89207a(@NonNull JSONObject jSONObject) {
        m89204b();
        getAdSessionStatePublisher().m89322a(jSONObject);
        this.f94543j = true;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        if (this.f94540g) {
            return;
        }
        this.f94536c.m89272a(view, friendlyObstructionPurpose, str);
    }

    /* JADX INFO: renamed from: c */
    public View m89208c() {
        return this.f94537d.get();
    }

    /* JADX INFO: renamed from: d */
    public List<C12637e> m89209d() {
        return this.f94536c.m89271a();
    }

    /* JADX INFO: renamed from: e */
    public boolean m89210e() {
        return this.f94544k != null;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f94540g) {
            throw new IllegalStateException("AdSession is finished");
        }
        C12655g.m89373a(errorType, "Error type is null");
        C12655g.m89375a(str, "Message is null");
        getAdSessionStatePublisher().m89314a(errorType, str);
    }

    /* JADX INFO: renamed from: f */
    public boolean m89211f() {
        return this.f94539f && !this.f94540g;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void finish() {
        if (this.f94540g) {
            return;
        }
        this.f94537d.clear();
        removeAllFriendlyObstructions();
        this.f94540g = true;
        getAdSessionStatePublisher().m89329f();
        C12635c.m89249c().m89253b(this);
        getAdSessionStatePublisher().mo89324b();
        this.f94538e = null;
        this.f94544k = null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m89212g() {
        return this.f94540g;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public String getAdSessionId() {
        return this.f94541h;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f94538e;
    }

    /* JADX INFO: renamed from: h */
    public boolean m89213h() {
        return this.f94535b.isNativeImpressionOwner();
    }

    /* JADX INFO: renamed from: i */
    public boolean m89214i() {
        return this.f94535b.isNativeMediaEventsOwner();
    }

    /* JADX INFO: renamed from: j */
    public boolean m89215j() {
        return this.f94539f;
    }

    /* JADX INFO: renamed from: k */
    void m89216k() {
        m89202a();
        getAdSessionStatePublisher().m89330g();
        this.f94542i = true;
    }

    /* JADX INFO: renamed from: l */
    void m89217l() {
        m89204b();
        getAdSessionStatePublisher().m89331h();
        this.f94543j = true;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f94540g) {
            return;
        }
        C12655g.m89373a(view, "AdView is null");
        if (m89208c() == view) {
            return;
        }
        m89205b(view);
        getAdSessionStatePublisher().m89309a();
        m89203a(view);
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f94540g) {
            return;
        }
        this.f94536c.m89273b();
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f94540g) {
            return;
        }
        this.f94536c.m89274c(view);
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f94544k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void start() {
        if (this.f94539f) {
            return;
        }
        this.f94539f = true;
        C12635c.m89249c().m89254c(this);
        this.f94538e.m89310a(C12641i.m89296c().m89298b());
        this.f94538e.m89321a(C12633a.m89240a().m89244b());
        this.f94538e.mo89315a(this, this.f94534a);
    }
}
