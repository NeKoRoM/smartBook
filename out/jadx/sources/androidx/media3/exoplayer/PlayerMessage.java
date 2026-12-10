package androidx.media3.exoplayer;

import android.os.Looper;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.UnstableApi;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class PlayerMessage {

    /* JADX INFO: renamed from: a */
    private final Target f40773a;

    /* JADX INFO: renamed from: b */
    private final Sender f40774b;

    /* JADX INFO: renamed from: c */
    private final Clock f40775c;

    /* JADX INFO: renamed from: d */
    private final Timeline f40776d;

    /* JADX INFO: renamed from: e */
    private int f40777e;

    /* JADX INFO: renamed from: f */
    private Object f40778f;

    /* JADX INFO: renamed from: g */
    private Looper f40779g;

    /* JADX INFO: renamed from: h */
    private int f40780h;

    /* JADX INFO: renamed from: i */
    private long f40781i = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: j */
    private boolean f40782j = true;

    /* JADX INFO: renamed from: k */
    private boolean f40783k;

    /* JADX INFO: renamed from: l */
    private boolean f40784l;

    /* JADX INFO: renamed from: m */
    private boolean f40785m;

    /* JADX INFO: renamed from: n */
    private boolean f40786n;

    /* JADX INFO: loaded from: classes8.dex */
    public interface Sender {
        /* JADX INFO: renamed from: d */
        void mo33807d(PlayerMessage playerMessage);
    }

    /* JADX INFO: loaded from: classes13.dex */
    public interface Target {
        void handleMessage(int i3, Object obj);
    }

    public PlayerMessage(Sender sender, Target target, Timeline timeline, int i3, Clock clock, Looper looper) {
        this.f40774b = sender;
        this.f40773a = target;
        this.f40776d = timeline;
        this.f40779g = looper;
        this.f40775c = clock;
        this.f40780h = i3;
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m34010a(long j3) {
        boolean z2;
        try {
            Assertions.m32646g(this.f40783k);
            Assertions.m32646g(this.f40779g.getThread() != Thread.currentThread());
            long jElapsedRealtime = this.f40775c.elapsedRealtime() + j3;
            while (true) {
                z2 = this.f40785m;
                if (z2 || j3 <= 0) {
                    break;
                }
                this.f40775c.mo32670a();
                wait(j3);
                j3 = jElapsedRealtime - this.f40775c.elapsedRealtime();
            }
            if (!z2) {
                throw new TimeoutException("Message delivery timed out.");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f40784l;
    }

    /* JADX INFO: renamed from: b */
    public boolean m34011b() {
        return this.f40782j;
    }

    /* JADX INFO: renamed from: c */
    public Looper m34012c() {
        return this.f40779g;
    }

    /* JADX INFO: renamed from: d */
    public int m34013d() {
        return this.f40780h;
    }

    /* JADX INFO: renamed from: e */
    public Object m34014e() {
        return this.f40778f;
    }

    /* JADX INFO: renamed from: f */
    public long m34015f() {
        return this.f40781i;
    }

    /* JADX INFO: renamed from: g */
    public Target m34016g() {
        return this.f40773a;
    }

    /* JADX INFO: renamed from: h */
    public Timeline m34017h() {
        return this.f40776d;
    }

    /* JADX INFO: renamed from: i */
    public int m34018i() {
        return this.f40777e;
    }

    /* JADX INFO: renamed from: j */
    public synchronized boolean m34019j() {
        return this.f40786n;
    }

    /* JADX INFO: renamed from: k */
    public synchronized void m34020k(boolean z2) {
        this.f40784l = z2 | this.f40784l;
        this.f40785m = true;
        notifyAll();
    }

    /* JADX INFO: renamed from: l */
    public PlayerMessage m34021l() {
        Assertions.m32646g(!this.f40783k);
        if (this.f40781i == C16907C.TIME_UNSET) {
            Assertions.m32640a(this.f40782j);
        }
        this.f40783k = true;
        this.f40774b.mo33807d(this);
        return this;
    }

    /* JADX INFO: renamed from: m */
    public PlayerMessage m34022m(Object obj) {
        Assertions.m32646g(!this.f40783k);
        this.f40778f = obj;
        return this;
    }

    /* JADX INFO: renamed from: n */
    public PlayerMessage m34023n(int i3) {
        Assertions.m32646g(!this.f40783k);
        this.f40777e = i3;
        return this;
    }
}
