package com.kursx.smartbook.translation;

import androidx.appcompat.widget.AppCompatImageView;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.server.text.TranslateTextUseCase;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "Lcom/kursx/smartbook/server/ServerTranslation;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.TranslationManager$translateWithServices$2", m151441f = "TranslationManager.kt", m151442l = {308, 392, 401, 404, 411, TTAdConstant.VIDEO_COVER_URL_CODE, TTAdConstant.PACKAGE_NAME_CODE, 426, 430, 456, 468, 477, 490}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class TranslationManager$translateWithServices$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ServerTranslation>, Object> {

    /* JADX INFO: renamed from: l */
    Object f120012l;

    /* JADX INFO: renamed from: m */
    Object f120013m;

    /* JADX INFO: renamed from: n */
    Object f120014n;

    /* JADX INFO: renamed from: o */
    Object f120015o;

    /* JADX INFO: renamed from: p */
    Object f120016p;

    /* JADX INFO: renamed from: q */
    int f120017q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ TranslationManager f120018r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ String f120019s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ Direction f120020t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ List f120021u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ AppCompatImageView f120022v;

    /* JADX INFO: renamed from: w */
    final /* synthetic */ String f120023w;

    /* JADX INFO: renamed from: x */
    final /* synthetic */ String f120024x;

    /* JADX INFO: renamed from: y */
    final /* synthetic */ TranslationType f120025y;

    /* JADX INFO: renamed from: z */
    final /* synthetic */ boolean f120026z;

    /* JADX INFO: renamed from: com.kursx.smartbook.translation.TranslationManager$translateWithServices$2$1 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.translation.TranslationManager$translateWithServices$2$1", m151441f = "TranslationManager.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C159071 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f120027l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ AppCompatImageView f120028m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C159071(AppCompatImageView appCompatImageView, Continuation continuation) {
            super(2, continuation);
            this.f120028m = appCompatImageView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C159071(this.f120028m, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C159071) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f120027l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            AppCompatImageView appCompatImageView = this.f120028m;
            if (appCompatImageView == null) {
                return null;
            }
            ViewExtensionsKt.m108797r(appCompatImageView);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f120029a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f120030b;

        static {
            int[] iArr = new int[WordTranslator.values().length];
            try {
                iArr[WordTranslator.YandexWord.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WordTranslator.Reverso.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WordTranslator.Oxford.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WordTranslator.GoogleWord.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WordTranslator.ChatGpt.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WordTranslator.Gemini.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[WordTranslator.Meta.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[WordTranslator.Mistral.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[WordTranslator.Claude.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f120029a = iArr;
            int[] iArr2 = new int[TextTranslator.values().length];
            try {
                iArr2[TextTranslator.Offline.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[TextTranslator.Nlp.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[TextTranslator.Papago.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[TextTranslator.YandexText.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[TextTranslator.GoogleText.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[TextTranslator.Text.ordinal()] = 6;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[TextTranslator.Microsoft.ordinal()] = 7;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[TextTranslator.Deep.ordinal()] = 8;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[TextTranslator.DeepL.ordinal()] = 9;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[TextTranslator.Gemini.ordinal()] = 10;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[TextTranslator.Meta.ordinal()] = 11;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[TextTranslator.Mistral.ordinal()] = 12;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[TextTranslator.ChatGpt.ordinal()] = 13;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[TextTranslator.Claude.ordinal()] = 14;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[TextTranslator.OpenRouter.ordinal()] = 15;
            } catch (NoSuchFieldError unused24) {
            }
            f120030b = iArr2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TranslationManager$translateWithServices$2(TranslationManager translationManager, String str, Direction direction, List list, AppCompatImageView appCompatImageView, String str2, String str3, TranslationType translationType, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.f120018r = translationManager;
        this.f120019s = str;
        this.f120020t = direction;
        this.f120021u = list;
        this.f120022v = appCompatImageView;
        this.f120023w = str2;
        this.f120024x = str3;
        this.f120025y = translationType;
        this.f120026z = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final TranslateTextUseCase m110157i(TranslationManager translationManager, Translator translator, boolean z2) {
        return new TranslateTextUseCase(translationManager.applicationScope, translator, translationManager.offlineTranslationRepository, translationManager.com.ironsource.zk.a java.lang.String, translationManager.networkManager, translationManager.textTranslationRepository, translationManager.purchasesChecker, z2, translationManager.encrData, translationManager.offlineTranslationResponse);
    }

    /* JADX INFO: renamed from: k */
    private static final TranslateTextUseCase m110158k(Lazy lazy) {
        return (TranslateTextUseCase) lazy.getValue();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TranslationManager$translateWithServices$2(this.f120018r, this.f120019s, this.f120020t, this.f120021u, this.f120022v, this.f120023w, this.f120024x, this.f120025y, this.f120026z, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TranslationManager$translateWithServices$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:173:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:175:0x04ea A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:176:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:182:0x051b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:183:0x051c  */
    /* JADX WARN: Code duplicated, block: B:186:0x0527 A[Catch: all -> 0x00b2, IOException -> 0x00b5, NetworkException -> 0x00b8, AllDomainsException -> 0x00bd, TranslationException -> 0x00c0, CancellationException -> 0x00c3, HttpException -> 0x00c6, NotSubscribedException -> 0x00cc, CheckInternetConnection -> 0x00cf, TRY_LEAVE, TryCatch #20 {NotSubscribedException -> 0x00cc, TranslationException -> 0x00c0, blocks: (B:177:0x04ef, B:178:0x04f1, B:180:0x0515, B:184:0x0523, B:186:0x0527, B:15:0x00ad, B:34:0x00e8), top: B:309:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:188:0x053e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:189:0x053f A[PHI: r0
      0x053f: PHI (r0v52 com.kursx.smartbook.server.ServerTranslation) = (r0v54 com.kursx.smartbook.server.ServerTranslation), (r0v180 com.kursx.smartbook.server.ServerTranslation) binds: [B:187:0x053c, B:15:0x00ad] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x022d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0240  */
    /* JADX WARN: Code duplicated, block: B:96:0x0292  */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x00d0: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:31:0x00cf */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x00b9: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:21:0x00b8 */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x00c7: MOVE (r12 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:29:0x00c7 */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x00c8: MOVE (r7 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:29:0x00c7 */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00ba: MOVE (r2 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:21:0x00b8 */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00c9: MOVE (r6 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:29:0x00c7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:219:0x0624 -> B:221:0x0627). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:289:0x0877 -> B:225:0x0645). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:290:0x088f -> B:225:0x0645). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r31) {
        /*
            Method dump skipped, instruction units count: 2354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.translation.TranslationManager$translateWithServices$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
