package kotlinx.coroutines.debug;

import android.annotation.SuppressLint;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.instrument.ClassFileTransformer;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.debug.internal.DebugProbesImpl;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m150671d2 = {"Lkotlinx/coroutines/debug/AgentPremain;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "enableCreationStackTraces", "DebugProbesTransformer", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SuppressLint({"all"})
@IgnoreJRERequirement
public final class AgentPremain {

    /* JADX INFO: renamed from: a */
    public static final AgentPremain f181188a = new AgentPremain();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final boolean enableCreationStackTraces;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lkotlinx/coroutines/debug/AgentPremain$DebugProbesTransformer;", "Ljava/lang/instrument/ClassFileTransformer;", "<init>", "()V", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class DebugProbesTransformer implements ClassFileTransformer {

        /* JADX INFO: renamed from: a */
        public static final DebugProbesTransformer f181190a = new DebugProbesTransformer();

        private DebugProbesTransformer() {
        }
    }

    static {
        Object objM150685b;
        try {
            Result.Companion companion = Result.INSTANCE;
            String property = System.getProperty("kotlinx.coroutines.debug.enable.creation.stack.trace");
            objM150685b = Result.m150685b(property != null ? Boolean.valueOf(Boolean.parseBoolean(property)) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        Boolean bool = (Boolean) (Result.m150690g(objM150685b) ? null : objM150685b);
        enableCreationStackTraces = bool != null ? bool.booleanValue() : DebugProbesImpl.f181236a.m159050e();
    }

    private AgentPremain() {
    }
}
