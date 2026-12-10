package com.iab.omid.library.corpmailru.adsession;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import com.iab.omid.library.corpmailru.p204b.C12726a;
import com.iab.omid.library.corpmailru.p204b.C12728c;
import com.iab.omid.library.corpmailru.p204b.C12731f;
import com.iab.omid.library.corpmailru.p206d.C12741e;
import com.iab.omid.library.corpmailru.p207e.C12743a;
import com.iab.omid.library.corpmailru.publisher.AdSessionStatePublisher;
import com.iab.omid.library.corpmailru.publisher.C12746a;
import com.iab.omid.library.corpmailru.publisher.C12747b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.adsession.a */
/* JADX INFO: loaded from: classes6.dex */
public class C12724a extends AdSession {

    /* JADX INFO: renamed from: a */
    private static final Pattern f94794a = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* JADX INFO: renamed from: b */
    private final AdSessionContext f94795b;

    /* JADX INFO: renamed from: c */
    private final AdSessionConfiguration f94796c;

    /* JADX INFO: renamed from: e */
    private C12743a f94798e;

    /* JADX INFO: renamed from: f */
    private AdSessionStatePublisher f94799f;

    /* JADX INFO: renamed from: j */
    private boolean f94803j;

    /* JADX INFO: renamed from: k */
    private boolean f94804k;

    /* JADX INFO: renamed from: d */
    private final List<C12728c> f94797d = new ArrayList();

    /* JADX INFO: renamed from: g */
    private boolean f94800g = false;

    /* JADX INFO: renamed from: h */
    private boolean f94801h = false;

    /* JADX INFO: renamed from: i */
    private final String f94802i = UUID.randomUUID().toString();

    public C12724a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this.f94796c = adSessionConfiguration;
        this.f94795b = adSessionContext;
        m89690c(null);
        this.f94799f = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new C12746a(adSessionContext.getWebView()) : new C12747b(adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f94799f.mo89811a();
        C12726a.m89710a().m89711a(this);
        this.f94799f.m89815a(adSessionConfiguration);
    }

    /* JADX INFO: renamed from: a */
    private C12728c m89687a(View view) {
        for (C12728c c12728c : this.f94797d) {
            if (c12728c.m89726a().get() == view) {
                return c12728c;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m89688a(String str) {
        if (str != null) {
            if (str.length() > 50 || !f94794a.matcher(str).matches()) {
                throw new IllegalArgumentException("FriendlyObstruction has improperly formatted detailed reason");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m89689b(View view) {
        if (view == null) {
            throw new IllegalArgumentException("FriendlyObstruction is null");
        }
    }

    /* JADX INFO: renamed from: c */
    private void m89690c(View view) {
        this.f94798e = new C12743a(view);
    }

    /* JADX INFO: renamed from: d */
    private void m89691d(View view) {
        Collection<C12724a> collectionM89712b = C12726a.m89710a().m89712b();
        if (collectionM89712b == null || collectionM89712b.isEmpty()) {
            return;
        }
        for (C12724a c12724a : collectionM89712b) {
            if (c12724a != this && c12724a.m89698d() == view) {
                c12724a.f94798e.clear();
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private void m89692j() {
        if (this.f94803j) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    /* JADX INFO: renamed from: k */
    private void m89693k() {
        if (this.f94804k) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    /* JADX INFO: renamed from: a */
    public List<C12728c> m89694a() {
        return this.f94797d;
    }

    /* JADX INFO: renamed from: a */
    public void m89695a(@NonNull JSONObject jSONObject) {
        m89693k();
        getAdSessionStatePublisher().m89823a(jSONObject);
        this.f94804k = true;
    }

    @Override // com.iab.omid.library.corpmailru.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        if (this.f94801h) {
            return;
        }
        m89689b(view);
        m89688a(str);
        if (m89687a(view) == null) {
            this.f94797d.add(new C12728c(view, friendlyObstructionPurpose, str));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m89696b() {
        m89692j();
        getAdSessionStatePublisher().m89831g();
        this.f94803j = true;
    }

    /* JADX INFO: renamed from: c */
    public void m89697c() {
        m89693k();
        getAdSessionStatePublisher().m89832h();
        this.f94804k = true;
    }

    /* JADX INFO: renamed from: d */
    public View m89698d() {
        return this.f94798e.get();
    }

    /* JADX INFO: renamed from: e */
    public boolean m89699e() {
        return this.f94800g && !this.f94801h;
    }

    @Override // com.iab.omid.library.corpmailru.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f94801h) {
            throw new IllegalStateException("AdSession is finished");
        }
        C12741e.m89796a(errorType, "Error type is null");
        C12741e.m89798a(str, "Message is null");
        getAdSessionStatePublisher().m89816a(errorType, str);
    }

    /* JADX INFO: renamed from: f */
    public boolean m89700f() {
        return this.f94800g;
    }

    @Override // com.iab.omid.library.corpmailru.adsession.AdSession
    public void finish() {
        if (this.f94801h) {
            return;
        }
        this.f94798e.clear();
        removeAllFriendlyObstructions();
        this.f94801h = true;
        getAdSessionStatePublisher().m89830f();
        C12726a.m89710a().m89715c(this);
        getAdSessionStatePublisher().mo89825b();
        this.f94799f = null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m89701g() {
        return this.f94801h;
    }

    @Override // com.iab.omid.library.corpmailru.adsession.AdSession
    public String getAdSessionId() {
        return this.f94802i;
    }

    @Override // com.iab.omid.library.corpmailru.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f94799f;
    }

    /* JADX INFO: renamed from: h */
    public boolean m89702h() {
        return this.f94796c.isNativeImpressionOwner();
    }

    /* JADX INFO: renamed from: i */
    public boolean m89703i() {
        return this.f94796c.isNativeMediaEventsOwner();
    }

    @Override // com.iab.omid.library.corpmailru.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f94801h) {
            return;
        }
        C12741e.m89796a(view, "AdView is null");
        if (m89698d() == view) {
            return;
        }
        m89690c(view);
        getAdSessionStatePublisher().m89833i();
        m89691d(view);
    }

    @Override // com.iab.omid.library.corpmailru.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f94801h) {
            return;
        }
        this.f94797d.clear();
    }

    @Override // com.iab.omid.library.corpmailru.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f94801h) {
            return;
        }
        m89689b(view);
        C12728c c12728cM89687a = m89687a(view);
        if (c12728cM89687a != null) {
            this.f94797d.remove(c12728cM89687a);
        }
    }

    @Override // com.iab.omid.library.corpmailru.adsession.AdSession
    public void start() {
        if (this.f94800g) {
            return;
        }
        this.f94800g = true;
        C12726a.m89710a().m89713b(this);
        this.f94799f.m89812a(C12731f.m89750a().m89755d());
        this.f94799f.mo89817a(this, this.f94795b);
    }
}
