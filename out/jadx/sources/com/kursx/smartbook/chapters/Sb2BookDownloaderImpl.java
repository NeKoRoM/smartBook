package com.kursx.smartbook.chapters;

import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.ExtensionsKt;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.server.exception.SmartBookHttpException;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okhttp3.ResponseBody;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\r\u001a\u00020\fH\u0096B¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m150671d2 = {"Lcom/kursx/smartbook/chapters/Sb2BookDownloaderImpl;", "Lcom/kursx/smartbook/chapters/Sb2BookDownloader;", "Lcom/kursx/smartbook/server/api/Api;", "api", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "directoriesManager", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "<init>", "(Lcom/kursx/smartbook/server/api/Api;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/common/files/DirectoriesManager;Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "Lcom/kursx/smartbook/db/table/BookEntity;", "book", "Lkotlin/Result;", "Ljava/io/File;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/db/table/BookEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/server/api/Api;", "c", "Lcom/kursx/smartbook/prefs/Preferences;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "f", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "chapters_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Sb2BookDownloaderImpl implements Sb2BookDownloader {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Api api;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DirectoriesManager directoriesManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: com.kursx.smartbook.chapters.Sb2BookDownloaderImpl$invoke$1 */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.chapters.Sb2BookDownloaderImpl", m151441f = "Sb2BookDownloader.kt", m151442l = {26}, m151443m = "invoke-gIAlu-s")
    static final class C145091 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        Object f106795l;

        /* JADX INFO: renamed from: m */
        Object f106796m;

        /* JADX INFO: renamed from: n */
        /* synthetic */ Object f106797n;

        /* JADX INFO: renamed from: p */
        int f106799p;

        C145091(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f106797n = obj;
            this.f106799p |= Integer.MIN_VALUE;
            return Sb2BookDownloaderImpl.this.invoke(null, this);
        }
    }

    public Sb2BookDownloaderImpl(Api api, Preferences prefs, DirectoriesManager directoriesManager, AnalyticsImpl analytics) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(directoriesManager, "directoriesManager");
        Intrinsics.m151744j(analytics, "analytics");
        this.api = api;
        this.prefs = prefs;
        this.directoriesManager = directoriesManager;
        this.analytics = analytics;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Object invoke(BookEntity bookEntity, Continuation continuation) {
        C145091 c145091;
        Object objM150685b;
        BookEntity bookEntity2;
        Sb2BookDownloaderImpl sb2BookDownloaderImpl;
        if (continuation instanceof C145091) {
            c145091 = (C145091) continuation;
            int i3 = c145091.f106799p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c145091.f106799p = i3 - Integer.MIN_VALUE;
            } else {
                c145091 = new C145091(continuation);
            }
        } else {
            c145091 = new C145091(continuation);
        }
        C145091 c145092 = c145091;
        Object objM106207k = c145092.f106797n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c145092.f106799p;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(objM106207k);
                Result.Companion companion = Result.INSTANCE;
                this.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "sb2"));
                Api api = this.api;
                String strM101715t = bookEntity.m101715t();
                String strM104959v = this.prefs.m104959v();
                String strM101713r = bookEntity.m101713r();
                String name = bookEntity.getName();
                String author = bookEntity.getAuthor();
                String encoding = bookEntity.getEncoding();
                if (encoding == null) {
                    encoding = Charsets.UTF_8.name();
                }
                String str = encoding;
                Intrinsics.m151741g(str);
                String splitter = bookEntity.getSplitter();
                c145092.f106795l = bookEntity;
                c145092.f106796m = this;
                c145092.f106799p = 1;
                objM106207k = api.m106207k(strM101715t, strM104959v, strM101713r, name, author, str, splitter, c145092);
                if (objM106207k == objF) {
                    return objF;
                }
                bookEntity2 = bookEntity;
                sb2BookDownloaderImpl = this;
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sb2BookDownloaderImpl = (Sb2BookDownloaderImpl) c145092.f106796m;
                bookEntity2 = (BookEntity) c145092.f106795l;
                ResultKt.m150695b(objM106207k);
            }
            File file = new File(sb2BookDownloaderImpl.directoriesManager.m101092j(), bookEntity2.m101713r() + ".sb2");
            ExtensionsKt.m106058e((ResponseBody) objM106207k, file, null, 2, null);
            objM150685b = Result.m150685b(file);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        Throwable thM150688e = Result.m150688e(objM150685b);
        if (thM150688e != null) {
            if (thM150688e instanceof HttpException) {
                LoggerKt.m108356c(new SmartBookHttpException((HttpException) thM150688e, "Sb2BookDownloader"), null, 2, null);
            } else {
                thM150688e.printStackTrace();
            }
        }
        return Result.m150684a(objM150685b);
    }
}
