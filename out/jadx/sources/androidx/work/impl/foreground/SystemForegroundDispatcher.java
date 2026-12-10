package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import androidx.work.ForegroundInfo;
import androidx.work.Logger;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.constraints.ConstraintsState;
import androidx.work.impl.constraints.OnConstraintsStateChangedListener;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.constraints.WorkConstraintsTrackerKt;
import androidx.work.impl.model.WorkGenerationalId;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecKt;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes8.dex */
@RestrictTo
public class SystemForegroundDispatcher implements OnConstraintsStateChangedListener, ExecutionListener {

    /* JADX INFO: renamed from: m */
    static final String f49113m = Logger.m41906i("SystemFgDispatcher");

    /* JADX INFO: renamed from: b */
    private Context f49114b;

    /* JADX INFO: renamed from: c */
    private WorkManagerImpl f49115c;

    /* JADX INFO: renamed from: d */
    private final TaskExecutor f49116d;

    /* JADX INFO: renamed from: f */
    final Object f49117f = new Object();

    /* JADX INFO: renamed from: g */
    WorkGenerationalId f49118g;

    /* JADX INFO: renamed from: h */
    final Map f49119h;

    /* JADX INFO: renamed from: i */
    final Map f49120i;

    /* JADX INFO: renamed from: j */
    final Map f49121j;

    /* JADX INFO: renamed from: k */
    final WorkConstraintsTracker f49122k;

    /* JADX INFO: renamed from: l */
    private Callback f49123l;

    interface Callback {
        /* JADX INFO: renamed from: a */
        void mo42276a(int i3, Notification notification);

        /* JADX INFO: renamed from: c */
        void mo42277c(int i3, int i4, Notification notification);

        /* JADX INFO: renamed from: d */
        void mo42278d(int i3);

        void stop();
    }

    SystemForegroundDispatcher(Context context) {
        this.f49114b = context;
        WorkManagerImpl workManagerImplM42073l = WorkManagerImpl.m42073l(context);
        this.f49115c = workManagerImplM42073l;
        this.f49116d = workManagerImplM42073l.m42081r();
        this.f49118g = null;
        this.f49119h = new LinkedHashMap();
        this.f49121j = new HashMap();
        this.f49120i = new HashMap();
        this.f49122k = new WorkConstraintsTracker(this.f49115c.m42079p());
        this.f49115c.m42077n().m41997e(this);
    }

