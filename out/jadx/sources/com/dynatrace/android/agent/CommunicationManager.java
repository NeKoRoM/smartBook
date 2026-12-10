package com.dynatrace.android.agent;

import android.os.Looper;
import com.dynatrace.android.agent.comm.CommHandler;
import com.dynatrace.android.agent.comm.CommunicationProblemListener;
import com.dynatrace.android.agent.comm.CommunicationProblemListenerTask;
import com.dynatrace.android.agent.comm.HttpResponse;
import com.dynatrace.android.agent.comm.InvalidResponseException;
import com.dynatrace.android.agent.comm.MonitoringDataPacket;
import com.dynatrace.android.agent.comm.RequestExecutor;
import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.conf.ServerConfigurationManager;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.metrics.AndroidMetrics;
import com.dynatrace.android.agent.p191db.DataAccessObject;
import com.dynatrace.android.agent.p191db.DatabaseWriteQueue;
import com.dynatrace.android.agent.p191db.MonitoringDataEntity;
import com.dynatrace.android.agent.util.Utility;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.io.File;
import java.io.IOException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes7.dex */
public class CommunicationManager {

    /* JADX INFO: renamed from: r */
    private static final String f68373r = Global.f68522a + "CommunicationManager";

    /* JADX INFO: renamed from: a */
    protected DataAccessObject f68374a;

    /* JADX INFO: renamed from: b */
    RequestExecutor f68375b;

    /* JADX INFO: renamed from: i */
    private Thread f68382i;

    /* JADX INFO: renamed from: j */
    private Timer f68383j;

    /* JADX INFO: renamed from: k */
    private ConnectionAttemptMonitor f68384k;

    /* JADX INFO: renamed from: n */
    private CalloutTable f68387n;

    /* JADX INFO: renamed from: o */
    private CommunicationProblemListener f68388o;

    /* JADX INFO: renamed from: p */
    private ThreadPoolExecutor f68389p;

    /* JADX INFO: renamed from: c */
    BasicSegment.UpdatableDataGenerator f68376c = new BasicSegment.UpdatableDataGenerator();

    /* JADX INFO: renamed from: d */
    TimeLineProvider f68377d = TimeLineProvider.f68531d;

    /* JADX INFO: renamed from: f */
    private AtomicBoolean f68379f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g */
    private AtomicBoolean f68380g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: h */
    private AtomicBoolean f68381h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: l */
    private boolean f68385l = false;

    /* JADX INFO: renamed from: m */
    private long f68386m = 0;

    /* JADX INFO: renamed from: q */
    private AgentStateListener f68390q = null;

    /* JADX INFO: renamed from: e */
    private WriteLock f68378e = new WriteLock(this, null);

    /* JADX INFO: renamed from: com.dynatrace.android.agent.CommunicationManager$1 */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class C70101 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f68391a;

