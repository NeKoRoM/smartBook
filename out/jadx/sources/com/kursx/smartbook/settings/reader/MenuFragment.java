package com.kursx.smartbook.settings.reader;

import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.settings.subsettings.SubSettingItem;
import com.kursx.smartbook.settings.subsettings.SubSettingsAdapter;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/MenuFragment;", "Lcom/kursx/smartbook/settings/reader/InterfaceSettingsNavigationFragment;", "<init>", "()V", "onViewCreated", "", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class MenuFragment extends InterfaceSettingsNavigationFragment {
    public MenuFragment() {
        super(R.layout.f115427n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public static final Unit m107538Y(MenuFragment menuFragment) {
        InterfaceSettingsNavigationFragment.m107530R(menuFragment, R.id.f115296E, null, 2, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public static final Unit m107539Z(MenuFragment menuFragment) {
        InterfaceSettingsNavigationFragment.m107530R(menuFragment, R.id.f115310L, null, 2, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public static final Unit m107540a0(MenuFragment menuFragment) {
        InterfaceSettingsNavigationFragment.m107530R(menuFragment, R.id.f115304I, null, 2, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public static final Unit m107541b0(MenuFragment menuFragment) {
        InterfaceSettingsNavigationFragment.m107530R(menuFragment, R.id.f115322R, null, 2, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public static final Unit m107542c0(MenuFragment menuFragment) {
        InterfaceSettingsNavigationFragment.m107530R(menuFragment, R.id.f115308K, null, 2, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public static final Unit m107543d0(MenuFragment menuFragment) {
        InterfaceSettingsNavigationFragment.m107530R(menuFragment, R.id.f115320Q, null, 2, null);
        return Unit.f175455a;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        View viewFindViewById = view.findViewById(R.id.f115306J);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        String string = getString(com.kursx.smartbook.shared.R.string.f117734e0);
        Intrinsics.m151743i(string, "getString(...)");
        SubSettingItem subSettingItem = new SubSettingItem(string, new Function0() { // from class: com.kursx.smartbook.settings.reader.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MenuFragment.m107538Y(this.f116598b);
            }
        });
        String string2 = getString(com.kursx.smartbook.shared.R.string.f117821n6);
        Intrinsics.m151743i(string2, "getString(...)");
        SubSettingItem subSettingItem2 = new SubSettingItem(string2, new Function0() { // from class: com.kursx.smartbook.settings.reader.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MenuFragment.m107539Z(this.f116599b);
            }
        });
        String string3 = getString(com.kursx.smartbook.shared.R.string.f117705b1);
        Intrinsics.m151743i(string3, "getString(...)");
        SubSettingItem subSettingItem3 = new SubSettingItem(string3, new Function0() { // from class: com.kursx.smartbook.settings.reader.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MenuFragment.m107540a0(this.f116600b);
            }
        });
        String string4 = getString(com.kursx.smartbook.shared.R.string.f117620R7);
        Intrinsics.m151743i(string4, "getString(...)");
        SubSettingItem subSettingItem4 = new SubSettingItem(string4, new Function0() { // from class: com.kursx.smartbook.settings.reader.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MenuFragment.m107541b0(this.f116601b);
            }
        });
        String string5 = getString(com.kursx.smartbook.shared.R.string.f117720c6);
        Intrinsics.m151743i(string5, "getString(...)");
        SubSettingItem subSettingItem5 = new SubSettingItem(string5, new Function0() { // from class: com.kursx.smartbook.settings.reader.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MenuFragment.m107542c0(this.f116602b);
            }
        });
        String string6 = getString(com.kursx.smartbook.shared.R.string.f117759g7);
        Intrinsics.m151743i(string6, "getString(...)");
        recyclerView.setAdapter(new SubSettingsAdapter(CollectionsKt.m151036h(subSettingItem, subSettingItem2, subSettingItem3, subSettingItem4, subSettingItem5, new SubSettingItem(string6, new Function0() { // from class: com.kursx.smartbook.settings.reader.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MenuFragment.m107543d0(this.f116603b);
            }
        }))));
    }
}
