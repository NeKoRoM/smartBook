package kotlinx.coroutines;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\f\u0010\bR \u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u0005\u0010\bR\u001a\u0010\u0014\u001a\u00020\u00118FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u000b\u0010\u0012¨\u0006\u0015"}, m150671d2 = {"Lkotlinx/coroutines/Dispatchers;", "", "<init>", "()V", "Lkotlinx/coroutines/CoroutineDispatcher;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/coroutines/CoroutineDispatcher;", "a", "()Lkotlinx/coroutines/CoroutineDispatcher;", "getDefault$annotations", "Default", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getUnconfined$annotations", "Unconfined", "getIO$annotations", "IO", "Lkotlinx/coroutines/MainCoroutineDispatcher;", "()Lkotlinx/coroutines/MainCoroutineDispatcher;", "getMain$annotations", "Main", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Dispatchers {

    /* JADX INFO: renamed from: a */
    public static final Dispatchers f180734a = new Dispatchers();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final CoroutineDispatcher Default = DefaultScheduler.f182335j;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final CoroutineDispatcher Unconfined = Unconfined.f180823c;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final CoroutineDispatcher IO = DefaultIoScheduler.f182333d;

    private Dispatchers() {
    }

    /* JADX INFO: renamed from: a */
    public static final CoroutineDispatcher m158453a() {
        return Default;
    }

    /* JADX INFO: renamed from: b */
    public static final CoroutineDispatcher m158454b() {
        return IO;
    }

    /* JADX INFO: renamed from: c */
    public static final MainCoroutineDispatcher m158455c() {
        return MainDispatcherLoader.dispatcher;
    }

    /* JADX INFO: renamed from: d */
    public static final CoroutineDispatcher m158456d() {
        return Unconfined;
    }
}
