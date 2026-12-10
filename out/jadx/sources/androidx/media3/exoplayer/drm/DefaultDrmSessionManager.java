package androidx.media3.exoplayer.drm;

import android.annotation.SuppressLint;
import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.RequiresApi;
import androidx.media3.common.C2433C;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.upstream.DefaultLoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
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

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
@UnstableApi
public class DefaultDrmSessionManager implements DrmSessionManager {

    /* JADX INFO: renamed from: c */
    private final UUID f41560c;

    /* JADX INFO: renamed from: d */
    private final ExoMediaDrm.Provider f41561d;

    /* JADX INFO: renamed from: e */
    private final MediaDrmCallback f41562e;

    /* JADX INFO: renamed from: f */
    private final HashMap f41563f;

    /* JADX INFO: renamed from: g */
    private final boolean f41564g;

    /* JADX INFO: renamed from: h */
    private final int[] f41565h;

    /* JADX INFO: renamed from: i */
    private final boolean f41566i;

    /* JADX INFO: renamed from: j */
    private final ProvisioningManagerImpl f41567j;

    /* JADX INFO: renamed from: k */
    private final LoadErrorHandlingPolicy f41568k;

    /* JADX INFO: renamed from: l */
    private final ReferenceCountListenerImpl f41569l;

    /* JADX INFO: renamed from: m */
    private final long f41570m;

    /* JADX INFO: renamed from: n */
    private final List f41571n;

    /* JADX INFO: renamed from: o */
    private final Set f41572o;

    /* JADX INFO: renamed from: p */
    private final Set f41573p;

    /* JADX INFO: renamed from: q */
    private int f41574q;

    /* JADX INFO: renamed from: r */
    private ExoMediaDrm f41575r;

    /* JADX INFO: renamed from: s */
    private DefaultDrmSession f41576s;

    /* JADX INFO: renamed from: t */
    private DefaultDrmSession f41577t;

    /* JADX INFO: renamed from: u */
    private Looper f41578u;

    /* JADX INFO: renamed from: v */
    private Handler f41579v;

    /* JADX INFO: renamed from: w */
    private int f41580w;

    /* JADX INFO: renamed from: x */
    private byte[] f41581x;

    /* JADX INFO: renamed from: y */
    private PlayerId f41582y;

    /* JADX INFO: renamed from: z */
    volatile MediaDrmHandler f41583z;

    /* JADX INFO: loaded from: classes12.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: d */
        private boolean f41587d;

        /* JADX INFO: renamed from: f */
        private boolean f41589f;

        /* JADX INFO: renamed from: a */
        private final HashMap f41584a = new HashMap();

        /* JADX INFO: renamed from: b */
        private UUID f41585b = C2433C.f38840d;

        /* JADX INFO: renamed from: c */
        private ExoMediaDrm.Provider f41586c = FrameworkMediaDrm.f41627d;

        /* JADX INFO: renamed from: g */
        private LoadErrorHandlingPolicy f41590g = new DefaultLoadErrorHandlingPolicy();

        /* JADX INFO: renamed from: e */
        private int[] f41588e = new int[0];

        /* JADX INFO: renamed from: h */
        private long f41591h = 300000;

        /* JADX INFO: renamed from: a */
        public DefaultDrmSessionManager m34951a(MediaDrmCallback mediaDrmCallback) {
            return new DefaultDrmSessionManager(this.f41585b, this.f41586c, mediaDrmCallback, this.f41584a, this.f41587d, this.f41588e, this.f41589f, this.f41590g, this.f41591h);
        }

