package com.google.android.exoplayer2.util;

import com.json.C14170v8;
import java.io.IOException;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class PriorityTaskManager {

    /* JADX INFO: renamed from: a */
    private final Object f80576a;

    /* JADX INFO: renamed from: b */
    private final PriorityQueue f80577b;

    /* JADX INFO: renamed from: c */
    private int f80578c;

    public static class PriorityTooLowException extends IOException {
        public PriorityTooLowException(int i3, int i4) {
            super("Priority too low [priority=" + i3 + ", highest=" + i4 + C14170v8.i.f104248e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m73890a(int i3) {
        synchronized (this.f80576a) {
            this.f80577b.add(Integer.valueOf(i3));
            this.f80578c = Math.max(this.f80578c, i3);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m73891b(int i3) {
        synchronized (this.f80576a) {
            while (this.f80578c != i3) {
                try {
                    this.f80576a.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m73892c(int i3) {
        synchronized (this.f80576a) {
            try {
                if (this.f80578c != i3) {
                    throw new PriorityTooLowException(i3, this.f80578c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m73893d(int i3) {
        synchronized (this.f80576a) {
            this.f80577b.remove(Integer.valueOf(i3));
            this.f80578c = this.f80577b.isEmpty() ? Integer.MIN_VALUE : ((Integer) Util.m74036j((Integer) this.f80577b.peek())).intValue();
            this.f80576a.notifyAll();
        }
    }
}
