package com.iab.omid.library.ironsrc.adsession;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.ironsrc.internal.C12769a;
import com.iab.omid.library.ironsrc.internal.C12771c;
import com.iab.omid.library.ironsrc.internal.C12773e;
import com.iab.omid.library.ironsrc.internal.C12776h;
import com.iab.omid.library.ironsrc.publisher.AdSessionStatePublisher;
import com.iab.omid.library.ironsrc.publisher.C12782a;
import com.iab.omid.library.ironsrc.publisher.C12783b;
import com.iab.omid.library.ironsrc.utils.C12790g;
import com.iab.omid.library.ironsrc.weakreference.C12804a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.adsession.a */
/* JADX INFO: loaded from: classes11.dex */
public class C12761a extends AdSession {

    /* JADX INFO: renamed from: l */
    private static final Pattern f94902l = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* JADX INFO: renamed from: a */
    private final AdSessionContext f94903a;

    /* JADX INFO: renamed from: b */
    private final AdSessionConfiguration f94904b;

    /* JADX INFO: renamed from: d */
    private C12804a f94906d;

    /* JADX INFO: renamed from: e */
    private AdSessionStatePublisher f94907e;

    /* JADX INFO: renamed from: i */
    private boolean f94911i;

    /* JADX INFO: renamed from: j */
    private boolean f94912j;

    /* JADX INFO: renamed from: k */
    private PossibleObstructionListener f94913k;

    /* JADX INFO: renamed from: c */
    private final List<C12773e> f94905c = new ArrayList();

    /* JADX INFO: renamed from: f */
    private boolean f94908f = false;

    /* JADX INFO: renamed from: g */
    private boolean f94909g = false;

    /* JADX INFO: renamed from: h */
    private final String f94910h = UUID.randomUUID().toString();

    C12761a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this.f94904b = adSessionConfiguration;
        this.f94903a = adSessionContext;
        m89893d(null);
        this.f94907e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new C12782a(adSessionContext.getWebView()) : new C12783b(adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f94907e.mo90014i();
        C12771c.m89937c().m89939a(this);
        this.f94907e.m89995a(adSessionConfiguration);
    }

    /* JADX INFO: renamed from: a */
    private void m89887a() {
        if (this.f94911i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m89888a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("FriendlyObstruction is null");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m89889a(String str) {
        if (str != null) {
            if (str.length() > 50) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
            }
            if (!f94902l.matcher(str).matches()) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private C12773e m89890b(View view) {
        for (C12773e c12773e : this.f94905c) {
            if (c12773e.m89954c().get() == view) {
                return c12773e;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private void m89891b() {
        if (this.f94912j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    /* JADX INFO: renamed from: c */
    private void m89892c(View view) {
        Collection<C12761a> collectionM89940b = C12771c.m89937c().m89940b();
        if (collectionM89940b == null || collectionM89940b.isEmpty()) {
            return;
        }
        for (C12761a c12761a : collectionM89940b) {
            if (c12761a != this && c12761a.m89896c() == view) {
                c12761a.f94906d.clear();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m89893d(View view) {
        this.f94906d = new C12804a(view);
    }

    /* JADX INFO: renamed from: a */
    public void m89894a(List<C12804a> list) {
        if (m89898e()) {
            ArrayList arrayList = new ArrayList();
            Iterator<C12804a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f94913k.onPossibleObstructionsDetected(this.f94910h, arrayList);
        }
    }

    /* JADX INFO: renamed from: a */
    void m89895a(@NonNull JSONObject jSONObject) {
        m89891b();
        getAdSessionStatePublisher().m90004a(jSONObject);
        this.f94912j = true;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        if (this.f94909g) {
            return;
        }
        m89888a(view);
        m89889a(str);
        if (m89890b(view) == null) {
            this.f94905c.add(new C12773e(view, friendlyObstructionPurpose, str));
        }
    }

    /* JADX INFO: renamed from: c */
    public View m89896c() {
        return this.f94906d.get();
    }

    /* JADX INFO: renamed from: d */
    public List<C12773e> m89897d() {
        return this.f94905c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m89898e() {
        return this.f94913k != null;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f94909g) {
            throw new IllegalStateException("AdSession is finished");
        }
        C12790g.m90054a(errorType, "Error type is null");
        C12790g.m90056a(str, "Message is null");
        getAdSessionStatePublisher().m89996a(errorType, str);
    }

    /* JADX INFO: renamed from: f */
    public boolean m89899f() {
        return this.f94908f && !this.f94909g;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void finish() {
        if (this.f94909g) {
            return;
        }
        this.f94906d.clear();
        removeAllFriendlyObstructions();
        this.f94909g = true;
        getAdSessionStatePublisher().m90011f();
        C12771c.m89937c().m89941b(this);
        getAdSessionStatePublisher().mo90006b();
        this.f94907e = null;
        this.f94913k = null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m89900g() {
        return this.f94909g;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public String getAdSessionId() {
        return this.f94910h;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f94907e;
    }

    /* JADX INFO: renamed from: h */
    public boolean m89901h() {
        return this.f94904b.isNativeImpressionOwner();
    }

    /* JADX INFO: renamed from: i */
    public boolean m89902i() {
        return this.f94904b.isNativeMediaEventsOwner();
    }

    /* JADX INFO: renamed from: j */
    public boolean m89903j() {
        return this.f94908f;
    }

    /* JADX INFO: renamed from: k */
    void m89904k() {
        m89887a();
        getAdSessionStatePublisher().m90012g();
        this.f94911i = true;
    }

    /* JADX INFO: renamed from: l */
    void m89905l() {
        m89891b();
        getAdSessionStatePublisher().m90013h();
        this.f94912j = true;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f94909g) {
            return;
        }
        C12790g.m90054a(view, "AdView is null");
        if (m89896c() == view) {
            return;
        }
        m89893d(view);
        getAdSessionStatePublisher().m89991a();
        m89892c(view);
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f94909g) {
            return;
        }
        this.f94905c.clear();
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f94909g) {
            return;
        }
        m89888a(view);
        C12773e c12773eM89890b = m89890b(view);
        if (c12773eM89890b != null) {
            this.f94905c.remove(c12773eM89890b);
        }
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f94913k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void start() {
        if (this.f94908f) {
            return;
        }
        this.f94908f = true;
        C12771c.m89937c().m89942c(this);
        this.f94907e.m89992a(C12776h.m89978c().m89980b());
        this.f94907e.m90003a(C12769a.m89928a().m89932b());
        this.f94907e.mo89997a(this, this.f94903a);
    }
}