    /* JADX INFO: renamed from: c */
    public static Intent m42265c(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_CANCEL_WORK");
        intent.setData(Uri.parse("workspec://" + str));
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    /* JADX INFO: renamed from: f */
    public static Intent m42266f(Context context, WorkGenerationalId workGenerationalId, ForegroundInfo foregroundInfo) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", foregroundInfo.m41890c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", foregroundInfo.m41888a());
        intent.putExtra("KEY_NOTIFICATION", foregroundInfo.m41889b());
        intent.putExtra("KEY_WORKSPEC_ID", workGenerationalId.getWorkSpecId());
        intent.putExtra("KEY_GENERATION", workGenerationalId.getGeneration());
        return intent;
    }

    /* JADX INFO: renamed from: g */
    public static Intent m42267g(Context context, WorkGenerationalId workGenerationalId, ForegroundInfo foregroundInfo) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", workGenerationalId.getWorkSpecId());
        intent.putExtra("KEY_GENERATION", workGenerationalId.getGeneration());
        intent.putExtra("KEY_NOTIFICATION_ID", foregroundInfo.m41890c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", foregroundInfo.m41888a());
        intent.putExtra("KEY_NOTIFICATION", foregroundInfo.m41889b());
        return intent;
    }

    /* JADX INFO: renamed from: h */
    public static Intent m42268h(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    /* JADX INFO: renamed from: i */
    private void m42269i(Intent intent) {
        Logger.m41904e().mo41911f(f49113m, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f49115c.mo41941b(UUID.fromString(stringExtra));
    }

    /* JADX INFO: renamed from: j */
    private void m42270j(Intent intent) {
        int iM41888a = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        WorkGenerationalId workGenerationalId = new WorkGenerationalId(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        Logger.m41904e().mo41907a(f49113m, "Notifying with (id:" + intExtra + ", workSpecId: " + stringExtra + ", notificationType :" + intExtra2 + ")");
        if (notification == null || this.f49123l == null) {
            return;
        }
        this.f49119h.put(workGenerationalId, new ForegroundInfo(intExtra, notification, intExtra2));
        if (this.f49118g == null) {
            this.f49118g = workGenerationalId;
            this.f49123l.mo42277c(intExtra, intExtra2, notification);
            return;
        }
        this.f49123l.mo42276a(intExtra, notification);
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator it = this.f49119h.entrySet().iterator();
        while (it.hasNext()) {
            iM41888a |= ((ForegroundInfo) ((Map.Entry) it.next()).getValue()).m41888a();
        }
        ForegroundInfo foregroundInfo = (ForegroundInfo) this.f49119h.get(this.f49118g);
        if (foregroundInfo != null) {
            this.f49123l.mo42277c(foregroundInfo.m41890c(), iM41888a, foregroundInfo.m41889b());
        }
    }

    /* JADX INFO: renamed from: k */
    private void m42271k(Intent intent) {
        Logger.m41904e().mo41911f(f49113m, "Started foreground service " + intent);
        final String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        this.f49116d.mo42541b(new Runnable() { // from class: androidx.work.impl.foreground.SystemForegroundDispatcher.1
            @Override // java.lang.Runnable
            public void run() {
                WorkSpec workSpecM41998g = SystemForegroundDispatcher.this.f49115c.m42077n().m41998g(stringExtra);
                if (workSpecM41998g == null || !workSpecM41998g.m42350k()) {
                    return;
                }
                synchronized (SystemForegroundDispatcher.this.f49117f) {
                    SystemForegroundDispatcher.this.f49120i.put(WorkSpecKt.m42408a(workSpecM41998g), workSpecM41998g);
                    SystemForegroundDispatcher systemForegroundDispatcher = SystemForegroundDispatcher.this;
                    SystemForegroundDispatcher.this.f49121j.put(WorkSpecKt.m42408a(workSpecM41998g), WorkConstraintsTrackerKt.m42217b(systemForegroundDispatcher.f49122k, workSpecM41998g, systemForegroundDispatcher.f49116d.mo42540a(), SystemForegroundDispatcher.this));
                }
            }
        });
    }

    @Override // androidx.work.impl.ExecutionListener
    /* JADX INFO: renamed from: d */
    public void mo41982d(WorkGenerationalId workGenerationalId, boolean z2) {
        Map.Entry entry;
        synchronized (this.f49117f) {
            try {
                Job job = ((WorkSpec) this.f49120i.remove(workGenerationalId)) != null ? (Job) this.f49121j.remove(workGenerationalId) : null;
                if (job != null) {
                    job.mo148631c(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ForegroundInfo foregroundInfo = (ForegroundInfo) this.f49119h.remove(workGenerationalId);
        if (workGenerationalId.equals(this.f49118g)) {
            if (this.f49119h.size() > 0) {
                Iterator it = this.f49119h.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.f49118g = (WorkGenerationalId) entry.getKey();
                if (this.f49123l != null) {
                    ForegroundInfo foregroundInfo2 = (ForegroundInfo) entry.getValue();
                    this.f49123l.mo42277c(foregroundInfo2.m41890c(), foregroundInfo2.m41888a(), foregroundInfo2.m41889b());
                    this.f49123l.mo42278d(foregroundInfo2.m41890c());
                }
            } else {
                this.f49118g = null;
            }
        }
        Callback callback = this.f49123l;
        if (foregroundInfo == null || callback == null) {
            return;
        }
        Logger.m41904e().mo41907a(f49113m, "Removing Notification (id: " + foregroundInfo.m41890c() + ", workSpecId: " + workGenerationalId + ", notificationType: " + foregroundInfo.m41888a());
        callback.mo42278d(foregroundInfo.m41890c());
    }

    @Override // androidx.work.impl.constraints.OnConstraintsStateChangedListener
    /* JADX INFO: renamed from: e */
    public void mo42124e(WorkSpec workSpec, ConstraintsState constraintsState) {
        if (constraintsState instanceof ConstraintsState.ConstraintsNotMet) {
            String str = workSpec.id;
            Logger.m41904e().mo41907a(f49113m, "Constraints unmet for WorkSpec " + str);
            this.f49115c.m42085v(WorkSpecKt.m42408a(workSpec));
        }
    }

    /* JADX INFO: renamed from: l */
    void m42272l(Intent intent) {
        Logger.m41904e().mo41911f(f49113m, "Stopping foreground service");
        Callback callback = this.f49123l;
        if (callback != null) {
            callback.stop();
        }
    }

    /* JADX INFO: renamed from: m */
    void m42273m() {
        this.f49123l = null;
        synchronized (this.f49117f) {
            try {
                Iterator it = this.f49121j.values().iterator();
                while (it.hasNext()) {
                    ((Job) it.next()).mo148631c(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f49115c.m42077n().m42001p(this);
    }

    /* JADX INFO: renamed from: n */
    void m42274n(Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            m42271k(intent);
            m42270j(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            m42270j(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            m42269i(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            m42272l(intent);
        }
    }

    /* JADX INFO: renamed from: o */
    void m42275o(Callback callback) {
        if (this.f49123l != null) {
            Logger.m41904e().mo41909c(f49113m, "A callback already exists.");
        } else {
            this.f49123l = callback;
        }
    }
}
