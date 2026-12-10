package androidx.core.app;

import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.support.v4.app.INotificationSideChannel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class NotificationCompatSideChannelService extends Service {

    /* JADX INFO: loaded from: classes9.dex */
    private class NotificationSideChannelStub extends INotificationSideChannel.Stub {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ NotificationCompatSideChannelService f35314b;

        @Override // android.support.v4.app.INotificationSideChannel
        public void cancel(String str, int i3, String str2) {
            this.f35314b.m26769c(Binder.getCallingUid(), str);
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                this.f35314b.m26767a(str, i3, str2);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // android.support.v4.app.INotificationSideChannel
        public void cancelAll(String str) {
            this.f35314b.m26769c(Binder.getCallingUid(), str);
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                this.f35314b.m26768b(str);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // android.support.v4.app.INotificationSideChannel
        public void notify(String str, int i3, String str2, Notification notification) {
            this.f35314b.m26769c(Binder.getCallingUid(), str);
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                this.f35314b.m26770d(str, i3, str2, notification);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void m26767a(String str, int i3, String str2);

    /* JADX INFO: renamed from: b */
    public abstract void m26768b(String str);

    /* JADX INFO: renamed from: c */
    void m26769c(int i3, String str) {
        for (String str2 : getPackageManager().getPackagesForUid(i3)) {
            if (str2.equals(str)) {
                return;
            }
        }
        throw new SecurityException("NotificationSideChannelService: Uid " + i3 + " is not authorized for package " + str);
    }

    /* JADX INFO: renamed from: d */
    public abstract void m26770d(String str, int i3, String str2, Notification notification);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        intent.getAction().equals("android.support.BIND_NOTIFICATION_SIDE_CHANNEL");
        return null;
    }
}
