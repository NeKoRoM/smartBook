package androidx.media3.exoplayer.scheduler;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public interface Scheduler {
    /* JADX INFO: renamed from: a */
    boolean mo35815a(Requirements requirements, String str, String str2);

    /* JADX INFO: renamed from: b */
    Requirements mo35816b(Requirements requirements);

    boolean cancel();
}
