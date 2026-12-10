package com.kursx.smartbook.settings.reader;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.settings.subsettings.SubSettingItem;
import com.kursx.smartbook.settings.subsettings.SubSettingsAdapter;
import com.kursx.smartbook.shared.SBResources;
import com.mbridge.msdk.MBridgeConstans;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/ThemeFragment;", "Lcom/kursx/smartbook/settings/reader/InterfaceSettingsNavigationFragment;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/prefs/Preferences;", "h", "Lcom/kursx/smartbook/prefs/Preferences;", "c0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
public final class ThemeFragment extends Hilt_ThemeFragment {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Preferences prefs;

    public ThemeFragment() {
        super(R.layout.f115427n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public static final Unit m107563d0(ThemeFragment themeFragment, InterfaceSettingsActivity interfaceSettingsActivity) {
        themeFragment.m107569c0().m104931C(SBKey.SETTINGS_TYPEFACE.f112711c, "droid_serif_regular");
        themeFragment.m107569c0().m104931C(SBKey.SETTINGS_TRANSLATION_TYPEFACE.f112709c, "droid_serif_regular");
        SBResources sBResources = SBResources.f117956a;
        Resources resources = themeFragment.getResources();
        Intrinsics.m151743i(resources, "getResources(...)");
        if (sBResources.m108448i(resources)) {
            themeFragment.m107569c0().m104937I(SBKey.NIGHT_BCG.f112620c);
            themeFragment.m107569c0().m104937I(SBKey.NIGHT_IMAGE_BCG.f112626c);
            themeFragment.m107569c0().m104929A(SBKey.NIGHT_BCG_COLOR.f112621c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114211w));
            themeFragment.m107569c0().m104929A(SBKey.NIGHT_TEXT_COLOR.f112630c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114212x));
            themeFragment.m107569c0().m104929A(SBKey.NIGHT_TRANSLATED_TEXT_COLOR.f112631c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114212x));
        } else {
            themeFragment.m107569c0().m104937I(SBKey.IMAGE_BCG.f112605c);
            themeFragment.m107569c0().m104929A(SBKey.BCG_COLOR.f112577c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114211w));
            themeFragment.m107569c0().m104929A(SBKey.TEXT_COLOR.f112725c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114212x));
            themeFragment.m107569c0().m104929A(SBKey.TRANSLATED_TEXT_COLOR.f112727c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114212x));
        }
        themeFragment.m107569c0().m104929A(SBKey.SETTINGS_TEXT_SIZE.f112702c, 15);
        themeFragment.m107569c0().m104929A(SBKey.SETTINGS_TRANSLATION_SIZE.f112707c, 14);
        themeFragment.m107569c0().m104929A(SBKey.SETTINGS_SPACING.f112700c, 5);
        themeFragment.m107569c0().m104932D(SBKey.SETTINGS_LINE.f112688c, false);
        themeFragment.m107569c0().m104963z(KeyValue.INSTANCE.m104917q(), true);
        interfaceSettingsActivity.m107488M0();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public static final Unit m107564e0(ThemeFragment themeFragment, InterfaceSettingsActivity interfaceSettingsActivity) {
        themeFragment.m107569c0().m104937I(SBKey.SETTINGS_TYPEFACE.f112711c);
        themeFragment.m107569c0().m104937I(SBKey.SETTINGS_TRANSLATION_TYPEFACE.f112709c);
        SBResources sBResources = SBResources.f117956a;
        Resources resources = themeFragment.getResources();
        Intrinsics.m151743i(resources, "getResources(...)");
        if (sBResources.m108448i(resources)) {
            themeFragment.m107569c0().m104937I(SBKey.NIGHT_BCG_COLOR.f112621c);
            themeFragment.m107569c0().m104937I(SBKey.NIGHT_TEXT_COLOR.f112630c);
            themeFragment.m107569c0().m104937I(SBKey.NIGHT_TRANSLATED_TEXT_COLOR.f112631c);
            themeFragment.m107569c0().m104937I(SBKey.NIGHT_IMAGE_BCG.f112626c);
            themeFragment.m107569c0().m104937I(SBKey.NIGHT_BUTTONS_COLOR.f112624c);
            themeFragment.m107569c0().m104937I(SBKey.NIGHT_SAVED_COLOR.f112629c);
            themeFragment.m107569c0().m104937I(SBKey.NIGHT_RECOMMENDATIONS_COLOR.f112628c);
        } else {
            themeFragment.m107569c0().m104937I(SBKey.BCG_COLOR.f112577c);
            themeFragment.m107569c0().m104937I(SBKey.TEXT_COLOR.f112725c);
            themeFragment.m107569c0().m104937I(SBKey.TRANSLATED_TEXT_COLOR.f112727c);
            themeFragment.m107569c0().m104937I(SBKey.IMAGE_BCG.f112605c);
            themeFragment.m107569c0().m104937I(SBKey.BCG.f112576c);
            themeFragment.m107569c0().m104937I(SBKey.BUTTONS_COLOR.f112584c);
            themeFragment.m107569c0().m104937I(SBKey.SAVED_COLOR.f112665c);
            themeFragment.m107569c0().m104937I(SBKey.RECOMMENDATIONS_COLOR.f112655c);
        }
        themeFragment.m107569c0().m104937I(SBKey.SETTINGS_TEXT_SIZE.f112702c);
        themeFragment.m107569c0().m104937I(SBKey.SETTINGS_TRANSLATION_SIZE.f112707c);
        themeFragment.m107569c0().m104937I(SBKey.SETTINGS_SPACING.f112700c);
        themeFragment.m107569c0().m104937I(SBKey.SETTINGS_LINE.f112688c);
        themeFragment.m107569c0().m104937I(KeyValue.INSTANCE.m104917q().getCom.ironsource.v8.h.W java.lang.String());
        themeFragment.m107569c0().m104937I(SBKey.SETTINGS_BUTTONS_SIZE.f112682c);
        interfaceSettingsActivity.m107488M0();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public static final Unit m107565f0(ThemeFragment themeFragment, InterfaceSettingsActivity interfaceSettingsActivity) {
        SBResources sBResources = SBResources.f117956a;
        Resources resources = themeFragment.getResources();
        Intrinsics.m151743i(resources, "getResources(...)");
        if (sBResources.m108448i(resources)) {
            themeFragment.m107569c0().m104937I(SBKey.NIGHT_IMAGE_BCG.f112626c);
            themeFragment.m107569c0().m104931C(SBKey.SETTINGS_TRANSLATION_TYPEFACE.f112709c, "nunito");
            themeFragment.m107569c0().m104929A(SBKey.NIGHT_BCG_COLOR.f112621c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114191c));
            themeFragment.m107569c0().m104929A(SBKey.NIGHT_TEXT_COLOR.f112630c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114195g));
            themeFragment.m107569c0().m104929A(SBKey.NIGHT_TRANSLATED_TEXT_COLOR.f112631c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114196h));
            themeFragment.m107569c0().m104929A(SBKey.NIGHT_BUTTONS_COLOR.f112624c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114192d));
            themeFragment.m107569c0().m104929A(SBKey.NIGHT_RECOMMENDATIONS_COLOR.f112628c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114193e));
            themeFragment.m107569c0().m104929A(SBKey.NIGHT_SAVED_COLOR.f112629c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114194f));
        } else {
            themeFragment.m107569c0().m104937I(SBKey.IMAGE_BCG.f112605c);
            themeFragment.m107569c0().m104937I(SBKey.BCG.f112576c);
            themeFragment.m107569c0().m104931C(SBKey.SETTINGS_TYPEFACE.f112711c, "nunito");
            themeFragment.m107569c0().m104929A(SBKey.BCG_COLOR.f112577c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114191c));
            themeFragment.m107569c0().m104929A(SBKey.TEXT_COLOR.f112725c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114195g));
            themeFragment.m107569c0().m104929A(SBKey.TRANSLATED_TEXT_COLOR.f112727c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114196h));
            themeFragment.m107569c0().m104929A(SBKey.BUTTONS_COLOR.f112584c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114192d));
            themeFragment.m107569c0().m104929A(SBKey.RECOMMENDATIONS_COLOR.f112655c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114193e));
            themeFragment.m107569c0().m104929A(SBKey.SAVED_COLOR.f112665c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114194f));
        }
        themeFragment.m107569c0().m104937I(SBKey.SETTINGS_LINE.f112688c);
        interfaceSettingsActivity.m107488M0();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public static final Unit m107566g0(ThemeFragment themeFragment, InterfaceSettingsActivity interfaceSettingsActivity) {
        themeFragment.m107569c0().m104937I(SBKey.BCG.f112576c);
        themeFragment.m107569c0().m104937I(SBKey.NIGHT_BCG.f112620c);
        themeFragment.m107569c0().m104937I(SBKey.NIGHT_IMAGE_BCG.f112626c);
        themeFragment.m107569c0().m104929A(SBKey.NIGHT_BCG_COLOR.f112621c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114197i));
        themeFragment.m107569c0().m104929A(SBKey.NIGHT_TEXT_COLOR.f112630c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114202n));
        themeFragment.m107569c0().m104929A(SBKey.NIGHT_TRANSLATED_TEXT_COLOR.f112631c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114202n));
        themeFragment.m107569c0().m104929A(SBKey.NIGHT_BUTTONS_COLOR.f112624c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114202n));
        interfaceSettingsActivity.m107488M0();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public static final Unit m107567h0(ThemeFragment themeFragment, InterfaceSettingsActivity interfaceSettingsActivity) {
        themeFragment.m107569c0().m104937I(SBKey.BCG.f112576c);
        themeFragment.m107569c0().m104937I(SBKey.NIGHT_BCG.f112620c);
        themeFragment.m107569c0().m104937I(SBKey.NIGHT_IMAGE_BCG.f112626c);
        themeFragment.m107569c0().m104929A(SBKey.NIGHT_BCG_COLOR.f112621c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114186K));
        themeFragment.m107569c0().m104929A(SBKey.NIGHT_TEXT_COLOR.f112630c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114187L));
        themeFragment.m107569c0().m104929A(SBKey.NIGHT_TRANSLATED_TEXT_COLOR.f112631c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114187L));
        themeFragment.m107569c0().m104929A(SBKey.NIGHT_BUTTONS_COLOR.f112624c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114187L));
        interfaceSettingsActivity.m107488M0();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public static final Unit m107568i0(ThemeFragment themeFragment, InterfaceSettingsActivity interfaceSettingsActivity) {
        themeFragment.m107569c0().m104937I(SBKey.BCG.f112576c);
        themeFragment.m107569c0().m104937I(SBKey.IMAGE_BCG.f112605c);
        themeFragment.m107569c0().m104929A(SBKey.BCG_COLOR.f112577c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114178C));
        themeFragment.m107569c0().m104929A(SBKey.TEXT_COLOR.f112725c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114179D));
        themeFragment.m107569c0().m104929A(SBKey.TRANSLATED_TEXT_COLOR.f112727c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114179D));
        themeFragment.m107569c0().m104929A(SBKey.BUTTONS_COLOR.f112584c, ContextCompat.getColor(themeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114179D));
        interfaceSettingsActivity.m107488M0();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: c0 */
    public final Preferences m107569c0() {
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
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.kursx.smartbook.settings.reader.InterfaceSettingsActivity");
        final InterfaceSettingsActivity interfaceSettingsActivity = (InterfaceSettingsActivity) fragmentActivityRequireActivity;
        View viewFindViewById = view.findViewById(R.id.f115306J);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        String string = getString(com.kursx.smartbook.shared.R.string.f117518G4);
        Intrinsics.m151743i(string, "getString(...)");
        SubSettingItem subSettingItem = new SubSettingItem(string, new Function0() { // from class: com.kursx.smartbook.settings.reader.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ThemeFragment.m107563d0(this.f116604b, interfaceSettingsActivity);
            }
        });
        String string2 = getString(com.kursx.smartbook.shared.R.string.f117796l);
        Intrinsics.m151743i(string2, "getString(...)");
        SubSettingItem subSettingItem2 = new SubSettingItem(string2, new Function0() { // from class: com.kursx.smartbook.settings.reader.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ThemeFragment.m107564e0(this.f116606b, interfaceSettingsActivity);
            }
        });
        String string3 = getString(com.kursx.smartbook.shared.R.string.f117913y);
        Intrinsics.m151743i(string3, "getString(...)");
        ArrayList arrayListH = CollectionsKt.m151036h(subSettingItem, subSettingItem2, new SubSettingItem(string3, new Function0() { // from class: com.kursx.smartbook.settings.reader.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ThemeFragment.m107565f0(this.f116608b, interfaceSettingsActivity);
            }
        }));
        SBResources sBResources = SBResources.f117956a;
        Resources resources = getResources();
        Intrinsics.m151743i(resources, "getResources(...)");
        if (sBResources.m108448i(resources)) {
            String string4 = getString(com.kursx.smartbook.shared.R.string.f117770i0);
            Intrinsics.m151743i(string4, "getString(...)");
            arrayListH.add(new SubSettingItem(string4, new Function0() { // from class: com.kursx.smartbook.settings.reader.q
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ThemeFragment.m107566g0(this.f116610b, interfaceSettingsActivity);
                }
            }));
            String string5 = getString(com.kursx.smartbook.shared.R.string.f117539I7);
            Intrinsics.m151743i(string5, "getString(...)");
            arrayListH.add(new SubSettingItem(string5, new Function0() { // from class: com.kursx.smartbook.settings.reader.r
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ThemeFragment.m107567h0(this.f116612b, interfaceSettingsActivity);
                }
            }));
        } else {
            String string6 = getString(com.kursx.smartbook.shared.R.string.f117710b6);
            Intrinsics.m151743i(string6, "getString(...)");
            arrayListH.add(new SubSettingItem(string6, new Function0() { // from class: com.kursx.smartbook.settings.reader.s
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ThemeFragment.m107568i0(this.f116614b, interfaceSettingsActivity);
                }
            }));
        }
        recyclerView.setAdapter(new SubSettingsAdapter(arrayListH));
    }
}
