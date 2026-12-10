package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.C9702C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import com.google.common.collect.UnmodifiableIterator;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Deprecated
public class DefaultDrmSessionManager implements DrmSessionManager {

    /* JADX INFO: renamed from: c */
    private final UUID f75103c;

    /* JADX INFO: renamed from: d */
    private final ExoMediaDrm.Provider f75104d;

    /* JADX INFO: renamed from: e */
    private final MediaDrmCallback f75105e;

    /* JADX INFO: renamed from: f */
    private final HashMap f75106f;

    /* JADX INFO: renamed from: g */
    private final boolean f75107g;

    /* JADX INFO: renamed from: h */
    private final int[] f75108h;

    /* JADX INFO: renamed from: i */
    private final boolean f75109i;

    /* JADX INFO: renamed from: j */
    private final ProvisioningManagerImpl f75110j;

    /* JADX INFO: renamed from: k */
    private final LoadErrorHandlingPolicy f75111k;

    /* JADX INFO: renamed from: l */
    private final ReferenceCountListenerImpl f75112l;

    /* JADX INFO: renamed from: m */
    private final long f75113m;

    /* JADX INFO: renamed from: n */
    private final List f75114n;

    /* JADX INFO: renamed from: o */
    private final Set f75115o;

    /* JADX INFO: renamed from: p */
    private final Set f75116p;

    /* JADX INFO: renamed from: q */
    private int f75117q;

    /* JADX INFO: renamed from: r */
    private ExoMediaDrm f75118r;

    /* JADX INFO: renamed from: s */
    private DefaultDrmSession f75119s;

    /* JADX INFO: renamed from: t */
    private DefaultDrmSession f75120t;

    /* JADX INFO: renamed from: u */
    private Looper f75121u;

    /* JADX INFO: renamed from: v */
    private Handler f75122v;

    /* JADX INFO: renamed from: w */
    private int f75123w;

    /* JADX INFO: renamed from: x */
    private byte[] f75124x;

    /* JADX INFO: renamed from: y */
    private PlayerId f75125y;

    /* JADX INFO: renamed from: z */
    volatile MediaDrmHandler f75126z;

    /* JADX INFO: loaded from: classes14.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: d */
        private boolean f75130d;

        /* JADX INFO: renamed from: f */
        private boolean f75132f;

        /* JADX INFO: renamed from: a */
        private final HashMap f75127a = new HashMap();

        /* JADX INFO: renamed from: b */
        private UUID f75128b = C9702C.f73345d;

        /* JADX INFO: renamed from: c */
        private ExoMediaDrm.Provider f75129c = FrameworkMediaDrm.f75179d;

        /* JADX INFO: renamed from: g */
        private LoadErrorHandlingPolicy f75133g = new DefaultLoadErrorHandlingPolicy();

        /* JADX INFO: renamed from: e */
        private int[] f75131e = new int[0];

        /* JADX INFO: renamed from: h */
        private long f75134h = 300000;

        /* JADX INFO: renamed from: a */
        public DefaultDrmSessionManager m69159a(MediaDrmCallback mediaDrmCallback) {
            return new DefaultDrmSessionManager(this.f75128b, this.f75129c, mediaDrmCallback, this.f75127a, this.f75130d, this.f75131e, this.f75132f, this.f75133g, this.f75134h);
        }

