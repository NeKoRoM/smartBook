package com.kursx.smartbook.p211db.repository;

import android.content.Context;
import com.json.C12918ad;
import com.json.C13832nb;
import com.kursx.smartbook.p211db.SynchronizationApp;
import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.dto.WordCard;
import com.kursx.smartbook.shared.preferences.Colors;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: loaded from: classes9.dex */
@Singleton
@Metadata(m150670d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B=\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J*\u0010\u001d\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ&\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100 2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018H\u0096@¢\u0006\u0004\b!\u0010\"J\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00180#2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b$\u0010%J+\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00180 H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020(2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b+\u0010,J\u0018\u0010-\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b-\u0010\u0017J3\u00101\u001a\u0016\u0012\u0004\u0012\u00020\u0018\u0018\u00010/j\n\u0012\u0004\u0012\u00020\u0018\u0018\u0001`02\u0006\u0010.\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018H\u0016¢\u0006\u0004\b1\u00102J!\u00103\u001a\u0004\u0018\u00010\u00182\u0006\u0010.\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018H\u0016¢\u0006\u0004\b3\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00105R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00106R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00107R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00108R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00109R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010:R<\u0010?\u001a*\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180<0;j\u0014\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180<`=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010>R\u0014\u0010B\u001a\u00020(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010A¨\u0006C"}, m150671d2 = {"Lcom/kursx/smartbook/db/repository/WordsRepositoryImpl;", "Lcom/kursx/smartbook/db/repository/WordsRepository;", "Lcom/kursx/smartbook/db/dao/WordsDao;", "wordsDao", "Lcom/kursx/smartbook/db/dao/WordSelector;", "wordSelector", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Landroid/content/Context;", "context", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "<init>", "(Lcom/kursx/smartbook/db/dao/WordsDao;Lcom/kursx/smartbook/db/dao/WordSelector;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/preferences/Colors;Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;)V", "Lcom/kursx/smartbook/shared/dto/WordCard;", "wordCard", "Lkotlinx/coroutines/Job;", C13832nb.f102296q, "(Lcom/kursx/smartbook/shared/dto/WordCard;)Lkotlinx/coroutines/Job;", "", "m", "(Lcom/kursx/smartbook/shared/dto/WordCard;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "language", "text", "", "posIndex", "h", "(Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "word", "", "g", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/SharedFlow;", "f", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/SharedFlow;", "tags", "Lkotlin/Result;", "", "c", "(Lcom/kursx/smartbook/shared/dto/WordCard;Ljava/util/List;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/shared/dto/WordCard;)Z", "e", C12918ad.f95477p, "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/kursx/smartbook/db/dao/WordsDao;", "Lcom/kursx/smartbook/db/dao/WordSelector;", "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/shared/preferences/Colors;", "Landroid/content/Context;", "Lkotlinx/coroutines/CoroutineScope;", "Ljava/util/HashMap;", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "dataChangedFlow", "l", "()Z", "working", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class WordsRepositoryImpl implements WordsRepository {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final WordsDao wordsDao;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final WordSelector wordSelector;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final HashMap dataChangedFlow;

    /* JADX INFO: renamed from: com.kursx.smartbook.db.repository.WordsRepositoryImpl$1 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.WordsRepositoryImpl$1", m151441f = "WordsRepository.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C145771 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f108156l;

        C145771(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WordsRepositoryImpl.this.new C145771(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C145771) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f108156l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            WordsRepositoryImpl.this.wordsDao.mo101481h(WordsRepositoryImpl.this.wordSelector);
            return Unit.f175455a;
        }
    }

    public WordsRepositoryImpl(WordsDao wordsDao, WordSelector wordSelector, Preferences prefs, Colors colors, Context context, CoroutineScope applicationScope) {
        Intrinsics.m151744j(wordsDao, "wordsDao");
        Intrinsics.m151744j(wordSelector, "wordSelector");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(applicationScope, "applicationScope");
        this.wordsDao = wordsDao;
        this.wordSelector = wordSelector;
        this.prefs = prefs;
        this.colors = colors;
        this.context = context;
        this.applicationScope = applicationScope;
        this.dataChangedFlow = new HashMap();
        BuildersKt__Builders_commonKt.m158294d(applicationScope, null, null, new C145771(null), 3, null);
    }

    /* JADX INFO: renamed from: l */
    private final boolean m101663l() {
        return this.colors.m108904i(this.context) != this.colors.m108900d(this.context) || (this.prefs.m104944e(SBKey.SYNCHRONIZATION.f112724c, SynchronizationApp.SmartBook.getId()) == SynchronizationApp.SmartDictionary.getId() && this.prefs.m104949j(KeyValue.INSTANCE.m104908h()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final Object m101664m(WordCard wordCard, Continuation continuation) {
        HashMap map = this.dataChangedFlow;
        String lang = wordCard.getLang();
        Object objM159283b = map.get(lang);
        if (objM159283b == null) {
            objM159283b = SharedFlowKt.m159283b(0, 0, null, 7, null);
            map.put(lang, objM159283b);
        }
        Object objEmit = ((MutableSharedFlow) objM159283b).emit(wordCard.getText(), continuation);
        return objEmit == IntrinsicsKt.m151432f() ? objEmit : Unit.f175455a;
    }

    /* JADX INFO: renamed from: n */
    private final Job m101665n(WordCard wordCard) {
        return BuildersKt__Builders_commonKt.m158294d(this.applicationScope, null, null, new WordsRepositoryImpl$refreshWordCard$1(this, wordCard, null), 3, null);
    }

    @Override // com.kursx.smartbook.p211db.repository.WordsRepository
    /* JADX INFO: renamed from: a */
    public String mo101652a(String lang, String word) {
        Intrinsics.m151744j(lang, "lang");
        Intrinsics.m151744j(word, "word");
        if (m101663l()) {
            return this.wordSelector.mo101472a(lang, word);
        }
        return null;
    }

    @Override // com.kursx.smartbook.p211db.repository.WordsRepository
    /* JADX INFO: renamed from: b */
    public boolean mo101653b(WordCard wordCard) {
        Intrinsics.m151744j(wordCard, "wordCard");
        boolean zMo101477b = this.wordsDao.mo101477b(wordCard);
        if (m101663l() && zMo101477b) {
            m101665n(wordCard);
        }
        return zMo101477b;
    }

    @Override // com.kursx.smartbook.p211db.repository.WordsRepository
    /* JADX INFO: renamed from: c */
    public Object mo101654c(WordCard wordCard, List tags) {
        Intrinsics.m151744j(wordCard, "wordCard");
        Intrinsics.m151744j(tags, "tags");
        Object objMo101478c = this.wordsDao.mo101478c(wordCard, tags);
        if (Result.m150691i(objMo101478c)) {
            ((Boolean) objMo101478c).booleanValue();
            if (m101663l()) {
                m101665n(wordCard);
            }
        }
        return objMo101478c;
    }

    @Override // com.kursx.smartbook.p211db.repository.WordsRepository
    /* JADX INFO: renamed from: d */
    public ArrayList mo101655d(String lang, String word) {
        Intrinsics.m151744j(lang, "lang");
        Intrinsics.m151744j(word, "word");
        return this.wordSelector.mo101474d(lang, word);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0081  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.kursx.smartbook.p211db.repository.WordsRepository
    /* JADX INFO: renamed from: e */
    public Object mo101656e(WordCard wordCard, Continuation continuation) {
        WordsRepositoryImpl$delete$1 wordsRepositoryImpl$delete$1;
        WordsRepositoryImpl wordsRepositoryImpl;
        WordsRepositoryImpl wordsRepositoryImpl2;
        if (continuation instanceof WordsRepositoryImpl$delete$1) {
            wordsRepositoryImpl$delete$1 = (WordsRepositoryImpl$delete$1) continuation;
            int i3 = wordsRepositoryImpl$delete$1.f108163q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                wordsRepositoryImpl$delete$1.f108163q = i3 - Integer.MIN_VALUE;
            } else {
                wordsRepositoryImpl$delete$1 = new WordsRepositoryImpl$delete$1(this, continuation);
            }
        } else {
            wordsRepositoryImpl$delete$1 = new WordsRepositoryImpl$delete$1(this, continuation);
        }
        Object obj = wordsRepositoryImpl$delete$1.f108161o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = wordsRepositoryImpl$delete$1.f108163q;
        if (i4 != 0) {
            if (i4 == 1) {
                wordCard = (WordCard) wordsRepositoryImpl$delete$1.f108159m;
                wordsRepositoryImpl = (WordsRepositoryImpl) wordsRepositoryImpl$delete$1.f108158l;
                ResultKt.m150695b(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wordCard = (WordCard) wordsRepositoryImpl$delete$1.f108159m;
                wordsRepositoryImpl2 = (WordsRepositoryImpl) wordsRepositoryImpl$delete$1.f108158l;
                ResultKt.m150695b(obj);
            }
            if (wordsRepositoryImpl2.m101663l()) {
                BuildersKt__Builders_commonKt.m158294d(wordsRepositoryImpl2.applicationScope, null, null, new WordsRepositoryImpl$delete$2$1(wordsRepositoryImpl2, wordCard, null), 3, null);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        WordsDao wordsDao = this.wordsDao;
        wordsRepositoryImpl$delete$1.f108158l = this;
        wordsRepositoryImpl$delete$1.f108159m = wordCard;
        wordsRepositoryImpl$delete$1.f108163q = 1;
        if (wordsDao.mo101479e(wordCard, wordsRepositoryImpl$delete$1) == objF) {
            return objF;
        }
        wordsRepositoryImpl = this;
        Unit unit = Unit.f175455a;
        WordSelector wordSelector = wordsRepositoryImpl.wordSelector;
        String lang = wordCard.getLang();
        String text = wordCard.getText();
        wordsRepositoryImpl$delete$1.f108158l = wordsRepositoryImpl;
        wordsRepositoryImpl$delete$1.f108159m = wordCard;
        wordsRepositoryImpl$delete$1.f108160n = unit;
        wordsRepositoryImpl$delete$1.f108163q = 2;
        if (wordSelector.mo101473b(lang, text, wordsRepositoryImpl$delete$1) == objF) {
            return objF;
        }
        wordsRepositoryImpl2 = wordsRepositoryImpl;
        if (wordsRepositoryImpl2.m101663l()) {
            BuildersKt__Builders_commonKt.m158294d(wordsRepositoryImpl2.applicationScope, null, null, new WordsRepositoryImpl$delete$2$1(wordsRepositoryImpl2, wordCard, null), 3, null);
        }
        return Unit.f175455a;
    }

    @Override // com.kursx.smartbook.p211db.repository.WordsRepository
    /* JADX INFO: renamed from: f */
    public SharedFlow mo101657f(String language) {
        Intrinsics.m151744j(language, "language");
        HashMap map = this.dataChangedFlow;
        Object objM159283b = map.get(language);
        if (objM159283b == null) {
            objM159283b = SharedFlowKt.m159283b(0, 0, null, 7, null);
            map.put(language, objM159283b);
        }
        return FlowKt.m159097b((MutableSharedFlow) objM159283b);
    }

    @Override // com.kursx.smartbook.p211db.repository.WordsRepository
    /* JADX INFO: renamed from: g */
    public Object mo101658g(String str, String str2, Continuation continuation) {
        return this.wordsDao.mo101480g(str, str2, continuation);
    }

    @Override // com.kursx.smartbook.p211db.repository.WordsRepository
    /* JADX INFO: renamed from: h */
    public Object mo101659h(String str, String str2, int i3, Continuation continuation) {
        return this.wordsDao.mo101482i(str, i3, str2, continuation);
    }
}
