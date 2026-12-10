package androidx.room;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"androidx/room/MultiInstanceInvalidationClient$callback$1", "Landroidx/room/IMultiInstanceInvalidationCallback$Stub;", "", "", "tables", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "([Ljava/lang/String;)V", "room-runtime_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class MultiInstanceInvalidationClient$callback$1 extends IMultiInstanceInvalidationCallback.Stub {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ MultiInstanceInvalidationClient f47150b;

    MultiInstanceInvalidationClient$callback$1(MultiInstanceInvalidationClient multiInstanceInvalidationClient) {
        this.f47150b = multiInstanceInvalidationClient;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public static final void m40469j0(MultiInstanceInvalidationClient this$0, String[] tables2) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(tables2, "$tables");
        this$0.getInvalidationTracker().m40434l((String[]) Arrays.copyOf(tables2, tables2.length));
    }

    @Override // androidx.room.IMultiInstanceInvalidationCallback
    /* JADX INFO: renamed from: d */
    public void mo40409d(final String[] tables2) {
        Intrinsics.m151744j(tables2, "tables");
        Executor executor = this.f47150b.getExecutor();
        final MultiInstanceInvalidationClient multiInstanceInvalidationClient = this.f47150b;
        executor.execute(new Runnable() { // from class: androidx.room.f
            @Override // java.lang.Runnable
            public final void run() {
                MultiInstanceInvalidationClient$callback$1.m40469j0(multiInstanceInvalidationClient, tables2);
            }
        });
    }
}
