package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.C9702C;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.decoder.CryptoConfig;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Consumer;
import com.google.android.exoplayer2.util.CopyOnWriteMultiset;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi
@Deprecated
class DefaultDrmSession implements DrmSession {

    /* JADX INFO: renamed from: a */
    public final List f75070a;

    /* JADX INFO: renamed from: b */
    private final ExoMediaDrm f75071b;

    /* JADX INFO: renamed from: c */
    private final ProvisioningManager f75072c;

    /* JADX INFO: renamed from: d */
    private final ReferenceCountListener f75073d;

    /* JADX INFO: renamed from: e */
    private final int f75074e;

    /* JADX INFO: renamed from: f */
    private final boolean f75075f;

    /* JADX INFO: renamed from: g */
    private final boolean f75076g;

    /* JADX INFO: renamed from: h */
    private final HashMap f75077h;

    /* JADX INFO: renamed from: i */
    private final CopyOnWriteMultiset f75078i;

    /* JADX INFO: renamed from: j */
    private final LoadErrorHandlingPolicy f75079j;

    /* JADX INFO: renamed from: k */
    private final PlayerId f75080k;

    /* JADX INFO: renamed from: l */
    private final MediaDrmCallback f75081l;

    /* JADX INFO: renamed from: m */
    private final UUID f75082m;

    /* JADX INFO: renamed from: n */
    private final Looper f75083n;

    /* JADX INFO: renamed from: o */
    private final ResponseHandler f75084o;

    /* JADX INFO: renamed from: p */
    private int f75085p;

    /* JADX INFO: renamed from: q */
    private int f75086q;

    /* JADX INFO: renamed from: r */
    private HandlerThread f75087r;

    /* JADX INFO: renamed from: s */
    private RequestHandler f75088s;

    /* JADX INFO: renamed from: t */
    private CryptoConfig f75089t;

    /* JADX INFO: renamed from: u */
    private DrmSession.DrmSessionException f75090u;

    /* JADX INFO: renamed from: v */
    private byte[] f75091v;

    /* JADX INFO: renamed from: w */
    private byte[] f75092w;

    /* JADX INFO: renamed from: x */
    private ExoMediaDrm.KeyRequest f75093x;

    /* JADX INFO: renamed from: y */
    private ExoMediaDrm.ProvisionRequest f75094y;

    public interface ProvisioningManager {
        /* JADX INFO: renamed from: a */
        void mo69119a(Exception exc, boolean z2);

        /* JADX INFO: renamed from: b */
        void mo69120b(DefaultDrmSession defaultDrmSession);

        void onProvisionCompleted();
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface ReferenceCountListener {
        /* JADX INFO: renamed from: a */
        void mo69121a(DefaultDrmSession defaultDrmSession, int i3);

        /* JADX INFO: renamed from: b */
        void mo69122b(DefaultDrmSession defaultDrmSession, int i3);
    }

    /* JADX INFO: loaded from: classes9.dex */
    @SuppressLint({"HandlerLeak"})
    private class RequestHandler extends Handler {

        /* JADX INFO: renamed from: a */
        private boolean f75095a;

        public RequestHandler(Looper looper) {
            super(looper);
        }

