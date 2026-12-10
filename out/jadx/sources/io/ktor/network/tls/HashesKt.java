package io.ktor.network.tls;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a1\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a1\u0010\f\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Ljavax/crypto/SecretKey;", "secret", "", "label", "seed", "", "requiredLength", "a", "(Ljavax/crypto/SecretKey;[B[BI)[B", "Ljavax/crypto/Mac;", "mac", "secretKey", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([BLjavax/crypto/Mac;Ljavax/crypto/SecretKey;I)[B", "ktor-network-tls"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HashesKt {
    /* JADX INFO: renamed from: a */
    public static final byte[] m147789a(SecretKey secret, byte[] label, byte[] seed, int i3) throws NoSuchAlgorithmException {
        Intrinsics.m151744j(secret, "secret");
        Intrinsics.m151744j(label, "label");
        Intrinsics.m151744j(seed, "seed");
        byte[] bArrD = ArraysKt.m150849D(label, seed);
        Mac mac = Mac.getInstance(secret.getAlgorithm());
        Intrinsics.m151743i(mac, "getInstance(secret.algorithm)");
        return m147790b(bArrD, mac, secret, i3);
    }

    /* JADX INFO: renamed from: b */
    private static final byte[] m147790b(byte[] bArr, Mac mac, SecretKey secretKey, int i3) throws InvalidKeyException {
        if (i3 < 12) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        byte[] bArrD = new byte[0];
        byte[] bArrDoFinal = bArr;
        while (bArrD.length < i3) {
            mac.reset();
            mac.init(secretKey);
            mac.update(bArrDoFinal);
            bArrDoFinal = mac.doFinal();
            Intrinsics.m151743i(bArrDoFinal, "mac.doFinal()");
            mac.reset();
            mac.init(secretKey);
            mac.update(bArrDoFinal);
            mac.update(bArr);
            byte[] bArrDoFinal2 = mac.doFinal();
            Intrinsics.m151743i(bArrDoFinal2, "mac.doFinal()");
            bArrD = ArraysKt.m150849D(bArrD, bArrDoFinal2);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArrD, i3);
        Intrinsics.m151743i(bArrCopyOf, "copyOf(this, newSize)");
        return bArrCopyOf;
    }
}
