package com.kursx.smartbook.settings.reader;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.os.LocaleListCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.json.C13832nb;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.prefs.AdvancedPreferences;
import com.kursx.smartbook.prefs.InterfacePreferences;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.PronunciationPreferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.settings.OldSettingsAdapter;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.settings.databinding.FragmentInterfaceSettingsBinding;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.interfaces.OnItemSelectedListener;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.shared.view.DropDown;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010>\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010\u0015\u001a\u0004\b<\u0010\u0017\"\u0004\b=\u0010\u0019R\u001b\u0010D\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C¨\u0006E"}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/InterfaceSettingsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/prefs/Preferences;", "h", "Lcom/kursx/smartbook/prefs/Preferences;", "Y", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/shared/ABTesting;", "i", "Lcom/kursx/smartbook/shared/ABTesting;", "getSettings", "()Lcom/kursx/smartbook/shared/ABTesting;", "setSettings", "(Lcom/kursx/smartbook/shared/ABTesting;)V", "settings", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "j", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "getPurchasesChecker", "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "setPurchasesChecker", "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "purchasesChecker", "Lcom/kursx/smartbook/shared/routing/Router;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/routing/Router;", "getRouter", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/shared/LanguageStorage;", "l", "Lcom/kursx/smartbook/shared/LanguageStorage;", "X", "()Lcom/kursx/smartbook/shared/LanguageStorage;", "setLanguageStorage", "(Lcom/kursx/smartbook/shared/LanguageStorage;)V", "languageStorage", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "m", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "getRemoteConfig", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "remoteConfig", C13832nb.f102296q, "V", "setAbTesting", "abTesting", "Lcom/kursx/smartbook/settings/databinding/FragmentInterfaceSettingsBinding;", "o", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "W", "()Lcom/kursx/smartbook/settings/databinding/FragmentInterfaceSettingsBinding;", "binding", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class InterfaceSettingsFragment extends Hilt_InterfaceSettingsFragment {

    /* JADX INFO: renamed from: p */
    static final /* synthetic */ KProperty[] f116427p = {Reflection.m151775j(new PropertyReference1Impl(InterfaceSettingsFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/settings/databinding/FragmentInterfaceSettingsBinding;", 0))};

    /* JADX INFO: renamed from: q */
    public static final int f116428q = 8;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public ABTesting settings;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public LanguageStorage languageStorage;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public ABTesting abTesting;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    public InterfaceSettingsFragment() {
        super(R.layout.f115425l);
        this.binding = FragmentViewBindings.m42712e(this, new Function1<InterfaceSettingsFragment, FragmentInterfaceSettingsBinding>() { // from class: com.kursx.smartbook.settings.reader.InterfaceSettingsFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentInterfaceSettingsBinding.m107210a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
    }

    /* JADX INFO: renamed from: W */
    private final FragmentInterfaceSettingsBinding m107517W() {
        return (FragmentInterfaceSettingsBinding) this.binding.getValue(this, f116427p[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public static final Unit m107518Z(InterfaceSettingsActivity interfaceSettingsActivity, boolean z2) {
        interfaceSettingsActivity.m107488M0();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: V */
    public final ABTesting m107519V() {
        ABTesting aBTesting = this.abTesting;
        if (aBTesting != null) {
            return aBTesting;
        }
        Intrinsics.m151734B("abTesting");
        return null;
    }

    /* JADX INFO: renamed from: X */
    public final LanguageStorage m107520X() {
        LanguageStorage languageStorage = this.languageStorage;
        if (languageStorage != null) {
            return languageStorage;
        }
        Intrinsics.m151734B("languageStorage");
        return null;
    }

    /* JADX INFO: renamed from: Y */
    public final Preferences m107521Y() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        m107517W().f116059c.setLayoutManager(new LinearLayoutManager(requireContext()));
        View viewFindViewById = view.findViewById(R.id.f115324S);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        DropDown dropDown = (DropDown) viewFindViewById;
        StringUtil stringUtil = StringUtil.f107087a;
        Context context = dropDown.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        List listM101066i = stringUtil.m101066i(context);
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM101066i, 10));
        Iterator it = listM101066i.iterator();
        while (it.hasNext()) {
            arrayList.add(((Locale) it.next()).getLanguage());
        }
        ArrayList keys = m107520X().getKeys();
        final ArrayList arrayList2 = new ArrayList();
        for (Object obj : keys) {
            if (arrayList.contains((String) obj)) {
                arrayList2.add(obj);
            }
        }
        Spinner spinner = dropDown.getSpinner();
        Context context2 = dropDown.getContext();
        int i3 = com.kursx.smartbook.shared.R.layout.f117453l;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(m107520X().mo104507a((String) it2.next()));
        }
        spinner.setAdapter((SpinnerAdapter) new ArrayAdapter(context2, i3, CollectionsKt.m151115c1(arrayList3)));
        dropDown.getSpinner().setSelection(arrayList2.indexOf(m107520X().m108345j()));
        dropDown.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.kursx.smartbook.settings.reader.InterfaceSettingsFragment$onViewCreated$1$2
            @Override // com.kursx.smartbook.shared.interfaces.OnItemSelectedListener, android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView parent, View view2, int position, long id) {
                Intrinsics.m151744j(parent, "parent");
                LocaleListCompat localeListCompatM27439c = LocaleListCompat.m27439c((String) arrayList2.get(position));
                Intrinsics.m151743i(localeListCompatM27439c, "forLanguageTags(...)");
                AppCompatDelegate.m601Q(localeListCompatM27439c);
            }
        });
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.kursx.smartbook.settings.reader.InterfaceSettingsActivity");
        final InterfaceSettingsActivity interfaceSettingsActivity = (InterfaceSettingsActivity) fragmentActivityRequireActivity;
        Function1 function1 = new Function1() { // from class: com.kursx.smartbook.settings.reader.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return InterfaceSettingsFragment.m107518Z(interfaceSettingsActivity, ((Boolean) obj2).booleanValue());
            }
        };
        PronunciationPreferences pronunciationPreferences = new PronunciationPreferences(m107521Y(), null);
        InterfacePreferences interfacePreferences = new InterfacePreferences(m107521Y(), null);
        int i4 = 52;
        DefaultConstructorMarker defaultConstructorMarker = null;
        String str = null;
        OldSettingsAdapter.Setting setting = new OldSettingsAdapter.Setting(new AdvancedPreferences(m107521Y(), null).m104868n(), com.kursx.smartbook.shared.R.string.f117555K5, 0, function1, null, str, i4, defaultConstructorMarker);
        SBKey.SETTINGS_LINE settings_line = SBKey.SETTINGS_LINE.f112688c;
        Preferences preferencesM107521Y = m107521Y();
        KeyValue.Companion companion = KeyValue.INSTANCE;
        int i5 = 0;
        ArrayList arrayListH = CollectionsKt.m151036h(setting, new OldSettingsAdapter.Setting(new KeyValue(settings_line, Boolean.valueOf(preferencesM107521Y.m104949j(companion.m104915o()))), com.kursx.smartbook.shared.R.string.f117758g6, i5, function1, 0 == true ? 1 : 0, str, i4, defaultConstructorMarker), new OldSettingsAdapter.Setting(companion.m104921u(), com.kursx.smartbook.shared.R.string.f117775i5, i5, function1, 0 == true ? 1 : 0, str, i4, defaultConstructorMarker), new OldSettingsAdapter.Setting(interfacePreferences.m104871b(), com.kursx.smartbook.shared.R.string.f117748f5, i5, function1, 0 == true ? 1 : 0, str, i4, defaultConstructorMarker), new OldSettingsAdapter.Setting(companion.m104917q(), com.kursx.smartbook.shared.R.string.f117766h5, i5, function1, 0 == true ? 1 : 0, str, i4, defaultConstructorMarker), new OldSettingsAdapter.Setting(m107519V().m108125h(null, null), com.kursx.smartbook.shared.R.string.f117789k1, i5, function1, 0 == true ? 1 : 0, str, i4, defaultConstructorMarker), new OldSettingsAdapter.Setting(interfacePreferences.m104870a(), com.kursx.smartbook.shared.R.string.f117807m1, i5, function1, 0 == true ? 1 : 0, str, i4, defaultConstructorMarker), new OldSettingsAdapter.Setting(companion.m104914n(), com.kursx.smartbook.shared.R.string.f117891v4, i5, function1, 0 == true ? 1 : 0, str, i4, defaultConstructorMarker), new OldSettingsAdapter.Setting(pronunciationPreferences.m104980n(null), com.kursx.smartbook.shared.R.string.f117757g5, i5, function1, 0 == true ? 1 : 0, str, i4, defaultConstructorMarker));
        RecyclerView recyclerView = m107517W().f116059c;
        Preferences preferencesM107521Y2 = m107521Y();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        recyclerView.setAdapter(new OldSettingsAdapter(preferencesM107521Y2, arrayListH, LifecycleOwnerKt.m31350a(viewLifecycleOwner), 0 == true ? 1 : 0, 8, null));
    }
}
