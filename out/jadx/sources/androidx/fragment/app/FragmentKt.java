package androidx.fragment.app;

import android.os.Bundle;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001aQ\u0010\r\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000126\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0002\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Landroidx/fragment/app/Fragment;", "", "requestKey", "Landroid/os/Bundle;", "result", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Landroid/os/Bundle;)V", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "bundle", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "c", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "fragment-ktx_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class FragmentKt {
    /* JADX INFO: renamed from: b */
    public static final void m30875b(Fragment fragment, String requestKey, Bundle result) {
        Intrinsics.m151744j(fragment, "<this>");
        Intrinsics.m151744j(requestKey, "requestKey");
        Intrinsics.m151744j(result, "result");
        fragment.getParentFragmentManager().m30962H1(requestKey, result);
    }

    /* JADX INFO: renamed from: c */
    public static final void m30876c(Fragment fragment, String requestKey, final Function2 listener) {
        Intrinsics.m151744j(fragment, "<this>");
        Intrinsics.m151744j(requestKey, "requestKey");
        Intrinsics.m151744j(listener, "listener");
        fragment.getParentFragmentManager().m30965I1(requestKey, fragment, new FragmentResultListener() { // from class: androidx.fragment.app.n
            @Override // androidx.fragment.app.FragmentResultListener
            /* JADX INFO: renamed from: a */
            public final void mo31049a(String str, Bundle bundle) {
                FragmentKt.m30877d(listener, str, bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m30877d(Function2 tmp0, String p2, Bundle p3) {
        Intrinsics.m151744j(tmp0, "$tmp0");
        Intrinsics.m151744j(p2, "p0");
        Intrinsics.m151744j(p3, "p1");
        tmp0.invoke(p2, p3);
    }
}
