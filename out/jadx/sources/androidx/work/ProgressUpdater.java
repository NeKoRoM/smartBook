package androidx.work;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;

/* JADX INFO: loaded from: classes8.dex */
public interface ProgressUpdater {
    /* JADX INFO: renamed from: a */
    ListenableFuture mo41930a(Context context, UUID uuid, Data data);
}
