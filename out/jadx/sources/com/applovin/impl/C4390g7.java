package com.applovin.impl;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;

/* JADX INFO: renamed from: com.applovin.impl.g7 */
/* JADX INFO: loaded from: classes5.dex */
public final class C4390g7 extends Surface {

    /* JADX INFO: renamed from: d */
    private static int f54628d;

    /* JADX INFO: renamed from: f */
    private static boolean f54629f;

    /* JADX INFO: renamed from: a */
    public final boolean f54630a;

    /* JADX INFO: renamed from: b */
    private final b f54631b;

    /* JADX INFO: renamed from: c */
    private boolean f54632c;

    /* JADX INFO: renamed from: com.applovin.impl.g7$b */
    /* JADX INFO: loaded from: classes11.dex */
    private static class b extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: a */
        private RunnableC4611m7 f54633a;

        /* JADX INFO: renamed from: b */
        private Handler f54634b;

        /* JADX INFO: renamed from: c */
        private Error f54635c;

        /* JADX INFO: renamed from: d */
        private RuntimeException f54636d;

        /* JADX INFO: renamed from: f */
        private C4390g7 f54637f;

        public b() {
            super("ExoPlayer:DummySurface");
        }

        /* JADX INFO: renamed from: b */
        private void m48211b() {
            AbstractC4198b1.m46363a(this.f54633a);
            this.f54633a.m49675d();
        }

        /* JADX INFO: renamed from: b */
        private void m48212b(int i3) {
            AbstractC4198b1.m46363a(this.f54633a);
            this.f54633a.m49673a(i3);
            this.f54637f = new C4390g7(this, this.f54633a.m49674c(), i3 != 0);
        }

        /* JADX INFO: renamed from: a */
        public C4390g7 m48213a(int i3) {
            boolean z2;
            start();
            this.f54634b = new Handler(getLooper(), this);
            this.f54633a = new RunnableC4611m7(this.f54634b);
            synchronized (this) {
                z2 = false;
                this.f54634b.obtainMessage(1, i3, 0).sendToTarget();
                while (this.f54637f == null && this.f54636d == null && this.f54635c == null) {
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
            RuntimeException runtimeException = this.f54636d;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.f54635c;
            if (error == null) {
                return (C4390g7) AbstractC4198b1.m46363a(this.f54637f);
            }
            throw error;
        }

        /* JADX INFO: renamed from: a */
        public void m48214a() {
            AbstractC4198b1.m46363a(this.f54634b);
            this.f54634b.sendEmptyMessage(2);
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
                        m48211b();
                    } catch (Throwable th) {
                        try {
                            AbstractC4791oc.m50446a("DummySurface", "Failed to release dummy surface", th);
                        } finally {
                            quit();
                        }
                    }
                    return true;
                }
                try {
                    m48212b(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e3) {
                    AbstractC4791oc.m50446a("DummySurface", "Failed to initialize dummy surface", e3);
                    this.f54635c = e3;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e4) {
                    AbstractC4791oc.m50446a("DummySurface", "Failed to initialize dummy surface", e4);
                    this.f54636d = e4;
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

    private C4390g7(b bVar, SurfaceTexture surfaceTexture, boolean z2) {
        super(surfaceTexture);
        this.f54631b = bVar;
        this.f54630a = z2;
    }

    /* JADX INFO: renamed from: a */
    private static int m48208a(Context context) {
        if (AbstractC4129aa.m45839a(context)) {
            return AbstractC4129aa.m45841c() ? 1 : 2;
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static C4390g7 m48209a(Context context, boolean z2) {
        AbstractC4198b1.m46369b(!z2 || m48210b(context));
        return new b().m48213a(z2 ? f54628d : 0);
    }

    /* JADX INFO: renamed from: b */
    public static synchronized boolean m48210b(Context context) {
        try {
            if (!f54629f) {
                f54628d = m48208a(context);
                f54629f = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f54628d != 0;
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f54631b) {
            try {
                if (!this.f54632c) {
                    this.f54631b.m48214a();
                    this.f54632c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
