package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import androidx.annotation.RequiresApi;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.logging.Logging;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.util.PriorityMapping;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.zip.Adler32;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
public class JobInfoScheduler implements WorkScheduler {

    /* JADX INFO: renamed from: a */
    private final Context f73156a;

    /* JADX INFO: renamed from: b */
    private final EventStore f73157b;

    /* JADX INFO: renamed from: c */
    private final SchedulerConfig f73158c;

    public JobInfoScheduler(Context context, EventStore eventStore, SchedulerConfig schedulerConfig) {
        this.f73156a = context;
        this.f73157b = eventStore;
        this.f73158c = schedulerConfig;
    }

    /* JADX INFO: renamed from: d */
    private boolean m66939d(JobScheduler jobScheduler, int i3, int i4) {
        for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
            int i5 = jobInfo.getExtras().getInt("attemptNumber");
            if (jobInfo.getId() == i3) {
                return i5 >= i4;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler
    /* JADX INFO: renamed from: a */
    public void mo66925a(TransportContext transportContext, int i3, boolean z2) {
        ComponentName componentName = new ComponentName(this.f73156a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f73156a.getSystemService("jobscheduler");
        int iM66940c = m66940c(transportContext);
        if (!z2 && m66939d(jobScheduler, iM66940c, i3)) {
            Logging.m66902b("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", transportContext);
            return;
        }
        long jMo67011n1 = this.f73157b.mo67011n1(transportContext);
        JobInfo.Builder builderM66949c = this.f73158c.m66949c(new JobInfo.Builder(iM66940c, componentName), transportContext.mo66779d(), jMo67011n1, i3);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i3);
        persistableBundle.putString("backendName", transportContext.mo66777b());
        persistableBundle.putInt(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, PriorityMapping.m67144a(transportContext.mo66779d()));
        if (transportContext.mo66778c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(transportContext.mo66778c(), 0));
        }
        builderM66949c.setExtras(persistableBundle);
        Logging.m66903c("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", transportContext, Integer.valueOf(iM66940c), Long.valueOf(this.f73158c.m66950g(transportContext.mo66779d(), jMo67011n1, i3)), Long.valueOf(jMo67011n1), Integer.valueOf(i3));
        jobScheduler.schedule(builderM66949c.build());
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler
    /* JADX INFO: renamed from: b */
    public void mo66926b(TransportContext transportContext, int i3) {
        mo66925a(transportContext, i3, false);
    }

    /* JADX INFO: renamed from: c */
    int m66940c(TransportContext transportContext) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f73156a.getPackageName().getBytes(Charset.forName(C16907C.UTF8_NAME)));
        adler32.update(transportContext.mo66777b().getBytes(Charset.forName(C16907C.UTF8_NAME)));
        adler32.update(ByteBuffer.allocate(4).putInt(PriorityMapping.m67144a(transportContext.mo66779d())).array());
        if (transportContext.mo66778c() != null) {
            adler32.update(transportContext.mo66778c());
        }
        return (int) adler32.getValue();
    }
}
