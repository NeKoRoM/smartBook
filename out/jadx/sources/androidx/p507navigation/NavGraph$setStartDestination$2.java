package androidx.p507navigation;

import androidx.p507navigation.serialization.RouteSerializerKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m150671d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/navigation/NavDestination;", "startDestination", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/navigation/NavDestination;)Ljava/lang/String;"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
final class NavGraph$setStartDestination$2 extends Lambda implements Function1<NavDestination, String> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Object f45847g;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final String invoke(NavDestination startDestination) {
        Intrinsics.m151744j(startDestination, "startDestination");
        Map mapM38754l = startDestination.m38754l();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.m151195f(mapM38754l.size()));
        for (Map.Entry entry : mapM38754l.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((NavArgument) entry.getValue()).getType());
        }
        return RouteSerializerKt.m39157f(this.f45847g, linkedHashMap);
    }
}
