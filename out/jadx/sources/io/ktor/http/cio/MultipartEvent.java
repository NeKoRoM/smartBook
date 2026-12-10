package io.ktor.http.cio;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.core.ByteReadPacket;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.Deferred;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0003\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, m150671d2 = {"Lio/ktor/http/cio/MultipartEvent;", "", "<init>", "()V", "", "a", "Epilogue", "MultipartPart", "Preamble", "Lio/ktor/http/cio/MultipartEvent$Epilogue;", "Lio/ktor/http/cio/MultipartEvent$MultipartPart;", "Lio/ktor/http/cio/MultipartEvent$Preamble;", "ktor-http-cio"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class MultipartEvent {

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lio/ktor/http/cio/MultipartEvent$Epilogue;", "Lio/ktor/http/cio/MultipartEvent;", "Lio/ktor/utils/io/core/ByteReadPacket;", "body", "<init>", "(Lio/ktor/utils/io/core/ByteReadPacket;)V", "", "a", "()V", "Lio/ktor/utils/io/core/ByteReadPacket;", "getBody", "()Lio/ktor/utils/io/core/ByteReadPacket;", "ktor-http-cio"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Epilogue extends MultipartEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final ByteReadPacket body;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Epilogue(ByteReadPacket body) {
            super(null);
            Intrinsics.m151744j(body, "body");
            this.body = body;
        }

        @Override // io.ktor.http.cio.MultipartEvent
        /* JADX INFO: renamed from: a */
        public void mo147383a() {
            this.body.release();
        }
    }

    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Lio/ktor/http/cio/MultipartEvent$MultipartPart;", "Lio/ktor/http/cio/MultipartEvent;", "Lkotlinx/coroutines/Deferred;", "Lio/ktor/http/cio/HttpHeadersMap;", "headers", "Lio/ktor/utils/io/ByteReadChannel;", "body", "<init>", "(Lkotlinx/coroutines/Deferred;Lio/ktor/utils/io/ByteReadChannel;)V", "", "a", "()V", "Lkotlinx/coroutines/Deferred;", "c", "()Lkotlinx/coroutines/Deferred;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/utils/io/ByteReadChannel;", "()Lio/ktor/utils/io/ByteReadChannel;", "ktor-http-cio"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class MultipartPart extends MultipartEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Deferred headers;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final ByteReadChannel body;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MultipartPart(Deferred headers, ByteReadChannel body) {
            super(null);
            Intrinsics.m151744j(headers, "headers");
            Intrinsics.m151744j(body, "body");
            this.headers = headers;
            this.body = body;
        }

        @Override // io.ktor.http.cio.MultipartEvent
        /* JADX INFO: renamed from: a */
        public void mo147383a() {
            this.headers.mo148635r(new Function1<Throwable, Unit>() { // from class: io.ktor.http.cio.MultipartEvent$MultipartPart$release$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.f175455a;
                }

                public final void invoke(Throwable th) {
                    if (th != null) {
                        ((HttpHeadersMap) this.f168188g.getHeaders().mo158358i()).m147351h();
                    }
                }
            });
            BuildersKt__BuildersKt.m158290b(null, new MultipartEvent$MultipartPart$release$2(this, null), 1, null);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final ByteReadChannel getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Deferred getHeaders() {
            return this.headers;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lio/ktor/http/cio/MultipartEvent$Preamble;", "Lio/ktor/http/cio/MultipartEvent;", "Lio/ktor/utils/io/core/ByteReadPacket;", "body", "<init>", "(Lio/ktor/utils/io/core/ByteReadPacket;)V", "", "a", "()V", "Lio/ktor/utils/io/core/ByteReadPacket;", "getBody", "()Lio/ktor/utils/io/core/ByteReadPacket;", "ktor-http-cio"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Preamble extends MultipartEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final ByteReadPacket body;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Preamble(ByteReadPacket body) {
            super(null);
            Intrinsics.m151744j(body, "body");
            this.body = body;
        }

        @Override // io.ktor.http.cio.MultipartEvent
        /* JADX INFO: renamed from: a */
        public void mo147383a() {
            this.body.release();
        }
    }

    private MultipartEvent() {
    }

    public /* synthetic */ MultipartEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo147383a();
}
