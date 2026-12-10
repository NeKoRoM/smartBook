package com.kursx.smartbook.settings.reader.fonts;

import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.kursx.smartbook.prefs.AdvancedPreferences;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.settings.databinding.FragmentFontsBinding;
import com.kursx.smartbook.settings.reader.InterfaceSettingsActivity;
import com.kursx.smartbook.settings.subsettings.SubSettingItem;
import com.kursx.smartbook.settings.subsettings.SubSettingsAdapter;
import com.kursx.smartbook.shared.Alignment;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.MBridgeConstans;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J!\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/fonts/FontsFragment;", "Lcom/kursx/smartbook/settings/reader/InterfaceSettingsNavigationFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "a0", "Landroid/view/View;", "v", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onClick", "(Landroid/view/View;)V", "Lcom/kursx/smartbook/prefs/Preferences;", "h", "Lcom/kursx/smartbook/prefs/Preferences;", "b0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/settings/databinding/FragmentFontsBinding;", "i", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "c0", "()Lcom/kursx/smartbook/settings/databinding/FragmentFontsBinding;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class FontsFragment extends Hilt_FontsFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: j */
    static final /* synthetic */ KProperty[] f116555j = {Reflection.m151775j(new PropertyReference1Impl(FontsFragment.class, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "getView()Lcom/kursx/smartbook/settings/databinding/FragmentFontsBinding;", 0))};

    /* JADX INFO: renamed from: k */
    public static final int f116556k = 8;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final ViewBindingProperty view;

    public FontsFragment() {
        super(R.layout.f115424k);
        this.view = FragmentViewBindings.m42712e(this, new Function1<FontsFragment, FragmentFontsBinding>() { // from class: com.kursx.smartbook.settings.reader.fonts.FontsFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentFontsBinding.m107208a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
    }

    /* JADX INFO: renamed from: a0 */
    private final void m107704a0() {
        int iM27011d = ResourcesCompat.m27011d(getResources(), com.kursx.smartbook.res.R.color.f114183H, requireContext().getTheme());
        int iM27011d2 = ResourcesCompat.m27011d(getResources(), com.kursx.smartbook.res.R.color.f114182G, requireContext().getTheme());
        ImageView imageView = m107705c0().f116054e;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(iM27011d2, mode);
        m107705c0().f116051b.setColorFilter(iM27011d2, mode);
        m107705c0().f116055f.setColorFilter(iM27011d2, mode);
        m107705c0().f116052c.setColorFilter(iM27011d2, mode);
        Preferences preferencesM107710b0 = m107710b0();
        SBKey.SETTINGS_ALIGNMENT settings_alignment = SBKey.SETTINGS_ALIGNMENT.f112670c;
        Alignment alignment = Alignment.Left;
        int iM104944e = preferencesM107710b0.m104944e(settings_alignment, alignment.getIndex());
        if (iM104944e == alignment.getIndex()) {
            m107705c0().f116054e.setColorFilter(iM27011d, mode);
            return;
        }
        if (iM104944e == Alignment.Center.getIndex()) {
            m107705c0().f116051b.setColorFilter(iM27011d, mode);
        } else if (iM104944e == Alignment.Right.getIndex()) {
            m107705c0().f116055f.setColorFilter(iM27011d, mode);
        } else if (iM104944e == Alignment.Justify.getIndex()) {
            m107705c0().f116052c.setColorFilter(iM27011d, mode);
        }
    }

    /* JADX INFO: renamed from: c0 */
    private final FragmentFontsBinding m107705c0() {
        return (FragmentFontsBinding) this.view.getValue(this, f116555j[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public static final Unit m107706d0(FontsFragment fontsFragment) {
        int i3 = R.id.f115302H;
        Bundle bundle = new Bundle();
        bundle.putString("KEY", SBKey.SETTINGS_TYPEFACE.f112711c.m104991a());
        bundle.putString("TITLE", fontsFragment.getString(com.kursx.smartbook.shared.R.string.f117848q6));
        Unit unit = Unit.f175455a;
        fontsFragment.m107531Q(i3, bundle);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public static final Unit m107707e0(FontsFragment fontsFragment) {
        int i3 = R.id.f115302H;
        Bundle bundle = new Bundle();
        bundle.putString("KEY", SBKey.SETTINGS_TRANSLATION_TYPEFACE.f112709c.m104991a());
        bundle.putString("TITLE", fontsFragment.getString(com.kursx.smartbook.shared.R.string.f117903w7));
        Unit unit = Unit.f175455a;
        fontsFragment.m107531Q(i3, bundle);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public static final Unit m107708f0(FontsFragment fontsFragment) {
        int i3 = R.id.f115302H;
        Bundle bundle = new Bundle();
        bundle.putString("KEY", SBKey.SETTINGS_ZH_TYPEFACE.f112715c.m104991a());
        bundle.putString("TITLE", fontsFragment.getString(com.kursx.smartbook.shared.R.string.f117828o4));
        Unit unit = Unit.f175455a;
        fontsFragment.m107531Q(i3, bundle);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public static final Unit m107709g0(FontsFragment fontsFragment) {
        int i3 = R.id.f115302H;
        Bundle bundle = new Bundle();
        bundle.putString("KEY", SBKey.SETTINGS_BIONIC_TYPEFACE.f112679c.m104991a());
        bundle.putString("TITLE", fontsFragment.getString(com.kursx.smartbook.shared.R.string.f117477C));
        Unit unit = Unit.f175455a;
        fontsFragment.m107531Q(i3, bundle);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: b0 */
    public final Preferences m107710b0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v2) {
        Intrinsics.m151744j(v2, "v");
        int id = v2.getId();
        if (id == R.id.f115367j) {
            m107710b0().m104929A(SBKey.SETTINGS_ALIGNMENT.f112670c, Alignment.Left.getIndex());
        } else if (id == R.id.f115358g) {
            m107710b0().m104929A(SBKey.SETTINGS_ALIGNMENT.f112670c, Alignment.Center.getIndex());
        } else if (id == R.id.f115370k) {
            m107710b0().m104929A(SBKey.SETTINGS_ALIGNMENT.f112670c, Alignment.Right.getIndex());
        } else if (id == R.id.f115361h) {
            m107710b0().m104929A(SBKey.SETTINGS_ALIGNMENT.f112670c, Alignment.Justify.getIndex());
        }
        m107704a0();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.kursx.smartbook.settings.reader.InterfaceSettingsActivity");
        ((InterfaceSettingsActivity) fragmentActivityRequireActivity).m107488M0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View v2, Bundle savedInstanceState) {
        Intrinsics.m151744j(v2, "v");
        AdvancedPreferences advancedPreferences = new AdvancedPreferences(m107710b0(), null);
        m107705c0().f116056g.setLayoutManager(new LinearLayoutManager(requireContext()));
        RecyclerView recyclerView = m107705c0().f116056g;
        String string = getString(com.kursx.smartbook.shared.R.string.f117848q6);
        Intrinsics.m151743i(string, "getString(...)");
        SubSettingItem subSettingItem = new SubSettingItem(string, new Function0() { // from class: com.kursx.smartbook.settings.reader.fonts.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FontsFragment.m107706d0(this.f116594b);
            }
        });
        String string2 = getString(com.kursx.smartbook.shared.R.string.f117903w7);
        Intrinsics.m151743i(string2, "getString(...)");
        SubSettingItem subSettingItem2 = new SubSettingItem(string2, new Function0() { // from class: com.kursx.smartbook.settings.reader.fonts.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FontsFragment.m107707e0(this.f116595b);
            }
        });
        String string3 = getString(com.kursx.smartbook.shared.R.string.f117828o4);
        Intrinsics.m151743i(string3, "getString(...)");
        ArrayList arrayListH = CollectionsKt.m151036h(subSettingItem, subSettingItem2, new SubSettingItem(string3, new Function0() { // from class: com.kursx.smartbook.settings.reader.fonts.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FontsFragment.m107708f0(this.f116596b);
            }
        }));
        if (advancedPreferences.m104861e()) {
            String string4 = getString(com.kursx.smartbook.shared.R.string.f117477C);
            Intrinsics.m151743i(string4, "getString(...)");
            arrayListH.add(new SubSettingItem(string4, new Function0() { // from class: com.kursx.smartbook.settings.reader.fonts.l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FontsFragment.m107709g0(this.f116597b);
                }
            }));
        }
        recyclerView.setAdapter(new SubSettingsAdapter(arrayListH));
        int i3 = Build.VERSION.SDK_INT;
        m107705c0().f116054e.setOnClickListener(this);
        m107705c0().f116051b.setOnClickListener(this);
        m107705c0().f116055f.setOnClickListener(this);
        if (i3 >= 26) {
            m107705c0().f116052c.setOnClickListener(this);
        } else {
            ImageView alignJustify = m107705c0().f116052c;
            Intrinsics.m151743i(alignJustify, "alignJustify");
            ViewExtensionsKt.m108795p(alignJustify);
        }
        m107704a0();
    }
}
