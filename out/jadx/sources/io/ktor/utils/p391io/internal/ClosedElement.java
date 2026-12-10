package io.ktor.utils.p391io.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.ClosedWriteChannelException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000fB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u000e\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\r\u0010\f¨\u0006\u0010"}, m150671d2 = {"Lio/ktor/utils/io/internal/ClosedElement;", "", "", "cause", "<init>", "(Ljava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/Throwable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/Throwable;", "c", "sendException", "Companion", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ClosedElement {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final ClosedElement f170184c = new ClosedElement(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Throwable cause;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lio/ktor/utils/io/internal/ClosedElement$Companion;", "", "<init>", "()V", "Lio/ktor/utils/io/internal/ClosedElement;", "EmptyCause", "Lio/ktor/utils/io/internal/ClosedElement;", "a", "()Lio/ktor/utils/io/internal/ClosedElement;", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ClosedElement m149053a() {
            return ClosedElement.f170184c;
        }
    }

    public ClosedElement(Throwable th) {
        this.cause = th;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Throwable getCause() {
        return this.cause;
    }

    /* JADX INFO: renamed from: c */
    public final Throwable m149052c() {
        Throwable th = this.cause;
        return th == null ? new ClosedWriteChannelException("The channel was closed") : th;
    }

    public String toString() {
        return "Closed[" + m149052c() + ']';
    }
}
