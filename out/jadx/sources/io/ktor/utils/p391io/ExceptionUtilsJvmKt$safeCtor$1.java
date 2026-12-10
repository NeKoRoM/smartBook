package io.ktor.utils.p391io;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0010\u0003\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Throwable;)Ljava/lang/Throwable;"}, m150672k = 3, m150673mv = {1, 7, 1})
public final class ExceptionUtilsJvmKt$safeCtor$1 extends Lambda implements Function1<Throwable, Throwable> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function1 f170061g;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Throwable invoke(Throwable e3) {
        Object objM150685b;
        Intrinsics.m151744j(e3, "e");
        Function1 function1 = this.f170061g;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM150685b = Result.m150685b((Throwable) function1.invoke(e3));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        if (Result.m150690g(objM150685b)) {
            objM150685b = null;
        }
        return (Throwable) objM150685b;
    }
}
