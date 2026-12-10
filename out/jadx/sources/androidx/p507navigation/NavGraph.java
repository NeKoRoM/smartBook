package androidx.p507navigation;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.collection.SparseArrayCompat;
import androidx.collection.SparseArrayKt;
import androidx.p507navigation.common.R;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010)\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0016\u0018\u0000 M2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002:\u0001NB\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00012\b\b\u0001\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010 \u001a\u0004\u0018\u00010\u00012\b\b\u0001\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u0004\u0018\u00010\u00012\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u0004\u0018\u00010\u00012\u0006\u0010#\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u0010H\u0007¢\u0006\u0004\b'\u0010(J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00010)H\u0086\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\"H\u0016¢\u0006\u0004\b,\u0010-J\u001a\u00100\u001a\u00020\u00102\b\u0010/\u001a\u0004\u0018\u00010.H\u0096\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u001cH\u0016¢\u0006\u0004\b2\u00103R\u001d\u00109\u001a\b\u0012\u0004\u0012\u00020\u0001048G¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0016\u0010;\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010\u001eR\u0018\u0010>\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R.\u0010D\u001a\u0004\u0018\u00010\"2\b\u0010?\u001a\u0004\u0018\u00010\"8\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010=\u001a\u0004\bA\u0010-\"\u0004\bB\u0010CR$\u0010H\u001a\u00020\u001c2\u0006\u0010;\u001a\u00020\u001c8G@BX\u0086\u000e¢\u0006\f\u001a\u0004\bE\u00103\"\u0004\bF\u0010GR\u0014\u0010J\u001a\u00020\"8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010-R\u0011\u0010L\u001a\u00020\"8G¢\u0006\u0006\u001a\u0004\bK\u0010-¨\u0006O"}, m150671d2 = {"Landroidx/navigation/NavGraph;", "Landroidx/navigation/NavDestination;", "", "Landroidx/navigation/Navigator;", "navGraphNavigator", "<init>", "(Landroidx/navigation/Navigator;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "B", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroidx/navigation/NavDeepLinkRequest;", "navDeepLinkRequest", "", "searchChildren", "searchParent", "lastVisited", "Landroidx/navigation/NavDestination$DeepLinkMatch;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "(Landroidx/navigation/NavDeepLinkRequest;ZZLandroidx/navigation/NavDestination;)Landroidx/navigation/NavDestination$DeepLinkMatch;", "z", "(Landroidx/navigation/NavDeepLinkRequest;)Landroidx/navigation/NavDestination$DeepLinkMatch;", "node", "H", "(Landroidx/navigation/NavDestination;)V", "", "resId", "I", "(I)Landroidx/navigation/NavDestination;", "N", "(ILandroidx/navigation/NavDestination;Z)Landroidx/navigation/NavDestination;", "", "route", "L", "(Ljava/lang/String;)Landroidx/navigation/NavDestination;", "searchParents", "M", "(Ljava/lang/String;Z)Landroidx/navigation/NavDestination;", "", "iterator", "()Ljava/util/Iterator;", "toString", "()Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/collection/SparseArrayCompat;", "o", "Landroidx/collection/SparseArrayCompat;", "O", "()Landroidx/collection/SparseArrayCompat;", "nodes", TtmlNode.TAG_P, "startDestId", CampaignEx.JSON_KEY_AD_Q, "Ljava/lang/String;", "startDestIdName", "startDestRoute", "r", "S", "V", "(Ljava/lang/String;)V", "startDestinationRoute", "R", "U", "(I)V", "startDestinationId", "m", "displayName", "P", "startDestDisplayName", "s", "Companion", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public class NavGraph extends NavDestination implements Iterable<NavDestination>, KMappedMarker {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final SparseArrayCompat nodes;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private int startDestId;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private String startDestIdName;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private String startDestinationRoute;

    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b*\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Landroidx/navigation/NavGraph$Companion;", "", "<init>", "()V", "Landroidx/navigation/NavGraph;", "Landroidx/navigation/NavDestination;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/navigation/NavGraph;)Landroidx/navigation/NavDestination;", "Lkotlin/sequences/Sequence;", "a", "(Landroidx/navigation/NavGraph;)Lkotlin/sequences/Sequence;", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Sequence m38788a(NavGraph navGraph) {
            Intrinsics.m151744j(navGraph, "<this>");
            return SequencesKt.m157785i(navGraph, new Function1<NavDestination, NavDestination>() { // from class: androidx.navigation.NavGraph$Companion$childHierarchy$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final NavDestination invoke(NavDestination it) {
                    Intrinsics.m151744j(it, "it");
                    if (!(it instanceof NavGraph)) {
                        return null;
                    }
                    NavGraph navGraph2 = (NavGraph) it;
                    return navGraph2.m38779I(navGraph2.getStartDestId());
                }
            });
        }

        /* JADX INFO: renamed from: b */
        public final NavDestination m38789b(NavGraph navGraph) {
            Intrinsics.m151744j(navGraph, "<this>");
            return (NavDestination) SequencesKt.m157795C(m38788a(navGraph));
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.NavGraph$iterator$1 */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000%\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m150671d2 = {"androidx/navigation/NavGraph$iterator$1", "", "Landroidx/navigation/NavDestination;", "", "hasNext", "()Z", "a", "()Landroidx/navigation/NavDestination;", "", "remove", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "index", "c", "Z", "wentToNext", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class C31561 implements Iterator<NavDestination>, KMutableIterator {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private int index = -1;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private boolean wentToNext;

        C31561() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public NavDestination next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.wentToNext = true;
            SparseArrayCompat nodes = NavGraph.this.getNodes();
            int i3 = this.index + 1;
            this.index = i3;
            return (NavDestination) nodes.m2649s(i3);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.index + 1 < NavGraph.this.getNodes().m2648r();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.wentToNext) {
                throw new IllegalStateException("You must call next() before you can remove an element");
            }
            SparseArrayCompat nodes = NavGraph.this.getNodes();
            ((NavDestination) nodes.m2649s(this.index)).m38746E(null);
            nodes.m2646p(this.index);
            this.index--;
            this.wentToNext = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavGraph(Navigator navGraphNavigator) {
        super(navGraphNavigator);
        Intrinsics.m151744j(navGraphNavigator, "navGraphNavigator");
        this.nodes = new SparseArrayCompat(0, 1, null);
    }

    /* JADX INFO: renamed from: U */
    private final void m38776U(int i3) {
        if (i3 != getId()) {
            if (this.startDestinationRoute != null) {
                m38777V(null);
            }
            this.startDestId = i3;
            this.startDestIdName = null;
            return;
        }
        throw new IllegalArgumentException(("Start destination " + i3 + " cannot use the same id as the graph " + this).toString());
    }

    /* JADX INFO: renamed from: V */
    private final void m38777V(String str) {
        int iHashCode;
        if (str == null) {
            iHashCode = 0;
        } else {
            if (Intrinsics.m151739e(str, getRoute())) {
                throw new IllegalArgumentException(("Start destination " + str + " cannot use the same route as the graph " + this).toString());
            }
            if (StringsKt.m158041n0(str)) {
                throw new IllegalArgumentException("Cannot have an empty start destination route");
            }
            iHashCode = NavDestination.INSTANCE.m38763a(str).hashCode();
        }
        this.startDestId = iHashCode;
        this.startDestinationRoute = str;
    }

    @Override // androidx.p507navigation.NavDestination
    /* JADX INFO: renamed from: B */
    public void mo38508B(Context context, AttributeSet attrs) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(attrs, "attrs");
        super.mo38508B(context, attrs);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, R.styleable.f45992v);
        Intrinsics.m151743i(typedArrayObtainAttributes, "context.resources.obtain…leable.NavGraphNavigator)");
        m38776U(typedArrayObtainAttributes.getResourceId(R.styleable.f45993w, 0));
        this.startDestIdName = NavDestination.INSTANCE.m38764b(context, this.startDestId);
        Unit unit = Unit.f175455a;
        typedArrayObtainAttributes.recycle();
    }

    /* JADX INFO: renamed from: H */
    public final void m38778H(NavDestination node) {
        Intrinsics.m151744j(node, "node");
        int id = node.getId();
        String route = node.getRoute();
        if (id == 0 && route == null) {
            throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
        }
        if (getRoute() != null && Intrinsics.m151739e(route, getRoute())) {
            throw new IllegalArgumentException(("Destination " + node + " cannot have the same route as graph " + this).toString());
        }
        if (id == getId()) {
            throw new IllegalArgumentException(("Destination " + node + " cannot have the same id as graph " + this).toString());
        }
        NavDestination navDestination = (NavDestination) this.nodes.m2638e(id);
        if (navDestination == node) {
            return;
        }
        if (node.getParent() != null) {
            throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
        }
        if (navDestination != null) {
            navDestination.m38746E(null);
        }
        node.m38746E(this);
        this.nodes.m2645o(node.getId(), node);
    }

    /* JADX INFO: renamed from: I */
    public final NavDestination m38779I(int resId) {
        return m38782N(resId, this, false);
    }

    /* JADX INFO: renamed from: L */
    public final NavDestination m38780L(String route) {
        if (route == null || StringsKt.m158041n0(route)) {
            return null;
        }
        return m38781M(route, true);
    }

    /* JADX INFO: renamed from: M */
    public final NavDestination m38781M(String route, boolean searchParents) {
        Object next;
        NavDestination navDestination;
        Intrinsics.m151744j(route, "route");
        Iterator f182958a = SequencesKt.m157779c(SparseArrayKt.m2656b(this.nodes)).getF180295a();
        do {
            if (!f182958a.hasNext()) {
                next = null;
                break;
            }
            next = f182958a.next();
            navDestination = (NavDestination) next;
            if (StringsKt.m157955B(navDestination.getRoute(), route, false, 2, null)) {
                break;
            }
        } while (navDestination.m38743A(route) == null);
        NavDestination navDestination2 = (NavDestination) next;
        if (navDestination2 != null) {
            return navDestination2;
        }
        if (!searchParents || getParent() == null) {
            return null;
        }
        NavGraph parent = getParent();
        Intrinsics.m151741g(parent);
        return parent.m38780L(route);
    }

    /* JADX INFO: renamed from: N */
    public final NavDestination m38782N(int resId, NavDestination lastVisited, boolean searchChildren) {
        NavDestination navDestination = (NavDestination) this.nodes.m2638e(resId);
        if (navDestination != null) {
            return navDestination;
        }
        if (searchChildren) {
            Iterator f182958a = SequencesKt.m157779c(SparseArrayKt.m2656b(this.nodes)).getF180295a();
            while (true) {
                if (!f182958a.hasNext()) {
                    navDestination = null;
                    break;
                }
                NavDestination navDestination2 = (NavDestination) f182958a.next();
                NavDestination navDestinationM38782N = (!(navDestination2 instanceof NavGraph) || Intrinsics.m151739e(navDestination2, lastVisited)) ? null : ((NavGraph) navDestination2).m38782N(resId, this, true);
                if (navDestinationM38782N != null) {
                    navDestination = navDestinationM38782N;
                    break;
                }
            }
        }
        if (navDestination != null) {
            return navDestination;
        }
        if (getParent() == null || Intrinsics.m151739e(getParent(), lastVisited)) {
            return null;
        }
        NavGraph parent = getParent();
        Intrinsics.m151741g(parent);
        return parent.m38782N(resId, this, searchChildren);
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final SparseArrayCompat getNodes() {
        return this.nodes;
    }

    /* JADX INFO: renamed from: P */
    public final String m38784P() {
        if (this.startDestIdName == null) {
            String strValueOf = this.startDestinationRoute;
            if (strValueOf == null) {
                strValueOf = String.valueOf(this.startDestId);
            }
            this.startDestIdName = strValueOf;
        }
        String str = this.startDestIdName;
        Intrinsics.m151741g(str);
        return str;
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public final int getStartDestId() {
        return this.startDestId;
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public final String getStartDestinationRoute() {
        return this.startDestinationRoute;
    }

    /* JADX INFO: renamed from: T */
    public final NavDestination.DeepLinkMatch m38787T(NavDeepLinkRequest navDeepLinkRequest, boolean searchChildren, boolean searchParent, NavDestination lastVisited) {
        NavDestination.DeepLinkMatch deepLinkMatch;
        Intrinsics.m151744j(navDeepLinkRequest, "navDeepLinkRequest");
        Intrinsics.m151744j(lastVisited, "lastVisited");
        NavDestination.DeepLinkMatch deepLinkMatchMo38762z = super.mo38762z(navDeepLinkRequest);
        NavDestination.DeepLinkMatch deepLinkMatchM38787T = null;
        if (searchChildren) {
            ArrayList arrayList = new ArrayList();
            for (NavDestination navDestination : this) {
                NavDestination.DeepLinkMatch deepLinkMatchMo38762z2 = !Intrinsics.m151739e(navDestination, lastVisited) ? navDestination.mo38762z(navDeepLinkRequest) : null;
                if (deepLinkMatchMo38762z2 != null) {
                    arrayList.add(deepLinkMatchMo38762z2);
                }
            }
            deepLinkMatch = (NavDestination.DeepLinkMatch) CollectionsKt.m151097K0(arrayList);
        } else {
            deepLinkMatch = null;
        }
        NavGraph parent = getParent();
        if (parent != null && searchParent && !Intrinsics.m151739e(parent, lastVisited)) {
            deepLinkMatchM38787T = parent.m38787T(navDeepLinkRequest, searchChildren, true, this);
        }
        return (NavDestination.DeepLinkMatch) CollectionsKt.m151097K0(CollectionsKt.m151047s(deepLinkMatchMo38762z, deepLinkMatch, deepLinkMatchM38787T));
    }

    @Override // androidx.p507navigation.NavDestination
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other != null && (other instanceof NavGraph) && super.equals(other)) {
            NavGraph navGraph = (NavGraph) other;
            if (this.nodes.m2648r() == navGraph.nodes.m2648r() && getStartDestId() == navGraph.getStartDestId()) {
                for (NavDestination navDestination : SequencesKt.m157779c(SparseArrayKt.m2656b(this.nodes))) {
                    if (!Intrinsics.m151739e(navDestination, navGraph.nodes.m2638e(navDestination.getId()))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // androidx.p507navigation.NavDestination
    public int hashCode() {
        int startDestId = getStartDestId();
        SparseArrayCompat sparseArrayCompat = this.nodes;
        int iM2648r = sparseArrayCompat.m2648r();
        for (int i3 = 0; i3 < iM2648r; i3++) {
            startDestId = (((startDestId * 31) + sparseArrayCompat.m2644n(i3)) * 31) + ((NavDestination) sparseArrayCompat.m2649s(i3)).hashCode();
        }
        return startDestId;
    }

    @Override // java.lang.Iterable
    public final Iterator<NavDestination> iterator() {
        return new C31561();
    }

    @Override // androidx.p507navigation.NavDestination
    /* JADX INFO: renamed from: m */
    public String mo38755m() {
        return getId() != 0 ? super.mo38755m() : "the root navigation";
    }

    @Override // androidx.p507navigation.NavDestination
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        NavDestination navDestinationM38780L = m38780L(this.startDestinationRoute);
        if (navDestinationM38780L == null) {
            navDestinationM38780L = m38779I(getStartDestId());
        }
        sb.append(" startDestination=");
        if (navDestinationM38780L == null) {
            String str = this.startDestinationRoute;
            if (str != null) {
                sb.append(str);
            } else {
                String str2 = this.startDestIdName;
                if (str2 != null) {
                    sb.append(str2);
                } else {
                    sb.append("0x" + Integer.toHexString(this.startDestId));
                }
            }
        } else {
            sb.append("{");
            sb.append(navDestinationM38780L.toString());
            sb.append("}");
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "sb.toString()");
        return string;
    }

    @Override // androidx.p507navigation.NavDestination
    /* JADX INFO: renamed from: z */
    public NavDestination.DeepLinkMatch mo38762z(NavDeepLinkRequest navDeepLinkRequest) {
        Intrinsics.m151744j(navDeepLinkRequest, "navDeepLinkRequest");
        return m38787T(navDeepLinkRequest, true, false, this);
    }
}
