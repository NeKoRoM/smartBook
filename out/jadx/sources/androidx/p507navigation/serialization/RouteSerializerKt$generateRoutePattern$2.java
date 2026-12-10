package androidx.p507navigation.serialization;

import androidx.p507navigation.NavType;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\b\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H\n¢\u0006\u0004\b\t\u0010\n"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "index", "", "argName", "Landroidx/navigation/NavType;", "", "navType", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILjava/lang/String;Landroidx/navigation/NavType;)V"}, m150672k = 3, m150673mv = {1, 8, 0})
final class RouteSerializerKt$generateRoutePattern$2 extends Lambda implements Function3<Integer, String, NavType<Object>, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ RouteBuilder f46125g;

    /* JADX INFO: renamed from: b */
    public final void m39160b(int i3, String argName, NavType navType) {
        Intrinsics.m151744j(argName, "argName");
        Intrinsics.m151744j(navType, "navType");
        this.f46125g.m39136d(i3, argName, navType);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m39160b(((Number) obj).intValue(), (String) obj2, (NavType) obj3);
        return Unit.f175455a;
    }
}
