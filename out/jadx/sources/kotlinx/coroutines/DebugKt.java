package kotlinx.coroutines;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlinx.coroutines.internal.SystemPropsKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u001a\u0010\u0005\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\" \u0010\n\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010\u0002\u0012\u0004\b\b\u0010\t\u001a\u0004\b\u0007\u0010\u0004\"\u001a\u0010\u0010\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"", "a", "Z", "getDEBUG", "()Z", "DEBUG", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getRECOVER_STACK_TRACES", "getRECOVER_STACK_TRACES$annotations", "()V", "RECOVER_STACK_TRACES", "Ljava/util/concurrent/atomic/AtomicLong;", "c", "Ljava/util/concurrent/atomic/AtomicLong;", "getCOROUTINE_ID", "()Ljava/util/concurrent/atomic/AtomicLong;", "COROUTINE_ID", "kotlinx-coroutines-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DebugKt {

    /* JADX INFO: renamed from: a */
    private static final boolean f180722a;

    /* JADX INFO: renamed from: b */
    private static final boolean f180723b;

    /* JADX INFO: renamed from: c */
    private static final AtomicLong f180724c;

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
    
        if (r0.equals("on") != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0040, code lost:
    
        if (r0.equals("") != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0042, code lost:
    
        r0 = true;
     */
    static {
        boolean z2;
        String strM159515d = SystemPropsKt.m159515d("kotlinx.coroutines.debug");
        if (strM159515d == null) {
            z2 = false;
        } else {
            int iHashCode = strM159515d.hashCode();
            if (iHashCode != 0) {
                if (iHashCode != 3551) {
                    if (iHashCode == 109935) {
                    }
                }
                throw new IllegalStateException(("System property 'kotlinx.coroutines.debug' has unrecognized value '" + strM159515d + '\'').toString());
            }
        }
        f180722a = z2;
        f180723b = z2 && SystemPropsKt.m159517f("kotlinx.coroutines.stacktrace.recovery", true);
        f180724c = new AtomicLong(0L);
    }
}
