package com.google.android.exoplayer2.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.EGLSurfaceTexture;
import com.google.android.exoplayer2.util.GlUtil;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: loaded from: classes6.dex */
@RequiresApi
@Deprecated
public final class PlaceholderSurface extends Surface {

    /* JADX INFO: renamed from: f */
    private static int f80802f;

    /* JADX INFO: renamed from: g */
    private static boolean f80803g;

    /* JADX INFO: renamed from: b */
    public final boolean f80804b;

    /* JADX INFO: renamed from: c */
    private final PlaceholderSurfaceThread f80805c;

    /* JADX INFO: renamed from: d */
    private boolean f80806d;

    /* JADX INFO: loaded from: classes5.dex */
    private static class PlaceholderSurfaceThread extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: b */
        private EGLSurfaceTexture f80807b;

        /* JADX INFO: renamed from: c */
        private Handler f80808c;

        /* JADX INFO: renamed from: d */
        private Error f80809d;

        /* JADX INFO: renamed from: f */
        private RuntimeException f80810f;

        /* JADX INFO: renamed from: g */
        private PlaceholderSurface f80811g;

        public PlaceholderSurfaceThread() {
            super("ExoPlayer:PlaceholderSurface");
        }

        /* JADX INFO: renamed from: b */
        private void m74242b(int i3) throws GlUtil.GlException {
            Assertions.m73586e(this.f80807b);
            this.f80807b.m73652h(i3);
            this.f80811g = new PlaceholderSurface(this, this.f80807b.m73651g(), i3 != 0);
        }

        /* JADX INFO: renamed from: d */
        private void m74243d() {
            Assertions.m73586e(this.f80807b);
            this.f80807b.m73653i();
        }

        /* JADX INFO: renamed from: a */
        public PlaceholderSurface m74244a(int i3) {
            boolean z2;
            start();
            this.f80808c = new Handler(getLooper(), this);
            this.f80807b = new EGLSurfaceTexture(this.f80808c);
            synchronized (this) {
                z2 = false;
                this.f80808c.obtainMessage(1, i3, 0).sendToTarget();
                while (this.f80811g == null && this.f80810f == null && this.f80809d == null) {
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
            RuntimeException runtimeException = this.f80810f;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.f80809d;
            if (error == null) {
                return (PlaceholderSurface) Assertions.m73586e(this.f80811g);
            }
            throw error;
        }

        /* JADX INFO: renamed from: c */
        public void m74245c() {
            Assertions.m73586e(this.f80808c);
            this.f80808c.sendEmptyMessage(2);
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
                        m74243d();
                    } catch (Throwable th) {
                        try {
                            Log.m73737d("PlaceholderSurface", "Failed to release placeholder surface", th);
                        } finally {
                            quit();
                        }
                    }
                    return true;
                }
                try {
                    m74242b(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (GlUtil.GlException e3) {
                    Log.m73737d("PlaceholderSurface", "Failed to initialize placeholder surface", e3);
                    this.f80810f = new IllegalStateException(e3);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e4) {
                    Log.m73737d("PlaceholderSurface", "Failed to initialize placeholder surface", e4);
                    this.f80809d = e4;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e5) {
                    Log.m73737d("PlaceholderSurface", "Failed to initialize placeholder surface", e5);
                    this.f80810f = e5;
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
        this.f80805c = placeholderSurfaceThread;
        this.f80804b = z2;
    }

    /* JADX INFO: renamed from: a */
    private static int m74239a(Context context) {
        if (GlUtil.m73707j(context)) {
            return GlUtil.m73708k() ? 1 : 2;
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized boolean m74240b(Context context) {
        try {
            if (!f80803g) {
                f80802f = m74239a(context);
                f80803g = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f80802f != 0;
    }

    /* JADX INFO: renamed from: c */
    public static PlaceholderSurface m74241c(Context context, boolean z2) {
        Assertions.m73588g(!z2 || m74240b(context));
        return new PlaceholderSurfaceThread().m74244a(z2 ? f80802f : 0);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f80805c) {
            try {
                if (!this.f80806d) {
                    this.f80805c.m74245c();
                    this.f80806d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
