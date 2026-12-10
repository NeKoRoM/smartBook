package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.os.PowerManager;
import androidx.annotation.RestrictTo;
import androidx.work.Logger;
import androidx.work.impl.StartStopToken;
import androidx.work.impl.constraints.ConstraintsState;
import androidx.work.impl.constraints.OnConstraintsStateChangedListener;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.constraints.WorkConstraintsTrackerKt;
import androidx.work.impl.constraints.trackers.Trackers;
import androidx.work.impl.model.WorkGenerationalId;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.WakeLocks;
import androidx.work.impl.utils.WorkTimer;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes10.dex */
@RestrictTo
public class DelayMetCommandHandler implements OnConstraintsStateChangedListener, WorkTimer.TimeLimitExceededListener {

    /* JADX INFO: renamed from: q */
    private static final String f48983q = Logger.m41906i("DelayMetCommandHandler");

    /* JADX INFO: renamed from: b */
    private final Context f48984b;

    /* JADX INFO: renamed from: c */
    private final int f48985c;

    /* JADX INFO: renamed from: d */
    private final WorkGenerationalId f48986d;

    /* JADX INFO: renamed from: f */
    private final SystemAlarmDispatcher f48987f;

    /* JADX INFO: renamed from: g */
    private final WorkConstraintsTracker f48988g;

    /* JADX INFO: renamed from: h */
    private final Object f48989h;

    /* JADX INFO: renamed from: i */
    private int f48990i;

    /* JADX INFO: renamed from: j */
    private final Executor f48991j;

    /* JADX INFO: renamed from: k */
    private final Executor f48992k;

    /* JADX INFO: renamed from: l */
    private PowerManager.WakeLock f48993l;

    /* JADX INFO: renamed from: m */
    private boolean f48994m;

    /* JADX INFO: renamed from: n */
    private final StartStopToken f48995n;

    /* JADX INFO: renamed from: o */
    private final CoroutineDispatcher f48996o;

    /* JADX INFO: renamed from: p */
    private volatile Job f48997p;

    DelayMetCommandHandler(Context context, int i3, SystemAlarmDispatcher systemAlarmDispatcher, StartStopToken startStopToken) {
        this.f48984b = context;
        this.f48985c = i3;
        this.f48987f = systemAlarmDispatcher;
        this.f48986d = startStopToken.getId();
        this.f48995n = startStopToken;
        Trackers trackersM42079p = systemAlarmDispatcher.m42170g().m42079p();
        this.f48991j = systemAlarmDispatcher.m42169f().mo42543d();
        this.f48992k = systemAlarmDispatcher.m42169f().mo42542c();
        this.f48996o = systemAlarmDispatcher.m42169f().mo42540a();
        this.f48988g = new WorkConstraintsTracker(trackersM42079p);
        this.f48994m = false;
        this.f48990i = 0;
        this.f48989h = new Object();
    }

