package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.RestrictTo;
import androidx.work.Clock;
import androidx.work.Logger;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.StartStopToken;
import androidx.work.impl.StartStopTokens;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.WorkGenerationalId;
import androidx.work.impl.model.WorkSpec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
@RestrictTo
public class CommandHandler implements ExecutionListener {

    /* JADX INFO: renamed from: h */
    private static final String f48965h = Logger.m41906i("CommandHandler");

    /* JADX INFO: renamed from: b */
    private final Context f48966b;

    /* JADX INFO: renamed from: c */
    private final Map f48967c = new HashMap();

    /* JADX INFO: renamed from: d */
    private final Object f48968d = new Object();

    /* JADX INFO: renamed from: f */
    private final Clock f48969f;

    /* JADX INFO: renamed from: g */
    private final StartStopTokens f48970g;

    CommandHandler(Context context, Clock clock, StartStopTokens startStopTokens) {
        this.f48966b = context;
        this.f48969f = clock;
        this.f48970g = startStopTokens;
    }

    /* JADX INFO: renamed from: a */
    static Intent m42134a(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_CONSTRAINTS_CHANGED");
        return intent;
    }

    /* JADX INFO: renamed from: b */
    static Intent m42135b(Context context, WorkGenerationalId workGenerationalId) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        return m42149s(intent, workGenerationalId);
    }

    /* JADX INFO: renamed from: c */
    static Intent m42136c(Context context, WorkGenerationalId workGenerationalId, boolean z2) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z2);
        return m42149s(intent, workGenerationalId);
    }

    /* JADX INFO: renamed from: e */
    static Intent m42137e(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_RESCHEDULE");
        return intent;
    }

    /* JADX INFO: renamed from: f */
    static Intent m42138f(Context context, WorkGenerationalId workGenerationalId) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        return m42149s(intent, workGenerationalId);
    }

    /* JADX INFO: renamed from: g */
    static Intent m42139g(Context context, WorkGenerationalId workGenerationalId) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        return m42149s(intent, workGenerationalId);
    }

    /* JADX INFO: renamed from: h */
    static Intent m42140h(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    /* JADX INFO: renamed from: i */
    private void m42141i(Intent intent, int i3, SystemAlarmDispatcher systemAlarmDispatcher) {
        Logger.m41904e().mo41907a(f48965h, "Handling constraints changed " + intent);
        new ConstraintsCommandHandler(this.f48966b, this.f48969f, i3, systemAlarmDispatcher).m42154a();
    }

    /* JADX INFO: renamed from: j */
    private void m42142j(Intent intent, int i3, SystemAlarmDispatcher systemAlarmDispatcher) {
        synchronized (this.f48968d) {
            try {
                WorkGenerationalId workGenerationalIdM42148r = m42148r(intent);
                Logger loggerM41904e = Logger.m41904e();
                String str = f48965h;
                loggerM41904e.mo41907a(str, "Handing delay met for " + workGenerationalIdM42148r);
                if (this.f48967c.containsKey(workGenerationalIdM42148r)) {
                    Logger.m41904e().mo41907a(str, "WorkSpec " + workGenerationalIdM42148r + " is is already being handled for ACTION_DELAY_MET");
                } else {
                    DelayMetCommandHandler delayMetCommandHandler = new DelayMetCommandHandler(this.f48966b, i3, systemAlarmDispatcher, this.f48970g.m42023d(workGenerationalIdM42148r));
                    this.f48967c.put(workGenerationalIdM42148r, delayMetCommandHandler);
                    delayMetCommandHandler.m42161f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private void m42143k(Intent intent, int i3) {
        WorkGenerationalId workGenerationalIdM42148r = m42148r(intent);
        boolean z2 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
        Logger.m41904e().mo41907a(f48965h, "Handling onExecutionCompleted " + intent + ", " + i3);
        mo41982d(workGenerationalIdM42148r, z2);
    }

    /* JADX INFO: renamed from: l */
    private void m42144l(Intent intent, int i3, SystemAlarmDispatcher systemAlarmDispatcher) {
        Logger.m41904e().mo41907a(f48965h, "Handling reschedule " + intent + ", " + i3);
        systemAlarmDispatcher.m42170g().m42083t();
    }

    /* JADX INFO: renamed from: m */
    private void m42145m(Intent intent, int i3, SystemAlarmDispatcher systemAlarmDispatcher) {
        WorkGenerationalId workGenerationalIdM42148r = m42148r(intent);
        Logger loggerM41904e = Logger.m41904e();
        String str = f48965h;
        loggerM41904e.mo41907a(str, "Handling schedule work for " + workGenerationalIdM42148r);
        WorkDatabase workDatabaseM42080q = systemAlarmDispatcher.m42170g().m42080q();
        workDatabaseM42080q.m40520e();
        try {
            WorkSpec workSpecMo42391y = workDatabaseM42080q.mo42043L().mo42391y(workGenerationalIdM42148r.getWorkSpecId());
            if (workSpecMo42391y == null) {
                Logger.m41904e().mo41914k(str, "Skipping scheduling " + workGenerationalIdM42148r + " because it's no longer in the DB");
                return;
            }
            if (workSpecMo42391y.state.m41937b()) {
                Logger.m41904e().mo41914k(str, "Skipping scheduling " + workGenerationalIdM42148r + "because it is finished.");
                return;
            }
            long jM42343c = workSpecMo42391y.m42343c();
            if (workSpecMo42391y.m42350k()) {
                Logger.m41904e().mo41907a(str, "Opportunistically setting an alarm for " + workGenerationalIdM42148r + "at " + jM42343c);
                Alarms.m42131c(this.f48966b, workDatabaseM42080q, workGenerationalIdM42148r, jM42343c);
                systemAlarmDispatcher.m42169f().mo42542c().execute(new SystemAlarmDispatcher.AddRunnable(systemAlarmDispatcher, m42134a(this.f48966b), i3));
            } else {
                Logger.m41904e().mo41907a(str, "Setting up Alarms for " + workGenerationalIdM42148r + "at " + jM42343c);
                Alarms.m42131c(this.f48966b, workDatabaseM42080q, workGenerationalIdM42148r, jM42343c);
            }
            workDatabaseM42080q.m40517D();
        } finally {
            workDatabaseM42080q.m40524i();
        }
    }

    /* JADX INFO: renamed from: n */
    private void m42146n(Intent intent, SystemAlarmDispatcher systemAlarmDispatcher) {
        List<StartStopToken> listM42022c;
        Bundle extras = intent.getExtras();
        String string = extras.getString("KEY_WORKSPEC_ID");
        if (extras.containsKey("KEY_WORKSPEC_GENERATION")) {
            int i3 = extras.getInt("KEY_WORKSPEC_GENERATION");
            listM42022c = new ArrayList(1);
            StartStopToken startStopTokenM42021b = this.f48970g.m42021b(new WorkGenerationalId(string, i3));
            if (startStopTokenM42021b != null) {
                listM42022c.add(startStopTokenM42021b);
            }
        } else {
            listM42022c = this.f48970g.m42022c(string);
        }
        for (StartStopToken startStopToken : listM42022c) {
            Logger.m41904e().mo41907a(f48965h, "Handing stopWork work for " + string);
            systemAlarmDispatcher.m42172i().mo42070e(startStopToken);
            Alarms.m42129a(this.f48966b, systemAlarmDispatcher.m42170g().m42080q(), startStopToken.getId());
            systemAlarmDispatcher.mo41982d(startStopToken.getId(), false);
        }
    }

    /* JADX INFO: renamed from: o */
    private static boolean m42147o(Bundle bundle, String... strArr) {
        if (bundle == null || bundle.isEmpty()) {
            return false;
        }
        for (String str : strArr) {
            if (bundle.get(str) == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: r */
    static WorkGenerationalId m42148r(Intent intent) {
        return new WorkGenerationalId(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    /* JADX INFO: renamed from: s */
    private static Intent m42149s(Intent intent, WorkGenerationalId workGenerationalId) {
        intent.putExtra("KEY_WORKSPEC_ID", workGenerationalId.getWorkSpecId());
        intent.putExtra("KEY_WORKSPEC_GENERATION", workGenerationalId.getGeneration());
        return intent;
    }

    @Override // androidx.work.impl.ExecutionListener
    /* JADX INFO: renamed from: d */
    public void mo41982d(WorkGenerationalId workGenerationalId, boolean z2) {
        synchronized (this.f48968d) {
            try {
                DelayMetCommandHandler delayMetCommandHandler = (DelayMetCommandHandler) this.f48967c.remove(workGenerationalId);
                this.f48970g.m42021b(workGenerationalId);
                if (delayMetCommandHandler != null) {
                    delayMetCommandHandler.m42162g(z2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    boolean m42150p() {
        boolean z2;
        synchronized (this.f48968d) {
            z2 = !this.f48967c.isEmpty();
        }
        return z2;
    }

    /* JADX INFO: renamed from: q */
    void m42151q(Intent intent, int i3, SystemAlarmDispatcher systemAlarmDispatcher) {
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            m42141i(intent, i3, systemAlarmDispatcher);
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            m42144l(intent, i3, systemAlarmDispatcher);
            return;
        }
        if (!m42147o(intent.getExtras(), "KEY_WORKSPEC_ID")) {
            Logger.m41904e().mo41909c(f48965h, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            m42145m(intent, i3, systemAlarmDispatcher);
            return;
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            m42142j(intent, i3, systemAlarmDispatcher);
            return;
        }
        if ("ACTION_STOP_WORK".equals(action)) {
            m42146n(intent, systemAlarmDispatcher);
            return;
        }
        if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
            m42143k(intent, i3);
            return;
        }
        Logger.m41904e().mo41914k(f48965h, "Ignoring intent " + intent);
    }
}
