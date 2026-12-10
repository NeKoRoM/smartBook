package io.ktor.network.tls;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.network.tls.extensions.HashAndSign;
import io.ktor.network.tls.extensions.NamedCurve;
import io.ktor.network.tls.extensions.SignatureAlgorithmKt;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.InputPrimitivesKt;
import io.ktor.utils.p391io.core.StringsKt;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import javax.security.auth.x500.X500Principal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Ljava/security/SecureRandom;", "", "c", "(Ljava/security/SecureRandom;)[B", "Lio/ktor/network/tls/extensions/NamedCurve;", "curve", "Ljava/security/spec/ECPoint;", "serverPoint", "Lio/ktor/network/tls/EncryptionInfo;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/network/tls/extensions/NamedCurve;Ljava/security/spec/ECPoint;)Lio/ktor/network/tls/EncryptionInfo;", "Lio/ktor/utils/io/core/ByteReadPacket;", "packet", "Lio/ktor/network/tls/CertificateInfo;", "e", "(Lio/ktor/utils/io/core/ByteReadPacket;)Lio/ktor/network/tls/CertificateInfo;", "ktor-network-tls"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TLSClientHandshakeKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final byte[] m147901c(SecureRandom secureRandom) {
        byte[] bArr = new byte[32];
        secureRandom.nextBytes(bArr);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        bArr[0] = (byte) (jCurrentTimeMillis >> 24);
        bArr[1] = (byte) (jCurrentTimeMillis >> 16);
        bArr[2] = (byte) (jCurrentTimeMillis >> 8);
        bArr[3] = (byte) jCurrentTimeMillis;
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final EncryptionInfo m147902d(NamedCurve namedCurve, ECPoint eCPoint) throws InvalidKeySpecException, NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC");
        Intrinsics.m151741g(keyPairGenerator);
        keyPairGenerator.initialize(new ECGenParameterSpec(namedCurve.name()));
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        Intrinsics.m151741g(keyPairGenerateKeyPair);
        PublicKey publicKey = keyPairGenerateKeyPair.getPublic();
        Intrinsics.m151742h(publicKey, "null cannot be cast to non-null type java.security.interfaces.ECPublicKey");
        KeyFactory keyFactory = KeyFactory.getInstance("EC");
        Intrinsics.m151741g(keyFactory);
        ECParameterSpec params = ((ECPublicKey) publicKey).getParams();
        Intrinsics.m151741g(params);
        PublicKey publicKeyGeneratePublic = keyFactory.generatePublic(new ECPublicKeySpec(eCPoint, params));
        Intrinsics.m151741g(publicKeyGeneratePublic);
        PublicKey publicKey2 = keyPairGenerateKeyPair.getPublic();
        Intrinsics.m151743i(publicKey2, "clientKeys.public");
        PrivateKey privateKey = keyPairGenerateKeyPair.getPrivate();
        Intrinsics.m151743i(privateKey, "clientKeys.private");
        return new EncryptionInfo(publicKeyGeneratePublic, publicKey2, privateKey);
    }

    /* JADX INFO: renamed from: e */
    public static final CertificateInfo m147903e(ByteReadPacket packet) {
        Intrinsics.m151744j(packet, "packet");
        byte[] bArrM148963b = StringsKt.m148963b(packet, packet.readByte() & 255);
        int iM148912i = InputPrimitivesKt.m148912i(packet) & 65535;
        ArrayList arrayList = new ArrayList();
        int i3 = iM148912i / 2;
        for (int i4 = 0; i4 < i3; i4++) {
            HashAndSign hashAndSignM148001c = SignatureAlgorithmKt.m148001c(HashAndSign.INSTANCE, packet.readByte(), packet.readByte());
            if (hashAndSignM148001c != null) {
                arrayList.add(hashAndSignM148001c);
            }
        }
        int iM148912i2 = InputPrimitivesKt.m148912i(packet) & 65535;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i5 = 0;
        while (i5 < iM148912i2) {
            int iM148912i3 = InputPrimitivesKt.m148912i(packet) & 65535;
            i5 += iM148912i3 + 2;
            linkedHashSet.add(new X500Principal(StringsKt.m148963b(packet, iM148912i3)));
        }
        Object[] array = arrayList.toArray(new HashAndSign[0]);
        Intrinsics.m151742h(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        CertificateInfo certificateInfo = new CertificateInfo(bArrM148963b, (HashAndSign[]) array, linkedHashSet);
        if (packet.m148892w()) {
            return certificateInfo;
        }
        throw new IllegalStateException("Check failed.");
    }
}
