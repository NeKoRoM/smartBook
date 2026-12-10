package com.kursx.smartbook;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.p507navigation.NavController;
import androidx.p507navigation.fragment.NavHostFragment;
import androidx.p507navigation.p009ui.BottomNavigationViewKt;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.kursx.smartbook.databinding.FragmentMainHostBinding;
import com.kursx.smartbook.shared.SoftKeysPanel;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Lcom/kursx/smartbook/MainHostFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/databinding/FragmentMainHostBinding;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "V", "()Lcom/kursx/smartbook/databinding/FragmentMainHostBinding;", "binding", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MainHostFragment extends Fragment {

    /* JADX INFO: renamed from: c */
    static final /* synthetic */ KProperty[] f105490c = {Reflection.m151775j(new PropertyReference1Impl(MainHostFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/databinding/FragmentMainHostBinding;", 0))};

    /* JADX INFO: renamed from: d */
    public static final int f105491d = 8;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    public MainHostFragment() {
        super(R.layout.f105588c);
        this.binding = FragmentViewBindings.m42712e(this, new Function1<MainHostFragment, FragmentMainHostBinding>() { // from class: com.kursx.smartbook.MainHostFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentMainHostBinding.m101335a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
    }

    /* JADX INFO: renamed from: V */
    private final FragmentMainHostBinding m100008V() {
        return (FragmentMainHostBinding) this.binding.getValue(this, f105490c[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final Unit m100009W(MainHostFragment mainHostFragment, int i3) {
        if (mainHostFragment.isAdded()) {
            ViewGroup.LayoutParams layoutParams = mainHostFragment.m100008V().f107628c.getLayoutParams();
            Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i3;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static final Unit m100010X(MainHostFragment mainHostFragment, int i3) {
        if (mainHostFragment.isAdded()) {
            mainHostFragment.m100008V().f107630e.getLayoutParams().height = i3;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public static final Unit m100011Y(MainHostFragment mainHostFragment, int i3) {
        if (mainHostFragment.isAdded()) {
            ConstraintLayout root = mainHostFragment.m100008V().getRoot();
            Intrinsics.m151743i(root, "getRoot(...)");
            root.setPadding(root.getPaddingLeft(), root.getPaddingTop(), i3, root.getPaddingBottom());
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public static final Unit m100012Z(MainHostFragment mainHostFragment, int i3) {
        if (mainHostFragment.isAdded()) {
            ConstraintLayout root = mainHostFragment.m100008V().getRoot();
            Intrinsics.m151743i(root, "getRoot(...)");
            root.setPadding(i3, root.getPaddingTop(), root.getPaddingRight(), root.getPaddingBottom());
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public static final WindowInsets m100013a0(View bottomNavigation, WindowInsets insets) {
        Intrinsics.m151744j(bottomNavigation, "bottomNavigation");
        Intrinsics.m151744j(insets, "insets");
        bottomNavigation.setPadding(bottomNavigation.getPaddingLeft(), bottomNavigation.getPaddingTop(), bottomNavigation.getPaddingRight(), 0);
        return insets;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        SoftKeysPanel softKeysPanel = SoftKeysPanel.f117961a;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
        softKeysPanel.m108478n(fragmentActivityRequireActivity, new Function1() { // from class: com.kursx.smartbook.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainHostFragment.m100009W(this.f119644b, ((Integer) obj).intValue());
            }
        }, new Function1() { // from class: com.kursx.smartbook.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainHostFragment.m100010X(this.f121201b, ((Integer) obj).intValue());
            }
        }, new Function1() { // from class: com.kursx.smartbook.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainHostFragment.m100011Y(this.f121628b, ((Integer) obj).intValue());
            }
        }, new Function1() { // from class: com.kursx.smartbook.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainHostFragment.m100012Z(this.f121629b, ((Integer) obj).intValue());
            }
        });
        m100008V().f107628c.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.kursx.smartbook.x
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                return MainHostFragment.m100013a0(view2, windowInsets);
            }
        });
        Fragment fragmentM31013l0 = getChildFragmentManager().m31013l0(R.id.f105578l);
        Intrinsics.m151742h(fragmentM31013l0, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        NavController navControllerM39055U = ((NavHostFragment) fragmentM31013l0).m39055U();
        BottomNavigationView bottomNavigation = m100008V().f107628c;
        Intrinsics.m151743i(bottomNavigation, "bottomNavigation");
        BottomNavigationViewKt.m39169a(bottomNavigation, navControllerM39055U);
    }
}
