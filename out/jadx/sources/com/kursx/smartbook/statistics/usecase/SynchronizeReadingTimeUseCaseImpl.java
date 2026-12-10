package com.kursx.smartbook.statistics.usecase;

import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13864o6;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.FileLogger;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Singleton
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BG\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u0096B¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010(R$\u0010/\u001a\u0012\u0012\u0004\u0012\u00020+0*j\b\u0012\u0004\u0012\u00020+`,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, m150671d2 = {"Lcom/kursx/smartbook/statistics/usecase/SynchronizeReadingTimeUseCaseImpl;", "Lcom/kursx/smartbook/statistics/usecase/SynchronizeReadingTimeUseCase;", "Lcom/kursx/smartbook/server/api/Api;", "api", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "readingTimeRepository", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "directoriesManager", "Lcom/kursx/smartbook/common/InstalledFrom;", "installedFrom", "", "userEmail", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "<init>", "(Lcom/kursx/smartbook/server/api/Api;Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;Lcom/kursx/smartbook/shared/AnalyticsImpl;Lcom/kursx/smartbook/common/files/DirectoriesManager;Lcom/kursx/smartbook/common/InstalledFrom;Ljava/lang/String;Lkotlinx/coroutines/CoroutineScope;)V", "", CampaignEx.JSON_KEY_AD_K, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/server/api/Api;", "c", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "f", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "g", "Lcom/kursx/smartbook/common/InstalledFrom;", "h", "Ljava/lang/String;", "i", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/kursx/smartbook/shared/FileLogger;", "j", "Lcom/kursx/smartbook/shared/FileLogger;", "fileLogger", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/shared/dto/ReadingTimeDto;", "Lkotlin/collections/ArrayList;", "l", "Ljava/util/ArrayList;", "sentTime", "statistics_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SynchronizeReadingTimeUseCaseImpl implements SynchronizeReadingTimeUseCase {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Api api;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ReadingTimeRepository readingTimeRepository;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final DirectoriesManager directoriesManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final InstalledFrom installedFrom;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final String userEmail;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final FileLogger fileLogger;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Mutex mutex;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ArrayList sentTime;

    /* JADX INFO: renamed from: com.kursx.smartbook.statistics.usecase.SynchronizeReadingTimeUseCaseImpl$invoke$2 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.statistics.usecase.SynchronizeReadingTimeUseCaseImpl$invoke$2", m151441f = "SynchronizeReadingTimeUseCase.kt", m151442l = {121, 48, 49, IronSourceConstants.SET_USER_ID, IronSourceConstants.SET_WATERFALL_CONFIGURATION, IronSourceConstants.REGISTER_TRIGGER_FAIL, C13864o6.f102389f, 76, IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST, 93}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C157422 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        Object f118791l;

        /* JADX INFO: renamed from: m */
        Object f118792m;

        /* JADX INFO: renamed from: n */
        Object f118793n;

        /* JADX INFO: renamed from: o */
        Object f118794o;

        /* JADX INFO: renamed from: p */
        Object f118795p;

        /* JADX INFO: renamed from: q */
        Object f118796q;

        /* JADX INFO: renamed from: r */
        Object f118797r;

        /* JADX INFO: renamed from: s */
        int f118798s;

        C157422(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SynchronizeReadingTimeUseCaseImpl.this.new C157422(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C157422) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:113:0x025c A[Catch: all -> 0x0030, HttpException -> 0x0034, SQLiteDatabaseLockedException -> 0x0038, IOException -> 0x003d, TRY_LEAVE, TryCatch #5 {all -> 0x0030, blocks: (B:7:0x0026, B:188:0x0443, B:191:0x0456, B:189:0x044f, B:190:0x0453, B:33:0x0093, B:137:0x0315, B:138:0x0320, B:140:0x0326, B:142:0x0337, B:144:0x0342, B:145:0x0346, B:111:0x0256, B:113:0x025c, B:125:0x02b1, B:126:0x02b9, B:127:0x02c7, B:128:0x02cc, B:129:0x02e2, B:131:0x02e8, B:133:0x02f9, B:134:0x02fd, B:106:0x0222, B:107:0x0231, B:109:0x0237, B:110:0x0245, B:87:0x01aa, B:88:0x01b9, B:90:0x01bf, B:91:0x01cd, B:94:0x01d5, B:95:0x01d9, B:97:0x01df, B:99:0x01ef, B:57:0x011f, B:69:0x015e), top: B:196:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:115:0x0281 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:116:0x0282  */
        /* JADX WARN: Code duplicated, block: B:119:0x028e A[Catch: all -> 0x005c, HttpException -> 0x0061, SQLiteDatabaseLockedException -> 0x0066, IOException -> 0x006a, TryCatch #13 {SQLiteDatabaseLockedException -> 0x0066, IOException -> 0x006a, HttpException -> 0x0061, all -> 0x005c, blocks: (B:19:0x0051, B:30:0x007f, B:117:0x0288, B:119:0x028e, B:123:0x02a6, B:47:0x00e2, B:51:0x00fa, B:103:0x0208, B:54:0x010b), top: B:196:0x000f }] */
        /* JADX WARN: Not initialized variable reg: 4, insn: 0x005e: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:22:0x005d */
        /* JADX WARN: Not initialized variable reg: 4, insn: 0x0063: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:24:0x0062 */
        /* JADX WARN: Not initialized variable reg: 4, insn: 0x0068: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:26:0x0067 */
        /* JADX WARN: Not initialized variable reg: 4, insn: 0x006c: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:28:0x006b */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:116:0x0282 -> B:117:0x0288). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:163:0x03e2 -> B:167:0x0411). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:165:0x040e -> B:167:0x0411). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:184:0x0437 -> B:167:0x0411). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r27) {
            /*
                Method dump skipped, instruction units count: 1148
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.statistics.usecase.SynchronizeReadingTimeUseCaseImpl.C157422.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public SynchronizeReadingTimeUseCaseImpl(Api api, ReadingTimeRepository readingTimeRepository, AnalyticsImpl analytics, DirectoriesManager directoriesManager, InstalledFrom installedFrom, String str, CoroutineScope applicationScope) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(readingTimeRepository, "readingTimeRepository");
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(directoriesManager, "directoriesManager");
        Intrinsics.m151744j(installedFrom, "installedFrom");
        Intrinsics.m151744j(applicationScope, "applicationScope");
        this.api = api;
        this.readingTimeRepository = readingTimeRepository;
        this.analytics = analytics;
        this.directoriesManager = directoriesManager;
        this.installedFrom = installedFrom;
        this.userEmail = str;
        this.applicationScope = applicationScope;
        this.fileLogger = new FileLogger(applicationScope, directoriesManager);
        this.mutex = MutexKt.m159734b(false, 1, null);
        this.sentTime = new ArrayList();
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Object invoke(Continuation continuation) {
        BuildersKt__Builders_commonKt.m158294d(this.applicationScope, null, null, new C157422(null), 3, null);
        return Unit.f175455a;
    }
}
