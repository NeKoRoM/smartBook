package com.kursx.smartbook.chapters;

import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.server.ServerImplKt;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.server.exception.SmartBookHttpException;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.impl.C24020c9;
import java.io.File;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MultipartBody;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\r\u001a\u00020\fH\u0096B¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m150671d2 = {"Lcom/kursx/smartbook/chapters/TxtBookUploaderImpl;", "Lcom/kursx/smartbook/chapters/TxtBookUploader;", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "directoriesManager", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/server/api/Api;", "api", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "<init>", "(Lcom/kursx/smartbook/common/files/DirectoriesManager;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/server/api/Api;Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "Lcom/kursx/smartbook/db/table/BookEntity;", "book", "Lkotlin/Result;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/db/table/BookEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "c", "Lcom/kursx/smartbook/common/files/FilesManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/server/api/Api;", "f", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "chapters_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class TxtBookUploaderImpl implements TxtBookUploader {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DirectoriesManager directoriesManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final FilesManager filesManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Api api;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: com.kursx.smartbook.chapters.TxtBookUploaderImpl$invoke$1 */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.chapters.TxtBookUploaderImpl", m151441f = "TxtBookUploader.kt", m151442l = {C24020c9.f164483J}, m151443m = "invoke-gIAlu-s")
    static final class C145101 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        /* synthetic */ Object f106808l;

        /* JADX INFO: renamed from: n */
        int f106810n;

        C145101(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f106808l = obj;
            this.f106810n |= Integer.MIN_VALUE;
            return TxtBookUploaderImpl.this.invoke(null, this);
        }
    }

    public TxtBookUploaderImpl(DirectoriesManager directoriesManager, FilesManager filesManager, Api api, AnalyticsImpl analytics) {
        Intrinsics.m151744j(directoriesManager, "directoriesManager");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(analytics, "analytics");
        this.directoriesManager = directoriesManager;
        this.filesManager = filesManager;
        this.api = api;
        this.analytics = analytics;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Object invoke(BookEntity bookEntity, Continuation continuation) {
        C145101 c145101;
        Object objM150685b;
        if (continuation instanceof C145101) {
            c145101 = (C145101) continuation;
            int i3 = c145101.f106810n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c145101.f106810n = i3 - Integer.MIN_VALUE;
            } else {
                c145101 = new C145101(continuation);
            }
        } else {
            c145101 = new C145101(continuation);
        }
        Object obj = c145101.f106808l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c145101.f106810n;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(obj);
                Result.Companion companion = Result.INSTANCE;
                File fileM101090h = this.directoriesManager.m101090h(bookEntity.m101713r());
                File file = new File(this.directoriesManager.m101092j(), bookEntity.m101713r() + ".zip");
                File fileM101115k = this.filesManager.m101115k(bookEntity.m101719x());
                File[] fileArrListFiles = fileM101090h.listFiles();
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
                ArrayList arrayList = (ArrayList) ArraysKt.m150995p1(fileArrListFiles, new ArrayList());
                if (fileM101115k.exists()) {
                    arrayList.add(fileM101115k);
                }
                File fileM101117m = this.filesManager.m101117m(file, arrayList);
                this.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "sb2/upload"));
                Api api = this.api;
                String strM101713r = bookEntity.m101713r();
                MultipartBody.Part partM106104a = ServerImplKt.m106104a(fileM101117m);
                c145101.f106810n = 1;
                if (api.m106209m(strM101713r, partM106104a, c145101) == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            objM150685b = Result.m150685b(Unit.f175455a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        Throwable thM150688e = Result.m150688e(objM150685b);
        if (thM150688e != null) {
            if (thM150688e instanceof HttpException) {
                LoggerKt.m108356c(new SmartBookHttpException((HttpException) thM150688e, "TxtBookUploader"), null, 2, null);
            } else {
                thM150688e.printStackTrace();
            }
        }
        return Result.m150684a(objM150685b);
    }
}
