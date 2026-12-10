package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.zm */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC5359zm extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: h */
    private final AppLovinAdLoadListener f60933h;

    /* JADX INFO: renamed from: i */
    private final a f60934i;

    /* JADX INFO: renamed from: com.applovin.impl.zm$a */
    /* JADX INFO: loaded from: classes9.dex */
    private static final class a extends AbstractC4335eq {
        a(JSONObject jSONObject, JSONObject jSONObject2, C5018j c5018j) {
            super(jSONObject, jSONObject2, c5018j);
        }

        /* JADX INFO: renamed from: a */
        void m54521a(C4337es c4337es) {
            if (c4337es == null) {
                throw new IllegalArgumentException("No aggregated vast response specified");
            }
            this.f54288b.add(c4337es);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.zm$b */
    /* JADX INFO: loaded from: classes11.dex */
    private static final class b extends AbstractC5359zm {

        /* JADX INFO: renamed from: j */
        private final String f60935j;

        b(String str, AbstractC4335eq abstractC4335eq, AppLovinAdLoadListener appLovinAdLoadListener, C5018j c5018j) {
            super(abstractC4335eq, appLovinAdLoadListener, c5018j);
            this.f60935j = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4337es c4337esM54519b = m54519b(this.f60935j);
            if (c4337esM54519b != null) {
                m54517a(c4337esM54519b);
                return;
            }
            if (C5030n.m52216a()) {
                this.f60698c.m52230b(this.f60697b, "Unable to process XML: " + this.f60935j);
            }
            m54520c(this.f60935j);
            m54518a(EnumC4372fq.XML_PARSING);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.zm$c */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class c extends AbstractC5359zm {

        /* JADX INFO: renamed from: j */
        private final JSONObject f60936j;

        c(AbstractC4335eq abstractC4335eq, AppLovinAdLoadListener appLovinAdLoadListener, C5018j c5018j) {
            super(abstractC4335eq, appLovinAdLoadListener, c5018j);
            this.f60936j = abstractC4335eq.m47688b();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Processing SDK JSON response...");
            }
            String string = JsonUtils.getString(this.f60936j, "xml", null);
            if (!StringUtils.isValidString(string)) {
                if (C5030n.m52216a()) {
                    this.f60698c.m52230b(this.f60697b, "No VAST response received.");
                }
                m54518a(EnumC4372fq.NO_WRAPPER_RESPONSE);
                return;
            }
            if (string.length() >= ((Integer) this.f60696a.m52027a(C5097sj.f58763F4)).intValue()) {
                if (C5030n.m52216a()) {
                    this.f60698c.m52230b(this.f60697b, "VAST response is over max length");
                }
                m54518a(EnumC4372fq.XML_PARSING);
                return;
            }
            C4337es c4337esM54519b = m54519b(string);
            if (c4337esM54519b != null) {
                m54517a(c4337esM54519b);
                return;
            }
            if (C5030n.m52216a()) {
                this.f60698c.m52230b(this.f60697b, "Unable to process XML: " + string);
            }
            m54520c(string);
            m54518a(EnumC4372fq.XML_PARSING);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.zm$d */
    /* JADX INFO: loaded from: classes9.dex */
    private static final class d extends AbstractC5359zm {

        /* JADX INFO: renamed from: j */
        private final C4337es f60937j;

        d(C4337es c4337es, AbstractC4335eq abstractC4335eq, AppLovinAdLoadListener appLovinAdLoadListener, C5018j c5018j) {
            super(abstractC4335eq, appLovinAdLoadListener, c5018j);
            if (c4337es == null) {
                throw new IllegalArgumentException("No response specified.");
            }
            if (abstractC4335eq == null) {
                throw new IllegalArgumentException("No context specified.");
            }
            if (appLovinAdLoadListener == null) {
                throw new IllegalArgumentException("No callback specified.");
            }
            this.f60937j = c4337es;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Processing VAST Wrapper response...");
            }
            m54517a(this.f60937j);
        }
    }

    AbstractC5359zm(AbstractC4335eq abstractC4335eq, AppLovinAdLoadListener appLovinAdLoadListener, C5018j c5018j) {
        super("TaskProcessVastResponse", c5018j);
        if (abstractC4335eq == null) {
            throw new IllegalArgumentException("No context specified.");
        }
        this.f60933h = appLovinAdLoadListener;
        this.f60934i = (a) abstractC4335eq;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC5359zm m54514a(C4337es c4337es, AbstractC4335eq abstractC4335eq, AppLovinAdLoadListener appLovinAdLoadListener, C5018j c5018j) {
        return new d(c4337es, abstractC4335eq, appLovinAdLoadListener, c5018j);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC5359zm m54515a(String str, JSONObject jSONObject, JSONObject jSONObject2, AppLovinAdLoadListener appLovinAdLoadListener, C5018j c5018j) {
        return new b(str, new a(jSONObject, jSONObject2, c5018j), appLovinAdLoadListener, c5018j);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC5359zm m54516a(JSONObject jSONObject, JSONObject jSONObject2, AppLovinAdLoadListener appLovinAdLoadListener, C5018j c5018j) {
        return new c(new a(jSONObject, jSONObject2, c5018j), appLovinAdLoadListener, c5018j);
    }

    /* JADX INFO: renamed from: a */
    void m54517a(C4337es c4337es) {
        int iM47690d = this.f60934i.m47690d();
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Finished parsing XML at depth " + iM47690d);
        }
        this.f60934i.m54521a(c4337es);
        if (!AbstractC4731mq.m50181b(c4337es)) {
            if (!AbstractC4731mq.m50178a(c4337es)) {
                if (C5030n.m52216a()) {
                    this.f60698c.m52230b(this.f60697b, "VAST response is an error");
                }
                m54518a(EnumC4372fq.NO_WRAPPER_RESPONSE);
                return;
            } else {
                if (C5030n.m52216a()) {
                    this.f60698c.m52227a(this.f60697b, "VAST response is inline. Rendering ad...");
                }
                this.f60696a.m52066i0().m52697a(new C4256cn(this.f60934i, this.f60933h, this.f60696a));
                return;
            }
        }
        int iIntValue = ((Integer) this.f60696a.m52027a(C5097sj.f58770G4)).intValue();
        if (iM47690d < iIntValue) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "VAST response is wrapper. Resolving...");
            }
            this.f60696a.m52066i0().m52697a(new C4443hn(this.f60934i, this.f60933h, this.f60696a));
            return;
        }
        if (C5030n.m52216a()) {
            this.f60698c.m52230b(this.f60697b, "Reached beyond max wrapper depth of " + iIntValue);
        }
        m54518a(EnumC4372fq.WRAPPER_LIMIT_REACHED);
    }

    /* JADX INFO: renamed from: a */
    void m54518a(EnumC4372fq enumC4372fq) {
        if (C5030n.m52216a()) {
            this.f60698c.m52230b(this.f60697b, "Failed to process VAST response due to VAST error code " + enumC4372fq);
        }
        AbstractC4731mq.m50171a(this.f60934i, this.f60933h, enumC4372fq, -6, this.f60696a);
    }

    /* JADX INFO: renamed from: b */
    protected C4337es m54519b(String str) {
        try {
            return C4374fs.m48136a(str, this.f60696a);
        } catch (Throwable th) {
            if (C5030n.m52216a()) {
                this.f60698c.m52228a(this.f60697b, "Failed to process VAST response", th);
            }
            m54518a(EnumC4372fq.XML_PARSING);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    protected void m54520c(String str) {
        if (str == null) {
            return;
        }
        Iterator<String> it = StringUtils.getRegexMatches(StringUtils.match(str, (String) this.f60696a.m52027a(C5097sj.f58903Z4)), 1).iterator();
        while (it.hasNext()) {
            C4337es c4337esM54519b = m54519b("<VAST>" + it.next() + "</VAST>");
            if (c4337esM54519b != null) {
                this.f60934i.m54521a(c4337esM54519b);
            }
        }
    }
}
