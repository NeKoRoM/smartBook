package androidx.p507navigation;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Landroidx/navigation/NavBackStackEntry;", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/navigation/NavBackStackEntry;)V"}, m150672k = 3, m150673mv = {1, 8, 0})
final class NavController$popBackStackInternal$1 extends Lambda implements Function1<NavBackStackEntry, Unit> {

    /* JADX INFO: renamed from: g */
    public static final NavController$popBackStackInternal$1 f45763g = new NavController$popBackStackInternal$1();

    NavController$popBackStackInternal$1() {
        super(1);
    }

    /* JADX INFO: renamed from: b */
    public final void m38674b(NavBackStackEntry it) {
        Intrinsics.m151744j(it, "it");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m38674b((NavBackStackEntry) obj);
        return Unit.f175455a;
    }
}
