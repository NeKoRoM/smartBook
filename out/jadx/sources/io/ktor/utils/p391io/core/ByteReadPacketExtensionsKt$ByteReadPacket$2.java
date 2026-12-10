package io.ktor.utils.p391io.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Ljava/nio/ByteBuffer;", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/nio/ByteBuffer;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
final class ByteReadPacketExtensionsKt$ByteReadPacket$2 extends Lambda implements Function1<ByteBuffer, Unit> {

    /* JADX INFO: renamed from: g */
    public static final ByteReadPacketExtensionsKt$ByteReadPacket$2 f170116g = new ByteReadPacketExtensionsKt$ByteReadPacket$2();

    ByteReadPacketExtensionsKt$ByteReadPacket$2() {
        super(1);
    }

    /* JADX INFO: renamed from: b */
    public final void m148840b(ByteBuffer it) {
        Intrinsics.m151744j(it, "it");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m148840b((ByteBuffer) obj);
        return Unit.f175455a;
    }
}
