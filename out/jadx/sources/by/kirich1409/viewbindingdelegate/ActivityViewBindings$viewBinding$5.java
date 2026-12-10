package by.kirich1409.viewbindingdelegate;

import androidx.view.ComponentActivity;
import androidx.viewbinding.ViewBinding;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001a\u00028\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m150671d2 = {"Landroidx/activity/ComponentActivity;", "A", "Landroidx/viewbinding/ViewBinding;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "activity", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/activity/ComponentActivity;)Landroidx/viewbinding/ViewBinding;"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class ActivityViewBindings$viewBinding$5 extends Lambda implements Function1<ComponentActivity, ViewBinding> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function1 f49680g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Function1 f49681h;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ViewBinding invoke(ComponentActivity activity) {
        Intrinsics.m151744j(activity, "activity");
        return (ViewBinding) this.f49680g.invoke(this.f49681h.invoke(activity));
    }
}
