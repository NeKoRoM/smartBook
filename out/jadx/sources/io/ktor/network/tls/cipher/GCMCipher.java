package io.ktor.network.tls.cipher;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.network.tls.CipherSuite;
import io.ktor.network.tls.TLSRecord;
import io.ktor.network.tls.TLSRecordType;
import io.ktor.utils.p391io.core.BytePacketBuilder;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.InputPrimitivesKt;
import io.ktor.utils.p391io.core.InsufficientSpaceException;
import io.ktor.utils.p391io.core.OutputPrimitivesKt;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012¨\u0006\u0016"}, m150671d2 = {"Lio/ktor/network/tls/cipher/GCMCipher;", "Lio/ktor/network/tls/cipher/TLSCipher;", "Lio/ktor/network/tls/CipherSuite;", "suite", "", "keyMaterial", "<init>", "(Lio/ktor/network/tls/CipherSuite;[B)V", "Lio/ktor/network/tls/TLSRecord;", "record", "a", "(Lio/ktor/network/tls/TLSRecord;)Lio/ktor/network/tls/TLSRecord;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/network/tls/CipherSuite;", "c", "[B", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "J", "inputCounter", "e", "outputCounter", "ktor-network-tls"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class GCMCipher implements TLSCipher {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CipherSuite suite;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final byte[] keyMaterial;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private long inputCounter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private long outputCounter;

    public GCMCipher(CipherSuite suite, byte[] keyMaterial) {
        Intrinsics.m151744j(suite, "suite");
        Intrinsics.m151744j(keyMaterial, "keyMaterial");
        this.suite = suite;
        this.keyMaterial = keyMaterial;
    }

    @Override // io.ktor.network.tls.cipher.TLSCipher
    /* JADX INFO: renamed from: a */
    public TLSRecord mo147964a(TLSRecord record) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.m151744j(record, "record");
        CipherSuite cipherSuite = this.suite;
        byte[] bArr = this.keyMaterial;
        TLSRecordType type = record.getType();
        int iM148879Y = (int) record.getPacket().m148879Y();
        long j3 = this.outputCounter;
        Cipher cipherM147977d = GCMCipherKt.m147977d(cipherSuite, bArr, type, iM148879Y, j3, j3);
        final long j4 = this.outputCounter;
        ByteReadPacket byteReadPacketM147970a = CipherUtilsKt.m147970a(record.getPacket(), cipherM147977d, new Function1<BytePacketBuilder, Unit>() { // from class: io.ktor.network.tls.cipher.GCMCipher$encrypt$packet$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m147973b(BytePacketBuilder cipherLoop) throws InsufficientSpaceException {
                Intrinsics.m151744j(cipherLoop, "$this$cipherLoop");
                OutputPrimitivesKt.m148951e(cipherLoop, j4);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws InsufficientSpaceException {
                m147973b((BytePacketBuilder) obj);
                return Unit.f175455a;
            }
        });
        this.outputCounter++;
        return new TLSRecord(record.getType(), null, byteReadPacketM147970a, 2, null);
    }

    @Override // io.ktor.network.tls.cipher.TLSCipher
    /* JADX INFO: renamed from: b */
    public TLSRecord mo147965b(TLSRecord record) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.m151744j(record, "record");
        ByteReadPacket packet = record.getPacket();
        long jM148879Y = packet.m148879Y();
        long jM148910g = InputPrimitivesKt.m148910g(packet);
        long j3 = this.inputCounter;
        this.inputCounter = 1 + j3;
        return new TLSRecord(record.getType(), record.getVersion(), CipherUtilsKt.m147971b(packet, GCMCipherKt.m147976c(this.suite, this.keyMaterial, record.getType(), (int) jM148879Y, jM148910g, j3), null, 2, null));
    }
}
