package com.p346my.target;

import android.content.Context;
import com.p346my.target.common.MyTargetPrivacy;
import com.p346my.target.mediation.AdNetworkConfig;
import com.p346my.target.mediation.MediationAdConfig;
import com.p346my.target.mediation.MediationAdapter;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.k5 */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC17876k5 {

    /* JADX INFO: renamed from: a */
    public final C17853j f128373a;

    /* JADX INFO: renamed from: b */
    public final C18024s5.a f128374b;

    /* JADX INFO: renamed from: c */
    public final C17842i5 f128375c;

    /* JADX INFO: renamed from: d */
    public MediationAdapter f128376d;

    /* JADX INFO: renamed from: e */
    public WeakReference f128377e;

    /* JADX INFO: renamed from: f */
    public C18124y8 f128378f;

    /* JADX INFO: renamed from: g */
    public b f128379g;

    /* JADX INFO: renamed from: h */
    public String f128380h;

    /* JADX INFO: renamed from: i */
    public C18024s5 f128381i;

    /* JADX INFO: renamed from: j */
    public float f128382j;

    /* JADX INFO: renamed from: com.my.target.k5$a */
    /* JADX INFO: loaded from: classes2.dex */
    public static class a implements MediationAdConfig {

        /* JADX INFO: renamed from: a */
        public final String f128383a;

        /* JADX INFO: renamed from: b */
        public final String f128384b;

        /* JADX INFO: renamed from: c */
        public final int f128385c;

        /* JADX INFO: renamed from: d */
        public final int f128386d;

        /* JADX INFO: renamed from: e */
        public final Map f128387e;

        /* JADX INFO: renamed from: f */
        public final MyTargetPrivacy f128388f;

        /* JADX INFO: renamed from: g */
        public final AdNetworkConfig f128389g;

        public a(String str, String str2, Map map, int i3, int i4, MyTargetPrivacy myTargetPrivacy, AdNetworkConfig adNetworkConfig) {
            this.f128383a = str;
            this.f128384b = str2;
            this.f128387e = map;
            this.f128386d = i3;
            this.f128385c = i4;
            this.f128388f = myTargetPrivacy;
            this.f128389g = adNetworkConfig;
        }

        /* JADX INFO: renamed from: a */
        public static a m117129a(String str, String str2, Map map, int i3, int i4, MyTargetPrivacy myTargetPrivacy, AdNetworkConfig adNetworkConfig) {
            return new a(str, str2, map, i3, i4, myTargetPrivacy, adNetworkConfig);
        }

        @Override // com.p346my.target.mediation.MediationAdConfig
        public AdNetworkConfig getAdNetworkConfig() {
            return this.f128389g;
        }

        @Override // com.p346my.target.mediation.MediationAdConfig
        public int getAge() {
            return this.f128386d;
        }

        @Override // com.p346my.target.mediation.MediationAdConfig
        public int getGender() {
            return this.f128385c;
        }

        @Override // com.p346my.target.mediation.MediationAdConfig
        public String getPayload() {
            return this.f128384b;
        }

        @Override // com.p346my.target.mediation.MediationAdConfig
        public String getPlacementId() {
            return this.f128383a;
        }

        @Override // com.p346my.target.mediation.MediationAdConfig
        public MyTargetPrivacy getPrivacy() {
            return this.f128388f;
        }

        @Override // com.p346my.target.mediation.MediationAdConfig
        public Map getServerParams() {
            return this.f128387e;
        }

        @Override // com.p346my.target.mediation.MediationAdConfig
        public boolean isUserAgeRestricted() {
            return this.f128388f.userAgeRestricted;
        }

        @Override // com.p346my.target.mediation.MediationAdConfig
        public boolean isUserConsent() {
            Boolean bool = this.f128388f.userConsent;
            if (bool != null) {
                return bool.booleanValue();
            }
            return true;
        }

        @Override // com.p346my.target.mediation.MediationAdConfig
        public boolean isUserConsentSpecified() {
            return this.f128388f.userConsent != null;
        }
    }

    /* JADX INFO: renamed from: com.my.target.k5$b */
    public final class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final C17859j5 f128390a;

        public b(C17859j5 c17859j5) {
            this.f128390a = c17859j5;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC17864ja.m117087a("MediationEngine: Timeout for " + this.f128390a.m117063b() + " ad network");
            Context contextM117127h = AbstractC17876k5.this.m117127h();
            if (contextM117127h != null) {
                AbstractC17876k5.this.m117118a(this.f128390a, "networkTimeout", contextM117127h);
            }
            AbstractC17876k5.this.m117119a(this.f128390a, false);
        }
    }

    public AbstractC17876k5(C17842i5 c17842i5, C17853j c17853j, C18024s5.a aVar) {
        this.f128375c = c17842i5;
        this.f128373a = c17853j;
        this.f128374b = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final MediationAdapter m117116a(C17859j5 c17859j5) {
        return "myTarget".equals(c17859j5.m117063b()) ? mo117126g() : m117117a(c17859j5.m117057a());
    }

    /* JADX INFO: renamed from: a */
    public final MediationAdapter m117117a(String str) {
        try {
            return (MediationAdapter) Class.forName(str).getConstructor(null).newInstance(null);
        } catch (Throwable th) {
            AbstractC17864ja.m117088b("MediationEngine: Error – " + th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m117118a(C17859j5 c17859j5, String str, Context context) {
        C17779ea.m116730a(c17859j5.m117069h().m116690b(str), context);
    }

    /* JADX INFO: renamed from: a */
    public void m117119a(C17859j5 c17859j5, boolean z2) {
        b bVar = this.f128379g;
        if (bVar == null || bVar.f128390a != c17859j5) {
            return;
        }
        Context contextM117127h = m117127h();
        C18024s5 c18024s5 = this.f128381i;
        if (c18024s5 != null && contextM117127h != null) {
            c18024s5.m117901b();
            this.f128381i.m117903b(contextM117127h);
        }
        C18124y8 c18124y8 = this.f128378f;
        if (c18124y8 != null) {
            c18124y8.m118365b(this.f128379g);
            this.f128378f.close();
            this.f128378f = null;
        }
        this.f128379g = null;
        if (!z2) {
            m117128i();
            return;
        }
        this.f128380h = c17859j5.m117063b();
        this.f128382j = c17859j5.m117067f();
        if (contextM117127h != null) {
            m117118a(c17859j5, "networkFilled", contextM117127h);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo117120a(MediationAdapter mediationAdapter, C17859j5 c17859j5, Context context);

    /* JADX INFO: renamed from: a */
    public abstract boolean mo117121a(MediationAdapter mediationAdapter);

    /* JADX INFO: renamed from: b */
    public String m117122b() {
        return this.f128380h;
    }

    /* JADX INFO: renamed from: b */
    public void m117123b(Context context) {
        this.f128377e = new WeakReference(context);
        m117128i();
    }

    /* JADX INFO: renamed from: c */
    public float m117124c() {
        return this.f128382j;
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo117125f();

    /* JADX INFO: renamed from: g */
    public abstract MediationAdapter mo117126g();

    /* JADX INFO: renamed from: h */
    public Context m117127h() {
        WeakReference weakReference = this.f128377e;
        if (weakReference == null) {
            return null;
        }
        return (Context) weakReference.get();
    }

    /* JADX INFO: renamed from: i */
    public final void m117128i() {
        MediationAdapter mediationAdapter = this.f128376d;
        if (mediationAdapter != null) {
            try {
                mediationAdapter.destroy();
            } catch (Throwable th) {
                AbstractC17864ja.m117088b("MediationEngine: Error - " + th);
            }
            this.f128376d = null;
        }
        Context contextM117127h = m117127h();
        if (contextM117127h == null) {
            AbstractC17864ja.m117088b("MediationEngine: Can't configure next ad network, context is null");
            return;
        }
        C17859j5 c17859j5M116994d = this.f128375c.m116994d();
        if (c17859j5M116994d == null) {
            AbstractC17864ja.m117087a("MediationEngine: No ad networks available");
            mo117125f();
            return;
        }
        AbstractC17864ja.m117087a("MediationEngine: Prepare adapter for " + c17859j5M116994d.m117063b() + " ad network");
        MediationAdapter mediationAdapterM117116a = m117116a(c17859j5M116994d);
        this.f128376d = mediationAdapterM117116a;
        if (mediationAdapterM117116a == null || !mo117121a(mediationAdapterM117116a)) {
            AbstractC17864ja.m117088b("MediationEngine: Can't create adapter, class " + c17859j5M116994d.m117057a() + " not found or invalid");
            m117118a(c17859j5M116994d, "networkAdapterInvalid", contextM117127h);
            m117128i();
            return;
        }
        AbstractC17864ja.m117087a("MediationEngine: Adapter created");
        this.f128381i = this.f128374b.m117905a(c17859j5M116994d.m117063b(), c17859j5M116994d.m117067f());
        C18124y8 c18124y8 = this.f128378f;
        if (c18124y8 != null) {
            c18124y8.close();
        }
        int iM117070i = c17859j5M116994d.m117070i();
        if (iM117070i > 0) {
            this.f128379g = new b(c17859j5M116994d);
            C18124y8 c18124y8M118361a = C18124y8.m118361a(iM117070i);
            this.f128378f = c18124y8M118361a;
            c18124y8M118361a.m118363a(this.f128379g);
        } else {
            this.f128379g = null;
        }
        m117118a(c17859j5M116994d, "networkRequested", contextM117127h);
        mo117120a(this.f128376d, c17859j5M116994d, contextM117127h);
    }
}
