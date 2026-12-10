package androidx.media3.exoplayer.upstream;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
@UnstableApi
public final class Loader implements LoaderErrorThrower {

    /* JADX INFO: renamed from: d */
    public static final LoadErrorAction f43483d;

    /* JADX INFO: renamed from: e */
    public static final LoadErrorAction f43484e;

    /* JADX INFO: renamed from: f */
    public static final LoadErrorAction f43485f;

    /* JADX INFO: renamed from: g */
    public static final LoadErrorAction f43486g;

    /* JADX INFO: renamed from: a */
    private final ExecutorService f43487a;

    /* JADX INFO: renamed from: b */
    private LoadTask f43488b;

    /* JADX INFO: renamed from: c */
    private IOException f43489c;

    /* JADX INFO: loaded from: classes3.dex */
    public interface Callback<T extends Loadable> {
        /* JADX INFO: renamed from: j */
        LoadErrorAction mo35212j(Loadable loadable, long j3, long j4, IOException iOException, int i3);

        /* JADX INFO: renamed from: m */
        void mo35214m(Loadable loadable, long j3, long j4, boolean z2);

        /* JADX INFO: renamed from: o */
        void mo35215o(Loadable loadable, long j3, long j4);
    }

    public static final class LoadErrorAction {

        /* JADX INFO: renamed from: a */
        private final int f43490a;

        /* JADX INFO: renamed from: b */
        private final long f43491b;

        private LoadErrorAction(int i3, long j3) {
            this.f43490a = i3;
            this.f43491b = j3;
        }

