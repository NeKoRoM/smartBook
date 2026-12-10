package io.ktor.network.tls;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.network.tls.cipher.TLSCipher;
import io.ktor.network.tls.extensions.HashAndSign;
import io.ktor.network.tls.extensions.SignatureAlgorithm;
import io.ktor.network.tls.extensions.SignatureAlgorithmKt;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteWriteChannel;
import io.ktor.utils.p391io.core.BytePacketBuilder;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.CloseableJVMKt;
import io.ktor.utils.p391io.core.InsufficientSpaceException;
import io.ktor.utils.p391io.core.OutputKt;
import io.ktor.utils.p391io.core.OutputPrimitivesKt;
import io.ktor.utils.p391io.core.PreviewKt;
import io.ktor.utils.p391io.core.StringsKt;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.crypto.KeyAgreement;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.x500.X500Principal;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ActorKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u000eJ\u0013\u0010\u0014\u001a\u00020\u000fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u000eJ\u0013\u0010\u0015\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u000eJ7\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020 2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b!\u0010\"J5\u0010$\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010#\u001a\u00020 2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0082@ø\u0001\u0000¢\u0006\u0004\b$\u0010%J\u001d\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010&\u001a\u00020\u001aH\u0082@ø\u0001\u0000¢\u0006\u0004\b(\u0010)J#\u0010+\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020'H\u0082@ø\u0001\u0000¢\u0006\u0004\b+\u0010,J\u0013\u0010-\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b-\u0010\u000eJ\u001b\u00100\u001a\u00020\f2\u0006\u0010/\u001a\u00020.H\u0082@ø\u0001\u0000¢\u0006\u0004\b0\u00101J\u0013\u00102\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b2\u0010\u000eJ4\u00109\u001a\u00020\f2\u0006\u00104\u001a\u0002032\u0017\u00108\u001a\u0013\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\f05¢\u0006\u0002\b7H\u0082@ø\u0001\u0000¢\u0006\u0004\b9\u0010:R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001d\u0010D\u001a\u00020A8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010G\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010HR\u0016\u0010I\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u001b\u0010O\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u001b\u0010T\u001a\u00020P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010L\u001a\u0004\bR\u0010SR#\u0010]\u001a\b\u0012\u0004\u0012\u00020V0U8\u0006¢\u0006\u0012\n\u0004\bW\u0010X\u0012\u0004\b[\u0010\\\u001a\u0004\bY\u0010ZR#\u0010d\u001a\b\u0012\u0004\u0012\u00020V0^8\u0006¢\u0006\u0012\n\u0004\b_\u0010`\u0012\u0004\bc\u0010\\\u001a\u0004\ba\u0010bR \u0010h\u001a\b\u0012\u0004\u0012\u00020e0U8\u0002X\u0082\u0004¢\u0006\f\n\u0004\bf\u0010X\u0012\u0004\bg\u0010\\\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006i"}, m150671d2 = {"Lio/ktor/network/tls/TLSClientHandshake;", "Lkotlinx/coroutines/CoroutineScope;", "Lio/ktor/utils/io/ByteReadChannel;", "rawInput", "Lio/ktor/utils/io/ByteWriteChannel;", "rawOutput", "Lio/ktor/network/tls/TLSConfig;", "config", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;Lio/ktor/network/tls/TLSConfig;Lkotlin/coroutines/CoroutineContext;)V", "", "z", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/network/tls/TLSServerHello;", "serverHello", "K", "(Lio/ktor/network/tls/TLSServerHello;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "B", "w", "Lio/ktor/network/tls/SecretExchangeType;", "exchangeType", "Ljava/security/cert/Certificate;", "serverCertificate", "Lio/ktor/network/tls/CertificateInfo;", "certificateInfo", "Lio/ktor/network/tls/EncryptionInfo;", "encryptionInfo", "x", "(Lio/ktor/network/tls/SecretExchangeType;Ljava/security/cert/Certificate;Lio/ktor/network/tls/CertificateInfo;Lio/ktor/network/tls/EncryptionInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CampaignEx.JSON_KEY_AD_Q, "(Lio/ktor/network/tls/EncryptionInfo;)[B", "preSecret", "H", "(Lio/ktor/network/tls/SecretExchangeType;Ljava/security/cert/Certificate;[BLio/ktor/network/tls/EncryptionInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "info", "Lio/ktor/network/tls/CertificateAndKey;", "D", "(Lio/ktor/network/tls/CertificateInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "certificateAndKey", "E", "(Lio/ktor/network/tls/CertificateInfo;Lio/ktor/network/tls/CertificateAndKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "C", "Ljavax/crypto/spec/SecretKeySpec;", "masterKey", "F", "(Ljavax/crypto/spec/SecretKeySpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "A", "Lio/ktor/network/tls/TLSHandshakeType;", "handshakeType", "Lkotlin/Function1;", "Lio/ktor/utils/io/core/BytePacketBuilder;", "Lkotlin/ExtensionFunctionType;", "block", "I", "(Lio/ktor/network/tls/TLSHandshakeType;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/network/tls/TLSConfig;", "c", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "Lio/ktor/network/tls/Digest;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lio/ktor/utils/io/core/BytePacketBuilder;", "digest", "f", "[B", "clientSeed", "Lio/ktor/network/tls/TLSServerHello;", "masterSecret", "Ljavax/crypto/spec/SecretKeySpec;", "g", "Lkotlin/Lazy;", "t", "()[B", "keyMaterial", "Lio/ktor/network/tls/cipher/TLSCipher;", "h", "r", "()Lio/ktor/network/tls/cipher/TLSCipher;", "cipher", "Lkotlinx/coroutines/channels/ReceiveChannel;", "Lio/ktor/network/tls/TLSRecord;", "i", "Lkotlinx/coroutines/channels/ReceiveChannel;", "s", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "getInput$annotations", "()V", "input", "Lkotlinx/coroutines/channels/SendChannel;", "j", "Lkotlinx/coroutines/channels/SendChannel;", "v", "()Lkotlinx/coroutines/channels/SendChannel;", "getOutput$annotations", "output", "Lio/ktor/network/tls/TLSHandshake;", CampaignEx.JSON_KEY_AD_K, "getHandshakes$annotations", "handshakes", "ktor-network-tls"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TLSClientHandshake implements CoroutineScope {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TLSConfig config;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final CoroutineContext coroutineContext;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final BytePacketBuilder digest;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final byte[] clientSeed;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Lazy keyMaterial;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Lazy cipher;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final ReceiveChannel input;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final SendChannel output;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final ReceiveChannel handshakes;
    private volatile SecretKeySpec masterSecret;
    private volatile TLSServerHello serverHello;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f168784a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f168785b;

        static {
            int[] iArr = new int[SecretExchangeType.values().length];
            try {
                iArr[SecretExchangeType.ECDHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SecretExchangeType.RSA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f168784a = iArr;
            int[] iArr2 = new int[TLSHandshakeType.values().length];
            try {
                iArr2[TLSHandshakeType.Certificate.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[TLSHandshakeType.CertificateRequest.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[TLSHandshakeType.ServerKeyExchange.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[TLSHandshakeType.ServerDone.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            f168785b = iArr2;
        }
    }

    public TLSClientHandshake(ByteReadChannel rawInput, ByteWriteChannel rawOutput, TLSConfig config, CoroutineContext coroutineContext) {
        Intrinsics.m151744j(rawInput, "rawInput");
        Intrinsics.m151744j(rawOutput, "rawOutput");
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(coroutineContext, "coroutineContext");
        this.config = config;
        this.coroutineContext = coroutineContext;
        this.digest = UtilsKt.m147957a();
        this.clientSeed = TLSClientHandshakeKt.m147901c(config.getRandom());
        this.keyMaterial = LazyKt.m150666b(new Function0<byte[]>() { // from class: io.ktor.network.tls.TLSClientHandshake$keyMaterial$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final byte[] invoke() {
                TLSServerHello tLSServerHello = this.f168814g.serverHello;
                TLSServerHello tLSServerHello2 = null;
                if (tLSServerHello == null) {
                    Intrinsics.m151734B("serverHello");
                    tLSServerHello = null;
                }
                CipherSuite cipherSuite = tLSServerHello.getCipherSuite();
                TLSClientHandshake tLSClientHandshake = this.f168814g;
                SecretKeySpec secretKeySpec = tLSClientHandshake.masterSecret;
                if (secretKeySpec == null) {
                    Intrinsics.m151734B("masterSecret");
                    secretKeySpec = null;
                }
                TLSServerHello tLSServerHello3 = tLSClientHandshake.serverHello;
                if (tLSServerHello3 == null) {
                    Intrinsics.m151734B("serverHello");
                } else {
                    tLSServerHello2 = tLSServerHello3;
                }
                return KeysKt.m147796f(secretKeySpec, ArraysKt.m150849D(tLSServerHello2.getServerSeed(), tLSClientHandshake.clientSeed), cipherSuite.getKeyStrengthInBytes(), cipherSuite.getMacStrengthInBytes(), cipherSuite.getFixedIvLength());
            }
        });
        this.cipher = LazyKt.m150666b(new Function0<TLSCipher>() { // from class: io.ktor.network.tls.TLSClientHandshake$cipher$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TLSCipher invoke() {
                TLSCipher.Companion companion = TLSCipher.INSTANCE;
                TLSServerHello tLSServerHello = this.f168786g.serverHello;
                if (tLSServerHello == null) {
                    Intrinsics.m151734B("serverHello");
                    tLSServerHello = null;
                }
                return companion.m147978a(tLSServerHello.getCipherSuite(), this.f168786g.m147885t());
            }
        });
        this.input = ProduceKt.m158984d(this, new CoroutineName("cio-tls-parser"), 0, new TLSClientHandshake$input$1(rawInput, this, null), 2, null);
        this.output = ActorKt.m158686b(this, new CoroutineName("cio-tls-encoder"), 0, null, null, new TLSClientHandshake$output$1(this, rawOutput, null), 14, null);
        this.handshakes = ProduceKt.m158984d(this, new CoroutineName("cio-tls-handshake"), 0, new TLSClientHandshake$handshakes$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: A */
    public final Object m147859A(Continuation continuation) throws TLSException {
        TLSClientHandshake$receiveServerFinished$1 tLSClientHandshake$receiveServerFinished$1;
        TLSClientHandshake tLSClientHandshake;
        if (continuation instanceof TLSClientHandshake$receiveServerFinished$1) {
            tLSClientHandshake$receiveServerFinished$1 = (TLSClientHandshake$receiveServerFinished$1) continuation;
            int i3 = tLSClientHandshake$receiveServerFinished$1.f168831o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                tLSClientHandshake$receiveServerFinished$1.f168831o = i3 - Integer.MIN_VALUE;
            } else {
                tLSClientHandshake$receiveServerFinished$1 = new TLSClientHandshake$receiveServerFinished$1(this, continuation);
            }
        } else {
            tLSClientHandshake$receiveServerFinished$1 = new TLSClientHandshake$receiveServerFinished$1(this, continuation);
        }
        Object objMo158816G = tLSClientHandshake$receiveServerFinished$1.f168829m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = tLSClientHandshake$receiveServerFinished$1.f168831o;
        if (i4 == 0) {
            ResultKt.m150695b(objMo158816G);
            ReceiveChannel receiveChannel = this.handshakes;
            tLSClientHandshake$receiveServerFinished$1.f168828l = this;
            tLSClientHandshake$receiveServerFinished$1.f168831o = 1;
            objMo158816G = receiveChannel.mo158816G(tLSClientHandshake$receiveServerFinished$1);
            if (objMo158816G == objF) {
                return objF;
            }
            tLSClientHandshake = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tLSClientHandshake = (TLSClientHandshake) tLSClientHandshake$receiveServerFinished$1.f168828l;
            ResultKt.m150695b(objMo158816G);
        }
        TLSHandshake tLSHandshake = (TLSHandshake) objMo158816G;
        if (tLSHandshake.getType() != TLSHandshakeType.Finished) {
            throw new TLSException("Finished handshake expected, received: " + tLSHandshake, null, 2, null);
        }
        byte[] bArrM148965d = StringsKt.m148965d(tLSHandshake.getPacket(), 0, 1, null);
        BytePacketBuilder bytePacketBuilder = tLSClientHandshake.digest;
        TLSServerHello tLSServerHello = tLSClientHandshake.serverHello;
        if (tLSServerHello == null) {
            Intrinsics.m151734B("serverHello");
            tLSServerHello = null;
        }
        byte[] bArrM147780d = Digest.m147780d(bytePacketBuilder, tLSServerHello.getCipherSuite().getHash().getOpenSSLName());
        SecretKeySpec secretKeySpec = tLSClientHandshake.masterSecret;
        if (secretKeySpec == null) {
            Intrinsics.m151734B("masterSecret");
            secretKeySpec = null;
        }
        byte[] bArrM147835i = RenderKt.m147835i(bArrM147780d, secretKeySpec, bArrM148965d.length);
        if (Arrays.equals(bArrM148965d, bArrM147835i)) {
            return Unit.f175455a;
        }
        throw new TLSException(kotlin.text.StringsKt.m157941h("Handshake: ServerFinished verification failed:\n                |Expected: " + ArraysKt.m150944L0(bArrM147835i, null, null, null, 0, null, null, 63, null) + "\n                |Actual: " + ArraysKt.m150944L0(bArrM148965d, null, null, null, 0, null, null, 63, null) + "\n            ", null, 1, null), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: B */
    public final Object m147860B(Continuation continuation) {
        TLSClientHandshake$receiveServerHello$1 tLSClientHandshake$receiveServerHello$1;
        if (continuation instanceof TLSClientHandshake$receiveServerHello$1) {
            tLSClientHandshake$receiveServerHello$1 = (TLSClientHandshake$receiveServerHello$1) continuation;
            int i3 = tLSClientHandshake$receiveServerHello$1.f168834n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                tLSClientHandshake$receiveServerHello$1.f168834n = i3 - Integer.MIN_VALUE;
            } else {
                tLSClientHandshake$receiveServerHello$1 = new TLSClientHandshake$receiveServerHello$1(this, continuation);
            }
        } else {
            tLSClientHandshake$receiveServerHello$1 = new TLSClientHandshake$receiveServerHello$1(this, continuation);
        }
        Object objMo158816G = tLSClientHandshake$receiveServerHello$1.f168832l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = tLSClientHandshake$receiveServerHello$1.f168834n;
        if (i4 == 0) {
            ResultKt.m150695b(objMo158816G);
            ReceiveChannel receiveChannel = this.handshakes;
            tLSClientHandshake$receiveServerHello$1.f168834n = 1;
            objMo158816G = receiveChannel.mo158816G(tLSClientHandshake$receiveServerHello$1);
            if (objMo158816G == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objMo158816G);
        }
        TLSHandshake tLSHandshake = (TLSHandshake) objMo158816G;
        if (tLSHandshake.getType() == TLSHandshakeType.ServerHello) {
            return ParserKt.m147823h(tLSHandshake.getPacket());
        }
        throw new IllegalStateException(("Expected TLS handshake ServerHello but got " + tLSHandshake.getType()).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: C */
    public final Object m147861C(Continuation continuation) throws Throwable {
        TLSClientHandshake$sendChangeCipherSpec$1 tLSClientHandshake$sendChangeCipherSpec$1;
        ByteReadPacket byteReadPacket;
        Throwable th;
        if (continuation instanceof TLSClientHandshake$sendChangeCipherSpec$1) {
            tLSClientHandshake$sendChangeCipherSpec$1 = (TLSClientHandshake$sendChangeCipherSpec$1) continuation;
            int i3 = tLSClientHandshake$sendChangeCipherSpec$1.f168838o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                tLSClientHandshake$sendChangeCipherSpec$1.f168838o = i3 - Integer.MIN_VALUE;
            } else {
                tLSClientHandshake$sendChangeCipherSpec$1 = new TLSClientHandshake$sendChangeCipherSpec$1(this, continuation);
            }
        } else {
            tLSClientHandshake$sendChangeCipherSpec$1 = new TLSClientHandshake$sendChangeCipherSpec$1(this, continuation);
        }
        Object obj = tLSClientHandshake$sendChangeCipherSpec$1.f168836m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = tLSClientHandshake$sendChangeCipherSpec$1.f168838o;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteReadPacket = (ByteReadPacket) tLSClientHandshake$sendChangeCipherSpec$1.f168835l;
            try {
                ResultKt.m150695b(obj);
                return Unit.f175455a;
            } catch (Throwable th2) {
                th = th2;
                byteReadPacket.release();
                throw th;
            }
        }
        ResultKt.m150695b(obj);
        BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, null);
        try {
            bytePacketBuilder.m148922K((byte) 1);
            ByteReadPacket byteReadPacketM148827r0 = bytePacketBuilder.m148827r0();
            try {
                SendChannel sendChannel = this.output;
                TLSRecord tLSRecord = new TLSRecord(TLSRecordType.ChangeCipherSpec, null, byteReadPacketM148827r0, 2, null);
                tLSClientHandshake$sendChangeCipherSpec$1.f168835l = byteReadPacketM148827r0;
                tLSClientHandshake$sendChangeCipherSpec$1.f168838o = 1;
                if (sendChannel.mo147631H(tLSRecord, tLSClientHandshake$sendChangeCipherSpec$1) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            } catch (Throwable th3) {
                byteReadPacket = byteReadPacketM148827r0;
                th = th3;
                byteReadPacket.release();
                throw th;
            }
        } catch (Throwable th4) {
            bytePacketBuilder.release();
            throw th4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:50:0x010b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: D */
    public final Object m147862D(CertificateInfo certificateInfo, Continuation continuation) {
        TLSClientHandshake$sendClientCertificate$1 tLSClientHandshake$sendClientCertificate$1;
        Object next;
        boolean z2;
        boolean z3;
        boolean z4;
        if (continuation instanceof TLSClientHandshake$sendClientCertificate$1) {
            tLSClientHandshake$sendClientCertificate$1 = (TLSClientHandshake$sendClientCertificate$1) continuation;
            int i3 = tLSClientHandshake$sendClientCertificate$1.f168842o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                tLSClientHandshake$sendClientCertificate$1.f168842o = i3 - Integer.MIN_VALUE;
            } else {
                tLSClientHandshake$sendClientCertificate$1 = new TLSClientHandshake$sendClientCertificate$1(this, continuation);
            }
        } else {
            tLSClientHandshake$sendClientCertificate$1 = new TLSClientHandshake$sendClientCertificate$1(this, continuation);
        }
        Object obj = tLSClientHandshake$sendClientCertificate$1.f168840m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = tLSClientHandshake$sendClientCertificate$1.f168842o;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            CertificateAndKey certificateAndKey = (CertificateAndKey) tLSClientHandshake$sendClientCertificate$1.f168839l;
            ResultKt.m150695b(obj);
            return certificateAndKey;
        }
        ResultKt.m150695b(obj);
        Iterator it = this.config.getCertificates().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            CertificateAndKey certificateAndKey2 = (CertificateAndKey) next;
            X509Certificate x509Certificate = (X509Certificate) ArraysKt.m150994p0(certificateAndKey2.getCertificateChain());
            String algorithm = x509Certificate.getPublicKey().getAlgorithm();
            z2 = false;
            if (Intrinsics.m151739e(algorithm, "RSA") ? ArraysKt.m150970d0(certificateInfo.getTypes(), CertificateType.f168653a.m147760b()) : Intrinsics.m151739e(algorithm, "DSS") ? ArraysKt.m150970d0(certificateInfo.getTypes(), CertificateType.f168653a.m147759a()) : false) {
                HashAndSign[] hashAndSign = certificateInfo.getHashAndSign();
                int length = hashAndSign.length;
                int i5 = 0;
                while (true) {
                    if (i5 >= length) {
                        z3 = true;
                        break;
                    }
                    if (kotlin.text.StringsKt.m157954A(hashAndSign[i5].getName(), x509Certificate.getSigAlgName(), true)) {
                        z3 = false;
                        break;
                    }
                    i5++;
                }
                if (!z3) {
                    if (certificateInfo.getAuthorities().isEmpty()) {
                        z2 = true;
                    } else {
                        X509Certificate[] certificateChain = certificateAndKey2.getCertificateChain();
                        ArrayList arrayList = new ArrayList(certificateChain.length);
                        for (X509Certificate x509Certificate2 : certificateChain) {
                            arrayList.add(new X500Principal(x509Certificate2.getIssuerX500Principal().getName()));
                        }
                        if (arrayList.isEmpty()) {
                            z4 = false;
                            break;
                        }
                        Iterator it2 = arrayList.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z4 = false;
                                break;
                            }
                            if (certificateInfo.getAuthorities().contains((X500Principal) it2.next())) {
                                z4 = true;
                                break;
                            }
                        }
                        if (z4) {
                            z2 = true;
                        }
                    }
                }
            }
        } while (!z2);
        final CertificateAndKey certificateAndKey3 = (CertificateAndKey) next;
        TLSHandshakeType tLSHandshakeType = TLSHandshakeType.Certificate;
        Function1 function1 = new Function1<BytePacketBuilder, Unit>() { // from class: io.ktor.network.tls.TLSClientHandshake$sendClientCertificate$2
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m147894b(BytePacketBuilder sendHandshakeRecord) throws InsufficientSpaceException {
                X509Certificate[] certificateChain2;
                Intrinsics.m151744j(sendHandshakeRecord, "$this$sendHandshakeRecord");
                CertificateAndKey certificateAndKey4 = certificateAndKey3;
                if (certificateAndKey4 == null || (certificateChain2 = certificateAndKey4.getCertificateChain()) == null) {
                    certificateChain2 = new X509Certificate[0];
                }
                RenderKt.m147841o(sendHandshakeRecord, certificateChain2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) throws InsufficientSpaceException {
                m147894b((BytePacketBuilder) obj2);
                return Unit.f175455a;
            }
        };
        tLSClientHandshake$sendClientCertificate$1.f168839l = certificateAndKey3;
        tLSClientHandshake$sendClientCertificate$1.f168842o = 1;
        return m147867I(tLSHandshakeType, function1, tLSClientHandshake$sendClientCertificate$1) == objF ? objF : certificateAndKey3;
    }

    /* JADX INFO: renamed from: E */
    private final Object m147863E(CertificateInfo certificateInfo, CertificateAndKey certificateAndKey, Continuation continuation) throws NoSuchAlgorithmException, InvalidKeyException {
        final HashAndSign hashAndSign;
        X509Certificate x509Certificate = (X509Certificate) ArraysKt.m150994p0(certificateAndKey.getCertificateChain());
        HashAndSign[] hashAndSign2 = certificateInfo.getHashAndSign();
        int length = hashAndSign2.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                hashAndSign = null;
                break;
            }
            hashAndSign = hashAndSign2[i3];
            if (kotlin.text.StringsKt.m157954A(hashAndSign.getName(), x509Certificate.getSigAlgName(), true)) {
                break;
            }
            i3++;
        }
        if (hashAndSign != null && hashAndSign.getSign() != SignatureAlgorithm.DSA) {
            final Signature signature = Signature.getInstance(((X509Certificate) ArraysKt.m150994p0(certificateAndKey.getCertificateChain())).getSigAlgName());
            Intrinsics.m151741g(signature);
            signature.initSign(certificateAndKey.getKey());
            Object objM147867I = m147867I(TLSHandshakeType.CertificateVerify, new Function1<BytePacketBuilder, Unit>() { // from class: io.ktor.network.tls.TLSClientHandshake$sendClientCertificateVerify$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m147895b(BytePacketBuilder sendHandshakeRecord) throws InsufficientSpaceException, SignatureException {
                    Intrinsics.m151744j(sendHandshakeRecord, "$this$sendHandshakeRecord");
                    sendHandshakeRecord.m148922K(hashAndSign.getHash().getCode());
                    sendHandshakeRecord.m148922K(hashAndSign.getSign().getCode());
                    BytePacketBuilder bytePacketBuilder = this.digest;
                    Signature signature2 = signature;
                    ByteReadPacket byteReadPacketM148956a = PreviewKt.m148956a(bytePacketBuilder);
                    try {
                        signature2.update(StringsKt.m148965d(byteReadPacketM148956a, 0, 1, null));
                        Unit unit = Unit.f175455a;
                        byteReadPacketM148956a.release();
                        byte[] bArrSign = signature.sign();
                        Intrinsics.m151741g(bArrSign);
                        OutputPrimitivesKt.m148953g(sendHandshakeRecord, (short) bArrSign.length);
                        OutputKt.m148944d(sendHandshakeRecord, bArrSign, 0, 0, 6, null);
                    } catch (Throwable th) {
                        byteReadPacketM148956a.release();
                        throw th;
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) throws InsufficientSpaceException, SignatureException {
                    m147895b((BytePacketBuilder) obj);
                    return Unit.f175455a;
                }
            }, continuation);
            return objM147867I == IntrinsicsKt.m151432f() ? objM147867I : Unit.f175455a;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: F */
    private final Object m147864F(SecretKeySpec secretKeySpec, Continuation continuation) {
        BytePacketBuilder bytePacketBuilder = this.digest;
        TLSServerHello tLSServerHello = this.serverHello;
        if (tLSServerHello == null) {
            Intrinsics.m151734B("serverHello");
            tLSServerHello = null;
        }
        final ByteReadPacket byteReadPacketM147834h = RenderKt.m147834h(Digest.m147780d(bytePacketBuilder, tLSServerHello.getCipherSuite().getHash().getOpenSSLName()), secretKeySpec);
        Object objM147867I = m147867I(TLSHandshakeType.Finished, new Function1<BytePacketBuilder, Unit>() { // from class: io.ktor.network.tls.TLSClientHandshake$sendClientFinished$2
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m147896b(BytePacketBuilder sendHandshakeRecord) {
                Intrinsics.m151744j(sendHandshakeRecord, "$this$sendHandshakeRecord");
                sendHandshakeRecord.m148924Y(byteReadPacketM147834h);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m147896b((BytePacketBuilder) obj);
                return Unit.f175455a;
            }
        }, continuation);
        return objM147867I == IntrinsicsKt.m151432f() ? objM147867I : Unit.f175455a;
    }

    /* JADX INFO: renamed from: G */
    private final Object m147865G(Continuation continuation) {
        Object objM147867I = m147867I(TLSHandshakeType.ClientHello, new Function1<BytePacketBuilder, Unit>() { // from class: io.ktor.network.tls.TLSClientHandshake$sendClientHello$2
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m147897b(BytePacketBuilder sendHandshakeRecord) throws InsufficientSpaceException, TLSException {
                Intrinsics.m151744j(sendHandshakeRecord, "$this$sendHandshakeRecord");
                RenderKt.m147842p(sendHandshakeRecord, TLSVersion.TLS12, this.f168848g.config.getCipherSuites(), this.f168848g.clientSeed, new byte[32], this.f168848g.config.getServerName());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws InsufficientSpaceException, TLSException {
                m147897b((BytePacketBuilder) obj);
                return Unit.f175455a;
            }
        }, continuation);
        return objM147867I == IntrinsicsKt.m151432f() ? objM147867I : Unit.f175455a;
    }

    /* JADX INFO: renamed from: H */
    private final Object m147866H(SecretExchangeType secretExchangeType, Certificate certificate, byte[] bArr, EncryptionInfo encryptionInfo, Continuation continuation) {
        final ByteReadPacket byteReadPacketM148827r0;
        int i3 = WhenMappings.f168784a[secretExchangeType.ordinal()];
        if (i3 == 1) {
            BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, null);
            try {
                if (encryptionInfo == null) {
                    throw new TLSException("ECDHE: Encryption info should be provided", null, 2, null);
                }
                RenderKt.m147839m(bytePacketBuilder, encryptionInfo.getClientPublic());
                byteReadPacketM148827r0 = bytePacketBuilder.m148827r0();
            } catch (Throwable th) {
                bytePacketBuilder.release();
                throw th;
            }
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            BytePacketBuilder bytePacketBuilder2 = new BytePacketBuilder(null, 1, null);
            try {
                PublicKey publicKey = certificate.getPublicKey();
                Intrinsics.m151743i(publicKey, "serverCertificate.publicKey");
                RenderKt.m147838l(bytePacketBuilder2, bArr, publicKey, this.config.getRandom());
                byteReadPacketM148827r0 = bytePacketBuilder2.m148827r0();
            } catch (Throwable th2) {
                bytePacketBuilder2.release();
                throw th2;
            }
        }
        Object objM147867I = m147867I(TLSHandshakeType.ClientKeyExchange, new Function1<BytePacketBuilder, Unit>() { // from class: io.ktor.network.tls.TLSClientHandshake$sendClientKeyExchange$2
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m147898b(BytePacketBuilder sendHandshakeRecord) {
                Intrinsics.m151744j(sendHandshakeRecord, "$this$sendHandshakeRecord");
                sendHandshakeRecord.m148924Y(byteReadPacketM148827r0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m147898b((BytePacketBuilder) obj);
                return Unit.f175455a;
            }
        }, continuation);
        return objM147867I == IntrinsicsKt.m151432f() ? objM147867I : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.Object, kotlin.Unit] */
    /* JADX INFO: renamed from: I */
    public final Object m147867I(TLSHandshakeType tLSHandshakeType, Function1 function1, Continuation continuation) {
        TLSClientHandshake$sendHandshakeRecord$1 tLSClientHandshake$sendHandshakeRecord$1;
        if (continuation instanceof TLSClientHandshake$sendHandshakeRecord$1) {
            tLSClientHandshake$sendHandshakeRecord$1 = (TLSClientHandshake$sendHandshakeRecord$1) continuation;
            int i3 = tLSClientHandshake$sendHandshakeRecord$1.f168853o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                tLSClientHandshake$sendHandshakeRecord$1.f168853o = i3 - Integer.MIN_VALUE;
            } else {
                tLSClientHandshake$sendHandshakeRecord$1 = new TLSClientHandshake$sendHandshakeRecord$1(this, continuation);
            }
        } else {
            tLSClientHandshake$sendHandshakeRecord$1 = new TLSClientHandshake$sendHandshakeRecord$1(this, continuation);
        }
        Object obj = tLSClientHandshake$sendHandshakeRecord$1.f168851m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = tLSClientHandshake$sendHandshakeRecord$1.f168853o;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(obj);
                BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, null);
                try {
                    function1.invoke(bytePacketBuilder);
                    ByteReadPacket byteReadPacketM148827r0 = bytePacketBuilder.m148827r0();
                    BytePacketBuilder bytePacketBuilder2 = new BytePacketBuilder(null, 1, null);
                    try {
                        RenderKt.m147843q(bytePacketBuilder2, tLSHandshakeType, (int) byteReadPacketM148827r0.m148879Y());
                        bytePacketBuilder2.m148924Y(byteReadPacketM148827r0);
                        ByteReadPacket byteReadPacketM148827r1 = bytePacketBuilder2.m148827r0();
                        Digest.m147784j(this.digest, byteReadPacketM148827r1);
                        TLSRecord tLSRecord = new TLSRecord(TLSRecordType.Handshake, null, byteReadPacketM148827r1, 2, null);
                        SendChannel sendChannel = this.output;
                        tLSClientHandshake$sendHandshakeRecord$1.f168850l = tLSRecord;
                        tLSClientHandshake$sendHandshakeRecord$1.f168853o = 1;
                        if (sendChannel.mo147631H(tLSRecord, tLSClientHandshake$sendHandshakeRecord$1) == objF) {
                            return objF;
                        }
                    } catch (Throwable th) {
                        bytePacketBuilder2.release();
                        throw th;
                    }
                } catch (Throwable th2) {
                    bytePacketBuilder.release();
                    throw th2;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            tLSHandshakeType = Unit.f175455a;
            return tLSHandshakeType;
        } catch (Throwable th3) {
            tLSHandshakeType.getPacket().release();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: K */
    private final void m147868K(TLSServerHello serverHello) throws TLSException {
        CipherSuite cipherSuite = serverHello.getCipherSuite();
        if (!this.config.getCipherSuites().contains(cipherSuite)) {
            throw new IllegalStateException(("Unsupported cipher suite " + cipherSuite.getName() + " in SERVER_HELLO").toString());
        }
        List listM148002d = SignatureAlgorithmKt.m148002d();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM148002d) {
            HashAndSign hashAndSign = (HashAndSign) obj;
            if (hashAndSign.getHash() == cipherSuite.getHash() && hashAndSign.getSign() == cipherSuite.getSignatureAlgorithm()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            throw new TLSException("No appropriate hash algorithm for suite: " + cipherSuite, null, 2, null);
        }
        List hashAndSignAlgorithms = serverHello.getHashAndSignAlgorithms();
        if (hashAndSignAlgorithms.isEmpty()) {
            return;
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (hashAndSignAlgorithms.contains((HashAndSign) it.next())) {
                    return;
                }
            }
        }
        throw new TLSException("No sign algorithms in common. \nServer candidates: " + hashAndSignAlgorithms + " \nClient candidates: " + arrayList, null, 2, null);
    }

    /* JADX INFO: renamed from: q */
    private final byte[] m147883q(EncryptionInfo encryptionInfo) throws NoSuchAlgorithmException, TLSException, InvalidKeyException {
        TLSServerHello tLSServerHello = this.serverHello;
        if (tLSServerHello == null) {
            Intrinsics.m151734B("serverHello");
            tLSServerHello = null;
        }
        int i3 = WhenMappings.f168784a[tLSServerHello.getCipherSuite().getExchangeType().ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            byte[] bArr = new byte[48];
            this.config.getRandom().nextBytes(bArr);
            bArr[0] = 3;
            bArr[1] = 3;
            return bArr;
        }
        KeyAgreement keyAgreement = KeyAgreement.getInstance("ECDH");
        Intrinsics.m151741g(keyAgreement);
        if (encryptionInfo == null) {
            throw new TLSException("ECDHE_ECDSA: Encryption info should be provided", null, 2, null);
        }
        keyAgreement.init(encryptionInfo.getClientPrivate());
        keyAgreement.doPhase(encryptionInfo.getServerPublic(), true);
        byte[] bArrGenerateSecret = keyAgreement.generateSecret();
        Intrinsics.m151741g(bArrGenerateSecret);
        return bArrGenerateSecret;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final TLSCipher m147884r() {
        return (TLSCipher) this.cipher.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public final byte[] m147885t() {
        return (byte[]) this.keyMaterial.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:121:0x0236 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0264 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:88:0x0243  */
    /* JADX WARN: Code duplicated, block: B:90:0x024f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0255  */
    /* JADX WARN: Code duplicated, block: B:97:0x0266 A[LOOP:2: B:86:0x023d->B:97:0x0266, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Throwable, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r7v20, types: [io.ktor.network.tls.TLSServerHello] */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [io.ktor.utils.io.pool.ObjectPool, java.lang.Object, java.lang.Throwable, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x008c -> B:16:0x0053). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: w */
    public final java.lang.Object m147886w(kotlin.coroutines.Continuation r25) {
        /*
            Method dump skipped, instruction units count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.tls.TLSClientHandshake.m147886w(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x00e2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:39:0x010b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0123  */
    /* JADX WARN: Code duplicated, block: B:44:0x0133 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x0144 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0149  */
    /* JADX WARN: Code duplicated, block: B:53:0x0159 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: x */
    public final Object m147887x(SecretExchangeType secretExchangeType, Certificate certificate, CertificateInfo certificateInfo, EncryptionInfo encryptionInfo, Continuation continuation) throws NoSuchAlgorithmException, TLSException, InvalidKeyException {
        TLSClientHandshake$handleServerDone$1 tLSClientHandshake$handleServerDone$1;
        TLSClientHandshake tLSClientHandshake;
        SecretExchangeType secretExchangeType2;
        EncryptionInfo encryptionInfo2;
        CertificateAndKey certificateAndKey;
        Certificate certificate2;
        SecretExchangeType secretExchangeType3;
        Certificate certificate3;
        EncryptionInfo encryptionInfo3;
        Object objM147862D;
        TLSClientHandshake tLSClientHandshake2;
        byte[] bArrM147883q;
        byte[] bArr;
        CertificateInfo certificateInfo2;
        TLSClientHandshake tLSClientHandshake3;
        TLSServerHello tLSServerHello;
        TLSServerHello tLSServerHello2;
        SecretKeySpec secretKeySpec;
        CertificateInfo certificateInfo3 = certificateInfo;
        if (continuation instanceof TLSClientHandshake$handleServerDone$1) {
            tLSClientHandshake$handleServerDone$1 = (TLSClientHandshake$handleServerDone$1) continuation;
            int i3 = tLSClientHandshake$handleServerDone$1.f168802s;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                tLSClientHandshake$handleServerDone$1.f168802s = i3 - Integer.MIN_VALUE;
            } else {
                tLSClientHandshake$handleServerDone$1 = new TLSClientHandshake$handleServerDone$1(this, continuation);
            }
        } else {
            tLSClientHandshake$handleServerDone$1 = new TLSClientHandshake$handleServerDone$1(this, continuation);
        }
        Object obj = tLSClientHandshake$handleServerDone$1.f168800q;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = tLSClientHandshake$handleServerDone$1.f168802s;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            if (certificateInfo3 != null) {
                tLSClientHandshake$handleServerDone$1.f168795l = this;
                secretExchangeType3 = secretExchangeType;
                tLSClientHandshake$handleServerDone$1.f168796m = secretExchangeType3;
                certificate3 = certificate;
                tLSClientHandshake$handleServerDone$1.f168797n = certificate3;
                tLSClientHandshake$handleServerDone$1.f168798o = certificateInfo3;
                encryptionInfo3 = encryptionInfo;
                tLSClientHandshake$handleServerDone$1.f168799p = encryptionInfo3;
                tLSClientHandshake$handleServerDone$1.f168802s = 1;
                objM147862D = m147862D(certificateInfo3, tLSClientHandshake$handleServerDone$1);
                if (objM147862D == objF) {
                    return objF;
                }
                tLSClientHandshake2 = this;
            } else {
                tLSClientHandshake = this;
                secretExchangeType2 = secretExchangeType;
                encryptionInfo2 = encryptionInfo;
                certificateAndKey = null;
                certificate2 = certificate;
            }
            bArrM147883q = tLSClientHandshake.m147883q(encryptionInfo2);
            tLSClientHandshake$handleServerDone$1.f168795l = tLSClientHandshake;
            tLSClientHandshake$handleServerDone$1.f168796m = certificateInfo3;
            tLSClientHandshake$handleServerDone$1.f168797n = certificateAndKey;
            tLSClientHandshake$handleServerDone$1.f168798o = bArrM147883q;
            tLSClientHandshake$handleServerDone$1.f168799p = null;
            tLSClientHandshake$handleServerDone$1.f168802s = 2;
            if (tLSClientHandshake.m147866H(secretExchangeType2, certificate2, bArrM147883q, encryptionInfo2, tLSClientHandshake$handleServerDone$1) == objF) {
                return objF;
            }
            bArr = bArrM147883q;
            TLSClientHandshake tLSClientHandshake4 = tLSClientHandshake;
            certificateInfo2 = certificateInfo3;
            tLSClientHandshake3 = tLSClientHandshake4;
            tLSServerHello = tLSClientHandshake3.serverHello;
            if (tLSServerHello == null) {
                Intrinsics.m151734B("serverHello");
                tLSServerHello = null;
            }
            SecretKeySpec secretKeySpec2 = new SecretKeySpec(bArr, tLSServerHello.getCipherSuite().getHash().getMacName());
            byte[] bArr2 = tLSClientHandshake3.clientSeed;
            tLSServerHello2 = tLSClientHandshake3.serverHello;
            if (tLSServerHello2 == null) {
                Intrinsics.m151734B("serverHello");
                tLSServerHello2 = null;
            }
            tLSClientHandshake3.masterSecret = KeysKt.m147797g(secretKeySpec2, bArr2, tLSServerHello2.getServerSeed());
            ArraysKt.m150889z(bArr, (byte) 0, 0, 0, 6, null);
            if (certificateAndKey != null) {
                tLSClientHandshake$handleServerDone$1.f168795l = tLSClientHandshake3;
                tLSClientHandshake$handleServerDone$1.f168796m = null;
                tLSClientHandshake$handleServerDone$1.f168797n = null;
                tLSClientHandshake$handleServerDone$1.f168798o = null;
                tLSClientHandshake$handleServerDone$1.f168802s = 3;
                if (tLSClientHandshake3.m147863E(certificateInfo2, certificateAndKey, tLSClientHandshake$handleServerDone$1) == objF) {
                    return objF;
                }
            }
            tLSClientHandshake$handleServerDone$1.f168795l = tLSClientHandshake3;
            tLSClientHandshake$handleServerDone$1.f168796m = null;
            tLSClientHandshake$handleServerDone$1.f168797n = null;
            tLSClientHandshake$handleServerDone$1.f168798o = null;
            tLSClientHandshake$handleServerDone$1.f168802s = 4;
            if (tLSClientHandshake3.m147861C(tLSClientHandshake$handleServerDone$1) == objF) {
                return objF;
            }
            secretKeySpec = tLSClientHandshake3.masterSecret;
            if (secretKeySpec == null) {
                Intrinsics.m151734B("masterSecret");
                secretKeySpec = null;
            }
            tLSClientHandshake$handleServerDone$1.f168795l = null;
            tLSClientHandshake$handleServerDone$1.f168802s = 5;
            if (tLSClientHandshake3.m147864F(secretKeySpec, tLSClientHandshake$handleServerDone$1) == objF) {
                return objF;
            }
            return Unit.f175455a;
        }
        if (i4 == 1) {
            EncryptionInfo encryptionInfo4 = (EncryptionInfo) tLSClientHandshake$handleServerDone$1.f168799p;
            CertificateInfo certificateInfo4 = (CertificateInfo) tLSClientHandshake$handleServerDone$1.f168798o;
            Certificate certificate4 = (Certificate) tLSClientHandshake$handleServerDone$1.f168797n;
            SecretExchangeType secretExchangeType4 = (SecretExchangeType) tLSClientHandshake$handleServerDone$1.f168796m;
            tLSClientHandshake2 = (TLSClientHandshake) tLSClientHandshake$handleServerDone$1.f168795l;
            ResultKt.m150695b(obj);
            encryptionInfo3 = encryptionInfo4;
            certificateInfo3 = certificateInfo4;
            certificate3 = certificate4;
            objM147862D = obj;
            secretExchangeType3 = secretExchangeType4;
        } else if (i4 == 2) {
            byte[] bArr3 = (byte[]) tLSClientHandshake$handleServerDone$1.f168798o;
            CertificateAndKey certificateAndKey2 = (CertificateAndKey) tLSClientHandshake$handleServerDone$1.f168797n;
            CertificateInfo certificateInfo5 = (CertificateInfo) tLSClientHandshake$handleServerDone$1.f168796m;
            TLSClientHandshake tLSClientHandshake5 = (TLSClientHandshake) tLSClientHandshake$handleServerDone$1.f168795l;
            ResultKt.m150695b(obj);
            certificateAndKey = certificateAndKey2;
            certificateInfo2 = certificateInfo5;
            bArr = bArr3;
            tLSClientHandshake3 = tLSClientHandshake5;
            tLSServerHello = tLSClientHandshake3.serverHello;
            if (tLSServerHello == null) {
                Intrinsics.m151734B("serverHello");
                tLSServerHello = null;
            }
            SecretKeySpec secretKeySpec3 = new SecretKeySpec(bArr, tLSServerHello.getCipherSuite().getHash().getMacName());
            byte[] bArr4 = tLSClientHandshake3.clientSeed;
            tLSServerHello2 = tLSClientHandshake3.serverHello;
            if (tLSServerHello2 == null) {
                Intrinsics.m151734B("serverHello");
                tLSServerHello2 = null;
            }
            tLSClientHandshake3.masterSecret = KeysKt.m147797g(secretKeySpec3, bArr4, tLSServerHello2.getServerSeed());
            ArraysKt.m150889z(bArr, (byte) 0, 0, 0, 6, null);
            if (certificateAndKey != null) {
                tLSClientHandshake$handleServerDone$1.f168795l = tLSClientHandshake3;
                tLSClientHandshake$handleServerDone$1.f168796m = null;
                tLSClientHandshake$handleServerDone$1.f168797n = null;
                tLSClientHandshake$handleServerDone$1.f168798o = null;
                tLSClientHandshake$handleServerDone$1.f168802s = 3;
                if (tLSClientHandshake3.m147863E(certificateInfo2, certificateAndKey, tLSClientHandshake$handleServerDone$1) == objF) {
                    return objF;
                }
            }
            tLSClientHandshake$handleServerDone$1.f168795l = tLSClientHandshake3;
            tLSClientHandshake$handleServerDone$1.f168796m = null;
            tLSClientHandshake$handleServerDone$1.f168797n = null;
            tLSClientHandshake$handleServerDone$1.f168798o = null;
            tLSClientHandshake$handleServerDone$1.f168802s = 4;
            if (tLSClientHandshake3.m147861C(tLSClientHandshake$handleServerDone$1) == objF) {
                return objF;
            }
            secretKeySpec = tLSClientHandshake3.masterSecret;
            if (secretKeySpec == null) {
                Intrinsics.m151734B("masterSecret");
                secretKeySpec = null;
            }
            tLSClientHandshake$handleServerDone$1.f168795l = null;
            tLSClientHandshake$handleServerDone$1.f168802s = 5;
            if (tLSClientHandshake3.m147864F(secretKeySpec, tLSClientHandshake$handleServerDone$1) == objF) {
                return objF;
            }
        } else if (i4 == 3) {
            tLSClientHandshake3 = (TLSClientHandshake) tLSClientHandshake$handleServerDone$1.f168795l;
            ResultKt.m150695b(obj);
            tLSClientHandshake$handleServerDone$1.f168795l = tLSClientHandshake3;
            tLSClientHandshake$handleServerDone$1.f168796m = null;
            tLSClientHandshake$handleServerDone$1.f168797n = null;
            tLSClientHandshake$handleServerDone$1.f168798o = null;
            tLSClientHandshake$handleServerDone$1.f168802s = 4;
            if (tLSClientHandshake3.m147861C(tLSClientHandshake$handleServerDone$1) == objF) {
                return objF;
            }
            secretKeySpec = tLSClientHandshake3.masterSecret;
            if (secretKeySpec == null) {
                Intrinsics.m151734B("masterSecret");
                secretKeySpec = null;
            }
            tLSClientHandshake$handleServerDone$1.f168795l = null;
            tLSClientHandshake$handleServerDone$1.f168802s = 5;
            if (tLSClientHandshake3.m147864F(secretKeySpec, tLSClientHandshake$handleServerDone$1) == objF) {
                return objF;
            }
        } else if (i4 == 4) {
            tLSClientHandshake3 = (TLSClientHandshake) tLSClientHandshake$handleServerDone$1.f168795l;
            ResultKt.m150695b(obj);
            secretKeySpec = tLSClientHandshake3.masterSecret;
            if (secretKeySpec == null) {
                Intrinsics.m151734B("masterSecret");
                secretKeySpec = null;
            }
            tLSClientHandshake$handleServerDone$1.f168795l = null;
            tLSClientHandshake$handleServerDone$1.f168802s = 5;
            if (tLSClientHandshake3.m147864F(secretKeySpec, tLSClientHandshake$handleServerDone$1) == objF) {
                return objF;
            }
        } else {
            if (i4 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
        CertificateAndKey certificateAndKey3 = (CertificateAndKey) objM147862D;
        tLSClientHandshake = tLSClientHandshake2;
        encryptionInfo2 = encryptionInfo3;
        certificate2 = certificate3;
        secretExchangeType2 = secretExchangeType3;
        certificateAndKey = certificateAndKey3;
        bArrM147883q = tLSClientHandshake.m147883q(encryptionInfo2);
        tLSClientHandshake$handleServerDone$1.f168795l = tLSClientHandshake;
        tLSClientHandshake$handleServerDone$1.f168796m = certificateInfo3;
        tLSClientHandshake$handleServerDone$1.f168797n = certificateAndKey;
        tLSClientHandshake$handleServerDone$1.f168798o = bArrM147883q;
        tLSClientHandshake$handleServerDone$1.f168799p = null;
        tLSClientHandshake$handleServerDone$1.f168802s = 2;
        if (tLSClientHandshake.m147866H(secretExchangeType2, certificate2, bArrM147883q, encryptionInfo2, tLSClientHandshake$handleServerDone$1) == objF) {
            return objF;
        }
        bArr = bArrM147883q;
        TLSClientHandshake tLSClientHandshake6 = tLSClientHandshake;
        certificateInfo2 = certificateInfo3;
        tLSClientHandshake3 = tLSClientHandshake6;
        tLSServerHello = tLSClientHandshake3.serverHello;
        if (tLSServerHello == null) {
            Intrinsics.m151734B("serverHello");
            tLSServerHello = null;
        }
        SecretKeySpec secretKeySpec4 = new SecretKeySpec(bArr, tLSServerHello.getCipherSuite().getHash().getMacName());
        byte[] bArr5 = tLSClientHandshake3.clientSeed;
        tLSServerHello2 = tLSClientHandshake3.serverHello;
        if (tLSServerHello2 == null) {
            Intrinsics.m151734B("serverHello");
            tLSServerHello2 = null;
        }
        tLSClientHandshake3.masterSecret = KeysKt.m147797g(secretKeySpec4, bArr5, tLSServerHello2.getServerSeed());
        ArraysKt.m150889z(bArr, (byte) 0, 0, 0, 6, null);
        if (certificateAndKey != null) {
            tLSClientHandshake$handleServerDone$1.f168795l = tLSClientHandshake3;
            tLSClientHandshake$handleServerDone$1.f168796m = null;
            tLSClientHandshake$handleServerDone$1.f168797n = null;
            tLSClientHandshake$handleServerDone$1.f168798o = null;
            tLSClientHandshake$handleServerDone$1.f168802s = 3;
            if (tLSClientHandshake3.m147863E(certificateInfo2, certificateAndKey, tLSClientHandshake$handleServerDone$1) == objF) {
                return objF;
            }
        }
        tLSClientHandshake$handleServerDone$1.f168795l = tLSClientHandshake3;
        tLSClientHandshake$handleServerDone$1.f168796m = null;
        tLSClientHandshake$handleServerDone$1.f168797n = null;
        tLSClientHandshake$handleServerDone$1.f168798o = null;
        tLSClientHandshake$handleServerDone$1.f168802s = 4;
        if (tLSClientHandshake3.m147861C(tLSClientHandshake$handleServerDone$1) == objF) {
            return objF;
        }
        secretKeySpec = tLSClientHandshake3.masterSecret;
        if (secretKeySpec == null) {
            Intrinsics.m151734B("masterSecret");
            secretKeySpec = null;
        }
        tLSClientHandshake$handleServerDone$1.f168795l = null;
        tLSClientHandshake$handleServerDone$1.f168802s = 5;
        if (tLSClientHandshake3.m147864F(secretKeySpec, tLSClientHandshake$handleServerDone$1) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final ReceiveChannel getInput() {
        return this.input;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final SendChannel getOutput() {
        return this.output;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00b4 A[Catch: all -> 0x0068, TryCatch #3 {all -> 0x0068, blocks: (B:27:0x0064, B:43:0x00ac, B:45:0x00b4, B:46:0x00ba, B:32:0x0076), top: B:70:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00cd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:52:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x00df  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v14, types: [io.ktor.network.tls.Digest] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [io.ktor.network.tls.Digest] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX INFO: renamed from: z */
    public final Object m147890z(Continuation continuation) throws Throwable {
        TLSClientHandshake$negotiate$1 tLSClientHandshake$negotiate$1;
        ?? r2;
        Digest digestM147777a;
        int i3;
        TLSClientHandshake tLSClientHandshake;
        TLSClientHandshake tLSClientHandshake2;
        TLSServerHello tLSServerHello;
        ?? r4;
        TLSClientHandshake tLSClientHandshake3;
        if (continuation instanceof TLSClientHandshake$negotiate$1) {
            tLSClientHandshake$negotiate$1 = (TLSClientHandshake$negotiate$1) continuation;
            int i4 = tLSClientHandshake$negotiate$1.f168821r;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                tLSClientHandshake$negotiate$1.f168821r = i4 - Integer.MIN_VALUE;
            } else {
                tLSClientHandshake$negotiate$1 = new TLSClientHandshake$negotiate$1(this, continuation);
            }
        } else {
            tLSClientHandshake$negotiate$1 = new TLSClientHandshake$negotiate$1(this, continuation);
        }
        Object obj = tLSClientHandshake$negotiate$1.f168819p;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = tLSClientHandshake$negotiate$1.f168821r;
        ?? r6 = 1;
        try {
            if (i5 == 0) {
                ResultKt.m150695b(obj);
                digestM147777a = Digest.m147777a(this.digest);
                try {
                    digestM147777a.getState();
                    tLSClientHandshake$negotiate$1.f168815l = this;
                    tLSClientHandshake$negotiate$1.f168816m = digestM147777a;
                    i3 = 0;
                    tLSClientHandshake$negotiate$1.f168818o = 0;
                    tLSClientHandshake$negotiate$1.f168821r = 1;
                    if (m147865G(tLSClientHandshake$negotiate$1) == objF) {
                        return objF;
                    }
                    tLSClientHandshake = this;
                } catch (Throwable th) {
                    r2 = digestM147777a;
                    th = th;
                    r2.close();
                    throw th;
                }
            } else {
                if (i5 != 1) {
                    if (i5 == 2) {
                        i3 = tLSClientHandshake$negotiate$1.f168818o;
                        tLSClientHandshake2 = (TLSClientHandshake) tLSClientHandshake$negotiate$1.f168817n;
                        Digest digest = (Digest) tLSClientHandshake$negotiate$1.f168816m;
                        tLSClientHandshake = (TLSClientHandshake) tLSClientHandshake$negotiate$1.f168815l;
                        ResultKt.m150695b(obj);
                        r6 = digest;
                        tLSClientHandshake2.serverHello = (TLSServerHello) obj;
                        tLSServerHello = tLSClientHandshake.serverHello;
                        if (tLSServerHello == null) {
                            Intrinsics.m151734B("serverHello");
                            tLSServerHello = null;
                        }
                        tLSClientHandshake.m147868K(tLSServerHello);
                        tLSClientHandshake$negotiate$1.f168815l = tLSClientHandshake;
                        tLSClientHandshake$negotiate$1.f168816m = r6;
                        tLSClientHandshake$negotiate$1.f168817n = null;
                        tLSClientHandshake$negotiate$1.f168818o = i3;
                        tLSClientHandshake$negotiate$1.f168821r = 3;
                        if (tLSClientHandshake.m147886w(tLSClientHandshake$negotiate$1) == objF) {
                            return objF;
                        }
                        r4 = r6;
                        tLSClientHandshake3 = tLSClientHandshake;
                        tLSClientHandshake$negotiate$1.f168815l = r4;
                        tLSClientHandshake$negotiate$1.f168816m = null;
                        tLSClientHandshake$negotiate$1.f168818o = i3;
                        tLSClientHandshake$negotiate$1.f168821r = 4;
                        if (tLSClientHandshake3.m147859A(tLSClientHandshake$negotiate$1) == objF) {
                            return objF;
                        }
                        r2 = r4;
                        Unit unit = Unit.f175455a;
                        r2.close();
                        return Unit.f175455a;
                    }
                    if (i5 != 3) {
                        if (i5 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r2 = (Digest) tLSClientHandshake$negotiate$1.f168815l;
                        try {
                            ResultKt.m150695b(obj);
                            r2 = r2;
                            Unit unit2 = Unit.f175455a;
                            r2.close();
                            return Unit.f175455a;
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                r2.close();
                            } catch (Throwable th3) {
                                CloseableJVMKt.m148842a(th, th3);
                            }
                            throw th;
                        }
                    }
                    i3 = tLSClientHandshake$negotiate$1.f168818o;
                    r4 = (Digest) tLSClientHandshake$negotiate$1.f168816m;
                    tLSClientHandshake3 = (TLSClientHandshake) tLSClientHandshake$negotiate$1.f168815l;
                    try {
                        ResultKt.m150695b(obj);
                        r4 = r4;
                        tLSClientHandshake$negotiate$1.f168815l = r4;
                        tLSClientHandshake$negotiate$1.f168816m = null;
                        tLSClientHandshake$negotiate$1.f168818o = i3;
                        tLSClientHandshake$negotiate$1.f168821r = 4;
                        if (tLSClientHandshake3.m147859A(tLSClientHandshake$negotiate$1) == objF) {
                            return objF;
                        }
                        r2 = r4;
                        Unit unit3 = Unit.f175455a;
                        r2.close();
                        return Unit.f175455a;
                    } catch (Throwable th4) {
                        th = th4;
                        r2 = r4;
                        r2.close();
                        throw th;
                    }
                }
                i3 = tLSClientHandshake$negotiate$1.f168818o;
                Digest digest2 = (Digest) tLSClientHandshake$negotiate$1.f168816m;
                tLSClientHandshake = (TLSClientHandshake) tLSClientHandshake$negotiate$1.f168815l;
                ResultKt.m150695b(obj);
                digestM147777a = digest2;
            }
            tLSClientHandshake$negotiate$1.f168815l = tLSClientHandshake;
            tLSClientHandshake$negotiate$1.f168816m = digestM147777a;
            tLSClientHandshake$negotiate$1.f168817n = tLSClientHandshake;
            tLSClientHandshake$negotiate$1.f168818o = i3;
            tLSClientHandshake$negotiate$1.f168821r = 2;
            Object objM147860B = tLSClientHandshake.m147860B(tLSClientHandshake$negotiate$1);
            if (objM147860B == objF) {
                return objF;
            }
            r6 = digestM147777a;
            obj = objM147860B;
            tLSClientHandshake2 = tLSClientHandshake;
            tLSClientHandshake2.serverHello = (TLSServerHello) obj;
            tLSServerHello = tLSClientHandshake.serverHello;
            if (tLSServerHello == null) {
                Intrinsics.m151734B("serverHello");
                tLSServerHello = null;
            }
            tLSClientHandshake.m147868K(tLSServerHello);
            tLSClientHandshake$negotiate$1.f168815l = tLSClientHandshake;
            tLSClientHandshake$negotiate$1.f168816m = r6;
            tLSClientHandshake$negotiate$1.f168817n = null;
            tLSClientHandshake$negotiate$1.f168818o = i3;
            tLSClientHandshake$negotiate$1.f168821r = 3;
            if (tLSClientHandshake.m147886w(tLSClientHandshake$negotiate$1) == objF) {
                return objF;
            }
            r4 = r6;
            tLSClientHandshake3 = tLSClientHandshake;
            tLSClientHandshake$negotiate$1.f168815l = r4;
            tLSClientHandshake$negotiate$1.f168816m = null;
            tLSClientHandshake$negotiate$1.f168818o = i3;
            tLSClientHandshake$negotiate$1.f168821r = 4;
            if (tLSClientHandshake3.m147859A(tLSClientHandshake$negotiate$1) == objF) {
                return objF;
            }
            r2 = r4;
            Unit unit4 = Unit.f175455a;
            r2.close();
            return Unit.f175455a;
        } catch (Throwable th5) {
            th = th5;
            r2 = r6;
        }
    }
}
