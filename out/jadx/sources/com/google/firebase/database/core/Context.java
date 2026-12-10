package com.google.firebase.database.core;

import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.android.AndroidPlatform;
import com.google.firebase.database.connection.ConnectionContext;
import com.google.firebase.database.connection.ConnectionTokenProvider;
import com.google.firebase.database.connection.HostInfo;
import com.google.firebase.database.connection.PersistentConnection;
import com.google.firebase.database.core.persistence.NoopPersistenceManager;
import com.google.firebase.database.core.persistence.PersistenceManager;
import com.google.firebase.database.core.utilities.DefaultRunLoop;
import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.logging.Logger;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes5.dex */
public class Context {

    /* JADX INFO: renamed from: a */
    protected Logger f90304a;

    /* JADX INFO: renamed from: b */
    protected EventTarget f90305b;

    /* JADX INFO: renamed from: c */
    protected TokenProvider f90306c;

    /* JADX INFO: renamed from: d */
    protected TokenProvider f90307d;

    /* JADX INFO: renamed from: e */
    protected RunLoop f90308e;

    /* JADX INFO: renamed from: f */
    protected String f90309f;

    /* JADX INFO: renamed from: g */
    protected List f90310g;

    /* JADX INFO: renamed from: h */
    protected String f90311h;

    /* JADX INFO: renamed from: j */
    protected boolean f90313j;

    /* JADX INFO: renamed from: l */
    protected FirebaseApp f90315l;

    /* JADX INFO: renamed from: m */
    private PersistenceManager f90316m;

    /* JADX INFO: renamed from: p */
    private Platform f90319p;

    /* JADX INFO: renamed from: i */
    protected Logger.Level f90312i = Logger.Level.INFO;

    /* JADX INFO: renamed from: k */
    protected long f90314k = 10485760;

    /* JADX INFO: renamed from: n */
    private boolean f90317n = false;

    /* JADX INFO: renamed from: o */
    private boolean f90318o = false;

    /* JADX INFO: renamed from: com.google.firebase.database.core.Context$1 */
    /* JADX INFO: loaded from: classes3.dex */
    class C119341 implements TokenProvider.GetTokenCompletionListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ScheduledExecutorService f90320a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ConnectionTokenProvider.GetTokenCallback f90321b;

        C119341(ScheduledExecutorService scheduledExecutorService, ConnectionTokenProvider.GetTokenCallback getTokenCallback) {
            this.f90320a = scheduledExecutorService;
            this.f90321b = getTokenCallback;
        }

        @Override // com.google.firebase.database.core.TokenProvider.GetTokenCompletionListener
        public void onError(final String str) {
            ScheduledExecutorService scheduledExecutorService = this.f90320a;
            final ConnectionTokenProvider.GetTokenCallback getTokenCallback = this.f90321b;
            scheduledExecutorService.execute(new Runnable() { // from class: com.google.firebase.database.core.c
                @Override // java.lang.Runnable
                public final void run() {
                    getTokenCallback.onError(str);
                }
            });
        }

