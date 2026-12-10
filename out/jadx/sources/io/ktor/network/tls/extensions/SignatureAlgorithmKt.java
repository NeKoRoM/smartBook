package io.ktor.network.tls.extensions;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.network.tls.OID;
import io.ktor.network.tls.TLSException;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.InputPrimitivesKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u001a-\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t*\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\f\u001a\u0004\u0018\u00010\u0005*\u00020\bH\u0000¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u0011\u001a\u0004\u0018\u00010\u0005*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012\"\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\t8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"", "hashValue", "signValue", "", "oidValue", "Lio/ktor/network/tls/extensions/HashAndSign;", "a", "(BBLjava/lang/String;)Lio/ktor/network/tls/extensions/HashAndSign;", "Lio/ktor/utils/io/core/ByteReadPacket;", "", "e", "(Lio/ktor/utils/io/core/ByteReadPacket;)Ljava/util/List;", "f", "(Lio/ktor/utils/io/core/ByteReadPacket;)Lio/ktor/network/tls/extensions/HashAndSign;", "Lio/ktor/network/tls/extensions/HashAndSign$Companion;", "hash", "sign", "c", "(Lio/ktor/network/tls/extensions/HashAndSign$Companion;BB)Lio/ktor/network/tls/extensions/HashAndSign;", "Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/util/List;", "SupportedSignatureAlgorithms", "ktor-network-tls"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SignatureAlgorithmKt {

    /* JADX INFO: renamed from: a */
    private static final List f169036a;

    static {
        HashAlgorithm hashAlgorithm = HashAlgorithm.SHA384;
        SignatureAlgorithm signatureAlgorithm = SignatureAlgorithm.ECDSA;
        OID.Companion companion = OID.INSTANCE;
        HashAndSign hashAndSign = new HashAndSign(hashAlgorithm, signatureAlgorithm, companion.m147811b());
        HashAlgorithm hashAlgorithm2 = HashAlgorithm.SHA256;
        HashAndSign hashAndSign2 = new HashAndSign(hashAlgorithm2, signatureAlgorithm, companion.m147810a());
        HashAlgorithm hashAlgorithm3 = HashAlgorithm.SHA512;
        SignatureAlgorithm signatureAlgorithm2 = SignatureAlgorithm.RSA;
        f169036a = CollectionsKt.m151045q(hashAndSign, hashAndSign2, new HashAndSign(hashAlgorithm3, signatureAlgorithm2, companion.m147815f()), new HashAndSign(hashAlgorithm, signatureAlgorithm2, companion.m147814e()), new HashAndSign(hashAlgorithm2, signatureAlgorithm2, companion.m147813d()), new HashAndSign(HashAlgorithm.SHA1, signatureAlgorithm2, companion.m147812c()));
    }

    /* JADX INFO: renamed from: a */
    public static final HashAndSign m147999a(byte b3, byte b4, String str) throws TLSException {
        HashAlgorithm hashAlgorithmM147983a = HashAlgorithm.INSTANCE.m147983a(b3);
        SignatureAlgorithm signatureAlgorithmM147998a = SignatureAlgorithm.INSTANCE.m147998a(b4);
        if (signatureAlgorithmM147998a == null) {
            return null;
        }
        return new HashAndSign(hashAlgorithmM147983a, signatureAlgorithmM147998a, str != null ? new OID(str) : null);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ HashAndSign m148000b(byte b3, byte b4, String str, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            str = null;
        }
        return m147999a(b3, b4, str);
    }

    /* JADX INFO: renamed from: c */
    public static final HashAndSign m148001c(HashAndSign.Companion companion, byte b3, byte b4) {
        Object next;
        Intrinsics.m151744j(companion, "<this>");
        if (b4 == SignatureAlgorithm.ANON.getCode()) {
            throw new IllegalStateException("Anonymous signature not allowed.");
        }
        Iterator it = f169036a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            HashAndSign hashAndSign = (HashAndSign) next;
            if (hashAndSign.getHash().getCode() == b3 && hashAndSign.getSign().getCode() == b4) {
                break;
            }
        }
        HashAndSign hashAndSign2 = (HashAndSign) next;
        return hashAndSign2 == null ? m148000b(b3, b4, null, 4, null) : hashAndSign2;
    }

    /* JADX INFO: renamed from: d */
    public static final List m148002d() {
        return f169036a;
    }

    /* JADX INFO: renamed from: e */
    public static final List m148003e(ByteReadPacket byteReadPacket) throws TLSException {
        Intrinsics.m151744j(byteReadPacket, "<this>");
        int iM148912i = InputPrimitivesKt.m148912i(byteReadPacket) & 65535;
        ArrayList arrayList = new ArrayList();
        while (byteReadPacket.m148879Y() > 0) {
            HashAndSign hashAndSignM148004f = m148004f(byteReadPacket);
            if (hashAndSignM148004f != null) {
                arrayList.add(hashAndSignM148004f);
            }
        }
        if (((int) byteReadPacket.m148879Y()) == iM148912i) {
            return arrayList;
        }
        throw new TLSException("Invalid hash and sign packet size: expected " + iM148912i + ", actual " + arrayList.size(), null, 2, null);
    }

    /* JADX INFO: renamed from: f */
    public static final HashAndSign m148004f(ByteReadPacket byteReadPacket) {
        Intrinsics.m151744j(byteReadPacket, "<this>");
        return m148001c(HashAndSign.INSTANCE, byteReadPacket.readByte(), byteReadPacket.readByte());
    }
}
