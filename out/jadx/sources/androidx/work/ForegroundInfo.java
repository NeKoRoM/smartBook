package androidx.work;

import android.app.Notification;

/* JADX INFO: loaded from: classes10.dex */
public final class ForegroundInfo {

    /* JADX INFO: renamed from: a */
    private final int f48714a;

    /* JADX INFO: renamed from: b */
    private final int f48715b;

    /* JADX INFO: renamed from: c */
    private final Notification f48716c;

    public ForegroundInfo(int i3, Notification notification) {
        this(i3, notification, 0);
    }

    public ForegroundInfo(int i3, Notification notification, int i4) {
        this.f48714a = i3;
        this.f48716c = notification;
        this.f48715b = i4;
    }

    /* JADX INFO: renamed from: a */
    public int m41888a() {
        return this.f48715b;
    }

    /* JADX INFO: renamed from: b */
    public Notification m41889b() {
        return this.f48716c;
    }

    /* JADX INFO: renamed from: c */
    public int m41890c() {
        return this.f48714a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ForegroundInfo.class != obj.getClass()) {
            return false;
        }
        ForegroundInfo foregroundInfo = (ForegroundInfo) obj;
        if (this.f48714a == foregroundInfo.f48714a && this.f48715b == foregroundInfo.f48715b) {
            return this.f48716c.equals(foregroundInfo.f48716c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f48714a * 31) + this.f48715b) * 31) + this.f48716c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f48714a + ", mForegroundServiceType=" + this.f48715b + ", mNotification=" + this.f48716c + '}';
    }
}
