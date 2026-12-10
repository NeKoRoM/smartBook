package io.ktor.websocket.internals;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.util.cio.ByteBufferPoolKt;
import io.ktor.utils.p391io.core.BytePacketBuilder;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.OutputArraysJVMKt;
import io.ktor.utils.p391io.core.StringsKt;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\u000f\u001a\u00020\u000e*\u00020\b2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0012\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011\"\u0014\u0010\u0013\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0014"}, m150671d2 = {"Ljava/util/zip/Deflater;", "", "data", "a", "(Ljava/util/zip/Deflater;[B)[B", "Ljava/util/zip/Inflater;", "c", "(Ljava/util/zip/Inflater;[B)[B", "Lio/ktor/utils/io/core/BytePacketBuilder;", "deflater", "Ljava/nio/ByteBuffer;", "buffer", "", "flush", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/utils/io/core/BytePacketBuilder;Ljava/util/zip/Deflater;Ljava/nio/ByteBuffer;Z)I", "[B", "PADDED_EMPTY_CHUNK", "EMPTY_CHUNK", "ktor-websockets"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class DeflaterUtilsKt {

    /* JADX INFO: renamed from: a */
    private static final byte[] f170646a = {0, 0, 0, -1, -1};

    /* JADX INFO: renamed from: b */
    private static final byte[] f170647b = {0, 0, -1, -1};

    /* JADX INFO: renamed from: a */
    public static final byte[] m149352a(Deflater deflater, byte[] data) {
        Intrinsics.m151744j(deflater, "<this>");
        Intrinsics.m151744j(data, "data");
        deflater.setInput(data);
        BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, null);
        try {
            ObjectPool objectPoolM148174a = ByteBufferPoolKt.m148174a();
            Object objMo147450E1 = objectPoolM148174a.mo147450E1();
            try {
                ByteBuffer byteBuffer = (ByteBuffer) objMo147450E1;
                while (!deflater.needsInput()) {
                    m149353b(bytePacketBuilder, deflater, byteBuffer, false);
                }
                while (m149353b(bytePacketBuilder, deflater, byteBuffer, true) != 0) {
                }
                Unit unit = Unit.f175455a;
                objectPoolM148174a.mo148996J0(objMo147450E1);
                ByteReadPacket byteReadPacketM148827r0 = bytePacketBuilder.m148827r0();
                if (BytePacketUtilsKt.m149351a(byteReadPacketM148827r0, f170646a)) {
                    byte[] bArrM148963b = StringsKt.m148963b(byteReadPacketM148827r0, ((int) byteReadPacketM148827r0.m148879Y()) - f170647b.length);
                    byteReadPacketM148827r0.release();
                    return bArrM148963b;
                }
                BytePacketBuilder bytePacketBuilder2 = new BytePacketBuilder(null, 1, null);
                try {
                    bytePacketBuilder2.m148924Y(byteReadPacketM148827r0);
                    bytePacketBuilder2.m148922K((byte) 0);
                    return StringsKt.m148965d(bytePacketBuilder2.m148827r0(), 0, 1, null);
                } catch (Throwable th) {
                    bytePacketBuilder2.release();
                    throw th;
                }
            } catch (Throwable th2) {
                objectPoolM148174a.mo148996J0(objMo147450E1);
                throw th2;
            }
        } catch (Throwable th3) {
            bytePacketBuilder.release();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: b */
    private static final int m149353b(BytePacketBuilder bytePacketBuilder, Deflater deflater, ByteBuffer byteBuffer, boolean z2) {
        byteBuffer.clear();
        int iDeflate = z2 ? deflater.deflate(byteBuffer.array(), byteBuffer.position(), byteBuffer.limit(), 2) : deflater.deflate(byteBuffer.array(), byteBuffer.position(), byteBuffer.limit());
        if (iDeflate == 0) {
            return 0;
        }
        byteBuffer.position(byteBuffer.position() + iDeflate);
        byteBuffer.flip();
        OutputArraysJVMKt.m148940a(bytePacketBuilder, byteBuffer);
        return iDeflate;
    }

    /* JADX INFO: renamed from: c */
    public static final byte[] m149354c(Inflater inflater, byte[] data) {
        Intrinsics.m151744j(inflater, "<this>");
        Intrinsics.m151744j(data, "data");
        byte[] bArrD = ArraysKt.m150849D(data, f170647b);
        inflater.setInput(bArrD);
        BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, null);
        try {
            ObjectPool objectPoolM148174a = ByteBufferPoolKt.m148174a();
            Object objMo147450E1 = objectPoolM148174a.mo147450E1();
            try {
                ByteBuffer byteBuffer = (ByteBuffer) objMo147450E1;
                long length = ((long) bArrD.length) + inflater.getBytesRead();
                while (inflater.getBytesRead() < length) {
                    byteBuffer.clear();
                    byteBuffer.position(byteBuffer.position() + inflater.inflate(byteBuffer.array(), byteBuffer.position(), byteBuffer.limit()));
                    byteBuffer.flip();
                    OutputArraysJVMKt.m148940a(bytePacketBuilder, byteBuffer);
                }
                Unit unit = Unit.f175455a;
                return StringsKt.m148965d(bytePacketBuilder.m148827r0(), 0, 1, null);
            } finally {
                objectPoolM148174a.mo148996J0(objMo147450E1);
            }
        } catch (Throwable th) {
            bytePacketBuilder.release();
            throw th;
        }
    }
}
