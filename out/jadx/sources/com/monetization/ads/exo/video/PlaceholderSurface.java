package com.monetization.ads.exo.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.yandex.mobile.ads.impl.m10;
import com.yandex.mobile.ads.impl.oa0;
import com.yandex.mobile.ads.impl.oo0;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi
public final class PlaceholderSurface extends Surface {

    /* JADX INFO: renamed from: e */
    private static int f127688e;

    /* JADX INFO: renamed from: f */
    private static boolean f127689f;

    /* JADX INFO: renamed from: b */
    public final boolean f127690b;

    /* JADX INFO: renamed from: c */
    private final HandlerThreadC17666a f127691c;

    /* JADX INFO: renamed from: d */
    private boolean f127692d;

    /* JADX INFO: renamed from: com.monetization.ads.exo.video.PlaceholderSurface$a */
    /* JADX INFO: loaded from: classes11.dex */
    private static class HandlerThreadC17666a extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: b */
        private m10 f127693b;

        /* JADX INFO: renamed from: c */
        private Handler f127694c;

        /* JADX INFO: renamed from: d */
        @Nullable
        private Error f127695d;

        /* JADX INFO: renamed from: e */
        @Nullable
        private RuntimeException f127696e;

        /* JADX INFO: renamed from: f */
        @Nullable
        private PlaceholderSurface f127697f;

        public HandlerThreadC17666a() {
            super("ExoPlayer:PlaceholderSurface");
        }

        /* JADX INFO: renamed from: b */
        private void m116346b(int i3) {
            this.f127693b.getClass();
            this.f127693b.m138745a(i3);
            this.f127697f = new PlaceholderSurface(this, this.f127693b.m138744a(), i3 != 0);
        }

        /* JADX INFO: renamed from: a */
        public final PlaceholderSurface m116347a(int i3) {
            boolean z2;
            start();
            Handler handler = new Handler(getLooper(), this);
            this.f127694c = handler;
            this.f127693b = new m10(handler);
            synchronized (this) {
                z2 = false;
                this.f127694c.obtainMessage(1, i3, 0).sendToTarget();
                while (this.f127697f == null && this.f127696e == null && this.f127695d == null) {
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
            RuntimeException runtimeException = this.f127696e;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.f127695d;
            if (error != null) {
                throw error;
            }
            PlaceholderSurface placeholderSurface = this.f127697f;
            placeholderSurface.getClass();
            return placeholderSurface;
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i3 = message.what;
            try {
                if (i3 != 1) {
                    if (i3 != 2) {
                        return true;
                    }
                    try {
                        this.f127693b.getClass();
                        this.f127693b.m138746b();
                    } catch (Throwable th) {
                        try {
                            oo0.m139502a("PlaceholderSurface", "Failed to release placeholder surface", th);
                        } finally {
                            quit();
                        }
                    }
                    return true;
                }
                try {
                    m116346b(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e3) {
                    oo0.m139502a("PlaceholderSurface", "Failed to initialize placeholder surface", e3);
                    this.f127695d = e3;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e4) {
                    oo0.m139502a("PlaceholderSurface", "Failed to initialize placeholder surface", e4);
                    this.f127696e = e4;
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

    private PlaceholderSurface(HandlerThreadC17666a handlerThreadC17666a, SurfaceTexture surfaceTexture, boolean z2) {
        super(surfaceTexture);
        this.f127691c = handlerThreadC17666a;
        this.f127690b = z2;
    }

    /* JADX INFO: renamed from: a */
    public static PlaceholderSurface m116343a(Context context, boolean z2) {
        if (!z2 || m116344a(context)) {
            return new HandlerThreadC17666a().m116347a(z2 ? f127688e : 0);
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: a */
    public static synchronized boolean m116344a(Context context) {
        int i3;
        try {
            if (!f127689f) {
                if (oa0.m139393a(context)) {
                    i3 = oa0.m139395c() ? 1 : 2;
                } else {
                    i3 = 0;
                }
                f127688e = i3;
                f127689f = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f127688e != 0;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.f127691c) {
            try {
                if (!this.f127692d) {
                    HandlerThreadC17666a handlerThreadC17666a = this.f127691c;
                    handlerThreadC17666a.f127694c.getClass();
                    handlerThreadC17666a.f127694c.sendEmptyMessage(2);
                    this.f127692d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
