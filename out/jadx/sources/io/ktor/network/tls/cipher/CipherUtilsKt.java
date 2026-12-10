package io.ktor.network.tls.cipher;

import io.ktor.network.util.PoolsKt;
import io.ktor.utils.p391io.core.ByteBuffersKt;
import io.ktor.utils.p391io.core.BytePacketBuilder;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.OutputArraysJVMKt;
import io.ktor.utils.p391io.core.OutputKt;
import io.ktor.utils.p391io.pool.ByteBufferPool;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.nio.ByteBuffer;
import javax.crypto.Cipher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a6\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0019\b\u0002\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\" \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Lio/ktor/utils/io/core/ByteReadPacket;", "Ljavax/crypto/Cipher;", "cipher", "Lkotlin/Function1;", "Lio/ktor/utils/io/core/BytePacketBuilder;", "", "Lkotlin/ExtensionFunctionType;", "header", "a", "(Lio/ktor/utils/io/core/ByteReadPacket;Ljavax/crypto/Cipher;Lkotlin/jvm/functions/Function1;)Lio/ktor/utils/io/core/ByteReadPacket;", "Lio/ktor/utils/io/pool/ObjectPool;", "Ljava/nio/ByteBuffer;", "Lio/ktor/utils/io/pool/ObjectPool;", "getCryptoBufferPool", "()Lio/ktor/utils/io/pool/ObjectPool;", "CryptoBufferPool", "ktor-network-tls"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CipherUtilsKt {

    /* JADX INFO: renamed from: a */
    private static final ObjectPool f168963a = new ByteBufferPool(128, 65536);

    /* JADX INFO: renamed from: a */
    public static final ByteReadPacket m147970a(ByteReadPacket byteReadPacket, Cipher cipher, Function1 header) {
        Intrinsics.m151744j(byteReadPacket, "<this>");
        Intrinsics.m151744j(cipher, "cipher");
        Intrinsics.m151744j(header, "header");
        ByteBuffer byteBuffer = (ByteBuffer) PoolsKt.m148020a().mo147450E1();
        Object objMo147450E1 = f168963a.mo147450E1();
        boolean z2 = true;
        try {
            BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, null);
            try {
                byteBuffer.clear();
                header.invoke(bytePacketBuilder);
                while (true) {
                    int iM148814b = byteBuffer.hasRemaining() ? ByteBuffersKt.m148814b(byteReadPacket, byteBuffer) : 0;
                    byteBuffer.flip();
                    if (!byteBuffer.hasRemaining() && (iM148814b == -1 || byteReadPacket.m148892w())) {
                        break;
                    }
                    ((ByteBuffer) objMo147450E1).clear();
                    if (cipher.getOutputSize(byteBuffer.remaining()) > ((ByteBuffer) objMo147450E1).remaining()) {
                        if (z2) {
                            f168963a.mo148996J0(objMo147450E1);
                        }
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(cipher.getOutputSize(byteBuffer.remaining()));
                        Intrinsics.m151743i(byteBufferAllocate, "allocate(cipher.getOutpu…e(srcBuffer.remaining()))");
                        objMo147450E1 = byteBufferAllocate;
                        z2 = false;
                    }
                    cipher.update(byteBuffer, (ByteBuffer) objMo147450E1);
                    ((ByteBuffer) objMo147450E1).flip();
                    OutputArraysJVMKt.m148940a(bytePacketBuilder, (ByteBuffer) objMo147450E1);
                    byteBuffer.compact();
                }
                byteBuffer.hasRemaining();
                ((ByteBuffer) objMo147450E1).hasRemaining();
                int outputSize = cipher.getOutputSize(0);
                if (outputSize != 0) {
                    if (outputSize > ((ByteBuffer) objMo147450E1).capacity()) {
                        byte[] bArrDoFinal = cipher.doFinal();
                        Intrinsics.m151743i(bArrDoFinal, "cipher.doFinal()");
                        OutputKt.m148944d(bytePacketBuilder, bArrDoFinal, 0, 0, 6, null);
                    } else {
                        ((ByteBuffer) objMo147450E1).clear();
                        cipher.doFinal(CipherKt.m147967a(), (ByteBuffer) objMo147450E1);
                        ((ByteBuffer) objMo147450E1).flip();
                        if (((ByteBuffer) objMo147450E1).hasRemaining()) {
                            OutputArraysJVMKt.m148940a(bytePacketBuilder, (ByteBuffer) objMo147450E1);
                        } else {
                            byte[] bArrDoFinal2 = cipher.doFinal();
                            Intrinsics.m151743i(bArrDoFinal2, "cipher.doFinal()");
                            OutputKt.m148944d(bytePacketBuilder, bArrDoFinal2, 0, 0, 6, null);
                        }
                    }
                }
                ByteReadPacket byteReadPacketM148827r0 = bytePacketBuilder.m148827r0();
                PoolsKt.m148020a().mo148996J0(byteBuffer);
                if (z2) {
                    f168963a.mo148996J0(objMo147450E1);
                }
                return byteReadPacketM148827r0;
            } catch (Throwable th) {
                bytePacketBuilder.release();
                throw th;
            }
        } catch (Throwable th2) {
            PoolsKt.m148020a().mo148996J0(byteBuffer);
            if (z2) {
                f168963a.mo148996J0(objMo147450E1);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ ByteReadPacket m147971b(ByteReadPacket byteReadPacket, Cipher cipher, Function1 function1, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            function1 = new Function1<BytePacketBuilder, Unit>() { // from class: io.ktor.network.tls.cipher.CipherUtilsKt$cipherLoop$1
                /* JADX INFO: renamed from: b */
                public final void m147972b(BytePacketBuilder bytePacketBuilder) {
                    Intrinsics.m151744j(bytePacketBuilder, "$this$null");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m147972b((BytePacketBuilder) obj2);
                    return Unit.f175455a;
                }
            };
        }
        return m147970a(byteReadPacket, cipher, function1);
    }
}
