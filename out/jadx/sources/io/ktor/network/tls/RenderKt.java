package io.ktor.network.tls;

import com.json.C13327bj;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import io.ktor.network.tls.extensions.HashAndSign;
import io.ktor.network.tls.extensions.NamedCurve;
import io.ktor.network.tls.extensions.NamedCurvesKt;
import io.ktor.network.tls.extensions.PointFormat;
import io.ktor.network.tls.extensions.PointFormatKt;
import io.ktor.network.tls.extensions.SignatureAlgorithmKt;
import io.ktor.network.tls.extensions.TLSExtensionType;
import io.ktor.utils.p391io.ByteWriteChannel;
import io.ktor.utils.p391io.core.BytePacketBuilder;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.InsufficientSpaceException;
import io.ktor.utils.p391io.core.OutputKt;
import io.ktor.utils.p391io.core.OutputPrimitivesKt;
import io.ktor.utils.p391io.core.StringsKt;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\u000b\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001aE\u0010\u0017\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a!\u0010\u001c\u001a\u00020\u0003*\u00020\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a+\u0010\"\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0013\u001a\u00020!H\u0000¢\u0006\u0004\b\"\u0010#\u001a\u001f\u0010(\u001a\u00020'2\u0006\u0010$\u001a\u00020\u00122\u0006\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\b(\u0010)\u001a)\u0010+\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u00122\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b+\u0010,\u001a\u001b\u0010.\u001a\u00020\u0003*\u00020\u00062\u0006\u0010-\u001a\u00020\u001fH\u0000¢\u0006\u0004\b.\u0010/\u001a#\u00103\u001a\u00020\u0003*\u00020\u00062\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\tH\u0000¢\u0006\u0004\b3\u00104\u001a\u001f\u00107\u001a\u00020'2\u000e\b\u0002\u00106\u001a\b\u0012\u0004\u0012\u0002050\u000fH\u0002¢\u0006\u0004\b7\u00108\u001a\u0017\u0010:\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015H\u0002¢\u0006\u0004\b:\u0010;\u001a\u001f\u0010>\u001a\u00020'2\u000e\b\u0002\u0010=\u001a\b\u0012\u0004\u0012\u00020<0\u000fH\u0002¢\u0006\u0004\b>\u00108\u001a\u001f\u0010A\u001a\u00020'2\u000e\b\u0002\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u000fH\u0002¢\u0006\u0004\bA\u00108\u001a#\u0010C\u001a\u00020\u0003*\u00020\u00062\u0006\u0010B\u001a\u00020\u00122\u0006\u00102\u001a\u00020\tH\u0002¢\u0006\u0004\bC\u0010D\u001a\u001b\u0010F\u001a\u00020\u0003*\u00020\u00062\u0006\u0010E\u001a\u00020\tH\u0002¢\u0006\u0004\bF\u0010G\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006H"}, m150671d2 = {"Lio/ktor/utils/io/ByteWriteChannel;", "Lio/ktor/network/tls/TLSRecord;", "record", "", C13832nb.f102296q, "(Lio/ktor/utils/io/ByteWriteChannel;Lio/ktor/network/tls/TLSRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/core/BytePacketBuilder;", "Lio/ktor/network/tls/TLSHandshakeType;", "type", "", "length", CampaignEx.JSON_KEY_AD_Q, "(Lio/ktor/utils/io/core/BytePacketBuilder;Lio/ktor/network/tls/TLSHandshakeType;I)V", "Lio/ktor/network/tls/TLSVersion;", "version", "", "Lio/ktor/network/tls/CipherSuite;", "suites", "", "random", JsonStorageKeyNames.SESSION_ID_KEY, "", "serverName", TtmlNode.TAG_P, "(Lio/ktor/utils/io/core/BytePacketBuilder;Lio/ktor/network/tls/TLSVersion;Ljava/util/List;[B[BLjava/lang/String;)V", "", "Ljava/security/cert/X509Certificate;", "certificates", "o", "(Lio/ktor/utils/io/core/BytePacketBuilder;[Ljava/security/cert/X509Certificate;)V", "preSecret", "Ljava/security/PublicKey;", "publicKey", "Ljava/security/SecureRandom;", "l", "(Lio/ktor/utils/io/core/BytePacketBuilder;[BLjava/security/PublicKey;Ljava/security/SecureRandom;)V", "digest", "Ljavax/crypto/SecretKey;", "secretKey", "Lio/ktor/utils/io/core/ByteReadPacket;", "h", "([BLjavax/crypto/SecretKey;)Lio/ktor/utils/io/core/ByteReadPacket;", "handshakeHash", "i", "([BLjavax/crypto/SecretKey;I)[B", C14170v8.h.f104159W, "m", "(Lio/ktor/utils/io/core/BytePacketBuilder;Ljava/security/PublicKey;)V", "Ljava/security/spec/ECPoint;", "point", "fieldSize", CampaignEx.JSON_KEY_AD_K, "(Lio/ktor/utils/io/core/BytePacketBuilder;Ljava/security/spec/ECPoint;I)V", "Lio/ktor/network/tls/extensions/HashAndSign;", "algorithms", "f", "(Ljava/util/List;)Lio/ktor/utils/io/core/ByteReadPacket;", "name", "e", "(Ljava/lang/String;)Lio/ktor/utils/io/core/ByteReadPacket;", "Lio/ktor/network/tls/extensions/NamedCurve;", "curves", "a", "Lio/ktor/network/tls/extensions/PointFormat;", "formats", "c", "src", "j", "(Lio/ktor/utils/io/core/BytePacketBuilder;[BI)V", "value", "r", "(Lio/ktor/utils/io/core/BytePacketBuilder;I)V", "ktor-network-tls"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class RenderKt {
    /* JADX INFO: renamed from: a */
    private static final ByteReadPacket m147827a(List list) {
        BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, null);
        try {
            if (list.size() > 16382) {
                throw new IllegalArgumentException("Too many named curves provided: at most 16382 could be provided");
            }
            OutputPrimitivesKt.m148953g(bytePacketBuilder, TLSExtensionType.ELLIPTIC_CURVES.getCode());
            int size = list.size() * 2;
            OutputPrimitivesKt.m148953g(bytePacketBuilder, (short) (size + 2));
            OutputPrimitivesKt.m148953g(bytePacketBuilder, (short) size);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                OutputPrimitivesKt.m148953g(bytePacketBuilder, ((NamedCurve) it.next()).getCode());
            }
            return bytePacketBuilder.m148827r0();
        } catch (Throwable th) {
            bytePacketBuilder.release();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    static /* synthetic */ ByteReadPacket m147828b(List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = NamedCurvesKt.m147992a();
        }
        return m147827a(list);
    }

    /* JADX INFO: renamed from: c */
    private static final ByteReadPacket m147829c(List list) {
        BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, null);
        try {
            OutputPrimitivesKt.m148953g(bytePacketBuilder, TLSExtensionType.EC_POINT_FORMAT.getCode());
            int size = list.size();
            OutputPrimitivesKt.m148953g(bytePacketBuilder, (short) (size + 1));
            bytePacketBuilder.m148922K((byte) size);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                bytePacketBuilder.m148922K(((PointFormat) it.next()).getCode());
            }
            return bytePacketBuilder.m148827r0();
        } catch (Throwable th) {
            bytePacketBuilder.release();
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    static /* synthetic */ ByteReadPacket m147830d(List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = PointFormatKt.m147995a();
        }
        return m147829c(list);
    }

    /* JADX INFO: renamed from: e */
    private static final ByteReadPacket m147831e(String str) {
        BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, null);
        try {
            if (str.length() >= 32762) {
                throw new IllegalArgumentException("Server name length limit exceeded: at most 32762 characters allowed");
            }
            OutputPrimitivesKt.m148953g(bytePacketBuilder, TLSExtensionType.SERVER_NAME.getCode());
            OutputPrimitivesKt.m148953g(bytePacketBuilder, (short) (str.length() + 5));
            OutputPrimitivesKt.m148953g(bytePacketBuilder, (short) (str.length() + 3));
            bytePacketBuilder.m148922K((byte) 0);
            OutputPrimitivesKt.m148953g(bytePacketBuilder, (short) str.length());
            StringsKt.m148974m(bytePacketBuilder, str, 0, 0, null, 14, null);
            return bytePacketBuilder.m148827r0();
        } catch (Throwable th) {
            bytePacketBuilder.release();
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    private static final ByteReadPacket m147832f(List list) {
        BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, null);
        try {
            OutputPrimitivesKt.m148953g(bytePacketBuilder, TLSExtensionType.SIGNATURE_ALGORITHMS.getCode());
            int size = list.size() * 2;
            OutputPrimitivesKt.m148953g(bytePacketBuilder, (short) (size + 2));
            OutputPrimitivesKt.m148953g(bytePacketBuilder, (short) size);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                HashAndSign hashAndSign = (HashAndSign) it.next();
                bytePacketBuilder.m148922K(hashAndSign.getHash().getCode());
                bytePacketBuilder.m148922K(hashAndSign.getSign().getCode());
            }
            return bytePacketBuilder.m148827r0();
        } catch (Throwable th) {
            bytePacketBuilder.release();
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    static /* synthetic */ ByteReadPacket m147833g(List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = SignatureAlgorithmKt.m148002d();
        }
        return m147832f(list);
    }

    /* JADX INFO: renamed from: h */
    public static final ByteReadPacket m147834h(byte[] digest, SecretKey secretKey) {
        Intrinsics.m151744j(digest, "digest");
        Intrinsics.m151744j(secretKey, "secretKey");
        BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, null);
        try {
            OutputKt.m148944d(bytePacketBuilder, HashesKt.m147789a(secretKey, KeysKt.m147794d(), digest, 12), 0, 0, 6, null);
            return bytePacketBuilder.m148827r0();
        } catch (Throwable th) {
            bytePacketBuilder.release();
            throw th;
        }
    }

    /* JADX INFO: renamed from: i */
    public static final byte[] m147835i(byte[] handshakeHash, SecretKey secretKey, int i3) {
        Intrinsics.m151744j(handshakeHash, "handshakeHash");
        Intrinsics.m151744j(secretKey, "secretKey");
        return HashesKt.m147789a(secretKey, KeysKt.m147795e(), handshakeHash, i3);
    }

    /* JADX INFO: renamed from: j */
    private static final void m147836j(BytePacketBuilder bytePacketBuilder, byte[] bArr, int i3) {
        int i4 = (i3 + 7) >>> 3;
        int length = bArr.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                i5 = -1;
                break;
            } else if (bArr[i5] != 0) {
                break;
            } else {
                i5++;
            }
        }
        int length2 = i4 - (bArr.length - i5);
        if (length2 > 0) {
            OutputKt.m148944d(bytePacketBuilder, new byte[length2], 0, 0, 6, null);
        }
        OutputKt.m148942b(bytePacketBuilder, bArr, i5, bArr.length - i5);
    }

    /* JADX INFO: renamed from: k */
    public static final void m147837k(BytePacketBuilder bytePacketBuilder, ECPoint point, int i3) throws InsufficientSpaceException {
        Intrinsics.m151744j(bytePacketBuilder, "<this>");
        Intrinsics.m151744j(point, "point");
        BytePacketBuilder bytePacketBuilder2 = new BytePacketBuilder(null, 1, null);
        try {
            bytePacketBuilder2.m148922K((byte) 4);
            byte[] byteArray = point.getAffineX().toByteArray();
            Intrinsics.m151743i(byteArray, "point.affineX.toByteArray()");
            m147836j(bytePacketBuilder2, byteArray, i3);
            byte[] byteArray2 = point.getAffineY().toByteArray();
            Intrinsics.m151743i(byteArray2, "point.affineY.toByteArray()");
            m147836j(bytePacketBuilder2, byteArray2, i3);
            ByteReadPacket byteReadPacketM148827r0 = bytePacketBuilder2.m148827r0();
            bytePacketBuilder.m148922K((byte) byteReadPacketM148827r0.m148879Y());
            bytePacketBuilder.m148924Y(byteReadPacketM148827r0);
        } catch (Throwable th) {
            bytePacketBuilder2.release();
            throw th;
        }
    }

    /* JADX INFO: renamed from: l */
    public static final void m147838l(BytePacketBuilder bytePacketBuilder, byte[] preSecret, PublicKey publicKey, SecureRandom random) throws BadPaddingException, NoSuchPaddingException, InsufficientSpaceException, IllegalBlockSizeException, NoSuchAlgorithmException, TLSException, InvalidKeyException {
        Intrinsics.m151744j(bytePacketBuilder, "<this>");
        Intrinsics.m151744j(preSecret, "preSecret");
        Intrinsics.m151744j(publicKey, "publicKey");
        Intrinsics.m151744j(random, "random");
        if (preSecret.length != 48) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Cipher cipher = Cipher.getInstance(C13327bj.f99408b);
        Intrinsics.m151741g(cipher);
        cipher.init(1, publicKey, random);
        byte[] encryptedSecret = cipher.doFinal(preSecret);
        if (encryptedSecret.length > 65535) {
            throw new TLSException("Encrypted premaster secret is too long", null, 2, null);
        }
        OutputPrimitivesKt.m148953g(bytePacketBuilder, (short) encryptedSecret.length);
        Intrinsics.m151743i(encryptedSecret, "encryptedSecret");
        OutputKt.m148944d(bytePacketBuilder, encryptedSecret, 0, 0, 6, null);
    }

    /* JADX INFO: renamed from: m */
    public static final void m147839m(BytePacketBuilder bytePacketBuilder, PublicKey key) throws InsufficientSpaceException, TLSException {
        Intrinsics.m151744j(bytePacketBuilder, "<this>");
        Intrinsics.m151744j(key, "key");
        if (!(key instanceof ECPublicKey)) {
            throw new TLSException("Unsupported public key type: " + key, null, 2, null);
        }
        ECPublicKey eCPublicKey = (ECPublicKey) key;
        int fieldSize = eCPublicKey.getParams().getCurve().getField().getFieldSize();
        ECPoint w2 = eCPublicKey.getW();
        Intrinsics.m151743i(w2, "key.w");
        m147837k(bytePacketBuilder, w2, fieldSize);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00d7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00e9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: n */
    public static final Object m147840n(ByteWriteChannel byteWriteChannel, TLSRecord tLSRecord, Continuation continuation) {
        RenderKt$writeRecord$1 renderKt$writeRecord$1;
        ByteWriteChannel byteWriteChannel2;
        TLSRecord tLSRecord2;
        byte code;
        short sM148879Y;
        ByteWriteChannel byteWriteChannel3;
        ByteReadPacket packet;
        if (continuation instanceof RenderKt$writeRecord$1) {
            renderKt$writeRecord$1 = (RenderKt$writeRecord$1) continuation;
            int i3 = renderKt$writeRecord$1.f168728o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                renderKt$writeRecord$1.f168728o = i3 - Integer.MIN_VALUE;
            } else {
                renderKt$writeRecord$1 = new RenderKt$writeRecord$1(continuation);
            }
        } else {
            renderKt$writeRecord$1 = new RenderKt$writeRecord$1(continuation);
        }
        Object obj = renderKt$writeRecord$1.f168727n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = renderKt$writeRecord$1.f168728o;
        if (i4 != 0) {
            if (i4 == 1) {
                tLSRecord = (TLSRecord) renderKt$writeRecord$1.f168726m;
                byteWriteChannel = (ByteWriteChannel) renderKt$writeRecord$1.f168725l;
                ResultKt.m150695b(obj);
            } else if (i4 == 2) {
                tLSRecord2 = (TLSRecord) renderKt$writeRecord$1.f168726m;
                byteWriteChannel2 = (ByteWriteChannel) renderKt$writeRecord$1.f168725l;
                ResultKt.m150695b(obj);
                code = (byte) tLSRecord2.getVersion().getCode();
                renderKt$writeRecord$1.f168725l = byteWriteChannel2;
                renderKt$writeRecord$1.f168726m = tLSRecord2;
                renderKt$writeRecord$1.f168728o = 3;
                if (byteWriteChannel2.mo148416E(code, renderKt$writeRecord$1) == objF) {
                    return objF;
                }
                sM148879Y = (short) tLSRecord2.getPacket().m148879Y();
                renderKt$writeRecord$1.f168725l = byteWriteChannel2;
                renderKt$writeRecord$1.f168726m = tLSRecord2;
                renderKt$writeRecord$1.f168728o = 4;
                if (byteWriteChannel2.mo148453h(sM148879Y, renderKt$writeRecord$1) == objF) {
                    return objF;
                }
                ByteWriteChannel byteWriteChannel4 = byteWriteChannel2;
                TLSRecord tLSRecord3 = tLSRecord2;
                byteWriteChannel3 = byteWriteChannel4;
                packet = tLSRecord3.getPacket();
                renderKt$writeRecord$1.f168725l = byteWriteChannel3;
                renderKt$writeRecord$1.f168726m = null;
                renderKt$writeRecord$1.f168728o = 5;
                if (byteWriteChannel3.mo148455i(packet, renderKt$writeRecord$1) == objF) {
                    return objF;
                }
            } else if (i4 == 3) {
                tLSRecord2 = (TLSRecord) renderKt$writeRecord$1.f168726m;
                byteWriteChannel2 = (ByteWriteChannel) renderKt$writeRecord$1.f168725l;
                ResultKt.m150695b(obj);
                sM148879Y = (short) tLSRecord2.getPacket().m148879Y();
                renderKt$writeRecord$1.f168725l = byteWriteChannel2;
                renderKt$writeRecord$1.f168726m = tLSRecord2;
                renderKt$writeRecord$1.f168728o = 4;
                if (byteWriteChannel2.mo148453h(sM148879Y, renderKt$writeRecord$1) == objF) {
                    return objF;
                }
                ByteWriteChannel byteWriteChannel5 = byteWriteChannel2;
                TLSRecord tLSRecord4 = tLSRecord2;
                byteWriteChannel3 = byteWriteChannel5;
                packet = tLSRecord4.getPacket();
                renderKt$writeRecord$1.f168725l = byteWriteChannel3;
                renderKt$writeRecord$1.f168726m = null;
                renderKt$writeRecord$1.f168728o = 5;
                if (byteWriteChannel3.mo148455i(packet, renderKt$writeRecord$1) == objF) {
                    return objF;
                }
            } else if (i4 == 4) {
                tLSRecord2 = (TLSRecord) renderKt$writeRecord$1.f168726m;
                byteWriteChannel2 = (ByteWriteChannel) renderKt$writeRecord$1.f168725l;
                ResultKt.m150695b(obj);
                ByteWriteChannel byteWriteChannel6 = byteWriteChannel2;
                TLSRecord tLSRecord5 = tLSRecord2;
                byteWriteChannel3 = byteWriteChannel6;
                packet = tLSRecord5.getPacket();
                renderKt$writeRecord$1.f168725l = byteWriteChannel3;
                renderKt$writeRecord$1.f168726m = null;
                renderKt$writeRecord$1.f168728o = 5;
                if (byteWriteChannel3.mo148455i(packet, renderKt$writeRecord$1) == objF) {
                    return objF;
                }
            } else {
                if (i4 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                byteWriteChannel3 = (ByteWriteChannel) renderKt$writeRecord$1.f168725l;
                ResultKt.m150695b(obj);
            }
            byteWriteChannel3.flush();
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        byte code2 = (byte) tLSRecord.getType().getCode();
        renderKt$writeRecord$1.f168725l = byteWriteChannel;
        renderKt$writeRecord$1.f168726m = tLSRecord;
        renderKt$writeRecord$1.f168728o = 1;
        if (byteWriteChannel.mo148416E(code2, renderKt$writeRecord$1) == objF) {
            return objF;
        }
        byte code3 = (byte) (tLSRecord.getVersion().getCode() >> 8);
        renderKt$writeRecord$1.f168725l = byteWriteChannel;
        renderKt$writeRecord$1.f168726m = tLSRecord;
        renderKt$writeRecord$1.f168728o = 2;
        if (byteWriteChannel.mo148416E(code3, renderKt$writeRecord$1) == objF) {
            return objF;
        }
        TLSRecord tLSRecord6 = tLSRecord;
        byteWriteChannel2 = byteWriteChannel;
        tLSRecord2 = tLSRecord6;
        code = (byte) tLSRecord2.getVersion().getCode();
        renderKt$writeRecord$1.f168725l = byteWriteChannel2;
        renderKt$writeRecord$1.f168726m = tLSRecord2;
        renderKt$writeRecord$1.f168728o = 3;
        if (byteWriteChannel2.mo148416E(code, renderKt$writeRecord$1) == objF) {
            return objF;
        }
        sM148879Y = (short) tLSRecord2.getPacket().m148879Y();
        renderKt$writeRecord$1.f168725l = byteWriteChannel2;
        renderKt$writeRecord$1.f168726m = tLSRecord2;
        renderKt$writeRecord$1.f168728o = 4;
        if (byteWriteChannel2.mo148453h(sM148879Y, renderKt$writeRecord$1) == objF) {
            return objF;
        }
        ByteWriteChannel byteWriteChannel7 = byteWriteChannel2;
        TLSRecord tLSRecord7 = tLSRecord2;
        byteWriteChannel3 = byteWriteChannel7;
        packet = tLSRecord7.getPacket();
        renderKt$writeRecord$1.f168725l = byteWriteChannel3;
        renderKt$writeRecord$1.f168726m = null;
        renderKt$writeRecord$1.f168728o = 5;
        if (byteWriteChannel3.mo148455i(packet, renderKt$writeRecord$1) == objF) {
            return objF;
        }
        byteWriteChannel3.flush();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: o */
    public static final void m147841o(BytePacketBuilder bytePacketBuilder, X509Certificate[] certificates) throws InsufficientSpaceException {
        Intrinsics.m151744j(bytePacketBuilder, "<this>");
        Intrinsics.m151744j(certificates, "certificates");
        BytePacketBuilder bytePacketBuilder2 = new BytePacketBuilder(null, 1, null);
        try {
            for (X509Certificate x509Certificate : certificates) {
                byte[] encoded = x509Certificate.getEncoded();
                Intrinsics.m151741g(encoded);
                m147844r(bytePacketBuilder2, encoded.length);
                OutputKt.m148944d(bytePacketBuilder2, encoded, 0, 0, 6, null);
            }
            ByteReadPacket byteReadPacketM148827r0 = bytePacketBuilder2.m148827r0();
            m147844r(bytePacketBuilder, (int) byteReadPacketM148827r0.m148879Y());
            bytePacketBuilder.m148924Y(byteReadPacketM148827r0);
        } catch (Throwable th) {
            bytePacketBuilder2.release();
            throw th;
        }
    }

    /* JADX INFO: renamed from: p */
    public static final void m147842p(BytePacketBuilder bytePacketBuilder, TLSVersion version, List suites, byte[] random, byte[] sessionId, String str) throws InsufficientSpaceException, TLSException {
        Intrinsics.m151744j(bytePacketBuilder, "<this>");
        Intrinsics.m151744j(version, "version");
        Intrinsics.m151744j(suites, "suites");
        Intrinsics.m151744j(random, "random");
        Intrinsics.m151744j(sessionId, "sessionId");
        OutputPrimitivesKt.m148953g(bytePacketBuilder, (short) version.getCode());
        OutputKt.m148944d(bytePacketBuilder, random, 0, 0, 6, null);
        int length = sessionId.length;
        if (length < 0 || length > 255 || length > sessionId.length) {
            throw new TLSException("Illegal sessionIdLength", null, 2, null);
        }
        bytePacketBuilder.m148922K((byte) length);
        int iM148879Y = 0;
        OutputKt.m148942b(bytePacketBuilder, sessionId, 0, length);
        OutputPrimitivesKt.m148953g(bytePacketBuilder, (short) (suites.size() * 2));
        Iterator it = suites.iterator();
        while (it.hasNext()) {
            OutputPrimitivesKt.m148953g(bytePacketBuilder, ((CipherSuite) it.next()).getCode());
        }
        bytePacketBuilder.m148922K((byte) 1);
        bytePacketBuilder.m148922K((byte) 0);
        ArrayList<ByteReadPacket> arrayList = new ArrayList();
        arrayList.add(m147833g(null, 1, null));
        arrayList.add(m147828b(null, 1, null));
        arrayList.add(m147830d(null, 1, null));
        if (str != null) {
            arrayList.add(m147831e(str));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            iM148879Y += (int) ((ByteReadPacket) it2.next()).m148879Y();
        }
        OutputPrimitivesKt.m148953g(bytePacketBuilder, (short) iM148879Y);
        for (ByteReadPacket e3 : arrayList) {
            Intrinsics.m151743i(e3, "e");
            bytePacketBuilder.m148924Y(e3);
        }
    }

    /* JADX INFO: renamed from: q */
    public static final void m147843q(BytePacketBuilder bytePacketBuilder, TLSHandshakeType type, int i3) throws InsufficientSpaceException, TLSException {
        Intrinsics.m151744j(bytePacketBuilder, "<this>");
        Intrinsics.m151744j(type, "type");
        if (i3 <= 16777215) {
            OutputPrimitivesKt.m148949c(bytePacketBuilder, (type.getCode() << 24) | i3);
            return;
        }
        throw new TLSException("TLS handshake size limit exceeded: " + i3, null, 2, null);
    }

    /* JADX INFO: renamed from: r */
    private static final void m147844r(BytePacketBuilder bytePacketBuilder, int i3) throws InsufficientSpaceException {
        int i4 = (i3 >>> 16) & 255;
        int i5 = i3 & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        bytePacketBuilder.m148922K((byte) i4);
        OutputPrimitivesKt.m148953g(bytePacketBuilder, (short) i5);
    }
}
