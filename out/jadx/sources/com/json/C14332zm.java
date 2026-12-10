package com.json;

import android.content.Context;
import android.text.TextUtils;
import com.iab.omid.library.ironsrc.Omid;
import com.iab.omid.library.ironsrc.adsession.AdEvents;
import com.iab.omid.library.ironsrc.adsession.AdSession;
import com.iab.omid.library.ironsrc.adsession.AdSessionConfiguration;
import com.iab.omid.library.ironsrc.adsession.AdSessionContext;
import com.iab.omid.library.ironsrc.adsession.CreativeType;
import com.iab.omid.library.ironsrc.adsession.ImpressionType;
import com.iab.omid.library.ironsrc.adsession.Owner;
import com.iab.omid.library.ironsrc.adsession.Partner;
import com.json.sdk.utils.SDKUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.zm */
/* JADX INFO: loaded from: classes7.dex */
public class C14332zm {

    /* JADX INFO: renamed from: d */
    public static final String f104888d = "Ironsrc";

    /* JADX INFO: renamed from: e */
    public static final String f104889e = "7";

    /* JADX INFO: renamed from: f */
    public static final String f104890f = Omid.getVersion();

    /* JADX INFO: renamed from: g */
    public static final String f104891g = "omidVersion";

    /* JADX INFO: renamed from: h */
    public static final String f104892h = "omidPartnerName";

    /* JADX INFO: renamed from: i */
    public static final String f104893i = "omidPartnerVersion";

    /* JADX INFO: renamed from: j */
    public static final String f104894j = "omidActiveAdSessions";

    /* JADX INFO: renamed from: k */
    private static final String f104895k = "Invalid OMID impressionOwner";

    /* JADX INFO: renamed from: l */
    private static final String f104896l = "Invalid OMID videoEventsOwner";

    /* JADX INFO: renamed from: m */
    private static final String f104897m = "Missing OMID impressionOwner";

    /* JADX INFO: renamed from: n */
    private static final String f104898n = "Missing OMID videoEventsOwner";

    /* JADX INFO: renamed from: o */
    private static final String f104899o = "OMID has not been activated";

    /* JADX INFO: renamed from: p */
    private static final String f104900p = "Missing OMID creativeType";

    /* JADX INFO: renamed from: q */
    private static final String f104901q = "Missing adview id in OMID params";

    /* JADX INFO: renamed from: r */
    private static final String f104902r = "No adview found with the provided adViewId";

    /* JADX INFO: renamed from: s */
    private static final String f104903s = "OMID Session has already started";

    /* JADX INFO: renamed from: t */
    private static final String f104904t = "OMID Session has not started";

    /* JADX INFO: renamed from: a */
    private final Partner f104905a = Partner.createPartner(f104888d, f104889e);

    /* JADX INFO: renamed from: c */
    private boolean f104907c = false;

    /* JADX INFO: renamed from: b */
    private final HashMap<String, AdSession> f104906b = new HashMap<>();

    /* JADX INFO: renamed from: com.ironsource.zm$a */
    /* JADX INFO: loaded from: classes9.dex */
    static class a {

        /* JADX INFO: renamed from: i */
        private static final String f104908i = "isolateVerificationScripts";

        /* JADX INFO: renamed from: j */
        private static final String f104909j = "impressionOwner";

        /* JADX INFO: renamed from: k */
        private static final String f104910k = "videoEventsOwner";

        /* JADX INFO: renamed from: l */
        private static final String f104911l = "customReferenceData";

        /* JADX INFO: renamed from: m */
        private static final String f104912m = "creativeType";

        /* JADX INFO: renamed from: n */
        private static final String f104913n = "impressionType";

        /* JADX INFO: renamed from: o */
        public static final String f104914o = "adViewId";

        /* JADX INFO: renamed from: a */
        public boolean f104915a;

        /* JADX INFO: renamed from: b */
        public Owner f104916b;

        /* JADX INFO: renamed from: c */
        public Owner f104917c;