        @Override // com.google.firebase.database.core.TokenProvider.GetTokenCompletionListener
        public void onSuccess(final String str) {
            ScheduledExecutorService scheduledExecutorService = this.f90320a;
            final ConnectionTokenProvider.GetTokenCallback getTokenCallback = this.f90321b;
            scheduledExecutorService.execute(new Runnable() { // from class: com.google.firebase.database.core.b
                @Override // java.lang.Runnable
                public final void run() {
                    getTokenCallback.onSuccess(str);
                }
            });
        }
    }

    /* JADX INFO: renamed from: A */
    private synchronized void m84132A() {
        this.f90319p = new AndroidPlatform(this.f90315l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static /* synthetic */ void m84133D(TokenProvider tokenProvider, ScheduledExecutorService scheduledExecutorService, boolean z2, ConnectionTokenProvider.GetTokenCallback getTokenCallback) {
        tokenProvider.mo83760b(z2, new C119341(scheduledExecutorService, getTokenCallback));
    }

    /* JADX INFO: renamed from: G */
    private void m84134G() {
        this.f90305b.mo83770a();
        this.f90308e.mo84297a();
    }

    /* JADX INFO: renamed from: I */
    private static ConnectionTokenProvider m84135I(final TokenProvider tokenProvider, final ScheduledExecutorService scheduledExecutorService) {
        return new ConnectionTokenProvider() { // from class: com.google.firebase.database.core.a
            @Override // com.google.firebase.database.connection.ConnectionTokenProvider
            /* JADX INFO: renamed from: a */
            public final void mo83926a(boolean z2, ConnectionTokenProvider.GetTokenCallback getTokenCallback) {
                Context.m84133D(tokenProvider, scheduledExecutorService, z2, getTokenCallback);
            }
        };
    }

    /* JADX INFO: renamed from: c */
    private String m84137c(String str) {
        return "Firebase/" + CampaignEx.CLICKMODE_ON + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + FirebaseDatabase.m83714g() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + str;
    }

    /* JADX INFO: renamed from: d */
    private void m84138d() {
        Preconditions.checkNotNull(this.f90307d, "You must register an appCheckTokenProvider before initializing Context.");
    }

    /* JADX INFO: renamed from: e */
    private void m84139e() {
        Preconditions.checkNotNull(this.f90306c, "You must register an authTokenProvider before initializing Context.");
    }

    /* JADX INFO: renamed from: f */
    private void m84140f() {
        if (this.f90305b == null) {
            this.f90305b = m84146u().mo83773a(this);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m84141g() {
        if (this.f90304a == null) {
            this.f90304a = m84146u().mo83774b(this, this.f90312i, this.f90310g);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m84142h() {
        if (this.f90308e == null) {
            this.f90308e = this.f90319p.mo83779g(this);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m84143i() {
        if (this.f90309f == null) {
            this.f90309f = "default";
        }
    }

    /* JADX INFO: renamed from: j */
    private void m84144j() {
        if (this.f90311h == null) {
            this.f90311h = m84137c(m84146u().mo83778f(this));
        }
    }

    /* JADX INFO: renamed from: p */
    private ScheduledExecutorService m84145p() {
        RunLoop runLoopM84163v = m84163v();
        if (runLoopM84163v instanceof DefaultRunLoop) {
            return ((DefaultRunLoop) runLoopM84163v).m84538d();
        }
        throw new RuntimeException("Custom run loops are not supported!");
    }

    /* JADX INFO: renamed from: u */
    private Platform m84146u() {
        if (this.f90319p == null) {
            m84132A();
        }
        return this.f90319p;
    }

    /* JADX INFO: renamed from: z */
    private void m84147z() {
        m84141g();
        m84146u();
        m84144j();
        m84140f();
        m84142h();
        m84143i();
        m84139e();
        m84138d();
    }

    /* JADX INFO: renamed from: B */
    public boolean m84148B() {
        return this.f90317n;
    }

    /* JADX INFO: renamed from: C */
    public boolean m84149C() {
        return this.f90313j;
    }

    /* JADX INFO: renamed from: E */
    public PersistentConnection m84150E(HostInfo hostInfo, PersistentConnection.Delegate delegate) {
        return m84146u().mo83777e(this, m84157n(), hostInfo, delegate);
    }

    /* JADX INFO: renamed from: F */
    public void m84151F() {
        if (this.f90318o) {
            m84134G();
            this.f90318o = false;
        }
    }

    /* JADX INFO: renamed from: H */
    void m84152H() {
        this.f90318o = true;
        this.f90305b.shutdown();
        this.f90308e.shutdown();
    }

    /* JADX INFO: renamed from: b */
    protected void m84153b() {
        if (m84148B()) {
            throw new DatabaseException("Modifications to DatabaseConfig objects must occur before they are in use");
        }
    }

    /* JADX INFO: renamed from: k */
    synchronized void m84154k() {
        if (!this.f90317n) {
            this.f90317n = true;
            m84147z();
        }
    }

    /* JADX INFO: renamed from: l */
    public TokenProvider m84155l() {
        return this.f90307d;
    }

    /* JADX INFO: renamed from: m */
    public TokenProvider m84156m() {
        return this.f90306c;
    }

    /* JADX INFO: renamed from: n */
    public ConnectionContext m84157n() {
        return new ConnectionContext(m84160r(), m84135I(m84156m(), m84145p()), m84135I(m84155l(), m84145p()), m84145p(), m84149C(), FirebaseDatabase.m83714g(), m84166y(), this.f90315l.m82281n().m82307c(), m84164w().getAbsolutePath());
    }

    /* JADX INFO: renamed from: o */
    public EventTarget m84158o() {
        return this.f90305b;
    }

    /* JADX INFO: renamed from: q */
    public LogWrapper m84159q(String str) {
        return new LogWrapper(this.f90304a, str);
    }

    /* JADX INFO: renamed from: r */
    public Logger m84160r() {
        return this.f90304a;
    }

    /* JADX INFO: renamed from: s */
    public long m84161s() {
        return this.f90314k;
    }

    /* JADX INFO: renamed from: t */
    PersistenceManager m84162t(String str) {
        PersistenceManager persistenceManager = this.f90316m;
        if (persistenceManager != null) {
            return persistenceManager;
        }
        if (!this.f90313j) {
            return new NoopPersistenceManager();
        }
        PersistenceManager persistenceManagerMo83775c = this.f90319p.mo83775c(this, str);
        if (persistenceManagerMo83775c != null) {
            return persistenceManagerMo83775c;
        }
        throw new IllegalArgumentException("You have enabled persistence, but persistence is not supported on this platform.");
    }

    /* JADX INFO: renamed from: v */
    public RunLoop m84163v() {
        return this.f90308e;
    }

    /* JADX INFO: renamed from: w */
    public File m84164w() {
        return m84146u().mo83776d();
    }

    /* JADX INFO: renamed from: x */
    public String m84165x() {
        return this.f90309f;
    }

    /* JADX INFO: renamed from: y */
    public String m84166y() {
        return this.f90311h;
    }
}
