package androidx.core.app;

import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import androidx.annotation.RequiresApi;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public abstract class JobIntentService extends Service {

    /* JADX INFO: renamed from: j */
    static final Object f35137j = new Object();

    /* JADX INFO: renamed from: k */
    static final HashMap f35138k = new HashMap();

    /* JADX INFO: renamed from: b */
    CompatJobEngine f35139b;

    /* JADX INFO: renamed from: c */
    WorkEnqueuer f35140c;

    /* JADX INFO: renamed from: d */
    CommandProcessor f35141d;

    /* JADX INFO: renamed from: f */
    boolean f35142f;

    /* JADX INFO: renamed from: g */
    boolean f35143g;

    /* JADX INFO: renamed from: h */
    boolean f35144h;

    /* JADX INFO: renamed from: i */
    final ArrayList f35145i;

    final class CommandProcessor extends AsyncTask<Void, Void, Void> {
        CommandProcessor() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            while (true) {
                GenericWorkItem genericWorkItemM26433a = JobIntentService.this.m26433a();
                if (genericWorkItemM26433a == null) {
                    return null;
                }
                JobIntentService.this.m26436e(genericWorkItemM26433a.getIntent());
                genericWorkItemM26433a.mo26447b();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onCancelled(Void r2) {
            JobIntentService.this.m26438g();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r2) {
            JobIntentService.this.m26438g();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    interface CompatJobEngine {
        /* JADX INFO: renamed from: a */
        IBinder mo26442a();

        /* JADX INFO: renamed from: b */
        GenericWorkItem mo26443b();
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class CompatWorkEnqueuer extends WorkEnqueuer {

        /* JADX INFO: renamed from: d */
        private final Context f35147d;

        /* JADX INFO: renamed from: e */
        private final PowerManager.WakeLock f35148e;

        /* JADX INFO: renamed from: f */
        private final PowerManager.WakeLock f35149f;

        /* JADX INFO: renamed from: g */
        boolean f35150g;

        /* JADX INFO: renamed from: h */
        boolean f35151h;

        CompatWorkEnqueuer(Context context, ComponentName componentName) {
            super(componentName);
            this.f35147d = context.getApplicationContext();
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
            this.f35148e = wakeLockNewWakeLock;
            wakeLockNewWakeLock.setReferenceCounted(false);
            PowerManager.WakeLock wakeLockNewWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
            this.f35149f = wakeLockNewWakeLock2;
            wakeLockNewWakeLock2.setReferenceCounted(false);
        }

        @Override // androidx.core.app.JobIntentService.WorkEnqueuer
        /* JADX INFO: renamed from: b */
        public void mo26444b() {
            synchronized (this) {
                try {
                    if (this.f35151h) {
                        if (this.f35150g) {
                            this.f35148e.acquire(ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
                        }
                        this.f35151h = false;
                        this.f35149f.release();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.WorkEnqueuer
        /* JADX INFO: renamed from: c */
        public void mo26445c() {
            synchronized (this) {
                try {
                    if (!this.f35151h) {
                        this.f35151h = true;
                        this.f35149f.acquire(TTAdConstant.AD_MAX_EVENT_TIME);
                        this.f35148e.release();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.WorkEnqueuer
        /* JADX INFO: renamed from: d */
        public void mo26446d() {
            synchronized (this) {
                this.f35150g = false;
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    final class CompatWorkItem implements GenericWorkItem {

        /* JADX INFO: renamed from: a */
        final Intent f35152a;

        /* JADX INFO: renamed from: b */
        final int f35153b;

        CompatWorkItem(Intent intent, int i3) {
            this.f35152a = intent;
            this.f35153b = i3;
        }

        @Override // androidx.core.app.JobIntentService.GenericWorkItem
        /* JADX INFO: renamed from: b */
        public void mo26447b() {
            JobIntentService.this.stopSelf(this.f35153b);
        }

        @Override // androidx.core.app.JobIntentService.GenericWorkItem
        public Intent getIntent() {
            return this.f35152a;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    interface GenericWorkItem {
        /* JADX INFO: renamed from: b */
        void mo26447b();

        Intent getIntent();
    }

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    static final class JobServiceEngineImpl extends JobServiceEngine implements CompatJobEngine {

        /* JADX INFO: renamed from: a */
        final JobIntentService f35155a;

        /* JADX INFO: renamed from: b */
        final Object f35156b;

        /* JADX INFO: renamed from: c */
        JobParameters f35157c;

        /* JADX INFO: loaded from: classes10.dex */
        final class WrapperWorkItem implements GenericWorkItem {

            /* JADX INFO: renamed from: a */
            final JobWorkItem f35158a;

            WrapperWorkItem(JobWorkItem jobWorkItem) {
                this.f35158a = jobWorkItem;
            }

            @Override // androidx.core.app.JobIntentService.GenericWorkItem
            /* JADX INFO: renamed from: b */
            public void mo26447b() {
                synchronized (JobServiceEngineImpl.this.f35156b) {
                    try {
                        JobParameters jobParameters = JobServiceEngineImpl.this.f35157c;
                        if (jobParameters != null) {
                            jobParameters.completeWork(this.f35158a);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // androidx.core.app.JobIntentService.GenericWorkItem
            public Intent getIntent() {
                return this.f35158a.getIntent();
            }
        }

        JobServiceEngineImpl(JobIntentService jobIntentService) {
            super(jobIntentService);
            this.f35156b = new Object();
            this.f35155a = jobIntentService;
        }

        @Override // androidx.core.app.JobIntentService.CompatJobEngine
        /* JADX INFO: renamed from: a */
        public IBinder mo26442a() {
            return getBinder();
        }

        @Override // androidx.core.app.JobIntentService.CompatJobEngine
        /* JADX INFO: renamed from: b */
        public GenericWorkItem mo26443b() {
            synchronized (this.f35156b) {
                try {
                    JobParameters jobParameters = this.f35157c;
                    if (jobParameters == null) {
                        return null;
                    }
                    JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
                    if (jobWorkItemDequeueWork == null) {
                        return null;
                    }
                    jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(this.f35155a.getClassLoader());
                    return new WrapperWorkItem(jobWorkItemDequeueWork);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStartJob(JobParameters jobParameters) {
            this.f35157c = jobParameters;
            this.f35155a.m26435c(false);
            return true;
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStopJob(JobParameters jobParameters) {
            boolean zM26434b = this.f35155a.m26434b();
            synchronized (this.f35156b) {
                this.f35157c = null;
            }
            return zM26434b;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    static final class JobWorkEnqueuer extends WorkEnqueuer {

        /* JADX INFO: renamed from: d */
        private final JobInfo f35160d;

        /* JADX INFO: renamed from: e */
        private final JobScheduler f35161e;

        JobWorkEnqueuer(Context context, ComponentName componentName, int i3) {
            super(componentName);
            m26448a(i3);
            this.f35160d = new JobInfo.Builder(i3, this.f35162a).setOverrideDeadline(0L).build();
            this.f35161e = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static abstract class WorkEnqueuer {

        /* JADX INFO: renamed from: a */
        final ComponentName f35162a;

        /* JADX INFO: renamed from: b */
        boolean f35163b;

        /* JADX INFO: renamed from: c */
        int f35164c;

        WorkEnqueuer(ComponentName componentName) {
            this.f35162a = componentName;
        }

        /* JADX INFO: renamed from: a */
        void m26448a(int i3) {
            if (!this.f35163b) {
                this.f35163b = true;
                this.f35164c = i3;
            } else {
                if (this.f35164c == i3) {
                    return;
                }
                throw new IllegalArgumentException("Given job ID " + i3 + " is different than previous " + this.f35164c);
            }
        }

        /* JADX INFO: renamed from: b */
        public void mo26444b() {
        }

        /* JADX INFO: renamed from: c */
        public void mo26445c() {
        }

        /* JADX INFO: renamed from: d */
        public void mo26446d() {
        }
    }

    /* JADX INFO: renamed from: d */
    static WorkEnqueuer m26432d(Context context, ComponentName componentName, boolean z2, int i3) {
        WorkEnqueuer compatWorkEnqueuer;
        HashMap map = f35138k;
        WorkEnqueuer workEnqueuer = (WorkEnqueuer) map.get(componentName);
        if (workEnqueuer == null) {
            if (Build.VERSION.SDK_INT < 26) {
                compatWorkEnqueuer = new CompatWorkEnqueuer(context, componentName);
            } else {
                if (!z2) {
                    throw new IllegalArgumentException("Can't be here without a job id");
                }
                compatWorkEnqueuer = new JobWorkEnqueuer(context, componentName, i3);
            }
            workEnqueuer = compatWorkEnqueuer;
            map.put(componentName, workEnqueuer);
        }
        return workEnqueuer;
    }

    /* JADX INFO: renamed from: a */
    GenericWorkItem m26433a() {
        CompatJobEngine compatJobEngine = this.f35139b;
        if (compatJobEngine != null) {
            return compatJobEngine.mo26443b();
        }
        synchronized (this.f35145i) {
            try {
                if (this.f35145i.size() <= 0) {
                    return null;
                }
                return (GenericWorkItem) this.f35145i.remove(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    boolean m26434b() {
        CommandProcessor commandProcessor = this.f35141d;
        if (commandProcessor != null) {
            commandProcessor.cancel(this.f35142f);
        }
        this.f35143g = true;
        return m26437f();
    }

    /* JADX INFO: renamed from: c */
    void m26435c(boolean z2) {
        if (this.f35141d == null) {
            this.f35141d = new CommandProcessor();
            WorkEnqueuer workEnqueuer = this.f35140c;
            if (workEnqueuer != null && z2) {
                workEnqueuer.mo26445c();
            }
            this.f35141d.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    /* JADX INFO: renamed from: e */
    protected abstract void m26436e(Intent intent);

    /* JADX INFO: renamed from: f */
    public boolean m26437f() {
        return true;
    }

    /* JADX INFO: renamed from: g */
    void m26438g() {
        ArrayList arrayList = this.f35145i;
        if (arrayList != null) {
            synchronized (arrayList) {
                try {
                    this.f35141d = null;
                    ArrayList arrayList2 = this.f35145i;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        m26435c(false);
                    } else if (!this.f35144h) {
                        this.f35140c.mo26444b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        CompatJobEngine compatJobEngine = this.f35139b;
        if (compatJobEngine != null) {
            return compatJobEngine.mo26442a();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.f35139b = new JobServiceEngineImpl(this);
            this.f35140c = null;
        } else {
            this.f35139b = null;
            this.f35140c = m26432d(this, new ComponentName(this, getClass()), false, 0);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ArrayList arrayList = this.f35145i;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f35144h = true;
                this.f35140c.mo26444b();
            }
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i3, int i4) {
        if (this.f35145i == null) {
            return 2;
        }
        this.f35140c.mo26446d();
        synchronized (this.f35145i) {
            ArrayList arrayList = this.f35145i;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new CompatWorkItem(intent, i4));
            m26435c(true);
        }
        return 3;
    }
}
