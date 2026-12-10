package androidx.core.os;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class CancellationSignal {

    /* JADX INFO: renamed from: a */
    private boolean f35681a;

    /* JADX INFO: renamed from: b */
    private OnCancelListener f35682b;

    /* JADX INFO: renamed from: c */
    private Object f35683c;

    /* JADX INFO: renamed from: d */
    private boolean f35684d;

    public interface OnCancelListener {
        void onCancel();
    }

    /* JADX INFO: renamed from: d */
    private void m27423d() {
        while (this.f35684d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m27424a() {
        synchronized (this) {
            try {
                if (this.f35681a) {
                    return;
                }
                this.f35681a = true;
                this.f35684d = true;
                OnCancelListener onCancelListener = this.f35682b;
                Object obj = this.f35683c;
                if (onCancelListener != null) {
                    try {
                        onCancelListener.onCancel();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f35684d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null) {
                    ((android.os.CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f35684d = false;
                    notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public Object m27425b() {
        Object obj;
        synchronized (this) {
            try {
                if (this.f35683c == null) {
                    android.os.CancellationSignal cancellationSignal = new android.os.CancellationSignal();
                    this.f35683c = cancellationSignal;
                    if (this.f35681a) {
                        cancellationSignal.cancel();
                    }
                }
                obj = this.f35683c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: c */
    public void m27426c(OnCancelListener onCancelListener) {
        synchronized (this) {
            try {
                m27423d();
                if (this.f35682b == onCancelListener) {
                    return;
                }
                this.f35682b = onCancelListener;
                if (this.f35681a && onCancelListener != null) {
                    onCancelListener.onCancel();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
