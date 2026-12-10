package io.ktor.network.tls;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridge;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import io.ktor.network.tls.extensions.SignatureAlgorithmKt;
import io.ktor.network.tls.extensions.TLSExtension;
import io.ktor.network.tls.extensions.TLSExtensionType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010$\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u000f\u0010#R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020%0\n8\u0006¢\u0006\f\n\u0004\b&\u0010\u001d\u001a\u0004\b\u0013\u0010\u001f¨\u0006("}, m150671d2 = {"Lio/ktor/network/tls/TLSServerHello;", "", "Lio/ktor/network/tls/TLSVersion;", "version", "", "serverSeed", JsonStorageKeyNames.SESSION_ID_KEY, "", "suite", "compressionMethod", "", "Lio/ktor/network/tls/extensions/TLSExtension;", "extensions", "<init>", "(Lio/ktor/network/tls/TLSVersion;[B[BSSLjava/util/List;)V", "a", "Lio/ktor/network/tls/TLSVersion;", MobileAdsBridge.versionMethodName, "()Lio/ktor/network/tls/TLSVersion;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[B", "c", "()[B", "getSessionId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "S", "getCompressionMethod", "()S", "e", "Ljava/util/List;", "getExtensions", "()Ljava/util/List;", "Lio/ktor/network/tls/CipherSuite;", "f", "Lio/ktor/network/tls/CipherSuite;", "()Lio/ktor/network/tls/CipherSuite;", "cipherSuite", "Lio/ktor/network/tls/extensions/HashAndSign;", "g", "hashAndSignAlgorithms", "ktor-network-tls"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TLSServerHello {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TLSVersion version;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final byte[] serverSeed;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final byte[] sessionId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final short compressionMethod;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final List extensions;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final CipherSuite cipherSuite;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final List hashAndSignAlgorithms;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f168917a;

        static {
            int[] iArr = new int[TLSExtensionType.values().length];
            try {
                iArr[TLSExtensionType.SIGNATURE_ALGORITHMS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f168917a = iArr;
        }
    }

    public TLSServerHello(TLSVersion version, byte[] serverSeed, byte[] sessionId, short s2, short s3, List extensions) {
        Object next;
        Intrinsics.m151744j(version, "version");
        Intrinsics.m151744j(serverSeed, "serverSeed");
        Intrinsics.m151744j(sessionId, "sessionId");
        Intrinsics.m151744j(extensions, "extensions");
        this.version = version;
        this.serverSeed = serverSeed;
        this.sessionId = sessionId;
        this.compressionMethod = s3;
        this.extensions = extensions;
        Iterator it = CIOCipherSuites.f168639a.m147753a().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((CipherSuite) next).getCode() != s2);
        CipherSuite cipherSuite = (CipherSuite) next;
        if (cipherSuite == null) {
            throw new IllegalStateException(("Server cipher suite is not supported: " + ((int) s2)).toString());
        }
        this.cipherSuite = cipherSuite;
        ArrayList arrayList = new ArrayList();
        for (TLSExtension tLSExtension : this.extensions) {
            if (WhenMappings.f168917a[tLSExtension.getType().ordinal()] == 1) {
                CollectionsKt.m151060E(arrayList, SignatureAlgorithmKt.m148003e(tLSExtension.getPacket()));
            }
        }
        this.hashAndSignAlgorithms = arrayList;
    }

    public /* synthetic */ TLSServerHello(TLSVersion tLSVersion, byte[] bArr, byte[] bArr2, short s2, short s3, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(tLSVersion, bArr, bArr2, s2, s3, (i3 & 32) != 0 ? CollectionsKt.m151042n() : list);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CipherSuite getCipherSuite() {
        return this.cipherSuite;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getHashAndSignAlgorithms() {
        return this.hashAndSignAlgorithms;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final byte[] getServerSeed() {
        return this.serverSeed;
    }
}
