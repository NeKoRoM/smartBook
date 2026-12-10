package androidx.media3.exoplayer.drm;

import android.annotation.SuppressLint;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import androidx.media3.common.C2433C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.CopyOnWriteMultiset;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.CryptoConfig;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
@RequiresApi
class DefaultDrmSession implements DrmSession {

    /* JADX INFO: renamed from: a */
    public final List f41527a;

    /* JADX INFO: renamed from: b */
    private final ExoMediaDrm f41528b;

    /* JADX INFO: renamed from: c */
    private final ProvisioningManager f41529c;

    /* JADX INFO: renamed from: d */
    private final ReferenceCountListener f41530d;

    /* JADX INFO: renamed from: e */
    private final int f41531e;

    /* JADX INFO: renamed from: f */
    private final boolean f41532f;

    /* JADX INFO: renamed from: g */
    private final boolean f41533g;

    /* JADX INFO: renamed from: h */
    private final HashMap f41534h;

    /* JADX INFO: renamed from: i */
    private final CopyOnWriteMultiset f41535i;

    /* JADX INFO: renamed from: j */
    private final LoadErrorHandlingPolicy f41536j;

    /* JADX INFO: renamed from: k */
    private final PlayerId f41537k;

    /* JADX INFO: renamed from: l */
    private final MediaDrmCallback f41538l;

    /* JADX INFO: renamed from: m */
    private final UUID f41539m;

    /* JADX INFO: renamed from: n */
    private final Looper f41540n;

    /* JADX INFO: renamed from: o */
    private final ResponseHandler f41541o;

    /* JADX INFO: renamed from: p */
    private int f41542p;

    /* JADX INFO: renamed from: q */
    private int f41543q;

    /* JADX INFO: renamed from: r */
    private HandlerThread f41544r;

    /* JADX INFO: renamed from: s */
    private RequestHandler f41545s;

    /* JADX INFO: renamed from: t */
    private CryptoConfig f41546t;

    /* JADX INFO: renamed from: u */
    private DrmSession.DrmSessionException f41547u;

    /* JADX INFO: renamed from: v */
    private byte[] f41548v;

    /* JADX INFO: renamed from: w */
    private byte[] f41549w;

    /* JADX INFO: renamed from: x */
    private ExoMediaDrm.KeyRequest f41550x;

    /* JADX INFO: renamed from: y */
    private ExoMediaDrm.ProvisionRequest f41551y;

    public interface ProvisioningManager {
        /* JADX INFO: renamed from: a */
        void mo34911a(Exception exc, boolean z2);

        /* JADX INFO: renamed from: b */
        void mo34912b(DefaultDrmSession defaultDrmSession);

        void onProvisionCompleted();
    }

    /* JADX INFO: loaded from: classes8.dex */
    public interface ReferenceCountListener {
        /* JADX INFO: renamed from: a */
        void mo34913a(DefaultDrmSession defaultDrmSession, int i3);

        /* JADX INFO: renamed from: b */
        void mo34914b(DefaultDrmSession defaultDrmSession, int i3);
    }

    /* JADX INFO: loaded from: classes8.dex */
    @SuppressLint({"HandlerLeak"})
    private class RequestHandler extends Handler {

        /* JADX INFO: renamed from: a */
        private boolean f41552a;

        public RequestHandler(Looper looper) {
            super(looper);
        }

