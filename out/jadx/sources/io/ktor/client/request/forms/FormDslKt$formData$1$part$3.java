package io.ktor.client.request.forms;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.core.ByteReadPacketExtensionsKt;
import io.ktor.utils.p391io.core.Input;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lio/ktor/utils/io/core/Input;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lio/ktor/utils/io/core/Input;"}, m150672k = 3, m150673mv = {1, 7, 1})
final class FormDslKt$formData$1$part$3 extends Lambda implements Function0<Input> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Object f167501g;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Input invoke() {
        final byte[] bArr = (byte[]) this.f167501g;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, bArr.length);
        Intrinsics.m151743i(byteBufferWrap, "wrap(array, offset, length)");
        return ByteReadPacketExtensionsKt.m148837a(byteBufferWrap, new Function1<ByteBuffer, Unit>() { // from class: io.ktor.client.request.forms.FormDslKt$formData$1$part$3$invoke$$inlined$ByteReadPacket$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m146786b(ByteBuffer it) {
                Intrinsics.m151744j(it, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m146786b((ByteBuffer) obj);
                return Unit.f175455a;
            }
        });
    }
}
