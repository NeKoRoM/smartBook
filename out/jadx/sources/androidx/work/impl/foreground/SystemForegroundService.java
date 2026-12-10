package androidx.work.impl.foreground;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.p504lifecycle.LifecycleService;
import androidx.work.Logger;

/* JADX INFO: loaded from: classes9.dex */
@RestrictTo
public class SystemForegroundService extends LifecycleService implements SystemForegroundDispatcher.Callback {

    /* JADX INFO: renamed from: h */
    private static final String f49126h = Logger.m41906i("SystemFgService");

    /* JADX INFO: renamed from: i */
    private static SystemForegroundService f49127i = null;

    /* JADX INFO: renamed from: c */
    private Handler f49128c;

    /* JADX INFO: renamed from: d */
    private boolean f49129d;

    /* JADX INFO: renamed from: f */
    SystemForegroundDispatcher f49130f;

    /* JADX INFO: renamed from: g */
    NotificationManager f49131g;

    @RequiresApi
    static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m42281a(Service service, int i3, Notification notification, int i4) {
            service.startForeground(i3, notification, i4);
        }
    }

    @RequiresApi
    static class Api31Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m42282a(Service service, int i3, Notification notification, int i4) {
            try {
                service.startForeground(i3, notification, i4);
            } catch (ForegroundServiceStartNotAllowedException e3) {
                Logger.m41904e().mo41915l(SystemForegroundService.f49126h, "Unable to start foreground service", e3);
            } catch (SecurityException e4) {
                Logger.m41904e().mo41915l(SystemForegroundService.f49126h, "Unable to start foreground service", e4);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m42280f() {
        this.f49128c = new Handler(Looper.getMainLooper());
        this.f49131g = (NotificationManager) getApplicationContext().getSystemService("notification");
        SystemForegroundDispatcher systemForegroundDispatcher = new SystemForegroundDispatcher(getApplicationContext());
        this.f49130f = systemForegroundDispatcher;
        systemForegroundDispatcher.m42275o(this);
    }

    @Override // androidx.work.impl.foreground.SystemForegroundDispatcher.Callback
    /* JADX INFO: renamed from: a */
    public void mo42276a(final int i3, final Notification notification) {
        this.f49128c.post(new Runnable() { // from class: androidx.work.impl.foreground.SystemForegroundService.2
            @Override // java.lang.Runnable
            public void run() {
                SystemForegroundService.this.f49131g.notify(i3, notification);
            }
        });
    }

    @Override // androidx.work.impl.foreground.SystemForegroundDispatcher.Callback
    /* JADX INFO: renamed from: c */
    public void mo42277c(final int i3, final int i4, final Notification notification) {
        this.f49128c.post(new Runnable() { // from class: androidx.work.impl.foreground.SystemForegroundService.1
            @Override // java.lang.Runnable
            public void run() {
                int i5 = Build.VERSION.SDK_INT;
                if (i5 >= 31) {
                    Api31Impl.m42282a(SystemForegroundService.this, i3, notification, i4);
                } else if (i5 >= 29) {
                    Api29Impl.m42281a(SystemForegroundService.this, i3, notification, i4);
                } else {
                    SystemForegroundService.this.startForeground(i3, notification);
                }
            }
        });
    }

    @Override // androidx.work.impl.foreground.SystemForegroundDispatcher.Callback
    /* JADX INFO: renamed from: d */
    public void mo42278d(final int i3) {
        this.f49128c.post(new Runnable() { // from class: androidx.work.impl.foreground.SystemForegroundService.3
            @Override // java.lang.Runnable
            public void run() {
                SystemForegroundService.this.f49131g.cancel(i3);
            }
        });
    }

    @Override // androidx.p504lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        f49127i = this;
        m42280f();
    }

    @Override // androidx.p504lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f49130f.m42273m();
    }

    @Override // androidx.p504lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(Intent intent, int i3, int i4) {
        super.onStartCommand(intent, i3, i4);
        if (this.f49129d) {
            Logger.m41904e().mo41911f(f49126h, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.f49130f.m42273m();
            m42280f();
            this.f49129d = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f49130f.m42274n(intent);
        return 3;
    }

    @Override // androidx.work.impl.foreground.SystemForegroundDispatcher.Callback
    public void stop() {
        this.f49129d = true;
        Logger.m41904e().mo41907a(f49126h, "All commands completed.");
        if (Build.VERSION.SDK_INT >= 26) {
            stopForeground(true);
        }
        f49127i = null;
        stopSelf();
    }
}
