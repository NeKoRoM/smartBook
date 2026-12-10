package ru.yoomoney.sdk.yoopinning;

import android.content.Context;
import com.json.C13474fc;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.CloseableKt;
import kotlin.p400io.TextStreamsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jose4j.base64url.Base64Url;
import org.jose4j.jws.JsonWebSignature;
import org.jose4j.keys.AesKey;
import org.jose4j.lang.IntegrityException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u0000 12\u00020\u0001:\u00011B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0013\u001a\u00020\u0014H\u0082 J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00182\u0006\u0010\u0019\u001a\u00020\u0014H\u0002J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u0018H\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u0014H\u0002J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u0018H\u0002J\t\u0010!\u001a\u00020\u0014H\u0082 J0\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00140\u00182\u0006\u0010#\u001a\u00020\u00142\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00180%H\u0002J\t\u0010&\u001a\u00020\u0014H\u0082 J\t\u0010'\u001a\u00020\u0014H\u0082 J\t\u0010(\u001a\u00020\u0014H\u0082 J\b\u0010)\u001a\u00020*H\u0016J$\u0010+\u001a\u00020*2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00140\u00182\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00140\u0018H\u0002J\t\u0010.\u001a\u00020\u0014H\u0082 J\u0018\u0010/\u001a\u00020*2\u0006\u00100\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u0014H\u0002R!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011¨\u00062"}, m150671d2 = {"Lru/yoomoney/sdk/yoopinning/CertRepositoryImpl;", "Lru/yoomoney/sdk/yoopinning/CertRepository;", "context", "Landroid/content/Context;", "coroutineDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "(Landroid/content/Context;Lkotlinx/coroutines/CoroutineDispatcher;)V", "certificates", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lru/yoomoney/sdk/yoopinning/CertificatesLists;", "getCertificates", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "certificates$delegate", "Lkotlin/Lazy;", "secretKey", "Lorg/jose4j/keys/AesKey;", "getSecretKey", "()Lorg/jose4j/keys/AesKey;", "secretKey$delegate", "blackEncryptedCerts", "", "checkSignature", "value", "decryptCerts", "", "encryptedCerts", "getBlackList", "getPublicKey", "Ljava/security/Key;", "kid", "Lru/yoomoney/sdk/yoopinning/KidType;", "getServerAnswer", "getWhiteList", "primaryKey", "readList", C13474fc.c.f100190b, "decrypt", "Lkotlin/Function1;", "secondaryKey", "secretAppKey", "secretCertKey", "updateCertificates", "", "updateLists", "blackList", "whiteList", "whiteEncryptedCerts", "writeToFile", "data", "Companion", "yoopinning_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class CertRepositoryImpl implements CertRepository {

    @NotNull
    private static final String BLACK_CERT_LIST = "black_cert_list";

    @NotNull
    private static final String BLACK_KEY_LIST = "black_key_list";

    @NotNull
    private static final String WHITE_CERT_LIST = "white_cert_list";

    /* JADX INFO: renamed from: certificates$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy certificates;

    @NotNull
    private final Context context;

    @NotNull
    private final CoroutineDispatcher coroutineDispatcher;

    /* JADX INFO: renamed from: secretKey$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy secretKey;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KidType.values().length];
            iArr[KidType.PRIMARY.ordinal()] = 1;
            iArr[KidType.SECONDARY.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.yoopinning.CertRepositoryImpl$updateCertificates$1 */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.yoopinning.CertRepositoryImpl$updateCertificates$1", m151441f = "CertRepository.kt", m151442l = {50}, m151443m = "invokeSuspend")
    static final class C278901 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f194317l;

        /* JADX INFO: renamed from: ru.yoomoney.sdk.yoopinning.CertRepositoryImpl$updateCertificates$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes4.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
        @DebugMetadata(m151440c = "ru.yoomoney.sdk.yoopinning.CertRepositoryImpl$updateCertificates$1$1", m151441f = "CertRepository.kt", m151442l = {IronSourceConstants.SET_META_DATA_AFTER_INIT}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f194319l;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ CertRepositoryImpl f194320m;

            /* JADX INFO: renamed from: ru.yoomoney.sdk.yoopinning.CertRepositoryImpl$updateCertificates$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: loaded from: classes.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
            @DebugMetadata(m151440c = "ru.yoomoney.sdk.yoopinning.CertRepositoryImpl$updateCertificates$1$1$1", m151441f = "CertRepository.kt", m151442l = {58}, m151443m = "invokeSuspend")
            static final class C284061 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: l */
                int f194321l;

                /* JADX INFO: renamed from: m */
                final /* synthetic */ CertRepositoryImpl f194322m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C284061(CertRepositoryImpl certRepositoryImpl, Continuation continuation) {
                    super(2, continuation);
                    this.f194322m = certRepositoryImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C284061(this.f194322m, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                    return ((C284061) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws JSONException, BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, FileNotFoundException, InvalidAlgorithmParameterException {
                    Object objF = IntrinsicsKt.m151432f();
                    int i3 = this.f194321l;
                    if (i3 == 0) {
                        ResultKt.m150695b(obj);
                        CertificatesListResponse certificatesListResponseFromJson = CertificatesListResponse.INSTANCE.fromJson(this.f194322m.checkSignature(this.f194322m.getServerAnswer()));
                        List<String> whiteList = certificatesListResponseFromJson.getWhiteList();
                        this.f194322m.updateLists(certificatesListResponseFromJson.getBlackList(), whiteList);
                        MutableStateFlow<CertificatesLists> certificates = this.f194322m.getCertificates();
                        CertificatesLists certificatesLists = new CertificatesLists(this.f194322m.getWhiteList(), this.f194322m.getBlackList());
                        this.f194321l = 1;
                        if (certificates.emit(certificatesLists, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i3 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj);
                    }
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CertRepositoryImpl certRepositoryImpl, Continuation continuation) {
                super(2, continuation);
                this.f194320m = certRepositoryImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.f194320m, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f194319l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    CoroutineDispatcher coroutineDispatcher = this.f194320m.coroutineDispatcher;
                    C284061 c284061 = new C284061(this.f194320m, null);
                    this.f194319l = 1;
                    if (BuildersKt.m158288g(coroutineDispatcher, c284061, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                return Unit.f175455a;
            }
        }

        C278901(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CertRepositoryImpl.this.new C278901(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C278901) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f194317l;
            try {
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(CertRepositoryImpl.this, null);
                    this.f194317l = 1;
                    if (CoroutineScopeKt.m158413g(anonymousClass1, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            return Unit.f175455a;
        }
    }

    static {
        System.loadLibrary("native-keys-pinning-container");
    }

    public CertRepositoryImpl(@NotNull Context context, @NotNull CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(coroutineDispatcher, "coroutineDispatcher");
        this.context = context;
        this.coroutineDispatcher = coroutineDispatcher;
        this.secretKey = LazyKt.m150666b(new Function0<AesKey>() { // from class: ru.yoomoney.sdk.yoopinning.CertRepositoryImpl$secretKey$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AesKey invoke() {
                CryptUtils cryptUtils = CryptUtils.INSTANCE;
                return new AesKey(Base64Url.m163811g(cryptUtils.decryptCertSecretKey$yoopinning_release(cryptUtils.decodeAppSecretKey$yoopinning_release(this.f194316g.secretAppKey()), this.f194316g.secretCertKey())));
            }
        });
        this.certificates = LazyKt.m150666b(new Function0<MutableStateFlow<CertificatesLists>>() { // from class: ru.yoomoney.sdk.yoopinning.CertRepositoryImpl$certificates$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final MutableStateFlow invoke() {
                return StateFlowKt.m159308a(new CertificatesLists(this.f194314g.getWhiteList(), this.f194314g.getBlackList()));
            }
        });
    }

    private final native String blackEncryptedCerts();

    /* JADX INFO: Access modifiers changed from: private */
    public final String checkSignature(String value) throws IntegrityException, PinningException.SignatureNotVerifyException {
        JsonWebSignature jsonWebSignature = new JsonWebSignature();
        jsonWebSignature.m164033q(value);
        KidType.Companion companion = KidType.INSTANCE;
        String strM164028j = jsonWebSignature.m164028j();
        Intrinsics.m151743i(strM164028j, "jws.keyIdHeaderValue");
        jsonWebSignature.m164037v(getPublicKey(companion.fromString(strM164028j)));
        if (!jsonWebSignature.m163997L()) {
            throw PinningException.SignatureNotVerifyException.INSTANCE;
        }
        String strM163990C = jsonWebSignature.m163990C();
        Intrinsics.m151743i(strM163990C, "jws.payload");
        return strM163990C;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> decryptCerts(String encryptedCerts) {
        return encryptedCerts.length() == 0 ? CollectionsKt.m151042n() : StringsKt.m157995O0(CryptUtils.INSTANCE.decrypt$yoopinning_release(encryptedCerts, getSecretKey()), new String[]{StringUtils.COMMA}, false, 0, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> getBlackList() {
        try {
            List<String> list = readList(BLACK_CERT_LIST, new CertRepositoryImpl$getBlackList$cachedList$1(this));
            if (list.isEmpty()) {
                list = decryptCerts(blackEncryptedCerts());
            }
            return list;
        } catch (Exception e3) {
            e3.printStackTrace();
            return CollectionsKt.m151042n();
        }
    }

    private final Key getPublicKey(KidType kid) throws BadPaddingException, PinningException.KeyInBlackListException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, FileNotFoundException, InvalidAlgorithmParameterException {
        List<String> list = readList(BLACK_KEY_LIST, new Function1<String, List<? extends String>>() { // from class: ru.yoomoney.sdk.yoopinning.CertRepositoryImpl$getPublicKey$blackKeyList$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String data) {
                Intrinsics.m151744j(data, "data");
                return StringsKt.m157995O0(data, new String[]{StringUtils.COMMA}, false, 0, 6, null);
            }
        });
        String strPrimaryKey = primaryKey();
        int i3 = WhenMappings.$EnumSwitchMapping$0[kid.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (!list.contains(CryptUtils.INSTANCE.decrypt$yoopinning_release(strPrimaryKey, getSecretKey()))) {
                List listR1 = CollectionsKt.m151143r1(list);
                listR1.add(strPrimaryKey);
                Unit unit = Unit.f175455a;
                writeToFile(CollectionsKt.m151091E0(listR1, StringUtils.COMMA, null, null, 0, null, null, 62, null), BLACK_KEY_LIST);
            }
            strPrimaryKey = secondaryKey();
        }
        String strDecrypt$yoopinning_release = CryptUtils.INSTANCE.decrypt$yoopinning_release(strPrimaryKey, getSecretKey());
        if (list.contains(strDecrypt$yoopinning_release)) {
            throw PinningException.KeyInBlackListException.INSTANCE;
        }
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64Url.m163811g(strDecrypt$yoopinning_release)));
        Intrinsics.m151743i(publicKeyGeneratePublic, "factory.generatePublic(pubKeySpec)");
        return publicKeyGeneratePublic;
    }

    private final AesKey getSecretKey() {
        return (AesKey) this.secretKey.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getServerAnswer() {
        return new CertificateRequest(new ETagRepositoryImpl(this.context)).getCertificates(this.context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> getWhiteList() {
        try {
            List<String> list = readList(WHITE_CERT_LIST, new CertRepositoryImpl$getWhiteList$cachedList$1(this));
            if (list.isEmpty()) {
                list = decryptCerts(whiteEncryptedCerts());
            }
            return list;
        } catch (Exception e3) {
            e3.printStackTrace();
            return CollectionsKt.m151042n();
        }
    }

    private final native String primaryKey();

    private final List<String> readList(String fileName, Function1<? super String, ? extends List<String>> decrypt) {
        try {
            FileInputStream stream = this.context.openFileInput(fileName);
            try {
                Intrinsics.m151743i(stream, "stream");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(stream, Charsets.UTF_8), Segment.SIZE);
                try {
                    String strM151523e = TextStreamsKt.m151523e(bufferedReader);
                    CloseableKt.m151481a(bufferedReader, null);
                    List<String> list = (List) decrypt.invoke(strM151523e);
                    CloseableKt.m151481a(stream, null);
                    return list;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.m151481a(bufferedReader, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.m151481a(stream, th3);
                    throw th4;
                }
            }
        } catch (FileNotFoundException unused) {
            return CollectionsKt.m151042n();
        } catch (Exception e3) {
            e3.printStackTrace();
            return CollectionsKt.m151042n();
        }
    }

    private final native String secondaryKey();

    /* JADX INFO: Access modifiers changed from: private */
    public final native String secretAppKey();

    /* JADX INFO: Access modifiers changed from: private */
    public final native String secretCertKey();

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateLists(List<String> blackList, List<String> whiteList) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, FileNotFoundException, InvalidAlgorithmParameterException {
        CryptUtils cryptUtils = CryptUtils.INSTANCE;
        String strEncrypt$yoopinning_release = cryptUtils.encrypt$yoopinning_release(CollectionsKt.m151091E0(whiteList, StringUtils.COMMA, null, null, 0, null, null, 62, null), getSecretKey());
        writeToFile(cryptUtils.encrypt$yoopinning_release(CollectionsKt.m151091E0(blackList, StringUtils.COMMA, null, null, 0, null, null, 62, null), getSecretKey()), BLACK_CERT_LIST);
        writeToFile(strEncrypt$yoopinning_release, WHITE_CERT_LIST);
    }

    private final native String whiteEncryptedCerts();

    private final void writeToFile(String data, String fileName) throws FileNotFoundException {
        FileOutputStream fileOutputStreamOpenFileOutput = this.context.openFileOutput(fileName, 0);
        try {
            Charset charset = Charsets.UTF_8;
            if (data == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes = data.getBytes(charset);
            Intrinsics.m151743i(bytes, "(this as java.lang.String).getBytes(charset)");
            fileOutputStreamOpenFileOutput.write(bytes);
            Unit unit = Unit.f175455a;
            CloseableKt.m151481a(fileOutputStreamOpenFileOutput, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(fileOutputStreamOpenFileOutput, th);
                throw th2;
            }
        }
    }

    @Override // ru.yoomoney.sdk.yoopinning.CertRepository
    @NotNull
    public MutableStateFlow<CertificatesLists> getCertificates() {
        return (MutableStateFlow) this.certificates.getValue();
    }

    @Override // ru.yoomoney.sdk.yoopinning.CertRepository
    public void updateCertificates() {
        BuildersKt__Builders_commonKt.m158294d(CoroutineScopeKt.m158407a(JobKt__JobKt.m158541b(null, 1, null)), null, null, new C278901(null), 3, null);
    }
}
