package org.koin.p423mp;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.koin.core.KoinApplication;
import org.koin.core.logger.Level;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Lorg/koin/core/KoinApplication;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lorg/koin/core/KoinApplication;)V"}, m150672k = 3, m150673mv = {1, 9, 0})
final class KoinPlatform$startKoin$1 extends Lambda implements Function1<KoinApplication, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Level f187483g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ List f187484h;

    /* JADX INFO: renamed from: b */
    public final void m165213b(KoinApplication startKoin) {
        Intrinsics.m151744j(startKoin, "$this$startKoin");
        startKoin.m164992d(KoinPlatformTools.f187486a.m165217c(this.f187483g));
        startKoin.m164993e(this.f187484h);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m165213b((KoinApplication) obj);
        return Unit.f175455a;
    }
}
