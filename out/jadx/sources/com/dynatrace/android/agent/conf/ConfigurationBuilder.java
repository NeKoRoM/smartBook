package com.dynatrace.android.agent.conf;

import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.SessionReplayComponentProvider;
import com.dynatrace.android.agent.UserActionModifier;
import com.dynatrace.android.agent.comm.CommunicationProblemListener;
import com.dynatrace.android.agent.util.Utility;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.security.KeyStore;
import javax.net.ssl.KeyManager;

/* JADX INFO: loaded from: classes14.dex */
public class ConfigurationBuilder {

    /* JADX INFO: renamed from: A */
    protected static final String f68607A = Global.f68522a + "ConfigurationBuilder";

    /* JADX INFO: renamed from: a */
    private final AgentMode f68608a;

    /* JADX INFO: renamed from: b */
    private final String f68609b;

    /* JADX INFO: renamed from: c */
    private final String f68610c;

    /* JADX INFO: renamed from: d */
    private boolean f68611d;

    /* JADX INFO: renamed from: e */
    private KeyStore f68612e;

    /* JADX INFO: renamed from: f */
    private KeyManager[] f68613f;

    /* JADX INFO: renamed from: g */
    private boolean f68614g;

    /* JADX INFO: renamed from: h */
    private String[] f68615h;

    /* JADX INFO: renamed from: i */
    private String[] f68616i;

    /* JADX INFO: renamed from: j */
    private boolean f68617j;

    /* JADX INFO: renamed from: k */
    private boolean f68618k;

    /* JADX INFO: renamed from: l */
    private CommunicationProblemListener f68619l;

    /* JADX INFO: renamed from: m */
    private boolean f68620m;

    /* JADX INFO: renamed from: n */
    private boolean f68621n;

    /* JADX INFO: renamed from: o */
    private boolean f68622o;

    /* JADX INFO: renamed from: p */
    private UserActionModifier f68623p;

    /* JADX INFO: renamed from: q */
    private final int f68624q;

    /* JADX INFO: renamed from: r */
    private final int f68625r;

    /* JADX INFO: renamed from: s */
    private final boolean f68626s;

    /* JADX INFO: renamed from: t */
    private final boolean f68627t;

    /* JADX INFO: renamed from: u */
    private final boolean f68628u;

    /* JADX INFO: renamed from: v */
    private final boolean f68629v;

    /* JADX INFO: renamed from: w */
    private final boolean f68630w;

    /* JADX INFO: renamed from: x */
    private final InstrumentationFlavor f68631x;

    /* JADX INFO: renamed from: y */
    private final SessionReplayComponentProvider f68632y;

    /* JADX INFO: renamed from: z */
    private final boolean f68633z;

    ConfigurationBuilder(AgentMode agentMode, String str, String str2) {
        this(agentMode, str, str2, new ConfigurationPreset());
    }

    protected ConfigurationBuilder(AgentMode agentMode, String str, String str2, ConfigurationPreset configurationPreset) {
        this.f68615h = new String[0];
        this.f68616i = new String[0];
        this.f68623p = null;
        this.f68608a = agentMode;
        this.f68609b = str;
        this.f68610c = str2;
        m61092c(configurationPreset.m61105e());
        m61095f(configurationPreset.m61109i());
        m61094e(configurationPreset.m61107g());
        m61100k(configurationPreset.m61117q());
        m61097h(configurationPreset.m61111k());
        m61098i(configurationPreset.m61112l());
        m61099j(configurationPreset.m61116p());
        this.f68624q = configurationPreset.m61108h();
        this.f68625r = configurationPreset.m61118r();
        this.f68628u = configurationPreset.m61103c();
        this.f68622o = configurationPreset.m61102b();
        this.f68629v = configurationPreset.m61119s();
        this.f68630w = configurationPreset.m61104d();
        this.f68614g = configurationPreset.m61106f();
        this.f68626s = configurationPreset.m61114n();
        this.f68627t = configurationPreset.m61113m();
        this.f68619l = null;
        this.f68612e = null;
        this.f68613f = null;
        this.f68631x = configurationPreset.m61110j();
        this.f68632y = configurationPreset.m61115o();
        this.f68633z = configurationPreset.m61120t();
    }

    /* JADX INFO: renamed from: a */
    public Configuration m61090a() {
        AgentMode agentMode;
        String str = this.f68610c;
        if (str == null || (agentMode = this.f68608a) == null) {
            if (this.f68618k) {
                Utility.m61511t(f68607A, "discard invalid configuration");
            }
            return null;
        }
        String strM61085a = BuilderUtil.m61085a(str, agentMode != AgentMode.APP_MON);
        if (strM61085a == null) {
            if (this.f68618k) {
                String str2 = f68607A;
                Utility.m61511t(str2, "invalid value for the beacon url \"" + this.f68610c + "\"");
                Utility.m61511t(str2, "discard invalid configuration");
            }
            return null;
        }
        String strM61086b = BuilderUtil.m61086b(this.f68609b);
        if (strM61086b != null) {
            String strM61506o = Utility.m61506o(strM61086b, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);
            return new Configuration(strM61506o, Utility.m61508q(strM61506o).replaceAll("_", "%5F"), strM61085a, this.f68608a, this.f68611d, this.f68612e, this.f68613f, this.f68624q, this.f68625r, this.f68626s, this.f68627t, this.f68628u, this.f68622o, this.f68614g, this.f68629v, this.f68615h, this.f68616i, this.f68617j, this.f68618k, this.f68630w, this.f68619l, this.f68620m, this.f68621n, this.f68631x, this.f68632y, this.f68633z, this.f68623p);
        }
        if (this.f68618k) {
            String str3 = f68607A;
            Utility.m61511t(str3, "invalid value for application id \"" + this.f68609b + "\"");
            Utility.m61511t(str3, "discard invalid configuration");
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public ConfigurationBuilder m61091b(boolean z2) {
        this.f68622o = z2;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public ConfigurationBuilder m61092c(boolean z2) {
        this.f68611d = z2;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public ConfigurationBuilder m61093d(boolean z2) {
        this.f68614g = z2;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public ConfigurationBuilder m61094e(boolean z2) {
        this.f68618k = z2;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public ConfigurationBuilder m61095f(boolean z2) {
        this.f68617j = z2;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public ConfigurationBuilder m61096g(KeyStore keyStore) {
        this.f68612e = keyStore;
        return this;
    }

    /* JADX INFO: renamed from: h */
    public ConfigurationBuilder m61097h(String... strArr) {
        String[] strArrM61087c = BuilderUtil.m61087c(strArr);
        if (strArrM61087c != null) {
            this.f68615h = strArrM61087c;
        }
        return this;
    }

    /* JADX INFO: renamed from: i */
    public ConfigurationBuilder m61098i(String... strArr) {
        String[] strArrM61087c = BuilderUtil.m61087c(strArr);
        if (strArrM61087c != null) {
            this.f68616i = strArrM61087c;
        }
        return this;
    }

    /* JADX INFO: renamed from: j */
    public ConfigurationBuilder m61099j(boolean z2) {
        if (this.f68608a != AgentMode.APP_MON) {
            this.f68621n = z2;
        }
        return this;
    }

    /* JADX INFO: renamed from: k */
    public ConfigurationBuilder m61100k(boolean z2) {
        this.f68620m = z2;
        return this;
    }
}
