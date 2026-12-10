package androidx.p507navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentOnAttachListener;
import androidx.fragment.app.FragmentTransaction;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleEventObserver;
import androidx.p504lifecycle.LifecycleObserver;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.p504lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import androidx.p507navigation.NavBackStackEntry;
import androidx.p507navigation.NavDestination;
import androidx.p507navigation.NavOptions;
import androidx.p507navigation.Navigator;
import androidx.p507navigation.NavigatorState;
import com.applovin.sdk.AppLovinEventTypes;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes11.dex */
@Navigator.Name("fragment")
@Metadata(m150670d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004QRSTB\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010#\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\f2\b\b\u0002\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00132\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J'\u0010)\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\fH\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0002H\u0016¢\u0006\u0004\b/\u00100J1\u00103\u001a\u00020\u00132\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000f012\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00132\u0006\u00105\u001a\u00020\u000fH\u0016¢\u0006\u0004\b6\u00107J\u0011\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u00132\u0006\u0010,\u001a\u000208H\u0016¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010AR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001f0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010CR,\u0010J\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\f0F0E8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b6\u0010G\u001a\u0004\bH\u0010IR\u0014\u0010M\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010LR \u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020K0N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010O¨\u0006U"}, m150671d2 = {"Landroidx/navigation/fragment/FragmentNavigator;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/fragment/FragmentNavigator$Destination;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "", "containerId", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;I)V", AppLovinEventTypes.USER_COMPLETED_LEVEL, "", "y", "(I)Z", "Landroidx/navigation/NavBackStackEntry;", "entry", "Landroidx/fragment/app/Fragment;", "fragment", "", "t", "(Landroidx/navigation/NavBackStackEntry;Landroidx/fragment/app/Fragment;)V", "Landroidx/navigation/NavOptions;", "navOptions", "Landroidx/navigation/Navigator$Extras;", "navigatorExtras", "z", "(Landroidx/navigation/NavBackStackEntry;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V", "Landroidx/fragment/app/FragmentTransaction;", "v", "(Landroidx/navigation/NavBackStackEntry;Landroidx/navigation/NavOptions;)Landroidx/fragment/app/FragmentTransaction;", "", "id", "isPop", "deduplicate", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/String;ZZ)V", "Landroidx/navigation/NavigatorState;", "state", "f", "(Landroidx/navigation/NavigatorState;)V", "s", "(Landroidx/fragment/app/Fragment;Landroidx/navigation/NavBackStackEntry;Landroidx/navigation/NavigatorState;)V", "popUpTo", "savedState", "j", "(Landroidx/navigation/NavBackStackEntry;Z)V", "u", "()Landroidx/navigation/fragment/FragmentNavigator$Destination;", "", "entries", "e", "(Ljava/util/List;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V", "backStackEntry", "g", "(Landroidx/navigation/NavBackStackEntry;)V", "Landroid/os/Bundle;", "i", "()Landroid/os/Bundle;", "h", "(Landroid/os/Bundle;)V", "c", "Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/fragment/app/FragmentManager;", "I", "", "Ljava/util/Set;", "savedIds", "", "Lkotlin/Pair;", "Ljava/util/List;", "x", "()Ljava/util/List;", "pendingOps", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroidx/lifecycle/LifecycleEventObserver;", "fragmentObserver", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "fragmentViewObserver", "ClearEntryStateViewModel", "Companion", "Destination", "Extras", "navigation-fragment_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public class FragmentNavigator extends Navigator<Destination> {

    /* JADX INFO: renamed from: j */
    private static final Companion f46013j = new Companion(null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final FragmentManager fragmentManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int containerId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Set savedIds;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final List pendingOps;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final LifecycleEventObserver fragmentObserver;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Function1 fragmentViewObserver;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003R.\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Landroidx/navigation/fragment/FragmentNavigator$ClearEntryStateViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", "f", "Ljava/lang/ref/WeakReference;", "Lkotlin/Function0;", "c", "Ljava/lang/ref/WeakReference;", "g", "()Ljava/lang/ref/WeakReference;", "h", "(Ljava/lang/ref/WeakReference;)V", "completeTransition", "navigation-fragment_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class ClearEntryStateViewModel extends ViewModel {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public WeakReference completeTransition;

        @Override // androidx.p504lifecycle.ViewModel
        /* JADX INFO: renamed from: f */
        protected void mo31059f() {
            super.mo31059f();
            Function0 function0 = (Function0) m39039g().get();
            if (function0 != null) {
                function0.invoke();
            }
        }

        /* JADX INFO: renamed from: g */
        public final WeakReference m39039g() {
            WeakReference weakReference = this.completeTransition;
            if (weakReference != null) {
                return weakReference;
            }
            Intrinsics.m151734B("completeTransition");
            return null;
        }

        /* JADX INFO: renamed from: h */
        public final void m39040h(WeakReference weakReference) {
            Intrinsics.m151744j(weakReference, "<set-?>");
            this.completeTransition = weakReference;
        }
    }

    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m150671d2 = {"Landroidx/navigation/fragment/FragmentNavigator$Companion;", "", "()V", "KEY_SAVED_IDS", "", "TAG", "navigation-fragment_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0012¨\u0006\u001f"}, m150671d2 = {"Landroidx/navigation/fragment/FragmentNavigator$Destination;", "Landroidx/navigation/NavDestination;", "Landroidx/navigation/Navigator;", "fragmentNavigator", "<init>", "(Landroidx/navigation/Navigator;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "B", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "className", "I", "(Ljava/lang/String;)Landroidx/navigation/fragment/FragmentNavigator$Destination;", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "o", "Ljava/lang/String;", "_className", "H", "navigation-fragment_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @NavDestination.ClassType
    @SourceDebugExtension
    public static class Destination extends NavDestination {

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        private String _className;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Destination(Navigator fragmentNavigator) {
            super(fragmentNavigator);
            Intrinsics.m151744j(fragmentNavigator, "fragmentNavigator");
        }

        @Override // androidx.p507navigation.NavDestination
        /* JADX INFO: renamed from: B */
        public void mo38508B(Context context, AttributeSet attrs) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(attrs, "attrs");
            super.mo38508B(context, attrs);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, R.styleable.f46050c);
            Intrinsics.m151743i(typedArrayObtainAttributes, "context.resources.obtain…leable.FragmentNavigator)");
            String string = typedArrayObtainAttributes.getString(R.styleable.f46051d);
            if (string != null) {
                m39042I(string);
            }
            Unit unit = Unit.f175455a;
            typedArrayObtainAttributes.recycle();
        }

        /* JADX INFO: renamed from: H */
        public final String m39041H() {
            String str = this._className;
            if (str == null) {
                throw new IllegalStateException("Fragment class was not set");
            }
            Intrinsics.m151742h(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        }

        /* JADX INFO: renamed from: I */
        public final Destination m39042I(String className) {
            Intrinsics.m151744j(className, "className");
            this._className = className;
            return this;
        }

        @Override // androidx.p507navigation.NavDestination
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return other != null && (other instanceof Destination) && super.equals(other) && Intrinsics.m151739e(this._className, ((Destination) other)._className);
        }

        @Override // androidx.p507navigation.NavDestination
        public int hashCode() {
            int iHashCode = super.hashCode() * 31;
            String str = this._className;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // androidx.p507navigation.NavDestination
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            sb.append(" class=");
            String str = this._className;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            String string = sb.toString();
            Intrinsics.m151743i(string, "sb.toString()");
            return string;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\fR0\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\t8F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\n¨\u0006\r"}, m150671d2 = {"Landroidx/navigation/fragment/FragmentNavigator$Extras;", "Landroidx/navigation/Navigator$Extras;", "Ljava/util/LinkedHashMap;", "Landroid/view/View;", "", "Lkotlin/collections/LinkedHashMap;", "a", "Ljava/util/LinkedHashMap;", "_sharedElements", "", "()Ljava/util/Map;", "sharedElements", "Builder", "navigation-fragment_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Extras implements Navigator.Extras {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final LinkedHashMap _sharedElements;

        @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Landroidx/navigation/fragment/FragmentNavigator$Extras$Builder;", "", "navigation-fragment_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class Builder {
        }

        /* JADX INFO: renamed from: a */
        public final Map m39043a() {
            return MapsKt.m151201B(this._sharedElements);
        }
    }

    public FragmentNavigator(Context context, FragmentManager fragmentManager, int i3) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(fragmentManager, "fragmentManager");
        this.context = context;
        this.fragmentManager = fragmentManager;
        this.containerId = i3;
        this.savedIds = new LinkedHashSet();
        this.pendingOps = new ArrayList();
        this.fragmentObserver = new LifecycleEventObserver() { // from class: androidx.navigation.fragment.c
            @Override // androidx.p504lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                FragmentNavigator.m39033w(this.f46057b, lifecycleOwner, event);
            }
        };
        this.fragmentViewObserver = new FragmentNavigator$fragmentViewObserver$1(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final void m39023A(NavigatorState state, FragmentNavigator this$0, FragmentManager fragmentManager, Fragment fragment) {
        Object objPrevious;
        Intrinsics.m151744j(state, "$state");
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(fragmentManager, "<anonymous parameter 0>");
        Intrinsics.m151744j(fragment, "fragment");
        List list = (List) state.getBackStack().getValue();
        ListIterator listIterator = list.listIterator(list.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!Intrinsics.m151739e(((NavBackStackEntry) objPrevious).getId(), fragment.getTag()));
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) objPrevious;
        if (this$0.m39034y(2)) {
            Log.v("FragmentNavigator", "Attaching fragment " + fragment + " associated with entry " + navBackStackEntry + " to FragmentManager " + this$0.fragmentManager);
        }
        if (navBackStackEntry != null) {
            this$0.m39031t(navBackStackEntry, fragment);
            this$0.m39036s(fragment, navBackStackEntry, state);
        }
    }

    /* JADX INFO: renamed from: q */
    private final void m39029q(final String id, boolean isPop, boolean deduplicate) {
        if (deduplicate) {
            CollectionsKt.m151068M(this.pendingOps, new Function1<Pair<? extends String, ? extends Boolean>, Boolean>() { // from class: androidx.navigation.fragment.FragmentNavigator$addPendingOps$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Pair it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(Intrinsics.m151739e(it.m150681e(), id));
                }
            });
        }
        this.pendingOps.add(TuplesKt.m150704a(id, Boolean.valueOf(isPop)));
    }

    /* JADX INFO: renamed from: r */
    static /* synthetic */ void m39030r(FragmentNavigator fragmentNavigator, String str, boolean z2, boolean z3, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPendingOps");
        }
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        if ((i3 & 4) != 0) {
            z3 = true;
        }
        fragmentNavigator.m39029q(str, z2, z3);
    }

    /* JADX INFO: renamed from: t */
    private final void m39031t(final NavBackStackEntry entry, final Fragment fragment) {
        fragment.getViewLifecycleOwnerLiveData().m31380i(fragment, new FragmentNavigator$sam$androidx_lifecycle_Observer$0(new Function1<LifecycleOwner, Unit>() { // from class: androidx.navigation.fragment.FragmentNavigator$attachObservers$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m39046b(LifecycleOwner lifecycleOwner) {
                List pendingOps = this.f46030g.getPendingOps();
                Fragment fragment2 = fragment;
                boolean z2 = false;
                if (!(pendingOps instanceof Collection) || !pendingOps.isEmpty()) {
                    Iterator it = pendingOps.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.m151739e(((Pair) it.next()).m150681e(), fragment2.getTag())) {
                            z2 = true;
                            break;
                        }
                    }
                }
                if (lifecycleOwner == null || z2) {
                    return;
                }
                Lifecycle lifecycle = fragment.getViewLifecycleOwner().getLifecycle();
                if (lifecycle.getState().m31339b(Lifecycle.State.CREATED)) {
                    lifecycle.mo31327a((LifecycleObserver) this.f46030g.fragmentViewObserver.invoke(entry));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m39046b((LifecycleOwner) obj);
                return Unit.f175455a;
            }
        }));
        fragment.getLifecycle().mo31327a(this.fragmentObserver);
    }

    /* JADX INFO: renamed from: v */
    private final FragmentTransaction m39032v(NavBackStackEntry entry, NavOptions navOptions) {
        NavDestination destination = entry.getDestination();
        Intrinsics.m151742h(destination, "null cannot be cast to non-null type androidx.navigation.fragment.FragmentNavigator.Destination");
        Bundle bundleM38556c = entry.m38556c();
        String strM39041H = ((Destination) destination).m39041H();
        if (strM39041H.charAt(0) == '.') {
            strM39041H = this.context.getPackageName() + strM39041H;
        }
        Fragment fragmentInstantiate = this.fragmentManager.m31040z0().instantiate(this.context.getClassLoader(), strM39041H);
        Intrinsics.m151743i(fragmentInstantiate, "fragmentManager.fragment…t.classLoader, className)");
        fragmentInstantiate.setArguments(bundleM38556c);
        FragmentTransaction fragmentTransactionM31024q = this.fragmentManager.m31024q();
        Intrinsics.m151743i(fragmentTransactionM31024q, "fragmentManager.beginTransaction()");
        int enterAnim = navOptions != null ? navOptions.getEnterAnim() : -1;
        int exitAnim = navOptions != null ? navOptions.getExitAnim() : -1;
        int popEnterAnim = navOptions != null ? navOptions.getPopEnterAnim() : -1;
        int popExitAnim = navOptions != null ? navOptions.getPopExitAnim() : -1;
        if (enterAnim != -1 || exitAnim != -1 || popEnterAnim != -1 || popExitAnim != -1) {
            if (enterAnim == -1) {
                enterAnim = 0;
            }
            if (exitAnim == -1) {
                exitAnim = 0;
            }
            if (popEnterAnim == -1) {
                popEnterAnim = 0;
            }
            fragmentTransactionM31024q.m31143u(enterAnim, exitAnim, popEnterAnim, popExitAnim != -1 ? popExitAnim : 0);
        }
        fragmentTransactionM31024q.m31142t(this.containerId, fragmentInstantiate, entry.getId());
        fragmentTransactionM31024q.mo30767w(fragmentInstantiate);
        fragmentTransactionM31024q.m31144x(true);
        return fragmentTransactionM31024q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final void m39033w(FragmentNavigator this$0, LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(event, "event");
        if (event == Lifecycle.Event.ON_DESTROY) {
            Fragment fragment = (Fragment) source;
            Object obj = null;
            for (Object obj2 : (Iterable) this$0.m38978b().getTransitionsInProgress().getValue()) {
                if (Intrinsics.m151739e(((NavBackStackEntry) obj2).getId(), fragment.getTag())) {
                    obj = obj2;
                }
            }
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) obj;
            if (navBackStackEntry != null) {
                if (this$0.m39034y(2)) {
                    Log.v("FragmentNavigator", "Marking transition complete for entry " + navBackStackEntry + " due to fragment " + source + " lifecycle reaching DESTROYED");
                }
                this$0.m38978b().mo38652e(navBackStackEntry);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public final boolean m39034y(int level) {
        return Log.isLoggable("FragmentManager", level) || Log.isLoggable("FragmentNavigator", level);
    }

    /* JADX INFO: renamed from: z */
    private final void m39035z(NavBackStackEntry entry, NavOptions navOptions, Navigator.Extras navigatorExtras) {
        boolean zIsEmpty = ((List) m38978b().getBackStack().getValue()).isEmpty();
        if (navOptions != null && !zIsEmpty && navOptions.getRestoreState() && this.savedIds.remove(entry.getId())) {
            this.fragmentManager.m31035w1(entry.getId());
            m38978b().m38998l(entry);
            return;
        }
        FragmentTransaction fragmentTransactionM39032v = m39032v(entry, navOptions);
        if (!zIsEmpty) {
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) CollectionsKt.m151095I0((List) m38978b().getBackStack().getValue());
            if (navBackStackEntry != null) {
                m39030r(this, navBackStackEntry.getId(), false, false, 6, null);
            }
            m39030r(this, entry.getId(), false, false, 6, null);
            fragmentTransactionM39032v.m31138h(entry.getId());
        }
        if (navigatorExtras instanceof Extras) {
            for (Map.Entry entry2 : ((Extras) navigatorExtras).m39043a().entrySet()) {
                fragmentTransactionM39032v.m31137g((View) entry2.getKey(), (String) entry2.getValue());
            }
        }
        fragmentTransactionM39032v.mo30758j();
        if (m39034y(2)) {
            Log.v("FragmentNavigator", "Calling pushWithTransition via navigate() on entry " + entry);
        }
        m38978b().m38998l(entry);
    }

    @Override // androidx.p507navigation.Navigator
    /* JADX INFO: renamed from: e */
    public void mo38796e(List entries, NavOptions navOptions, Navigator.Extras navigatorExtras) {
        Intrinsics.m151744j(entries, "entries");
        if (this.fragmentManager.m30991W0()) {
            Log.i("FragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        Iterator it = entries.iterator();
        while (it.hasNext()) {
            m39035z((NavBackStackEntry) it.next(), navOptions, navigatorExtras);
        }
    }

    @Override // androidx.p507navigation.Navigator
    /* JADX INFO: renamed from: f */
    public void mo38980f(final NavigatorState state) {
        Intrinsics.m151744j(state, "state");
        super.mo38980f(state);
        if (m39034y(2)) {
            Log.v("FragmentNavigator", "onAttach");
        }
        this.fragmentManager.m31010k(new FragmentOnAttachListener() { // from class: androidx.navigation.fragment.b
            @Override // androidx.fragment.app.FragmentOnAttachListener
            /* JADX INFO: renamed from: a */
            public final void mo30838a(FragmentManager fragmentManager, Fragment fragment) {
                FragmentNavigator.m39023A(state, this, fragmentManager, fragment);
            }
        });
        this.fragmentManager.m31012l(new FragmentManager.OnBackStackChangedListener() { // from class: androidx.navigation.fragment.FragmentNavigator$onAttach$2
            @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
            /* JADX INFO: renamed from: a */
            public void mo31052a(Fragment fragment, boolean pop) {
                Object objPrevious;
                Intrinsics.m151744j(fragment, "fragment");
                if (pop) {
                    List list = (List) state.getBackStack().getValue();
                    ListIterator listIterator = list.listIterator(list.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            objPrevious = null;
                            break;
                        }
                        objPrevious = listIterator.previous();
                    } while (!Intrinsics.m151739e(((NavBackStackEntry) objPrevious).getId(), fragment.getTag()));
                    NavBackStackEntry navBackStackEntry = (NavBackStackEntry) objPrevious;
                    if (this.m39034y(2)) {
                        Log.v("FragmentNavigator", "OnBackStackChangedStarted for fragment " + fragment + " associated with entry " + navBackStackEntry);
                    }
                    if (navBackStackEntry != null) {
                        state.mo38655j(navBackStackEntry);
                    }
                }
            }

            @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
            /* JADX INFO: renamed from: b */
            public void mo31053b() {
            }

            @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
            /* JADX INFO: renamed from: c */
            public void mo31054c(Fragment fragment, boolean pop) {
                Object obj;
                Object objPrevious;
                Intrinsics.m151744j(fragment, "fragment");
                List listT0 = CollectionsKt.m151106T0((Collection) state.getBackStack().getValue(), (Iterable) state.getTransitionsInProgress().getValue());
                ListIterator listIterator = listT0.listIterator(listT0.size());
                do {
                    obj = null;
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                } while (!Intrinsics.m151739e(((NavBackStackEntry) objPrevious).getId(), fragment.getTag()));
                NavBackStackEntry navBackStackEntry = (NavBackStackEntry) objPrevious;
                boolean z2 = pop && this.getPendingOps().isEmpty() && fragment.isRemoving();
                for (Object obj2 : this.getPendingOps()) {
                    if (Intrinsics.m151739e(((Pair) obj2).m150681e(), fragment.getTag())) {
                        obj = obj2;
                        break;
                    }
                }
                Pair pair = (Pair) obj;
                if (pair != null) {
                    this.getPendingOps().remove(pair);
                }
                if (!z2 && this.m39034y(2)) {
                    Log.v("FragmentNavigator", "OnBackStackChangedCommitted for fragment " + fragment + " associated with entry " + navBackStackEntry);
                }
                boolean z3 = pair != null && ((Boolean) pair.m150682f()).booleanValue();
                if (!pop && !z3 && navBackStackEntry == null) {
                    throw new IllegalArgumentException(("The fragment " + fragment + " is unknown to the FragmentNavigator. Please use the navigate() function to add fragments to the FragmentNavigator managed FragmentManager.").toString());
                }
                if (navBackStackEntry != null) {
                    this.m39036s(fragment, navBackStackEntry, state);
                    if (z2) {
                        if (this.m39034y(2)) {
                            Log.v("FragmentNavigator", "OnBackStackChangedCommitted for fragment " + fragment + " popping associated entry " + navBackStackEntry + " via system back");
                        }
                        state.mo38654i(navBackStackEntry, false);
                    }
                }
            }
        });
    }

    @Override // androidx.p507navigation.Navigator
    /* JADX INFO: renamed from: g */
    public void mo38981g(NavBackStackEntry backStackEntry) {
        Intrinsics.m151744j(backStackEntry, "backStackEntry");
        if (this.fragmentManager.m30991W0()) {
            Log.i("FragmentNavigator", "Ignoring onLaunchSingleTop() call: FragmentManager has already saved its state");
            return;
        }
        FragmentTransaction fragmentTransactionM39032v = m39032v(backStackEntry, null);
        List list = (List) m38978b().getBackStack().getValue();
        if (list.size() > 1) {
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) CollectionsKt.m151154x0(list, CollectionsKt.m151044p(list) - 1);
            if (navBackStackEntry != null) {
                m39030r(this, navBackStackEntry.getId(), false, false, 6, null);
            }
            m39030r(this, backStackEntry.getId(), true, false, 4, null);
            this.fragmentManager.m31014l1(backStackEntry.getId(), 1);
            m39030r(this, backStackEntry.getId(), false, false, 2, null);
            fragmentTransactionM39032v.m31138h(backStackEntry.getId());
        }
        fragmentTransactionM39032v.mo30758j();
        m38978b().m38996f(backStackEntry);
    }

    @Override // androidx.p507navigation.Navigator
    /* JADX INFO: renamed from: h */
    public void mo38982h(Bundle savedState) {
        Intrinsics.m151744j(savedState, "savedState");
        ArrayList<String> stringArrayList = savedState.getStringArrayList("androidx-nav-fragment:navigator:savedIds");
        if (stringArrayList != null) {
            this.savedIds.clear();
            CollectionsKt.m151060E(this.savedIds, stringArrayList);
        }
    }

    @Override // androidx.p507navigation.Navigator
    /* JADX INFO: renamed from: i */
    public Bundle mo38983i() {
        if (this.savedIds.isEmpty()) {
            return null;
        }
        return BundleKt.m27422b(TuplesKt.m150704a("androidx-nav-fragment:navigator:savedIds", new ArrayList(this.savedIds)));
    }

    @Override // androidx.p507navigation.Navigator
    /* JADX INFO: renamed from: j */
    public void mo38984j(NavBackStackEntry popUpTo, boolean savedState) {
        Intrinsics.m151744j(popUpTo, "popUpTo");
        if (this.fragmentManager.m30991W0()) {
            Log.i("FragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        List list = (List) m38978b().getBackStack().getValue();
        int iIndexOf = list.indexOf(popUpTo);
        List listSubList = list.subList(iIndexOf, list.size());
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) CollectionsKt.m151148u0(list);
        NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) CollectionsKt.m151154x0(list, iIndexOf - 1);
        if (navBackStackEntry2 != null) {
            m39030r(this, navBackStackEntry2.getId(), false, false, 6, null);
        }
        List list2 = listSubList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            NavBackStackEntry navBackStackEntry3 = (NavBackStackEntry) obj;
            if (SequencesKt.m157812o(SequencesKt.m157796D(CollectionsKt.m151120g0(this.pendingOps), new Function1<Pair<? extends String, ? extends Boolean>, String>() { // from class: androidx.navigation.fragment.FragmentNavigator$popBackStack$1$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(Pair it) {
                    Intrinsics.m151744j(it, "it");
                    return (String) it.m150681e();
                }
            }), navBackStackEntry3.getId()) || !Intrinsics.m151739e(navBackStackEntry3.getId(), navBackStackEntry.getId())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m39030r(this, ((NavBackStackEntry) it.next()).getId(), true, false, 4, null);
        }
        if (savedState) {
            for (NavBackStackEntry navBackStackEntry4 : CollectionsKt.m151109W0(list2)) {
                if (Intrinsics.m151739e(navBackStackEntry4, navBackStackEntry)) {
                    Log.i("FragmentNavigator", "FragmentManager cannot save the state of the initial destination " + navBackStackEntry4);
                } else {
                    this.fragmentManager.m30944B1(navBackStackEntry4.getId());
                    this.savedIds.add(navBackStackEntry4.getId());
                }
            }
        } else {
            this.fragmentManager.m31014l1(popUpTo.getId(), 1);
        }
        if (m39034y(2)) {
            Log.v("FragmentNavigator", "Calling popWithTransition via popBackStack() on entry " + popUpTo + " with savedState " + savedState);
        }
        m38978b().mo38654i(popUpTo, savedState);
    }

    /* JADX INFO: renamed from: s */
    public final void m39036s(final Fragment fragment, final NavBackStackEntry entry, final NavigatorState state) {
        Intrinsics.m151744j(fragment, "fragment");
        Intrinsics.m151744j(entry, "entry");
        Intrinsics.m151744j(state, "state");
        ViewModelStore viewModelStore = fragment.getViewModelStore();
        Intrinsics.m151743i(viewModelStore, "fragment.viewModelStore");
        InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
        initializerViewModelFactoryBuilder.m31555a(Reflection.m151767b(ClearEntryStateViewModel.class), new Function1<CreationExtras, ClearEntryStateViewModel>() { // from class: androidx.navigation.fragment.FragmentNavigator$attachClearViewModel$viewModel$1$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FragmentNavigator.ClearEntryStateViewModel invoke(CreationExtras initializer) {
                Intrinsics.m151744j(initializer, "$this$initializer");
                return new FragmentNavigator.ClearEntryStateViewModel();
            }
        });
        ((ClearEntryStateViewModel) new ViewModelProvider(viewModelStore, initializerViewModelFactoryBuilder.m31556b(), CreationExtras.Empty.f38531b).get(ClearEntryStateViewModel.class)).m39040h(new WeakReference(new Function0<Unit>() { // from class: androidx.navigation.fragment.FragmentNavigator$attachClearViewModel$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168299invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168299invoke() {
                NavigatorState navigatorState = state;
                FragmentNavigator fragmentNavigator = this;
                Fragment fragment2 = fragment;
                for (NavBackStackEntry navBackStackEntry : (Iterable) navigatorState.getTransitionsInProgress().getValue()) {
                    if (fragmentNavigator.m39034y(2)) {
                        Log.v("FragmentNavigator", "Marking transition complete for entry " + navBackStackEntry + " due to fragment " + fragment2 + " viewmodel being cleared");
                    }
                    navigatorState.mo38652e(navBackStackEntry);
                }
            }
        }));
    }

    @Override // androidx.p507navigation.Navigator
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Destination mo38502a() {
        return new Destination(this);
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final List getPendingOps() {
        return this.pendingOps;
    }
}
