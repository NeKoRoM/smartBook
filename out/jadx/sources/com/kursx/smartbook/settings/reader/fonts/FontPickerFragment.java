package com.kursx.smartbook.settings.reader.fonts;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.common.files.FileChooserContract;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.settings.databinding.FragmentFontPickerBinding;
import com.kursx.smartbook.settings.fonts.Fonts;
import com.kursx.smartbook.settings.reader.InterfaceSettingsActivity;
import com.kursx.smartbook.shared.extensions.FragmentExtensionsKt;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 62\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\"\u00105\u001a\u0010\u0012\f\u0012\n 2*\u0004\u0018\u00010\b0\b018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00068"}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/fonts/FontPickerFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/View;", "v", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/prefs/Preferences;", "h", "Lcom/kursx/smartbook/prefs/Preferences;", "c0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/settings/fonts/Fonts;", "i", "Lcom/kursx/smartbook/settings/fonts/Fonts;", "b0", "()Lcom/kursx/smartbook/settings/fonts/Fonts;", "setFonts", "(Lcom/kursx/smartbook/settings/fonts/Fonts;)V", "fonts", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "j", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "a0", "()Lcom/kursx/smartbook/common/files/DirectoriesManager;", "setDirectoriesManager", "(Lcom/kursx/smartbook/common/files/DirectoriesManager;)V", "directoriesManager", "Lcom/kursx/smartbook/settings/databinding/FragmentFontPickerBinding;", CampaignEx.JSON_KEY_AD_K, "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "d0", "()Lcom/kursx/smartbook/settings/databinding/FragmentFontPickerBinding;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/kursx/smartbook/prefs/SBKey;", "l", "Lcom/kursx/smartbook/prefs/SBKey;", C14170v8.h.f104159W, "Lcom/kursx/smartbook/settings/reader/fonts/FontsAdapter;", "m", "Lcom/kursx/smartbook/settings/reader/fonts/FontsAdapter;", "adapter", "Landroidx/activity/result/ActivityResultLauncher;", "kotlin.jvm.PlatformType", C13832nb.f102296q, "Landroidx/activity/result/ActivityResultLauncher;", "fontChooser", "o", "Companion", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class FontPickerFragment extends Hilt_FontPickerFragment {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Fonts fonts;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public DirectoriesManager directoriesManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final ViewBindingProperty view;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private SBKey key;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private FontsAdapter adapter;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final ActivityResultLauncher fontChooser;

    /* JADX INFO: renamed from: p */
    static final /* synthetic */ KProperty[] f116533p = {Reflection.m151775j(new PropertyReference1Impl(FontPickerFragment.class, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "getView()Lcom/kursx/smartbook/settings/databinding/FragmentFontPickerBinding;", 0))};

    /* JADX INFO: renamed from: q */
    public static final int f116534q = 8;

    public FontPickerFragment() {
        super(R.layout.f115423j);
        this.view = FragmentViewBindings.m42712e(this, new Function1<FontPickerFragment, FragmentFontPickerBinding>() { // from class: com.kursx.smartbook.settings.reader.fonts.FontPickerFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentFontPickerBinding.m107206a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(new FileChooserContract("*/*"), new ActivityResultCallback() { // from class: com.kursx.smartbook.settings.reader.fonts.a
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                FontPickerFragment.m107674Y(this.f116583b, (Uri) obj);
            }
        });
        Intrinsics.m151743i(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.fontChooser = activityResultLauncherRegisterForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public static final void m107674Y(final FontPickerFragment fontPickerFragment, Uri uri) {
        if (uri != null) {
            FragmentExtensionsKt.m108743a(fontPickerFragment, new FontPickerFragment$fontChooser$1$1(uri, fontPickerFragment, null), new Function1() { // from class: com.kursx.smartbook.settings.reader.fonts.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FontPickerFragment.m107675Z(this.f116586b, (Result) obj);
                }
            }, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public static final Unit m107675Z(FontPickerFragment fontPickerFragment, Result result) {
        Object value = result.getValue();
        if (Result.m150691i(value)) {
            File file = (File) value;
            FontsAdapter fontsAdapter = fontPickerFragment.adapter;
            if (fontsAdapter == null) {
                Intrinsics.m151734B("adapter");
                fontsAdapter = null;
            }
            String name = file.getName();
            Intrinsics.m151743i(name, "getName(...)");
            fontsAdapter.m107697l(name);
            FragmentActivity fragmentActivityRequireActivity = fontPickerFragment.requireActivity();
            Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.kursx.smartbook.settings.reader.InterfaceSettingsActivity");
            ((InterfaceSettingsActivity) fragmentActivityRequireActivity).m107488M0();
        }
        Throwable thM150688e = Result.m150688e(value);
        if (thM150688e != null) {
            if (thM150688e instanceof IllegalArgumentException) {
                Context contextRequireContext = fontPickerFragment.requireContext();
                Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
                String message = thM150688e.getMessage();
                if (message == null) {
                    message = fontPickerFragment.getString(com.kursx.smartbook.shared.R.string.f117566L7);
                    Intrinsics.m151743i(message, "getString(...)");
                }
                ContextExtensionsKt.m101034f(contextRequireContext, message, 0, 2, null);
            } else {
                Context contextRequireContext2 = fontPickerFragment.requireContext();
                Intrinsics.m151743i(contextRequireContext2, "requireContext(...)");
                ContextExtensionsKt.m101033e(contextRequireContext2, com.kursx.smartbook.shared.R.string.f117566L7, 0, 2, null);
            }
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: d0 */
    private final FragmentFontPickerBinding m107676d0() {
        return (FragmentFontPickerBinding) this.view.getValue(this, f116533p[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public static final Unit m107677e0(FontPickerFragment fontPickerFragment) {
        FragmentActivity fragmentActivityRequireActivity = fontPickerFragment.requireActivity();
        Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.kursx.smartbook.settings.reader.InterfaceSettingsActivity");
        ((InterfaceSettingsActivity) fragmentActivityRequireActivity).m107488M0();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public static final void m107678f0(FontPickerFragment fontPickerFragment, View view) {
        try {
            fontPickerFragment.fontChooser.m420a(Unit.f175455a);
        } catch (ActivityNotFoundException unused) {
            Context contextRequireContext = fontPickerFragment.requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
            ContextExtensionsKt.m101033e(contextRequireContext, com.kursx.smartbook.shared.R.string.f117676Y0, 0, 2, null);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final DirectoriesManager m107679a0() {
        DirectoriesManager directoriesManager = this.directoriesManager;
        if (directoriesManager != null) {
            return directoriesManager;
        }
        Intrinsics.m151734B("directoriesManager");
        return null;
    }

    /* JADX INFO: renamed from: b0 */
    public final Fonts m107680b0() {
        Fonts fonts = this.fonts;
        if (fonts != null) {
            return fonts;
        }
        Intrinsics.m151734B("fonts");
        return null;
    }

    /* JADX INFO: renamed from: c0 */
    public final Preferences m107681c0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View v2, Bundle savedInstanceState) {
        SBKey sBKey;
        Intrinsics.m151744j(v2, "v");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.kursx.smartbook.settings.reader.InterfaceSettingsActivity");
        ((InterfaceSettingsActivity) fragmentActivityRequireActivity).m107490v0(requireArguments().getString("TITLE"));
        String string = requireArguments().getString("KEY");
        Intrinsics.m151741g(string);
        FontsAdapter fontsAdapter = null;
        this.key = new SBKey(string, null, 2, null);
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        Fonts fontsM107680b0 = m107680b0();
        Preferences preferencesM107681c0 = m107681c0();
        SBKey sBKey2 = this.key;
        if (sBKey2 == null) {
            Intrinsics.m151734B(C14170v8.h.f104159W);
            sBKey = null;
        } else {
            sBKey = sBKey2;
        }
        this.adapter = new FontsAdapter(contextRequireContext, fontsM107680b0, preferencesM107681c0, sBKey, m107679a0(), new Function0() { // from class: com.kursx.smartbook.settings.reader.fonts.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FontPickerFragment.m107677e0(this.f116584b);
            }
        });
        RecyclerView recyclerView = m107676d0().f116048c;
        FontsAdapter fontsAdapter2 = this.adapter;
        if (fontsAdapter2 == null) {
            Intrinsics.m151734B("adapter");
        } else {
            fontsAdapter = fontsAdapter2;
        }
        recyclerView.setAdapter(fontsAdapter);
        m107676d0().f116048c.setLayoutManager(new GridLayoutManager(requireContext(), 2));
        m107676d0().f116047b.setText(getString(com.kursx.smartbook.shared.R.string.f117852r1) + " (ttf)");
        m107676d0().f116047b.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.settings.reader.fonts.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FontPickerFragment.m107678f0(this.f116585b, view);
            }
        });
    }
}
