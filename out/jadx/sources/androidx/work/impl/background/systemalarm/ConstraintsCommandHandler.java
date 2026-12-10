package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.RestrictTo;
import androidx.work.Clock;
import androidx.work.Logger;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecKt;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
@RestrictTo
class ConstraintsCommandHandler {

    /* JADX INFO: renamed from: f */
    private static final String f48977f = Logger.m41906i("ConstraintsCmdHandler");

    /* JADX INFO: renamed from: a */
    private final Context f48978a;

    /* JADX INFO: renamed from: b */
    private final Clock f48979b;

    /* JADX INFO: renamed from: c */
    private final int f48980c;

    /* JADX INFO: renamed from: d */
    private final SystemAlarmDispatcher f48981d;

    /* JADX INFO: renamed from: e */
    private final WorkConstraintsTracker f48982e;

    ConstraintsCommandHandler(Context context, Clock clock, int i3, SystemAlarmDispatcher systemAlarmDispatcher) {
        this.f48978a = context;
        this.f48979b = clock;
        this.f48980c = i3;
        this.f48981d = systemAlarmDispatcher;
        this.f48982e = new WorkConstraintsTracker(systemAlarmDispatcher.m42170g().m42079p());
    }

    /* JADX INFO: renamed from: a */
    void m42154a() {
        List<WorkSpec> listMo42389w = this.f48981d.m42170g().m42080q().mo42043L().mo42389w();
        ConstraintProxy.m42152a(this.f48978a, listMo42389w);
        ArrayList<WorkSpec> arrayList = new ArrayList(listMo42389w.size());
        long jCurrentTimeMillis = this.f48979b.currentTimeMillis();
        for (WorkSpec workSpec : listMo42389w) {
            if (jCurrentTimeMillis >= workSpec.m42343c() && (!workSpec.m42350k() || this.f48982e.m42211a(workSpec))) {
                arrayList.add(workSpec);
            }
        }
        for (WorkSpec workSpec2 : arrayList) {
            String str = workSpec2.id;
            Intent intentM42135b = CommandHandler.m42135b(this.f48978a, WorkSpecKt.m42408a(workSpec2));
            Logger.m41904e().mo41907a(f48977f, "Creating a delay_met command for workSpec with id (" + str + ")");
            this.f48981d.m42169f().mo42542c().execute(new SystemAlarmDispatcher.AddRunnable(this.f48981d, intentM42135b, this.f48980c));
        }
    }
}
