package androidx.media3.common;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.json.C14170v8;
import java.io.IOException;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class PriorityTaskManager {

    /* JADX INFO: renamed from: a */
    private final Object f39327a;

    /* JADX INFO: renamed from: b */
    private final PriorityQueue f39328b;

    /* JADX INFO: renamed from: c */
    private int f39329c;

    /* JADX INFO: loaded from: classes8.dex */
    public static class PriorityTooLowException extends IOException {
        public PriorityTooLowException(int i3, int i4) {
            super("Priority too low [priority=" + i3 + ", highest=" + i4 + C14170v8.i.f104248e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32163a(int i3) {
        synchronized (this.f39327a) {
            this.f39328b.add(Integer.valueOf(i3));
            this.f39329c = Math.max(this.f39329c, i3);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m32164b(int i3) {
        synchronized (this.f39327a) {
            while (this.f39329c != i3) {
                try {
                    this.f39327a.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m32165c(int i3) {
        synchronized (this.f39327a) {
            try {
                if (this.f39329c != i3) {
                    throw new PriorityTooLowException(i3, this.f39329c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m32166d(int i3) {
        synchronized (this.f39327a) {
            this.f39328b.remove(Integer.valueOf(i3));
            this.f39329c = this.f39328b.isEmpty() ? Integer.MIN_VALUE : ((Integer) Util.m32999i((Integer) this.f39328b.peek())).intValue();
            this.f39327a.notifyAll();
        }
    }
}
