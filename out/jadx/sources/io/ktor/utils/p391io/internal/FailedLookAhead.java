package io.ktor.utils.p391io.internal;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.LookAheadSuspendSession;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, m150671d2 = {"Lio/ktor/utils/io/internal/FailedLookAhead;", "Lio/ktor/utils/io/LookAheadSuspendSession;", "", "cause", "<init>", "(Ljava/lang/Throwable;)V", "", C13832nb.f102296q, "", "c", "(I)Ljava/lang/Void;", "skip", "atLeast", "Ljava/nio/ByteBuffer;", "a", "(II)Ljava/nio/ByteBuffer;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/lang/Throwable;", "getCause", "()Ljava/lang/Throwable;", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class FailedLookAhead implements LookAheadSuspendSession {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Throwable cause;

    public FailedLookAhead(Throwable cause) {
        Intrinsics.m151744j(cause, "cause");
        this.cause = cause;
    }

    @Override // io.ktor.utils.p391io.LookAheadSession
    /* JADX INFO: renamed from: a */
    public ByteBuffer mo148443a(int skip, int atLeast) throws Throwable {
        throw this.cause;
    }

    @Override // io.ktor.utils.p391io.LookAheadSuspendSession
    /* JADX INFO: renamed from: b */
    public Object mo148445b(int i3, Continuation continuation) throws Throwable {
        throw this.cause;
    }

    @Override // io.ktor.utils.p391io.LookAheadSession
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Void mo148449e(int n2) throws Throwable {
        throw this.cause;
    }
}
