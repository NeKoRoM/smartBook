package io.ktor.network.tls.cipher;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.network.tls.CipherSuite;
import io.ktor.network.tls.KeysKt;
import io.ktor.network.tls.TLSRecordType;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a?\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\r\u001a?\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lio/ktor/network/tls/CipherSuite;", "suite", "", "keyMaterial", "Lio/ktor/network/tls/TLSRecordType;", "recordType", "", "recordLength", "", "recordIv", "recordId", "Ljavax/crypto/Cipher;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/network/tls/CipherSuite;[BLio/ktor/network/tls/TLSRecordType;IJJ)Ljavax/crypto/Cipher;", "c", "ktor-network-tls"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class GCMCipherKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Cipher m147976c(CipherSuite cipherSuite, byte[] bArr, TLSRecordType tLSRecordType, int i3, long j3, long j4) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance(cipherSuite.getJdkCipherName());
        Intrinsics.m151741g(cipher);
        SecretKeySpec secretKeySpecM147799i = KeysKt.m147799i(bArr, cipherSuite);
        byte[] bArrCopyOf = Arrays.copyOf(KeysKt.m147798h(bArr, cipherSuite), cipherSuite.getIvLength());
        Intrinsics.m151743i(bArrCopyOf, "copyOf(this, newSize)");
        CipherKt.m147968b(bArrCopyOf, cipherSuite.getFixedIvLength(), j3);
        cipher.init(2, secretKeySpecM147799i, new GCMParameterSpec(cipherSuite.getCipherTagSizeInBytes() * 8, bArrCopyOf));
        int ivLength = (i3 - (cipherSuite.getIvLength() - cipherSuite.getFixedIvLength())) - cipherSuite.getCipherTagSizeInBytes();
        if (ivLength >= 65536) {
            throw new IllegalStateException(("Content size should fit in 2 bytes, actual: " + ivLength).toString());
        }
        byte[] bArr2 = new byte[13];
        CipherKt.m147968b(bArr2, 0, j4);
        bArr2[8] = (byte) tLSRecordType.getCode();
        bArr2[9] = 3;
        bArr2[10] = 3;
        CipherKt.m147969c(bArr2, 11, (short) ivLength);
        cipher.updateAAD(bArr2);
        return cipher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Cipher m147977d(CipherSuite cipherSuite, byte[] bArr, TLSRecordType tLSRecordType, int i3, long j3, long j4) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance(cipherSuite.getJdkCipherName());
        Intrinsics.m151741g(cipher);
        SecretKeySpec secretKeySpecM147792b = KeysKt.m147792b(bArr, cipherSuite);
        byte[] bArrCopyOf = Arrays.copyOf(KeysKt.m147791a(bArr, cipherSuite), cipherSuite.getIvLength());
        Intrinsics.m151743i(bArrCopyOf, "copyOf(this, newSize)");
        CipherKt.m147968b(bArrCopyOf, cipherSuite.getFixedIvLength(), j3);
        cipher.init(1, secretKeySpecM147792b, new GCMParameterSpec(cipherSuite.getCipherTagSizeInBytes() * 8, bArrCopyOf));
        byte[] bArr2 = new byte[13];
        CipherKt.m147968b(bArr2, 0, j4);
        bArr2[8] = (byte) tLSRecordType.getCode();
        bArr2[9] = 3;
        bArr2[10] = 3;
        CipherKt.m147969c(bArr2, 11, (short) i3);
        cipher.updateAAD(bArr2);
        return cipher;
    }
}
