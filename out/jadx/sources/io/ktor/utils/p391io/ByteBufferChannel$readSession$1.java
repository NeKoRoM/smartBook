package io.ktor.utils.p391io;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Lio/ktor/utils/io/LookAheadSession;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/utils/io/LookAheadSession;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
final class ByteBufferChannel$readSession$1 extends Lambda implements Function1<LookAheadSession, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function1 f169565g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ ByteBufferChannel f169566h;

    /* JADX INFO: renamed from: b */
    public final void m148479b(LookAheadSession lookAhead) {
        Intrinsics.m151744j(lookAhead, "$this$lookAhead");
        try {
            this.f169565g.invoke(this.f169566h.readSession);
        } finally {
            this.f169566h.readSession.m149068c();
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m148479b((LookAheadSession) obj);
        return Unit.f175455a;
    }
}
