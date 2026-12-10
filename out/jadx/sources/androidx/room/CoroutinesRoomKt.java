package androidx.room;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0005\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0003¨\u0006\u0006"}, m150671d2 = {"Landroidx/room/RoomDatabase;", "Lkotlinx/coroutines/CoroutineDispatcher;", "a", "(Landroidx/room/RoomDatabase;)Lkotlinx/coroutines/CoroutineDispatcher;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "transactionDispatcher", "room-ktx_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CoroutinesRoomKt {
    /* JADX INFO: renamed from: a */
    public static final CoroutineDispatcher m40401a(RoomDatabase roomDatabase) {
        Intrinsics.m151744j(roomDatabase, "<this>");
        Map backingFieldMap = roomDatabase.getBackingFieldMap();
        Object objM158506b = backingFieldMap.get("QueryDispatcher");
        if (objM158506b == null) {
            objM158506b = ExecutorsKt.m158506b(roomDatabase.m40530o());
            backingFieldMap.put("QueryDispatcher", objM158506b);
        }
        Intrinsics.m151742h(objM158506b, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
        return (CoroutineDispatcher) objM158506b;
    }

    /* JADX INFO: renamed from: b */
    public static final CoroutineDispatcher m40402b(RoomDatabase roomDatabase) {
        Intrinsics.m151744j(roomDatabase, "<this>");
        Map backingFieldMap = roomDatabase.getBackingFieldMap();
        Object objM158506b = backingFieldMap.get("TransactionDispatcher");
        if (objM158506b == null) {
            objM158506b = ExecutorsKt.m158506b(roomDatabase.m40534s());
            backingFieldMap.put("TransactionDispatcher", objM158506b);
        }
        Intrinsics.m151742h(objM158506b, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
        return (CoroutineDispatcher) objM158506b;
    }
}
