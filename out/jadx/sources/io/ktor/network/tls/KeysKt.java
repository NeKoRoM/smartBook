package io.ktor.network.tls;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.UnityAdsConstants;
import java.nio.charset.Charset;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u001b\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\b\u0010\u0005\u001a\u001b\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000b\u0010\n\u001a7\u0010\u0013\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a'\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001b\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001a\"\u0014\u0010\u001c\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001a\"\u001a\u0010\u001f\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001d\u0010\u001e\"\u001a\u0010!\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b \u0010\u001e¨\u0006\""}, m150671d2 = {"", "Lio/ktor/network/tls/CipherSuite;", "suite", "Ljavax/crypto/spec/SecretKeySpec;", "c", "([BLio/ktor/network/tls/CipherSuite;)Ljavax/crypto/spec/SecretKeySpec;", "j", "i", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "([BLio/ktor/network/tls/CipherSuite;)[B", "h", "Ljavax/crypto/SecretKey;", "masterSecret", "seed", "", "keySize", "macSize", "ivSize", "f", "(Ljavax/crypto/SecretKey;[BIII)[B", "preMasterSecret", "clientRandom", "serverRandom", "g", "(Ljavax/crypto/SecretKey;[B[B)Ljavax/crypto/spec/SecretKeySpec;", "[B", "MASTER_SECRET_LABEL", "KEY_EXPANSION_LABEL", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()[B", "CLIENT_FINISHED_LABEL", "e", "SERVER_FINISHED_LABEL", "ktor-network-tls"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class KeysKt {

    /* JADX INFO: renamed from: a */
    private static final byte[] f168684a;

    /* JADX INFO: renamed from: b */
    private static final byte[] f168685b;

    /* JADX INFO: renamed from: c */
    private static final byte[] f168686c;

    /* JADX INFO: renamed from: d */
    private static final byte[] f168687d;

    static {
        Charset charset = Charsets.UTF_8;
        byte[] bytes = "master secret".getBytes(charset);
        Intrinsics.m151743i(bytes, "this as java.lang.String).getBytes(charset)");
        f168684a = bytes;
        byte[] bytes2 = "key expansion".getBytes(charset);
        Intrinsics.m151743i(bytes2, "this as java.lang.String).getBytes(charset)");
        f168685b = bytes2;
        byte[] bytes3 = "client finished".getBytes(charset);
        Intrinsics.m151743i(bytes3, "this as java.lang.String).getBytes(charset)");
        f168686c = bytes3;
        byte[] bytes4 = "server finished".getBytes(charset);
        Intrinsics.m151743i(bytes4, "this as java.lang.String).getBytes(charset)");
        f168687d = bytes4;
    }

    /* JADX INFO: renamed from: a */
    public static final byte[] m147791a(byte[] bArr, CipherSuite suite) {
        Intrinsics.m151744j(bArr, "<this>");
        Intrinsics.m151744j(suite, "suite");
        return ArraysKt.m150883t(bArr, (suite.getMacStrengthInBytes() * 2) + (suite.getKeyStrengthInBytes() * 2), (suite.getMacStrengthInBytes() * 2) + (suite.getKeyStrengthInBytes() * 2) + suite.getFixedIvLength());
    }

    /* JADX INFO: renamed from: b */
    public static final SecretKeySpec m147792b(byte[] bArr, CipherSuite suite) {
        Intrinsics.m151744j(bArr, "<this>");
        Intrinsics.m151744j(suite, "suite");
        return new SecretKeySpec(bArr, suite.getMacStrengthInBytes() * 2, suite.getKeyStrengthInBytes(), StringsKt.m158032i1(suite.getJdkCipherName(), UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, null, 2, null));
    }

    /* JADX INFO: renamed from: c */
    public static final SecretKeySpec m147793c(byte[] bArr, CipherSuite suite) {
        Intrinsics.m151744j(bArr, "<this>");
        Intrinsics.m151744j(suite, "suite");
        return new SecretKeySpec(bArr, 0, suite.getMacStrengthInBytes(), suite.getHash().getMacName());
    }

    /* JADX INFO: renamed from: d */
    public static final byte[] m147794d() {
        return f168686c;
    }

    /* JADX INFO: renamed from: e */
    public static final byte[] m147795e() {
        return f168687d;
    }

    /* JADX INFO: renamed from: f */
    public static final byte[] m147796f(SecretKey masterSecret, byte[] seed, int i3, int i4, int i5) {
        Intrinsics.m151744j(masterSecret, "masterSecret");
        Intrinsics.m151744j(seed, "seed");
        return HashesKt.m147789a(masterSecret, f168685b, seed, (i4 * 2) + (i3 * 2) + (i5 * 2));
    }

    /* JADX INFO: renamed from: g */
    public static final SecretKeySpec m147797g(SecretKey preMasterSecret, byte[] clientRandom, byte[] serverRandom) {
        Intrinsics.m151744j(preMasterSecret, "preMasterSecret");
        Intrinsics.m151744j(clientRandom, "clientRandom");
        Intrinsics.m151744j(serverRandom, "serverRandom");
        return new SecretKeySpec(HashesKt.m147789a(preMasterSecret, f168684a, ArraysKt.m150849D(clientRandom, serverRandom), 48), preMasterSecret.getAlgorithm());
    }

    /* JADX INFO: renamed from: h */
    public static final byte[] m147798h(byte[] bArr, CipherSuite suite) {
        Intrinsics.m151744j(bArr, "<this>");
        Intrinsics.m151744j(suite, "suite");
        return ArraysKt.m150883t(bArr, (suite.getMacStrengthInBytes() * 2) + (suite.getKeyStrengthInBytes() * 2) + suite.getFixedIvLength(), (suite.getMacStrengthInBytes() * 2) + (suite.getKeyStrengthInBytes() * 2) + (suite.getFixedIvLength() * 2));
    }

    /* JADX INFO: renamed from: i */
    public static final SecretKeySpec m147799i(byte[] bArr, CipherSuite suite) {
        Intrinsics.m151744j(bArr, "<this>");
        Intrinsics.m151744j(suite, "suite");
        return new SecretKeySpec(bArr, (suite.getMacStrengthInBytes() * 2) + suite.getKeyStrengthInBytes(), suite.getKeyStrengthInBytes(), StringsKt.m158032i1(suite.getJdkCipherName(), UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, null, 2, null));
    }

    /* JADX INFO: renamed from: j */
    public static final SecretKeySpec m147800j(byte[] bArr, CipherSuite suite) {
        Intrinsics.m151744j(bArr, "<this>");
        Intrinsics.m151744j(suite, "suite");
        return new SecretKeySpec(bArr, suite.getMacStrengthInBytes(), suite.getMacStrengthInBytes(), suite.getHash().getMacName());
    }
}
