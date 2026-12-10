package com.kursx.smartbook.settings.reader.colors;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.settings.databinding.FragmentColorIdBinding;
import com.kursx.smartbook.settings.reader.InterfaceSettingsActivity;
import com.kursx.smartbook.settings.reader.colors.ColorIdFragment;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.mbridge.msdk.MBridgeConstans;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/colors/ColorIdFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/settings/reader/colors/ColorPicker;", "h", "Lcom/kursx/smartbook/settings/reader/colors/ColorPicker;", "W", "()Lcom/kursx/smartbook/settings/reader/colors/ColorPicker;", "setColorPicker", "(Lcom/kursx/smartbook/settings/reader/colors/ColorPicker;)V", "colorPicker", "Lcom/kursx/smartbook/shared/preferences/Colors;", "i", "Lcom/kursx/smartbook/shared/preferences/Colors;", "getColors", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "setColors", "(Lcom/kursx/smartbook/shared/preferences/Colors;)V", "colors", "Lcom/kursx/smartbook/settings/databinding/FragmentColorIdBinding;", "j", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "V", "()Lcom/kursx/smartbook/settings/databinding/FragmentColorIdBinding;", "binding", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class ColorIdFragment extends Hilt_ColorIdFragment {

    /* JADX INFO: renamed from: k */
    static final /* synthetic */ KProperty[] f116471k = {Reflection.m151775j(new PropertyReference1Impl(ColorIdFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/settings/databinding/FragmentColorIdBinding;", 0))};

    /* JADX INFO: renamed from: l */
    public static final int f116472l = 8;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public ColorPicker colorPicker;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Colors colors;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    public ColorIdFragment() {
        super(R.layout.f115417d);
        this.binding = FragmentViewBindings.m42712e(this, new Function1<ColorIdFragment, FragmentColorIdBinding>() { // from class: com.kursx.smartbook.settings.reader.colors.ColorIdFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentColorIdBinding.m107197a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
    }

    /* JADX INFO: renamed from: V */
    private final FragmentColorIdBinding m107587V() {
        return (FragmentColorIdBinding) this.binding.getValue(this, f116471k[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static final Unit m107588X(ColorIdFragment colorIdFragment, int i3) {
        int i4 = i3 & 16777215;
        String str = String.format("%06X", Arrays.copyOf(new Object[]{Integer.valueOf(i4)}, 1));
        Intrinsics.m151743i(str, "format(...)");
        if (!Intrinsics.m151739e(str, colorIdFragment.m107587V().f116031b.getText().toString())) {
            EditText editText = colorIdFragment.m107587V().f116031b;
            String str2 = String.format("%06X", Arrays.copyOf(new Object[]{Integer.valueOf(i4)}, 1));
            Intrinsics.m151743i(str2, "format(...)");
            editText.setText(str2);
            int selectionStart = colorIdFragment.m107587V().f116031b.getSelectionStart();
            EditText edit = colorIdFragment.m107587V().f116031b;
            Intrinsics.m151743i(edit, "edit");
            if (selectionStart < ViewExtensionsKt.m108775H(edit).length()) {
                colorIdFragment.m107587V().f116031b.setSelection(selectionStart);
            }
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: W */
    public final ColorPicker m107589W() {
        ColorPicker colorPicker = this.colorPicker;
        if (colorPicker != null) {
            return colorPicker;
        }
        Intrinsics.m151734B("colorPicker");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        final String string = requireArguments().getString("KEY");
        if (string == null) {
            return;
        }
        m107589W().m107593a(new Function1() { // from class: w0.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorIdFragment.m107588X(this.f195311b, ((Integer) obj).intValue());
            }
        });
        EditText editText = m107587V().f116031b;
        String str = String.format("%06X", Arrays.copyOf(new Object[]{Integer.valueOf(m107589W().getColor() & 16777215)}, 1));
        Intrinsics.m151743i(str, "format(...)");
        editText.setText(str);
        EditText edit = m107587V().f116031b;
        Intrinsics.m151743i(edit, "edit");
        edit.addTextChangedListener(new TextWatcher() { // from class: com.kursx.smartbook.settings.reader.colors.ColorIdFragment$onViewCreated$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                Object objM150685b;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM150685b = Result.m150685b(Integer.valueOf(Color.parseColor("#" + ((Object) s2))));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM150685b = Result.m150685b(ResultKt.m150694a(th));
                }
                if (Result.m150690g(objM150685b)) {
                    objM150685b = null;
                }
                Integer num = (Integer) objM150685b;
                if (num != null) {
                    int iIntValue = num.intValue();
                    this.f116476b.m107589W().m107598f(iIntValue);
                    FragmentActivity fragmentActivityRequireActivity = this.f116476b.requireActivity();
                    InterfaceSettingsActivity interfaceSettingsActivity = fragmentActivityRequireActivity instanceof InterfaceSettingsActivity ? (InterfaceSettingsActivity) fragmentActivityRequireActivity : null;
                    if (interfaceSettingsActivity != null) {
                        this.f116476b.m107589W().m107596d(interfaceSettingsActivity, string, iIntValue);
                    }
                    this.f116476b.requireActivity().getSupportFragmentManager().m30962H1("COLOR", BundleKt.m27422b(TuplesKt.m150704a("COLOR", num)));
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
    }
}
