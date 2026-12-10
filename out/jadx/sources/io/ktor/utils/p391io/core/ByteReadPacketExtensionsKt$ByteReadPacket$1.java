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
public final class ByteReadPacketExtensionsKt$ByteReadPacket$1 extends Lambda implements Function1<ByteBuffer, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function1 f170114g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ byte[] f170115h;

    /* JADX INFO: renamed from: b */
    public final void m148839b(ByteBuffer it) {
        Intrinsics.m151744j(it, "it");
        this.f170114g.invoke(this.f170115h);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m148839b((ByteBuffer) obj);
        return Unit.f175455a;
    }
}
