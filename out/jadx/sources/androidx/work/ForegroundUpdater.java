package androidx.work;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;

/* JADX INFO: loaded from: classes9.dex */
public interface ForegroundUpdater {
    /* JADX INFO: renamed from: a */
    ListenableFuture mo41891a(Context context, UUID uuid, ForegroundInfo foregroundInfo);
}
