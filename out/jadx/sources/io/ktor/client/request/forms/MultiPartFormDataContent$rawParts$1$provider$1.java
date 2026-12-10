package io.ktor.client.request.forms;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.core.BytePacketBuilder;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.OutputKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lio/ktor/utils/io/core/ByteReadPacket;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lio/ktor/utils/io/core/ByteReadPacket;"}, m150672k = 3, m150673mv = {1, 7, 1})
final class MultiPartFormDataContent$rawParts$1$provider$1 extends Lambda implements Function0<ByteReadPacket> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ byte[] f167515g;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ByteReadPacket invoke() {
        byte[] bArr = this.f167515g;
        BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, null);
        try {
            OutputKt.m148944d(bytePacketBuilder, bArr, 0, 0, 6, null);
            return bytePacketBuilder.m148827r0();
        } catch (Throwable th) {
            bytePacketBuilder.release();
            throw th;
        }
    }
}
