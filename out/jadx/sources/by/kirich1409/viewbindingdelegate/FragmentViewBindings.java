package by.kirich1409.viewbindingdelegate;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a]\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002*\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\t\u0010\n\u001aa\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aa\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Landroidx/fragment/app/Fragment;", "F", "Landroidx/viewbinding/ViewBinding;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function1;", "viewBinder", "", "onViewDestroyed", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "e", "(Landroidx/fragment/app/Fragment;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "", "viewNeedsInitialization", "c", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "a", "com.github.kirich1409.ViewBindingPropertyDelegate.core"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmName
@SourceDebugExtension
public final class FragmentViewBindings {
    /* JADX INFO: renamed from: a */
    public static final ViewBindingProperty m42708a(Function1 onViewDestroyed, Function1 viewBinder, boolean z2) {
        Intrinsics.m151744j(onViewDestroyed, "onViewDestroyed");
        Intrinsics.m151744j(viewBinder, "viewBinder");
        return new DialogFragmentViewBindingProperty(z2, viewBinder, onViewDestroyed);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ ViewBindingProperty m42709b(Function1 function1, Function1 function2, boolean z2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z2 = true;
        }
        return m42708a(function1, function2, z2);
    }

    /* JADX INFO: renamed from: c */
    public static final ViewBindingProperty m42710c(Function1 onViewDestroyed, Function1 viewBinder, boolean z2) {
        Intrinsics.m151744j(onViewDestroyed, "onViewDestroyed");
        Intrinsics.m151744j(viewBinder, "viewBinder");
        return new FragmentViewBindingProperty(z2, viewBinder, onViewDestroyed);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ ViewBindingProperty m42711d(Function1 function1, Function1 function2, boolean z2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z2 = true;
        }
        return m42710c(function1, function2, z2);
    }

    /* JADX INFO: renamed from: e */
    public static final ViewBindingProperty m42712e(Fragment fragment, Function1 viewBinder, Function1 onViewDestroyed) {
        Intrinsics.m151744j(fragment, "<this>");
        Intrinsics.m151744j(viewBinder, "viewBinder");
        Intrinsics.m151744j(onViewDestroyed, "onViewDestroyed");
        return fragment instanceof DialogFragment ? m42709b(onViewDestroyed, viewBinder, false, 4, null) : m42711d(onViewDestroyed, viewBinder, false, 4, null);
    }
}
