package app.cash.sqldelight.driver.android;

import androidx.sqlite.p010db.SupportSQLiteProgram;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Landroidx/sqlite/db/SupportSQLiteProgram;", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/sqlite/db/SupportSQLiteProgram;)V"}, m150672k = 3, m150673mv = {1, 9, 0})
final class AndroidQuery$bindBoolean$1 extends Lambda implements Function1<SupportSQLiteProgram, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Boolean f49595g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ int f49596h;

    /* JADX INFO: renamed from: b */
    public final void m42659b(SupportSQLiteProgram it) {
        Intrinsics.m151744j(it, "it");
        Boolean bool = this.f49595g;
        if (bool == null) {
            it.mo40382C0(this.f49596h + 1);
        } else {
            it.mo40388u0(this.f49596h + 1, bool.booleanValue() ? 1L : 0L);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m42659b((SupportSQLiteProgram) obj);
        return Unit.f175455a;
    }
}
