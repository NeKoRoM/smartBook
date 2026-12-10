package io.ktor.util.debug;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.management.ManagementFactory;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0007\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lio/ktor/util/debug/IntellijIdeaDebugDetector;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", "isDebuggerConnected", "()Z", "ktor-utils"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class IntellijIdeaDebugDetector {

    /* JADX INFO: renamed from: a */
    public static final IntellijIdeaDebugDetector f169341a = new IntellijIdeaDebugDetector();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final Lazy isDebuggerConnected = LazyKt.m150666b(new Function0<Boolean>() { // from class: io.ktor.util.debug.IntellijIdeaDebugDetector$isDebuggerConnected$2
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean zW = false;
            try {
                zW = StringsKt.m158007W(ManagementFactory.getRuntimeMXBean().getInputArguments().toString(), "jdwp", false, 2, null);
            } catch (Throwable unused) {
            }
            return Boolean.valueOf(zW);
        }
    });

    private IntellijIdeaDebugDetector() {
    }
}
