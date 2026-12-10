package com.kursx.smartbook.database.repository;

import app.cash.sqldelight.p011db.SqlDriver;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.database.dao.KnownWordsDao;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010#J\u0018\u0010$\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b$\u0010%J \u0010&\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b(\u0010#J#\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0*0)2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b+\u0010,J\u001e\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001c0*2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b-\u0010%J\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0*H\u0096@¢\u0006\u0004\b.\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00101R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00102R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00103R<\u00108\u001a*\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0504j\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c05`68\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00107RP\u0010;\u001a>\u0012\u0004\u0012\u00020\u000e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c09j\b\u0012\u0004\u0012\u00020\u001c`:04j\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c09j\b\u0012\u0004\u0012\u00020\u001c`:`68\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00107R\u0014\u0010>\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006?"}, m150671d2 = {"Lcom/kursx/smartbook/database/repository/KnownWordsRepositoryImpl;", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "Lcom/kursx/smartbook/database/dao/KnownWordsDao;", "dao", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/common/RemoteConfig;", "remoteConfig", "Lapp/cash/sqldelight/db/SqlDriver;", "sqlDriver", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/database/dao/KnownWordsDao;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/common/RemoteConfig;Lapp/cash/sqldelight/db/SqlDriver;)V", "Lcom/kursx/smartbook/entities/Direction;", "direction", "", "i", "(Lcom/kursx/smartbook/entities/Direction;)Z", "", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "g", "checked", "e", "(Z)V", "Lkotlinx/coroutines/flow/SharedFlow;", "", "j", "(Lcom/kursx/smartbook/entities/Direction;)Lkotlinx/coroutines/flow/SharedFlow;", "word", CampaignEx.JSON_KEY_AD_K, "(Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;)Ljava/lang/Boolean;", "h", "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;)V", "c", "(Lcom/kursx/smartbook/entities/Direction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m", "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "Lkotlinx/coroutines/flow/Flow;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/entities/Direction;)Lkotlinx/coroutines/flow/Flow;", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/coroutines/CoroutineScope;", "Lcom/kursx/smartbook/database/dao/KnownWordsDao;", "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/common/RemoteConfig;", "Lapp/cash/sqldelight/db/SqlDriver;", "Ljava/util/HashMap;", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "dataChangedFlow", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "map", "r", "()Z", "working", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class KnownWordsRepositoryImpl implements KnownWordsRepository {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final KnownWordsDao dao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final RemoteConfig remoteConfig;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final SqlDriver sqlDriver;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final HashMap dataChangedFlow;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final HashMap map;

    /* JADX INFO: renamed from: com.kursx.smartbook.database.repository.KnownWordsRepositoryImpl$1 */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.database.repository.KnownWordsRepositoryImpl$1", m151441f = "KnownWordsRepository.kt", m151442l = {IronSourceConstants.TEST_SUITE_LAUNCH_TS, IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C145571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        Object f107529l;

        /* JADX INFO: renamed from: m */
        Object f107530m;

        /* JADX INFO: renamed from: n */
        int f107531n;

        C145571(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KnownWordsRepositoryImpl.this.new C145571(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C145571) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0041  */
        /* JADX WARN: Code duplicated, block: B:18:0x005a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:22:0x0072 A[LOOP:0: B:20:0x006c->B:22:0x0072, LOOP_END] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0058 -> B:19:0x005b). Please report as a decompilation issue!!! */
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
                int r1 = r7.f107531n
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                java.lang.Object r1 = r7.f107530m
                com.kursx.smartbook.entities.Direction r1 = (com.kursx.smartbook.entities.Direction) r1
                java.lang.Object r3 = r7.f107529l
                java.util.Iterator r3 = (java.util.Iterator) r3
                kotlin.ResultKt.m150695b(r8)
                goto L5b
            L1a:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L22:
                kotlin.ResultKt.m150695b(r8)
                goto L34
            L26:
                kotlin.ResultKt.m150695b(r8)
                com.kursx.smartbook.database.repository.KnownWordsRepositoryImpl r8 = com.kursx.smartbook.database.repository.KnownWordsRepositoryImpl.this
                r7.f107531n = r3
                java.lang.Object r8 = r8.mo101290b(r7)
                if (r8 != r0) goto L34
                return r0
            L34:
                java.util.List r8 = (java.util.List) r8
                java.util.Iterator r8 = r8.iterator()
                r3 = r8
            L3b:
                boolean r8 = r3.hasNext()
                if (r8 == 0) goto La5
                java.lang.Object r8 = r3.next()
                r1 = r8
                com.kursx.smartbook.entities.Direction r1 = (com.kursx.smartbook.entities.Direction) r1
                com.kursx.smartbook.database.repository.KnownWordsRepositoryImpl r8 = com.kursx.smartbook.database.repository.KnownWordsRepositoryImpl.this
                com.kursx.smartbook.database.dao.KnownWordsDao r8 = com.kursx.smartbook.database.repository.KnownWordsRepositoryImpl.m101302n(r8)
                r7.f107529l = r3
                r7.f107530m = r1
                r7.f107531n = r2
                java.lang.Object r8 = r8.mo101167f(r1, r7)
                if (r8 != r0) goto L5b
                return r0
            L5b:
                java.lang.Iterable r8 = (java.lang.Iterable) r8
                java.util.ArrayList r4 = new java.util.ArrayList
                r5 = 10
                int r5 = kotlin.collections.CollectionsKt.m151055y(r8, r5)
                r4.<init>(r5)
                java.util.Iterator r8 = r8.iterator()
            L6c:
                boolean r5 = r8.hasNext()
                if (r5 == 0) goto L87
                java.lang.Object r5 = r8.next()
                java.lang.String r5 = (java.lang.String) r5
                java.util.Locale r6 = java.util.Locale.ROOT
                java.lang.String r5 = r5.toLowerCase(r6)
                java.lang.String r6 = "toLowerCase(...)"
                kotlin.jvm.internal.Intrinsics.m151743i(r5, r6)
                r4.add(r5)
                goto L6c
            L87:
                java.util.HashSet r8 = kotlin.collections.CollectionsKt.m151133m1(r4)
                com.kursx.smartbook.database.repository.KnownWordsRepositoryImpl r4 = com.kursx.smartbook.database.repository.KnownWordsRepositoryImpl.this
                java.util.HashMap r4 = com.kursx.smartbook.database.repository.KnownWordsRepositoryImpl.m101304p(r4)
                r4.put(r1, r8)
                com.kursx.smartbook.database.repository.KnownWordsRepositoryImpl r8 = com.kursx.smartbook.database.repository.KnownWordsRepositoryImpl.this
                java.util.HashMap r8 = com.kursx.smartbook.database.repository.KnownWordsRepositoryImpl.m101303o(r8)
                r4 = 7
                r5 = 0
                r6 = 0
                kotlinx.coroutines.flow.MutableSharedFlow r4 = kotlinx.coroutines.flow.SharedFlowKt.m159283b(r5, r5, r6, r4, r6)
                r8.put(r1, r4)
                goto L3b
            La5:
                kotlin.Unit r8 = kotlin.Unit.f175455a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.database.repository.KnownWordsRepositoryImpl.C145571.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public KnownWordsRepositoryImpl(CoroutineScope applicationScope, KnownWordsDao dao, Preferences prefs, RemoteConfig remoteConfig, SqlDriver sqlDriver) {
        Intrinsics.m151744j(applicationScope, "applicationScope");
        Intrinsics.m151744j(dao, "dao");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(sqlDriver, "sqlDriver");
        this.applicationScope = applicationScope;
        this.dao = dao;
        this.prefs = prefs;
        this.remoteConfig = remoteConfig;
        this.sqlDriver = sqlDriver;
        this.dataChangedFlow = new HashMap();
        this.map = new HashMap();
        BuildersKt__Builders_commonKt.m158294d(applicationScope, Dispatchers.m158453a(), null, new C145571(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final boolean m101306r() {
        return this.prefs.m104950k(SBKey.SETTING_HIGHLIGHT_LEARNT.f112717c, true);
    }

    @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
    /* JADX INFO: renamed from: a */
    public Object mo101289a(Continuation continuation) {
        return this.dao.mo101163a(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0069 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0077 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
    /* JADX INFO: renamed from: b */
    public Object mo101290b(Continuation continuation) {
        KnownWordsRepositoryImpl$directions$1 knownWordsRepositoryImpl$directions$1;
        KnownWordsRepositoryImpl knownWordsRepositoryImpl;
        if (continuation instanceof KnownWordsRepositoryImpl$directions$1) {
            knownWordsRepositoryImpl$directions$1 = (KnownWordsRepositoryImpl$directions$1) continuation;
            int i3 = knownWordsRepositoryImpl$directions$1.f107541o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                knownWordsRepositoryImpl$directions$1.f107541o = i3 - Integer.MIN_VALUE;
            } else {
                knownWordsRepositoryImpl$directions$1 = new KnownWordsRepositoryImpl$directions$1(this, continuation);
            }
        } else {
            knownWordsRepositoryImpl$directions$1 = new KnownWordsRepositoryImpl$directions$1(this, continuation);
        }
        Object objMo101164b = knownWordsRepositoryImpl$directions$1.f107539m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = knownWordsRepositoryImpl$directions$1.f107541o;
        if (i4 == 0) {
            ResultKt.m150695b(objMo101164b);
            try {
                KnownWordsDao knownWordsDao = this.dao;
                knownWordsRepositoryImpl$directions$1.f107538l = this;
                knownWordsRepositoryImpl$directions$1.f107541o = 1;
                objMo101164b = knownWordsDao.mo101164b(knownWordsRepositoryImpl$directions$1);
                if (objMo101164b == objF) {
                    return objF;
                }
                knownWordsRepositoryImpl = this;
            } catch (IndexOutOfBoundsException unused) {
                knownWordsRepositoryImpl = this;
                knownWordsRepositoryImpl$directions$1.f107538l = knownWordsRepositoryImpl;
                knownWordsRepositoryImpl$directions$1.f107541o = 2;
                if (knownWordsRepositoryImpl.mo101295g(knownWordsRepositoryImpl$directions$1) == objF) {
                    return objF;
                }
                KnownWordsDao knownWordsDao2 = knownWordsRepositoryImpl.dao;
                knownWordsRepositoryImpl$directions$1.f107538l = null;
                knownWordsRepositoryImpl$directions$1.f107541o = 3;
                objMo101164b = knownWordsDao2.mo101164b(knownWordsRepositoryImpl$directions$1);
                if (objMo101164b == objF) {
                    return objF;
                }
                return (List) objMo101164b;
            }
        } else {
            if (i4 != 1) {
                if (i4 == 2) {
                    knownWordsRepositoryImpl = (KnownWordsRepositoryImpl) knownWordsRepositoryImpl$directions$1.f107538l;
                    ResultKt.m150695b(objMo101164b);
                    KnownWordsDao knownWordsDao3 = knownWordsRepositoryImpl.dao;
                    knownWordsRepositoryImpl$directions$1.f107538l = null;
                    knownWordsRepositoryImpl$directions$1.f107541o = 3;
                    objMo101164b = knownWordsDao3.mo101164b(knownWordsRepositoryImpl$directions$1);
                    if (objMo101164b == objF) {
                        return objF;
                    }
                } else {
                    if (i4 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(objMo101164b);
                }
                return (List) objMo101164b;
            }
            knownWordsRepositoryImpl = (KnownWordsRepositoryImpl) knownWordsRepositoryImpl$directions$1.f107538l;
            try {
                ResultKt.m150695b(objMo101164b);
            } catch (IndexOutOfBoundsException unused2) {
                knownWordsRepositoryImpl$directions$1.f107538l = knownWordsRepositoryImpl;
                knownWordsRepositoryImpl$directions$1.f107541o = 2;
                if (knownWordsRepositoryImpl.mo101295g(knownWordsRepositoryImpl$directions$1) == objF) {
                    return objF;
                }
                KnownWordsDao knownWordsDao4 = knownWordsRepositoryImpl.dao;
                knownWordsRepositoryImpl$directions$1.f107538l = null;
                knownWordsRepositoryImpl$directions$1.f107541o = 3;
                objMo101164b = knownWordsDao4.mo101164b(knownWordsRepositoryImpl$directions$1);
                if (objMo101164b == objF) {
                    return objF;
                }
                return (List) objMo101164b;
            }
        }
        return (List) objMo101164b;
    }

    @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
    /* JADX INFO: renamed from: c */
    public Object mo101291c(Direction direction, Continuation continuation) {
        Object objMo101165c = this.dao.mo101165c(direction, continuation);
        return objMo101165c == IntrinsicsKt.m151432f() ? objMo101165c : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
    /* JADX INFO: renamed from: d */
    public Flow mo101292d(Direction direction) {
        Intrinsics.m151744j(direction, "direction");
        return this.dao.mo101166d(direction);
    }

    @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
    /* JADX INFO: renamed from: e */
    public void mo101293e(boolean checked) {
        this.prefs.m104932D(SBKey.SETTING_HIGHLIGHT_LEARNT.f112717c, checked);
        BuildersKt__Builders_commonKt.m158294d(this.applicationScope, null, null, new KnownWordsRepositoryImpl$switchPreferences$1(this, null), 3, null);
    }

    @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
    /* JADX INFO: renamed from: f */
    public Object mo101294f(Direction direction, Continuation continuation) {
        return this.dao.mo101167f(direction, continuation);
    }

    @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
    /* JADX INFO: renamed from: g */
    public Object mo101295g(Continuation continuation) {
        Object objMo42628d = SqlDriver.DefaultImpls.m42652a(this.sqlDriver, null, "UPDATE known_word SET language = language || '-" + this.prefs.m104959v() + "' WHERE language NOT LIKE '%-%'", 0, null, 8, null).mo42628d(continuation);
        return objMo42628d == IntrinsicsKt.m151432f() ? objMo42628d : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
    /* JADX INFO: renamed from: h */
    public void mo101296h(String word, Direction direction) {
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(direction, "direction");
        BuildersKt__Builders_commonKt.m158294d(this.applicationScope, Dispatchers.m158453a(), null, new KnownWordsRepositoryImpl$insert$1(word, this, direction, null), 2, null);
    }

    @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
    /* JADX INFO: renamed from: i */
    public boolean mo101297i(Direction direction) {
        Intrinsics.m151744j(direction, "direction");
        Collection collection = (Collection) this.map.get(direction);
        return collection == null || collection.isEmpty();
    }

    @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
    /* JADX INFO: renamed from: j */
    public SharedFlow mo101298j(Direction direction) {
        Intrinsics.m151744j(direction, "direction");
        HashMap map = this.dataChangedFlow;
        Object objM159283b = map.get(direction);
        if (objM159283b == null) {
            objM159283b = SharedFlowKt.m159283b(0, 0, null, 7, null);
            map.put(direction, objM159283b);
        }
        return FlowKt.m159097b((MutableSharedFlow) objM159283b);
    }

    @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
    /* JADX INFO: renamed from: k */
    public Boolean mo101299k(Direction direction, String word) {
        Intrinsics.m151744j(direction, "direction");
        Intrinsics.m151744j(word, "word");
        if (!m101306r()) {
            return null;
        }
        Set setE = (Set) this.map.get(direction);
        if (setE == null) {
            setE = SetsKt.m151242e();
        }
        String lowerCase = word.toLowerCase(Locale.ROOT);
        Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
        return Boolean.valueOf(setE.contains(lowerCase));
    }

    @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
    /* JADX INFO: renamed from: l */
    public void mo101300l(String word, Direction direction) {
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(direction, "direction");
        BuildersKt__Builders_commonKt.m158294d(this.applicationScope, Dispatchers.m158453a(), null, new KnownWordsRepositoryImpl$delete$1(word, this, direction, null), 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
    /* JADX INFO: renamed from: m */
    public Object mo101301m(String str, Direction direction, Continuation continuation) {
        KnownWordsRepositoryImpl$insertOrAbort$1 knownWordsRepositoryImpl$insertOrAbort$1;
        if (continuation instanceof KnownWordsRepositoryImpl$insertOrAbort$1) {
            knownWordsRepositoryImpl$insertOrAbort$1 = (KnownWordsRepositoryImpl$insertOrAbort$1) continuation;
            int i3 = knownWordsRepositoryImpl$insertOrAbort$1.f107549n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                knownWordsRepositoryImpl$insertOrAbort$1.f107549n = i3 - Integer.MIN_VALUE;
            } else {
                knownWordsRepositoryImpl$insertOrAbort$1 = new KnownWordsRepositoryImpl$insertOrAbort$1(this, continuation);
            }
        } else {
            knownWordsRepositoryImpl$insertOrAbort$1 = new KnownWordsRepositoryImpl$insertOrAbort$1(this, continuation);
        }
        Object obj = knownWordsRepositoryImpl$insertOrAbort$1.f107547l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = knownWordsRepositoryImpl$insertOrAbort$1.f107549n;
        boolean z2 = true;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(obj);
                KnownWordsDao knownWordsDao = this.dao;
                knownWordsRepositoryImpl$insertOrAbort$1.f107549n = 1;
                if (knownWordsDao.mo101170i(str, direction, knownWordsRepositoryImpl$insertOrAbort$1) == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
        } catch (Throwable unused) {
            z2 = false;
        }
        return Boxing.m151433a(z2);
    }
}
