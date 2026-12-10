package com.google.android.exoplayer2.upstream;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class Loader implements LoaderErrorThrower {

    /* JADX INFO: renamed from: d */
    public static final LoadErrorAction f80148d;

    /* JADX INFO: renamed from: e */
    public static final LoadErrorAction f80149e;

    /* JADX INFO: renamed from: f */
    public static final LoadErrorAction f80150f;

    /* JADX INFO: renamed from: g */
    public static final LoadErrorAction f80151g;

    /* JADX INFO: renamed from: a */
    private final ExecutorService f80152a;

    /* JADX INFO: renamed from: b */
    private LoadTask f80153b;

    /* JADX INFO: renamed from: c */
    private IOException f80154c;

    /* JADX INFO: loaded from: classes2.dex */
    public interface Callback<T extends Loadable> {
        /* JADX INFO: renamed from: F */
        void mo70894F(Loadable loadable, long j3, long j4, boolean z2);

        /* JADX INFO: renamed from: I */
        void mo70895I(Loadable loadable, long j3, long j4);

        /* JADX INFO: renamed from: P */
        LoadErrorAction mo70901P(Loadable loadable, long j3, long j4, IOException iOException, int i3);
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class LoadErrorAction {

        /* JADX INFO: renamed from: a */
        private final int f80155a;

        /* JADX INFO: renamed from: b */
        private final long f80156b;

        private LoadErrorAction(int i3, long j3) {
            this.f80155a = i3;
            this.f80156b = j3;
        }

        /* JADX INFO: renamed from: c */
        public boolean m73373c() {
            int i3 = this.f80155a;
            return i3 == 0 || i3 == 1;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @SuppressLint({"HandlerLeak"})
    private final class LoadTask<T extends Loadable> extends Handler implements Runnable {

        /* JADX INFO: renamed from: b */
        public final int f80157b;

        /* JADX INFO: renamed from: c */
        private final Loadable f80158c;

        /* JADX INFO: renamed from: d */
        private final long f80159d;

        /* JADX INFO: renamed from: f */
        private Callback f80160f;

        /* JADX INFO: renamed from: g */
        private IOException f80161g;

        /* JADX INFO: renamed from: h */
        private int f80162h;

        /* JADX INFO: renamed from: i */
        private Thread f80163i;

        /* JADX INFO: renamed from: j */
        private boolean f80164j;

        /* JADX INFO: renamed from: k */
        private volatile boolean f80165k;

        public LoadTask(Looper looper, Loadable loadable, Callback callback, int i3, long j3) {
            super(looper);
            this.f80158c = loadable;
            this.f80160f = callback;
            this.f80157b = i3;
            this.f80159d = j3;
        }

        /* JADX INFO: renamed from: b */
        private void m73374b() {
            this.f80161g = null;
            Loader.this.f80152a.execute((Runnable) Assertions.m73586e(Loader.this.f80153b));
        }

        /* JADX INFO: renamed from: c */
        private void m73375c() {
            Loader.this.f80153b = null;
        }

        /* JADX INFO: renamed from: d */
        private long m73376d() {
            return Math.min((this.f80162h - 1) * 1000, 5000);
        }

        /* JADX INFO: renamed from: a */
        public void m73377a(boolean z2) {
            this.f80165k = z2;
            this.f80161g = null;
            if (hasMessages(0)) {
                this.f80164j = true;
                removeMessages(0);
                if (!z2) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    try {
                        this.f80164j = true;
                        this.f80158c.cancelLoad();
                        Thread thread = this.f80163i;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (z2) {
                m73375c();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((Callback) Assertions.m73586e(this.f80160f)).mo70894F(this.f80158c, jElapsedRealtime, jElapsedRealtime - this.f80159d, true);
                this.f80160f = null;
            }
        }

        /* JADX INFO: renamed from: e */
        public void m73378e(int i3) throws IOException {
            IOException iOException = this.f80161g;
            if (iOException != null && this.f80162h > i3) {
                throw iOException;
            }
        }

        /* JADX INFO: renamed from: f */
        public void m73379f(long j3) {
            Assertions.m73588g(Loader.this.f80153b == null);
            Loader.this.f80153b = this;
            if (j3 > 0) {
                sendEmptyMessageDelayed(0, j3);
            } else {
                m73374b();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f80165k) {
                return;
            }
            int i3 = message.what;
            if (i3 == 0) {
                m73374b();
                return;
            }
            if (i3 == 3) {
                throw ((Error) message.obj);
            }
            m73375c();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j3 = jElapsedRealtime - this.f80159d;
            Callback callback = (Callback) Assertions.m73586e(this.f80160f);
            if (this.f80164j) {
                callback.mo70894F(this.f80158c, jElapsedRealtime, j3, false);
                return;
            }
            int i4 = message.what;
            if (i4 == 1) {
                try {
                    callback.mo70895I(this.f80158c, jElapsedRealtime, j3);
                    return;
                } catch (RuntimeException e3) {
                    Log.m73737d("LoadTask", "Unexpected exception handling load completed", e3);
                    Loader.this.f80154c = new UnexpectedLoaderException(e3);
                    return;
                }
            }
            if (i4 != 2) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f80161g = iOException;
            int i5 = this.f80162h + 1;
            this.f80162h = i5;
            LoadErrorAction loadErrorActionMo70901P = callback.mo70901P(this.f80158c, jElapsedRealtime, j3, iOException, i5);
            if (loadErrorActionMo70901P.f80155a == 3) {
                Loader.this.f80154c = this.f80161g;
            } else if (loadErrorActionMo70901P.f80155a != 2) {
                if (loadErrorActionMo70901P.f80155a == 1) {
                    this.f80162h = 1;
                }
                m73379f(loadErrorActionMo70901P.f80156b != C16907C.TIME_UNSET ? loadErrorActionMo70901P.f80156b : m73376d());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z2;
            try {
                synchronized (this) {
                    z2 = this.f80164j;
                    this.f80163i = Thread.currentThread();
                }
                if (!z2) {
                    TraceUtil.m73948a("load:" + this.f80158c.getClass().getSimpleName());
                    try {
                        this.f80158c.load();
                        TraceUtil.m73950c();
                    } catch (Throwable th) {
                        TraceUtil.m73950c();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.f80163i = null;
                    Thread.interrupted();
                }
                if (this.f80165k) {
                    return;
                }
                sendEmptyMessage(1);
            } catch (IOException e3) {
                if (this.f80165k) {
                    return;
                }
                obtainMessage(2, e3).sendToTarget();
            } catch (Error e4) {
                if (!this.f80165k) {
                    Log.m73737d("LoadTask", "Unexpected error loading stream", e4);
                    obtainMessage(3, e4).sendToTarget();
                }
                throw e4;
            } catch (Exception e5) {
                if (this.f80165k) {
                    return;
                }
                Log.m73737d("LoadTask", "Unexpected exception loading stream", e5);
                obtainMessage(2, new UnexpectedLoaderException(e5)).sendToTarget();
            } catch (OutOfMemoryError e6) {
                if (this.f80165k) {
                    return;
                }
                Log.m73737d("LoadTask", "OutOfMemory error loading stream", e6);
                obtainMessage(2, new UnexpectedLoaderException(e6)).sendToTarget();
            }
        }
    }

    public interface Loadable {
        void cancelLoad();

        void load();
    }

    /* JADX INFO: loaded from: classes7.dex */
    public interface ReleaseCallback {
        void onLoaderReleased();
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class ReleaseTask implements Runnable {

        /* JADX INFO: renamed from: b */
        private final ReleaseCallback f80167b;

        public ReleaseTask(ReleaseCallback releaseCallback) {
            this.f80167b = releaseCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f80167b.onLoaderReleased();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable th) {
            super("Unexpected " + th.getClass().getSimpleName() + ": " + th.getMessage(), th);
        }
    }

    static {
        long j3 = C16907C.TIME_UNSET;
        f80148d = m73362g(false, C16907C.TIME_UNSET);
        f80149e = m73362g(true, C16907C.TIME_UNSET);
        f80150f = new LoadErrorAction(2, j3);
        f80151g = new LoadErrorAction(3, j3);
    }

    public Loader(String str) {
        this.f80152a = Util.m73962C0("ExoPlayer:Loader:" + str);
    }

    /* JADX INFO: renamed from: g */
    public static LoadErrorAction m73362g(boolean z2, long j3) {
        return new LoadErrorAction(z2 ? 1 : 0, j3);
    }

    /* JADX INFO: renamed from: e */
    public void m73363e() {
        ((LoadTask) Assertions.m73590i(this.f80153b)).m73377a(false);
    }

    /* JADX INFO: renamed from: f */
    public void m73364f() {
        this.f80154c = null;
    }

    /* JADX INFO: renamed from: h */
    public boolean m73365h() {
        return this.f80154c != null;
    }

    /* JADX INFO: renamed from: i */
    public boolean m73366i() {
        return this.f80153b != null;
    }

    /* JADX INFO: renamed from: j */
    public void m73367j(int i3) throws IOException {
        IOException iOException = this.f80154c;
        if (iOException != null) {
            throw iOException;
        }
        LoadTask loadTask = this.f80153b;
        if (loadTask != null) {
            if (i3 == Integer.MIN_VALUE) {
                i3 = loadTask.f80157b;
            }
            loadTask.m73378e(i3);
        }
    }

    /* JADX INFO: renamed from: k */
    public void m73368k() {
        m73369l(null);
    }

    /* JADX INFO: renamed from: l */
    public void m73369l(ReleaseCallback releaseCallback) {
        LoadTask loadTask = this.f80153b;
        if (loadTask != null) {
            loadTask.m73377a(true);
        }
        if (releaseCallback != null) {
            this.f80152a.execute(new ReleaseTask(releaseCallback));
        }
        this.f80152a.shutdown();
    }

    /* JADX INFO: renamed from: m */
    public long m73370m(Loadable loadable, Callback callback, int i3) {
        Looper looper = (Looper) Assertions.m73590i(Looper.myLooper());
        this.f80154c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new LoadTask(looper, loadable, callback, i3, jElapsedRealtime).m73379f(0L);
        return jElapsedRealtime;
    }

    @Override // com.google.android.exoplayer2.upstream.LoaderErrorThrower
    public void maybeThrowError() throws IOException {
        m73367j(Integer.MIN_VALUE);
    }
}
