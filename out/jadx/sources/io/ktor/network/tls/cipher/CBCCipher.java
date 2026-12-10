package io.ktor.network.tls.cipher;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.network.tls.CipherSuite;
import io.ktor.network.tls.KeysKt;
import io.ktor.network.tls.TLSException;
import io.ktor.network.tls.TLSRecord;
import io.ktor.util.CryptoKt;
import io.ktor.utils.p391io.core.BytePacketBuilder;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.InsufficientSpaceException;
import io.ktor.utils.p391io.core.OutputKt;
import io.ktor.utils.p391io.core.StringsKt;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010%R\u0014\u0010'\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001fR\u0014\u0010)\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\"R\u0014\u0010+\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010%R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010.¨\u00062"}, m150671d2 = {"Lio/ktor/network/tls/cipher/CBCCipher;", "Lio/ktor/network/tls/cipher/TLSCipher;", "Lio/ktor/network/tls/CipherSuite;", "suite", "", "keyMaterial", "<init>", "(Lio/ktor/network/tls/CipherSuite;[B)V", "Lio/ktor/network/tls/TLSRecord;", "record", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/network/tls/TLSRecord;[B)[B", "Lio/ktor/utils/io/core/BytePacketBuilder;", "", "g", "(Lio/ktor/utils/io/core/BytePacketBuilder;)V", "", "paddingStart", "f", "([BI)V", "macOffset", "e", "(Lio/ktor/network/tls/TLSRecord;[BI)V", "a", "(Lio/ktor/network/tls/TLSRecord;)Lio/ktor/network/tls/TLSRecord;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/network/tls/CipherSuite;", "c", "[B", "Ljavax/crypto/Cipher;", "Ljavax/crypto/Cipher;", "sendCipher", "Ljavax/crypto/spec/SecretKeySpec;", "Ljavax/crypto/spec/SecretKeySpec;", "sendKey", "Ljavax/crypto/Mac;", "Ljavax/crypto/Mac;", "sendMac", "receiveCipher", "h", "receiveKey", "i", "receiveMac", "", "j", "J", "inputCounter", CampaignEx.JSON_KEY_AD_K, "outputCounter", "ktor-network-tls"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CBCCipher implements TLSCipher {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CipherSuite suite;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final byte[] keyMaterial;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Cipher sendCipher;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final SecretKeySpec sendKey;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Mac sendMac;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Cipher receiveCipher;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final SecretKeySpec receiveKey;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Mac receiveMac;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private long inputCounter;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private long outputCounter;

    public CBCCipher(CipherSuite suite, byte[] keyMaterial) throws NoSuchPaddingException, NoSuchAlgorithmException {
        Intrinsics.m151744j(suite, "suite");
        Intrinsics.m151744j(keyMaterial, "keyMaterial");
        this.suite = suite;
        this.keyMaterial = keyMaterial;
        Cipher cipher = Cipher.getInstance(suite.getJdkCipherName());
        Intrinsics.m151741g(cipher);
        this.sendCipher = cipher;
        this.sendKey = KeysKt.m147792b(keyMaterial, suite);
        Mac mac = Mac.getInstance(suite.getMacName());
        Intrinsics.m151741g(mac);
        this.sendMac = mac;
        Cipher cipher2 = Cipher.getInstance(suite.getJdkCipherName());
        Intrinsics.m151741g(cipher2);
        this.receiveCipher = cipher2;
        this.receiveKey = KeysKt.m147799i(keyMaterial, suite);
        Mac mac2 = Mac.getInstance(suite.getMacName());
        Intrinsics.m151741g(mac2);
        this.receiveMac = mac2;
    }

    /* JADX INFO: renamed from: d */
    private final byte[] m147960d(TLSRecord record, byte[] content) throws InvalidKeyException {
        this.sendMac.reset();
        this.sendMac.init(KeysKt.m147793c(this.keyMaterial, this.suite));
        byte[] bArr = new byte[13];
        CipherKt.m147968b(bArr, 0, this.outputCounter);
        bArr[8] = (byte) record.getType().getCode();
        bArr[9] = 3;
        bArr[10] = 3;
        CipherKt.m147969c(bArr, 11, (short) content.length);
        this.outputCounter++;
        this.sendMac.update(bArr);
        byte[] bArrDoFinal = this.sendMac.doFinal(content);
        Intrinsics.m151743i(bArrDoFinal, "sendMac.doFinal(content)");
        return bArrDoFinal;
    }

    /* JADX INFO: renamed from: e */
    private final void m147961e(TLSRecord record, byte[] content, int macOffset) throws TLSException, InvalidKeyException {
        this.receiveMac.reset();
        this.receiveMac.init(KeysKt.m147800j(this.keyMaterial, this.suite));
        byte[] bArr = new byte[13];
        CipherKt.m147968b(bArr, 0, this.inputCounter);
        bArr[8] = (byte) record.getType().getCode();
        bArr[9] = 3;
        bArr[10] = 3;
        CipherKt.m147969c(bArr, 11, (short) macOffset);
        this.inputCounter++;
        this.receiveMac.update(bArr);
        this.receiveMac.update(content, 0, macOffset);
        byte[] bArrDoFinal = this.receiveMac.doFinal();
        Intrinsics.m151741g(bArrDoFinal);
        if (!MessageDigest.isEqual(bArrDoFinal, ArraysKt.m150981i1(content, RangesKt.m151920u(macOffset, this.suite.getMacStrengthInBytes() + macOffset)))) {
            throw new TLSException("Failed to verify MAC content", null, 2, null);
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m147962f(byte[] content, int paddingStart) throws TLSException {
        int i3 = content[content.length - 1] & 255;
        int length = content.length;
        while (paddingStart < length) {
            int i4 = content[paddingStart] & 255;
            if (i3 != i4) {
                throw new TLSException("Padding invalid: expected " + i3 + ", actual " + i4, null, 2, null);
            }
            paddingStart++;
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m147963g(BytePacketBuilder bytePacketBuilder) throws InsufficientSpaceException {
        byte blockSize = (byte) (this.sendCipher.getBlockSize() - ((bytePacketBuilder.m148828s0() + 1) % this.sendCipher.getBlockSize()));
        int i3 = blockSize + 1;
        for (int i4 = 0; i4 < i3; i4++) {
            bytePacketBuilder.m148922K(blockSize);
        }
    }

    @Override // io.ktor.network.tls.cipher.TLSCipher
    /* JADX INFO: renamed from: a */
    public TLSRecord mo147964a(TLSRecord record) throws InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.m151744j(record, "record");
        this.sendCipher.init(1, this.sendKey, new IvParameterSpec(CryptoKt.m148084b(this.suite.getFixedIvLength())));
        byte[] bArrM148965d = StringsKt.m148965d(record.getPacket(), 0, 1, null);
        byte[] bArrM147960d = m147960d(record, bArrM148965d);
        BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, null);
        try {
            OutputKt.m148944d(bytePacketBuilder, bArrM148965d, 0, 0, 6, null);
            OutputKt.m148944d(bytePacketBuilder, bArrM147960d, 0, 0, 6, null);
            m147963g(bytePacketBuilder);
            return new TLSRecord(record.getType(), null, CipherUtilsKt.m147970a(bytePacketBuilder.m148827r0(), this.sendCipher, new Function1<BytePacketBuilder, Unit>() { // from class: io.ktor.network.tls.cipher.CBCCipher$encrypt$packet$1
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m147966b(BytePacketBuilder cipherLoop) {
                    Intrinsics.m151744j(cipherLoop, "$this$cipherLoop");
                    byte[] iv = this.f168961g.sendCipher.getIV();
                    Intrinsics.m151743i(iv, "sendCipher.iv");
                    OutputKt.m148944d(cipherLoop, iv, 0, 0, 6, null);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m147966b((BytePacketBuilder) obj);
                    return Unit.f175455a;
                }
            }), 2, null);
        } catch (Throwable th) {
            bytePacketBuilder.release();
            throw th;
        }
    }

    @Override // io.ktor.network.tls.cipher.TLSCipher
    /* JADX INFO: renamed from: b */
    public TLSRecord mo147965b(TLSRecord record) throws TLSException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.m151744j(record, "record");
        ByteReadPacket packet = record.getPacket();
        this.receiveCipher.init(2, this.receiveKey, new IvParameterSpec(StringsKt.m148963b(packet, this.suite.getFixedIvLength())));
        byte[] bArrM148965d = StringsKt.m148965d(CipherUtilsKt.m147971b(packet, this.receiveCipher, null, 2, null), 0, 1, null);
        int length = (bArrM148965d.length - (bArrM148965d[bArrM148965d.length - 1] & 255)) - 1;
        int macStrengthInBytes = length - this.suite.getMacStrengthInBytes();
        m147962f(bArrM148965d, length);
        m147961e(record, bArrM148965d, macStrengthInBytes);
        BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, null);
        try {
            OutputKt.m148942b(bytePacketBuilder, bArrM148965d, 0, macStrengthInBytes);
            return new TLSRecord(record.getType(), record.getVersion(), bytePacketBuilder.m148827r0());
        } catch (Throwable th) {
            bytePacketBuilder.release();
            throw th;
        }
    }
}
