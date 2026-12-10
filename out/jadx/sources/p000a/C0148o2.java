package p000a;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: a.o2 */
/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class C0148o2 {
    /* JADX INFO: renamed from: a */
    public static final void m127a(AbstractC0227w1 abstractC0227w1, FragmentManager fragmentManager, String str) {
        Intrinsics.m151744j(abstractC0227w1, "<this>");
        Intrinsics.m151744j(fragmentManager, "fragmentManager");
        List<Fragment> listM30943B0 = fragmentManager.m30943B0();
        Intrinsics.m151743i(listM30943B0, "fragmentManager.fragments");
        for (Fragment fragment : listM30943B0) {
            BottomSheetDialogFragment bottomSheetDialogFragment = fragment instanceof BottomSheetDialogFragment ? (BottomSheetDialogFragment) fragment : null;
            if (bottomSheetDialogFragment != null) {
                bottomSheetDialogFragment.dismiss();
            }
        }
        abstractC0227w1.show(fragmentManager, str);
    }
}
