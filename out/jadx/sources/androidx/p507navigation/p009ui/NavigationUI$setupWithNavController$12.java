package androidx.p507navigation.p009ui;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.p507navigation.FloatingWindow;
import androidx.p507navigation.NavController;
import androidx.p507navigation.NavDestination;
import com.google.android.material.navigation.NavigationBarView;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"androidx/navigation/ui/NavigationUI$setupWithNavController$12", "Landroidx/navigation/NavController$OnDestinationChangedListener;", "Landroidx/navigation/NavController;", "controller", "Landroidx/navigation/NavDestination;", "destination", "Landroid/os/Bundle;", "arguments", "", "a", "(Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V", "navigation-ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class NavigationUI$setupWithNavController$12 implements NavController.OnDestinationChangedListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WeakReference f46145a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ NavController f46146b;

    @Override // androidx.navigation.NavController.OnDestinationChangedListener
    /* JADX INFO: renamed from: a */
    public void mo38658a(NavController controller, NavDestination destination, Bundle arguments) {
        Intrinsics.m151744j(controller, "controller");
        Intrinsics.m151744j(destination, "destination");
        NavigationBarView navigationBarView = (NavigationBarView) this.f46145a.get();
        if (navigationBarView == null) {
            this.f46146b.m38637l0(this);
            return;
        }
        if (destination instanceof FloatingWindow) {
            return;
        }
        Menu menu = navigationBarView.getMenu();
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
}
