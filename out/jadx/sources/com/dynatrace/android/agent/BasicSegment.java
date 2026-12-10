package com.dynatrace.android.agent;

import android.location.Location;
import com.dynatrace.android.agent.comm.MonitoringDataPacket;
import com.dynatrace.android.agent.conf.InstrumentationFlavor;
import com.dynatrace.android.agent.conf.PrivacyRules;
import com.dynatrace.android.agent.conf.UserPrivacyOptions;
import com.dynatrace.android.agent.crash.CrashCatcher;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.metrics.AndroidMetrics;
import com.dynatrace.android.agent.metrics.AppVersion;
import com.dynatrace.android.agent.metrics.ConnectionType;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.lifecycle.activitytracking.metrics.ScreenMetrics;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class BasicSegment {

    /* JADX INFO: renamed from: f */
    private static final String f68360f = Global.f68522a + "BasicSegment";

    /* JADX INFO: renamed from: a */
    protected AndroidMetrics f68361a = AndroidMetrics.m61461g();

    /* JADX INFO: renamed from: b */
    protected String f68362b = "";

    /* JADX INFO: renamed from: c */
    protected Long f68363c = 0L;

    /* JADX INFO: renamed from: d */
    private final boolean f68364d;

    /* JADX INFO: renamed from: e */
    private final InstrumentationFlavor f68365e;

    /* JADX INFO: loaded from: classes5.dex */
    public static class UpdatableDataGenerator {
        /* JADX INFO: renamed from: a */
        public String m60882a(long j3, int i3) {
            StringBuilder sb = new StringBuilder();
            sb.append("&tv=");
            sb.append(j3);
            sb.append("&tx=");
            sb.append("__tsNow__");
            sb.append("&mp=");
            if (i3 < 0) {
                i3 = 1;
            }
            sb.append(i3);
            return sb.toString();
        }
    }

    protected BasicSegment(boolean z2, InstrumentationFlavor instrumentationFlavor) {
        this.f68364d = z2;
        this.f68365e = instrumentationFlavor;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m60876a(MonitoringDataPacket monitoringDataPacket) {
        Iterator it = monitoringDataPacket.f68563b.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).contains("&pa=0")) {
                monitoringDataPacket.f68562a += "&nu=1";
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private String m60877c(UserPrivacyOptions userPrivacyOptions) {
        if (CrashCatcher.f68731b) {
            return userPrivacyOptions.m61275h() ? "2" : "1";
        }
        return "0";
    }

    /* JADX INFO: renamed from: d */
    private String m60878d(boolean z2, UserPrivacyOptions userPrivacyOptions) {
        StringBuilder sb = new StringBuilder();
        sb.append(z2 ? "1" : "0");
        if (userPrivacyOptions.m61274g()) {
            sb.append("c");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public StringBuilder m60879b(Session session, boolean z2) {
        String str;
        StringBuilder sb = new StringBuilder();
        ScreenMetrics screenMetricsM61473j = this.f68361a.m61473j();
        sb.append("vv=");
        sb.append("3");
        sb.append("&va=");
        sb.append(Version.m61062a());
        sb.append("&ap=");
        sb.append(AdkSettings.f68347k);
        sb.append("&an=");
        sb.append(Utility.m61508q(AdkSettings.f68348l));
        sb.append("&ai=");
        sb.append(Utility.m61508q(AdkSettings.f68349m));
        AppVersion appVersionM61469c = this.f68361a.m61469c();
        if (appVersionM61469c == null) {
            sb.append("&vb=");
            sb.append(0);
        } else {
            sb.append("&vb=");
            sb.append(appVersionM61469c.m61482b());
            if (appVersionM61469c.m61483c() != null) {
                String strM61506o = Utility.m61506o(appVersionM61469c.m61483c(), 50);
                sb.append("&vn=");
                sb.append(Utility.m61508q(strM61506o));
            }
        }
        sb.append("&vi=");
        sb.append(session.f68765b);
        sb.append("&sn=");
        sb.append(session.f68766c);
        sb.append("&ss=");
        sb.append(session.f68767d);
        sb.append("&rm=");
        sb.append(this.f68361a.f68888d);
        sb.append("&cp=");
        sb.append(Utility.m61508q(this.f68361a.f68898n));
        sb.append("&os=");
        sb.append(Utility.m61508q(this.f68361a.f68897m));
        sb.append("&mf=");
        String str2 = this.f68361a.f68889e;
        if (str2 == null) {
            str2 = "unknown";
        }
        sb.append(Utility.m61508q(Utility.m61506o(str2, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED)));
        sb.append("&md=");
        sb.append(Utility.m61508q(this.f68361a.f68901q));
        sb.append("&rj=");
        sb.append(this.f68361a.f68891g ? "r" : "g");
        sb.append("&ul=");
        sb.append(this.f68361a.f68890f);
        if (screenMetricsM61473j != null) {
            if (screenMetricsM61473j.m61581d() > screenMetricsM61473j.m61580c()) {
                sb.append("&sw=");
                sb.append(screenMetricsM61473j.m61580c());
                sb.append("&sh=");
                sb.append(screenMetricsM61473j.m61581d());
            } else {
                sb.append("&sw=");
                sb.append(screenMetricsM61473j.m61581d());
                sb.append("&sh=");
                sb.append(screenMetricsM61473j.m61580c());
            }
            sb.append("&sd=");
            sb.append(screenMetricsM61473j.m61578a());
        }
        sb.append("&pt=");
        sb.append("0");
        int i3 = this.f68361a.f68895k;
        if (i3 == 2) {
            str = "l";
        } else {
            str = i3 == 1 ? TtmlNode.TAG_P : null;
        }
        if (str != null) {
            sb.append("&so=");
            sb.append(str);
        }
        if (this.f68361a.f68899o >= 0) {
            sb.append("&bl=");
            sb.append(this.f68361a.f68899o);
        }
        if (this.f68361a.f68900p != null) {
            sb.append("&fm=");
            sb.append(this.f68361a.f68900p);
        }
        if (this.f68361a.f68892h != null) {
            sb.append("&cr=");
            sb.append(Utility.m61508q(this.f68361a.f68892h));
        }
        if (this.f68361a.f68893i != ConnectionType.OTHER) {
            sb.append("&ct=");
            sb.append(this.f68361a.f68893i.m61487a());
            String str3 = this.f68361a.f68894j;
            if (str3 != null && str3.length() > 0) {
                sb.append("&np=");
                sb.append(Utility.m61508q(this.f68361a.f68894j));
            }
        }
        PrivacyRules privacyRulesM61325f = session.m61325f();
        String str4 = this.f68362b;
        if (str4 != null && str4.length() > 0 && privacyRulesM61325f.m61141a()) {
            sb.append("&lx=");
            sb.append(Utility.m61508q(this.f68362b));
        }
        sb.append("&tt=");
        sb.append("maandroid");
        sb.append("&dl=");
        sb.append(privacyRulesM61325f.m61143c().m61273f().ordinal());
        sb.append("&cl=");
        sb.append(m60877c(privacyRulesM61325f.m61143c()));
        if (this.f68364d) {
            sb.append("&sr=");
            sb.append(m60878d(z2, privacyRulesM61325f.m61143c()));
        }
        sb.append("&fv=");
        sb.append(this.f68365e.m61124a());
        return sb;
    }

    /* JADX INFO: renamed from: e */
    public void m60880e(Location location) {
        if (location != null) {
            this.f68362b = String.format(Locale.US, "%3.3fx%3.3f", Double.valueOf(location.getLatitude()), Double.valueOf(location.getLongitude()));
        } else {
            this.f68362b = "";
        }
        if (Global.f68523b) {
            Utility.m61509r(f68360f, "GPS/Network getLastKnownLocation mockDeviceLocation:" + this.f68362b);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m60881f(boolean z2) {
        if (z2) {
            this.f68361a.m61477o();
        }
        if (TimeLineProvider.m61057a() - this.f68363c.longValue() <= DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
            return;
        }
        this.f68363c = Long.valueOf(TimeLineProvider.m61057a());
        this.f68361a.m61478r();
    }
}