        /* JADX INFO: renamed from: b */
        public Builder m34952b(boolean z2) {
            this.f41587d = z2;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m34953c(boolean z2) {
            this.f41589f = z2;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m34954d(int... iArr) {
            for (int i3 : iArr) {
                boolean z2 = true;
                if (i3 != 2 && i3 != 1) {
                    z2 = false;
                }
                Assertions.m32640a(z2);
            }
            this.f41588e = (int[]) iArr.clone();
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m34955e(UUID uuid, ExoMediaDrm.Provider provider) {
            this.f41585b = (UUID) Assertions.m32644e(uuid);
            this.f41586c = (ExoMediaDrm.Provider) Assertions.m32644e(provider);
            return this;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private class MediaDrmEventListener implements ExoMediaDrm.OnEventListener {
        private MediaDrmEventListener() {
        }

        @Override // androidx.media3.exoplayer.drm.ExoMediaDrm.OnEventListener
        /* JADX INFO: renamed from: a */
        public void mo34956a(ExoMediaDrm exoMediaDrm, byte[] bArr, int i3, int i4, byte[] bArr2) {
            ((MediaDrmHandler) Assertions.m32644e(DefaultDrmSessionManager.this.f41583z)).obtainMessage(i3, bArr).sendToTarget();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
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
            for (DefaultDrmSession defaultDrmSession : DefaultDrmSessionManager.this.f41571n) {
                if (defaultDrmSession.m34907n(bArr)) {
                    defaultDrmSession.m34908v(message.what);
                    return;
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static final class MissingSchemeDataException extends Exception {
        private MissingSchemeDataException(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Mode {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes5.dex */
    class PreacquiredSessionReference implements DrmSessionManager.DrmSessionReference {

        /* JADX INFO: renamed from: b */
        private final DrmSessionEventListener.EventDispatcher f41594b;

        /* JADX INFO: renamed from: c */
        private DrmSession f41595c;

        /* JADX INFO: renamed from: d */
        private boolean f41596d;

        public PreacquiredSessionReference(DrmSessionEventListener.EventDispatcher eventDispatcher) {
            this.f41594b = eventDispatcher;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void m34959d(Format format) {
            if (DefaultDrmSessionManager.this.f41574q == 0 || this.f41596d) {
                return;
            }
            DefaultDrmSessionManager defaultDrmSessionManager = DefaultDrmSessionManager.this;
            this.f41595c = defaultDrmSessionManager.m34938s((Looper) Assertions.m32644e(defaultDrmSessionManager.f41578u), this.f41594b, format, false);
            DefaultDrmSessionManager.this.f41572o.add(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void m34960e() {
            if (this.f41596d) {
                return;
            }
            DrmSession drmSession = this.f41595c;
            if (drmSession != null) {
                drmSession.mo34905a(this.f41594b);
            }
            DefaultDrmSessionManager.this.f41572o.remove(this);
            this.f41596d = true;
        }

        /* JADX INFO: renamed from: c */
        public void m34961c(final Format format) {
            ((Handler) Assertions.m32644e(DefaultDrmSessionManager.this.f41579v)).post(new Runnable() { // from class: androidx.media3.exoplayer.drm.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f41646b.m34959d(format);
                }
            });
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionManager.DrmSessionReference
        public void release() {
            Util.m32952O0((Handler) Assertions.m32644e(DefaultDrmSessionManager.this.f41579v), new Runnable() { // from class: androidx.media3.exoplayer.drm.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f41648b.m34960e();
                }
            });
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private class ProvisioningManagerImpl implements DefaultDrmSession.ProvisioningManager {

        /* JADX INFO: renamed from: a */
        private final Set f41598a = new HashSet();

        /* JADX INFO: renamed from: b */
        private DefaultDrmSession f41599b;

        public ProvisioningManagerImpl() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.ProvisioningManager
        /* JADX INFO: renamed from: a */
        public void mo34911a(Exception exc, boolean z2) {
            this.f41599b = null;
            ImmutableList immutableListM80205u = ImmutableList.m80205u(this.f41598a);
            this.f41598a.clear();
            UnmodifiableIterator it = immutableListM80205u.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).m34910x(exc, z2);
            }
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.ProvisioningManager
        /* JADX INFO: renamed from: b */
        public void mo34912b(DefaultDrmSession defaultDrmSession) {
            this.f41598a.add(defaultDrmSession);
            if (this.f41599b != null) {
                return;
            }
            this.f41599b = defaultDrmSession;
            defaultDrmSession.m34904B();
        }

        /* JADX INFO: renamed from: c */
        public void m34962c(DefaultDrmSession defaultDrmSession) {
            this.f41598a.remove(defaultDrmSession);
            if (this.f41599b == defaultDrmSession) {
                this.f41599b = null;
                if (this.f41598a.isEmpty()) {
                    return;
                }
                DefaultDrmSession defaultDrmSession2 = (DefaultDrmSession) this.f41598a.iterator().next();
                this.f41599b = defaultDrmSession2;
                defaultDrmSession2.m34904B();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.ProvisioningManager
        public void onProvisionCompleted() {
            this.f41599b = null;
            ImmutableList immutableListM80205u = ImmutableList.m80205u(this.f41598a);
            this.f41598a.clear();
            UnmodifiableIterator it = immutableListM80205u.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).m34909w();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes11.dex */
    class ReferenceCountListenerImpl implements DefaultDrmSession.ReferenceCountListener {
        private ReferenceCountListenerImpl() {
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.ReferenceCountListener
        /* JADX INFO: renamed from: a */
        public void mo34913a(DefaultDrmSession defaultDrmSession, int i3) {
            if (DefaultDrmSessionManager.this.f41570m != C16907C.TIME_UNSET) {
                DefaultDrmSessionManager.this.f41573p.remove(defaultDrmSession);
                ((Handler) Assertions.m32644e(DefaultDrmSessionManager.this.f41579v)).removeCallbacksAndMessages(defaultDrmSession);
            }
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.ReferenceCountListener
        /* JADX INFO: renamed from: b */
        public void mo34914b(final DefaultDrmSession defaultDrmSession, int i3) {
            if (i3 == 1 && DefaultDrmSessionManager.this.f41574q > 0 && DefaultDrmSessionManager.this.f41570m != C16907C.TIME_UNSET) {
                DefaultDrmSessionManager.this.f41573p.add(defaultDrmSession);
                ((Handler) Assertions.m32644e(DefaultDrmSessionManager.this.f41579v)).postAtTime(new Runnable() { // from class: androidx.media3.exoplayer.drm.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        defaultDrmSession.mo34905a(null);
                    }
                }, defaultDrmSession, SystemClock.uptimeMillis() + DefaultDrmSessionManager.this.f41570m);
            } else if (i3 == 0) {
                DefaultDrmSessionManager.this.f41571n.remove(defaultDrmSession);
                if (DefaultDrmSessionManager.this.f41576s == defaultDrmSession) {
                    DefaultDrmSessionManager.this.f41576s = null;
                }
                if (DefaultDrmSessionManager.this.f41577t == defaultDrmSession) {
                    DefaultDrmSessionManager.this.f41577t = null;
                }
                DefaultDrmSessionManager.this.f41567j.m34962c(defaultDrmSession);
                if (DefaultDrmSessionManager.this.f41570m != C16907C.TIME_UNSET) {
                    ((Handler) Assertions.m32644e(DefaultDrmSessionManager.this.f41579v)).removeCallbacksAndMessages(defaultDrmSession);
                    DefaultDrmSessionManager.this.f41573p.remove(defaultDrmSession);
                }
            }
            DefaultDrmSessionManager.this.m34919B();
        }
    }

    private DefaultDrmSessionManager(UUID uuid, ExoMediaDrm.Provider provider, MediaDrmCallback mediaDrmCallback, HashMap map, boolean z2, int[] iArr, boolean z3, LoadErrorHandlingPolicy loadErrorHandlingPolicy, long j3) {
        Assertions.m32644e(uuid);
        Assertions.m32641b(!C2433C.f38838b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f41560c = uuid;
        this.f41561d = provider;
        this.f41562e = mediaDrmCallback;
        this.f41563f = map;
        this.f41564g = z2;
        this.f41565h = iArr;
        this.f41566i = z3;
        this.f41568k = loadErrorHandlingPolicy;
        this.f41567j = new ProvisioningManagerImpl();
        this.f41569l = new ReferenceCountListenerImpl();
        this.f41580w = 0;
        this.f41571n = new ArrayList();
        this.f41572o = Sets.m80992j();
        this.f41573p = Sets.m80992j();
        this.f41570m = j3;
    }

    /* JADX INFO: renamed from: A */
    private void m34918A(Looper looper) {
        if (this.f41583z == null) {
            this.f41583z = new MediaDrmHandler(looper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public void m34919B() {
        if (this.f41575r != null && this.f41574q == 0 && this.f41571n.isEmpty() && this.f41572o.isEmpty()) {
            ((ExoMediaDrm) Assertions.m32644e(this.f41575r)).release();
            this.f41575r = null;
        }
    }

    /* JADX INFO: renamed from: C */
    private void m34920C() {
        UnmodifiableIterator it = ImmutableSet.m80311v(this.f41573p).iterator();
        while (it.hasNext()) {
            ((DrmSession) it.next()).mo34905a(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: D */
    private void m34921D() {
        UnmodifiableIterator it = ImmutableSet.m80311v(this.f41572o).iterator();
        while (it.hasNext()) {
            ((PreacquiredSessionReference) it.next()).release();
        }
    }

    /* JADX INFO: renamed from: F */
    private void m34922F(DrmSession drmSession, DrmSessionEventListener.EventDispatcher eventDispatcher) {
        drmSession.mo34905a(eventDispatcher);
        if (this.f41570m != C16907C.TIME_UNSET) {
            drmSession.mo34905a(null);
        }
    }

    /* JADX INFO: renamed from: G */
    private void m34923G(boolean z2) {
        if (z2 && this.f41578u == null) {
            Log.m32768j("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        if (Thread.currentThread() != ((Looper) Assertions.m32644e(this.f41578u)).getThread()) {
            Log.m32768j("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f41578u.getThread().getName(), new IllegalStateException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s */
    public DrmSession m34938s(Looper looper, DrmSessionEventListener.EventDispatcher eventDispatcher, Format format, boolean z2) {
        List listM34943x;
        m34918A(looper);
        DrmInitData drmInitData = format.f38950q;
        if (drmInitData == null) {
            return m34945z(MimeTypes.m32123k(format.f38947n), z2);
        }
        DefaultDrmSession defaultDrmSessionM34942w = null;
        Object[] objArr = 0;
        if (this.f41581x == null) {
            listM34943x = m34943x((DrmInitData) Assertions.m32644e(drmInitData), this.f41560c, false);
            if (listM34943x.isEmpty()) {
                MissingSchemeDataException missingSchemeDataException = new MissingSchemeDataException(this.f41560c);
                Log.m32762d("DefaultDrmSessionMgr", "DRM error", missingSchemeDataException);
                if (eventDispatcher != null) {
                    eventDispatcher.m34984l(missingSchemeDataException);
                }
                return new ErrorStateDrmSession(new DrmSession.DrmSessionException(missingSchemeDataException, 6003));
            }
        } else {
            listM34943x = null;
        }
        if (this.f41564g) {
            for (DefaultDrmSession defaultDrmSession : this.f41571n) {
                if (Util.m32981c(defaultDrmSession.f41527a, listM34943x)) {
                    defaultDrmSessionM34942w = defaultDrmSession;
                    break;
                }
            }
        } else {
            defaultDrmSessionM34942w = this.f41577t;
        }
        if (defaultDrmSessionM34942w == null) {
            defaultDrmSessionM34942w = m34942w(listM34943x, false, eventDispatcher, z2);
            if (!this.f41564g) {
                this.f41577t = defaultDrmSessionM34942w;
            }
            this.f41571n.add(defaultDrmSessionM34942w);
        } else {
            defaultDrmSessionM34942w.mo34906b(eventDispatcher);
        }
        return defaultDrmSessionM34942w;
    }

    /* JADX INFO: renamed from: t */
    private static boolean m34939t(DrmSession drmSession) {
        return drmSession.getState() == 1 && (Util.f39943a < 19 || (((DrmSession.DrmSessionException) Assertions.m32644e(drmSession.getError())).getCause() instanceof ResourceBusyException));
    }

    /* JADX INFO: renamed from: u */
    private boolean m34940u(DrmInitData drmInitData) {
        if (this.f41581x != null) {
            return true;
        }
        if (m34943x(drmInitData, this.f41560c, true).isEmpty()) {
            if (drmInitData.f38882f != 1 || !drmInitData.m31818e(0).m31824d(C2433C.f38838b)) {
                return false;
            }
            Log.m32767i("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.f41560c);
        }
        String str = drmInitData.f38881d;
        if (str == null || C16907C.CENC_TYPE_cenc.equals(str)) {
            return true;
        }
        if (C16907C.CENC_TYPE_cbcs.equals(str)) {
            return Util.f39943a >= 25;
        }
        return (C16907C.CENC_TYPE_cbc1.equals(str) || C16907C.CENC_TYPE_cens.equals(str)) ? false : true;
    }

    /* JADX INFO: renamed from: v */
    private DefaultDrmSession m34941v(List list, boolean z2, DrmSessionEventListener.EventDispatcher eventDispatcher) {
        Assertions.m32644e(this.f41575r);
        DefaultDrmSession defaultDrmSession = new DefaultDrmSession(this.f41560c, this.f41575r, this.f41567j, this.f41569l, list, this.f41580w, this.f41566i | z2, z2, this.f41581x, this.f41563f, this.f41562e, (Looper) Assertions.m32644e(this.f41578u), this.f41568k, (PlayerId) Assertions.m32644e(this.f41582y));
        defaultDrmSession.mo34906b(eventDispatcher);
        if (this.f41570m != C16907C.TIME_UNSET) {
            defaultDrmSession.mo34906b(null);
        }
        return defaultDrmSession;
    }

    /* JADX INFO: renamed from: w */
    private DefaultDrmSession m34942w(List list, boolean z2, DrmSessionEventListener.EventDispatcher eventDispatcher, boolean z3) {
        DefaultDrmSession defaultDrmSessionM34941v = m34941v(list, z2, eventDispatcher);
        if (m34939t(defaultDrmSessionM34941v) && !this.f41573p.isEmpty()) {
            m34920C();
            m34922F(defaultDrmSessionM34941v, eventDispatcher);
            defaultDrmSessionM34941v = m34941v(list, z2, eventDispatcher);
        }
        if (!m34939t(defaultDrmSessionM34941v) || !z3 || this.f41572o.isEmpty()) {
            return defaultDrmSessionM34941v;
        }
        m34921D();
        if (!this.f41573p.isEmpty()) {
            m34920C();
        }
        m34922F(defaultDrmSessionM34941v, eventDispatcher);
        return m34941v(list, z2, eventDispatcher);
    }

    /* JADX INFO: renamed from: x */
    private static List m34943x(DrmInitData drmInitData, UUID uuid, boolean z2) {
        ArrayList arrayList = new ArrayList(drmInitData.f38882f);
        for (int i3 = 0; i3 < drmInitData.f38882f; i3++) {
            DrmInitData.SchemeData schemeDataM31818e = drmInitData.m31818e(i3);
            if ((schemeDataM31818e.m31824d(uuid) || (C2433C.f38839c.equals(uuid) && schemeDataM31818e.m31824d(C2433C.f38838b))) && (schemeDataM31818e.f38887g != null || z2)) {
                arrayList.add(schemeDataM31818e);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: y */
    private synchronized void m34944y(Looper looper) {
        try {
            Looper looper2 = this.f41578u;
            if (looper2 == null) {
                this.f41578u = looper;
                this.f41579v = new Handler(looper);
            } else {
                Assertions.m32646g(looper2 == looper);
                Assertions.m32644e(this.f41579v);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: z */
    private DrmSession m34945z(int i3, boolean z2) {
        ExoMediaDrm exoMediaDrm = (ExoMediaDrm) Assertions.m32644e(this.f41575r);
        if ((exoMediaDrm.mo34996b() == 2 && FrameworkCryptoConfig.f41623d) || Util.m32930D0(this.f41565h, i3) == -1 || exoMediaDrm.mo34996b() == 1) {
            return null;
        }
        DefaultDrmSession defaultDrmSession = this.f41576s;
        if (defaultDrmSession == null) {
            DefaultDrmSession defaultDrmSessionM34942w = m34942w(ImmutableList.m80208z(), true, null, z2);
            this.f41571n.add(defaultDrmSessionM34942w);
            this.f41576s = defaultDrmSessionM34942w;
        } else {
            defaultDrmSession.mo34906b(null);
        }
        return this.f41576s;
    }

    /* JADX INFO: renamed from: E */
    public void m34946E(int i3, byte[] bArr) {
        Assertions.m32646g(this.f41571n.isEmpty());
        if (i3 == 1 || i3 == 3) {
            Assertions.m32644e(bArr);
        }
        this.f41580w = i3;
        this.f41581x = bArr;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    /* JADX INFO: renamed from: a */
    public int mo34947a(Format format) {
        m34923G(false);
        int iMo34996b = ((ExoMediaDrm) Assertions.m32644e(this.f41575r)).mo34996b();
        DrmInitData drmInitData = format.f38950q;
        if (drmInitData != null) {
            if (m34940u(drmInitData)) {
                return iMo34996b;
            }
            return 1;
        }
        if (Util.m32930D0(this.f41565h, MimeTypes.m32123k(format.f38947n)) != -1) {
            return iMo34996b;
        }
        return 0;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    /* JADX INFO: renamed from: b */
    public void mo34948b(Looper looper, PlayerId playerId) {
        m34944y(looper);
        this.f41582y = playerId;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    /* JADX INFO: renamed from: c */
    public DrmSession mo34949c(DrmSessionEventListener.EventDispatcher eventDispatcher, Format format) {
        m34923G(false);
        Assertions.m32646g(this.f41574q > 0);
        Assertions.m32648i(this.f41578u);
        return m34938s(this.f41578u, eventDispatcher, format, true);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    /* JADX INFO: renamed from: d */
    public DrmSessionManager.DrmSessionReference mo34950d(DrmSessionEventListener.EventDispatcher eventDispatcher, Format format) {
        Assertions.m32646g(this.f41574q > 0);
        Assertions.m32648i(this.f41578u);
        PreacquiredSessionReference preacquiredSessionReference = new PreacquiredSessionReference(eventDispatcher);
        preacquiredSessionReference.m34961c(format);
        return preacquiredSessionReference;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    public final void prepare() {
        m34923G(true);
        int i3 = this.f41574q;
        this.f41574q = i3 + 1;
        if (i3 != 0) {
            return;
        }
        if (this.f41575r == null) {
            ExoMediaDrm exoMediaDrmMo35002a = this.f41561d.mo35002a(this.f41560c);
            this.f41575r = exoMediaDrmMo35002a;
            exoMediaDrmMo35002a.mo35001g(new MediaDrmEventListener());
        } else if (this.f41570m != C16907C.TIME_UNSET) {
            for (int i4 = 0; i4 < this.f41571n.size(); i4++) {
                ((DefaultDrmSession) this.f41571n.get(i4)).mo34906b(null);
            }
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    public final void release() {
        m34923G(true);
        int i3 = this.f41574q - 1;
        this.f41574q = i3;
        if (i3 != 0) {
            return;
        }
        if (this.f41570m != C16907C.TIME_UNSET) {
            ArrayList arrayList = new ArrayList(this.f41571n);
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((DefaultDrmSession) arrayList.get(i4)).mo34905a(null);
            }
        }
        m34921D();
        m34919B();
    }
}
