package androidx.p507navigation.p009ui;

import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import androidx.p507navigation.ActivityNavigator;
import androidx.p507navigation.FloatingWindow;
import androidx.p507navigation.NavController;
import androidx.p507navigation.NavDestination;
import androidx.p507navigation.NavGraph;
import androidx.p507navigation.NavOptions;
import androidx.p507navigation.p009ui.NavigationUI;
import com.google.android.material.navigation.NavigationBarView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\b*\u00020\u00102\b\b\u0001\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Landroidx/navigation/ui/NavigationUI;", "", "<init>", "()V", "Landroid/view/MenuItem;", "item", "Landroidx/navigation/NavController;", "navController", "", "c", "(Landroid/view/MenuItem;Landroidx/navigation/NavController;)Z", "Lcom/google/android/material/navigation/NavigationBarView;", "navigationBarView", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/google/android/material/navigation/NavigationBarView;Landroidx/navigation/NavController;)V", "Landroidx/navigation/NavDestination;", "", "destId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/navigation/NavDestination;I)Z", "navigation-ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class NavigationUI {

    /* JADX INFO: renamed from: a */
    public static final NavigationUI f46144a = new NavigationUI();

    private NavigationUI() {
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m39171b(NavDestination navDestination, int i3) {
        Intrinsics.m151744j(navDestination, "<this>");
        Iterator f180295a = NavDestination.INSTANCE.m38765c(navDestination).getF180295a();
        while (f180295a.hasNext()) {
            if (((NavDestination) f180295a.next()).getId() == i3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m39172c(MenuItem item, NavController navController) {
        Intrinsics.m151744j(item, "item");
        Intrinsics.m151744j(navController, "navController");
        NavOptions.Builder builderM38842l = new NavOptions.Builder().m38835d(true).m38842l(true);
        NavDestination navDestinationM38621E = navController.m38621E();
        Intrinsics.m151741g(navDestinationM38621E);
        NavGraph parent = navDestinationM38621E.getParent();
        Intrinsics.m151741g(parent);
        if (parent.m38779I(item.getItemId()) instanceof ActivityNavigator.Destination) {
            builderM38842l.m38833b(R.anim.f46153a).m38834c(R.anim.f46154b).m38836e(R.anim.f46155c).m38837f(R.anim.f46156d);
        } else {
            builderM38842l.m38833b(R.animator.f46157a).m38834c(R.animator.f46158b).m38836e(R.animator.f46159c).m38837f(R.animator.f46160d);
        }
        if ((item.getOrder() & 196608) == 0) {
            builderM38842l.m38838g(NavGraph.INSTANCE.m38789b(navController.m38622G()).getId(), false, true);
        }
        try {
            navController.m38629S(item.getItemId(), null, builderM38842l.m38832a());
            NavDestination navDestinationM38621E2 = navController.m38621E();
            return navDestinationM38621E2 != null && m39171b(navDestinationM38621E2, item.getItemId());
        } catch (IllegalArgumentException e3) {
            Log.i("NavigationUI", "Ignoring onNavDestinationSelected for MenuItem " + NavDestination.INSTANCE.m38764b(navController.getContext(), item.getItemId()) + " as it cannot be found from the current destination " + navController.m38621E(), e3);
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m39173d(NavigationBarView navigationBarView, final NavController navController) {
        Intrinsics.m151744j(navigationBarView, "navigationBarView");
        Intrinsics.m151744j(navController, "navController");
        navigationBarView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() { // from class: i.a
            @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
            /* JADX INFO: renamed from: a */
            public final boolean mo77178a(MenuItem menuItem) {
                return NavigationUI.m39174e(navController, menuItem);
            }
        });
        final WeakReference weakReference = new WeakReference(navigationBarView);
        navController.m38642r(new NavController.OnDestinationChangedListener() { // from class: androidx.navigation.ui.NavigationUI$setupWithNavController$9
            @Override // androidx.navigation.NavController.OnDestinationChangedListener
            /* JADX INFO: renamed from: a */
            public void mo38658a(NavController controller, NavDestination destination, Bundle arguments) {
                Intrinsics.m151744j(controller, "controller");
                Intrinsics.m151744j(destination, "destination");
                NavigationBarView navigationBarView2 = (NavigationBarView) weakReference.get();
                if (navigationBarView2 == null) {
                    navController.m38637l0(this);
                    return;
                }
                if (destination instanceof FloatingWindow) {
                    return;
                }
                Menu menu = navigationBarView2.getMenu();
                Intrinsics.m151743i(menu, "view.menu");
                int size = menu.size();
                for (int i3 = 0; i3 < size; i3++) {
                    MenuItem item = menu.getItem(i3);
                    Intrinsics.m151740f(item, "getItem(index)");
                    if (NavigationUI.m39171b(destination, item.getItemId())) {
                        item.setChecked(true);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final boolean m39174e(NavController navController, MenuItem item) {
        Intrinsics.m151744j(navController, "$navController");
        Intrinsics.m151744j(item, "item");
        return m39172c(item, navController);
    }
}
