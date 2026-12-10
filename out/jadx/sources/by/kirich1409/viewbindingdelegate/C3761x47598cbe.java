package by.kirich1409.viewbindingdelegate;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.viewbinding.ViewBinding;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: by.kirich1409.viewbindingdelegate.FragmentViewBindings$viewBinding$$inlined$viewBindingFragmentWithCallbacks$2 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0005\u001a\u00028\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Landroidx/fragment/app/Fragment;", "F", "Landroidx/viewbinding/ViewBinding;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "fragment", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/fragment/app/Fragment;)Landroidx/viewbinding/ViewBinding;", "by/kirich1409/viewbindingdelegate/FragmentViewBindings$viewBinding$5"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C3761x47598cbe extends Lambda implements Function1<Fragment, ViewBinding> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function1 f49694g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ int f49695h;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ViewBinding invoke(Fragment fragment) {
        Intrinsics.m151744j(fragment, "fragment");
        Function1 function1 = this.f49694g;
        View viewRequireView = fragment.requireView();
        Intrinsics.m151743i(viewRequireView, "fragment.requireView()");
        View viewM27952t0 = ViewCompat.m27952t0(viewRequireView, this.f49695h);
        Intrinsics.m151743i(viewM27952t0, "requireViewById(this, id)");
        return (ViewBinding) function1.invoke(viewM27952t0);
    }
}
