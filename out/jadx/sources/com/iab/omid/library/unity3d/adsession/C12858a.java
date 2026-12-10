package com.iab.omid.library.unity3d.adsession;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.unity3d.internal.C12866a;
import com.iab.omid.library.unity3d.internal.C12868c;
import com.iab.omid.library.unity3d.internal.C12870e;
import com.iab.omid.library.unity3d.internal.C12873h;
import com.iab.omid.library.unity3d.publisher.AdSessionStatePublisher;
import com.iab.omid.library.unity3d.publisher.C12879a;
import com.iab.omid.library.unity3d.publisher.C12880b;
import com.iab.omid.library.unity3d.utils.C12887g;
import com.iab.omid.library.unity3d.weakreference.C12901a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.adsession.a */
/* JADX INFO: loaded from: classes6.dex */
public class C12858a extends AdSession {

    /* JADX INFO: renamed from: l */
    private static final Pattern f95162l = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* JADX INFO: renamed from: a */
    private final AdSessionContext f95163a;

    /* JADX INFO: renamed from: b */
    private final AdSessionConfiguration f95164b;

    /* JADX INFO: renamed from: d */
    private C12901a f95166d;

    /* JADX INFO: renamed from: e */
    private AdSessionStatePublisher f95167e;

    /* JADX INFO: renamed from: h */
    private final String f95170h;

    /* JADX INFO: renamed from: i */
    private boolean f95171i;

    /* JADX INFO: renamed from: j */
    private boolean f95172j;

    /* JADX INFO: renamed from: k */
    private PossibleObstructionListener f95173k;

    /* JADX INFO: renamed from: c */
    private final List<C12870e> f95165c = new ArrayList();

    /* JADX INFO: renamed from: f */
    private boolean f95168f = false;

    /* JADX INFO: renamed from: g */
    private boolean f95169g = false;

    C12858a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this.f95164b = adSessionConfiguration;
        this.f95163a = adSessionContext;
        String string = UUID.randomUUID().toString();
        this.f95170h = string;
        m90381d(null);
        this.f95167e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new C12879a(string, adSessionContext.getWebView()) : new C12880b(string, adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f95167e.mo90501i();
        C12868c.m90425c().m90427a(this);
        this.f95167e.m90482a(adSessionConfiguration);
    }

    /* JADX INFO: renamed from: a */
    private void m90375a() {
        if (this.f95171i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m90376a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("FriendlyObstruction is null");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m90377a(String str) {
        if (str != null) {
            if (str.length() > 50) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
            }
            if (!f95162l.matcher(str).matches()) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private C12870e m90378b(View view) {
        for (C12870e c12870e : this.f95165c) {
            if (c12870e.m90442c().get() == view) {
                return c12870e;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private void m90379b() {
        if (this.f95172j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    /* JADX INFO: renamed from: c */
    private void m90380c(View view) {
        Collection<C12858a> collectionM90428b = C12868c.m90425c().m90428b();
        if (collectionM90428b == null || collectionM90428b.isEmpty()) {
            return;
        }
        for (C12858a c12858a : collectionM90428b) {
            if (c12858a != this && c12858a.m90384c() == view) {
                c12858a.f95166d.clear();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m90381d(View view) {
        this.f95166d = new C12901a(view);
    }

    /* JADX INFO: renamed from: a */
    public void m90382a(List<C12901a> list) {
        if (m90386e()) {
            ArrayList arrayList = new ArrayList();
            Iterator<C12901a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f95173k.onPossibleObstructionsDetected(this.f95170h, arrayList);
        }
    }

    /* JADX INFO: renamed from: a */
    void m90383a(@NonNull JSONObject jSONObject) {
        m90379b();
        getAdSessionStatePublisher().m90491a(jSONObject);
        this.f95172j = true;
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        if (this.f95169g) {
            return;
        }
        m90376a(view);
        m90377a(str);
        if (m90378b(view) == null) {
            this.f95165c.add(new C12870e(view, friendlyObstructionPurpose, str));
        }
    }

    /* JADX INFO: renamed from: c */
    public View m90384c() {
        return this.f95166d.get();
    }

    /* JADX INFO: renamed from: d */
    public List<C12870e> m90385d() {
        return this.f95165c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m90386e() {
        return this.f95173k != null;
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f95169g) {
            throw new IllegalStateException("AdSession is finished");
        }
        C12887g.m90541a(errorType, "Error type is null");
        C12887g.m90543a(str, "Message is null");
        getAdSessionStatePublisher().m90483a(errorType, str);
    }

    /* JADX INFO: renamed from: f */
    public boolean m90387f() {
        return this.f95168f && !this.f95169g;
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public void finish() {
        if (this.f95169g) {
            return;
        }
        this.f95166d.clear();
        removeAllFriendlyObstructions();
        this.f95169g = true;
        getAdSessionStatePublisher().m90498f();
        C12868c.m90425c().m90429b(this);
        getAdSessionStatePublisher().mo90493b();
        this.f95167e = null;
        this.f95173k = null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m90388g() {
        return this.f95169g;
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public String getAdSessionId() {
        return this.f95170h;
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f95167e;
    }

    /* JADX INFO: renamed from: h */
    public boolean m90389h() {
        return this.f95164b.isNativeImpressionOwner();
    }

    /* JADX INFO: renamed from: i */
    public boolean m90390i() {
        return this.f95164b.isNativeMediaEventsOwner();
    }

    /* JADX INFO: renamed from: j */
    public boolean m90391j() {
        return this.f95168f;
    }

    /* JADX INFO: renamed from: k */
    void m90392k() {
        m90375a();
        getAdSessionStatePublisher().m90499g();
        this.f95171i = true;
    }

    /* JADX INFO: renamed from: l */
    void m90393l() {
        m90379b();
        getAdSessionStatePublisher().m90500h();
        this.f95172j = true;
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f95169g) {
            return;
        }
        C12887g.m90541a(view, "AdView is null");
        if (m90384c() == view) {
            return;
        }
        m90381d(view);
        getAdSessionStatePublisher().m90478a();
        m90380c(view);
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f95169g) {
            return;
        }
        this.f95165c.clear();
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f95169g) {
            return;
        }
        m90376a(view);
        C12870e c12870eM90378b = m90378b(view);
        if (c12870eM90378b != null) {
            this.f95165c.remove(c12870eM90378b);
        }
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f95173k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public void start() {
        if (this.f95168f) {
            return;
        }
        this.f95168f = true;
        C12868c.m90425c().m90430c(this);
        this.f95167e.m90479a(C12873h.m90465c().m90467b());
        this.f95167e.m90490a(C12866a.m90416a().m90420b());
        this.f95167e.mo90484a(this, this.f95163a);
    }
}
