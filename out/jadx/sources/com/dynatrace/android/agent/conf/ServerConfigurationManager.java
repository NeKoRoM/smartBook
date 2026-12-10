package com.dynatrace.android.agent.conf;

import com.dynatrace.android.agent.comm.InvalidConfigurationException;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.internal.api.SelfMonitoring;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes13.dex */
public class ServerConfigurationManager implements ServerConfigurationParser {

    /* JADX INFO: renamed from: b */
    private static final ServerConfiguration f68706b = new ServerConfiguration.Builder().m61232q().m61226A(ServerConfiguration.Status.ERROR).m61230o();

    /* JADX INFO: renamed from: c */
    private static final ServerConfiguration f68707c = new ServerConfiguration.Builder().m61228C(-1).m61230o();

    /* JADX INFO: renamed from: a */
    private final String f68708a;

    public ServerConfigurationManager(String str) {
        this.f68708a = str;
    }

    /* JADX INFO: renamed from: c */
    private int m61242c(int i3, int i4, int i5, int i6, int i7) {
        if (i3 < i4) {
            return i6;
        }
        return i3 > i5 ? i7 : i3;
    }

    /* JADX INFO: renamed from: d */
    private int m61243d(int i3, int i4, int i5) {
        return m61242c(i3, i4, i5, i4, i5);
    }

    /* JADX INFO: renamed from: e */
    private int m61244e(int i3, int i4, int i5, int i6) {
        return m61242c(i3, i4, i5, i6, i6);
    }

