package androidx.media3.exoplayer.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.annotation.RequiresApi;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.EGLSurfaceTexture;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi
@UnstableApi
public final class PlaceholderSurface extends Surface {

    /* JADX INFO: renamed from: f */
    private static int f43739f;

    /* JADX INFO: renamed from: g */
    private static boolean f43740g;

    /* JADX INFO: renamed from: b */
    public final boolean f43741b;

    /* JADX INFO: renamed from: c */
    private final PlaceholderSurfaceThread f43742c;

    /* JADX INFO: renamed from: d */
    private boolean f43743d;

    /* JADX INFO: loaded from: classes11.dex */
    private static class PlaceholderSurfaceThread extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: b */
        private EGLSurfaceTexture f43744b;

        /* JADX INFO: renamed from: c */
        private Handler f43745c;

        /* JADX INFO: renamed from: d */
        private Error f43746d;

        /* JADX INFO: renamed from: f */
        private RuntimeException f43747f;

        /* JADX INFO: renamed from: g */
        private PlaceholderSurface f43748g;

        public PlaceholderSurfaceThread() {
            super("ExoPlayer:PlaceholderSurface");
        }

        /* JADX INFO: renamed from: b */
        private void m37024b(int i3) throws GlUtil.GlException {
            Assertions.m32644e(this.f43744b);
            this.f43744b.m32697h(i3);
            this.f43748g = new PlaceholderSurface(this, this.f43744b.m32696g(), i3 != 0);
        }

        /* JADX INFO: renamed from: d */
        private void m37025d() {
            Assertions.m32644e(this.f43744b);
            this.f43744b.m32698i();
        }

        /* JADX INFO: renamed from: a */
        public PlaceholderSurface m37026a(int i3) {
            boolean z2;
            start();
            this.f43745c = new Handler(getLooper(), this);
            this.f43744b = new EGLSurfaceTexture(this.f43745c);
            synchronized (this) {
                z2 = false;
                this.f43745c.obtainMessage(1, i3, 0).sendToTarget();
                while (this.f43748g == null && this.f43747f == null && this.f43746d == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z2 = true;
                    }
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.f43747f;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.f43746d;
            if (error == null) {
                return (PlaceholderSurface) Assertions.m32644e(this.f43748g);
            }
            throw error;
        }

        /* JADX INFO: renamed from: c */
        public void m37027c() {
            Assertions.m32644e(this.f43745c);
            this.f43745c.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i3 = message.what;
            try {
                if (i3 != 1) {
                    if (i3 != 2) {
                        return true;
                    }
                    try {
                        m37025d();
                    } catch (Throwable th) {
                        try {
                            Log.m32762d("PlaceholderSurface", "Failed to release placeholder surface", th);
                        } finally {
                            quit();
                        }
                    }
                    return true;
                }
                try {
                    m37024b(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (GlUtil.GlException e3) {
                    Log.m32762d("PlaceholderSurface", "Failed to initialize placeholder surface", e3);
                    this.f43747f = new IllegalStateException(e3);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e4) {
                    Log.m32762d("PlaceholderSurface", "Failed to initialize placeholder surface", e4);
                    this.f43746d = e4;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e5) {
                    Log.m32762d("PlaceholderSurface", "Failed to initialize placeholder surface", e5);
                    this.f43747f = e5;
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th2) {
                synchronized (this) {
                    notify();
                    throw th2;
                }
            }
        }
    }

    private PlaceholderSurface(PlaceholderSurfaceThread placeholderSurfaceThread, SurfaceTexture surfaceTexture, boolean z2) {
        super(surfaceTexture);
        this.f43742c = placeholderSurfaceThread;
        this.f43741b = z2;
    }

    /* JADX INFO: renamed from: a */
    private static int m37021a(Context context) {
        if (GlUtil.m32720i(context)) {
            return GlUtil.m32721j() ? 1 : 2;
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized boolean m37022b(Context context) {
        try {
            if (!f43740g) {
                f43739f = m37021a(context);
                f43740g = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f43739f != 0;
    }

    /* JADX INFO: renamed from: c */
    public static PlaceholderSurface m37023c(Context context, boolean z2) {
        Assertions.m32646g(!z2 || m37022b(context));
        return new PlaceholderSurfaceThread().m37026a(z2 ? f43739f : 0);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f43742c) {
            try {
                if (!this.f43743d) {
                    this.f43742c.m37027c();
                    this.f43743d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
