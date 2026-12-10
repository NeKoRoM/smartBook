package androidx.p507navigation.fragment;

import android.content.Context;
import android.os.Bundle;
import androidx.core.os.BundleKt;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p507navigation.NavHostController;
import androidx.p509savedstate.SavedStateRegistry;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Landroidx/navigation/NavHostController;", "f", "()Landroidx/navigation/NavHostController;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class NavHostFragment$navHostController$2 extends Lambda implements Function0<NavHostController> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ NavHostFragment f46043g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NavHostFragment$navHostController$2(NavHostFragment navHostFragment) {
        super(0);
        this.f46043g = navHostFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Bundle m39064g(NavHostController this_apply) {
        Intrinsics.m151744j(this_apply, "$this_apply");
        Bundle bundleM38639o0 = this_apply.m38639o0();
        if (bundleM38639o0 != null) {
            return bundleM38639o0;
        }
        Bundle EMPTY = Bundle.EMPTY;
        Intrinsics.m151743i(EMPTY, "EMPTY");
        return EMPTY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Bundle m39065i(NavHostFragment this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        if (this$0.graphId != 0) {
            return BundleKt.m27422b(TuplesKt.m150704a("android-support-nav:fragment:graphId", Integer.valueOf(this$0.graphId)));
        }
        Bundle bundle = Bundle.EMPTY;
        Intrinsics.m151743i(bundle, "{\n                    Bu…e.EMPTY\n                }");
        return bundle;
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final NavHostController invoke() {
        Context context = this.f46043g.getContext();
        if (context == null) {
            throw new IllegalStateException("NavController cannot be created before the fragment is attached");
        }
        Intrinsics.m151743i(context, "checkNotNull(context) {\n…s attached\"\n            }");
        final NavHostController navHostController = new NavHostController(context);
        final NavHostFragment navHostFragment = this.f46043g;
        navHostController.mo38644s0(navHostFragment);
        ViewModelStore viewModelStore = navHostFragment.getViewModelStore();
        Intrinsics.m151743i(viewModelStore, "viewModelStore");
        navHostController.mo38645t0(viewModelStore);
        navHostFragment.m39058X(navHostController);
        Bundle bundleM40651b = navHostFragment.getSavedStateRegistry().m40651b("android-support-nav:fragment:navControllerState");
        if (bundleM40651b != null) {
            navHostController.m38638m0(bundleM40651b);
        }
        navHostFragment.getSavedStateRegistry().m40656h("android-support-nav:fragment:navControllerState", new SavedStateRegistry.SavedStateProvider() { // from class: androidx.navigation.fragment.e
            @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
            /* JADX INFO: renamed from: d */
            public final Bundle mo354d() {
                return NavHostFragment$navHostController$2.m39064g(navHostController);
            }
        });
        Bundle bundleM40651b2 = navHostFragment.getSavedStateRegistry().m40651b("android-support-nav:fragment:graphId");
        if (bundleM40651b2 != null) {
            navHostFragment.graphId = bundleM40651b2.getInt("android-support-nav:fragment:graphId");
        }
        navHostFragment.getSavedStateRegistry().m40656h("android-support-nav:fragment:graphId", new SavedStateRegistry.SavedStateProvider() { // from class: androidx.navigation.fragment.f
            @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
            /* JADX INFO: renamed from: d */
            public final Bundle mo354d() {
                return NavHostFragment$navHostController$2.m39065i(navHostFragment);
            }
        });
        if (navHostFragment.graphId != 0) {
            navHostController.m38640p0(navHostFragment.graphId);
        } else {
            Bundle arguments = navHostFragment.getArguments();
            int i3 = arguments != null ? arguments.getInt("android-support-nav:fragment:graphId") : 0;
            Bundle bundle = arguments != null ? arguments.getBundle("android-support-nav:fragment:startDestinationArgs") : null;
            if (i3 != 0) {
                navHostController.m38641q0(i3, bundle);
            }
        }
        return navHostController;
    }
}
