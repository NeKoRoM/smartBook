package com.iab.omid.library.mmadbridge.adsession;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.mmadbridge.internal.C12817a;
import com.iab.omid.library.mmadbridge.internal.C12819c;
import com.iab.omid.library.mmadbridge.internal.C12821e;
import com.iab.omid.library.mmadbridge.internal.C12822f;
import com.iab.omid.library.mmadbridge.internal.C12825i;
import com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher;
import com.iab.omid.library.mmadbridge.publisher.C12832a;
import com.iab.omid.library.mmadbridge.publisher.C12833b;
import com.iab.omid.library.mmadbridge.utils.C12840g;
import com.iab.omid.library.mmadbridge.weakreference.C12855a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.adsession.a */
/* JADX INFO: loaded from: classes2.dex */
public class C12809a extends AdSession {

    /* JADX INFO: renamed from: a */
    private final AdSessionContext f95027a;

    /* JADX INFO: renamed from: b */
    private final AdSessionConfiguration f95028b;

    /* JADX INFO: renamed from: c */
    private final C12822f f95029c;

    /* JADX INFO: renamed from: d */
    private C12855a f95030d;

    /* JADX INFO: renamed from: e */
    private AdSessionStatePublisher f95031e;

    /* JADX INFO: renamed from: f */
    private boolean f95032f;

    /* JADX INFO: renamed from: g */
    private boolean f95033g;

    /* JADX INFO: renamed from: h */
    private final String f95034h;

    /* JADX INFO: renamed from: i */
    private boolean f95035i;

    /* JADX INFO: renamed from: j */
    private boolean f95036j;

    /* JADX INFO: renamed from: k */
    private PossibleObstructionListener f95037k;

    C12809a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this(adSessionConfiguration, adSessionContext, UUID.randomUUID().toString());
    }

    C12809a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext, String str) {
        this.f95029c = new C12822f();
        this.f95032f = false;
        this.f95033g = false;
        this.f95028b = adSessionConfiguration;
        this.f95027a = adSessionContext;
        this.f95034h = str;
        m90125b(null);
        this.f95031e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new C12832a(str, adSessionContext.getWebView()) : new C12833b(str, adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f95031e.mo90260i();
        C12819c.m90169c().m90171a(this);
        this.f95031e.m90240a(adSessionConfiguration);
    }

    /* JADX INFO: renamed from: a */
    private void m90122a() {
        if (this.f95035i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m90123a(View view) {
        Collection<C12809a> collectionM90172b = C12819c.m90169c().m90172b();
        if (collectionM90172b == null || collectionM90172b.isEmpty()) {
            return;
        }
        for (C12809a c12809a : collectionM90172b) {
            if (c12809a != this && c12809a.m90128c() == view) {
                c12809a.f95030d.clear();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m90124b() {
        if (this.f95036j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    /* JADX INFO: renamed from: b */
    private void m90125b(View view) {
        this.f95030d = new C12855a(view);
    }

    /* JADX INFO: renamed from: a */
    public void m90126a(List<C12855a> list) {
        if (m90130e()) {
            ArrayList arrayList = new ArrayList();
            Iterator<C12855a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f95037k.onPossibleObstructionsDetected(this.f95034h, arrayList);
        }
    }

    /* JADX INFO: renamed from: a */
    void m90127a(@NonNull JSONObject jSONObject) {
        m90124b();
        getAdSessionStatePublisher().m90249a(jSONObject);
        this.f95036j = true;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        if (this.f95033g) {
            return;
        }
        this.f95029c.m90192a(view, friendlyObstructionPurpose, str);
    }

    /* JADX INFO: renamed from: c */
    public View m90128c() {
        return this.f95030d.get();
    }

    /* JADX INFO: renamed from: d */
    public List<C12821e> m90129d() {
        return this.f95029c.m90191a();
    }

    /* JADX INFO: renamed from: e */
    public boolean m90130e() {
        return this.f95037k != null;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f95033g) {
            throw new IllegalStateException("AdSession is finished");
        }
        C12840g.m90302a(errorType, "Error type is null");
        C12840g.m90304a(str, "Message is null");
        getAdSessionStatePublisher().m90241a(errorType, str);
    }

    /* JADX INFO: renamed from: f */
    public boolean m90131f() {
        return this.f95032f && !this.f95033g;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void finish() {
        if (this.f95033g) {
            return;
        }
        this.f95030d.clear();
        removeAllFriendlyObstructions();
        this.f95033g = true;
        getAdSessionStatePublisher().m90257f();
        C12819c.m90169c().m90173b(this);
        getAdSessionStatePublisher().mo90251b();
        this.f95031e = null;
        this.f95037k = null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m90132g() {
        return this.f95033g;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public String getAdSessionId() {
        return this.f95034h;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f95031e;
    }

    /* JADX INFO: renamed from: h */
    public boolean m90133h() {
        return this.f95028b.isNativeImpressionOwner();
    }

    /* JADX INFO: renamed from: i */
    public boolean m90134i() {
        return this.f95028b.isNativeMediaEventsOwner();
    }

    /* JADX INFO: renamed from: j */
    public boolean m90135j() {
        return this.f95032f;
    }

    /* JADX INFO: renamed from: k */
    void m90136k() {
        m90122a();
        getAdSessionStatePublisher().m90258g();
        this.f95035i = true;
    }

    /* JADX INFO: renamed from: l */
    void m90137l() {
        m90124b();
        getAdSessionStatePublisher().m90259h();
        this.f95036j = true;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f95033g) {
            return;
        }
        C12840g.m90302a(view, "AdView is null");
        if (m90128c() == view) {
            return;
        }
        m90125b(view);
        getAdSessionStatePublisher().m90236a();
        m90123a(view);
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f95033g) {
            return;
        }
        this.f95029c.m90193b();
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f95033g) {
            return;
        }
        this.f95029c.m90194c(view);
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f95037k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void start() {
        if (this.f95032f) {
            return;
        }
        this.f95032f = true;
        C12819c.m90169c().m90174c(this);
        this.f95031e.m90237a(C12825i.m90217c().m90219b());
        this.f95031e.m90248a(C12817a.m90160a().m90164b());
        this.f95031e.mo90242a(this, this.f95027a);
    }
}