    /* JADX INFO: renamed from: g */
    private JSONObject m61245g(ServerConfiguration serverConfiguration) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("replayConfig", m61249k(serverConfiguration));
        return jSONObject;
    }

    /* JADX INFO: renamed from: h */
    private JSONObject m61246h(ServerConfiguration serverConfiguration) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("serverId", serverConfiguration.m61208w());
        return jSONObject;
    }

    /* JADX INFO: renamed from: i */
    private JSONObject m61247i(ServerConfiguration serverConfiguration) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("maxBeaconSizeKb", serverConfiguration.m61202q());
        jSONObject.put("selfmonitoring", serverConfiguration.m61197D());
        SessionSplitConfiguration sessionSplitConfigurationM61209x = serverConfiguration.m61209x();
        jSONObject.put("maxSessionDurationMins", sessionSplitConfigurationM61209x.m61261d());
        jSONObject.put("sessionTimeoutSec", sessionSplitConfigurationM61209x.m61260c());
        jSONObject.put("sendIntervalSec", serverConfiguration.m61207v());
        jSONObject.put("maxCachedCrashesCount", serverConfiguration.m61203r());
        jSONObject.put("rageTapConfig", m61248j(serverConfiguration));
        jSONObject.put("replayConfig", m61250l(serverConfiguration));
        return jSONObject;
    }

    /* JADX INFO: renamed from: j */
    private JSONObject m61248j(ServerConfiguration serverConfiguration) throws JSONException {
        RageTapConfiguration rageTapConfigurationM61205t = serverConfiguration.m61205t();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tapDuration", rageTapConfigurationM61205t.m61149d());
        jSONObject.put("dispersionRadius", rageTapConfigurationM61205t.m61147b());
        jSONObject.put("timespanDifference", rageTapConfigurationM61205t.m61150e());
        jSONObject.put("minimumNumberOfTaps", rageTapConfigurationM61205t.m61148c());
        return jSONObject;
    }

    /* JADX INFO: renamed from: k */
    private JSONObject m61249k(ServerConfiguration serverConfiguration) throws JSONException {
        ReplayConfiguration replayConfigurationM61206u = serverConfiguration.m61206u();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("capture", replayConfigurationM61206u.m61167h());
        jSONObject.put("imageRetentionTimeInMinutes", replayConfigurationM61206u.m61166g());
        return jSONObject;
    }

    /* JADX INFO: renamed from: l */
    private JSONObject m61250l(ServerConfiguration serverConfiguration) throws JSONException {
        ReplayConfiguration replayConfigurationM61206u = serverConfiguration.m61206u();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("protocolVersion", replayConfigurationM61206u.m61165f());
        return jSONObject;
    }

    @Override // com.dynatrace.android.agent.conf.ServerConfigurationParser
    /* JADX INFO: renamed from: a */
    public ServerConfiguration mo61251a(Map map, AgentMode agentMode) {
        ServerConfiguration.Builder builder = new ServerConfiguration.Builder();
        builder.m61231p(Utility.m61502k(map, "cp", 0, 1, 1, true));
        builder.m61239x(Utility.m61501j(map, "si", 60, 540, 120));
        builder.m61240y(Utility.m61501j(map, "id", 0, Integer.MAX_VALUE, 1));
        builder.m61233r(Utility.m61501j(map, "bl", 1, Integer.MAX_VALUE, agentMode == AgentMode.APP_MON ? 30 : IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED));
        builder.m61241z(SessionSplitConfiguration.m61258a().m61266d(Utility.m61501j(map, "st", 0, Integer.MAX_VALUE, 600)).m61265c());
        builder.m61229D(Utility.m61502k(map, "tc", 1, 100, 100, true));
        builder.m61235t(Utility.m61502k(map, CampaignEx.JSON_KEY_AD_MP, 0, Integer.MAX_VALUE, 1, true));
        builder.m61238w(Utility.m61502k(map, "sm", 0, 1, 1, true) == 1);
        return builder.m61230o();
    }

    @Override // com.dynatrace.android.agent.conf.ServerConfigurationParser
    /* JADX INFO: renamed from: b */
    public ServerConfiguration mo61252b(ServerConfiguration serverConfiguration, String str) throws JSONException, InvalidConfigurationException {
        ServerConfiguration.Builder builderM61201H;
        int i3;
        JSONObject jSONObject = (JSONObject) new JSONTokener(str).nextValue();
        if (!jSONObject.has("dynamicConfig")) {
            throw new InvalidConfigurationException("The configuration is missing the dynamicConfig block");
        }
        if (jSONObject.has("timestamp") && jSONObject.has("appConfig") && jSONObject.has("mobileAgentConfig")) {
            builderM61201H = ServerConfiguration.m61193p();
            long j3 = jSONObject.getLong("timestamp");
            if (j3 <= serverConfiguration.m61211z()) {
                return serverConfiguration;
            }
            builderM61201H.m61228C(j3);
            JSONObject jSONObject2 = jSONObject.getJSONObject("mobileAgentConfig");
            if (jSONObject2.has("maxBeaconSizeKb")) {
                builderM61201H.m61233r(m61243d(jSONObject2.getInt("maxBeaconSizeKb"), 10, Integer.MAX_VALUE));
            }
            if (jSONObject2.has("selfmonitoring")) {
                builderM61201H.m61238w(jSONObject2.getBoolean("selfmonitoring"));
            }
            builderM61201H.m61241z(m61257p(jSONObject2));
            if (jSONObject2.has("sendIntervalSec")) {
                builderM61201H.m61239x(m61243d(jSONObject2.getInt("sendIntervalSec"), 10, 120));
            }
            if (jSONObject2.has("visitStoreVersion") && (i3 = jSONObject2.getInt("visitStoreVersion")) != 2) {
                SelfMonitoring.m61546a("SelfMonitoringUnexpectedVisitStoreVersion", "unexpected visitstore version - expected 2 but received " + i3 + ".");
            }
            if (jSONObject2.has("maxCachedCrashesCount")) {
                builderM61201H.m61234s(m61243d(jSONObject2.getInt("maxCachedCrashesCount"), 0, 100));
            }
            if (jSONObject2.has("rageTapConfig")) {
                builderM61201H.m61236u(m61255n(jSONObject2.getJSONObject("rageTapConfig")));
            }
            JSONObject jSONObject3 = jSONObject.getJSONObject("appConfig");
            if (jSONObject3.has("applicationId") && !this.f68708a.equals(jSONObject3.getString("applicationId"))) {
                return f68706b;
            }
            if (jSONObject3.has("capture")) {
                builderM61201H.m61231p(m61244e(jSONObject3.getInt("capture"), 0, 1, 1));
            }
            if (jSONObject3.has("trafficControlPercentage")) {
                builderM61201H.m61229D(m61244e(jSONObject3.getInt("trafficControlPercentage"), 1, 100, 100));
            }
            builderM61201H.m61237v(m61256o(jSONObject2, jSONObject3));
        } else {
            builderM61201H = serverConfiguration.m61201H(true);
        }
        JSONObject jSONObject4 = jSONObject.getJSONObject("dynamicConfig");
        if (jSONObject4.has("status") && jSONObject4.getString("status").compareToIgnoreCase("ERROR") == 0) {
            return f68706b;
        }
        builderM61201H.m61226A(ServerConfiguration.Status.OK);
        if (jSONObject4.has("multiplicity")) {
            builderM61201H.m61235t(m61244e(jSONObject4.getInt("multiplicity"), 0, Integer.MAX_VALUE, 1));
        }
        if (jSONObject4.has("serverId")) {
            builderM61201H.m61240y(m61244e(jSONObject4.getInt("serverId"), 0, Integer.MAX_VALUE, 1));
        }
        if (jSONObject4.has("switchServer")) {
            builderM61201H.m61227B(jSONObject4.getBoolean("switchServer"));
        }
        return builderM61201H.m61230o();
    }

    /* JADX INFO: renamed from: f */
    public ServerConfiguration m61253f(String str) throws JSONException, InvalidConfigurationException {
        ServerConfiguration serverConfigurationMo61252b = mo61252b(f68707c, str);
        if (serverConfigurationMo61252b.m61210y() == ServerConfiguration.Status.OK) {
            return serverConfigurationMo61252b;
        }
        throw new InvalidConfigurationException("unexpected status code: " + serverConfigurationMo61252b.m61210y());
    }

    /* JADX INFO: renamed from: m */
    public String m61254m(ServerConfiguration serverConfiguration) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mobileAgentConfig", m61247i(serverConfiguration));
        jSONObject.put("appConfig", m61245g(serverConfiguration));
        jSONObject.put("dynamicConfig", m61246h(serverConfiguration));
        jSONObject.put("timestamp", 0L);
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: n */
    RageTapConfiguration m61255n(JSONObject jSONObject) {
        RageTapConfiguration.Builder builderM61146a = RageTapConfiguration.m61146a();
        if (jSONObject.has("tapDuration")) {
            builderM61146a.m61158h(m61243d(jSONObject.getInt("tapDuration"), 0, Integer.MAX_VALUE));
        }
        if (jSONObject.has("dispersionRadius")) {
            builderM61146a.m61156f(m61243d(jSONObject.getInt("dispersionRadius"), 0, Integer.MAX_VALUE));
        }
        if (jSONObject.has("timespanDifference")) {
            builderM61146a.m61159i(m61243d(jSONObject.getInt("timespanDifference"), 0, Integer.MAX_VALUE));
        }
        if (jSONObject.has("minimumNumberOfTaps")) {
            builderM61146a.m61157g(m61243d(jSONObject.getInt("minimumNumberOfTaps"), 3, Integer.MAX_VALUE));
        }
        return builderM61146a.m61155e();
    }

    /* JADX INFO: renamed from: o */
    ReplayConfiguration m61256o(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        ReplayConfiguration.Builder builderM61164e = ReplayConfiguration.m61164e();
        if (jSONObject.has("replayConfig")) {
            JSONObject jSONObject3 = jSONObject.getJSONObject("replayConfig");
            if (jSONObject3.has("protocolVersion")) {
                builderM61164e.m61175g(m61243d(jSONObject3.getInt("protocolVersion"), 1, 32767));
            }
            if (jSONObject3.has("selfmonitoring")) {
                builderM61164e.m61177i(m61243d(jSONObject3.getInt("selfmonitoring"), 0, Integer.MAX_VALUE));
            }
        }
        if (jSONObject2.has("replayConfig")) {
            JSONObject jSONObject4 = jSONObject2.getJSONObject("replayConfig");
            if (jSONObject4.has("capture")) {
                builderM61164e.m61174f(jSONObject4.getBoolean("capture"));
            }
            if (jSONObject4.has("imageRetentionTimeInMinutes")) {
                builderM61164e.m61176h(m61243d(jSONObject4.getInt("imageRetentionTimeInMinutes"), 0, Integer.MAX_VALUE));
            }
        }
        return builderM61164e.m61173e();
    }

    /* JADX INFO: renamed from: p */
    SessionSplitConfiguration m61257p(JSONObject jSONObject) {
        SessionSplitConfiguration.Builder builderM61258a = SessionSplitConfiguration.m61258a();
        if (jSONObject.has("maxSessionDurationMins")) {
            builderM61258a.m61267e(m61243d(jSONObject.getInt("maxSessionDurationMins"), 10, Integer.MAX_VALUE));
        }
        if (jSONObject.has("sessionTimeoutSec")) {
            builderM61258a.m61266d(m61243d(jSONObject.getInt("sessionTimeoutSec"), 30, Integer.MAX_VALUE));
        }
        return builderM61258a.m61265c();
    }
}