    /* JADX INFO: renamed from: d */
    private void m42157d() {
        synchronized (this.f48989h) {
            try {
                if (this.f48997p != null) {
                    this.f48997p.mo148631c(null);
                }
                this.f48987f.m42171h().m42508b(this.f48986d);
                PowerManager.WakeLock wakeLock = this.f48993l;
                if (wakeLock != null && wakeLock.isHeld()) {
                    Logger.m41904e().mo41907a(f48983q, "Releasing wakelock " + this.f48993l + "for WorkSpec " + this.f48986d);
                    this.f48993l.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m42158h() {
        if (this.f48990i != 0) {
            Logger.m41904e().mo41907a(f48983q, "Already started work for " + this.f48986d);
            return;
        }
        this.f48990i = 1;
        Logger.m41904e().mo41907a(f48983q, "onAllConstraintsMet for " + this.f48986d);
        if (this.f48987f.m42168e().m42002r(this.f48995n)) {
            this.f48987f.m42171h().m42507a(this.f48986d, TTAdConstant.AD_MAX_EVENT_TIME, this);
        } else {
            m42157d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m42159i() {
        String strM42326b = this.f48986d.getWorkSpecId();
        if (this.f48990i >= 2) {
            Logger.m41904e().mo41907a(f48983q, "Already stopped work for " + strM42326b);
            return;
        }
        this.f48990i = 2;
        Logger loggerM41904e = Logger.m41904e();
        String str = f48983q;
        loggerM41904e.mo41907a(str, "Stopping work for WorkSpec " + strM42326b);
        this.f48992k.execute(new SystemAlarmDispatcher.AddRunnable(this.f48987f, CommandHandler.m42139g(this.f48984b, this.f48986d), this.f48985c));
        if (!this.f48987f.m42168e().m42000k(this.f48986d.getWorkSpecId())) {
            Logger.m41904e().mo41907a(str, "Processor does not have WorkSpec " + strM42326b + ". No need to reschedule");
            return;
        }
        Logger.m41904e().mo41907a(str, "WorkSpec " + strM42326b + " needs to be rescheduled");
        this.f48992k.execute(new SystemAlarmDispatcher.AddRunnable(this.f48987f, CommandHandler.m42138f(this.f48984b, this.f48986d), this.f48985c));
    }

    @Override // androidx.work.impl.utils.WorkTimer.TimeLimitExceededListener
    /* JADX INFO: renamed from: a */
    public void mo42160a(WorkGenerationalId workGenerationalId) {
        Logger.m41904e().mo41907a(f48983q, "Exceeded time limits on execution for " + workGenerationalId);
        this.f48991j.execute(new RunnableC3619a(this));
    }

    @Override // androidx.work.impl.constraints.OnConstraintsStateChangedListener
    /* JADX INFO: renamed from: e */
    public void mo42124e(WorkSpec workSpec, ConstraintsState constraintsState) {
        if (constraintsState instanceof ConstraintsState.ConstraintsMet) {
            this.f48991j.execute(new RunnableC3620b(this));
        } else {
            this.f48991j.execute(new RunnableC3619a(this));
        }
    }

    /* JADX INFO: renamed from: f */
    void m42161f() {
        String strM42326b = this.f48986d.getWorkSpecId();
        this.f48993l = WakeLocks.m42502b(this.f48984b, strM42326b + " (" + this.f48985c + ")");
        Logger loggerM41904e = Logger.m41904e();
        String str = f48983q;
        loggerM41904e.mo41907a(str, "Acquiring wakelock " + this.f48993l + "for WorkSpec " + strM42326b);
        this.f48993l.acquire();
        WorkSpec workSpecMo42391y = this.f48987f.m42170g().m42080q().mo42043L().mo42391y(strM42326b);
        if (workSpecMo42391y == null) {
            this.f48991j.execute(new RunnableC3619a(this));
            return;
        }
        boolean zM42350k = workSpecMo42391y.m42350k();
        this.f48994m = zM42350k;
        if (zM42350k) {
            this.f48997p = WorkConstraintsTrackerKt.m42217b(this.f48988g, workSpecMo42391y, this.f48996o, this);
            return;
        }
        Logger.m41904e().mo41907a(str, "No constraints for " + strM42326b);
        this.f48991j.execute(new RunnableC3620b(this));
    }

    /* JADX INFO: renamed from: g */
    void m42162g(boolean z2) {
        Logger.m41904e().mo41907a(f48983q, "onExecuted " + this.f48986d + ", " + z2);
        m42157d();
        if (z2) {
            this.f48992k.execute(new SystemAlarmDispatcher.AddRunnable(this.f48987f, CommandHandler.m42138f(this.f48984b, this.f48986d), this.f48985c));
        }
        if (this.f48994m) {
            this.f48992k.execute(new SystemAlarmDispatcher.AddRunnable(this.f48987f, CommandHandler.m42134a(this.f48984b), this.f48985c));
        }
    }
}
