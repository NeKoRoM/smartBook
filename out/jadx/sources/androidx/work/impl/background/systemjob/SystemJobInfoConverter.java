package androidx.work.impl.background.systemjob;

import android.annotation.SuppressLint;
import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.work.BackoffPolicy;
import androidx.work.Clock;
import androidx.work.Constraints;
import androidx.work.Logger;
import androidx.work.NetworkType;
import androidx.work.impl.model.WorkSpec;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
@RequiresApi
@SuppressLint({"ClassVerificationFailure"})
@RestrictTo
class SystemJobInfoConverter {

    /* JADX INFO: renamed from: c */
    private static final String f49023c = Logger.m41906i("SystemJobInfoConverter");

    /* JADX INFO: renamed from: a */
    private final ComponentName f49024a;

    /* JADX INFO: renamed from: b */
    private final Clock f49025b;

    /* JADX INFO: renamed from: androidx.work.impl.background.systemjob.SystemJobInfoConverter$1 */
    /* JADX INFO: loaded from: classes8.dex */
    static /* synthetic */ class C36211 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f49026a;

        static {
            int[] iArr = new int[NetworkType.values().length];
            f49026a = iArr;
            try {
                iArr[NetworkType.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f49026a[NetworkType.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f49026a[NetworkType.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f49026a[NetworkType.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f49026a[NetworkType.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    SystemJobInfoConverter(Context context, Clock clock) {
        this.f49025b = clock;
        this.f49024a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
    }

    /* JADX INFO: renamed from: b */
    private static JobInfo.TriggerContentUri m42178b(Constraints.ContentUriTrigger contentUriTrigger) {
        boolean isTriggeredForDescendants = contentUriTrigger.getIsTriggeredForDescendants();
        AbstractC3630i.m42203a();
        return AbstractC3629h.m42202a(contentUriTrigger.getUri(), isTriggeredForDescendants ? 1 : 0);
    }

    /* JADX INFO: renamed from: c */
    static int m42179c(NetworkType networkType) {
        int i3 = C36211.f49026a[networkType.ordinal()];
        if (i3 == 1) {
            return 0;
        }
        if (i3 == 2) {
            return 1;
        }
        if (i3 == 3) {
            return 2;
        }
        if (i3 != 4) {
            if (i3 == 5 && Build.VERSION.SDK_INT >= 26) {
                return 4;
            }
        } else if (Build.VERSION.SDK_INT >= 24) {
            return 3;
        }
        Logger.m41904e().mo41907a(f49023c, "API version too low. Cannot convert network type value " + networkType);
        return 1;
    }

    /* JADX INFO: renamed from: d */
    static void m42180d(JobInfo.Builder builder, NetworkType networkType) {
        if (Build.VERSION.SDK_INT < 30 || networkType != NetworkType.TEMPORARILY_UNMETERED) {
            builder.setRequiredNetworkType(m42179c(networkType));
        } else {
            builder.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
    }

    /* JADX INFO: renamed from: a */
    JobInfo m42181a(WorkSpec workSpec, int i3) {
        Constraints constraints = workSpec.constraints;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", workSpec.id);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", workSpec.getGeneration());
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", workSpec.m42352m());
        JobInfo.Builder extras = new JobInfo.Builder(i3, this.f49024a).setRequiresCharging(constraints.getRequiresCharging()).setRequiresDeviceIdle(constraints.getRequiresDeviceIdle()).setExtras(persistableBundle);
        m42180d(extras, constraints.getRequiredNetworkType());
        if (!constraints.getRequiresDeviceIdle()) {
            extras.setBackoffCriteria(workSpec.backoffDelayDuration, workSpec.backoffPolicy == BackoffPolicy.LINEAR ? 0 : 1);
        }
        long jMax = Math.max(workSpec.m42343c() - this.f49025b.currentTimeMillis(), 0L);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!workSpec.expedited) {
            extras.setImportantWhileForeground(true);
        }
        if (i4 >= 24 && constraints.m41856e()) {
            Iterator it = constraints.getContentUriTriggers().iterator();
            while (it.hasNext()) {
                extras.addTriggerContentUri(m42178b((Constraints.ContentUriTrigger) it.next()));
            }
            extras.setTriggerContentUpdateDelay(constraints.getContentTriggerUpdateDelayMillis());
            extras.setTriggerContentMaxDelay(constraints.getContentTriggerMaxDelayMillis());
        }
        extras.setPersisted(false);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 26) {
            extras.setRequiresBatteryNotLow(constraints.getRequiresBatteryNotLow());
            extras.setRequiresStorageNotLow(constraints.getRequiresStorageNotLow());
        }
        boolean z2 = workSpec.runAttemptCount > 0;
        boolean z3 = jMax > 0;
        if (i5 >= 31 && workSpec.expedited && !z2 && !z3) {
            extras.setExpedited(true);
        }
        return extras.build();
    }
}
