package com.google.firebase.database.connection;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.database.connection.util.RetryHelper;
import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.util.GAuthToken;
import com.json.C12918ad;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class PersistentConnectionImpl implements Connection.Delegate, PersistentConnection {

    /* JADX INFO: renamed from: H */
    private static long f90150H;

    /* JADX INFO: renamed from: A */
    private String f90151A;

    /* JADX INFO: renamed from: F */
    private long f90156F;

    /* JADX INFO: renamed from: G */
    private boolean f90157G;

    /* JADX INFO: renamed from: a */
    private final PersistentConnection.Delegate f90158a;

    /* JADX INFO: renamed from: b */
    private final HostInfo f90159b;

    /* JADX INFO: renamed from: c */
    private String f90160c;

    /* JADX INFO: renamed from: f */
    private long f90163f;

    /* JADX INFO: renamed from: g */
    private Connection f90164g;

    /* JADX INFO: renamed from: l */
    private Map f90169l;

    /* JADX INFO: renamed from: m */
    private List f90170m;

    /* JADX INFO: renamed from: n */
    private Map f90171n;

    /* JADX INFO: renamed from: o */
    private Map f90172o;

    /* JADX INFO: renamed from: p */
    private Map f90173p;

    /* JADX INFO: renamed from: q */
    private String f90174q;

    /* JADX INFO: renamed from: r */
    private boolean f90175r;

    /* JADX INFO: renamed from: s */
    private String f90176s;

    /* JADX INFO: renamed from: t */
    private boolean f90177t;

    /* JADX INFO: renamed from: u */
    private final ConnectionContext f90178u;

    /* JADX INFO: renamed from: v */
    private final ConnectionTokenProvider f90179v;

    /* JADX INFO: renamed from: w */
    private final ConnectionTokenProvider f90180w;

    /* JADX INFO: renamed from: x */
    private final ScheduledExecutorService f90181x;

    /* JADX INFO: renamed from: y */
    private final LogWrapper f90182y;

    /* JADX INFO: renamed from: z */
    private final RetryHelper f90183z;

    /* JADX INFO: renamed from: d */
    private HashSet f90161d = new HashSet();

    /* JADX INFO: renamed from: e */
    private boolean f90162e = true;

    /* JADX INFO: renamed from: h */
    private ConnectionState f90165h = ConnectionState.Disconnected;

    /* JADX INFO: renamed from: i */
    private long f90166i = 0;

    /* JADX INFO: renamed from: j */
    private long f90167j = 0;

    /* JADX INFO: renamed from: k */
    private long f90168k = 0;

    /* JADX INFO: renamed from: B */
    private long f90152B = 0;

    /* JADX INFO: renamed from: C */
    private int f90153C = 0;

    /* JADX INFO: renamed from: D */
    private int f90154D = 0;

    /* JADX INFO: renamed from: E */
    private ScheduledFuture f90155E = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes12.dex */
    interface ConnectionRequestCallback {
        /* JADX INFO: renamed from: a */
        void mo84031a(Map map);
    }

    /* JADX INFO: loaded from: classes10.dex */
    private enum ConnectionState {
        Disconnected,
        GettingToken,
        Connecting,
        Authenticating,
        Connected
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static class OutstandingDisconnect {

        /* JADX INFO: renamed from: a */
        private final String f90210a;

        /* JADX INFO: renamed from: b */
        private final List f90211b;

        /* JADX INFO: renamed from: c */
        private final Object f90212c;

        /* JADX INFO: renamed from: d */
        private final RequestResultCallback f90213d;

        private OutstandingDisconnect(String str, List list, Object obj, RequestResultCallback requestResultCallback) {
            this.f90210a = str;
            this.f90211b = list;
            this.f90212c = obj;
            this.f90213d = requestResultCallback;
        }

        /* JADX INFO: renamed from: b */
        public String m84034b() {
            return this.f90210a;
        }

        /* JADX INFO: renamed from: c */
        public Object m84035c() {
            return this.f90212c;
        }

        /* JADX INFO: renamed from: d */
        public RequestResultCallback m84036d() {
            return this.f90213d;
        }

        /* JADX INFO: renamed from: e */
        public List m84037e() {
            return this.f90211b;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class OutstandingGet {

        /* JADX INFO: renamed from: a */
        private final Map f90214a;

        /* JADX INFO: renamed from: b */
        private final ConnectionRequestCallback f90215b;

        /* JADX INFO: renamed from: c */
        private boolean f90216c;

        private OutstandingGet(String str, Map map, ConnectionRequestCallback connectionRequestCallback) {
            this.f90214a = map;
            this.f90215b = connectionRequestCallback;
            this.f90216c = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public ConnectionRequestCallback m84041d() {
            return this.f90215b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public Map m84042e() {
            return this.f90214a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public boolean m84043f() {
            if (this.f90216c) {
                return false;
            }
            this.f90216c = true;
            return true;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static class OutstandingListen {

        /* JADX INFO: renamed from: a */
        private final RequestResultCallback f90217a;

        /* JADX INFO: renamed from: b */
        private final QuerySpec f90218b;

        /* JADX INFO: renamed from: c */
        private final ListenHashProvider f90219c;

        /* JADX INFO: renamed from: d */
        private final Long f90220d;

        private OutstandingListen(RequestResultCallback requestResultCallback, QuerySpec querySpec, Long l2, ListenHashProvider listenHashProvider) {
            this.f90217a = requestResultCallback;
            this.f90218b = querySpec;
            this.f90219c = listenHashProvider;
            this.f90220d = l2;
        }

        /* JADX INFO: renamed from: c */
        public ListenHashProvider m84046c() {
            return this.f90219c;
        }

        /* JADX INFO: renamed from: d */
        public QuerySpec m84047d() {
            return this.f90218b;
        }

        /* JADX INFO: renamed from: e */
        public Long m84048e() {
            return this.f90220d;
        }

        public String toString() {
            return this.f90218b.toString() + " (Tag: " + this.f90220d + ")";
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static class OutstandingPut {

        /* JADX INFO: renamed from: a */
        private String f90221a;

        /* JADX INFO: renamed from: b */
        private Map f90222b;

        /* JADX INFO: renamed from: c */
        private RequestResultCallback f90223c;

        /* JADX INFO: renamed from: d */
        private boolean f90224d;

        private OutstandingPut(String str, Map map, RequestResultCallback requestResultCallback) {
            this.f90221a = str;
            this.f90222b = map;
            this.f90223c = requestResultCallback;
        }

        /* JADX INFO: renamed from: b */
        public String m84050b() {
            return this.f90221a;
        }

        /* JADX INFO: renamed from: c */
        public RequestResultCallback m84051c() {
            return this.f90223c;
        }

        /* JADX INFO: renamed from: d */
        public Map m84052d() {
            return this.f90222b;
        }

        /* JADX INFO: renamed from: e */
        public void m84053e() {
            this.f90224d = true;
        }

        /* JADX INFO: renamed from: f */
        public boolean m84054f() {
            return this.f90224d;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static class QuerySpec {

        /* JADX INFO: renamed from: a */
        private final List f90225a;

        /* JADX INFO: renamed from: b */
        private final Map f90226b;

        public QuerySpec(List list, Map map) {
            this.f90225a = list;
            this.f90226b = map;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof QuerySpec)) {
                return false;
            }
            QuerySpec querySpec = (QuerySpec) obj;
            if (this.f90225a.equals(querySpec.f90225a)) {
                return this.f90226b.equals(querySpec.f90226b);
            }
            return false;
        }

        public int hashCode() {
            return (this.f90225a.hashCode() * 31) + this.f90226b.hashCode();
        }

        public String toString() {
            return ConnectionUtils.m83930d(this.f90225a) + " (params: " + this.f90226b + ")";
        }
    }

    public PersistentConnectionImpl(ConnectionContext connectionContext, HostInfo hostInfo, PersistentConnection.Delegate delegate) {
        this.f90158a = delegate;
        this.f90178u = connectionContext;
        ScheduledExecutorService scheduledExecutorServiceM83921e = connectionContext.m83921e();
        this.f90181x = scheduledExecutorServiceM83921e;
        this.f90179v = connectionContext.m83919c();
        this.f90180w = connectionContext.m83917a();
        this.f90159b = hostInfo;
        this.f90173p = new HashMap();
        this.f90169l = new HashMap();
        this.f90171n = new HashMap();
        this.f90172o = new ConcurrentHashMap();
        this.f90170m = new ArrayList();
        this.f90183z = new RetryHelper.Builder(scheduledExecutorServiceM83921e, connectionContext.m83922f(), "ConnectionRetryHelper").m84099d(1000L).m84100e(1.3d).m84098c(30000L).m84097b(0.7d).m84096a();
        long j3 = f90150H;
        f90150H = 1 + j3;
        this.f90182y = new LogWrapper(connectionContext.m83922f(), "PersistentConnection", "pc_" + j3);
        this.f90151A = null;
        m83992V();
    }

    /* JADX INFO: renamed from: A */
    static /* synthetic */ int m83959A(PersistentConnectionImpl persistentConnectionImpl) {
        int i3 = persistentConnectionImpl.f90153C;
        persistentConnectionImpl.f90153C = i3 + 1;
        return i3;
    }

    /* JADX INFO: renamed from: A0 */
    private void m83960A0(final OutstandingListen outstandingListen) {
        HashMap map = new HashMap();
        map.put(TtmlNode.TAG_P, ConnectionUtils.m83930d(outstandingListen.m84047d().f90225a));
        Long lM84048e = outstandingListen.m84048e();
        if (lM84048e != null) {
            map.put(CampaignEx.JSON_KEY_AD_Q, outstandingListen.f90218b.f90226b);
            map.put("t", lM84048e);
        }
        ListenHashProvider listenHashProviderM84046c = outstandingListen.m84046c();
        map.put("h", listenHashProviderM84046c.mo83936a());
        if (listenHashProviderM84046c.mo83938c()) {
            CompoundHash compoundHashMo83937b = listenHashProviderM84046c.mo83937b();
            ArrayList arrayList = new ArrayList();
            Iterator it = compoundHashMo83937b.m83896b().iterator();
            while (it.hasNext()) {
                arrayList.add(ConnectionUtils.m83930d((List) it.next()));
            }
            HashMap map2 = new HashMap();
            map2.put("hs", compoundHashMo83937b.m83895a());
            map2.put("ps", arrayList);
            map.put("ch", map2);
        }
        m84017u0(CampaignEx.JSON_KEY_AD_Q, map, new ConnectionRequestCallback() { // from class: com.google.firebase.database.connection.PersistentConnectionImpl.7
            @Override // com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionRequestCallback
            /* JADX INFO: renamed from: a */
            public void mo84031a(Map map3) {
                String str = (String) map3.get("s");
                if (str.equals("ok")) {
                    Map map4 = (Map) map3.get(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D);
                    if (map4.containsKey("w")) {
                        PersistentConnectionImpl.this.m83983M0((List) map4.get("w"), outstandingListen.f90218b);
                    }
                }
                if (((OutstandingListen) PersistentConnectionImpl.this.f90173p.get(outstandingListen.m84047d())) == outstandingListen) {
                    if (str.equals("ok")) {
                        outstandingListen.f90217a.mo84060a(null, null);
                        return;
                    }
                    PersistentConnectionImpl.this.m84011q0(outstandingListen.m84047d());
                    outstandingListen.f90217a.mo84060a(str, (String) map3.get(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D));
                }
            }
        });
    }

    /* JADX INFO: renamed from: B0 */
    private void m83962B0(String str, List list, Object obj, final RequestResultCallback requestResultCallback) {
        HashMap map = new HashMap();
        map.put(TtmlNode.TAG_P, ConnectionUtils.m83930d(list));
        map.put(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, obj);
        m84017u0(str, map, new ConnectionRequestCallback() { // from class: com.google.firebase.database.connection.PersistentConnectionImpl.3
            @Override // com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionRequestCallback
            /* JADX INFO: renamed from: a */
            public void mo84031a(Map map2) {
                String str2;
                String str3 = (String) map2.get("s");
                if (str3.equals("ok")) {
                    str3 = null;
                    str2 = null;
                } else {
                    str2 = (String) map2.get(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D);
                }
                RequestResultCallback requestResultCallback2 = requestResultCallback;
                if (requestResultCallback2 != null) {
                    requestResultCallback2.mo84060a(str3, str2);
                }
            }
        });
    }

    /* JADX INFO: renamed from: C0 */
    private void m83964C0(final long j3) {
        ConnectionUtils.m83928b(m83989S(), "sendPut called when we can't send writes (we're disconnected or writes are paused).", new Object[0]);
        final OutstandingPut outstandingPut = (OutstandingPut) this.f90171n.get(Long.valueOf(j3));
        final RequestResultCallback requestResultCallbackM84051c = outstandingPut.m84051c();
        final String strM84050b = outstandingPut.m84050b();
        outstandingPut.m84053e();
        m84017u0(strM84050b, outstandingPut.m84052d(), new ConnectionRequestCallback() { // from class: com.google.firebase.database.connection.PersistentConnectionImpl.5
            @Override // com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionRequestCallback
            /* JADX INFO: renamed from: a */
            public void mo84031a(Map map) {
                if (PersistentConnectionImpl.this.f90182y.m84764f()) {
                    PersistentConnectionImpl.this.f90182y.m84761b(strM84050b + " response: " + map, new Object[0]);
                }
                if (((OutstandingPut) PersistentConnectionImpl.this.f90171n.get(Long.valueOf(j3))) == outstandingPut) {
                    PersistentConnectionImpl.this.f90171n.remove(Long.valueOf(j3));
                    if (requestResultCallbackM84051c != null) {
                        String str = (String) map.get("s");
                        if (str.equals("ok")) {
                            requestResultCallbackM84051c.mo84060a(null, null);
                        } else {
                            requestResultCallbackM84051c.mo84060a(str, (String) map.get(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D));
                        }
                    }
                } else if (PersistentConnectionImpl.this.f90182y.m84764f()) {
                    PersistentConnectionImpl.this.f90182y.m84761b("Ignoring on complete for put " + j3 + " because it was removed already.", new Object[0]);
                }
                PersistentConnectionImpl.this.m83992V();
            }
        });
    }

    /* JADX INFO: renamed from: D0 */
    private void m83966D0(String str, boolean z2, Map map, ConnectionRequestCallback connectionRequestCallback) {
        long jM84004i0 = m84004i0();
        HashMap map2 = new HashMap();
        map2.put("r", Long.valueOf(jM84004i0));
        map2.put("a", str);
        map2.put(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, map);
        this.f90164g.m83909m(map2, z2);
        this.f90169l.put(Long.valueOf(jM84004i0), connectionRequestCallback);
    }

    /* JADX INFO: renamed from: E0 */
    private void m83968E0(Map map) {
        if (map.isEmpty()) {
            if (this.f90182y.m84764f()) {
                this.f90182y.m84761b("Not sending stats because stats are empty", new Object[0]);
            }
        } else {
            HashMap map2 = new HashMap();
            map2.put("c", map);
            m84017u0("s", map2, new ConnectionRequestCallback() { // from class: com.google.firebase.database.connection.PersistentConnectionImpl.8
                @Override // com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionRequestCallback
                /* JADX INFO: renamed from: a */
                public void mo84031a(Map map3) {
                    String str = (String) map3.get("s");
                    if (str.equals("ok")) {
                        return;
                    }
                    String str2 = (String) map3.get(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D);
                    if (PersistentConnectionImpl.this.f90182y.m84764f()) {
                        PersistentConnectionImpl.this.f90182y.m84761b("Failed to send stats: " + str + " (message: " + str2 + ")", new Object[0]);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: F0 */
    private void m83970F0() {
        ConnectionUtils.m83928b(m83991U(), "Must be connected to send unauth.", new Object[0]);
        ConnectionUtils.m83928b(this.f90176s == null, "App check token must not be set.", new Object[0]);
        m84017u0("unappcheck", Collections.emptyMap(), null);
    }

    /* JADX INFO: renamed from: G0 */
    private void m83972G0() {
        ConnectionUtils.m83928b(m83991U(), "Must be connected to send unauth.", new Object[0]);
        ConnectionUtils.m83928b(this.f90174q == null, "Auth token must not be set.", new Object[0]);
        m84017u0("unauth", Collections.emptyMap(), null);
    }

    /* JADX INFO: renamed from: H0 */
    private void m83974H0(OutstandingListen outstandingListen) {
        HashMap map = new HashMap();
        map.put(TtmlNode.TAG_P, ConnectionUtils.m83930d(outstandingListen.f90218b.f90225a));
        Long lM84048e = outstandingListen.m84048e();
        if (lM84048e != null) {
            map.put(CampaignEx.JSON_KEY_AD_Q, outstandingListen.m84047d().f90226b);
            map.put("t", lM84048e);
        }
        m84017u0(C13832nb.f102296q, map, null);
    }

    /* JADX INFO: renamed from: J0 */
    private void m83977J0() {
        if (m84028I0()) {
            ConnectionState connectionState = this.f90165h;
            ConnectionUtils.m83928b(connectionState == ConnectionState.Disconnected, "Not in disconnected state: %s", connectionState);
            final boolean z2 = this.f90175r;
            final boolean z3 = this.f90177t;
            this.f90182y.m84761b("Scheduling connection attempt", new Object[0]);
            this.f90175r = false;
            this.f90177t = false;
            this.f90183z.m84093c(new Runnable() { // from class: com.google.firebase.database.connection.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f90254b.m84003h0(z2, z3);
                }
            });
        }
    }

    /* JADX INFO: renamed from: K0 */
    private void m83979K0() {
        m84019v0(false);
    }

    /* JADX INFO: renamed from: L0 */
    private void m83981L0() {
        m84023x0(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M0 */
    public void m83983M0(List list, QuerySpec querySpec) {
        if (list.contains("no_index")) {
            String str = "\".indexOn\": \"" + querySpec.f90226b.get("i") + '\"';
            this.f90182y.m84765i("Using an unspecified index. Your data will be downloaded and filtered on the client. Consider adding '" + str + "' at " + ConnectionUtils.m83930d(querySpec.f90225a) + " to your security and Firebase Database rules for better performance");
        }
    }

    /* JADX INFO: renamed from: R */
    private boolean m83988R() {
        return this.f90165h == ConnectionState.Connected;
    }

    /* JADX INFO: renamed from: S */
    private boolean m83989S() {
        return this.f90165h == ConnectionState.Connected;
    }

    /* JADX INFO: renamed from: T */
    private void m83990T() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f90171n.entrySet().iterator();
        while (it.hasNext()) {
            OutstandingPut outstandingPut = (OutstandingPut) ((Map.Entry) it.next()).getValue();
            if (outstandingPut.m84052d().containsKey("h") && outstandingPut.m84054f()) {
                arrayList.add(outstandingPut);
                it.remove();
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((OutstandingPut) it2.next()).m84051c().mo84060a("disconnected", null);
        }
    }

    /* JADX INFO: renamed from: U */
    private boolean m83991U() {
        ConnectionState connectionState = this.f90165h;
        return connectionState == ConnectionState.Authenticating || connectionState == ConnectionState.Connected;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public void m83992V() {
        if (m83998b0()) {
            ScheduledFuture scheduledFuture = this.f90155E;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            this.f90155E = this.f90181x.schedule(new Runnable() { // from class: com.google.firebase.database.connection.PersistentConnectionImpl.9
                @Override // java.lang.Runnable
                public void run() {
                    PersistentConnectionImpl.this.f90155E = null;
                    if (PersistentConnectionImpl.this.m83997a0()) {
                        PersistentConnectionImpl.this.mo83948o("connection_idle");
                    } else {
                        PersistentConnectionImpl.this.m83992V();
                    }
                }
            }, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS, TimeUnit.MILLISECONDS);
            return;
        }
        if (m84029c0("connection_idle")) {
            ConnectionUtils.m83927a(!m83998b0());
            mo83949p("connection_idle");
        }
    }

    /* JADX INFO: renamed from: W */
    private Task m83993W(boolean z2) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f90182y.m84761b("Trying to fetch app check token", new Object[0]);
        this.f90180w.mo83926a(z2, new ConnectionTokenProvider.GetTokenCallback() { // from class: com.google.firebase.database.connection.PersistentConnectionImpl.2
            @Override // com.google.firebase.database.connection.ConnectionTokenProvider.GetTokenCallback
            public void onError(String str) {
                taskCompletionSource.setException(new Exception(str));
            }

            @Override // com.google.firebase.database.connection.ConnectionTokenProvider.GetTokenCallback
            public void onSuccess(String str) {
                taskCompletionSource.setResult(str);
            }
        });
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: X */
    private Task m83994X(boolean z2) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f90182y.m84761b("Trying to fetch auth token", new Object[0]);
        this.f90179v.mo83926a(z2, new ConnectionTokenProvider.GetTokenCallback() { // from class: com.google.firebase.database.connection.PersistentConnectionImpl.1
            @Override // com.google.firebase.database.connection.ConnectionTokenProvider.GetTokenCallback
            public void onError(String str) {
                taskCompletionSource.setException(new Exception(str));
            }

            @Override // com.google.firebase.database.connection.ConnectionTokenProvider.GetTokenCallback
            public void onSuccess(String str) {
                taskCompletionSource.setResult(str);
            }
        });
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: Y */
    private Map m83995Y(List list, Object obj, String str) {
        HashMap map = new HashMap();
        map.put(TtmlNode.TAG_P, ConnectionUtils.m83930d(list));
        map.put(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, obj);
        if (str != null) {
            map.put("h", str);
        }
        return map;
    }

    /* JADX INFO: renamed from: Z */
    private void m83996Z(long j3) {
        if (this.f90182y.m84764f()) {
            this.f90182y.m84761b("handling timestamp", new Object[0]);
        }
        long jCurrentTimeMillis = j3 - System.currentTimeMillis();
        HashMap map = new HashMap();
        map.put("serverTimeOffset", Long.valueOf(jCurrentTimeMillis));
        this.f90158a.mo83958f(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public boolean m83997a0() {
        return m83998b0() && System.currentTimeMillis() > this.f90156F + ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
    }

    /* JADX INFO: renamed from: b0 */
    private boolean m83998b0() {
        return this.f90173p.isEmpty() && this.f90172o.isEmpty() && this.f90169l.isEmpty() && !this.f90157G && this.f90171n.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public static /* synthetic */ void m83999d0(TaskCompletionSource taskCompletionSource, Map map) {
        if (((String) map.get("s")).equals("ok")) {
            taskCompletionSource.setResult(map.get(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D));
        } else {
            taskCompletionSource.setException(new Exception((String) map.get(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public /* synthetic */ void m84000e0(boolean z2, Map map) {
        String str = (String) map.get("s");
        if (str.equals("ok")) {
            this.f90154D = 0;
        } else {
            this.f90176s = null;
            this.f90177t = true;
            String str2 = (String) map.get(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D);
            this.f90182y.m84761b("App check failed: " + str + " (" + str2 + ")", new Object[0]);
        }
        if (z2) {
            m84013s0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public /* synthetic */ void m84001f0(long j3, Task task, Task task2, Void r8) {
        if (j3 != this.f90152B) {
            this.f90182y.m84761b("Ignoring getToken result, because this was not the latest attempt.", new Object[0]);
            return;
        }
        ConnectionState connectionState = this.f90165h;
        if (connectionState == ConnectionState.GettingToken) {
            this.f90182y.m84761b("Successfully fetched token, opening connection", new Object[0]);
            m84030o0((String) task.getResult(), (String) task2.getResult());
        } else if (connectionState == ConnectionState.Disconnected) {
            this.f90182y.m84761b("Not opening connection after token refresh, because connection was set to disconnected", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public /* synthetic */ void m84002g0(long j3, Exception exc) {
        if (j3 != this.f90152B) {
            this.f90182y.m84761b("Ignoring getToken error, because this was not the latest attempt.", new Object[0]);
            return;
        }
        this.f90165h = ConnectionState.Disconnected;
        this.f90182y.m84761b("Error fetching token: " + exc, new Object[0]);
        m83977J0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public /* synthetic */ void m84003h0(boolean z2, boolean z3) {
        ConnectionState connectionState = this.f90165h;
        ConnectionUtils.m83928b(connectionState == ConnectionState.Disconnected, "Not in disconnected state: %s", connectionState);
        this.f90165h = ConnectionState.GettingToken;
        final long j3 = this.f90152B + 1;
        this.f90152B = j3;
        final Task taskM83994X = m83994X(z2);
        final Task taskM83993W = m83993W(z3);
        Tasks.whenAll((Task<?>[]) new Task[]{taskM83994X, taskM83993W}).addOnSuccessListener(this.f90181x, new OnSuccessListener() { // from class: com.google.firebase.database.connection.d
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                this.f90258a.m84001f0(j3, taskM83994X, taskM83993W, (Void) obj);
            }
        }).addOnFailureListener(this.f90181x, new OnFailureListener() { // from class: com.google.firebase.database.connection.e
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                this.f90262a.m84002g0(j3, exc);
            }
        });
    }

    /* JADX INFO: renamed from: i0 */
    private long m84004i0() {
        long j3 = this.f90168k;
        this.f90168k = 1 + j3;
        return j3;
    }

    /* JADX INFO: renamed from: j0 */
    private void m84005j0(String str, String str2) {
        this.f90182y.m84761b("App check token revoked: " + str + " (" + str2 + ")", new Object[0]);
        this.f90176s = null;
        this.f90177t = true;
    }

    /* JADX INFO: renamed from: k0 */
    private void m84006k0(String str, String str2) {
        this.f90182y.m84761b("Auth token revoked: " + str + " (" + str2 + ")", new Object[0]);
        this.f90174q = null;
        this.f90175r = true;
        this.f90158a.mo83953a(false);
        this.f90164g.m83906c();
    }

    /* JADX INFO: renamed from: l0 */
    private void m84007l0(String str, Map map) {
        if (this.f90182y.m84764f()) {
            this.f90182y.m84761b("handleServerMessage: " + str + " " + map, new Object[0]);
        }
        if (str.equals(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D) || str.equals("m")) {
            boolean zEquals = str.equals("m");
            String str2 = (String) map.get(TtmlNode.TAG_P);
            Object obj = map.get(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D);
            Long lM83929c = ConnectionUtils.m83929c(map.get("t"));
            if (!zEquals || !(obj instanceof Map) || ((Map) obj).size() != 0) {
                this.f90158a.mo83957e(ConnectionUtils.m83931e(str2), obj, zEquals, lM83929c);
                return;
            }
            if (this.f90182y.m84764f()) {
                this.f90182y.m84761b("ignoring empty merge for path " + str2, new Object[0]);
                return;
            }
            return;
        }
        if (!str.equals("rm")) {
            if (str.equals("c")) {
                m84008m0(ConnectionUtils.m83931e((String) map.get(TtmlNode.TAG_P)));
                return;
            }
            if (str.equals(CampaignEx.KEY_ACTIVITY_PATH_AND_NAME)) {
                m84006k0((String) map.get("s"), (String) map.get(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D));
                return;
            }
            if (str.equals("apc")) {
                m84005j0((String) map.get("s"), (String) map.get(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D));
                return;
            }
            if (str.equals(C12918ad.f95476o0)) {
                m84009n0(map);
                return;
            }
            if (this.f90182y.m84764f()) {
                this.f90182y.m84761b("Unrecognized action from server: " + str, new Object[0]);
                return;
            }
            return;
        }
        String str3 = (String) map.get(TtmlNode.TAG_P);
        List listM83931e = ConnectionUtils.m83931e(str3);
        Object obj2 = map.get(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D);
        Long lM83929c2 = ConnectionUtils.m83929c(map.get("t"));
        ArrayList arrayList = new ArrayList();
        for (Map map2 : (List) obj2) {
            String str4 = (String) map2.get("s");
            String str5 = (String) map2.get("e");
            List listM83931e2 = null;
            List listM83931e3 = str4 != null ? ConnectionUtils.m83931e(str4) : null;
            if (str5 != null) {
                listM83931e2 = ConnectionUtils.m83931e(str5);
            }
            arrayList.add(new RangeMerge(listM83931e3, listM83931e2, map2.get("m")));
        }
        if (!arrayList.isEmpty()) {
            this.f90158a.mo83955c(listM83931e, arrayList, lM83929c2);
            return;
        }
        if (this.f90182y.m84764f()) {
            this.f90182y.m84761b("Ignoring empty range merge for path " + str3, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: m0 */
    private void m84008m0(List list) {
        Collection collectionM84012r0 = m84012r0(list);
        if (collectionM84012r0 != null) {
            Iterator it = collectionM84012r0.iterator();
            while (it.hasNext()) {
                ((OutstandingListen) it.next()).f90217a.mo84060a("permission_denied", null);
            }
        }
    }

    /* JADX INFO: renamed from: n0 */
    private void m84009n0(Map map) {
        this.f90182y.m84763e((String) map.get(NotificationCompat.CATEGORY_MESSAGE));
    }

    /* JADX INFO: renamed from: p0 */
    private void m84010p0(String str, List list, Object obj, String str2, RequestResultCallback requestResultCallback) {
        Map mapM83995Y = m83995Y(list, obj, str2);
        long j3 = this.f90166i;
        this.f90166i = 1 + j3;
        this.f90171n.put(Long.valueOf(j3), new OutstandingPut(str, mapM83995Y, requestResultCallback));
        if (m83989S()) {
            m83964C0(j3);
        }
        this.f90156F = System.currentTimeMillis();
        m83992V();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public OutstandingListen m84011q0(QuerySpec querySpec) {
        if (this.f90182y.m84764f()) {
            this.f90182y.m84761b("removing query " + querySpec, new Object[0]);
        }
        if (this.f90173p.containsKey(querySpec)) {
            OutstandingListen outstandingListen = (OutstandingListen) this.f90173p.get(querySpec);
            this.f90173p.remove(querySpec);
            m83992V();
            return outstandingListen;
        }
        if (!this.f90182y.m84764f()) {
            return null;
        }
        this.f90182y.m84761b("Trying to remove listener for QuerySpec " + querySpec + " but no listener exists.", new Object[0]);
        return null;
    }

    /* JADX INFO: renamed from: r0 */
    private Collection m84012r0(List list) {
        if (this.f90182y.m84764f()) {
            this.f90182y.m84761b("removing all listens at path " + list, new Object[0]);
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.f90173p.entrySet()) {
            QuerySpec querySpec = (QuerySpec) entry.getKey();
            OutstandingListen outstandingListen = (OutstandingListen) entry.getValue();
            if (querySpec.f90225a.equals(list)) {
                arrayList.add(outstandingListen);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f90173p.remove(((OutstandingListen) it.next()).m84047d());
        }
        m83992V();
        return arrayList;
    }

    /* JADX INFO: renamed from: s0 */
    private void m84013s0() {
        ConnectionState connectionState = this.f90165h;
        ConnectionUtils.m83928b(connectionState == ConnectionState.Connected, "Should be connected if we're restoring state, but we are: %s", connectionState);
        if (this.f90182y.m84764f()) {
            this.f90182y.m84761b("Restoring outstanding listens", new Object[0]);
        }
        for (OutstandingListen outstandingListen : this.f90173p.values()) {
            if (this.f90182y.m84764f()) {
                this.f90182y.m84761b("Restoring listen " + outstandingListen.m84047d(), new Object[0]);
            }
            m83960A0(outstandingListen);
        }
        if (this.f90182y.m84764f()) {
            this.f90182y.m84761b("Restoring writes.", new Object[0]);
        }
        ArrayList arrayList = new ArrayList(this.f90171n.keySet());
        Collections.sort(arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m83964C0(((Long) it.next()).longValue());
        }
        for (OutstandingDisconnect outstandingDisconnect : this.f90170m) {
            m83962B0(outstandingDisconnect.m84034b(), outstandingDisconnect.m84037e(), outstandingDisconnect.m84035c(), outstandingDisconnect.m84036d());
        }
        this.f90170m.clear();
        if (this.f90182y.m84764f()) {
            this.f90182y.m84761b("Restoring reads.", new Object[0]);
        }
        ArrayList arrayList2 = new ArrayList(this.f90172o.keySet());
        Collections.sort(arrayList2);
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            m84027z0((Long) it2.next());
        }
    }

    /* JADX INFO: renamed from: t0 */
    private void m84015t0() {
        if (this.f90182y.m84764f()) {
            this.f90182y.m84761b("calling restore tokens", new Object[0]);
        }
        ConnectionState connectionState = this.f90165h;
        ConnectionUtils.m83928b(connectionState == ConnectionState.Connecting, "Wanted to restore tokens, but was in wrong state: %s", connectionState);
        if (this.f90174q != null) {
            if (this.f90182y.m84764f()) {
                this.f90182y.m84761b("Restoring auth.", new Object[0]);
            }
            this.f90165h = ConnectionState.Authenticating;
            m84021w0();
            return;
        }
        if (this.f90182y.m84764f()) {
            this.f90182y.m84761b("Not restoring auth because auth token is null.", new Object[0]);
        }
        this.f90165h = ConnectionState.Connected;
        m84019v0(true);
    }

    /* JADX INFO: renamed from: u0 */
    private void m84017u0(String str, Map map, ConnectionRequestCallback connectionRequestCallback) {
        m83966D0(str, false, map, connectionRequestCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public void m84019v0(final boolean z2) {
        if (this.f90176s == null) {
            m84013s0();
            return;
        }
        ConnectionUtils.m83928b(m83991U(), "Must be connected to send auth, but was: %s", this.f90165h);
        if (this.f90182y.m84764f()) {
            this.f90182y.m84761b("Sending app check.", new Object[0]);
        }
        ConnectionRequestCallback connectionRequestCallback = new ConnectionRequestCallback() { // from class: com.google.firebase.database.connection.a
            @Override // com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionRequestCallback
            /* JADX INFO: renamed from: a */
            public final void mo84031a(Map map) {
                this.f90252a.m84000e0(z2, map);
            }
        };
        HashMap map = new HashMap();
        ConnectionUtils.m83928b(this.f90176s != null, "App check token must be set!", new Object[0]);
        map.put("token", this.f90176s);
        m83966D0("appcheck", true, map, connectionRequestCallback);
    }

    /* JADX INFO: renamed from: w0 */
    private void m84021w0() {
        m84023x0(true);
    }

    /* JADX INFO: renamed from: x0 */
    private void m84023x0(final boolean z2) {
        ConnectionUtils.m83928b(m83991U(), "Must be connected to send auth, but was: %s", this.f90165h);
        if (this.f90182y.m84764f()) {
            this.f90182y.m84761b("Sending auth.", new Object[0]);
        }
        ConnectionRequestCallback connectionRequestCallback = new ConnectionRequestCallback() { // from class: com.google.firebase.database.connection.PersistentConnectionImpl.4
            @Override // com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionRequestCallback
            /* JADX INFO: renamed from: a */
            public void mo84031a(Map map) {
                String str = (String) map.get("s");
                if (str.equals("ok")) {
                    PersistentConnectionImpl.this.f90165h = ConnectionState.Connected;
                    PersistentConnectionImpl.this.f90153C = 0;
                    PersistentConnectionImpl.this.m84019v0(z2);
                    return;
                }
                PersistentConnectionImpl.this.f90174q = null;
                PersistentConnectionImpl.this.f90175r = true;
                PersistentConnectionImpl.this.f90158a.mo83953a(false);
                String str2 = (String) map.get(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D);
                PersistentConnectionImpl.this.f90182y.m84761b("Authentication failed: " + str + " (" + str2 + ")", new Object[0]);
                PersistentConnectionImpl.this.f90164g.m83906c();
                if (str.equals("invalid_token")) {
                    PersistentConnectionImpl.m83959A(PersistentConnectionImpl.this);
                    if (PersistentConnectionImpl.this.f90153C >= 3) {
                        PersistentConnectionImpl.this.f90183z.m84094d();
                        PersistentConnectionImpl.this.f90182y.m84765i("Provided authentication credentials are invalid. This usually indicates your FirebaseApp instance was not initialized correctly. Make sure your google-services.json file has the correct firebase_url and api_key. You can re-download google-services.json from https://console.firebase.google.com/.");
                    }
                }
            }
        };
        HashMap map = new HashMap();
        GAuthToken gAuthTokenM84936c = GAuthToken.m84936c(this.f90174q);
        if (gAuthTokenM84936c == null) {
            map.put("cred", this.f90174q);
            m83966D0("auth", true, map, connectionRequestCallback);
        } else {
            map.put("cred", gAuthTokenM84936c.m84938b());
            if (gAuthTokenM84936c.m84937a() != null) {
                map.put("authvar", gAuthTokenM84936c.m84937a());
            }
            m83966D0("gauth", true, map, connectionRequestCallback);
        }
    }

    /* JADX INFO: renamed from: y0 */
    private void m84025y0() {
        HashMap map = new HashMap();
        if (this.f90178u.m83925i()) {
            map.put("persistence.android.enabled", 1);
        }
        map.put("sdk.android." + this.f90178u.m83920d().replace('.', '-'), 1);
        if (this.f90182y.m84764f()) {
            this.f90182y.m84761b("Sending first connection stats", new Object[0]);
        }
        m83968E0(map);
    }

    /* JADX INFO: renamed from: z0 */
    private void m84027z0(final Long l2) {
        ConnectionUtils.m83928b(m83988R(), "sendGet called when we can't send gets", new Object[0]);
        final OutstandingGet outstandingGet = (OutstandingGet) this.f90172o.get(l2);
        if (outstandingGet.m84043f() || !this.f90182y.m84764f()) {
            m84017u0("g", outstandingGet.m84042e(), new ConnectionRequestCallback() { // from class: com.google.firebase.database.connection.PersistentConnectionImpl.6
                @Override // com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionRequestCallback
                /* JADX INFO: renamed from: a */
                public void mo84031a(Map map) {
                    if (((OutstandingGet) PersistentConnectionImpl.this.f90172o.get(l2)) == outstandingGet) {
                        PersistentConnectionImpl.this.f90172o.remove(l2);
                        outstandingGet.m84041d().mo84031a(map);
                    } else if (PersistentConnectionImpl.this.f90182y.m84764f()) {
                        PersistentConnectionImpl.this.f90182y.m84761b("Ignoring on complete for get " + l2 + " because it was removed already.", new Object[0]);
                    }
                }
            });
            return;
        }
        this.f90182y.m84761b("get" + l2 + " cancelled, ignoring.", new Object[0]);
    }

    /* JADX INFO: renamed from: I0 */
    boolean m84028I0() {
        return this.f90161d.size() == 0;
    }

    @Override // com.google.firebase.database.connection.PersistentConnection
    /* JADX INFO: renamed from: a */
    public void mo83939a(List list, Map map, ListenHashProvider listenHashProvider, Long l2, RequestResultCallback requestResultCallback) {
        QuerySpec querySpec = new QuerySpec(list, map);
        if (this.f90182y.m84764f()) {
            this.f90182y.m84761b("Listening on " + querySpec, new Object[0]);
        }
        ConnectionUtils.m83928b(!this.f90173p.containsKey(querySpec), "listen() called twice for same QuerySpec.", new Object[0]);
        if (this.f90182y.m84764f()) {
            this.f90182y.m84761b("Adding listen query: " + querySpec, new Object[0]);
        }
        OutstandingListen outstandingListen = new OutstandingListen(requestResultCallback, querySpec, l2, listenHashProvider);
        this.f90173p.put(querySpec, outstandingListen);
        if (m83991U()) {
            m83960A0(outstandingListen);
        }
        m83992V();
    }

    @Override // com.google.firebase.database.connection.Connection.Delegate
    /* JADX INFO: renamed from: b */
    public void mo83910b(Map map) {
        if (map.containsKey("r")) {
            ConnectionRequestCallback connectionRequestCallback = (ConnectionRequestCallback) this.f90169l.remove(Long.valueOf(((Integer) map.get("r")).intValue()));
            if (connectionRequestCallback != null) {
                connectionRequestCallback.mo84031a((Map) map.get(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B));
                return;
            }
            return;
        }
        if (map.containsKey("error")) {
            return;
        }
        if (map.containsKey("a")) {
            m84007l0((String) map.get("a"), (Map) map.get(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B));
            return;
        }
        if (this.f90182y.m84764f()) {
            this.f90182y.m84761b("Ignoring unknown message: " + map, new Object[0]);
        }
    }

    @Override // com.google.firebase.database.connection.PersistentConnection
    /* JADX INFO: renamed from: c */
    public void mo83940c(List list, Map map) {
        QuerySpec querySpec = new QuerySpec(list, map);
        if (this.f90182y.m84764f()) {
            this.f90182y.m84761b("unlistening on " + querySpec, new Object[0]);
        }
        OutstandingListen outstandingListenM84011q0 = m84011q0(querySpec);
        if (outstandingListenM84011q0 != null && m83991U()) {
            m83974H0(outstandingListenM84011q0);
        }
        m83992V();
    }

    /* JADX INFO: renamed from: c0 */
    public boolean m84029c0(String str) {
        return this.f90161d.contains(str);
    }

    @Override // com.google.firebase.database.connection.PersistentConnection
    /* JADX INFO: renamed from: d */
    public Task mo83941d(List list, Map map) {
        QuerySpec querySpec = new QuerySpec(list, map);
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        long j3 = this.f90167j;
        this.f90167j = 1 + j3;
        HashMap map2 = new HashMap();
        map2.put(TtmlNode.TAG_P, ConnectionUtils.m83930d(querySpec.f90225a));
        map2.put(CampaignEx.JSON_KEY_AD_Q, querySpec.f90226b);
        this.f90172o.put(Long.valueOf(j3), new OutstandingGet("g", map2, new ConnectionRequestCallback() { // from class: com.google.firebase.database.connection.c
            @Override // com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionRequestCallback
            /* JADX INFO: renamed from: a */
            public final void mo84031a(Map map3) {
                PersistentConnectionImpl.m83999d0(taskCompletionSource, map3);
            }
        }));
        if (m83988R()) {
            m84027z0(Long.valueOf(j3));
        }
        m83992V();
        return taskCompletionSource.getTask();
    }

    @Override // com.google.firebase.database.connection.PersistentConnection
    /* JADX INFO: renamed from: e */
    public void mo83942e() {
        for (OutstandingPut outstandingPut : this.f90171n.values()) {
            if (outstandingPut.f90223c != null) {
                outstandingPut.f90223c.mo84060a("write_canceled", null);
            }
        }
        for (OutstandingDisconnect outstandingDisconnect : this.f90170m) {
            if (outstandingDisconnect.f90213d != null) {
                outstandingDisconnect.f90213d.mo84060a("write_canceled", null);
            }
        }
        this.f90171n.clear();
        this.f90170m.clear();
        if (!m83991U()) {
            this.f90157G = false;
        }
        m83992V();
    }

    @Override // com.google.firebase.database.connection.Connection.Delegate
    /* JADX INFO: renamed from: f */
    public void mo83911f(String str) {
        this.f90160c = str;
    }

    @Override // com.google.firebase.database.connection.PersistentConnection
    /* JADX INFO: renamed from: g */
    public void mo83943g(List list, Map map, RequestResultCallback requestResultCallback) {
        this.f90157G = true;
        if (m83989S()) {
            m83962B0("om", list, map, requestResultCallback);
        } else {
            this.f90170m.add(new OutstandingDisconnect("om", list, map, requestResultCallback));
        }
        m83992V();
    }

    @Override // com.google.firebase.database.connection.PersistentConnection
    /* JADX INFO: renamed from: h */
    public void mo83944h(List list, Object obj, RequestResultCallback requestResultCallback) {
        m84010p0(TtmlNode.TAG_P, list, obj, null, requestResultCallback);
    }

    @Override // com.google.firebase.database.connection.Connection.Delegate
    /* JADX INFO: renamed from: i */
    public void mo83912i(long j3, String str) {
        if (this.f90182y.m84764f()) {
            this.f90182y.m84761b("onReady", new Object[0]);
        }
        this.f90163f = System.currentTimeMillis();
        m83996Z(j3);
        if (this.f90162e) {
            m84025y0();
        }
        m84015t0();
        this.f90162e = false;
        this.f90151A = str;
        this.f90158a.mo83954b();
    }

    @Override // com.google.firebase.database.connection.PersistentConnection
    public void initialize() {
        m83977J0();
    }

    @Override // com.google.firebase.database.connection.PersistentConnection
    /* JADX INFO: renamed from: j */
    public void mo83945j(List list, RequestResultCallback requestResultCallback) {
        if (m83989S()) {
            m83962B0("oc", list, null, requestResultCallback);
        } else {
            this.f90170m.add(new OutstandingDisconnect("oc", list, null, requestResultCallback));
        }
        m83992V();
    }

    @Override // com.google.firebase.database.connection.Connection.Delegate
    /* JADX INFO: renamed from: k */
    public void mo83913k(Connection.DisconnectReason disconnectReason) {
        boolean z2 = false;
        if (this.f90182y.m84764f()) {
            this.f90182y.m84761b("Got on disconnect due to " + disconnectReason.name(), new Object[0]);
        }
        this.f90165h = ConnectionState.Disconnected;
        this.f90164g = null;
        this.f90157G = false;
        this.f90169l.clear();
        m83990T();
        if (m84028I0()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j3 = this.f90163f;
            long j4 = jCurrentTimeMillis - j3;
            if (j3 > 0 && j4 > 30000) {
                z2 = true;
            }
            if (disconnectReason == Connection.DisconnectReason.SERVER_RESET || z2) {
                this.f90183z.m84095e();
            }
            m83977J0();
        }
        this.f90163f = 0L;
        this.f90158a.mo83956d();
    }

    @Override // com.google.firebase.database.connection.PersistentConnection
    /* JADX INFO: renamed from: l */
    public void mo83946l(List list, Map map, RequestResultCallback requestResultCallback) {
        m84010p0("m", list, map, null, requestResultCallback);
    }

    @Override // com.google.firebase.database.connection.Connection.Delegate
    /* JADX INFO: renamed from: m */
    public void mo83914m(String str) {
        if (str.equals("Invalid appcheck token")) {
            int i3 = this.f90154D;
            if (i3 < 3) {
                this.f90154D = i3 + 1;
                this.f90182y.m84765i("Detected invalid AppCheck token. Reconnecting (" + (3 - ((long) this.f90154D)) + " attempts remaining)");
                return;
            }
        }
        this.f90182y.m84765i("Firebase Database connection was forcefully killed by the server. Will not attempt reconnect. Reason: " + str);
        mo83948o("server_kill");
    }

    @Override // com.google.firebase.database.connection.PersistentConnection
    /* JADX INFO: renamed from: n */
    public void mo83947n(List list, Object obj, String str, RequestResultCallback requestResultCallback) {
        m84010p0(TtmlNode.TAG_P, list, obj, str, requestResultCallback);
    }

    @Override // com.google.firebase.database.connection.PersistentConnection
    /* JADX INFO: renamed from: o */
    public void mo83948o(String str) {
        if (this.f90182y.m84764f()) {
            this.f90182y.m84761b("Connection interrupted for: " + str, new Object[0]);
        }
        this.f90161d.add(str);
        Connection connection = this.f90164g;
        if (connection != null) {
            connection.m83906c();
            this.f90164g = null;
        } else {
            this.f90183z.m84092b();
            this.f90165h = ConnectionState.Disconnected;
        }
        this.f90183z.m84095e();
    }

    /* JADX INFO: renamed from: o0 */
    public void m84030o0(String str, String str2) {
        ConnectionState connectionState = this.f90165h;
        ConnectionUtils.m83928b(connectionState == ConnectionState.GettingToken, "Trying to open network connection while in the wrong state: %s", connectionState);
        if (str == null) {
            this.f90158a.mo83953a(false);
        }
        this.f90174q = str;
        this.f90176s = str2;
        this.f90165h = ConnectionState.Connecting;
        Connection connection = new Connection(this.f90178u, this.f90159b, this.f90160c, this, this.f90151A, str2);
        this.f90164g = connection;
        connection.m83908k();
    }

    @Override // com.google.firebase.database.connection.PersistentConnection
    /* JADX INFO: renamed from: p */
    public void mo83949p(String str) {
        if (this.f90182y.m84764f()) {
            this.f90182y.m84761b("Connection no longer interrupted for: " + str, new Object[0]);
        }
        this.f90161d.remove(str);
        if (m84028I0() && this.f90165h == ConnectionState.Disconnected) {
            m83977J0();
        }
    }

    @Override // com.google.firebase.database.connection.PersistentConnection
    /* JADX INFO: renamed from: q */
    public void mo83950q(List list, Object obj, RequestResultCallback requestResultCallback) {
        this.f90157G = true;
        if (m83989S()) {
            m83962B0("o", list, obj, requestResultCallback);
        } else {
            this.f90170m.add(new OutstandingDisconnect("o", list, obj, requestResultCallback));
        }
        m83992V();
    }

    @Override // com.google.firebase.database.connection.PersistentConnection
    /* JADX INFO: renamed from: r */
    public void mo83951r(String str) {
        this.f90182y.m84761b("Auth token refreshed.", new Object[0]);
        this.f90174q = str;
        if (m83991U()) {
            if (str != null) {
                m83981L0();
            } else {
                m83972G0();
            }
        }
    }

    @Override // com.google.firebase.database.connection.PersistentConnection
    /* JADX INFO: renamed from: s */
    public void mo83952s(String str) {
        this.f90182y.m84761b("App check token refreshed.", new Object[0]);
        this.f90176s = str;
        if (m83991U()) {
            if (str != null) {
                m83979K0();
            } else {
                m83970F0();
            }
        }
    }
}