        static {
            int[] iArr = new int[SendState.values().length];
            f68391a = iArr;
            try {
                iArr[SendState.FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f68391a[SendState.MORE_DATA_AVAILABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f68391a[SendState.DATA_NOT_SENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f68391a[SendState.NO_DATA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    class DataSendTimerTask extends TimerTask {
        DataSendTimerTask() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (CommunicationManager.this.f68384k == null) {
                if (Global.f68523b) {
                    Utility.m61509r(CommunicationManager.f68373r, "invalid DataSendTimerTask appeared");
                }
                CommunicationManager.this.m60921E();
                return;
            }
            if (!CommunicationManager.this.f68384k.m60935f() && !CommunicationManager.this.f68381h.get()) {
                CommunicationManager.this.m60921E();
                Core.m60959r(99L);
                CommunicationManager.this.f68384k = null;
                return;
            }
            long jM61059c = CommunicationManager.this.f68377d.m61059c() - CommunicationManager.this.f68386m;
            if (CommunicationManager.this.f68384k.m60938i()) {
                CommunicationManager.this.f68379f.set(CommunicationManager.this.f68384k.m60934e());
                if (!CommunicationManager.this.f68379f.get()) {
                    if (Global.f68523b) {
                        Utility.m61509r(CommunicationManager.f68373r, String.format("ReconnWait: mUemActive=%b lastCheck=%ds ago", Boolean.valueOf(CommunicationManager.this.f68381h.get()), Long.valueOf(jM61059c / 1000)));
                        return;
                    }
                    return;
                }
            }
            if (jM61059c >= 7200000) {
                CommunicationManager.this.f68379f.set(true);
            }
            if (!CommunicationManager.this.f68379f.get()) {
                CommunicationManager.this.f68379f.set(CommunicationManager.this.f68384k.m60934e() && Session.m61316b().m61332m());
            }
            if (Global.f68523b) {
                Utility.m61509r(CommunicationManager.f68373r, String.format("TaskTimer mForceUemUpdate=%b mUemActive=%b", Boolean.valueOf(CommunicationManager.this.f68379f.get()), Boolean.valueOf(CommunicationManager.this.f68381h.get())));
            }
            if (CommunicationManager.this.f68381h.get() || CommunicationManager.this.f68379f.get()) {
                if (CommunicationManager.this.f68387n.m60886d()) {
                    CommunicationManager.this.f68380g.set(true);
                }
                if (CustomSegment.f68439n.get() == 1) {
                    CommunicationManager.this.f68380g.set(true);
                    CustomSegment.f68439n.set(2);
                }
                if (Global.f68523b) {
                    Utility.m61509r(CommunicationManager.f68373r, String.format("TaskTimer mForceSendEvent=%s thread ID=%d", Boolean.valueOf(CommunicationManager.this.f68380g.get()), Long.valueOf(CommunicationManager.this.f68382i.getId())));
                }
                if (CommunicationManager.this.f68380g.get() || CommunicationManager.this.f68379f.get()) {
                    synchronized (CommunicationManager.this.f68382i) {
                        CommunicationManager.this.f68382i.notify();
                    }
                    CommunicationManager communicationManager = CommunicationManager.this;
                    communicationManager.f68386m = communicationManager.f68377d.m61059c();
                }
            }
        }
    }

    private class EventSenderThread extends Thread {
        private EventSenderThread() {
            super(Global.f68522a + "EventSenderThread");
        }

        /* synthetic */ EventSenderThread(CommunicationManager communicationManager, C70101 c70101) {
            this();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            boolean z2;
            CommunicationManager.this.f68385l = true;
            do {
                try {
                    synchronized (this) {
                        try {
                            if (!CommunicationManager.this.f68385l) {
                                return;
                            }
                            wait();
                            z2 = CommunicationManager.this.f68385l;
                            CommunicationManager.this.m60909o(AndroidMetrics.m61461g().m61474l());
                        } catch (Throwable th) {
                            throw th;
                        }
                        return;
                    }
                } catch (InterruptedException unused) {
                    return;
                } catch (Exception e3) {
                    if (Global.f68523b) {
                        Utility.m61510s(CommunicationManager.f68373r, e3.getMessage(), e3);
                        return;
                    }
                    return;
                }
            } while (z2);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private class PostCrashReportThread extends Thread {

        /* JADX INFO: renamed from: b */
        private final ServerConfiguration f68394b;

        /* JADX INFO: renamed from: c */
        private final MonitoringDataPacket f68395c;

        /* JADX INFO: renamed from: d */
        private final int f68396d;

        /* JADX INFO: renamed from: f */
        private final boolean f68397f;

        /* JADX INFO: renamed from: g */
        private final long f68398g;

        /* JADX INFO: renamed from: h */
        private final long f68399h;

        /* JADX INFO: renamed from: i */
        private boolean f68400i;

        private PostCrashReportThread(ServerConfiguration serverConfiguration, MonitoringDataPacket monitoringDataPacket, int i3, boolean z2, long j3, long j4) {
            this.f68400i = false;
            setName("POST CrashReport");
            this.f68394b = serverConfiguration;
            this.f68395c = monitoringDataPacket;
            this.f68396d = i3;
            this.f68397f = z2;
            this.f68398g = j3;
            this.f68399h = j4;
        }

        /* synthetic */ PostCrashReportThread(CommunicationManager communicationManager, ServerConfiguration serverConfiguration, MonitoringDataPacket monitoringDataPacket, int i3, boolean z2, long j3, long j4, C70101 c70101) {
            this(serverConfiguration, monitoringDataPacket, i3, z2, j3, j4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public boolean m60927b() {
            return this.f68400i;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.f68400i = CommunicationManager.this.m60915v(this.f68394b, this.f68395c, this.f68396d, this.f68397f, this.f68398g, this.f68399h, false);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    enum SendState {
        NO_DATA,
        DATA_NOT_SENT,
        MORE_DATA_AVAILABLE,
        FINISHED
    }

    /* JADX INFO: loaded from: classes8.dex */
    protected class WriteLock {

        /* JADX INFO: renamed from: a */
        private File f68407a;

        private WriteLock() {
        }

        /* synthetic */ WriteLock(CommunicationManager communicationManager, C70101 c70101) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public boolean m60928a() {
            boolean z2 = false;
            try {
                File file = new File(AdkSettings.m60857e().m60860d().getCacheDir() + File.separator + "Write.lock");
                boolean zExists = file.exists();
                if (!zExists || CommunicationManager.this.f68377d.m61059c() - file.lastModified() <= ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) {
                    z2 = zExists;
                } else {
                    file.delete();
                    if (Global.f68523b) {
                        Utility.m61509r(CommunicationManager.f68373r, "Force taking write lock");
                    }
                }
                if (!z2) {
                    try {
                        if (file.createNewFile()) {
                            file.deleteOnExit();
                            this.f68407a = file;
                        } else {
                            z2 = true;
                        }
                    } catch (IOException e3) {
                        if (Global.f68523b) {
                            Utility.m61511t(CommunicationManager.f68373r, e3.toString());
                        }
                    }
                }
                return !z2;
            } catch (Exception e4) {
                if (Global.f68523b) {
                    Utility.m61511t(CommunicationManager.f68373r, e4.toString());
                }
                return false;
            }
        }

        /* JADX INFO: renamed from: b */
        void m60929b() {
            File file = this.f68407a;
            if (file != null) {
                file.delete();
                this.f68407a = null;
            }
        }
    }

    CommunicationManager(CalloutTable calloutTable) {
        this.f68387n = calloutTable;
    }

    /* JADX INFO: renamed from: F */
    private void m60894F(Session session) {
        if (Global.f68523b) {
            Utility.m61509r(f68373r, "updateMultiplicityForEvents begin @" + session.m61327h());
        }
        DatabaseWriteQueue.m61352c().m61354b();
        this.f68374a.m61350l(session);
        if (Global.f68523b) {
            Utility.m61509r(f68373r, "updateMultiplicityForEvents end @" + session.m61327h());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public void m60909o(boolean z2) {
        if (Global.f68523b) {
            Utility.m61509r(f68373r, String.format("EventSender active ... mForceSendEvent=%b mForceUemUpdate=%b", Boolean.valueOf(this.f68380g.get()), Boolean.valueOf(this.f68379f.get())));
        }
        ServerConfiguration serverConfigurationM60861f = AdkSettings.m60857e().m60861f();
        if (!z2) {
            this.f68374a.m61343e(this.f68377d.m61059c(), serverConfigurationM60861f.m61195B());
            return;
        }
        Session sessionM61316b = Session.m61316b();
        if (!sessionM61316b.m61333n() || !this.f68380g.compareAndSet(true, false)) {
            if (this.f68379f.get()) {
                m60910q(serverConfigurationM60861f, sessionM61316b);
                return;
            } else {
                if (sessionM61316b.m61333n() || !this.f68380g.get()) {
                    return;
                }
                m60910q(serverConfigurationM60861f, sessionM61316b);
                return;
            }
        }
        int i3 = C70101.f68391a[m60925z(serverConfigurationM60861f, sessionM61316b.f68765b).ordinal()];
        if (i3 == 1) {
            m60912s(serverConfigurationM60861f);
            return;
        }
        if (i3 == 2) {
            this.f68380g.set(true);
            m60912s(serverConfigurationM60861f);
        } else if (i3 == 3) {
            this.f68380g.set(true);
        } else if (i3 == 4 && this.f68379f.get()) {
            m60910q(serverConfigurationM60861f, sessionM61316b);
        }
    }

    /* JADX INFO: renamed from: q */
    private void m60910q(ServerConfiguration serverConfiguration, Session session) {
        boolean zM61333n;
        this.f68374a.m61343e(this.f68377d.m61059c(), serverConfiguration.m61195B());
        try {
            boolean zM61333n2 = session.m61333n();
            ServerConfiguration serverConfigurationM61081f = this.f68375b.m61081f(serverConfiguration, !zM61333n2, AdkSettings.m60857e().f68353c, session);
            m60911r(serverConfiguration, serverConfigurationM61081f);
            if (!zM61333n2) {
                session.m61330k(serverConfigurationM61081f, this.f68390q);
                if (session.m61332m()) {
                    m60894F(session);
                } else {
                    this.f68374a.m61340b(session.f68765b, session.f68766c);
                }
                Core.m60951j(session);
            }
            zM61333n = Session.m61316b().m61333n();
        } catch (Exception e3) {
            if (Global.f68523b) {
                m60916x("beacon request failed", e3);
            }
            m60913t(e3);
            zM61333n = true;
        }
        if (zM61333n) {
            this.f68379f.set(false);
        }
        if (Global.f68523b) {
            Utility.m61509r(f68373r, String.format("UEM state update: UEM state: %b mForceUemUpdate: %b", Boolean.valueOf(this.f68381h.get()), Boolean.valueOf(this.f68379f.get())));
        }
    }

    /* JADX INFO: renamed from: r */
    private void m60911r(ServerConfiguration serverConfiguration, ServerConfiguration serverConfiguration2) {
        ConnectionAttemptMonitor connectionAttemptMonitor;
        this.f68381h.set(serverConfiguration2.m61196C());
        if (serverConfiguration2.m61210y() != ServerConfiguration.Status.ERROR) {
            AdkSettings.m60857e().f68354d.m61139o(serverConfiguration2);
        } else if (Global.f68523b) {
            Utility.m61509r(f68373r, "Received faulty settings that will turn the agent off");
        }
        Core.m60943b(serverConfiguration2);
        if (this.f68390q != null) {
            if (serverConfiguration2.m61211z() > serverConfiguration.m61211z()) {
                this.f68390q.m60868b(serverConfiguration2);
            }
            if (serverConfiguration2.m61198E()) {
                this.f68390q.m60867a(serverConfiguration2.m61208w());
            }
        }
        if (this.f68383j == null || (connectionAttemptMonitor = this.f68384k) == null) {
            return;
        }
        connectionAttemptMonitor.m60936g(true, false);
    }

    /* JADX INFO: renamed from: s */
    private void m60912s(ServerConfiguration serverConfiguration) {
        Session sessionM61316b = Session.m61316b();
        if (sessionM61316b.m61333n()) {
            this.f68379f.set(false);
        } else if (this.f68379f.get()) {
            m60910q(serverConfiguration, sessionM61316b);
        }
    }

    /* JADX INFO: renamed from: t */
    private void m60913t(Exception exc) {
        ConnectionAttemptMonitor connectionAttemptMonitor;
        List list;
        boolean z2 = exc instanceof InvalidResponseException;
        if (z2) {
            HttpResponse httpResponseM61073a = ((InvalidResponseException) exc).m61073a();
            if (httpResponseM61073a.f68557a == 429 && (list = (List) httpResponseM61073a.f68560d.get("Retry-After")) != null && !list.isEmpty()) {
                try {
                    int i3 = Integer.parseInt((String) list.get(0));
                    this.f68381h.set(false);
                    DatabaseWriteQueue.m61352c().m61354b();
                    Core.f68424g.m61339a();
                    ConnectionAttemptMonitor connectionAttemptMonitor2 = this.f68384k;
                    if (connectionAttemptMonitor2 != null) {
                        connectionAttemptMonitor2.m60937h(i3);
                        return;
                    }
                } catch (NumberFormatException e3) {
                    if (Global.f68523b) {
                        Utility.m61512u(f68373r, "can't parse Retry-After header", e3);
                    }
                }
            }
        }
        if (this.f68388o == null) {
            m60914u(false);
            return;
        }
        if (z2) {
            this.f68381h.set(false);
            if (this.f68383j != null && (connectionAttemptMonitor = this.f68384k) != null) {
                connectionAttemptMonitor.m60941l();
            }
        } else {
            m60914u(true);
        }
        if (this.f68389p.isShutdown()) {
            return;
        }
        this.f68389p.execute(new CommunicationProblemListenerTask(this.f68388o, exc));
    }

    /* JADX INFO: renamed from: u */
    private void m60914u(boolean z2) {
        ConnectionAttemptMonitor connectionAttemptMonitor;
        this.f68381h.set(false);
        if (this.f68383j == null || (connectionAttemptMonitor = this.f68384k) == null) {
            return;
        }
        connectionAttemptMonitor.m60936g(false, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public boolean m60915v(ServerConfiguration serverConfiguration, MonitoringDataPacket monitoringDataPacket, int i3, boolean z2, long j3, long j4, boolean z3) {
        boolean zM60876a;
        try {
            if (AdkSettings.m60857e().f68352b.get() || AdkSettings.m60857e().f68351a.get() || !z2) {
                zM60876a = false;
            } else {
                zM60876a = BasicSegment.m60876a(monitoringDataPacket);
                if (zM60876a) {
                    try {
                        AdkSettings.m60857e().f68351a.set(true);
                    } catch (Exception e3) {
                        e = e3;
                        if (zM60876a) {
                            AdkSettings.m60857e().f68351a.set(false);
                        }
                        if (Global.f68523b) {
                            m60916x("data request failed", e);
                        }
                        m60913t(e);
                        return false;
                    }
                }
            }
            ServerConfiguration serverConfigurationM61082g = this.f68375b.m61082g(serverConfiguration, monitoringDataPacket.m61074a(), i3, j3, j4, z3);
            if (zM60876a) {
                AdkSettings.m60857e().m60864i(true);
                AdkSettings.m60857e().f68351a.set(false);
            }
            m60911r(serverConfiguration, serverConfigurationM61082g);
            return true;
        } catch (Exception e4) {
            e = e4;
            zM60876a = false;
        }
    }

    /* JADX INFO: renamed from: x */
    private void m60916x(String str, Exception exc) {
        if (!(exc instanceof UnknownHostException)) {
            Utility.m61510s(f68373r, str, exc);
            return;
        }
        String str2 = f68373r;
        Utility.m61509r(str2, str);
        Utility.m61509r(str2, exc.toString());
    }

    /* JADX INFO: renamed from: A */
    protected void m60917A(long j3) {
        ThreadPoolExecutor threadPoolExecutor = this.f68389p;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.shutdownNow();
        }
        this.f68381h.set(false);
        Thread thread = this.f68382i;
        if (Global.f68523b) {
            Utility.m61509r(f68373r, String.format("Shutdown allocated time: %s ms threadId=%s", Long.valueOf(j3), Long.valueOf(thread.getId())));
        }
        long jM61059c = this.f68377d.m61059c();
        synchronized (thread) {
            this.f68380g.set(true);
            this.f68385l = false;
            thread.notify();
        }
        if (thread.isAlive()) {
            try {
                thread.join(j3);
            } catch (InterruptedException e3) {
                if (Global.f68523b) {
                    Utility.m61512u(f68373r, String.format("Thread to send final events Interrupted, allotted time: %s ms", Long.valueOf(j3)), e3);
                }
            }
            if (thread.isAlive() && Global.f68523b) {
                Utility.m61511t(f68373r, String.format("Thread to send final events didn't complete in allotted time:%s ms", Long.valueOf(j3)));
            }
        }
        this.f68375b.m61080e();
        if (Global.f68523b) {
            Utility.m61509r(f68373r, String.format("Shutdown took: %s ms threadID=%s", Long.valueOf(this.f68377d.m61059c() - jM61059c), Long.valueOf(thread.getId())));
        }
    }

    /* JADX INFO: renamed from: B */
    void m60918B(Session session) {
        this.f68379f.set(session.m61332m());
    }

    /* JADX INFO: renamed from: C */
    synchronized void m60919C(boolean z2) {
        ConnectionAttemptMonitor connectionAttemptMonitor;
        try {
            if (this.f68383j != null) {
                return;
            }
            if (z2 || (connectionAttemptMonitor = this.f68384k) == null) {
                this.f68384k = new ConnectionAttemptMonitor(3);
            } else {
                connectionAttemptMonitor.m60939j();
            }
            Timer timer = new Timer(f68373r);
            this.f68383j = timer;
            timer.schedule(new DataSendTimerTask(), this.f68385l ? 0L : 100L, 10000L);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: D */
    void m60920D(DataAccessObject dataAccessObject, Configuration configuration, AgentStateListener agentStateListener) {
        this.f68374a = dataAccessObject;
        this.f68390q = agentStateListener;
        this.f68388o = configuration.f68600t;
        dataAccessObject.m61343e(this.f68377d.m61059c(), AdkSettings.m60857e().m60861f().m61195B());
        if (this.f68388o != null) {
            this.f68389p = new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
        }
        this.f68375b = new RequestExecutor(new CommHandler(), configuration, new ServerConfigurationManager(configuration.f68582b));
        Thread thread = this.f68382i;
        if (thread != null && thread.isAlive()) {
            try {
                this.f68382i.interrupt();
            } catch (Exception e3) {
                if (Global.f68523b) {
                    Utility.m61512u(f68373r, "event sender thread problem", e3);
                }
            }
        }
        EventSenderThread eventSenderThread = new EventSenderThread(this, null);
        this.f68382i = eventSenderThread;
        eventSenderThread.start();
        this.f68381h.set(true);
    }

    /* JADX INFO: renamed from: E */
    protected synchronized void m60921E() {
        try {
            Timer timer = this.f68383j;
            if (timer != null) {
                timer.cancel();
                this.f68383j.purge();
            }
            this.f68383j = null;
            this.f68387n.m60887e();
            ConnectionAttemptMonitor connectionAttemptMonitor = this.f68384k;
            if (connectionAttemptMonitor != null) {
                connectionAttemptMonitor.m60933c();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: p */
    protected void m60922p() {
        synchronized (this.f68382i) {
            this.f68380g.set(true);
            this.f68382i.notify();
        }
    }

    /* JADX INFO: renamed from: w */
    boolean m60923w() {
        return this.f68381h.get();
    }

    /* JADX INFO: renamed from: y */
    boolean m60924y(CustomSegment customSegment, int i3, Session session) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(customSegment.mo60969e().toString());
        MonitoringDataPacket monitoringDataPacket = new MonitoringDataPacket(Core.m60949h(customSegment.f68447h) + new BasicSegment.UpdatableDataGenerator().m60882a(session.f68764a, session.f68768e), arrayList);
        boolean z2 = Thread.currentThread() == Looper.getMainLooper().getThread();
        boolean z3 = customSegment.m60980m() == 0;
        ServerConfiguration serverConfigurationM60861f = AdkSettings.m60857e().m60861f();
        if (!z2) {
            return m60915v(serverConfigurationM60861f, monitoringDataPacket, i3, z3, session.f68765b, session.f68766c, false);
        }
        PostCrashReportThread postCrashReportThread = new PostCrashReportThread(this, serverConfigurationM60861f, monitoringDataPacket, i3, z3, session.f68765b, session.f68766c, null);
        postCrashReportThread.start();
        try {
            postCrashReportThread.join(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        } catch (InterruptedException e3) {
            if (Global.f68523b) {
                Utility.m61512u(f68373r, "crash reporting thread problem", e3);
            }
        }
        return postCrashReportThread.m60927b();
    }

    /* JADX INFO: renamed from: z */
    SendState m60925z(ServerConfiguration serverConfiguration, long j3) {
        SendState sendState;
        String str;
        StringBuilder sb;
        if (!this.f68378e.m60928a()) {
            return SendState.NO_DATA;
        }
        try {
            long jM61059c = this.f68377d.m61059c();
            if (Global.f68523b) {
                Utility.m61509r(f68373r, "sendMonitoringData begin @" + jM61059c);
            }
            DatabaseWriteQueue.m61352c().m61354b();
            this.f68374a.m61343e(jM61059c, serverConfiguration.m61195B());
            if (serverConfiguration.m61195B()) {
                this.f68374a.m61342d(serverConfiguration.m61203r());
            }
            MonitoringDataEntity monitoringDataEntityM61346h = this.f68374a.m61346h(serverConfiguration.m61199F(), this.f68376c, jM61059c);
            if (monitoringDataEntityM61346h == null) {
                sendState = SendState.NO_DATA;
                if (Global.f68523b) {
                    str = f68373r;
                    sb = new StringBuilder();
                    sb.append("sendMonitoringData end @");
                    sb.append(this.f68377d.m61059c());
                    Utility.m61509r(str, sb.toString());
                }
            } else {
                boolean z2 = !monitoringDataEntityM61346h.f68807g;
                long j4 = monitoringDataEntityM61346h.f68801a;
                if (m60915v(serverConfiguration, monitoringDataEntityM61346h.f68806f, monitoringDataEntityM61346h.f68804d, j4 == j3, j4, monitoringDataEntityM61346h.f68802b, z2)) {
                    this.f68374a.m61344f(monitoringDataEntityM61346h);
                    sendState = monitoringDataEntityM61346h.f68807g ? SendState.FINISHED : SendState.MORE_DATA_AVAILABLE;
                    if (Global.f68523b) {
                        str = f68373r;
                        sb = new StringBuilder();
                        sb.append("sendMonitoringData end @");
                        sb.append(this.f68377d.m61059c());
                        Utility.m61509r(str, sb.toString());
                    }
                } else {
                    sendState = SendState.DATA_NOT_SENT;
                    if (Global.f68523b) {
                        str = f68373r;
                        sb = new StringBuilder();
                        sb.append("sendMonitoringData end @");
                        sb.append(this.f68377d.m61059c());
                        Utility.m61509r(str, sb.toString());
                    }
                }
            }
            return sendState;
        } finally {
            if (Global.f68523b) {
                Utility.m61509r(f68373r, "sendMonitoringData end @" + this.f68377d.m61059c());
            }
            this.f68378e.m60929b();
        }
    }
}
