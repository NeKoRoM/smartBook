package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.net.Uri;

/* JADX INFO: renamed from: androidx.work.impl.background.systemjob.h */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class AbstractC3629h {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ JobInfo.TriggerContentUri m42202a(Uri uri, int i3) {
        return new JobInfo.TriggerContentUri(uri, i3);
    }
}
