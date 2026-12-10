package androidx.p507navigation;

import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Navigator.Name(NotificationCompat.CATEGORY_NAVIGATION)
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0014\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00122\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Landroidx/navigation/NavGraphNavigator;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/NavGraph;", "Landroidx/navigation/NavigatorProvider;", "navigatorProvider", "<init>", "(Landroidx/navigation/NavigatorProvider;)V", "Landroidx/navigation/NavBackStackEntry;", "entry", "Landroidx/navigation/NavOptions;", "navOptions", "Landroidx/navigation/Navigator$Extras;", "navigatorExtras", "", "m", "(Landroidx/navigation/NavBackStackEntry;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V", "l", "()Landroidx/navigation/NavGraph;", "", "entries", "e", "(Ljava/util/List;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V", "c", "Landroidx/navigation/NavigatorProvider;", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public class NavGraphNavigator extends Navigator<NavGraph> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final NavigatorProvider navigatorProvider;

    public NavGraphNavigator(NavigatorProvider navigatorProvider) {
        Intrinsics.m151744j(navigatorProvider, "navigatorProvider");
        this.navigatorProvider = navigatorProvider;
    }

    /* JADX INFO: renamed from: m */
    private final void m38795m(NavBackStackEntry entry, NavOptions navOptions, Navigator.Extras navigatorExtras) {
        NavDestination destination = entry.getDestination();
        Intrinsics.m151742h(destination, "null cannot be cast to non-null type androidx.navigation.NavGraph");
        NavGraph navGraph = (NavGraph) destination;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f175969b = entry.m38556c();
        int startDestId = navGraph.getStartDestId();
        String startDestinationRoute = navGraph.getStartDestinationRoute();
        if (startDestId == 0 && startDestinationRoute == null) {
            throw new IllegalStateException(("no start destination defined via app:startDestination for " + navGraph.mo38755m()).toString());
        }
        NavDestination navDestinationM38781M = startDestinationRoute != null ? navGraph.m38781M(startDestinationRoute, false) : (NavDestination) navGraph.getNodes().m2638e(startDestId);
        if (navDestinationM38781M == null) {
            throw new IllegalArgumentException("navigation destination " + navGraph.m38784P() + " is not a direct child of this NavGraph");
        }
        if (startDestinationRoute != null) {
            if (!Intrinsics.m151739e(startDestinationRoute, navDestinationM38781M.getRoute())) {
                NavDestination.DeepLinkMatch deepLinkMatchM38743A = navDestinationM38781M.m38743A(startDestinationRoute);
                Bundle matchingArgs = deepLinkMatchM38743A != null ? deepLinkMatchM38743A.getMatchingArgs() : null;
                if (matchingArgs != null && !matchingArgs.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putAll(matchingArgs);
                    Object obj = objectRef.f175969b;
                    if (((Bundle) obj) != null) {
                        bundle.putAll((Bundle) obj);
                    }
                    objectRef.f175969b = bundle;
                }
            }
            if (!navDestinationM38781M.m38754l().isEmpty()) {
                List listM38552a = NavArgumentKt.m38552a(navDestinationM38781M.m38754l(), new Function1<String, Boolean>() { // from class: androidx.navigation.NavGraphNavigator$navigate$missingRequiredArgs$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(String key) {
                        Intrinsics.m151744j(key, "key");
                        Object obj2 = objectRef.f175969b;
                        boolean z2 = true;
                        if (obj2 != null && ((Bundle) obj2).containsKey(key)) {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                    }
                });
                if (!listM38552a.isEmpty()) {
                    throw new IllegalArgumentException(("Cannot navigate to startDestination " + navDestinationM38781M + ". Missing required arguments [" + listM38552a + ']').toString());
                }
            }
        }
        this.navigatorProvider.mo38733d(navDestinationM38781M.getNavigatorName()).mo38796e(CollectionsKt.m151033e(m38978b().mo38651a(navDestinationM38781M, navDestinationM38781M.m38750f((Bundle) objectRef.f175969b))), navOptions, navigatorExtras);
    }

    @Override // androidx.p507navigation.Navigator
    /* JADX INFO: renamed from: e */
    public void mo38796e(List entries, NavOptions navOptions, Navigator.Extras navigatorExtras) {
        Intrinsics.m151744j(entries, "entries");
        Iterator it = entries.iterator();
        while (it.hasNext()) {
            m38795m((NavBackStackEntry) it.next(), navOptions, navigatorExtras);
        }
    }

    @Override // androidx.p507navigation.Navigator
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public NavGraph mo38502a() {
        return new NavGraph(this);
    }
}
