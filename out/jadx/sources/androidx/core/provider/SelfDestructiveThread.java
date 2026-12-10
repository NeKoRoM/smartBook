package androidx.core.provider;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.RestrictTo;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes9.dex */
@RestrictTo
@Deprecated
public class SelfDestructiveThread {

    /* JADX INFO: renamed from: a */
    private final Object f35758a;

    /* JADX INFO: renamed from: b */
    private HandlerThread f35759b;

    /* JADX INFO: renamed from: c */
    private Handler f35760c;

    /* JADX INFO: renamed from: d */
    private final int f35761d;

    /* JADX INFO: renamed from: androidx.core.provider.SelfDestructiveThread$1 */
    class C20041 implements Handler.Callback {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SelfDestructiveThread f35762b;

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i3 = message.what;
            if (i3 == 0) {
                this.f35762b.m27543a();
                return true;
            }
            if (i3 != 1) {
                return true;
            }
            this.f35762b.m27544b((Runnable) message.obj);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.core.provider.SelfDestructiveThread$2 */
    /* JADX INFO: loaded from: classes14.dex */
    class RunnableC20052 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Callable f35763b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Handler f35764c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ ReplyCallback f35765d;

        @Override // java.lang.Runnable
        public void run() {
            final Object objCall;
            try {
                objCall = this.f35763b.call();
            } catch (Exception unused) {
                objCall = null;
            }
            this.f35764c.post(new Runnable() { // from class: androidx.core.provider.SelfDestructiveThread.2.1
                @Override // java.lang.Runnable
                public void run() {
                    RunnableC20052.this.f35765d.m27545a(objCall);
                }
            });
        }
    }

    /* JADX INFO: renamed from: androidx.core.provider.SelfDestructiveThread$3 */
    /* JADX INFO: loaded from: classes3.dex */
    class RunnableC20063 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AtomicReference f35768b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Callable f35769c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ ReentrantLock f35770d;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ AtomicBoolean f35771f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ Condition f35772g;

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f35768b.set(this.f35769c.call());
            } catch (Exception unused) {
            }
            this.f35770d.lock();
            try {
                this.f35771f.set(false);
                this.f35772g.signal();
            } finally {
                this.f35770d.unlock();
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface ReplyCallback<T> {
        /* JADX INFO: renamed from: a */
        void m27545a(Object obj);
    }

    /* JADX INFO: renamed from: a */
    void m27543a() {
        synchronized (this.f35758a) {
            try {
                if (this.f35760c.hasMessages(1)) {
                    return;
                }
                this.f35759b.quit();
                this.f35759b = null;
                this.f35760c = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    void m27544b(Runnable runnable) {
        runnable.run();
        synchronized (this.f35758a) {
            this.f35760c.removeMessages(0);
            Handler handler = this.f35760c;
            handler.sendMessageDelayed(handler.obtainMessage(0), this.f35761d);
        }
    }
}
