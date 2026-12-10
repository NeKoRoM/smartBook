package by.kirich1409.viewbindingdelegate;

import android.view.View;
import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 176)
@SourceDebugExtension
public final /* synthetic */ class FragmentViewBindings$viewBinding$2 extends FunctionReferenceImpl implements Function1<Fragment, View> {

    /* JADX INFO: renamed from: b */
    public static final FragmentViewBindings$viewBinding$2 f49697b = new FragmentViewBindings$viewBinding$2();

    public FragmentViewBindings$viewBinding$2() {
        super(1, Fragment.class, "requireView", "requireView()Landroid/view/View;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final View invoke(Fragment p2) {
        Intrinsics.m151744j(p2, "p0");
        return p2.requireView();
    }
}