        /* JADX INFO: renamed from: a */
        private boolean m69123a(Message message, MediaDrmCallbackException mediaDrmCallbackException) {
            RequestTask requestTask = (RequestTask) message.obj;
            if (!requestTask.f75098b) {
                return false;
            }
            int i3 = requestTask.f75101e + 1;
            requestTask.f75101e = i3;
            if (i3 > DefaultDrmSession.this.f75079j.mo73341b(3)) {
                return false;
            }
            long jMo73342c = DefaultDrmSession.this.f75079j.mo73342c(new LoadErrorHandlingPolicy.LoadErrorInfo(new LoadEventInfo(requestTask.f75097a, mediaDrmCallbackException.f75188b, mediaDrmCallbackException.f75189c, mediaDrmCallbackException.f75190d, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - requestTask.f75099c, mediaDrmCallbackException.f75191f), new MediaLoadData(3), mediaDrmCallbackException.getCause() instanceof IOException ? (IOException) mediaDrmCallbackException.getCause() : new UnexpectedDrmSessionException(mediaDrmCallbackException.getCause()), requestTask.f75101e));
            if (jMo73342c == C16907C.TIME_UNSET) {
                return false;
            }
            synchronized (this) {
                try {
                    if (this.f75095a) {
                        return false;
                    }
                    sendMessageDelayed(Message.obtain(message), jMo73342c);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        void m69124b(int i3, Object obj, boolean z2) {
            obtainMessage(i3, new RequestTask(LoadEventInfo.m70782a(), z2, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        /* JADX INFO: renamed from: c */
        public synchronized void m69125c() {
            removeCallbacksAndMessages(null);
            this.f75095a = true;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object objMo69249b;
            RequestTask requestTask = (RequestTask) message.obj;
            try {
                int i3 = message.what;
                if (i3 == 0) {
                    objMo69249b = DefaultDrmSession.this.f75081l.mo69249b(DefaultDrmSession.this.f75082m, (ExoMediaDrm.ProvisionRequest) requestTask.f75100d);
                } else {
                    if (i3 != 1) {
                        throw new RuntimeException();
                    }
                    objMo69249b = DefaultDrmSession.this.f75081l.mo69248a(DefaultDrmSession.this.f75082m, (ExoMediaDrm.KeyRequest) requestTask.f75100d);
                }
            } catch (MediaDrmCallbackException e3) {
                boolean zM69123a = m69123a(message, e3);
                objMo69249b = e3;
                if (zM69123a) {
                    return;
                }
            } catch (Exception e4) {
                Log.m73743j("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e4);
                objMo69249b = e4;
            }
            DefaultDrmSession.this.f75079j.mo73340a(requestTask.f75097a);
            synchronized (this) {
                try {
                    if (!this.f75095a) {
                        DefaultDrmSession.this.f75084o.obtainMessage(message.what, Pair.create(requestTask.f75100d, objMo69249b)).sendToTarget();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class RequestTask {

        /* JADX INFO: renamed from: a */
        public final long f75097a;

        /* JADX INFO: renamed from: b */
        public final boolean f75098b;

        /* JADX INFO: renamed from: c */
        public final long f75099c;

        /* JADX INFO: renamed from: d */
        public final Object f75100d;

        /* JADX INFO: renamed from: e */
        public int f75101e;

        public RequestTask(long j3, boolean z2, long j4, Object obj) {
            this.f75097a = j3;
            this.f75098b = z2;
            this.f75099c = j4;
            this.f75100d = obj;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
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
                DefaultDrmSession.this.m69110y(obj, obj2);
            } else {
                if (i3 != 1) {
                    return;
                }
                DefaultDrmSession.this.m69107s(obj, obj2);
            }
        }
    }

    public static final class UnexpectedDrmSessionException extends IOException {
        public UnexpectedDrmSessionException(Throwable th) {
            super(th);
        }
    }

    public DefaultDrmSession(UUID uuid, ExoMediaDrm exoMediaDrm, ProvisioningManager provisioningManager, ReferenceCountListener referenceCountListener, List list, int i3, boolean z2, boolean z3, byte[] bArr, HashMap map, MediaDrmCallback mediaDrmCallback, Looper looper, LoadErrorHandlingPolicy loadErrorHandlingPolicy, PlayerId playerId) {
        if (i3 == 1 || i3 == 3) {
            Assertions.m73586e(bArr);
        }
        this.f75082m = uuid;
        this.f75072c = provisioningManager;
        this.f75073d = referenceCountListener;
        this.f75071b = exoMediaDrm;
        this.f75074e = i3;
        this.f75075f = z2;
        this.f75076g = z3;
        if (bArr != null) {
            this.f75092w = bArr;
            this.f75070a = null;
        } else {
            this.f75070a = Collections.unmodifiableList((List) Assertions.m73586e(list));
        }
        this.f75077h = map;
        this.f75081l = mediaDrmCallback;
        this.f75078i = new CopyOnWriteMultiset();
        this.f75079j = loadErrorHandlingPolicy;
        this.f75080k = playerId;
        this.f75085p = 2;
        this.f75083n = looper;
        this.f75084o = new ResponseHandler(looper);
    }

    /* JADX INFO: renamed from: A */
    private void m69089A(byte[] bArr, int i3, boolean z2) {
        try {
            this.f75093x = this.f75071b.mo69220e(bArr, this.f75070a, i3, this.f75077h);
            ((RequestHandler) Util.m74036j(this.f75088s)).m69124b(1, Assertions.m73586e(this.f75093x), z2);
        } catch (Exception e3) {
            m69108t(e3, true);
        }
    }

    /* JADX INFO: renamed from: C */
    private boolean m69090C() {
        try {
            this.f75071b.restoreKeys(this.f75091v, this.f75092w);
            return true;
        } catch (Exception e3) {
            m69106r(e3, 1);
            return false;
        }
    }

    /* JADX INFO: renamed from: D */
    private void m69091D() {
        if (Thread.currentThread() != this.f75083n.getThread()) {
            Log.m73743j("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f75083n.getThread().getName(), new IllegalStateException());
        }
    }

    /* JADX INFO: renamed from: k */
    private void m69100k(Consumer consumer) {
        Iterator it = this.f75078i.m73635i().iterator();
        while (it.hasNext()) {
            consumer.accept((DrmSessionEventListener.EventDispatcher) it.next());
        }
    }

    /* JADX INFO: renamed from: l */
    private void m69101l(boolean z2) {
        if (this.f75076g) {
            return;
        }
        byte[] bArr = (byte[]) Util.m74036j(this.f75091v);
        int i3 = this.f75074e;
        if (i3 != 0 && i3 != 1) {
            if (i3 == 2) {
                if (this.f75092w == null || m69090C()) {
                    m69089A(bArr, 2, z2);
                    return;
                }
                return;
            }
            if (i3 != 3) {
                return;
            }
            Assertions.m73586e(this.f75092w);
            Assertions.m73586e(this.f75091v);
            m69089A(this.f75092w, 3, z2);
            return;
        }
        if (this.f75092w == null) {
            m69089A(bArr, 1, z2);
            return;
        }
        if (this.f75085p == 4 || m69090C()) {
            long jM69102m = m69102m();
            if (this.f75074e != 0 || jM69102m > 60) {
                if (jM69102m <= 0) {
                    m69106r(new KeysExpiredException(), 2);
                    return;
                } else {
                    this.f75085p = 4;
                    m69100k(new Consumer() { // from class: com.google.android.exoplayer2.drm.b
                        @Override // com.google.android.exoplayer2.util.Consumer
                        public final void accept(Object obj) {
                            ((DrmSessionEventListener.EventDispatcher) obj).m69204j();
                        }
                    });
                    return;
                }
            }
            Log.m73735b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jM69102m);
            m69089A(bArr, 2, z2);
        }
    }

    /* JADX INFO: renamed from: m */
    private long m69102m() {
        if (!C9702C.f73345d.equals(this.f75082m)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) Assertions.m73586e(WidevineUtil.m69253b(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    /* JADX INFO: renamed from: o */
    private boolean m69103o() {
        int i3 = this.f75085p;
        return i3 == 3 || i3 == 4;
    }

    /* JADX INFO: renamed from: r */
    private void m69106r(final Exception exc, int i3) {
        this.f75090u = new DrmSession.DrmSessionException(exc, DrmUtil.m69210a(exc, i3));
        Log.m73737d("DefaultDrmSession", "DRM session error", exc);
        m69100k(new Consumer() { // from class: com.google.android.exoplayer2.drm.c
            @Override // com.google.android.exoplayer2.util.Consumer
            public final void accept(Object obj) {
                ((DrmSessionEventListener.EventDispatcher) obj).m69206l(exc);
            }
        });
        if (this.f75085p != 4) {
            this.f75085p = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public void m69107s(Object obj, Object obj2) {
        if (obj == this.f75093x && m69103o()) {
            this.f75093x = null;
            if (obj2 instanceof Exception) {
                m69108t((Exception) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f75074e == 3) {
                    this.f75071b.provideKeyResponse((byte[]) Util.m74036j(this.f75092w), bArr);
                    m69100k(new Consumer() { // from class: com.google.android.exoplayer2.drm.d
                        @Override // com.google.android.exoplayer2.util.Consumer
                        public final void accept(Object obj3) {
                            ((DrmSessionEventListener.EventDispatcher) obj3).m69203i();
                        }
                    });
                    return;
                }
                byte[] bArrProvideKeyResponse = this.f75071b.provideKeyResponse(this.f75091v, bArr);
                int i3 = this.f75074e;
                if ((i3 == 2 || (i3 == 0 && this.f75092w != null)) && bArrProvideKeyResponse != null && bArrProvideKeyResponse.length != 0) {
                    this.f75092w = bArrProvideKeyResponse;
                }
                this.f75085p = 4;
                m69100k(new Consumer() { // from class: com.google.android.exoplayer2.drm.e
                    @Override // com.google.android.exoplayer2.util.Consumer
                    public final void accept(Object obj3) {
                        ((DrmSessionEventListener.EventDispatcher) obj3).m69202h();
                    }
                });
            } catch (Exception e3) {
                m69108t(e3, true);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private void m69108t(Exception exc, boolean z2) {
        if (exc instanceof NotProvisionedException) {
            this.f75072c.mo69120b(this);
        } else {
            m69106r(exc, z2 ? 1 : 2);
        }
    }

    /* JADX INFO: renamed from: u */
    private void m69109u() {
        if (this.f75074e == 0 && this.f75085p == 4) {
            Util.m74036j(this.f75091v);
            m69101l(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public void m69110y(Object obj, Object obj2) {
        if (obj == this.f75094y) {
            if (this.f75085p == 2 || m69103o()) {
                this.f75094y = null;
                if (obj2 instanceof Exception) {
                    this.f75072c.mo69119a((Exception) obj2, false);
                    return;
                }
                try {
                    this.f75071b.provideProvisionResponse((byte[]) obj2);
                    this.f75072c.onProvisionCompleted();
                } catch (Exception e3) {
                    this.f75072c.mo69119a(e3, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: z */
    private boolean m69111z() {
        if (m69103o()) {
            return true;
        }
        try {
            byte[] bArrOpenSession = this.f75071b.openSession();
            this.f75091v = bArrOpenSession;
            this.f75071b.mo69222g(bArrOpenSession, this.f75080k);
            this.f75089t = this.f75071b.mo69218c(this.f75091v);
            final int i3 = 3;
            this.f75085p = 3;
            m69100k(new Consumer() { // from class: com.google.android.exoplayer2.drm.a
                @Override // com.google.android.exoplayer2.util.Consumer
                public final void accept(Object obj) {
                    ((DrmSessionEventListener.EventDispatcher) obj).m69205k(i3);
                }
            });
            Assertions.m73586e(this.f75091v);
            return true;
        } catch (NotProvisionedException unused) {
            this.f75072c.mo69120b(this);
            return false;
        } catch (Exception e3) {
            m69106r(e3, 1);
            return false;
        }
    }

    /* JADX INFO: renamed from: B */
    void m69112B() {
        this.f75094y = this.f75071b.getProvisionRequest();
        ((RequestHandler) Util.m74036j(this.f75088s)).m69124b(0, Assertions.m73586e(this.f75094y), true);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* JADX INFO: renamed from: a */
    public void mo69113a(DrmSessionEventListener.EventDispatcher eventDispatcher) {
        m69091D();
        int i3 = this.f75086q;
        if (i3 <= 0) {
            Log.m73736c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i4 = i3 - 1;
        this.f75086q = i4;
        if (i4 == 0) {
            this.f75085p = 0;
            ((ResponseHandler) Util.m74036j(this.f75084o)).removeCallbacksAndMessages(null);
            ((RequestHandler) Util.m74036j(this.f75088s)).m69125c();
            this.f75088s = null;
            ((HandlerThread) Util.m74036j(this.f75087r)).quit();
            this.f75087r = null;
            this.f75089t = null;
            this.f75090u = null;
            this.f75093x = null;
            this.f75094y = null;
            byte[] bArr = this.f75091v;
            if (bArr != null) {
                this.f75071b.closeSession(bArr);
                this.f75091v = null;
            }
        }
        if (eventDispatcher != null) {
            this.f75078i.m73634b(eventDispatcher);
            if (this.f75078i.m73632R1(eventDispatcher) == 0) {
                eventDispatcher.m69207m();
            }
        }
        this.f75073d.mo69121a(this, this.f75086q);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* JADX INFO: renamed from: b */
    public void mo69114b(DrmSessionEventListener.EventDispatcher eventDispatcher) {
        m69091D();
        if (this.f75086q < 0) {
            Log.m73736c("DefaultDrmSession", "Session reference count less than zero: " + this.f75086q);
            this.f75086q = 0;
        }
        if (eventDispatcher != null) {
            this.f75078i.m73633a(eventDispatcher);
        }
        int i3 = this.f75086q + 1;
        this.f75086q = i3;
        if (i3 == 1) {
            Assertions.m73588g(this.f75085p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f75087r = handlerThread;
            handlerThread.start();
            this.f75088s = new RequestHandler(this.f75087r.getLooper());
            if (m69111z()) {
                m69101l(true);
            }
        } else if (eventDispatcher != null && m69103o() && this.f75078i.m73632R1(eventDispatcher) == 1) {
            eventDispatcher.m69205k(this.f75085p);
        }
        this.f75073d.mo69122b(this, this.f75086q);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final CryptoConfig getCryptoConfig() {
        m69091D();
        return this.f75089t;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final DrmSession.DrmSessionException getError() {
        m69091D();
        if (this.f75085p == 1) {
            return this.f75090u;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final UUID getSchemeUuid() {
        m69091D();
        return this.f75082m;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final int getState() {
        m69091D();
        return this.f75085p;
    }

    /* JADX INFO: renamed from: n */
    public boolean m69115n(byte[] bArr) {
        m69091D();
        return Arrays.equals(this.f75091v, bArr);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public boolean playClearSamplesWithoutKeys() {
        m69091D();
        return this.f75075f;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public Map queryKeyStatus() {
        m69091D();
        byte[] bArr = this.f75091v;
        if (bArr == null) {
            return null;
        }
        return this.f75071b.queryKeyStatus(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public boolean requiresSecureDecoder(String str) {
        m69091D();
        return this.f75071b.mo69219d((byte[]) Assertions.m73590i(this.f75091v), str);
    }

    /* JADX INFO: renamed from: v */
    void m69116v(int i3) {
        if (i3 != 2) {
            return;
        }
        m69109u();
    }

    /* JADX INFO: renamed from: w */
    void m69117w() {
        if (m69111z()) {
            m69101l(true);
        }
    }

    /* JADX INFO: renamed from: x */
    void m69118x(Exception exc, boolean z2) {
        m69106r(exc, z2 ? 1 : 3);
    }
}
