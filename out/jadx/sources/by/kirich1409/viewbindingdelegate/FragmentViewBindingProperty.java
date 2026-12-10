package by.kirich1409.viewbindingdelegate;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.viewbinding.ViewBinding;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\n\b\u0000\u0010\u0002 \u0000*\u00020\u0001*\n\b\u0001\u0010\u0004 \u0001*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005:\u0001+B7\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J$\u0010\u0014\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00028\u00002\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0097\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001e\u0010*\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006,"}, m150671d2 = {"Lby/kirich1409/viewbindingdelegate/FragmentViewBindingProperty;", "Landroidx/fragment/app/Fragment;", "F", "Landroidx/viewbinding/ViewBinding;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lby/kirich1409/viewbindingdelegate/LifecycleViewBindingProperty;", "", "viewNeedsInitialization", "Lkotlin/Function1;", "viewBinder", "", "onViewDestroyed", "<init>", "(ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "fragment", "m", "(Landroidx/fragment/app/Fragment;)V", "thisRef", "Lkotlin/reflect/KProperty;", "property", CampaignEx.JSON_KEY_AD_K, "(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KProperty;)Landroidx/viewbinding/ViewBinding;", "l", "(Landroidx/fragment/app/Fragment;)Z", "", C13832nb.f102296q, "(Landroidx/fragment/app/Fragment;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "Landroidx/lifecycle/LifecycleOwner;", "j", "(Landroidx/fragment/app/Fragment;)Landroidx/lifecycle/LifecycleOwner;", "f", "Z", "Landroidx/fragment/app/FragmentManager$FragmentLifecycleCallbacks;", "g", "Landroidx/fragment/app/FragmentManager$FragmentLifecycleCallbacks;", "fragmentLifecycleCallbacks", "Ljava/lang/ref/Reference;", "Landroidx/fragment/app/FragmentManager;", "h", "Ljava/lang/ref/Reference;", "fragmentManager", "ClearOnDestroy", "com.github.kirich1409.ViewBindingPropertyDelegate.core"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class FragmentViewBindingProperty<F extends Fragment, T extends ViewBinding> extends LifecycleViewBindingProperty<F, T> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean viewNeedsInitialization;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Reference fragmentManager;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lby/kirich1409/viewbindingdelegate/FragmentViewBindingProperty$ClearOnDestroy;", "Landroidx/fragment/app/FragmentManager$FragmentLifecycleCallbacks;", "Landroidx/fragment/app/Fragment;", "fragment", "<init>", "(Lby/kirich1409/viewbindingdelegate/FragmentViewBindingProperty;Landroidx/fragment/app/Fragment;)V", "Landroidx/fragment/app/FragmentManager;", "fm", "f", "", "onFragmentDestroyed", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V", "Ljava/lang/ref/Reference;", "a", "Ljava/lang/ref/Reference;", "com.github.kirich1409.ViewBindingPropertyDelegate.core"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private final class ClearOnDestroy extends FragmentManager.FragmentLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private Reference fragment;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ FragmentViewBindingProperty f49691b;

        public ClearOnDestroy(FragmentViewBindingProperty fragmentViewBindingProperty, Fragment fragment) {
            Intrinsics.m151744j(fragment, "fragment");
            this.f49691b = fragmentViewBindingProperty;
            this.fragment = new WeakReference(fragment);
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public void onFragmentDestroyed(FragmentManager fm, Fragment f3) {
            Intrinsics.m151744j(fm, "fm");
            Intrinsics.m151744j(f3, "f");
            if (this.fragment.get() == f3) {
                this.f49691b.m42725f();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentViewBindingProperty(boolean z2, Function1 viewBinder, Function1 onViewDestroyed) {
        super(viewBinder, onViewDestroyed);
        Intrinsics.m151744j(viewBinder, "viewBinder");
        Intrinsics.m151744j(onViewDestroyed, "onViewDestroyed");
        this.viewNeedsInitialization = z2;
    }

    /* JADX INFO: renamed from: m */
    private final void m42700m(Fragment fragment) {
        if (this.fragmentLifecycleCallbacks != null) {
            return;
        }
        FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
        this.fragmentManager = new WeakReference(parentFragmentManager);
        Intrinsics.m151743i(parentFragmentManager, "fragment.parentFragmentM…akReference(fm)\n        }");
        ClearOnDestroy clearOnDestroy = new ClearOnDestroy(this, fragment);
        parentFragmentManager.m31027r1(clearOnDestroy, false);
        this.fragmentLifecycleCallbacks = clearOnDestroy;
    }

    @Override // by.kirich1409.viewbindingdelegate.LifecycleViewBindingProperty
    /* JADX INFO: renamed from: b */
    public void mo42701b() {
        FragmentManager fragmentManager;
        FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks;
        super.mo42701b();
        Reference reference = this.fragmentManager;
        if (reference != null && (fragmentManager = (FragmentManager) reference.get()) != null && (fragmentLifecycleCallbacks = this.fragmentLifecycleCallbacks) != null) {
            fragmentManager.m30980P1(fragmentLifecycleCallbacks);
        }
        this.fragmentManager = null;
        this.fragmentLifecycleCallbacks = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // by.kirich1409.viewbindingdelegate.LifecycleViewBindingProperty
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public LifecycleOwner mo42685c(Fragment thisRef) {
        Intrinsics.m151744j(thisRef, "thisRef");
        try {
            LifecycleOwner viewLifecycleOwner = thisRef.getViewLifecycleOwner();
            Intrinsics.m151743i(viewLifecycleOwner, "thisRef.viewLifecycleOwner");
            return viewLifecycleOwner;
        } catch (IllegalStateException unused) {
            throw new IllegalStateException("Fragment doesn't have a view associated with it or the view has been destroyed");
        }
    }

    @Override // by.kirich1409.viewbindingdelegate.LifecycleViewBindingProperty, kotlin.properties.ReadOnlyProperty
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public ViewBinding getValue(Fragment thisRef, KProperty property) {
        Intrinsics.m151744j(thisRef, "thisRef");
        Intrinsics.m151744j(property, "property");
        ViewBinding value = super.getValue(thisRef, property);
        m42700m(thisRef);
        return value;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // by.kirich1409.viewbindingdelegate.LifecycleViewBindingProperty
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public boolean mo42686e(Fragment thisRef) {
        Intrinsics.m151744j(thisRef, "thisRef");
        if (!this.viewNeedsInitialization) {
            return true;
        }
        if (!thisRef.isAdded() || thisRef.isDetached()) {
            return false;
        }
        if (thisRef instanceof DialogFragment) {
            return super.mo42686e(thisRef);
        }
        return thisRef.getView() != null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // by.kirich1409.viewbindingdelegate.LifecycleViewBindingProperty
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public String mo42703i(Fragment thisRef) {
        Intrinsics.m151744j(thisRef, "thisRef");
        if (!thisRef.isAdded()) {
            return "Fragment's view can't be accessed. Fragment isn't added";
        }
        if (thisRef.isDetached()) {
            return "Fragment's view can't be accessed. Fragment is detached";
        }
        return ((thisRef instanceof DialogFragment) || thisRef.getView() != null) ? super.mo42703i(thisRef) : "Fragment's view can't be accessed. Fragment's view is null. Maybe you try to access view before onViewCreated() or after onDestroyView(). Add check `if (view != null)` before call ViewBinding";
    }
}