        /* JADX INFO: renamed from: d */
        public String f104918d;

        /* JADX INFO: renamed from: e */
        public ImpressionType f104919e;

        /* JADX INFO: renamed from: f */
        public CreativeType f104920f;

        /* JADX INFO: renamed from: g */
        public String f104921g;

        /* JADX INFO: renamed from: h */
        public Owner f104922h;

        /* JADX INFO: renamed from: a */
        public static a m99198a(JSONObject jSONObject) throws IllegalArgumentException {
            a aVar = new a();
            aVar.f104915a = jSONObject.optBoolean("isolateVerificationScripts", false);
            String strOptString = jSONObject.optString("impressionOwner", "");
            if (TextUtils.isEmpty(strOptString)) {
                throw new IllegalArgumentException(C14332zm.f104897m);
            }
            try {
                aVar.f104916b = Owner.valueOf(strOptString.toUpperCase(Locale.getDefault()));
                String strOptString2 = jSONObject.optString("videoEventsOwner", "");
                if (TextUtils.isEmpty(strOptString)) {
                    throw new IllegalArgumentException(C14332zm.f104898n);
                }
                try {
                    aVar.f104917c = Owner.valueOf(strOptString2.toUpperCase(Locale.getDefault()));
                    aVar.f104918d = jSONObject.optString("customReferenceData", "");
                    aVar.f104920f = m99199b(jSONObject);
                    aVar.f104919e = m99200c(jSONObject);
                    aVar.f104921g = m99202e(jSONObject);
                    aVar.f104922h = m99201d(jSONObject);
                    return aVar;
                } catch (IllegalArgumentException e3) {
                    C13582i9.m95343d().m95345a(e3);
                    throw new IllegalArgumentException("Invalid OMID videoEventsOwner " + strOptString2);
                }
            } catch (IllegalArgumentException e4) {
                C13582i9.m95343d().m95345a(e4);
                throw new IllegalArgumentException("Invalid OMID impressionOwner " + strOptString);
            }
        }

        /* JADX INFO: renamed from: b */
        private static CreativeType m99199b(JSONObject jSONObject) throws IllegalArgumentException {
            String strOptString = jSONObject.optString("creativeType", "");
            if (TextUtils.isEmpty(strOptString)) {
                throw new IllegalArgumentException(C14332zm.f104900p + strOptString);
            }
            for (CreativeType creativeType : CreativeType.values()) {
                if (strOptString.equalsIgnoreCase(creativeType.toString())) {
                    return creativeType;
                }
            }
            throw new IllegalArgumentException(C14332zm.f104900p + strOptString);
        }

        /* JADX INFO: renamed from: c */
        private static ImpressionType m99200c(JSONObject jSONObject) throws IllegalArgumentException {
            String strOptString = jSONObject.optString("impressionType", "");
            if (TextUtils.isEmpty(strOptString)) {
                throw new IllegalArgumentException(C14332zm.f104900p + strOptString);
            }
            for (ImpressionType impressionType : ImpressionType.values()) {
                if (strOptString.equalsIgnoreCase(impressionType.toString())) {
                    return impressionType;
                }
            }
            throw new IllegalArgumentException(C14332zm.f104900p + strOptString);
        }

        /* JADX INFO: renamed from: d */
        private static Owner m99201d(JSONObject jSONObject) throws IllegalArgumentException {
            String strOptString = jSONObject.optString("videoEventsOwner", "");
            Owner owner = Owner.NONE;
            try {
                return Owner.valueOf(strOptString.toUpperCase(Locale.getDefault()));
            } catch (IllegalArgumentException e3) {
                C13582i9.m95343d().m95345a(e3);
                return owner;
            }
        }

        /* JADX INFO: renamed from: e */
        private static String m99202e(JSONObject jSONObject) throws IllegalArgumentException {
            String strOptString = jSONObject.optString("adViewId", "");
            if (!TextUtils.isEmpty(strOptString)) {
                return strOptString;
            }
            throw new IllegalArgumentException(C14332zm.f104901q + strOptString);
        }
    }

