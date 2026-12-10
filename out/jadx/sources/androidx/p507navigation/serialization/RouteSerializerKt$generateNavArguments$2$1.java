package androidx.p507navigation.serialization;

import androidx.p507navigation.NavArgumentBuilder;
import androidx.p507navigation.NavType;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/navigation/NavArgumentBuilder;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/navigation/NavArgumentBuilder;)V"}, m150672k = 3, m150673mv = {1, 8, 0})
final class RouteSerializerKt$generateNavArguments$2$1 extends Lambda implements Function1<NavArgumentBuilder, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ KSerializer f46120g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ int f46121h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Map f46122i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ String f46123j;

    /* JADX INFO: renamed from: b */
    public final void m39159b(NavArgumentBuilder navArgument) {
        Intrinsics.m151744j(navArgument, "$this$navArgument");
        SerialDescriptor serialDescriptorMo55169d = this.f46120g.getDescriptor().mo55169d(this.f46121h);
        boolean zMo55167b = serialDescriptorMo55169d.mo55167b();
        NavType navTypeM39154c = RouteSerializerKt.m39154c(serialDescriptorMo55169d, this.f46122i);
        if (navTypeM39154c == null) {
            throw new IllegalArgumentException(RouteSerializerKt.m39158g(this.f46123j, serialDescriptorMo55169d.getSerialName(), this.f46120g.getDescriptor().getSerialName(), this.f46122i.toString()));
        }
        navArgument.m38550b(navTypeM39154c);
        navArgument.m38549a(zMo55167b);
        if (this.f46120g.getDescriptor().mo55174i(this.f46121h)) {
            navArgument.m38551c(true);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m39159b((NavArgumentBuilder) obj);
        return Unit.f175455a;
    }
}
