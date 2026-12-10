package com.google.android.exoplayer2;

import android.os.Looper;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class PlayerMessage {

    /* JADX INFO: renamed from: a */
    private final Target f74043a;

    /* JADX INFO: renamed from: b */
    private final Sender f74044b;

    /* JADX INFO: renamed from: c */
    private final Clock f74045c;

    /* JADX INFO: renamed from: d */
    private final Timeline f74046d;

    /* JADX INFO: renamed from: e */
    private int f74047e;

    /* JADX INFO: renamed from: f */
    private Object f74048f;

    /* JADX INFO: renamed from: g */
    private Looper f74049g;

    /* JADX INFO: renamed from: h */
    private int f74050h;

    /* JADX INFO: renamed from: i */
    private long f74051i = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: j */
    private boolean f74052j = true;

    /* JADX INFO: renamed from: k */
    private boolean f74053k;

    /* JADX INFO: renamed from: l */
    private boolean f74054l;

    /* JADX INFO: renamed from: m */
    private boolean f74055m;

    /* JADX INFO: renamed from: n */
    private boolean f74056n;

    /* JADX INFO: loaded from: classes4.dex */
    public interface Sender {
        /* JADX INFO: renamed from: d */
        void mo67540d(PlayerMessage playerMessage);
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface Target {
        void handleMessage(int i3, Object obj);
    }

    public PlayerMessage(Sender sender, Target target, Timeline timeline, int i3, Clock clock, Looper looper) {
        this.f74044b = sender;
        this.f74043a = target;
        this.f74046d = timeline;
        this.f74049g = looper;
        this.f74045c = clock;
        this.f74050h = i3;
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m68015a(long j3) {
        boolean z2;
        try {
            Assertions.m73588g(this.f74053k);
            Assertions.m73588g(this.f74049g.getThread() != Thread.currentThread());
            long jElapsedRealtime = this.f74045c.elapsedRealtime() + j3;
            while (true) {
                z2 = this.f74055m;
                if (z2 || j3 <= 0) {
                    break;
                }
                this.f74045c.mo73612a();
                wait(j3);
                j3 = jElapsedRealtime - this.f74045c.elapsedRealtime();
            }
            if (!z2) {
                throw new TimeoutException("Message delivery timed out.");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f74054l;
    }

    /* JADX INFO: renamed from: b */
    public boolean m68016b() {
        return this.f74052j;
    }

    /* JADX INFO: renamed from: c */
    public Looper m68017c() {
        return this.f74049g;
    }

    /* JADX INFO: renamed from: d */
    public int m68018d() {
        return this.f74050h;
    }

    /* JADX INFO: renamed from: e */
    public Object m68019e() {
        return this.f74048f;
    }

    /* JADX INFO: renamed from: f */
    public long m68020f() {
        return this.f74051i;
    }

    /* JADX INFO: renamed from: g */
    public Target m68021g() {
        return this.f74043a;
    }

    /* JADX INFO: renamed from: h */
    public Timeline m68022h() {
        return this.f74046d;
    }

    /* JADX INFO: renamed from: i */
    public int m68023i() {
        return this.f74047e;
    }

    /* JADX INFO: renamed from: j */
    public synchronized boolean m68024j() {
        return this.f74056n;
    }

    /* JADX INFO: renamed from: k */
    public synchronized void m68025k(boolean z2) {
        this.f74054l = z2 | this.f74054l;
        this.f74055m = true;
        notifyAll();
    }

    /* JADX INFO: renamed from: l */
    public PlayerMessage m68026l() {
        Assertions.m73588g(!this.f74053k);
        if (this.f74051i == C16907C.TIME_UNSET) {
            Assertions.m73582a(this.f74052j);
        }
        this.f74053k = true;
        this.f74044b.mo67540d(this);
        return this;
    }

    /* JADX INFO: renamed from: m */
    public PlayerMessage m68027m(Object obj) {
        Assertions.m73588g(!this.f74053k);
        this.f74048f = obj;
        return this;
    }

    /* JADX INFO: renamed from: n */
    public PlayerMessage m68028n(int i3) {
        Assertions.m73588g(!this.f74053k);
        this.f74047e = i3;
        return this;
    }
}