    /* JADX INFO: renamed from: a */
    private AdSession m99190a(a aVar, InterfaceC13552hg interfaceC13552hg) throws IllegalArgumentException {
        AdSession adSessionCreateAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(aVar.f104920f, aVar.f104919e, aVar.f104916b, aVar.f104917c, aVar.f104915a), AdSessionContext.createHtmlAdSessionContext(this.f104905a, interfaceC13552hg.getPresentingView(), null, aVar.f104918d));
        adSessionCreateAdSession.registerAdView(interfaceC13552hg.getPresentingView());
        return adSessionCreateAdSession;
    }

    /* JADX INFO: renamed from: a */
    private void m99191a(JSONObject jSONObject) throws IllegalStateException {
        if (!this.f104907c) {
            throw new IllegalStateException(f104899o);
        }
        if (jSONObject == null) {
            throw new IllegalStateException(f104904t);
        }
    }

    /* JADX INFO: renamed from: a */
    public C14224wp m99192a() {
        C14224wp c14224wp = new C14224wp();
        c14224wp.m98795b(f104891g, SDKUtils.encodeString(f104890f));
        c14224wp.m98795b(f104892h, SDKUtils.encodeString(f104888d));
        c14224wp.m98795b(f104893i, SDKUtils.encodeString(f104889e));
        c14224wp.m98795b(f104894j, SDKUtils.encodeString(Arrays.toString(this.f104906b.keySet().toArray())));
        return c14224wp;
    }

    /* JADX INFO: renamed from: a */
    public void m99193a(Context context) throws IllegalArgumentException {
        if (this.f104907c) {
            return;
        }
        Omid.activate(context);
        this.f104907c = true;
    }

    /* JADX INFO: renamed from: a */
    public void m99194a(a aVar) throws IllegalStateException, IllegalArgumentException {
        if (!this.f104907c) {
            throw new IllegalStateException(f104899o);
        }
        if (TextUtils.isEmpty(aVar.f104921g)) {
            throw new IllegalStateException(f104901q);
        }
        String str = aVar.f104921g;
        if (this.f104906b.containsKey(str)) {
            throw new IllegalStateException(f104903s);
        }
        InterfaceC13552hg interfaceC13552hgMo97429a = C13910pf.m97425a().mo97429a(str);
        if (interfaceC13552hgMo97429a == null) {
            throw new IllegalStateException(f104902r);
        }
        AdSession adSessionM99190a = m99190a(aVar, interfaceC13552hgMo97429a);
        adSessionM99190a.start();
        this.f104906b.put(str, adSessionM99190a);
    }

    /* JADX INFO: renamed from: b */
    public void m99195b(JSONObject jSONObject) throws IllegalStateException {
        m99191a(jSONObject);
        String strOptString = jSONObject.optString("adViewId");
        AdSession adSession = this.f104906b.get(strOptString);
        if (adSession == null) {
            throw new IllegalStateException(f104904t);
        }
        adSession.finish();
        this.f104906b.remove(strOptString);
    }

    /* JADX INFO: renamed from: c */
    public void m99196c(JSONObject jSONObject) throws IllegalStateException, IllegalArgumentException {
        m99191a(jSONObject);
        AdSession adSession = this.f104906b.get(jSONObject.optString("adViewId"));
        if (adSession == null) {
            throw new IllegalStateException(f104904t);
        }
        AdEvents adEventsCreateAdEvents = AdEvents.createAdEvents(adSession);
        if (jSONObject.optBoolean("signalLoaded")) {
            adEventsCreateAdEvents.loaded();
        }
        adEventsCreateAdEvents.impressionOccurred();
    }

    /* JADX INFO: renamed from: d */
    public void m99197d(JSONObject jSONObject) throws IllegalStateException, IllegalArgumentException {
        m99194a(a.m99198a(jSONObject));
    }
}
