package com.dynatrace.android.agent.comm;

import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.Version;
import com.dynatrace.android.agent.conf.AgentMode;
import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.conf.ServerConfigurationParser;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;

/* JADX INFO: loaded from: classes13.dex */
public class RequestExecutor {

    /* JADX INFO: renamed from: g */
    private static final String f68564g = Global.f68522a + "RequestExecutor";

    /* JADX INFO: renamed from: a */
    private AtomicInteger f68565a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b */
    private String f68566b;

    /* JADX INFO: renamed from: c */
    private String f68567c;

    /* JADX INFO: renamed from: d */
    private Configuration f68568d;

    /* JADX INFO: renamed from: e */
    private CommHandler f68569e;

    /* JADX INFO: renamed from: f */
    private ServerConfigurationParser f68570f;

    public RequestExecutor(CommHandler commHandler, Configuration configuration, ServerConfigurationParser serverConfigurationParser) {
        this.f68568d = configuration;
        this.f68569e = commHandler;
        this.f68570f = serverConfigurationParser;
        if (configuration.f68584d == AgentMode.SAAS) {
            this.f68567c = configuration.m61089a();
            return;
        }
        this.f68566b = AdkSettings.m60857e().f68354d.m61130b();
        this.f68567c = configuration.m61089a() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + this.f68566b;
    }

    /* JADX INFO: renamed from: b */
    private ServerConfiguration m61075b(ServerConfiguration serverConfiguration, boolean z2, String str, int i3, long j3, long j4, boolean z3) throws Throwable {
        HttpResponse httpResponseM61070b = this.f68569e.m61070b(m61078a(serverConfiguration, z2, i3, j3, j4), str, z3);
        if (httpResponseM61070b.m61072a()) {
            return m61079d(serverConfiguration, httpResponseM61070b);
        }
        if (httpResponseM61070b.f68557a == 404) {
            m61076c();
        }
        throw new InvalidResponseException("invalid response code " + httpResponseM61070b.f68557a, httpResponseM61070b);
    }

    /* JADX INFO: renamed from: c */
    private void m61076c() {
        if (this.f68568d.f68584d != AgentMode.APP_MON || "dynaTraceMonitor".equals(this.f68566b)) {
            return;
        }
        if (Global.f68523b) {
            Utility.m61509r(f68564g, String.format("Resetting beacon signal (%s) to (%s)", this.f68566b, "dynaTraceMonitor"));
        }
        this.f68566b = "dynaTraceMonitor";
        AdkSettings.m60857e().f68354d.m61134j();
        this.f68565a.incrementAndGet();
    }

    /* JADX INFO: renamed from: h */
    private void m61077h(String str) {
        if (str == null || str.length() <= 0 || this.f68565a.get() > 3) {
            str = "dynaTraceMonitor";
        } else if (Global.f68523b) {
            Utility.m61509r(f68564g, String.format("Setting dtMonitor: %s attempt: %s ", str, Integer.valueOf(this.f68565a.get())));
        }
        if (str.equals(this.f68566b)) {
            return;
        }
        this.f68566b = str;
        this.f68567c = this.f68568d.m61089a() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + this.f68566b;
        AdkSettings.m60857e().f68354d.m61137m(this.f68566b);
    }

    /* JADX INFO: renamed from: a */
    String m61078a(ServerConfiguration serverConfiguration, boolean z2, int i3, long j3, long j4) {
        StringBuilder sb = new StringBuilder(this.f68567c);
        sb.append("?");
        sb.append("type");
        sb.append(C14170v8.i.f104242b);
        sb.append("m");
        sb.append(C14170v8.i.f104244c);
        sb.append("srvid");
        sb.append(C14170v8.i.f104242b);
        sb.append(i3);
        sb.append(C14170v8.i.f104244c);
        sb.append(MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        sb.append(C14170v8.i.f104242b);
        sb.append(AdkSettings.f68347k);
        sb.append(C14170v8.i.f104244c);
        sb.append("va");
        sb.append(C14170v8.i.f104242b);
        sb.append(Utility.m61508q(Version.m61062a()));
        sb.append(C14170v8.i.f104244c);
        sb.append(TtmlNode.TAG_TT);
        sb.append(C14170v8.i.f104242b);
        sb.append("maandroid");
        sb.append(C14170v8.i.f104244c);
        sb.append("pt");
        sb.append(C14170v8.i.f104242b);
        sb.append("0");
        if (this.f68568d.f68584d == AgentMode.SAAS) {
            sb.append(C14170v8.i.f104244c);
            sb.append("resp");
            sb.append(C14170v8.i.f104242b);
            sb.append("json");
            sb.append(C14170v8.i.f104244c);
            sb.append("cts");
            sb.append(C14170v8.i.f104242b);
            sb.append(serverConfiguration.m61211z());
        }
        if (z2) {
            sb.append(C14170v8.i.f104244c);
            sb.append("ns");
            sb.append(C14170v8.i.f104242b);
            sb.append("1");
        }
        sb.append(C14170v8.i.f104244c);
        sb.append("si");
        sb.append(C14170v8.i.f104242b);
        sb.append(j3);
        sb.append("_");
        sb.append(j4);
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    ServerConfiguration m61079d(ServerConfiguration serverConfiguration, HttpResponse httpResponse) throws InvalidResponseException {
        String str;
        if (httpResponse == null || (str = httpResponse.f68559c) == null) {
            throw new InvalidResponseException("no message body", httpResponse);
        }
        if (str.startsWith("{")) {
            if (this.f68568d.f68584d == AgentMode.APP_MON) {
                throw new InvalidResponseException("invalid configuration format", httpResponse);
            }
            try {
                return this.f68570f.mo61252b(serverConfiguration, httpResponse.f68559c);
            } catch (InvalidConfigurationException | ClassCastException | JSONException e3) {
                throw new InvalidResponseException("invalid message protocol", e3, httpResponse);
            }
        }
        Map mapM61503l = Utility.m61503l(httpResponse.f68559c);
        if (mapM61503l == null || !"m".equals(mapM61503l.get("type"))) {
            throw new InvalidResponseException("invalid message protocol", httpResponse);
        }
        ServerConfiguration serverConfigurationMo61251a = this.f68570f.mo61251a(mapM61503l, this.f68568d.f68584d);
        if (this.f68568d.f68584d == AgentMode.APP_MON) {
            m61077h((String) mapM61503l.get(ScarConstants.BN_SIGNAL_KEY));
        }
        return serverConfigurationMo61251a;
    }

    /* JADX INFO: renamed from: e */
    public void m61080e() {
        this.f68565a.set(0);
    }

    /* JADX INFO: renamed from: f */
    public ServerConfiguration m61081f(ServerConfiguration serverConfiguration, boolean z2, int i3, Session session) {
        return m61075b(serverConfiguration, z2, null, i3, session.f68765b, session.f68766c, false);
    }

    /* JADX INFO: renamed from: g */
    public ServerConfiguration m61082g(ServerConfiguration serverConfiguration, String str, int i3, long j3, long j4, boolean z2) {
        return m61075b(serverConfiguration, false, str, i3, j3, j4, z2);
    }
}
