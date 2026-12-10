package androidx.media3.common;

import android.content.Context;
import androidx.media3.common.util.UnstableApi;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes8.dex */
@UnstableApi
public interface PreviewingVideoGraph extends VideoGraph {

    /* JADX INFO: loaded from: classes3.dex */
    public interface Factory {
        /* JADX INFO: renamed from: a */
        PreviewingVideoGraph mo32162a(Context context, ColorInfo colorInfo, ColorInfo colorInfo2, DebugViewProvider debugViewProvider, VideoGraph.Listener listener, Executor executor, List list, long j3);
    }
}
