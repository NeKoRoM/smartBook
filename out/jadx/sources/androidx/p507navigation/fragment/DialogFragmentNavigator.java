package androidx.p507navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentOnAttachListener;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleEventObserver;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p507navigation.FloatingWindow;
import androidx.p507navigation.NavBackStackEntry;
import androidx.p507navigation.NavDestination;
import androidx.p507navigation.NavOptions;
import androidx.p507navigation.Navigator;
import androidx.p507navigation.NavigatorState;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes.dex */
@Navigator.Name("dialog")
@Metadata(m150670d1 = {"\u0000s\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0006*\u00012\b\u0007\u0018\u0000 82\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00029:B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010\"\u001a\u00020\u000f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000bH\u0016¢\u0006\u0004\b%\u0010\u0014J\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00100R\u0014\u00104\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u00103R \u00107\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u0015058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00106¨\u0006;"}, m150671d2 = {"Landroidx/navigation/fragment/DialogFragmentNavigator;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/fragment/DialogFragmentNavigator$Destination;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;)V", "", "popUpToIndex", "Landroidx/navigation/NavBackStackEntry;", "popUpTo", "", "savedState", "", "s", "(ILandroidx/navigation/NavBackStackEntry;Z)V", "entry", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/navigation/NavBackStackEntry;)V", "Landroidx/fragment/app/DialogFragment;", TtmlNode.TAG_P, "(Landroidx/navigation/NavBackStackEntry;)Landroidx/fragment/app/DialogFragment;", "j", "(Landroidx/navigation/NavBackStackEntry;Z)V", "o", "()Landroidx/navigation/fragment/DialogFragmentNavigator$Destination;", "", "entries", "Landroidx/navigation/NavOptions;", "navOptions", "Landroidx/navigation/Navigator$Extras;", "navigatorExtras", "e", "(Ljava/util/List;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V", "backStackEntry", "g", "Landroidx/navigation/NavigatorState;", "state", "f", "(Landroidx/navigation/NavigatorState;)V", "c", "Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/fragment/app/FragmentManager;", "", "", "Ljava/util/Set;", "restoredTagsAwaitingAttach", "androidx/navigation/fragment/DialogFragmentNavigator$observer$1", "Landroidx/navigation/fragment/DialogFragmentNavigator$observer$1;", "observer", "", "Ljava/util/Map;", "transitioningFragments", "h", "Companion", "Destination", "navigation-fragment_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class DialogFragmentNavigator extends Navigator<Destination> {

    /* JADX INFO: renamed from: h */
    private static final Companion f46003h = new Companion(null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final FragmentManager fragmentManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Set restoredTagsAwaitingAttach;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final DialogFragmentNavigator$observer$1 observer;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Map transitioningFragments;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m150671d2 = {"Landroidx/navigation/fragment/DialogFragmentNavigator$Companion;", "", "()V", "TAG", "", "navigation-fragment_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m150671d2 = {"Landroidx/navigation/fragment/DialogFragmentNavigator$Destination;", "Landroidx/navigation/NavDestination;", "Landroidx/navigation/FloatingWindow;", "Landroidx/navigation/Navigator;", "fragmentNavigator", "<init>", "(Landroidx/navigation/Navigator;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "B", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "className", "I", "(Ljava/lang/String;)Landroidx/navigation/fragment/DialogFragmentNavigator$Destination;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "o", "Ljava/lang/String;", "_className", "H", "()Ljava/lang/String;", "navigation-fragment_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @NavDestination.ClassType
    @SourceDebugExtension
    public static class Destination extends NavDestination implements FloatingWindow {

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
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, R.styleable.f46048a);
            Intrinsics.m151743i(typedArrayObtainAttributes, "context.resources.obtain….DialogFragmentNavigator)");
            String string = typedArrayObtainAttributes.getString(R.styleable.f46049b);
            if (string != null) {
                m39020I(string);
            }
            typedArrayObtainAttributes.recycle();
        }

        /* JADX INFO: renamed from: H */
        public final String m39019H() {
            String str = this._className;
            if (str == null) {
                throw new IllegalStateException("DialogFragment class was not set");
            }
            Intrinsics.m151742h(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        }

        /* JADX INFO: renamed from: I */
        public final Destination m39020I(String className) {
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
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.navigation.fragment.DialogFragmentNavigator$observer$1] */
    public DialogFragmentNavigator(Context context, FragmentManager fragmentManager) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(fragmentManager, "fragmentManager");
        this.context = context;
        this.fragmentManager = fragmentManager;
        this.restoredTagsAwaitingAttach = new LinkedHashSet();
        this.observer = new LifecycleEventObserver() { // from class: androidx.navigation.fragment.DialogFragmentNavigator$observer$1

            /* JADX INFO: loaded from: classes12.dex */
            @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            public /* synthetic */ class WhenMappings {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f46011a;

                static {
                    int[] iArr = new int[Lifecycle.Event.values().length];
                    try {
                        iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[Lifecycle.Event.ON_STOP.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f46011a = iArr;
                }
            }

            @Override // androidx.p504lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                int iNextIndex;
                Intrinsics.m151744j(source, "source");
                Intrinsics.m151744j(event, "event");
                int i3 = WhenMappings.f46011a[event.ordinal()];
                if (i3 == 1) {
                    DialogFragment dialogFragment = (DialogFragment) source;
                    Iterable iterable = (Iterable) this.f46010b.m38978b().getBackStack().getValue();
                    if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                        Iterator it = iterable.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.m151739e(((NavBackStackEntry) it.next()).getId(), dialogFragment.getTag())) {
                                return;
                            }
                        }
                    }
                    dialogFragment.dismiss();
                    return;
                }
                Object obj = null;
                if (i3 == 2) {
                    DialogFragment dialogFragment2 = (DialogFragment) source;
                    for (Object obj2 : (Iterable) this.f46010b.m38978b().getTransitionsInProgress().getValue()) {
                        if (Intrinsics.m151739e(((NavBackStackEntry) obj2).getId(), dialogFragment2.getTag())) {
                            obj = obj2;
                        }
                    }
                    NavBackStackEntry navBackStackEntry = (NavBackStackEntry) obj;
                    if (navBackStackEntry != null) {
                        this.f46010b.m38978b().mo38652e(navBackStackEntry);
                        return;
                    }
                    return;
                }
                if (i3 != 3) {
                    if (i3 != 4) {
                        return;
                    }
                    DialogFragment dialogFragment3 = (DialogFragment) source;
                    for (Object obj3 : (Iterable) this.f46010b.m38978b().getTransitionsInProgress().getValue()) {
                        if (Intrinsics.m151739e(((NavBackStackEntry) obj3).getId(), dialogFragment3.getTag())) {
                            obj = obj3;
                        }
                    }
                    NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) obj;
                    if (navBackStackEntry2 != null) {
                        this.f46010b.m38978b().mo38652e(navBackStackEntry2);
                    }
                    dialogFragment3.getLifecycle().mo31330d(this);
                    return;
                }
                DialogFragment dialogFragment4 = (DialogFragment) source;
                if (dialogFragment4.requireDialog().isShowing()) {
                    return;
                }
                List list = (List) this.f46010b.m38978b().getBackStack().getValue();
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        if (Intrinsics.m151739e(((NavBackStackEntry) listIterator.previous()).getId(), dialogFragment4.getTag())) {
                            iNextIndex = listIterator.nextIndex();
                            break;
                        }
                    } else {
                        iNextIndex = -1;
                        break;
                    }
                }
                NavBackStackEntry navBackStackEntry3 = (NavBackStackEntry) CollectionsKt.m151154x0(list, iNextIndex);
                if (!Intrinsics.m151739e(CollectionsKt.m151095I0(list), navBackStackEntry3)) {
                    Log.i("DialogFragmentNavigator", "Dialog " + dialogFragment4 + " was dismissed while it was not the top of the back stack, popping all dialogs above this dismissed dialog");
                }
                if (navBackStackEntry3 != null) {
                    this.f46010b.m39017s(iNextIndex, navBackStackEntry3, false);
                }
            }
        };
        this.transitioningFragments = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: p */
    private final DialogFragment m39014p(NavBackStackEntry entry) {
        NavDestination destination = entry.getDestination();
        Intrinsics.m151742h(destination, "null cannot be cast to non-null type androidx.navigation.fragment.DialogFragmentNavigator.Destination");
        Destination destination2 = (Destination) destination;
        String strM39019H = destination2.m39019H();
        if (strM39019H.charAt(0) == '.') {
            strM39019H = this.context.getPackageName() + strM39019H;
        }
        Fragment fragmentInstantiate = this.fragmentManager.m31040z0().instantiate(this.context.getClassLoader(), strM39019H);
        Intrinsics.m151743i(fragmentInstantiate, "fragmentManager.fragment…t.classLoader, className)");
        if (DialogFragment.class.isAssignableFrom(fragmentInstantiate.getClass())) {
            DialogFragment dialogFragment = (DialogFragment) fragmentInstantiate;
            dialogFragment.setArguments(entry.m38556c());
            dialogFragment.getLifecycle().mo31327a(this.observer);
            this.transitioningFragments.put(entry.getId(), dialogFragment);
            return dialogFragment;
        }
        throw new IllegalArgumentException(("Dialog destination " + destination2.m39019H() + " is not an instance of DialogFragment").toString());
    }

    /* JADX INFO: renamed from: q */
    private final void m39015q(NavBackStackEntry entry) {
        m39014p(entry).show(this.fragmentManager, entry.getId());
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) CollectionsKt.m151095I0((List) m38978b().getBackStack().getValue());
        boolean zJ0 = CollectionsKt.m151126j0((Iterable) m38978b().getTransitionsInProgress().getValue(), navBackStackEntry);
        m38978b().m38998l(entry);
        if (navBackStackEntry == null || zJ0) {
            return;
        }
        m38978b().mo38652e(navBackStackEntry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final void m39016r(DialogFragmentNavigator this$0, FragmentManager fragmentManager, Fragment childFragment) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(fragmentManager, "<anonymous parameter 0>");
        Intrinsics.m151744j(childFragment, "childFragment");
        Set set = this$0.restoredTagsAwaitingAttach;
        if (TypeIntrinsics.m151797a(set).remove(childFragment.getTag())) {
            childFragment.getLifecycle().mo31327a(this$0.observer);
        }
        Map map = this$0.transitioningFragments;
        TypeIntrinsics.m151800d(map).remove(childFragment.getTag());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public final void m39017s(int popUpToIndex, NavBackStackEntry popUpTo, boolean savedState) {
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) CollectionsKt.m151154x0((List) m38978b().getBackStack().getValue(), popUpToIndex - 1);
        boolean zJ0 = CollectionsKt.m151126j0((Iterable) m38978b().getTransitionsInProgress().getValue(), navBackStackEntry);
        m38978b().mo38654i(popUpTo, savedState);
        if (navBackStackEntry == null || zJ0) {
            return;
        }
        m38978b().mo38652e(navBackStackEntry);
    }

    @Override // androidx.p507navigation.Navigator
    /* JADX INFO: renamed from: e */
    public void mo38796e(List entries, NavOptions navOptions, Navigator.Extras navigatorExtras) {
        Intrinsics.m151744j(entries, "entries");
        if (this.fragmentManager.m30991W0()) {
            Log.i("DialogFragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        Iterator it = entries.iterator();
        while (it.hasNext()) {
            m39015q((NavBackStackEntry) it.next());
        }
    }

    @Override // androidx.p507navigation.Navigator
    /* JADX INFO: renamed from: f */
    public void mo38980f(NavigatorState state) {
        Lifecycle lifecycle;
        Intrinsics.m151744j(state, "state");
        super.mo38980f(state);
        for (NavBackStackEntry navBackStackEntry : (List) state.getBackStack().getValue()) {
            DialogFragment dialogFragment = (DialogFragment) this.fragmentManager.m31016m0(navBackStackEntry.getId());
            if (dialogFragment == null || (lifecycle = dialogFragment.getLifecycle()) == null) {
                this.restoredTagsAwaitingAttach.add(navBackStackEntry.getId());
            } else {
                lifecycle.mo31327a(this.observer);
            }
        }
        this.fragmentManager.m31010k(new FragmentOnAttachListener() { // from class: androidx.navigation.fragment.a
            @Override // androidx.fragment.app.FragmentOnAttachListener
            /* JADX INFO: renamed from: a */
            public final void mo30838a(FragmentManager fragmentManager, Fragment fragment) {
                DialogFragmentNavigator.m39016r(this.f46054b, fragmentManager, fragment);
            }
        });
    }

    @Override // androidx.p507navigation.Navigator
    /* JADX INFO: renamed from: g */
    public void mo38981g(NavBackStackEntry backStackEntry) {
        Intrinsics.m151744j(backStackEntry, "backStackEntry");
        if (this.fragmentManager.m30991W0()) {
            Log.i("DialogFragmentNavigator", "Ignoring onLaunchSingleTop() call: FragmentManager has already saved its state");
            return;
        }
        DialogFragment dialogFragment = (DialogFragment) this.transitioningFragments.get(backStackEntry.getId());
        if (dialogFragment == null) {
            Fragment fragmentM31016m0 = this.fragmentManager.m31016m0(backStackEntry.getId());
            dialogFragment = fragmentM31016m0 instanceof DialogFragment ? (DialogFragment) fragmentM31016m0 : null;
        }
        if (dialogFragment != null) {
            dialogFragment.getLifecycle().mo31330d(this.observer);
            dialogFragment.dismiss();
        }
        m39014p(backStackEntry).show(this.fragmentManager, backStackEntry.getId());
        m38978b().m38997g(backStackEntry);
    }

    @Override // androidx.p507navigation.Navigator
    /* JADX INFO: renamed from: j */
    public void mo38984j(NavBackStackEntry popUpTo, boolean savedState) {
        Intrinsics.m151744j(popUpTo, "popUpTo");
        if (this.fragmentManager.m30991W0()) {
            Log.i("DialogFragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        List list = (List) m38978b().getBackStack().getValue();
        int iIndexOf = list.indexOf(popUpTo);
        Iterator it = CollectionsKt.m151109W0(list.subList(iIndexOf, list.size())).iterator();
        while (it.hasNext()) {
            Fragment fragmentM31016m0 = this.fragmentManager.m31016m0(((NavBackStackEntry) it.next()).getId());
            if (fragmentM31016m0 != null) {
                ((DialogFragment) fragmentM31016m0).dismiss();
            }
        }
        m39017s(iIndexOf, popUpTo, savedState);
    }

    @Override // androidx.p507navigation.Navigator
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Destination mo38502a() {
        return new Destination(this);
    }
}
