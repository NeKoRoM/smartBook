package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import androidx.annotation.RestrictTo;
import androidx.p504lifecycle.LifecycleService;
import androidx.work.Logger;
import androidx.work.impl.utils.WakeLocks;

/* JADX INFO: loaded from: classes9.dex */
@RestrictTo
public class SystemAlarmService extends LifecycleService implements SystemAlarmDispatcher.CommandsCompletedListener {

    /* JADX INFO: renamed from: f */
    private static final String f49018f = Logger.m41906i("SystemAlarmService");

    /* JADX INFO: renamed from: c */
    private SystemAlarmDispatcher f49019c;

    /* JADX INFO: renamed from: d */
    private boolean f49020d;

    /* JADX INFO: renamed from: e */
    private void m42177e() {
        SystemAlarmDispatcher systemAlarmDispatcher = new SystemAlarmDispatcher(this);
        this.f49019c = systemAlarmDispatcher;
        systemAlarmDispatcher.m42174m(this);
    }

    @Override // androidx.work.impl.background.systemalarm.SystemAlarmDispatcher.CommandsCompletedListener
    /* JADX INFO: renamed from: b */
    public void mo42175b() {
        this.f49020d = true;
        Logger.m41904e().mo41907a(f49018f, "All commands completed in dispatcher");
        WakeLocks.m42501a();
        stopSelf();
    }

    @Override // androidx.p504lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        m42177e();
        this.f49020d = false;
    }

    @Override // androidx.p504lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f49020d = true;
        this.f49019c.m42173k();
    }

    @Override // androidx.p504lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(Intent intent, int i3, int i4) {
        super.onStartCommand(intent, i3, i4);
        if (this.f49020d) {
            Logger.m41904e().mo41911f(f49018f, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            this.f49019c.m42173k();
            m42177e();
            this.f49020d = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f49019c.m42166a(intent, i4);
        return 3;
    }
}
