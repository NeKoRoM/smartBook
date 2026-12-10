package androidx.p507navigation.fragment;

import android.util.Log;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleEventObserver;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p507navigation.NavBackStackEntry;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Landroidx/navigation/NavBackStackEntry;", "entry", "Landroidx/lifecycle/LifecycleEventObserver;", "c", "(Landroidx/navigation/NavBackStackEntry;)Landroidx/lifecycle/LifecycleEventObserver;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class FragmentNavigator$fragmentViewObserver$1 extends Lambda implements Function1<NavBackStackEntry, LifecycleEventObserver> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ FragmentNavigator f46033g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FragmentNavigator$fragmentViewObserver$1(FragmentNavigator fragmentNavigator) {
        super(1);
        this.f46033g = fragmentNavigator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m39048f(FragmentNavigator this$0, NavBackStackEntry entry, LifecycleOwner owner, Lifecycle.Event event) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(entry, "$entry");
        Intrinsics.m151744j(owner, "owner");
        Intrinsics.m151744j(event, "event");
        if (event == Lifecycle.Event.ON_RESUME && ((List) this$0.m38978b().getBackStack().getValue()).contains(entry)) {
            if (this$0.m39034y(2)) {
                Log.v("FragmentNavigator", "Marking transition complete for entry " + entry + " due to fragment " + owner + " view lifecycle reaching RESUMED");
            }
            this$0.m38978b().mo38652e(entry);
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            if (this$0.m39034y(2)) {
                Log.v("FragmentNavigator", "Marking transition complete for entry " + entry + " due to fragment " + owner + " view lifecycle reaching DESTROYED");
            }
            this$0.m38978b().mo38652e(entry);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final LifecycleEventObserver invoke(final NavBackStackEntry entry) {
        Intrinsics.m151744j(entry, "entry");
        final FragmentNavigator fragmentNavigator = this.f46033g;
        return new LifecycleEventObserver() { // from class: androidx.navigation.fragment.d
            @Override // androidx.p504lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                FragmentNavigator$fragmentViewObserver$1.m39048f(fragmentNavigator, entry, lifecycleOwner, event);
            }
        };
    }
}
