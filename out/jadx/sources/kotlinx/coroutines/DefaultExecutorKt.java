package kotlinx.coroutines;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlinx.coroutines.internal.MainDispatchersKt;
import kotlinx.coroutines.internal.SystemPropsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0006\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005\" \u0010\n\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0001\u0010\u0007\u0012\u0004\b\b\u0010\t\u001a\u0004\b\u0004\u0010\u0002¨\u0006\u000b"}, m150671d2 = {"Lkotlinx/coroutines/Delay;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlinx/coroutines/Delay;", "", "a", "Z", "defaultMainDelayOptIn", "Lkotlinx/coroutines/Delay;", "getDefaultDelay$annotations", "()V", "DefaultDelay", "kotlinx-coroutines-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DefaultExecutorKt {

    /* JADX INFO: renamed from: a */
    private static final boolean f180727a = SystemPropsKt.m159517f("kotlinx.coroutines.main.delay", false);

    /* JADX INFO: renamed from: b */
    private static final Delay f180728b = m158433b();

    /* JADX INFO: renamed from: a */
    public static final Delay m158432a() {
        return f180728b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    private static final Delay m158433b() {
        if (!f180727a) {
            return DefaultExecutor.f180725j;
        }
        MainCoroutineDispatcher mainCoroutineDispatcherM158455c = Dispatchers.m158455c();
        return (MainDispatchersKt.m159485c(mainCoroutineDispatcherM158455c) || !(mainCoroutineDispatcherM158455c instanceof Delay)) ? DefaultExecutor.f180725j : (Delay) mainCoroutineDispatcherM158455c;
    }
}
