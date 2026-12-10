package kotlinx.atomicfu;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u001c\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m150671d2 = {"Lkotlinx/atomicfu/TraceImpl;", "Lkotlinx/atomicfu/TraceBase;", "", NotificationCompat.CATEGORY_EVENT, "", "a", "(Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "Lkotlinx/atomicfu/TraceFormat;", "Lkotlinx/atomicfu/TraceFormat;", "format", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "size", "c", "mask", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "[Ljava/lang/Object;", "trace", "Ljava/util/concurrent/atomic/AtomicInteger;", "e", "Ljava/util/concurrent/atomic/AtomicInteger;", "index", "atomicfu"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class TraceImpl extends TraceBase {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TraceFormat format;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int size;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int mask;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Object[] trace;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final AtomicInteger index;

    @Override // kotlinx.atomicfu.TraceBase
    /* JADX INFO: renamed from: a */
    public void mo158241a(Object event) {
        Intrinsics.m151744j(event, "event");
        this.trace[this.index.getAndIncrement() & this.mask] = event;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i3 = this.index.get();
        int i4 = this.mask & i3;
        int i5 = this.size;
        int i6 = 0;
        int i7 = i3 > i5 ? i3 - i5 : 0;
        int i8 = i4;
        do {
            Object obj = this.trace[i8];
            if (obj != null) {
                int i9 = i6 + 1;
                if (i6 > 0) {
                    sb.append('\n');
                }
                sb.append(this.format.mo158242a(i7, obj));
                i7++;
                i6 = i9;
            }
            i8 = (i8 + 1) & this.mask;
        } while (i8 != i4);
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }
}
