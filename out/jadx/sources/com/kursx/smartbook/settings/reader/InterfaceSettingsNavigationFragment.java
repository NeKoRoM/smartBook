package com.kursx.smartbook.settings.reader;

import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.p507navigation.fragment.FragmentKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J#\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/InterfaceSettingsNavigationFragment;", "Landroidx/fragment/app/Fragment;", "", "layoutId", "<init>", "(I)V", "()V", "resId", "Landroid/os/Bundle;", "bundle", "", "Q", "(ILandroid/os/Bundle;)V", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class InterfaceSettingsNavigationFragment extends Fragment {
    public InterfaceSettingsNavigationFragment() {
    }

    public InterfaceSettingsNavigationFragment(int i3) {
        super(i3);
    }

    /* JADX INFO: renamed from: R */
    public static /* synthetic */ void m107530R(InterfaceSettingsNavigationFragment interfaceSettingsNavigationFragment, int i3, Bundle bundle, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigate");
        }
        if ((i4 & 2) != 0) {
            bundle = null;
        }
        interfaceSettingsNavigationFragment.m107531Q(i3, bundle);
    }

    /* JADX INFO: renamed from: Q */
    public final void m107531Q(int resId, Bundle bundle) {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.kursx.smartbook.settings.reader.InterfaceSettingsActivity");
        FragmentKt.m39021a(this).m38628R(resId, bundle);
        ((InterfaceSettingsActivity) fragmentActivityRequireActivity).m107489u0();
    }
}
