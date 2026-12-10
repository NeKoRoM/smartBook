package p000a;

import androidx.fragment.app.FragmentManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: a.r0 */
/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class C0176r0 extends Lambda implements Function1<Object, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C0215v f963g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0176r0(C0215v c0215v) {
        super(1);
        this.f963g = c0215v;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C0215v c0215v = this.f963g;
            int i3 = C0215v.f1124h;
            c0215v.getClass();
            C0000a c0000a = new C0000a();
            FragmentManager parentFragmentManager = c0215v.getParentFragmentManager();
            Intrinsics.m151743i(parentFragmentManager, "parentFragmentManager");
            C0148o2.m127a(c0000a, parentFragmentManager, "BNPL_BOTTOM_SHEET_FRAGMENT");
        }
        return Unit.f175455a;
    }
}
