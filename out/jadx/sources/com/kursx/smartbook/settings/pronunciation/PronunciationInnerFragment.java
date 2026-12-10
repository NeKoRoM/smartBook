package com.kursx.smartbook.settings.pronunciation;

import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.p507navigation.fragment.FragmentKt;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.settings.databinding.FragmentPronunciationInnerBinding;
import com.mbridge.msdk.MBridgeConstans;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Lcom/kursx/smartbook/settings/pronunciation/PronunciationInnerFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/settings/databinding/FragmentPronunciationInnerBinding;", "h", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "V", "()Lcom/kursx/smartbook/settings/databinding/FragmentPronunciationInnerBinding;", "binding", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class PronunciationInnerFragment extends Hilt_PronunciationInnerFragment {

    /* JADX INFO: renamed from: i */
    static final /* synthetic */ KProperty[] f116270i = {Reflection.m151775j(new PropertyReference1Impl(PronunciationInnerFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/settings/databinding/FragmentPronunciationInnerBinding;", 0))};

    /* JADX INFO: renamed from: j */
    public static final int f116271j = 8;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    public PronunciationInnerFragment() {
        super(R.layout.f115429p);
        this.binding = FragmentViewBindings.m42712e(this, new Function1<PronunciationInnerFragment, FragmentPronunciationInnerBinding>() { // from class: com.kursx.smartbook.settings.pronunciation.PronunciationInnerFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentPronunciationInnerBinding.m107217a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
    }

    /* JADX INFO: renamed from: V */
    private final FragmentPronunciationInnerBinding m107347V() {
        return (FragmentPronunciationInnerBinding) this.binding.getValue(this, f116270i[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final void m107348W(PronunciationInnerFragment pronunciationInnerFragment, View view) {
        FragmentKt.m39021a(pronunciationInnerFragment).m38631X();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.m151743i(childFragmentManager, "getChildFragmentManager(...)");
        FragmentTransaction fragmentTransactionM31024q = childFragmentManager.m31024q();
        Intrinsics.m151743i(fragmentTransactionM31024q, "beginTransaction()");
        int i3 = R.id.f115379n0;
        PronunciationFragment.Companion companion = PronunciationFragment.INSTANCE;
        Bundle arguments = getArguments();
        fragmentTransactionM31024q.m31141s(i3, companion.m107339a(arguments != null ? arguments.getString("FILE_NAME") : null));
        fragmentTransactionM31024q.mo30758j();
        m107347V().f116070d.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.settings.pronunciation.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PronunciationInnerFragment.m107348W(this.f116332b, view2);
            }
        });
    }
}
