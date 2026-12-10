package androidx.work.impl.background.systemalarm;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.work.Logger;
import androidx.work.impl.Scheduler;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecKt;

/* JADX INFO: loaded from: classes7.dex */
@RestrictTo
public class SystemAlarmScheduler implements Scheduler {

    /* JADX INFO: renamed from: c */
    private static final String f49016c = Logger.m41906i("SystemAlarmScheduler");

    /* JADX INFO: renamed from: b */
    private final Context f49017b;

    public SystemAlarmScheduler(Context context) {
        this.f49017b = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: d */
    private void m42176d(WorkSpec workSpec) {
        Logger.m41904e().mo41907a(f49016c, "Scheduling work with workSpecId " + workSpec.id);
        this.f49017b.startService(CommandHandler.m42138f(this.f49017b, WorkSpecKt.m42408a(workSpec)));
    }

    @Override // androidx.work.impl.Scheduler
    /* JADX INFO: renamed from: a */
    public boolean mo42007a() {
        return true;
    }

    @Override // androidx.work.impl.Scheduler
    /* JADX INFO: renamed from: b */
    public void mo42008b(String str) {
        this.f49017b.startService(CommandHandler.m42140h(this.f49017b, str));
    }

    @Override // androidx.work.impl.Scheduler
    /* JADX INFO: renamed from: c */
    public void mo42009c(WorkSpec... workSpecArr) {
        for (WorkSpec workSpec : workSpecArr) {
            m42176d(workSpec);
        }
    }
}
