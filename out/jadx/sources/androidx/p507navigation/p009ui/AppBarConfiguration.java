package androidx.p507navigation.p009ui;

import androidx.p507navigation.NavDestination;
import androidx.p507navigation.NavGraph;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002\r\u000eJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u000f"}, m150671d2 = {"Landroidx/navigation/ui/AppBarConfiguration;", "", "Landroidx/navigation/NavDestination;", "destination", "", "a", "(Landroidx/navigation/NavDestination;)Z", "", "", "Ljava/util/Set;", "getTopLevelDestinations", "()Ljava/util/Set;", "topLevelDestinations", "Builder", "OnNavigateUpListener", "navigation-ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AppBarConfiguration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Set topLevelDestinations;

    @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Landroidx/navigation/ui/AppBarConfiguration$Builder;", "", "navigation-ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Builder {
    }

    @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, m150671d2 = {"Landroidx/navigation/ui/AppBarConfiguration$OnNavigateUpListener;", "", "navigation-ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public interface OnNavigateUpListener {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m39168a(NavDestination destination) {
        Intrinsics.m151744j(destination, "destination");
        for (NavDestination navDestination : NavDestination.INSTANCE.m38765c(destination)) {
            if (this.topLevelDestinations.contains(Integer.valueOf(navDestination.getId())) && (!(navDestination instanceof NavGraph) || destination.getId() == NavGraph.INSTANCE.m38789b((NavGraph) navDestination).getId())) {
                return true;
            }
        }
        return false;
    }
}
