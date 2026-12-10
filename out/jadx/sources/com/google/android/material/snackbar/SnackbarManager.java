package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes12.dex */
class SnackbarManager {

    /* JADX INFO: renamed from: e */
    private static SnackbarManager f84654e;

    /* JADX INFO: renamed from: a */
    private final Object f84655a = new Object();

    /* JADX INFO: renamed from: b */
    private final Handler f84656b = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.google.android.material.snackbar.SnackbarManager.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            SnackbarManager.this.m78043d((SnackbarRecord) message.obj);
            return true;
        }
    });

    /* JADX INFO: renamed from: c */
    private SnackbarRecord f84657c;

    /* JADX INFO: renamed from: d */
    private SnackbarRecord f84658d;

    /* JADX INFO: loaded from: classes14.dex */
    interface Callback {
        /* JADX INFO: renamed from: a */
        void mo78003a(int i3);

        void show();
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static class SnackbarRecord {

        /* JADX INFO: renamed from: a */
        final WeakReference f84660a;

        /* JADX INFO: renamed from: b */
        int f84661b;

        /* JADX INFO: renamed from: c */
        boolean f84662c;

        SnackbarRecord(int i3, Callback callback) {
            this.f84660a = new WeakReference(callback);
            this.f84661b = i3;
        }

        /* JADX INFO: renamed from: a */
        boolean m78050a(Callback callback) {
            return callback != null && this.f84660a.get() == callback;
        }
    }

    private SnackbarManager() {
    }

    /* JADX INFO: renamed from: a */
    private boolean m78036a(SnackbarRecord snackbarRecord, int i3) {
        Callback callback = (Callback) snackbarRecord.f84660a.get();
        if (callback == null) {
            return false;
        }
        this.f84656b.removeCallbacksAndMessages(snackbarRecord);
        callback.mo78003a(i3);
        return true;
    }

    /* JADX INFO: renamed from: c */
    static SnackbarManager m78037c() {
        if (f84654e == null) {
            f84654e = new SnackbarManager();
        }
        return f84654e;
    }

    /* JADX INFO: renamed from: f */
    private boolean m78038f(Callback callback) {
        SnackbarRecord snackbarRecord = this.f84657c;
        return snackbarRecord != null && snackbarRecord.m78050a(callback);
    }

    /* JADX INFO: renamed from: g */
    private boolean m78039g(Callback callback) {
        SnackbarRecord snackbarRecord = this.f84658d;
        return snackbarRecord != null && snackbarRecord.m78050a(callback);
    }

    /* JADX INFO: renamed from: l */
    private void m78040l(SnackbarRecord snackbarRecord) {
        int i3 = snackbarRecord.f84661b;
        if (i3 == -2) {
            return;
        }
        if (i3 <= 0) {
            i3 = i3 == -1 ? 1500 : UnityAdsConstants.AdOperations.GET_TOKEN_TIMEOUT_MS;
        }
        this.f84656b.removeCallbacksAndMessages(snackbarRecord);
        Handler handler = this.f84656b;
        handler.sendMessageDelayed(Message.obtain(handler, 0, snackbarRecord), i3);
    }

    /* JADX INFO: renamed from: n */
    private void m78041n() {
        SnackbarRecord snackbarRecord = this.f84658d;
        if (snackbarRecord != null) {
            this.f84657c = snackbarRecord;
            this.f84658d = null;
            Callback callback = (Callback) snackbarRecord.f84660a.get();
            if (callback != null) {
                callback.show();
            } else {
                this.f84657c = null;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m78042b(Callback callback, int i3) {
        synchronized (this.f84655a) {
            try {
                if (m78038f(callback)) {
                    m78036a(this.f84657c, i3);
                } else if (m78039g(callback)) {
                    m78036a(this.f84658d, i3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    void m78043d(SnackbarRecord snackbarRecord) {
        synchronized (this.f84655a) {
            try {
                if (this.f84657c == snackbarRecord || this.f84658d == snackbarRecord) {
                    m78036a(snackbarRecord, 2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m78044e(Callback callback) {
        boolean z2;
        synchronized (this.f84655a) {
            try {
                z2 = m78038f(callback) || m78039g(callback);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: h */
    public void m78045h(Callback callback) {
        synchronized (this.f84655a) {
            try {
                if (m78038f(callback)) {
                    this.f84657c = null;
                    if (this.f84658d != null) {
                        m78041n();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void m78046i(Callback callback) {
        synchronized (this.f84655a) {
            try {
                if (m78038f(callback)) {
                    m78040l(this.f84657c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void m78047j(Callback callback) {
        synchronized (this.f84655a) {
            try {
                if (m78038f(callback)) {
                    SnackbarRecord snackbarRecord = this.f84657c;
                    if (!snackbarRecord.f84662c) {
                        snackbarRecord.f84662c = true;
                        this.f84656b.removeCallbacksAndMessages(snackbarRecord);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m78048k(Callback callback) {
        synchronized (this.f84655a) {
            try {
                if (m78038f(callback)) {
                    SnackbarRecord snackbarRecord = this.f84657c;
                    if (snackbarRecord.f84662c) {
                        snackbarRecord.f84662c = false;
                        m78040l(snackbarRecord);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public void m78049m(int i3, Callback callback) {
        synchronized (this.f84655a) {
            try {
                if (m78038f(callback)) {
                    SnackbarRecord snackbarRecord = this.f84657c;
                    snackbarRecord.f84661b = i3;
                    this.f84656b.removeCallbacksAndMessages(snackbarRecord);
                    m78040l(this.f84657c);
                    return;
                }
                if (m78039g(callback)) {
                    this.f84658d.f84661b = i3;
                } else {
                    this.f84658d = new SnackbarRecord(i3, callback);
                }
                SnackbarRecord snackbarRecord2 = this.f84657c;
                if (snackbarRecord2 == null || !m78036a(snackbarRecord2, 4)) {
                    this.f84657c = null;
                    m78041n();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
