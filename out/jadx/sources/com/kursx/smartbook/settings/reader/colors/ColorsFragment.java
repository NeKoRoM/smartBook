package com.kursx.smartbook.settings.reader.colors;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C14170v8;
import com.kursx.smartbook.colors.ColorPreferences;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.prefs.AdvancedPreferences;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.settings.reader.colors.ColorsFragment;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.preferences.Colors;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00060"}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/colors/ColorsFragment;", "Lcom/kursx/smartbook/settings/reader/InterfaceSettingsNavigationFragment;", "<init>", "()V", "", C14170v8.h.f104159W, "title", "Landroid/os/Bundle;", "g0", "(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/shared/preferences/Colors;", "h", "Lcom/kursx/smartbook/shared/preferences/Colors;", "i0", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "setColors", "(Lcom/kursx/smartbook/shared/preferences/Colors;)V", "colors", "Lcom/kursx/smartbook/colors/ColorPreferences;", "i", "Lcom/kursx/smartbook/colors/ColorPreferences;", "h0", "()Lcom/kursx/smartbook/colors/ColorPreferences;", "setColorPreferences", "(Lcom/kursx/smartbook/colors/ColorPreferences;)V", "colorPreferences", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "j", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "getPurchasesChecker", "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "setPurchasesChecker", "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "purchasesChecker", "Lcom/kursx/smartbook/prefs/Preferences;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/prefs/Preferences;", "j0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
public final class ColorsFragment extends Hilt_ColorsFragment {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Colors colors;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public ColorPreferences colorPreferences;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Preferences prefs;

    public ColorsFragment() {
        super(R.layout.f115421h);
    }