        /* JADX INFO: renamed from: b */
        public Builder m69160b(boolean z2) {
            this.f75130d = z2;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m69161c(boolean z2) {
            this.f75132f = z2;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m69162d(int... iArr) {
            for (int i3 : iArr) {
                boolean z2 = true;
                if (i3 != 2 && i3 != 1) {
                    z2 = false;
                }
                Assertions.m73582a(z2);
            }
            this.f75131e = (int[]) iArr.clone();
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m69163e(UUID uuid, ExoMediaDrm.Provider provider) {
            this.f75128b = (UUID) Assertions.m73586e(uuid);
            this.f75129c = (ExoMediaDrm.Provider) Assertions.m73586e(provider);
            return this;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private class MediaDrmEventListener implements ExoMediaDrm.OnEventListener {
        private MediaDrmEventListener() {
        }

        @Override // com.google.android.exoplayer2.drm.ExoMediaDrm.OnEventListener
        /* JADX INFO: renamed from: a */
        public void mo69164a(ExoMediaDrm exoMediaDrm, byte[] bArr, int i3, int i4, byte[] bArr2) {
            ((MediaDrmHandler) Assertions.m73586e(DefaultDrmSessionManager.this.f75126z)).obtainMessage(i3, bArr).sendToTarget();
        }
    }

    @SuppressLint({"HandlerLeak"})
    private class MediaDrmHandler extends Handler {
        public MediaDrmHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (DefaultDrmSession defaultDrmSession : DefaultDrmSessionManager.this.f75114n) {
                if (defaultDrmSession.m69115n(bArr)) {
                    defaultDrmSession.m69116v(message.what);
                    return;
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class MissingSchemeDataException extends Exception {
        private MissingSchemeDataException(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Mode {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes8.dex */
    class PreacquiredSessionReference implements DrmSessionManager.DrmSessionReference {

        /* JADX INFO: renamed from: b */
        private final DrmSessionEventListener.EventDispatcher f75137b;

        /* JADX INFO: renamed from: c */
        private DrmSession f75138c;

        /* JADX INFO: renamed from: d */
        private boolean f75139d;

        public PreacquiredSessionReference(DrmSessionEventListener.EventDispatcher eventDispatcher) {
            this.f75137b = eventDispatcher;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void m69167d(Format format) {
            if (DefaultDrmSessionManager.this.f75117q == 0 || this.f75139d) {
                return;
            }
            DefaultDrmSessionManager defaultDrmSessionManager = DefaultDrmSessionManager.this;
            this.f75138c = defaultDrmSessionManager.m69146s((Looper) Assertions.m73586e(defaultDrmSessionManager.f75121u), this.f75137b, format, false);
            DefaultDrmSessionManager.this.f75115o.add(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void m69168e() {
            if (this.f75139d) {
                return;
            }
            DrmSession drmSession = this.f75138c;
            if (drmSession != null) {
                drmSession.mo69113a(this.f75137b);
            }
            DefaultDrmSessionManager.this.f75115o.remove(this);
            this.f75139d = true;
        }

        /* JADX INFO: renamed from: c */
        public void m69169c(final Format format) {
            ((Handler) Assertions.m73586e(DefaultDrmSessionManager.this.f75122v)).post(new Runnable() { // from class: com.google.android.exoplayer2.drm.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f75198b.m69167d(format);
                }
            });
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionManager.DrmSessionReference
        public void release() {
            Util.m73978K0((Handler) Assertions.m73586e(DefaultDrmSessionManager.this.f75122v), new Runnable() { // from class: com.google.android.exoplayer2.drm.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f75200b.m69168e();
                }
            });
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private class ProvisioningManagerImpl implements DefaultDrmSession.ProvisioningManager {

        /* JADX INFO: renamed from: a */
        private final Set f75141a = new HashSet();

        /* JADX INFO: renamed from: b */
        private DefaultDrmSession f75142b;

        public ProvisioningManagerImpl() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.ProvisioningManager
        /* JADX INFO: renamed from: a */
        public void mo69119a(Exception exc, boolean z2) {
            this.f75142b = null;
            ImmutableList immutableListM80205u = ImmutableList.m80205u(this.f75141a);
            this.f75141a.clear();
            UnmodifiableIterator it = immutableListM80205u.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).m69118x(exc, z2);
            }
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.ProvisioningManager
        /* JADX INFO: renamed from: b */
        public void mo69120b(DefaultDrmSession defaultDrmSession) {
            this.f75141a.add(defaultDrmSession);
            if (this.f75142b != null) {
                return;
            }
            this.f75142b = defaultDrmSession;
            defaultDrmSession.m69112B();
        }

        /* JADX INFO: renamed from: c */
        public void m69170c(DefaultDrmSession defaultDrmSession) {
            this.f75141a.remove(defaultDrmSession);
            if (this.f75142b == defaultDrmSession) {
                this.f75142b = null;
                if (this.f75141a.isEmpty()) {
                    return;
                }
                DefaultDrmSession defaultDrmSession2 = (DefaultDrmSession) this.f75141a.iterator().next();
                this.f75142b = defaultDrmSession2;
                defaultDrmSession2.m69112B();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.ProvisioningManager
        public void onProvisionCompleted() {
            this.f75142b = null;
            ImmutableList immutableListM80205u = ImmutableList.m80205u(this.f75141a);
            this.f75141a.clear();
            UnmodifiableIterator it = immutableListM80205u.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).m69117w();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes7.dex */
    class ReferenceCountListenerImpl implements DefaultDrmSession.ReferenceCountListener {
        private ReferenceCountListenerImpl() {
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.ReferenceCountListener
        /* JADX INFO: renamed from: a */
        public void mo69121a(final DefaultDrmSession defaultDrmSession, int i3) {
            if (i3 == 1 && DefaultDrmSessionManager.this.f75117q > 0 && DefaultDrmSessionManager.this.f75113m != C16907C.TIME_UNSET) {
                DefaultDrmSessionManager.this.f75116p.add(defaultDrmSession);
                ((Handler) Assertions.m73586e(DefaultDrmSessionManager.this.f75122v)).postAtTime(new Runnable() { // from class: com.google.android.exoplayer2.drm.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        defaultDrmSession.mo69113a(null);
                    }
                }, defaultDrmSession, SystemClock.uptimeMillis() + DefaultDrmSessionManager.this.f75113m);
            } else if (i3 == 0) {
                DefaultDrmSessionManager.this.f75114n.remove(defaultDrmSession);
                if (DefaultDrmSessionManager.this.f75119s == defaultDrmSession) {
                    DefaultDrmSessionManager.this.f75119s = null;
                }
                if (DefaultDrmSessionManager.this.f75120t == defaultDrmSession) {
                    DefaultDrmSessionManager.this.f75120t = null;
                }
                DefaultDrmSessionManager.this.f75110j.m69170c(defaultDrmSession);
                if (DefaultDrmSessionManager.this.f75113m != C16907C.TIME_UNSET) {
                    ((Handler) Assertions.m73586e(DefaultDrmSessionManager.this.f75122v)).removeCallbacksAndMessages(defaultDrmSession);
                    DefaultDrmSessionManager.this.f75116p.remove(defaultDrmSession);
                }
            }
            DefaultDrmSessionManager.this.m69127B();
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.ReferenceCountListener
        /* JADX INFO: renamed from: b */
        public void mo69122b(DefaultDrmSession defaultDrmSession, int i3) {
            if (DefaultDrmSessionManager.this.f75113m != C16907C.TIME_UNSET) {
                DefaultDrmSessionManager.this.f75116p.remove(defaultDrmSession);
                ((Handler) Assertions.m73586e(DefaultDrmSessionManager.this.f75122v)).removeCallbacksAndMessages(defaultDrmSession);
            }
        }
    }

    private DefaultDrmSessionManager(UUID uuid, ExoMediaDrm.Provider provider, MediaDrmCallback mediaDrmCallback, HashMap map, boolean z2, int[] iArr, boolean z3, LoadErrorHandlingPolicy loadErrorHandlingPolicy, long j3) {
        Assertions.m73586e(uuid);
        Assertions.m73583b(!C9702C.f73343b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f75103c = uuid;
        this.f75104d = provider;
        this.f75105e = mediaDrmCallback;
        this.f75106f = map;
        this.f75107g = z2;
        this.f75108h = iArr;
        this.f75109i = z3;
        this.f75111k = loadErrorHandlingPolicy;
        this.f75110j = new ProvisioningManagerImpl();
        this.f75112l = new ReferenceCountListenerImpl();
        this.f75123w = 0;
        this.f75114n = new ArrayList();
        this.f75115o = Sets.m80992j();
        this.f75116p = Sets.m80992j();
        this.f75113m = j3;
    }

    /* JADX INFO: renamed from: A */
    private void m69126A(Looper looper) {
        if (this.f75126z == null) {
            this.f75126z = new MediaDrmHandler(looper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public void m69127B() {
        if (this.f75118r != null && this.f75117q == 0 && this.f75114n.isEmpty() && this.f75115o.isEmpty()) {
            ((ExoMediaDrm) Assertions.m73586e(this.f75118r)).release();
            this.f75118r = null;
        }
    }

    /* JADX INFO: renamed from: C */
    private void m69128C() {
        UnmodifiableIterator it = ImmutableSet.m80311v(this.f75116p).iterator();
        while (it.hasNext()) {
            ((DrmSession) it.next()).mo69113a(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: D */
    private void m69129D() {
        UnmodifiableIterator it = ImmutableSet.m80311v(this.f75115o).iterator();
        while (it.hasNext()) {
            ((PreacquiredSessionReference) it.next()).release();
        }
    }

    /* JADX INFO: renamed from: F */
    private void m69130F(DrmSession drmSession, DrmSessionEventListener.EventDispatcher eventDispatcher) {
        drmSession.mo69113a(eventDispatcher);
        if (this.f75113m != C16907C.TIME_UNSET) {
            drmSession.mo69113a(null);
        }
    }

    /* JADX INFO: renamed from: G */
    private void m69131G(boolean z2) {
        if (z2 && this.f75121u == null) {
            Log.m73743j("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        if (Thread.currentThread() != ((Looper) Assertions.m73586e(this.f75121u)).getThread()) {
            Log.m73743j("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f75121u.getThread().getName(), new IllegalStateException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s */
    public DrmSession m69146s(Looper looper, DrmSessionEventListener.EventDispatcher eventDispatcher, Format format, boolean z2) {
        List listM69151x;
        m69126A(looper);
        DrmInitData drmInitData = format.f73600q;
        if (drmInitData == null) {
            return m69153z(MimeTypes.m73774k(format.f73597n), z2);
        }
        DefaultDrmSession defaultDrmSessionM69150w = null;
        Object[] objArr = 0;
        if (this.f75124x == null) {
            listM69151x = m69151x((DrmInitData) Assertions.m73586e(drmInitData), this.f75103c, false);
            if (listM69151x.isEmpty()) {
                MissingSchemeDataException missingSchemeDataException = new MissingSchemeDataException(this.f75103c);
                Log.m73737d("DefaultDrmSessionMgr", "DRM error", missingSchemeDataException);
                if (eventDispatcher != null) {
                    eventDispatcher.m69206l(missingSchemeDataException);
                }
                return new ErrorStateDrmSession(new DrmSession.DrmSessionException(missingSchemeDataException, 6003));
            }
        } else {
            listM69151x = null;
        }
        if (this.f75107g) {
            for (DefaultDrmSession defaultDrmSession : this.f75114n) {
                if (Util.m74015c(defaultDrmSession.f75070a, listM69151x)) {
                    defaultDrmSessionM69150w = defaultDrmSession;
                    break;
                }
            }
        } else {
            defaultDrmSessionM69150w = this.f75120t;
        }
        if (defaultDrmSessionM69150w == null) {
            defaultDrmSessionM69150w = m69150w(listM69151x, false, eventDispatcher, z2);
            if (!this.f75107g) {
                this.f75120t = defaultDrmSessionM69150w;
            }
            this.f75114n.add(defaultDrmSessionM69150w);
        } else {
            defaultDrmSessionM69150w.mo69114b(eventDispatcher);
        }
        return defaultDrmSessionM69150w;
    }

    /* JADX INFO: renamed from: t */
    private static boolean m69147t(DrmSession drmSession) {
        return drmSession.getState() == 1 && (Util.f80617a < 19 || (((DrmSession.DrmSessionException) Assertions.m73586e(drmSession.getError())).getCause() instanceof ResourceBusyException));
    }

    /* JADX INFO: renamed from: u */
    private boolean m69148u(DrmInitData drmInitData) {
        if (this.f75124x != null) {
            return true;
        }
        if (m69151x(drmInitData, this.f75103c, true).isEmpty()) {
            if (drmInitData.f75153f != 1 || !drmInitData.m69179e(0).m69186d(C9702C.f73343b)) {
                return false;
            }
            Log.m73742i("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.f75103c);
        }
        String str = drmInitData.f75152d;
        if (str == null || C16907C.CENC_TYPE_cenc.equals(str)) {
            return true;
        }
        if (C16907C.CENC_TYPE_cbcs.equals(str)) {
            return Util.f80617a >= 25;
        }
        return (C16907C.CENC_TYPE_cbc1.equals(str) || C16907C.CENC_TYPE_cens.equals(str)) ? false : true;
    }

    /* JADX INFO: renamed from: v */
    private DefaultDrmSession m69149v(List list, boolean z2, DrmSessionEventListener.EventDispatcher eventDispatcher) {
        Assertions.m73586e(this.f75118r);
        DefaultDrmSession defaultDrmSession = new DefaultDrmSession(this.f75103c, this.f75118r, this.f75110j, this.f75112l, list, this.f75123w, this.f75109i | z2, z2, this.f75124x, this.f75106f, this.f75105e, (Looper) Assertions.m73586e(this.f75121u), this.f75111k, (PlayerId) Assertions.m73586e(this.f75125y));
        defaultDrmSession.mo69114b(eventDispatcher);
        if (this.f75113m != C16907C.TIME_UNSET) {
            defaultDrmSession.mo69114b(null);
        }
        return defaultDrmSession;
    }

    /* JADX INFO: renamed from: w */
    private DefaultDrmSession m69150w(List list, boolean z2, DrmSessionEventListener.EventDispatcher eventDispatcher, boolean z3) {
        DefaultDrmSession defaultDrmSessionM69149v = m69149v(list, z2, eventDispatcher);
        if (m69147t(defaultDrmSessionM69149v) && !this.f75116p.isEmpty()) {
            m69128C();
            m69130F(defaultDrmSessionM69149v, eventDispatcher);
            defaultDrmSessionM69149v = m69149v(list, z2, eventDispatcher);
        }
        if (!m69147t(defaultDrmSessionM69149v) || !z3 || this.f75115o.isEmpty()) {
            return defaultDrmSessionM69149v;
        }
        m69129D();
        if (!this.f75116p.isEmpty()) {
            m69128C();
        }
        m69130F(defaultDrmSessionM69149v, eventDispatcher);
        return m69149v(list, z2, eventDispatcher);
    }

    /* JADX INFO: renamed from: x */
    private static List m69151x(DrmInitData drmInitData, UUID uuid, boolean z2) {
        ArrayList arrayList = new ArrayList(drmInitData.f75153f);
        for (int i3 = 0; i3 < drmInitData.f75153f; i3++) {
            DrmInitData.SchemeData schemeDataM69179e = drmInitData.m69179e(i3);
            if ((schemeDataM69179e.m69186d(uuid) || (C9702C.f73344c.equals(uuid) && schemeDataM69179e.m69186d(C9702C.f73343b))) && (schemeDataM69179e.f75158g != null || z2)) {
                arrayList.add(schemeDataM69179e);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: y */
    private synchronized void m69152y(Looper looper) {
        try {
            Looper looper2 = this.f75121u;
            if (looper2 == null) {
                this.f75121u = looper;
                this.f75122v = new Handler(looper);
            } else {
                Assertions.m73588g(looper2 == looper);
                Assertions.m73586e(this.f75122v);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: z */
    private DrmSession m69153z(int i3, boolean z2) {
        ExoMediaDrm exoMediaDrm = (ExoMediaDrm) Assertions.m73586e(this.f75118r);
        if ((exoMediaDrm.mo69217b() == 2 && FrameworkCryptoConfig.f75175d) || Util.m74067y0(this.f75108h, i3) == -1 || exoMediaDrm.mo69217b() == 1) {
            return null;
        }
        DefaultDrmSession defaultDrmSession = this.f75119s;
        if (defaultDrmSession == null) {
            DefaultDrmSession defaultDrmSessionM69150w = m69150w(ImmutableList.m80208z(), true, null, z2);
            this.f75114n.add(defaultDrmSessionM69150w);
            this.f75119s = defaultDrmSessionM69150w;
        } else {
            defaultDrmSession.mo69114b(null);
        }
        return this.f75119s;
    }

    /* JADX INFO: renamed from: E */
    public void m69154E(int i3, byte[] bArr) {
        Assertions.m73588g(this.f75114n.isEmpty());
        if (i3 == 1 || i3 == 3) {
            Assertions.m73586e(bArr);
        }
        this.f75123w = i3;
        this.f75124x = bArr;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    /* JADX INFO: renamed from: a */
    public DrmSession mo69155a(DrmSessionEventListener.EventDispatcher eventDispatcher, Format format) {
        m69131G(false);
        Assertions.m73588g(this.f75117q > 0);
        Assertions.m73590i(this.f75121u);
        return m69146s(this.f75121u, eventDispatcher, format, true);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    /* JADX INFO: renamed from: b */
    public DrmSessionManager.DrmSessionReference mo69156b(DrmSessionEventListener.EventDispatcher eventDispatcher, Format format) {
        Assertions.m73588g(this.f75117q > 0);
        Assertions.m73590i(this.f75121u);
        PreacquiredSessionReference preacquiredSessionReference = new PreacquiredSessionReference(eventDispatcher);
        preacquiredSessionReference.m69169c(format);
        return preacquiredSessionReference;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    /* JADX INFO: renamed from: c */
    public int mo69157c(Format format) {
        m69131G(false);
        int iMo69217b = ((ExoMediaDrm) Assertions.m73586e(this.f75118r)).mo69217b();
        DrmInitData drmInitData = format.f73600q;
        if (drmInitData != null) {
            if (m69148u(drmInitData)) {
                return iMo69217b;
            }
            return 1;
        }
        if (Util.m74067y0(this.f75108h, MimeTypes.m73774k(format.f73597n)) != -1) {
            return iMo69217b;
        }
        return 0;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    /* JADX INFO: renamed from: d */
    public void mo69158d(Looper looper, PlayerId playerId) {
        m69152y(looper);
        this.f75125y = playerId;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    public final void prepare() {
        m69131G(true);
        int i3 = this.f75117q;
        this.f75117q = i3 + 1;
        if (i3 != 0) {
            return;
        }
        if (this.f75118r == null) {
            ExoMediaDrm exoMediaDrmMo69223a = this.f75104d.mo69223a(this.f75103c);
            this.f75118r = exoMediaDrmMo69223a;
            exoMediaDrmMo69223a.mo69221f(new MediaDrmEventListener());
        } else if (this.f75113m != C16907C.TIME_UNSET) {
            for (int i4 = 0; i4 < this.f75114n.size(); i4++) {
                ((DefaultDrmSession) this.f75114n.get(i4)).mo69114b(null);
            }
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    public final void release() {
        m69131G(true);
        int i3 = this.f75117q - 1;
        this.f75117q = i3;
        if (i3 != 0) {
            return;
        }
        if (this.f75113m != C16907C.TIME_UNSET) {
            ArrayList arrayList = new ArrayList(this.f75114n);
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((DefaultDrmSession) arrayList.get(i4)).mo69113a(null);
            }
        }
        m69129D();
        m69127B();
    }
}