        /* JADX INFO: renamed from: c */
        public boolean m36791c() {
            int i3 = this.f43490a;
            return i3 == 0 || i3 == 1;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @SuppressLint({"HandlerLeak"})
    private final class LoadTask<T extends Loadable> extends Handler implements Runnable {

        /* JADX INFO: renamed from: b */
        public final int f43492b;

        /* JADX INFO: renamed from: c */
        private final Loadable f43493c;

        /* JADX INFO: renamed from: d */
        private final long f43494d;

        /* JADX INFO: renamed from: f */
        private Callback f43495f;

        /* JADX INFO: renamed from: g */
        private IOException f43496g;

        /* JADX INFO: renamed from: h */
        private int f43497h;

        /* JADX INFO: renamed from: i */
        private Thread f43498i;

        /* JADX INFO: renamed from: j */
        private boolean f43499j;

        /* JADX INFO: renamed from: k */
        private volatile boolean f43500k;

        public LoadTask(Looper looper, Loadable loadable, Callback callback, int i3, long j3) {
            super(looper);
            this.f43493c = loadable;
            this.f43495f = callback;
            this.f43492b = i3;
            this.f43494d = j3;
        }

        /* JADX INFO: renamed from: b */
        private void m36792b() {
            this.f43496g = null;
            Loader.this.f43487a.execute((Runnable) Assertions.m32644e(Loader.this.f43488b));
        }

        /* JADX INFO: renamed from: c */
        private void m36793c() {
            Loader.this.f43488b = null;
        }

        /* JADX INFO: renamed from: d */
        private long m36794d() {
            return Math.min((this.f43497h - 1) * 1000, 5000);
        }

        /* JADX INFO: renamed from: a */
        public void m36795a(boolean z2) {
            this.f43500k = z2;
            this.f43496g = null;
            if (hasMessages(0)) {
                this.f43499j = true;
                removeMessages(0);
                if (!z2) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    try {
                        this.f43499j = true;
                        this.f43493c.cancelLoad();
                        Thread thread = this.f43498i;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (z2) {
                m36793c();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((Callback) Assertions.m32644e(this.f43495f)).mo35214m(this.f43493c, jElapsedRealtime, jElapsedRealtime - this.f43494d, true);
                this.f43495f = null;
            }
        }

        /* JADX INFO: renamed from: e */
        public void m36796e(int i3) throws IOException {
            IOException iOException = this.f43496g;
            if (iOException != null && this.f43497h > i3) {
                throw iOException;
            }
        }

        /* JADX INFO: renamed from: f */
        public void m36797f(long j3) {
            Assertions.m32646g(Loader.this.f43488b == null);
            Loader.this.f43488b = this;
            if (j3 > 0) {
                sendEmptyMessageDelayed(0, j3);
            } else {
                m36792b();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f43500k) {
                return;
            }
            int i3 = message.what;
            if (i3 == 0) {
                m36792b();
                return;
            }
            if (i3 == 3) {
                throw ((Error) message.obj);
            }
            m36793c();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j3 = jElapsedRealtime - this.f43494d;
            Callback callback = (Callback) Assertions.m32644e(this.f43495f);
            if (this.f43499j) {
                callback.mo35214m(this.f43493c, jElapsedRealtime, j3, false);
                return;
            }
            int i4 = message.what;
            if (i4 == 1) {
                try {
                    callback.mo35215o(this.f43493c, jElapsedRealtime, j3);
                    return;
                } catch (RuntimeException e3) {
                    Log.m32762d("LoadTask", "Unexpected exception handling load completed", e3);
                    Loader.this.f43489c = new UnexpectedLoaderException(e3);
                    return;
                }
            }
            if (i4 != 2) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f43496g = iOException;
            int i5 = this.f43497h + 1;
            this.f43497h = i5;
            LoadErrorAction loadErrorActionMo35212j = callback.mo35212j(this.f43493c, jElapsedRealtime, j3, iOException, i5);
            if (loadErrorActionMo35212j.f43490a == 3) {
                Loader.this.f43489c = this.f43496g;
            } else if (loadErrorActionMo35212j.f43490a != 2) {
                if (loadErrorActionMo35212j.f43490a == 1) {
                    this.f43497h = 1;
                }
                m36797f(loadErrorActionMo35212j.f43491b != C16907C.TIME_UNSET ? loadErrorActionMo35212j.f43491b : m36794d());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z2;
            try {
                synchronized (this) {
                    z2 = this.f43499j;
                    this.f43498i = Thread.currentThread();
                }
                if (!z2) {
                    TraceUtil.m32914a("load:" + this.f43493c.getClass().getSimpleName());
                    try {
                        this.f43493c.load();
                        TraceUtil.m32916c();
                    } catch (Throwable th) {
                        TraceUtil.m32916c();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.f43498i = null;
                    Thread.interrupted();
                }
                if (this.f43500k) {
                    return;
                }
                sendEmptyMessage(1);
            } catch (IOException e3) {
                if (this.f43500k) {
                    return;
                }
                obtainMessage(2, e3).sendToTarget();
            } catch (Error e4) {
                if (!this.f43500k) {
                    Log.m32762d("LoadTask", "Unexpected error loading stream", e4);
                    obtainMessage(3, e4).sendToTarget();
                }
                throw e4;
            } catch (Exception e5) {
                if (this.f43500k) {
                    return;
                }
                Log.m32762d("LoadTask", "Unexpected exception loading stream", e5);
                obtainMessage(2, new UnexpectedLoaderException(e5)).sendToTarget();
            } catch (OutOfMemoryError e6) {
                if (this.f43500k) {
                    return;
                }
                Log.m32762d("LoadTask", "OutOfMemory error loading stream", e6);
                obtainMessage(2, new UnexpectedLoaderException(e6)).sendToTarget();
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface Loadable {
        void cancelLoad();

        void load();
    }

    /* JADX INFO: loaded from: classes13.dex */
    public interface ReleaseCallback {
        void onLoaderReleased();
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class ReleaseTask implements Runnable {

        /* JADX INFO: renamed from: b */
        private final ReleaseCallback f43502b;

        public ReleaseTask(ReleaseCallback releaseCallback) {
            this.f43502b = releaseCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f43502b.onLoaderReleased();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable th) {
            super("Unexpected " + th.getClass().getSimpleName() + ": " + th.getMessage(), th);
        }
    }

    static {
        long j3 = C16907C.TIME_UNSET;
        f43483d = m36779g(false, C16907C.TIME_UNSET);
        f43484e = m36779g(true, C16907C.TIME_UNSET);
        f43485f = new LoadErrorAction(2, j3);
        f43486g = new LoadErrorAction(3, j3);
    }

    public Loader(String str) {
        this.f43487a = Util.m32938H0("ExoPlayer:Loader:" + str);
    }

    /* JADX INFO: renamed from: g */
    public static LoadErrorAction m36779g(boolean z2, long j3) {
        return new LoadErrorAction(z2 ? 1 : 0, j3);
    }

    /* JADX INFO: renamed from: e */
    public void m36780e() {
        ((LoadTask) Assertions.m32648i(this.f43488b)).m36795a(false);
    }

    /* JADX INFO: renamed from: f */
    public void m36781f() {
        this.f43489c = null;
    }

    /* JADX INFO: renamed from: h */
    public boolean m36782h() {
        return this.f43489c != null;
    }

    /* JADX INFO: renamed from: i */
    public boolean m36783i() {
        return this.f43488b != null;
    }

    /* JADX INFO: renamed from: j */
    public void m36784j() throws IOException {
        m36785k(Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: k */
    public void m36785k(int i3) throws IOException {
        IOException iOException = this.f43489c;
        if (iOException != null) {
            throw iOException;
        }
        LoadTask loadTask = this.f43488b;
        if (loadTask != null) {
            if (i3 == Integer.MIN_VALUE) {
                i3 = loadTask.f43492b;
            }
            loadTask.m36796e(i3);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m36786l() {
        m36787m(null);
    }

    /* JADX INFO: renamed from: m */
    public void m36787m(ReleaseCallback releaseCallback) {
        LoadTask loadTask = this.f43488b;
        if (loadTask != null) {
            loadTask.m36795a(true);
        }
        if (releaseCallback != null) {
            this.f43487a.execute(new ReleaseTask(releaseCallback));
        }
        this.f43487a.shutdown();
    }

    /* JADX INFO: renamed from: n */
    public long m36788n(Loadable loadable, Callback callback, int i3) {
        Looper looper = (Looper) Assertions.m32648i(Looper.myLooper());
        this.f43489c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new LoadTask(looper, loadable, callback, i3, jElapsedRealtime).m36797f(0L);
        return jElapsedRealtime;
    }
}
