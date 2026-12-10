package androidx.p507navigation;

import android.content.Context;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.ViewModelStore;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Landroidx/navigation/NavHostController;", "Landroidx/navigation/NavController;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroidx/lifecycle/LifecycleOwner;", "owner", "", "s0", "(Landroidx/lifecycle/LifecycleOwner;)V", "Landroidx/lifecycle/ViewModelStore;", "viewModelStore", "t0", "(Landroidx/lifecycle/ViewModelStore;)V", "navigation-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public class NavHostController extends NavController {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavHostController(Context context) {
        super(context);
        Intrinsics.m151744j(context, "context");
    }

    @Override // androidx.p507navigation.NavController
    /* JADX INFO: renamed from: s0 */
    public final void mo38644s0(LifecycleOwner owner) {
        Intrinsics.m151744j(owner, "owner");
        super.mo38644s0(owner);
    }

    @Override // androidx.p507navigation.NavController
    /* JADX INFO: renamed from: t0 */
    public final void mo38645t0(ViewModelStore viewModelStore) {
        Intrinsics.m151744j(viewModelStore, "viewModelStore");
        super.mo38645t0(viewModelStore);
    }
}
