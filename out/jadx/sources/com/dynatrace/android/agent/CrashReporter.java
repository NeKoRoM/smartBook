package com.dynatrace.android.agent;

import com.dynatrace.android.agent.crash.CrashListener;
import com.dynatrace.android.agent.crash.StacktraceData;
import com.dynatrace.android.agent.crash.StacktraceProcessorFactory;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;

/* JADX INFO: loaded from: classes14.dex */
public class CrashReporter implements CrashListener {

    /* JADX INFO: renamed from: c */
    private static final String f68434c = Global.f68522a + "CrashReporter";

    /* JADX INFO: renamed from: d */
    public static boolean f68435d = false;

    /* JADX INFO: renamed from: a */
    private final StacktraceProcessorFactory f68436a = new StacktraceProcessorFactory();

    /* JADX INFO: renamed from: b */
    protected CommunicationManager f68437b;

    public CrashReporter(CommunicationManager communicationManager) {
        this.f68437b = communicationManager;
    }

    /* JADX INFO: renamed from: c */
    protected static boolean m60964c() {
        return f68435d;
    }

    @Override // com.dynatrace.android.agent.crash.CrashListener
    /* JADX INFO: renamed from: a */
    public synchronized void mo60965a(String str, String str2, String str3, String str4) {
    }

    @Override // com.dynatrace.android.agent.crash.CrashListener
    /* JADX INFO: renamed from: b */
    public synchronized void mo60966b(Thread thread, Throwable th) {
        try {
            Session sessionM61317c = Session.m61317c(true);
            int i3 = AdkSettings.m60857e().f68353c;
            this.f68437b.m60921E();
            if (sessionM61317c.m61332m()) {
                m60967d(thread, th, sessionM61317c, i3);
            }
            Core.m60959r(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    protected void m60967d(Thread thread, Throwable th, Session session, int i3) {
        if (Global.f68523b) {
            Utility.m61512u(f68434c, String.format("Processing exception (in thread %s) ...", thread != null ? thread.getName() : "unknown"), th);
        }
        if (!session.m61325f().m61145e(EventType.f68511s)) {
            Core.m60945d("a crash");
            return;
        }
        StacktraceData stacktraceDataMo61304a = this.f68436a.m61310a(th, AdkSettings.m60857e().m60859c().f68604x).mo61304a();
        CrashSegment crashSegment = new CrashSegment(stacktraceDataMo61304a.m61306a(), stacktraceDataMo61304a.m61307b(), stacktraceDataMo61304a.m61308c(), session, i3, stacktraceDataMo61304a.m61309d().m61305a());
        Core.m60945d("a crash");
        if (this.f68437b.m60924y(crashSegment, i3, session)) {
            return;
        }
        crashSegment.m60968C(false);
        Core.m60956o(crashSegment);
    }
}
