package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.logging.Logging;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.android.datatransport.runtime.util.PriorityMapping;
import com.google.android.gms.drive.DriveFile;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: loaded from: classes7.dex */
public class AlarmManagerScheduler implements WorkScheduler {

    /* JADX INFO: renamed from: a */
    private final Context f73143a;

    /* JADX INFO: renamed from: b */
    private final EventStore f73144b;

    /* JADX INFO: renamed from: c */
    private AlarmManager f73145c;

    /* JADX INFO: renamed from: d */
    private final SchedulerConfig f73146d;

    /* JADX INFO: renamed from: e */
    private final Clock f73147e;

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler
    /* JADX INFO: renamed from: a */
    public void mo66925a(TransportContext transportContext, int i3, boolean z2) {
        Uri.Builder builder = new Uri.Builder();
        builder.appendQueryParameter("backendName", transportContext.mo66777b());
        builder.appendQueryParameter(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, String.valueOf(PriorityMapping.m67144a(transportContext.mo66779d())));
        if (transportContext.mo66778c() != null) {
            builder.appendQueryParameter("extras", Base64.encodeToString(transportContext.mo66778c(), 0));
        }
        Intent intent = new Intent(this.f73143a, (Class<?>) AlarmManagerSchedulerBroadcastReceiver.class);
        intent.setData(builder.build());
        intent.putExtra("attemptNumber", i3);
        if (!z2 && m66927c(intent)) {
            Logging.m66902b("AlarmManagerScheduler", "Upload for context %s is already scheduled. Returning...", transportContext);
            return;
        }
        long jMo67011n1 = this.f73144b.mo67011n1(transportContext);
        long jM66950g = this.f73146d.m66950g(transportContext.mo66779d(), jMo67011n1, i3);
        Logging.m66903c("AlarmManagerScheduler", "Scheduling upload for context %s in %dms(Backend next call timestamp %d). Attempt %d", transportContext, Long.valueOf(jM66950g), Long.valueOf(jMo67011n1), Integer.valueOf(i3));
        this.f73145c.set(3, this.f73147e.mo67133a() + jM66950g, PendingIntent.getBroadcast(this.f73143a, 0, intent, Build.VERSION.SDK_INT >= 23 ? 67108864 : 0));
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler
    /* JADX INFO: renamed from: b */
    public void mo66926b(TransportContext transportContext, int i3) {
        mo66925a(transportContext, i3, false);
    }

    /* JADX INFO: renamed from: c */
    boolean m66927c(Intent intent) {
        return PendingIntent.getBroadcast(this.f73143a, 0, intent, Build.VERSION.SDK_INT >= 23 ? 603979776 : DriveFile.MODE_WRITE_ONLY) != null;
    }
}