    /* JADX INFO: renamed from: g0 */
    private final Bundle m107628g0(String key, String title) {
        Bundle bundle = new Bundle();
        bundle.putString("KEY", key);
        bundle.putString("TITLE", title);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public static final Unit m107629k0(ColorsFragment colorsFragment) {
        int i3 = R.id.f115294D;
        String string = colorsFragment.getString(com.kursx.smartbook.shared.R.string.f117904x);
        Intrinsics.m151743i(string, "getString(...)");
        colorsFragment.m107531Q(i3, colorsFragment.m107628g0("BACKGROUND", string));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public static final Unit m107630l0(ColorsFragment colorsFragment) {
        int i3 = R.id.f115294D;
        String string = colorsFragment.getString(com.kursx.smartbook.shared.R.string.f117699a5);
        Intrinsics.m151743i(string, "getString(...)");
        colorsFragment.m107531Q(i3, colorsFragment.m107628g0("SOURCE", string));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public static final Unit m107631m0(ColorsFragment colorsFragment) {
        int i3 = R.id.f115294D;
        String string = colorsFragment.getString(com.kursx.smartbook.shared.R.string.f117858r7);
        Intrinsics.m151743i(string, "getString(...)");
        colorsFragment.m107531Q(i3, colorsFragment.m107628g0("TRANSLATION", string));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public static final Unit m107632n0(ColorsFragment colorsFragment) {
        int i3 = R.id.f115294D;
        String string = colorsFragment.getString(com.kursx.smartbook.shared.R.string.f117654V5);
        Intrinsics.m151743i(string, "getString(...)");
        colorsFragment.m107531Q(i3, colorsFragment.m107628g0("WORDS", string));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public static final Unit m107633o0(ColorsFragment colorsFragment) {
        int i3 = R.id.f115294D;
        String string = colorsFragment.getString(com.kursx.smartbook.shared.R.string.f117603Q);
        Intrinsics.m151743i(string, "getString(...)");
        colorsFragment.m107531Q(i3, colorsFragment.m107628g0("BUTTONS", string));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public static final Unit m107634p0(ColorsFragment colorsFragment) {
        int i3 = R.id.f115294D;
        String string = colorsFragment.getString(com.kursx.smartbook.shared.R.string.f117825o1);
        Intrinsics.m151743i(string, "getString(...)");
        colorsFragment.m107531Q(i3, colorsFragment.m107628g0("HIGHLIGHT", string));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public static final Unit m107635q0(ColorsFragment colorsFragment) {
        int i3 = R.id.f115294D;
        String string = colorsFragment.getString(com.kursx.smartbook.shared.R.string.f117664W6);
        Intrinsics.m151743i(string, "getString(...)");
        colorsFragment.m107531Q(i3, colorsFragment.m107628g0("RECOMMENDATIONS", string));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public static final Unit m107636r0(ColorsFragment colorsFragment) {
        int i3 = R.id.f115294D;
        String string = colorsFragment.getString(com.kursx.smartbook.shared.R.string.f117882u4);
        Intrinsics.m151743i(string, "getString(...)");
        colorsFragment.m107531Q(i3, colorsFragment.m107628g0("LEARNT", string));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public static final Unit m107637s0(ColorsFragment colorsFragment) {
        int i3 = R.id.f115294D;
        String string = colorsFragment.getString(com.kursx.smartbook.shared.R.string.f117477C);
        Intrinsics.m151743i(string, "getString(...)");
        colorsFragment.m107531Q(i3, colorsFragment.m107628g0("BIONIC", string));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t0 */
    public static final Unit m107638t0(ColorsFragment colorsFragment, String str) {
        colorsFragment.m107531Q(R.id.f115294D, colorsFragment.m107628g0("BIONIC_TRANSLATION", str));
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: h0 */
    public final ColorPreferences m107639h0() {
        ColorPreferences colorPreferences = this.colorPreferences;
        if (colorPreferences != null) {
            return colorPreferences;
        }
        Intrinsics.m151734B("colorPreferences");
        return null;
    }

    /* JADX INFO: renamed from: i0 */
    public final Colors m107640i0() {
        Colors colors = this.colors;
        if (colors != null) {
            return colors;
        }
        Intrinsics.m151734B("colors");
        return null;
    }

    /* JADX INFO: renamed from: j0 */
    public final Preferences m107641j0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        View viewFindViewById = view.findViewById(R.id.f115298F);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        recyclerView.setLayoutManager(new LinearLayoutManager(contextRequireContext));
        int iM108902g = m107640i0().m108902g(contextRequireContext);
        String string = getString(com.kursx.smartbook.shared.R.string.f117904x);
        Intrinsics.m151743i(string, "getString(...)");
        ColorSettingsItem colorSettingsItem = new ColorSettingsItem(iM108902g, string, new Function0() { // from class: w0.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorsFragment.m107629k0(this.f195319b);
            }
        });
        int iM108900d = m107640i0().m108900d(contextRequireContext);
        String string2 = getString(com.kursx.smartbook.shared.R.string.f117699a5);
        Intrinsics.m151743i(string2, "getString(...)");
        ColorSettingsItem colorSettingsItem2 = new ColorSettingsItem(iM108900d, string2, new Function0() { // from class: w0.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorsFragment.m107630l0(this.f195320b);
            }
        });
        int iM108905j = m107640i0().m108905j(contextRequireContext);
        String string3 = getString(com.kursx.smartbook.shared.R.string.f117858r7);
        Intrinsics.m151743i(string3, "getString(...)");
        ColorSettingsItem colorSettingsItem3 = new ColorSettingsItem(iM108905j, string3, new Function0() { // from class: w0.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorsFragment.m107631m0(this.f195321b);
            }
        });
        int iM108904i = m107640i0().m108904i(contextRequireContext);
        String string4 = getString(com.kursx.smartbook.shared.R.string.f117654V5);
        Intrinsics.m151743i(string4, "getString(...)");
        ColorSettingsItem colorSettingsItem4 = new ColorSettingsItem(iM108904i, string4, new Function0() { // from class: w0.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorsFragment.m107632n0(this.f195322b);
            }
        });
        int iM108899c = m107640i0().m108899c(contextRequireContext);
        String string5 = getString(com.kursx.smartbook.shared.R.string.f117603Q);
        Intrinsics.m151743i(string5, "getString(...)");
        ColorSettingsItem colorSettingsItem5 = new ColorSettingsItem(iM108899c, string5, new Function0() { // from class: w0.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorsFragment.m107633o0(this.f195323b);
            }
        });
        int iM108901e = m107640i0().m108901e(contextRequireContext);
        String string6 = getString(com.kursx.smartbook.shared.R.string.f117825o1);
        Intrinsics.m151743i(string6, "getString(...)");
        ColorSettingsItem colorSettingsItem6 = new ColorSettingsItem(iM108901e, string6, new Function0() { // from class: w0.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorsFragment.m107634p0(this.f195324b);
            }
        });
        int iM108903h = m107640i0().m108903h(contextRequireContext);
        String string7 = getString(com.kursx.smartbook.shared.R.string.f117664W6);
        Intrinsics.m151743i(string7, "getString(...)");
        ColorSettingsItem colorSettingsItem7 = new ColorSettingsItem(iM108903h, string7, new Function0() { // from class: w0.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorsFragment.m107635q0(this.f195325b);
            }
        });
        int iM101011c = m107639h0().m101011c(ContextExtensionsKt.m101029a(contextRequireContext));
        String string8 = getString(com.kursx.smartbook.shared.R.string.f117882u4);
        Intrinsics.m151743i(string8, "getString(...)");
        ArrayList arrayListH = CollectionsKt.m151036h(colorSettingsItem, colorSettingsItem2, colorSettingsItem3, colorSettingsItem4, colorSettingsItem5, colorSettingsItem6, colorSettingsItem7, new ColorSettingsItem(iM101011c, string8, new Function0() { // from class: w0.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorsFragment.m107636r0(this.f195326b);
            }
        }));
        if (new AdvancedPreferences(m107641j0(), null).m104861e()) {
            int iM108897a = m107640i0().m108897a(contextRequireContext);
            String string9 = getString(com.kursx.smartbook.shared.R.string.f117477C);
            Intrinsics.m151743i(string9, "getString(...)");
            arrayListH.add(new ColorSettingsItem(iM108897a, string9, new Function0() { // from class: w0.n
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ColorsFragment.m107637s0(this.f195327b);
                }
            }));
            final String str = getString(com.kursx.smartbook.shared.R.string.f117477C) + " (" + getString(com.kursx.smartbook.shared.R.string.f117858r7) + ")";
            arrayListH.add(new ColorSettingsItem(m107640i0().m108898b(contextRequireContext), str, new Function0() { // from class: w0.o
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ColorsFragment.m107638t0(this.f195328b, str);
                }
            }));
        }
        recyclerView.setAdapter(new ColorSettingsAdapter(arrayListH));
    }
}
