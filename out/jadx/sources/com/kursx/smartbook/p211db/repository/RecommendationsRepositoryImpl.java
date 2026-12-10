package com.kursx.smartbook.p211db.repository;

import androidx.core.app.NotificationCompat;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.database.dao.KnownWordsDao;
import com.kursx.smartbook.database.dao.RecommendationsDao;
import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.p211db.table.RecommendationEntity;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import tables.Recommendation;

/* JADX INFO: loaded from: classes2.dex */
@Singleton
@Metadata(m150670d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B;\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\"\u0010#J \u0010$\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b&\u0010'J\u0018\u0010(\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0012H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b,\u0010'J%\u00100\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00120.j\b\u0012\u0004\u0012\u00020\u0012`/0-H\u0016¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00109R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010:R<\u0010?\u001a*\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0<0;j\u0014\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0<`=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010>RP\u0010B\u001a>\u0012\u0004\u0012\u00020\u001c\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c0@j\b\u0012\u0004\u0012\u00020\u001c`A0;j\u001e\u0012\u0004\u0012\u00020\u001c\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c0@j\b\u0012\u0004\u0012\u00020\u001c`A`=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010>R\u0014\u0010E\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010D¨\u0006F"}, m150671d2 = {"Lcom/kursx/smartbook/db/repository/RecommendationsRepositoryImpl;", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "Lcom/kursx/smartbook/database/dao/RecommendationsDao;", "dao", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/db/dao/WordSelector;", "wordSelector", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/database/dao/KnownWordsDao;", "knowWordsDao", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/database/dao/RecommendationsDao;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/db/dao/WordSelector;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/database/dao/KnownWordsDao;)V", "Ltables/Recommendation;", NotificationCompat.CATEGORY_RECOMMENDATION, "Lcom/kursx/smartbook/db/table/RecommendationEntity;", "t", "(Ltables/Recommendation;)Lcom/kursx/smartbook/db/table/RecommendationEntity;", "", "l", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enabled", "", "e", "(Z)V", "", "language", "Lkotlinx/coroutines/flow/SharedFlow;", "f", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/SharedFlow;", "word", "h", "(Ljava/lang/String;Ljava/lang/String;)Z", "r", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "(Ljava/lang/String;Ljava/lang/String;)V", "g", "(Lcom/kursx/smartbook/db/table/RecommendationEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CampaignEx.JSON_KEY_AD_K, "(Lcom/kursx/smartbook/db/table/RecommendationEntity;)V", "a", "Lkotlinx/coroutines/flow/Flow;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "j", "()Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/CoroutineScope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/database/dao/RecommendationsDao;", "c", "Lcom/kursx/smartbook/prefs/Preferences;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/db/dao/WordSelector;", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "Lcom/kursx/smartbook/database/dao/KnownWordsDao;", "Ljava/util/HashMap;", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "dataChangedFlow", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "map", "s", "()Z", "working", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RecommendationsRepositoryImpl implements RecommendationsRepository {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final RecommendationsDao dao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final WordSelector wordSelector;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final KnownWordsDao knowWordsDao;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final HashMap dataChangedFlow;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final HashMap map;

    /* JADX INFO: renamed from: com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$1 */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$1", m151441f = "RecommendationsRepository.kt", m151442l = {67, 68}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C145731 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        Object f108088l;

        /* JADX INFO: renamed from: m */
        Object f108089m;

        /* JADX INFO: renamed from: n */
        int f108090n;

        C145731(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return RecommendationsRepositoryImpl.this.new C145731(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C145731) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0045  */
        /* JADX WARN: Code duplicated, block: B:18:0x006e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:22:0x0080 A[LOOP:0: B:20:0x007a->B:22:0x0080, LOOP_END] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x006c -> B:19:0x006f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
                int r1 = r7.f108090n
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                java.lang.Object r1 = r7.f108089m
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object r3 = r7.f108088l
                java.util.Iterator r3 = (java.util.Iterator) r3
                kotlin.ResultKt.m150695b(r8)
                goto L6f
            L1a:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L22:
                kotlin.ResultKt.m150695b(r8)
                goto L38
            L26:
                kotlin.ResultKt.m150695b(r8)
                com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl r8 = com.kursx.smartbook.p211db.repository.RecommendationsRepositoryImpl.this
                com.kursx.smartbook.database.dao.RecommendationsDao r8 = com.kursx.smartbook.p211db.repository.RecommendationsRepositoryImpl.m101629b(r8)
                r7.f108090n = r3
                java.lang.Object r8 = r8.mo101214g(r7)
                if (r8 != r0) goto L38
                return r0
            L38:
                java.util.List r8 = (java.util.List) r8
                java.util.Iterator r8 = r8.iterator()
                r3 = r8
            L3f:
                boolean r8 = r3.hasNext()
                if (r8 == 0) goto Laf
                java.lang.Object r8 = r3.next()
                r1 = r8
                java.lang.String r1 = (java.lang.String) r1
                com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl r8 = com.kursx.smartbook.p211db.repository.RecommendationsRepositoryImpl.this
                com.kursx.smartbook.database.dao.RecommendationsDao r8 = com.kursx.smartbook.p211db.repository.RecommendationsRepositoryImpl.m101629b(r8)
                com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl r4 = com.kursx.smartbook.p211db.repository.RecommendationsRepositoryImpl.this
                com.kursx.smartbook.prefs.Preferences r4 = com.kursx.smartbook.p211db.repository.RecommendationsRepositoryImpl.m101633n(r4)
                com.kursx.smartbook.prefs.KeyValue$Companion r5 = com.kursx.smartbook.prefs.KeyValue.INSTANCE
                com.kursx.smartbook.prefs.KeyValue r5 = r5.m104918r()
                int r4 = r4.m104943d(r5)
                r7.f108088l = r3
                r7.f108089m = r1
                r7.f108090n = r2
                java.lang.Object r8 = r8.mo101211d(r1, r4, r7)
                if (r8 != r0) goto L6f
                return r0
            L6f:
                java.lang.Iterable r8 = (java.lang.Iterable) r8
                java.util.HashSet r4 = new java.util.HashSet
                r4.<init>()
                java.util.Iterator r8 = r8.iterator()
            L7a:
                boolean r5 = r8.hasNext()
                if (r5 == 0) goto L95
                java.lang.Object r5 = r8.next()
                java.lang.String r5 = (java.lang.String) r5
                java.util.Locale r6 = java.util.Locale.ROOT
                java.lang.String r5 = r5.toLowerCase(r6)
                java.lang.String r6 = "toLowerCase(...)"
                kotlin.jvm.internal.Intrinsics.m151743i(r5, r6)
                r4.add(r5)
                goto L7a
            L95:
                com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl r8 = com.kursx.smartbook.p211db.repository.RecommendationsRepositoryImpl.this
                java.util.HashMap r8 = com.kursx.smartbook.p211db.repository.RecommendationsRepositoryImpl.m101632m(r8)
                r8.put(r1, r4)
                com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl r8 = com.kursx.smartbook.p211db.repository.RecommendationsRepositoryImpl.this
                java.util.HashMap r8 = com.kursx.smartbook.p211db.repository.RecommendationsRepositoryImpl.m101630c(r8)
                r4 = 7
                r5 = 0
                r6 = 0
                kotlinx.coroutines.flow.MutableSharedFlow r4 = kotlinx.coroutines.flow.SharedFlowKt.m159283b(r5, r5, r6, r4, r6)
                r8.put(r1, r4)
                goto L3f
            Laf:
                kotlin.Unit r8 = kotlin.Unit.f175455a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.p211db.repository.RecommendationsRepositoryImpl.C145731.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public RecommendationsRepositoryImpl(CoroutineScope applicationScope, RecommendationsDao dao, Preferences prefs, WordSelector wordSelector, PurchasesChecker purchasesChecker, KnownWordsDao knowWordsDao) {
        Intrinsics.m151744j(applicationScope, "applicationScope");
        Intrinsics.m151744j(dao, "dao");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(wordSelector, "wordSelector");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(knowWordsDao, "knowWordsDao");
        this.applicationScope = applicationScope;
        this.dao = dao;
        this.prefs = prefs;
        this.wordSelector = wordSelector;
        this.purchasesChecker = purchasesChecker;
        this.knowWordsDao = knowWordsDao;
        this.dataChangedFlow = new HashMap();
        this.map = new HashMap();
        BuildersKt__Builders_commonKt.m158294d(applicationScope, Dispatchers.m158453a(), null, new C145731(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:50:0x0113  */
    /* JADX WARN: Code duplicated, block: B:62:0x015a  */
    /* JADX WARN: Code duplicated, block: B:68:0x016f  */
    /* JADX INFO: renamed from: s */
    public final boolean m101637s() {
        boolean zAfter;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String subscriptionEnd;
        String email;
        if (!this.prefs.m104950k(SBKey.SETTING_SHOW_RECOMMENDATIONS.f112718c, false)) {
            return false;
        }
        PurchasesChecker purchasesChecker = this.purchasesChecker;
        Profile profile = purchasesChecker.getProfile();
        UserDto userDto = (UserDto) profile.getUser().getValue();
        if (userDto == null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
            zAfter = false;
        } else {
            try {
                zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
            } catch (NumberFormatException e3) {
                UserDto userDto2 = (UserDto) profile.getUser().getValue();
                if (userDto2 == null || (email = userDto2.getEmail()) == null) {
                    email = "email";
                }
                LoggerKt.m108355b(e3, email);
                zAfter = false;
            }
        }
        if (zAfter) {
            z2 = true;
        } else {
            final Product product = Product.SUBSCRIPTION;
            final EncrDataImpl encrDataImplMo108403b = purchasesChecker.mo108403b();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$special$$inlined$isPremium$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                }
            }.invoke(purchasesChecker)).booleanValue()) {
                z2 = true;
            } else {
                final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker.mo108403b();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$special$$inlined$isPremium$2
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue()) {
                    z2 = true;
                } else {
                    final Product product3 = Product.YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker.mo108403b();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$special$$inlined$isPremium$3
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        z2 = true;
                    } else {
                        final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                        final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker.mo108403b();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$special$$inlined$isPremium$4
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                }
            }
        }
        if (z2) {
            z3 = true;
        } else {
            final Product product5 = Product.PREMIUM;
            Product product6 = Product.OFFLINE;
            if (product5 == product6 && purchasesChecker.mo108407f().m108431m()) {
                z5 = true;
            } else {
                final EncrDataImpl encrDataImplMo108403b5 = purchasesChecker.mo108403b();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$special$$inlined$isPremium$5
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.mo108403b().m108259n(product5).invoke(purchasesChecker)).booleanValue()) {
                    z5 = true;
                } else {
                    final Profile profile2 = purchasesChecker.getProfile();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$special$$inlined$isPremium$6
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            UserDto userDto3 = (UserDto) profile2.getUser().getValue();
                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product5.mo108386d()));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                }
            }
            if (z5) {
                z3 = true;
            } else {
                final Product product7 = Product.REWORD_PREMIUM;
                if (product7 == product6 && purchasesChecker.mo108407f().m108431m()) {
                    z6 = true;
                } else {
                    final EncrDataImpl encrDataImplMo108403b6 = purchasesChecker.mo108403b();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$special$$inlined$isPremium$7
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b6.getPreferences().m119168p(product7.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.mo108403b().m108259n(product7).invoke(purchasesChecker)).booleanValue()) {
                        z6 = true;
                    } else {
                        final Profile profile3 = purchasesChecker.getProfile();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$special$$inlined$isPremium$8
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                String purchases;
                                List listO0;
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                UserDto userDto3 = (UserDto) profile3.getUser().getValue();
                                return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product7.mo108386d()));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                    }
                }
                if (z6) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
        }
        if (!z3) {
            PurchasesChecker purchasesChecker2 = this.purchasesChecker;
            final Product product8 = Product.RECOMMENDATIONS;
            if (product8 == Product.OFFLINE && purchasesChecker2.mo108407f().m108431m()) {
                z4 = true;
            } else {
                final EncrDataImpl encrDataImplMo108403b7 = purchasesChecker2.mo108403b();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$special$$inlined$hasAccess$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                        Intrinsics.m151744j(purchasesChecker3, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b7.getPreferences().m119168p(product8.mo108387e(), false));
                    }
                }.invoke(purchasesChecker2)).booleanValue() || ((Boolean) purchasesChecker2.mo108403b().m108259n(product8).invoke(purchasesChecker2)).booleanValue()) {
                    z4 = true;
                } else {
                    final Profile profile4 = purchasesChecker2.getProfile();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$special$$inlined$hasAccess$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker3, "<this>");
                            UserDto userDto3 = (UserDto) profile4.getUser().getValue();
                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product8.mo108386d()));
                        }
                    }.invoke(purchasesChecker2)).booleanValue()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
            }
            if (!z4) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public final RecommendationEntity m101638t(Recommendation recommendation) {
        RecommendationEntity recommendationEntity = new RecommendationEntity(recommendation.getWord(), recommendation.getLanguage(), (int) recommendation.getCount());
        recommendationEntity.setId((int) recommendation.get_id());
        return recommendationEntity;
    }

    @Override // com.kursx.smartbook.p211db.repository.RecommendationsRepository
    /* JADX INFO: renamed from: a */
    public void mo101620a(String word, String language) {
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(language, "language");
        BuildersKt__Builders_commonKt.m158294d(this.applicationScope, Dispatchers.m158453a(), null, new RecommendationsRepositoryImpl$delete$1(word, this, language, null), 2, null);
    }

    @Override // com.kursx.smartbook.p211db.repository.RecommendationsRepository
    /* JADX INFO: renamed from: e */
    public void mo101621e(boolean enabled) {
        this.prefs.m104932D(SBKey.SETTING_SHOW_RECOMMENDATIONS.f112718c, enabled);
        BuildersKt__Builders_commonKt.m158294d(this.applicationScope, null, null, new RecommendationsRepositoryImpl$switchPreferences$1(this, null), 3, null);
    }

    @Override // com.kursx.smartbook.p211db.repository.RecommendationsRepository
    /* JADX INFO: renamed from: f */
    public SharedFlow mo101622f(String language) {
        Intrinsics.m151744j(language, "language");
        HashMap map = this.dataChangedFlow;
        Object objM159283b = map.get(language);
        if (objM159283b == null) {
            objM159283b = SharedFlowKt.m159283b(0, 0, null, 7, null);
            map.put(language, objM159283b);
        }
        return FlowKt.m159097b((MutableSharedFlow) objM159283b);
    }

    @Override // com.kursx.smartbook.p211db.repository.RecommendationsRepository
    /* JADX INFO: renamed from: g */
    public Object mo101623g(RecommendationEntity recommendationEntity, Continuation continuation) {
        Object objMo101217j = this.dao.mo101217j(recommendationEntity.getWord(), recommendationEntity.getLanguage(), continuation);
        return objMo101217j == IntrinsicsKt.m151432f() ? objMo101217j : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.p211db.repository.RecommendationsRepository
    /* JADX INFO: renamed from: h */
    public boolean mo101624h(String word, String language) {
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(language, "language");
        if (m101637s()) {
            Set setE = (Set) this.map.get(language);
            if (setE == null) {
                setE = SetsKt.m151242e();
            }
            String lowerCase = word.toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            if (setE.contains(lowerCase)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.kursx.smartbook.p211db.repository.RecommendationsRepository
    /* JADX INFO: renamed from: i */
    public void mo101625i(String word, String language) {
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(language, "language");
        if (StringUtil.f107087a.m101065h(word)) {
            String lowerCase = word.toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            mo101627k(new RecommendationEntity(lowerCase, language, 0, 4, null));
        }
    }

    @Override // com.kursx.smartbook.p211db.repository.RecommendationsRepository
    /* JADX INFO: renamed from: j */
    public Flow mo101626j() {
        final Flow flowMo101212e = this.dao.mo101212e(this.prefs.m104943d(KeyValue.INSTANCE.m104918r()));
        final Flow<ArrayList<Recommendation>> flow = new Flow<ArrayList<Recommendation>>() { // from class: com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$allRecommendations$$inlined$map$1

            /* JADX INFO: renamed from: com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$allRecommendations$$inlined$map$1$2 */
            /* JADX INFO: loaded from: classes6.dex */
            @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
            @SourceDebugExtension
            public static final class C145742<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                final /* synthetic */ FlowCollector f108093b;

                /* JADX INFO: renamed from: com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$allRecommendations$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$allRecommendations$$inlined$map$1$2", m151441f = "RecommendationsRepository.kt", m151442l = {50}, m151443m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {

                    /* JADX INFO: renamed from: l */
                    /* synthetic */ Object f108094l;

                    /* JADX INFO: renamed from: m */
                    int f108095m;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f108094l = obj;
                        this.f108095m |= Integer.MIN_VALUE;
                        return C145742.this.emit(null, this);
                    }
                }

                public C145742(FlowCollector flowCollector) {
                    this.f108093b = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i3 = anonymousClass1.f108095m;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f108095m = i3 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.f108094l;
                    Object objF = IntrinsicsKt.m151432f();
                    int i4 = anonymousClass1.f108095m;
                    if (i4 == 0) {
                        ResultKt.m150695b(obj2);
                        FlowCollector flowCollector = this.f108093b;
                        Collection collectionK1 = CollectionsKt.m151129k1(CollectionsKt.m151116d1((List) obj, 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x004a: INVOKE (r5v5 'collectionK1' java.util.Collection) = 
                              (wrap java.util.List:0x003f: INVOKE 
                              (wrap java.util.List:0x0036: CHECK_CAST (java.util.List) (r5v0 'obj' java.lang.Object))
                              (wrap java.util.Comparator:0x003c: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$allRecommendations$lambda$3$$inlined$sortedByDescending$1.<init>():void type: CONSTRUCTOR)
                             STATIC call: kotlin.collections.CollectionsKt.d1(java.lang.Iterable, java.util.Comparator):java.util.List A[MD:(java.lang.Iterable, java.util.Comparator):java.util.List (m), WRAPPED])
                              (wrap java.util.ArrayList:0x0047: CONSTRUCTOR  A[MD:():void (c), WRAPPED] call: java.util.ArrayList.<init>():void type: CONSTRUCTOR)
                             STATIC call: kotlin.collections.CollectionsKt.k1(java.lang.Iterable, java.util.Collection):java.util.Collection A[DECLARE_VAR, MD:(java.lang.Iterable, java.util.Collection):java.util.Collection (m)] in method: com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$allRecommendations$$inlined$map$1.2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object, file: classes6.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                            	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                            	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                            	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                            	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:320)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:297)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                            	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                            	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                            	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:845)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                            	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                            	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                            	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$allRecommendations$lambda$3$$inlined$sortedByDescending$1, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	... 86 more
                            */
                        /*
                            this = this;
                            boolean r0 = r6 instanceof com.kursx.smartbook.p211db.repository.RecommendationsRepositoryImpl$allRecommendations$$inlined$map$1.C145742.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r6
                            com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$allRecommendations$$inlined$map$1$2$1 r0 = (com.kursx.smartbook.p211db.repository.RecommendationsRepositoryImpl$allRecommendations$$inlined$map$1.C145742.AnonymousClass1) r0
                            int r1 = r0.f108095m
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.f108095m = r1
                            goto L18
                        L13:
                            com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$allRecommendations$$inlined$map$1$2$1 r0 = new com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$allRecommendations$$inlined$map$1$2$1
                            r0.<init>(r6)
                        L18:
                            java.lang.Object r6 = r0.f108094l
                            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
                            int r2 = r0.f108095m
                            r3 = 1
                            if (r2 == 0) goto L31
                            if (r2 != r3) goto L29
                            kotlin.ResultKt.m150695b(r6)
                            goto L57
                        L29:
                            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                            r5.<init>(r6)
                            throw r5
                        L31:
                            kotlin.ResultKt.m150695b(r6)
                            kotlinx.coroutines.flow.FlowCollector r6 = r4.f108093b
                            java.util.List r5 = (java.util.List) r5
                            java.lang.Iterable r5 = (java.lang.Iterable) r5
                            com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$allRecommendations$lambda$3$$inlined$sortedByDescending$1 r2 = new com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$allRecommendations$lambda$3$$inlined$sortedByDescending$1
                            r2.<init>()
                            java.util.List r5 = kotlin.collections.CollectionsKt.m151116d1(r5, r2)
                            java.lang.Iterable r5 = (java.lang.Iterable) r5
                            java.util.ArrayList r2 = new java.util.ArrayList
                            r2.<init>()
                            java.util.Collection r5 = kotlin.collections.CollectionsKt.m151129k1(r5, r2)
                            r0.f108095m = r3
                            java.lang.Object r5 = r6.emit(r5, r0)
                            if (r5 != r1) goto L57
                            return r1
                        L57:
                            kotlin.Unit r5 = kotlin.Unit.f175455a
                            return r5
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.p211db.repository.RecommendationsRepositoryImpl$allRecommendations$$inlined$map$1.C145742.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector flowCollector, Continuation continuation) {
                    Object objCollect = flowMo101212e.collect(new C145742(flowCollector), continuation);
                    return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
                }
            };
            return new Flow<ArrayList<RecommendationEntity>>() { // from class: com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$allRecommendations$$inlined$map$2

                /* JADX INFO: renamed from: com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$allRecommendations$$inlined$map$2$2 */
                /* JADX INFO: loaded from: classes7.dex */
                @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
                @SourceDebugExtension
                public static final class C145752<T> implements FlowCollector {

                    /* JADX INFO: renamed from: b */
                    final /* synthetic */ FlowCollector f108099b;

                    /* JADX INFO: renamed from: c */
                    final /* synthetic */ RecommendationsRepositoryImpl f108100c;

                    /* JADX INFO: renamed from: com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$allRecommendations$$inlined$map$2$2$1, reason: invalid class name */
                    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
                    @DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$allRecommendations$$inlined$map$2$2", m151441f = "RecommendationsRepository.kt", m151442l = {50}, m151443m = "emit")
                    public static final class AnonymousClass1 extends ContinuationImpl {

                        /* JADX INFO: renamed from: l */
                        /* synthetic */ Object f108101l;

                        /* JADX INFO: renamed from: m */
                        int f108102m;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.f108101l = obj;
                            this.f108102m |= Integer.MIN_VALUE;
                            return C145752.this.emit(null, this);
                        }
                    }

                    public C145752(FlowCollector flowCollector, RecommendationsRepositoryImpl recommendationsRepositoryImpl) {
                        this.f108099b = flowCollector;
                        this.f108100c = recommendationsRepositoryImpl;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i3 = anonymousClass1.f108102m;
                            if ((i3 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.f108102m = i3 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.f108101l;
                        Object objF = IntrinsicsKt.m151432f();
                        int i4 = anonymousClass1.f108102m;
                        if (i4 == 0) {
                            ResultKt.m150695b(obj2);
                            FlowCollector flowCollector = this.f108099b;
                            ArrayList arrayList = (ArrayList) obj;
                            if (!arrayList.isEmpty()) {
                                ArrayList arrayList2 = new ArrayList();
                                for (T t2 : arrayList) {
                                    Recommendation recommendation = (Recommendation) t2;
                                    if (this.f108100c.wordSelector.mo101472a(recommendation.getLanguage(), recommendation.getWord()) == null) {
                                        arrayList2.add(t2);
                                    }
                                }
                                arrayList = arrayList2;
                            }
                            ArrayList arrayList3 = new ArrayList();
                            Iterator<T> it = arrayList.iterator();
                            while (it.hasNext()) {
                                arrayList3.add(this.f108100c.m101638t((Recommendation) it.next()));
                            }
                            anonymousClass1.f108102m = 1;
                            if (flowCollector.emit(arrayList3, anonymousClass1) == objF) {
                                return objF;
                            }
                        } else {
                            if (i4 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.m150695b(obj2);
                        }
                        return Unit.f175455a;
                    }
                }

                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector flowCollector, Continuation continuation) {
                    Object objCollect = flow.collect(new C145752(flowCollector, this), continuation);
                    return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
                }
            };
        }

        @Override // com.kursx.smartbook.p211db.repository.RecommendationsRepository
        /* JADX INFO: renamed from: k */
        public void mo101627k(RecommendationEntity recommendation) {
            Intrinsics.m151744j(recommendation, "recommendation");
            BuildersKt__Builders_commonKt.m158294d(this.applicationScope, Dispatchers.m158453a(), null, new RecommendationsRepositoryImpl$insert$1(recommendation, this, null), 2, null);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.kursx.smartbook.p211db.repository.RecommendationsRepository
        /* JADX INFO: renamed from: l */
        public Object mo101628l(Continuation continuation) {
            RecommendationsRepositoryImpl$hasWordsClicks$1 recommendationsRepositoryImpl$hasWordsClicks$1;
            if (continuation instanceof RecommendationsRepositoryImpl$hasWordsClicks$1) {
                recommendationsRepositoryImpl$hasWordsClicks$1 = (RecommendationsRepositoryImpl$hasWordsClicks$1) continuation;
                int i3 = recommendationsRepositoryImpl$hasWordsClicks$1.f108114n;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    recommendationsRepositoryImpl$hasWordsClicks$1.f108114n = i3 - Integer.MIN_VALUE;
                } else {
                    recommendationsRepositoryImpl$hasWordsClicks$1 = new RecommendationsRepositoryImpl$hasWordsClicks$1(this, continuation);
                }
            } else {
                recommendationsRepositoryImpl$hasWordsClicks$1 = new RecommendationsRepositoryImpl$hasWordsClicks$1(this, continuation);
            }
            Object objMo101208a = recommendationsRepositoryImpl$hasWordsClicks$1.f108112l;
            Object objF = IntrinsicsKt.m151432f();
            int i4 = recommendationsRepositoryImpl$hasWordsClicks$1.f108114n;
            if (i4 == 0) {
                ResultKt.m150695b(objMo101208a);
                RecommendationsDao recommendationsDao = this.dao;
                recommendationsRepositoryImpl$hasWordsClicks$1.f108114n = 1;
                objMo101208a = recommendationsDao.mo101208a(recommendationsRepositoryImpl$hasWordsClicks$1);
                if (objMo101208a == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objMo101208a);
            }
            return Boxing.m151433a(((Number) objMo101208a).longValue() > 0);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX INFO: renamed from: r */
        public Object m101639r(String str, String str2, Continuation continuation) {
            RecommendationsRepositoryImpl$contains$1 recommendationsRepositoryImpl$contains$1;
            if (continuation instanceof RecommendationsRepositoryImpl$contains$1) {
                recommendationsRepositoryImpl$contains$1 = (RecommendationsRepositoryImpl$contains$1) continuation;
                int i3 = recommendationsRepositoryImpl$contains$1.f108106n;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    recommendationsRepositoryImpl$contains$1.f108106n = i3 - Integer.MIN_VALUE;
                } else {
                    recommendationsRepositoryImpl$contains$1 = new RecommendationsRepositoryImpl$contains$1(this, continuation);
                }
            } else {
                recommendationsRepositoryImpl$contains$1 = new RecommendationsRepositoryImpl$contains$1(this, continuation);
            }
            Object objMo101216i = recommendationsRepositoryImpl$contains$1.f108104l;
            Object objF = IntrinsicsKt.m151432f();
            int i4 = recommendationsRepositoryImpl$contains$1.f108106n;
            if (i4 == 0) {
                ResultKt.m150695b(objMo101216i);
                RecommendationsDao recommendationsDao = this.dao;
                recommendationsRepositoryImpl$contains$1.f108106n = 1;
                objMo101216i = recommendationsDao.mo101216i(str, str2, recommendationsRepositoryImpl$contains$1);
                if (objMo101216i == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objMo101216i);
            }
            return Boxing.m151433a(objMo101216i != null);
        }
    }
