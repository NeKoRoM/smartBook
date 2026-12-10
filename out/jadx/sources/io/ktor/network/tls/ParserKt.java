package io.ktor.network.tls;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import io.ktor.network.tls.extensions.NamedCurve;
import io.ktor.network.tls.extensions.TLSExtension;
import io.ktor.network.tls.extensions.TLSExtensionType;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.core.BytePacketBuilder;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.InputArraysKt;
import io.ktor.utils.p391io.core.InputPrimitivesKt;
import io.ktor.utils.p391io.core.OutputKt;
import io.ktor.utils.p391io.core.StringsKt;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.spec.ECPoint;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0017\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e*\u00020\u0004H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0015\u001a\u00020\u0014*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0018\u001a\u00020\u0017*\u00020\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0003\u001a\u0013\u0010\u0019\u001a\u00020\u0017*\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001b\u001a\u00020\u0012*\u00020\u0004H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0017\u0010\u001d\u001a\u00020\u0012*\u00020\u0000H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, m150671d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "Lio/ktor/network/tls/TLSRecord;", "g", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/core/ByteReadPacket;", "Lio/ktor/network/tls/TLSHandshake;", "f", "(Lio/ktor/utils/io/core/ByteReadPacket;)Lio/ktor/network/tls/TLSHandshake;", "Lio/ktor/network/tls/TLSServerHello;", "h", "(Lio/ktor/utils/io/core/ByteReadPacket;)Lio/ktor/network/tls/TLSServerHello;", "Lio/ktor/network/tls/extensions/NamedCurve;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/utils/io/core/ByteReadPacket;)Lio/ktor/network/tls/extensions/NamedCurve;", "", "Ljava/security/cert/Certificate;", "e", "(Lio/ktor/utils/io/core/ByteReadPacket;)Ljava/util/List;", "", "fieldSize", "Ljava/security/spec/ECPoint;", "c", "(Lio/ktor/utils/io/core/ByteReadPacket;I)Ljava/security/spec/ECPoint;", "Lio/ktor/network/tls/TLSVersion;", "j", "i", "(Lio/ktor/utils/io/core/ByteReadPacket;)Lio/ktor/network/tls/TLSVersion;", CampaignEx.JSON_KEY_AD_K, "(Lio/ktor/utils/io/core/ByteReadPacket;)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "ktor-network-tls"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ParserKt {

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f168712a;

        static {
            int[] iArr = new int[ServerKeyExchangeType.values().length];
            try {
                iArr[ServerKeyExchangeType.NamedCurve.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ServerKeyExchangeType.ExplicitPrime.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ServerKeyExchangeType.ExplicitChar.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f168712a = iArr;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final NamedCurve m147817b(ByteReadPacket byteReadPacket) throws TLSException {
        Intrinsics.m151744j(byteReadPacket, "<this>");
        int i3 = WhenMappings.f168712a[ServerKeyExchangeType.INSTANCE.m147850a(byteReadPacket.readByte() & 255).ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                throw new IllegalStateException("ExplicitPrime server key exchange type is not yet supported");
            }
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            throw new IllegalStateException("ExplicitChar server key exchange type is not yet supported");
        }
        NamedCurve namedCurveM147991a = NamedCurve.INSTANCE.m147991a(InputPrimitivesKt.m148912i(byteReadPacket));
        if (namedCurveM147991a != null) {
            return namedCurveM147991a;
        }
        throw new TLSException("Unknown EC id", null, 2, null);
    }

    /* JADX INFO: renamed from: c */
    public static final ECPoint m147818c(ByteReadPacket byteReadPacket, int i3) throws TLSException {
        Intrinsics.m151744j(byteReadPacket, "<this>");
        int i4 = byteReadPacket.readByte() & 255;
        if (byteReadPacket.readByte() != 4) {
            throw new TLSException("Point should be uncompressed", null, 2, null);
        }
        int i5 = (i4 - 1) / 2;
        if (((i3 + 7) >>> 3) == i5) {
            return new ECPoint(new BigInteger(1, StringsKt.m148963b(byteReadPacket, i5)), new BigInteger(1, StringsKt.m148963b(byteReadPacket, i5)));
        }
        throw new TLSException("Invalid point component length", null, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m147819d(ByteReadChannel byteReadChannel, Continuation continuation) {
        ParserKt$readShortCompatible$1 parserKt$readShortCompatible$1;
        int i3;
        if (continuation instanceof ParserKt$readShortCompatible$1) {
            parserKt$readShortCompatible$1 = (ParserKt$readShortCompatible$1) continuation;
            int i4 = parserKt$readShortCompatible$1.f168716o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                parserKt$readShortCompatible$1.f168716o = i4 - Integer.MIN_VALUE;
            } else {
                parserKt$readShortCompatible$1 = new ParserKt$readShortCompatible$1(continuation);
            }
        } else {
            parserKt$readShortCompatible$1 = new ParserKt$readShortCompatible$1(continuation);
        }
        Object objMo148474w = parserKt$readShortCompatible$1.f168715n;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = parserKt$readShortCompatible$1.f168716o;
        if (i5 != 0) {
            if (i5 == 1) {
                byteReadChannel = (ByteReadChannel) parserKt$readShortCompatible$1.f168713l;
                ResultKt.m150695b(objMo148474w);
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = parserKt$readShortCompatible$1.f168714m;
                ResultKt.m150695b(objMo148474w);
            }
            return Boxing.m151437e((i3 << 8) + (((Number) objMo148474w).byteValue() & 255));
        }
        ResultKt.m150695b(objMo148474w);
        parserKt$readShortCompatible$1.f168713l = byteReadChannel;
        parserKt$readShortCompatible$1.f168716o = 1;
        objMo148474w = byteReadChannel.mo148474w(parserKt$readShortCompatible$1);
        if (objMo148474w == objF) {
            return objF;
        }
        int iByteValue = ((Number) objMo148474w).byteValue() & 255;
        parserKt$readShortCompatible$1.f168713l = null;
        parserKt$readShortCompatible$1.f168714m = iByteValue;
        parserKt$readShortCompatible$1.f168716o = 2;
        Object objMo148474w2 = byteReadChannel.mo148474w(parserKt$readShortCompatible$1);
        if (objMo148474w2 == objF) {
            return objF;
        }
        objMo148474w = objMo148474w2;
        i3 = iByteValue;
        return Boxing.m151437e((i3 << 8) + (((Number) objMo148474w).byteValue() & 255));
    }

    /* JADX INFO: renamed from: e */
    public static final List m147820e(ByteReadPacket byteReadPacket) throws TLSException, CertificateException {
        Intrinsics.m151744j(byteReadPacket, "<this>");
        int iM147826k = m147826k(byteReadPacket);
        ArrayList arrayList = new ArrayList();
        CertificateFactory certificateFactory = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
        Intrinsics.m151741g(certificateFactory);
        int i3 = 0;
        while (i3 < iM147826k) {
            int iM147826k2 = m147826k(byteReadPacket);
            if (iM147826k2 > iM147826k - i3) {
                throw new TLSException("Certificate length is too big", null, 2, null);
            }
            if (iM147826k2 > byteReadPacket.m148879Y()) {
                throw new TLSException("Certificate length is too big", null, 2, null);
            }
            byte[] bArr = new byte[iM147826k2];
            InputArraysKt.m148901f(byteReadPacket, bArr, 0, 0, 6, null);
            i3 += iM147826k2 + 3;
            arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(bArr)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public static final TLSHandshake m147821f(ByteReadPacket byteReadPacket) {
        Intrinsics.m151744j(byteReadPacket, "<this>");
        TLSHandshake tLSHandshake = new TLSHandshake();
        int iM148908e = InputPrimitivesKt.m148908e(byteReadPacket);
        tLSHandshake.m147930d(TLSHandshakeType.INSTANCE.m147934a(iM148908e >>> 24));
        int i3 = iM148908e & 16777215;
        BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, null);
        try {
            OutputKt.m148944d(bytePacketBuilder, StringsKt.m148963b(byteReadPacket, i3), 0, 0, 6, null);
            tLSHandshake.m147929c(bytePacketBuilder.m148827r0());
            return tLSHandshake;
        } catch (Throwable th) {
            bytePacketBuilder.release();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00aa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x00d7, please report this as an issue */
    /* JADX INFO: renamed from: g */
    public static final Object m147822g(ByteReadChannel byteReadChannel, Continuation continuation) throws TLSException {
        ParserKt$readTLSRecord$1 parserKt$readTLSRecord$1;
        ByteReadChannel byteReadChannel2;
        TLSRecordType.Companion companion;
        TLSRecordType tLSRecordTypeM147943a;
        TLSVersion tLSVersion;
        Object objM147819d;
        TLSRecordType tLSRecordType;
        TLSVersion tLSVersion2;
        ByteReadChannel byteReadChannel3;
        int iIntValue;
        TLSRecordType tLSRecordType2;
        if (continuation instanceof ParserKt$readTLSRecord$1) {
            parserKt$readTLSRecord$1 = (ParserKt$readTLSRecord$1) continuation;
            int i3 = parserKt$readTLSRecord$1.f168721p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                parserKt$readTLSRecord$1.f168721p = i3 - Integer.MIN_VALUE;
            } else {
                parserKt$readTLSRecord$1 = new ParserKt$readTLSRecord$1(continuation);
            }
        } else {
            parserKt$readTLSRecord$1 = new ParserKt$readTLSRecord$1(continuation);
        }
        Object objM147825j = parserKt$readTLSRecord$1.f168720o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = parserKt$readTLSRecord$1.f168721p;
        if (i4 != 0) {
            if (i4 == 1) {
                companion = (TLSRecordType.Companion) parserKt$readTLSRecord$1.f168718m;
                byteReadChannel2 = (ByteReadChannel) parserKt$readTLSRecord$1.f168717l;
                ResultKt.m150695b(objM147825j);
            } else if (i4 == 2) {
                tLSRecordTypeM147943a = (TLSRecordType) parserKt$readTLSRecord$1.f168718m;
                byteReadChannel2 = (ByteReadChannel) parserKt$readTLSRecord$1.f168717l;
                ResultKt.m150695b(objM147825j);
                tLSVersion = (TLSVersion) objM147825j;
                parserKt$readTLSRecord$1.f168717l = byteReadChannel2;
                parserKt$readTLSRecord$1.f168718m = tLSRecordTypeM147943a;
                parserKt$readTLSRecord$1.f168719n = tLSVersion;
                parserKt$readTLSRecord$1.f168721p = 3;
                objM147819d = m147819d(byteReadChannel2, parserKt$readTLSRecord$1);
                if (objM147819d == objF) {
                    return objF;
                }
                ByteReadChannel byteReadChannel4 = byteReadChannel2;
                tLSRecordType = tLSRecordTypeM147943a;
                tLSVersion2 = tLSVersion;
                objM147825j = objM147819d;
                byteReadChannel3 = byteReadChannel4;
                iIntValue = ((Number) objM147825j).intValue() & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
                if (iIntValue > 18432) {
                    throw new TLSException("Illegal TLS frame size: " + iIntValue, null, 2, null);
                }
                parserKt$readTLSRecord$1.f168717l = tLSRecordType;
                parserKt$readTLSRecord$1.f168718m = tLSVersion2;
                parserKt$readTLSRecord$1.f168719n = null;
                parserKt$readTLSRecord$1.f168721p = 4;
                objM147825j = byteReadChannel3.mo148466q(iIntValue, parserKt$readTLSRecord$1);
                if (objM147825j == objF) {
                    return objF;
                }
                tLSRecordType2 = tLSRecordType;
            } else if (i4 == 3) {
                tLSVersion2 = (TLSVersion) parserKt$readTLSRecord$1.f168719n;
                tLSRecordType = (TLSRecordType) parserKt$readTLSRecord$1.f168718m;
                byteReadChannel3 = (ByteReadChannel) parserKt$readTLSRecord$1.f168717l;
                ResultKt.m150695b(objM147825j);
                iIntValue = ((Number) objM147825j).intValue() & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
                if (iIntValue > 18432) {
                    throw new TLSException("Illegal TLS frame size: " + iIntValue, null, 2, null);
                }
                parserKt$readTLSRecord$1.f168717l = tLSRecordType;
                parserKt$readTLSRecord$1.f168718m = tLSVersion2;
                parserKt$readTLSRecord$1.f168719n = null;
                parserKt$readTLSRecord$1.f168721p = 4;
                objM147825j = byteReadChannel3.mo148466q(iIntValue, parserKt$readTLSRecord$1);
                if (objM147825j == objF) {
                    return objF;
                }
                tLSRecordType2 = tLSRecordType;
            } else {
                if (i4 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                tLSVersion2 = (TLSVersion) parserKt$readTLSRecord$1.f168718m;
                tLSRecordType2 = (TLSRecordType) parserKt$readTLSRecord$1.f168717l;
                ResultKt.m150695b(objM147825j);
            }
            return new TLSRecord(tLSRecordType2, tLSVersion2, (ByteReadPacket) objM147825j);
        }
        ResultKt.m150695b(objM147825j);
        TLSRecordType.Companion companion2 = TLSRecordType.INSTANCE;
        parserKt$readTLSRecord$1.f168717l = byteReadChannel;
        parserKt$readTLSRecord$1.f168718m = companion2;
        parserKt$readTLSRecord$1.f168721p = 1;
        Object objMo148474w = byteReadChannel.mo148474w(parserKt$readTLSRecord$1);
        if (objMo148474w == objF) {
            return objF;
        }
        byteReadChannel2 = byteReadChannel;
        companion = companion2;
        objM147825j = objMo148474w;
        tLSRecordTypeM147943a = companion.m147943a(((Number) objM147825j).byteValue() & 255);
        parserKt$readTLSRecord$1.f168717l = byteReadChannel2;
        parserKt$readTLSRecord$1.f168718m = tLSRecordTypeM147943a;
        parserKt$readTLSRecord$1.f168721p = 2;
        objM147825j = m147825j(byteReadChannel2, parserKt$readTLSRecord$1);
        if (objM147825j == objF) {
            return objF;
        }
        tLSVersion = (TLSVersion) objM147825j;
        parserKt$readTLSRecord$1.f168717l = byteReadChannel2;
        parserKt$readTLSRecord$1.f168718m = tLSRecordTypeM147943a;
        parserKt$readTLSRecord$1.f168719n = tLSVersion;
        parserKt$readTLSRecord$1.f168721p = 3;
        objM147819d = m147819d(byteReadChannel2, parserKt$readTLSRecord$1);
        if (objM147819d == objF) {
            return objF;
        }
        ByteReadChannel byteReadChannel5 = byteReadChannel2;
        tLSRecordType = tLSRecordTypeM147943a;
        tLSVersion2 = tLSVersion;
        objM147825j = objM147819d;
        byteReadChannel3 = byteReadChannel5;
        iIntValue = ((Number) objM147825j).intValue() & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        if (iIntValue > 18432) {
            throw new TLSException("Illegal TLS frame size: " + iIntValue, null, 2, null);
        }
        parserKt$readTLSRecord$1.f168717l = tLSRecordType;
        parserKt$readTLSRecord$1.f168718m = tLSVersion2;
        parserKt$readTLSRecord$1.f168719n = null;
        parserKt$readTLSRecord$1.f168721p = 4;
        objM147825j = byteReadChannel3.mo148466q(iIntValue, parserKt$readTLSRecord$1);
        if (objM147825j == objF) {
            return objF;
        }
        tLSRecordType2 = tLSRecordType;
        return new TLSRecord(tLSRecordType2, tLSVersion2, (ByteReadPacket) objM147825j);
    }

    /* JADX INFO: renamed from: h */
    public static final TLSServerHello m147823h(ByteReadPacket byteReadPacket) throws Throwable {
        BytePacketBuilder bytePacketBuilder;
        Intrinsics.m151744j(byteReadPacket, "<this>");
        TLSVersion tLSVersionM147824i = m147824i(byteReadPacket);
        byte[] bArr = new byte[32];
        InputArraysKt.m148901f(byteReadPacket, bArr, 0, 0, 6, null);
        int i3 = byteReadPacket.readByte() & 255;
        if (i3 > 32) {
            throw new TLSException("sessionId length limit of 32 bytes exceeded: " + i3 + " specified", null, 2, null);
        }
        byte[] bArr2 = new byte[32];
        InputArraysKt.m148900e(byteReadPacket, bArr2, 0, i3);
        short sM148912i = InputPrimitivesKt.m148912i(byteReadPacket);
        short s2 = (short) (byteReadPacket.readByte() & 255);
        if (s2 != 0) {
            throw new TLSException("Unsupported TLS compression method " + ((int) s2) + " (only null 0 compression method is supported)", null, 2, null);
        }
        if (((int) byteReadPacket.m148879Y()) == 0) {
            return new TLSServerHello(tLSVersionM147824i, bArr, bArr2, sM148912i, s2, null, 32, null);
        }
        int iM148912i = InputPrimitivesKt.m148912i(byteReadPacket) & 65535;
        if (((int) byteReadPacket.m148879Y()) != iM148912i) {
            throw new TLSException("Invalid extensions size: requested " + iM148912i + ", available " + byteReadPacket.m148879Y(), null, 2, null);
        }
        ArrayList arrayList = new ArrayList();
        while (byteReadPacket.m148879Y() > 0) {
            int iM148912i2 = InputPrimitivesKt.m148912i(byteReadPacket) & 65535;
            int iM148912i3 = InputPrimitivesKt.m148912i(byteReadPacket) & 65535;
            TLSExtensionType tLSExtensionTypeM148009a = TLSExtensionType.INSTANCE.m148009a(iM148912i2);
            BytePacketBuilder bytePacketBuilder2 = new BytePacketBuilder(null, 1, null);
            try {
                bytePacketBuilder = bytePacketBuilder2;
                try {
                    OutputKt.m148944d(bytePacketBuilder2, StringsKt.m148963b(byteReadPacket, iM148912i3), 0, 0, 6, null);
                    arrayList.add(new TLSExtension(tLSExtensionTypeM148009a, iM148912i3, bytePacketBuilder.m148827r0()));
                } catch (Throwable th) {
                    th = th;
                    bytePacketBuilder.release();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                bytePacketBuilder = bytePacketBuilder2;
            }
        }
        return new TLSServerHello(tLSVersionM147824i, bArr, bArr2, sM148912i, s2, arrayList);
    }

    /* JADX INFO: renamed from: i */
    private static final TLSVersion m147824i(ByteReadPacket byteReadPacket) {
        return TLSVersion.INSTANCE.m147956a(InputPrimitivesKt.m148912i(byteReadPacket) & 65535);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public static final Object m147825j(ByteReadChannel byteReadChannel, Continuation continuation) {
        ParserKt$readTLSVersion$1 parserKt$readTLSVersion$1;
        TLSVersion.Companion companion;
        if (continuation instanceof ParserKt$readTLSVersion$1) {
            parserKt$readTLSVersion$1 = (ParserKt$readTLSVersion$1) continuation;
            int i3 = parserKt$readTLSVersion$1.f168724n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                parserKt$readTLSVersion$1.f168724n = i3 - Integer.MIN_VALUE;
            } else {
                parserKt$readTLSVersion$1 = new ParserKt$readTLSVersion$1(continuation);
            }
        } else {
            parserKt$readTLSVersion$1 = new ParserKt$readTLSVersion$1(continuation);
        }
        Object obj = parserKt$readTLSVersion$1.f168723m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = parserKt$readTLSVersion$1.f168724n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            TLSVersion.Companion companion2 = TLSVersion.INSTANCE;
            parserKt$readTLSVersion$1.f168722l = companion2;
            parserKt$readTLSVersion$1.f168724n = 1;
            Object objM147819d = m147819d(byteReadChannel, parserKt$readTLSVersion$1);
            if (objM147819d == objF) {
                return objF;
            }
            obj = objM147819d;
            companion = companion2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = (TLSVersion.Companion) parserKt$readTLSVersion$1.f168722l;
            ResultKt.m150695b(obj);
        }
        return companion.m147956a(((Number) obj).intValue() & Settings.DEFAULT_INITIAL_WINDOW_SIZE);
    }

    /* JADX INFO: renamed from: k */
    public static final int m147826k(ByteReadPacket byteReadPacket) {
        Intrinsics.m151744j(byteReadPacket, "<this>");
        return (InputPrimitivesKt.m148912i(byteReadPacket) & 65535) | ((byteReadPacket.readByte() & 255) << 16);
    }
}
