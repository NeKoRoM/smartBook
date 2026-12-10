package com.iab.omid.library.bytedance2.adsession;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.bytedance2.internal.C12681a;
import com.iab.omid.library.bytedance2.internal.C12683c;
import com.iab.omid.library.bytedance2.internal.C12685e;
import com.iab.omid.library.bytedance2.internal.C12688h;
import com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher;
import com.iab.omid.library.bytedance2.publisher.C12694a;
import com.iab.omid.library.bytedance2.publisher.C12695b;
import com.iab.omid.library.bytedance2.utils.C12702g;
import com.iab.omid.library.bytedance2.weakreference.C12716a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.adsession.a */
/* JADX INFO: loaded from: classes11.dex */
public class C12673a extends AdSession {

    /* JADX INFO: renamed from: l */
    private static final Pattern f94663l = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* JADX INFO: renamed from: a */
    private final AdSessionContext f94664a;

    /* JADX INFO: renamed from: b */
    private final AdSessionConfiguration f94665b;

    /* JADX INFO: renamed from: d */
    private C12716a f94667d;

    /* JADX INFO: renamed from: e */
    private AdSessionStatePublisher f94668e;

    /* JADX INFO: renamed from: i */
    private boolean f94672i;

    /* JADX INFO: renamed from: j */
    private boolean f94673j;

    /* JADX INFO: renamed from: k */
    private PossibleObstructionListener f94674k;

    /* JADX INFO: renamed from: c */
    private final List<C12685e> f94666c = new ArrayList();

    /* JADX INFO: renamed from: f */
    private boolean f94669f = false;

    /* JADX INFO: renamed from: g */
    private boolean f94670g = false;

    /* JADX INFO: renamed from: h */
    private final String f94671h = UUID.randomUUID().toString();

    C12673a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this.f94665b = adSessionConfiguration;
        this.f94664a = adSessionContext;
        m89449d(null);
        this.f94668e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new C12694a(adSessionContext.getWebView()) : new C12695b(adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f94668e.mo89570i();
        C12683c.m89493c().m89495a(this);
        this.f94668e.m89551a(adSessionConfiguration);
    }

    /* JADX INFO: renamed from: a */
    private void m89443a() {
        if (this.f94672i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m89444a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("FriendlyObstruction is null");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m89445a(String str) {
        if (str != null) {
            if (str.length() > 50) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
            }
            if (!f94663l.matcher(str).matches()) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private C12685e m89446b(View view) {
        for (C12685e c12685e : this.f94666c) {
            if (c12685e.m89510c().get() == view) {
                return c12685e;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private void m89447b() {
        if (this.f94673j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    /* JADX INFO: renamed from: c */
    private void m89448c(View view) {
        Collection<C12673a> collectionM89496b = C12683c.m89493c().m89496b();
        if (collectionM89496b == null || collectionM89496b.isEmpty()) {
            return;
        }
        for (C12673a c12673a : collectionM89496b) {
            if (c12673a != this && c12673a.m89452c() == view) {
                c12673a.f94667d.clear();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m89449d(View view) {
        this.f94667d = new C12716a(view);
    }

    /* JADX INFO: renamed from: a */
    public void m89450a(List<C12716a> list) {
        if (m89454e()) {
            ArrayList arrayList = new ArrayList();
            Iterator<C12716a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f94674k.onPossibleObstructionsDetected(this.f94671h, arrayList);
        }
    }

    /* JADX INFO: renamed from: a */
    void m89451a(@NonNull JSONObject jSONObject) {
        m89447b();
        getAdSessionStatePublisher().m89560a(jSONObject);
        this.f94673j = true;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        if (this.f94670g) {
            return;
        }
        m89444a(view);
        m89445a(str);
        if (m89446b(view) == null) {
            this.f94666c.add(new C12685e(view, friendlyObstructionPurpose, str));
        }
    }

    /* JADX INFO: renamed from: c */
    public View m89452c() {
        return this.f94667d.get();
    }

    /* JADX INFO: renamed from: d */
    public List<C12685e> m89453d() {
        return this.f94666c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m89454e() {
        return this.f94674k != null;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f94670g) {
            throw new IllegalStateException("AdSession is finished");
        }
        C12702g.m89610a(errorType, "Error type is null");
        C12702g.m89612a(str, "Message is null");
        getAdSessionStatePublisher().m89552a(errorType, str);
    }

    /* JADX INFO: renamed from: f */
    public boolean m89455f() {
        return this.f94669f && !this.f94670g;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void finish() {
        if (this.f94670g) {
            return;
        }
        this.f94667d.clear();
        removeAllFriendlyObstructions();
        this.f94670g = true;
        getAdSessionStatePublisher().m89567f();
        C12683c.m89493c().m89497b(this);
        getAdSessionStatePublisher().mo89562b();
        this.f94668e = null;
        this.f94674k = null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m89456g() {
        return this.f94670g;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public String getAdSessionId() {
        return this.f94671h;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f94668e;
    }

    /* JADX INFO: renamed from: h */
    public boolean m89457h() {
        return this.f94665b.isNativeImpressionOwner();
    }

    /* JADX INFO: renamed from: i */
    public boolean m89458i() {
        return this.f94665b.isNativeMediaEventsOwner();
    }

    /* JADX INFO: renamed from: j */
    public boolean m89459j() {
        return this.f94669f;
    }

    /* JADX INFO: renamed from: k */
    void m89460k() {
        m89443a();
        getAdSessionStatePublisher().m89568g();
        this.f94672i = true;
    }

    /* JADX INFO: renamed from: l */
    void m89461l() {
        m89447b();
        getAdSessionStatePublisher().m89569h();
        this.f94673j = true;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f94670g) {
            return;
        }
        C12702g.m89610a(view, "AdView is null");
        if (m89452c() == view) {
            return;
        }
        m89449d(view);
        getAdSessionStatePublisher().m89547a();
        m89448c(view);
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f94670g) {
            return;
        }
        this.f94666c.clear();
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f94670g) {
            return;
        }
        m89444a(view);
        C12685e c12685eM89446b = m89446b(view);
        if (c12685eM89446b != null) {
            this.f94666c.remove(c12685eM89446b);
        }
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f94674k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void start() {
        if (this.f94669f) {
            return;
        }
        this.f94669f = true;
        C12683c.m89493c().m89498c(this);
        this.f94668e.m89548a(C12688h.m89534c().m89536b());
        this.f94668e.m89559a(C12681a.m89484a().m89488b());
        this.f94668e.mo89553a(this, this.f94664a);
    }
}
