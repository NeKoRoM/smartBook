package io.ktor.utils.p391io.internal;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.LookAheadSuspendSession;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, m150671d2 = {"Lio/ktor/utils/io/internal/TerminatedLookAhead;", "Lio/ktor/utils/io/LookAheadSuspendSession;", "<init>", "()V", "", C13832nb.f102296q, "", "e", "(I)V", "skip", "atLeast", "Ljava/nio/ByteBuffer;", "a", "(II)Ljava/nio/ByteBuffer;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TerminatedLookAhead implements LookAheadSuspendSession {

    /* JADX INFO: renamed from: b */
    public static final TerminatedLookAhead f170236b = new TerminatedLookAhead();

    private TerminatedLookAhead() {
    }

    @Override // io.ktor.utils.p391io.LookAheadSession
    /* JADX INFO: renamed from: a */
    public ByteBuffer mo148443a(int skip, int atLeast) {
        return null;
    }

    @Override // io.ktor.utils.p391io.LookAheadSuspendSession
    /* JADX INFO: renamed from: b */
    public Object mo148445b(int i3, Continuation continuation) {
        if (i3 < 0) {
            throw new IllegalArgumentException(("atLeast parameter shouldn't be negative: " + i3).toString());
        }
        if (i3 <= 4088) {
            return Boxing.m151433a(false);
        }
        throw new IllegalArgumentException(("atLeast parameter shouldn't be larger than max buffer size of 4088: " + i3).toString());
    }

    @Override // io.ktor.utils.p391io.LookAheadSession
    /* JADX INFO: renamed from: e */
    public void mo148449e(int n2) {
        if (n2 <= 0) {
            return;
        }
        throw new IllegalStateException("Unable to mark " + n2 + " bytes consumed for already terminated channel");
    }
}
