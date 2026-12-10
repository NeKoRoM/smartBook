package by.kirich1409.viewbindingdelegate;

import androidx.viewbinding.ViewBinding;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00028\u0001H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m150671d2 = {"Landroidx/activity/ComponentActivity;", "A", "Landroidx/viewbinding/ViewBinding;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/viewbinding/ViewBinding;)V"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class ActivityViewBindings$viewBinding$3 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: g */
    public static final ActivityViewBindings$viewBinding$3 f49678g = new ActivityViewBindings$viewBinding$3();

    public ActivityViewBindings$viewBinding$3() {
        super(1);
    }

    /* JADX INFO: renamed from: b */
    public final void m42692b(ViewBinding it) {
        Intrinsics.m151744j(it, "it");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m42692b((ViewBinding) obj);
        return Unit.f175455a;
    }
}