        /* JADX INFO: renamed from: a */
        private boolean m34915a(Message message, MediaDrmCallbackException mediaDrmCallbackException) {
            RequestTask requestTask = (RequestTask) message.obj;
            if (!requestTask.f41555b) {
                return false;
            }
            int i3 = requestTask.f41558e + 1;
            requestTask.f41558e = i3;
            if (i3 > DefaultDrmSession.this.f41536j.mo36770b(3)) {
                return false;
            }
            long jMo36772d = DefaultDrmSession.this.f41536j.mo36772d(new LoadErrorHandlingPolicy.LoadErrorInfo(new LoadEventInfo(requestTask.f41554a, mediaDrmCallbackException.f41636b, mediaDrmCallbackException.f41637c, mediaDrmCallbackException.f41638d, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - requestTask.f41556c, mediaDrmCallbackException.f41639f), new MediaLoadData(3), mediaDrmCallbackException.getCause() instanceof IOException ? (IOException) mediaDrmCallbackException.getCause() : new UnexpectedDrmSessionException(mediaDrmCallbackException.getCause()), requestTask.f41558e));
            if (jMo36772d == C16907C.TIME_UNSET) {
                return false;
            }
            synchronized (this) {
                try {
                    if (this.f41552a) {
                        return false;
                    }
                    sendMessageDelayed(Message.obtain(message), jMo36772d);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        void m34916b(int i3, Object obj, boolean z2) {
            obtainMessage(i3, new RequestTask(LoadEventInfo.m35979a(), z2, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        /* JADX INFO: renamed from: c */
        public synchronized void m34917c() {
            removeCallbacksAndMessages(null);
            this.f41552a = true;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object objMo35028b;
            RequestTask requestTask = (RequestTask) message.obj;
            try {
                int i3 = message.what;
                if (i3 == 0) {
                    objMo35028b = DefaultDrmSession.this.f41538l.mo35028b(DefaultDrmSession.this.f41539m, (ExoMediaDrm.ProvisionRequest) requestTask.f41557d);
                } else {
                    if (i3 != 1) {
                        throw new RuntimeException();
                    }
                    objMo35028b = DefaultDrmSession.this.f41538l.mo35027a(DefaultDrmSession.this.f41539m, (ExoMediaDrm.KeyRequest) requestTask.f41557d);
                }
            } catch (MediaDrmCallbackException e3) {
                boolean zM34915a = m34915a(message, e3);
                objMo35028b = e3;
                if (zM34915a) {
                    return;
                }
            } catch (Exception e4) {
                Log.m32768j("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e4);
                objMo35028b = e4;
            }
            DefaultDrmSession.this.f41536j.mo36769a(requestTask.f41554a);
            synchronized (this) {
                try {
                    if (!this.f41552a) {
                        DefaultDrmSession.this.f41541o.obtainMessage(message.what, Pair.create(requestTask.f41557d, objMo35028b)).sendToTarget();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static final class RequestTask {

        /* JADX INFO: renamed from: a */
        public final long f41554a;

        /* JADX INFO: renamed from: b */
        public final boolean f41555b;

        /* JADX INFO: renamed from: c */
        public final long f41556c;

        /* JADX INFO: renamed from: d */
        public final Object f41557d;

        /* JADX INFO: renamed from: e */
        public int f41558e;

        public RequestTask(long j3, boolean z2, long j4, Object obj) {
            this.f41554a = j3;
            this.f41555b = z2;
            this.f41556c = j4;
            this.f41557d = obj;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @SuppressLint({"HandlerLeak"})
    private class ResponseHandler extends Handler {
        public ResponseHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i3 = message.what;
            if (i3 == 0) {
                DefaultDrmSession.this.m34902y(obj, obj2);
            } else {
                if (i3 != 1) {
                    return;
                }
                DefaultDrmSession.this.m34899s(obj, obj2);
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static final class UnexpectedDrmSessionException extends IOException {
        public UnexpectedDrmSessionException(Throwable th) {
            super(th);
        }
    }

    public DefaultDrmSession(UUID uuid, ExoMediaDrm exoMediaDrm, ProvisioningManager provisioningManager, ReferenceCountListener referenceCountListener, List list, int i3, boolean z2, boolean z3, byte[] bArr, HashMap map, MediaDrmCallback mediaDrmCallback, Looper looper, LoadErrorHandlingPolicy loadErrorHandlingPolicy, PlayerId playerId) {
        if (i3 == 1 || i3 == 3) {
            Assertions.m32644e(bArr);
        }
        this.f41539m = uuid;
        this.f41529c = provisioningManager;
        this.f41530d = referenceCountListener;
        this.f41528b = exoMediaDrm;
        this.f41531e = i3;
        this.f41532f = z2;
        this.f41533g = z3;
        if (bArr != null) {
            this.f41549w = bArr;
            this.f41527a = null;
        } else {
            this.f41527a = Collections.unmodifiableList((List) Assertions.m32644e(list));
        }
        this.f41534h = map;
        this.f41538l = mediaDrmCallback;
        this.f41535i = new CopyOnWriteMultiset();
        this.f41536j = loadErrorHandlingPolicy;
        this.f41537k = playerId;
        this.f41542p = 2;
        this.f41540n = looper;
        this.f41541o = new ResponseHandler(looper);
    }

    /* JADX INFO: renamed from: A */
    private void m34881A(byte[] bArr, int i3, boolean z2) {
        try {
            this.f41550x = this.f41528b.mo34999e(bArr, this.f41527a, i3, this.f41534h);
            ((RequestHandler) Util.m32999i(this.f41545s)).m34916b(1, Assertions.m32644e(this.f41550x), z2);
        } catch (Exception e3) {
            m34900t(e3, true);
        }
    }

    /* JADX INFO: renamed from: C */
    private boolean m34882C() {
        try {
            this.f41528b.restoreKeys(this.f41548v, this.f41549w);
            return true;
        } catch (Exception e3) {
            m34898r(e3, 1);
            return false;
        }
    }

    /* JADX INFO: renamed from: D */
    private void m34883D() {
        if (Thread.currentThread() != this.f41540n.getThread()) {
            Log.m32768j("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f41540n.getThread().getName(), new IllegalStateException());
        }
    }

    /* JADX INFO: renamed from: k */
    private void m34892k(Consumer consumer) {
        Iterator it = this.f41535i.m32689i().iterator();
        while (it.hasNext()) {
            consumer.accept((DrmSessionEventListener.EventDispatcher) it.next());
        }
    }

    /* JADX INFO: renamed from: l */
    private void m34893l(boolean z2) {
        if (this.f41533g) {
            return;
        }
        byte[] bArr = (byte[]) Util.m32999i(this.f41548v);
        int i3 = this.f41531e;
        if (i3 != 0 && i3 != 1) {
            if (i3 == 2) {
                if (this.f41549w == null || m34882C()) {
                    m34881A(bArr, 2, z2);
                    return;
                }
                return;
            }
            if (i3 != 3) {
                return;
            }
            Assertions.m32644e(this.f41549w);
            Assertions.m32644e(this.f41548v);
            m34881A(this.f41549w, 3, z2);
            return;
        }
        if (this.f41549w == null) {
            m34881A(bArr, 1, z2);
            return;
        }
        if (this.f41542p == 4 || m34882C()) {
            long jM34894m = m34894m();
            if (this.f41531e != 0 || jM34894m > 60) {
                if (jM34894m <= 0) {
                    m34898r(new KeysExpiredException(), 2);
                    return;
                } else {
                    this.f41542p = 4;
                    m34892k(new Consumer() { // from class: androidx.media3.exoplayer.drm.e
                        @Override // androidx.media3.common.util.Consumer
                        public final void accept(Object obj) {
                            ((DrmSessionEventListener.EventDispatcher) obj).m34982j();
                        }
                    });
                    return;
                }
            }
            Log.m32760b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jM34894m);
            m34881A(bArr, 2, z2);
        }
    }

    /* JADX INFO: renamed from: m */
    private long m34894m() {
        if (!C2433C.f38840d.equals(this.f41539m)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) Assertions.m32644e(WidevineUtil.m35032b(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    /* JADX INFO: renamed from: o */
    private boolean m34895o() {
        int i3 = this.f41542p;
        return i3 == 3 || i3 == 4;
    }

    /* JADX INFO: renamed from: r */
    private void m34898r(final Exception exc, int i3) {
        this.f41547u = new DrmSession.DrmSessionException(exc, DrmUtil.m34988a(exc, i3));
        Log.m32762d("DefaultDrmSession", "DRM session error", exc);
        m34892k(new Consumer() { // from class: androidx.media3.exoplayer.drm.a
            @Override // androidx.media3.common.util.Consumer
            public final void accept(Object obj) {
                ((DrmSessionEventListener.EventDispatcher) obj).m34984l(exc);
            }
        });
        if (this.f41542p != 4) {
            this.f41542p = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public void m34899s(Object obj, Object obj2) {
        if (obj == this.f41550x && m34895o()) {
            this.f41550x = null;
            if (obj2 instanceof Exception) {
                m34900t((Exception) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f41531e == 3) {
                    this.f41528b.provideKeyResponse((byte[]) Util.m32999i(this.f41549w), bArr);
                    m34892k(new Consumer() { // from class: androidx.media3.exoplayer.drm.c
                        @Override // androidx.media3.common.util.Consumer
                        public final void accept(Object obj3) {
                            ((DrmSessionEventListener.EventDispatcher) obj3).m34981i();
                        }
                    });
                    return;
                }
                byte[] bArrProvideKeyResponse = this.f41528b.provideKeyResponse(this.f41548v, bArr);
                int i3 = this.f41531e;
                if ((i3 == 2 || (i3 == 0 && this.f41549w != null)) && bArrProvideKeyResponse != null && bArrProvideKeyResponse.length != 0) {
                    this.f41549w = bArrProvideKeyResponse;
                }
                this.f41542p = 4;
                m34892k(new Consumer() { // from class: androidx.media3.exoplayer.drm.d
                    @Override // androidx.media3.common.util.Consumer
                    public final void accept(Object obj3) {
                        ((DrmSessionEventListener.EventDispatcher) obj3).m34980h();
                    }
                });
            } catch (Exception e3) {
                m34900t(e3, true);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private void m34900t(Exception exc, boolean z2) {
        if (exc instanceof NotProvisionedException) {
            this.f41529c.mo34912b(this);
        } else {
            m34898r(exc, z2 ? 1 : 2);
        }
    }

    /* JADX INFO: renamed from: u */
    private void m34901u() {
        if (this.f41531e == 0 && this.f41542p == 4) {
            Util.m32999i(this.f41548v);
            m34893l(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public void m34902y(Object obj, Object obj2) {
        if (obj == this.f41551y) {
            if (this.f41542p == 2 || m34895o()) {
                this.f41551y = null;
                if (obj2 instanceof Exception) {
                    this.f41529c.mo34911a((Exception) obj2, false);
                    return;
                }
                try {
                    this.f41528b.provideProvisionResponse((byte[]) obj2);
                    this.f41529c.onProvisionCompleted();
                } catch (Exception e3) {
                    this.f41529c.mo34911a(e3, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: z */
    private boolean m34903z() {
        if (m34895o()) {
            return true;
        }
        try {
            byte[] bArrOpenSession = this.f41528b.openSession();
            this.f41548v = bArrOpenSession;
            this.f41528b.mo35000f(bArrOpenSession, this.f41537k);
            this.f41546t = this.f41528b.mo34997c(this.f41548v);
            final int i3 = 3;
            this.f41542p = 3;
            m34892k(new Consumer() { // from class: androidx.media3.exoplayer.drm.b
                @Override // androidx.media3.common.util.Consumer
                public final void accept(Object obj) {
                    ((DrmSessionEventListener.EventDispatcher) obj).m34983k(i3);
                }
            });
            Assertions.m32644e(this.f41548v);
            return true;
        } catch (NotProvisionedException unused) {
            this.f41529c.mo34912b(this);
            return false;
        } catch (Exception e3) {
            m34898r(e3, 1);
            return false;
        }
    }

    /* JADX INFO: renamed from: B */
    void m34904B() {
        this.f41551y = this.f41528b.getProvisionRequest();
        ((RequestHandler) Util.m32999i(this.f41545s)).m34916b(0, Assertions.m32644e(this.f41551y), true);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* JADX INFO: renamed from: a */
    public void mo34905a(DrmSessionEventListener.EventDispatcher eventDispatcher) {
        m34883D();
        int i3 = this.f41543q;
        if (i3 <= 0) {
            Log.m32761c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i4 = i3 - 1;
        this.f41543q = i4;
        if (i4 == 0) {
            this.f41542p = 0;
            ((ResponseHandler) Util.m32999i(this.f41541o)).removeCallbacksAndMessages(null);
            ((RequestHandler) Util.m32999i(this.f41545s)).m34917c();
            this.f41545s = null;
            ((HandlerThread) Util.m32999i(this.f41544r)).quit();
            this.f41544r = null;
            this.f41546t = null;
            this.f41547u = null;
            this.f41550x = null;
            this.f41551y = null;
            byte[] bArr = this.f41548v;
            if (bArr != null) {
                this.f41528b.closeSession(bArr);
                this.f41548v = null;
            }
        }
        if (eventDispatcher != null) {
            this.f41535i.m32688b(eventDispatcher);
            if (this.f41535i.m32686R1(eventDispatcher) == 0) {
                eventDispatcher.m34985m();
            }
        }
        this.f41530d.mo34914b(this, this.f41543q);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* JADX INFO: renamed from: b */
    public void mo34906b(DrmSessionEventListener.EventDispatcher eventDispatcher) {
        m34883D();
        if (this.f41543q < 0) {
            Log.m32761c("DefaultDrmSession", "Session reference count less than zero: " + this.f41543q);
            this.f41543q = 0;
        }
        if (eventDispatcher != null) {
            this.f41535i.m32687a(eventDispatcher);
        }
        int i3 = this.f41543q + 1;
        this.f41543q = i3;
        if (i3 == 1) {
            Assertions.m32646g(this.f41542p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f41544r = handlerThread;
            handlerThread.start();
            this.f41545s = new RequestHandler(this.f41544r.getLooper());
            if (m34903z()) {
                m34893l(true);
            }
        } else if (eventDispatcher != null && m34895o() && this.f41535i.m32686R1(eventDispatcher) == 1) {
            eventDispatcher.m34983k(this.f41542p);
        }
        this.f41530d.mo34913a(this, this.f41543q);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final CryptoConfig getCryptoConfig() {
        m34883D();
        return this.f41546t;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final DrmSession.DrmSessionException getError() {
        m34883D();
        if (this.f41542p == 1) {
            return this.f41547u;
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final UUID getSchemeUuid() {
        m34883D();
        return this.f41539m;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final int getState() {
        m34883D();
        return this.f41542p;
    }

    /* JADX INFO: renamed from: n */
    public boolean m34907n(byte[] bArr) {
        m34883D();
        return Arrays.equals(this.f41548v, bArr);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public boolean playClearSamplesWithoutKeys() {
        m34883D();
        return this.f41532f;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public Map queryKeyStatus() {
        m34883D();
        byte[] bArr = this.f41548v;
        if (bArr == null) {
            return null;
        }
        return this.f41528b.queryKeyStatus(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public boolean requiresSecureDecoder(String str) {
        m34883D();
        return this.f41528b.mo34998d((byte[]) Assertions.m32648i(this.f41548v), str);
    }

    /* JADX INFO: renamed from: v */
    void m34908v(int i3) {
        if (i3 != 2) {
            return;
        }
        m34901u();
    }

    /* JADX INFO: renamed from: w */
    void m34909w() {
        if (m34903z()) {
            m34893l(true);
        }
    }

    /* JADX INFO: renamed from: x */
    void m34910x(Exception exc, boolean z2) {
        m34898r(exc, z2 ? 1 : 3);
    }
}
