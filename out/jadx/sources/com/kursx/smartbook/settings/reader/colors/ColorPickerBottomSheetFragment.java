package com.kursx.smartbook.settings.reader.colors;

import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.json.C14170v8;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.settings.reader.colors.ColorPickerBottomSheetFragment;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/colors/ColorPickerBottomSheetFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ColorPickerBottomSheetFragment extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/colors/ColorPickerBottomSheetFragment$Companion;", "", "<init>", "()V", "", C14170v8.h.f104159W, "Lcom/kursx/smartbook/settings/reader/colors/ColorPickerBottomSheetFragment;", "a", "(Ljava/lang/String;)Lcom/kursx/smartbook/settings/reader/colors/ColorPickerBottomSheetFragment;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ColorPickerBottomSheetFragment m107601a(String key) {
            Intrinsics.m151744j(key, "key");
            ColorPickerBottomSheetFragment colorPickerBottomSheetFragment = new ColorPickerBottomSheetFragment();
            colorPickerBottomSheetFragment.setArguments(BundleKt.m27422b(TuplesKt.m150704a("COLOR", key)));
            return colorPickerBottomSheetFragment;
        }
    }

    public ColorPickerBottomSheetFragment() {
        super(R.layout.f115419f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final Unit m107600W(ColorPickerBottomSheetFragment colorPickerBottomSheetFragment, View it) {
        Intrinsics.m151744j(it, "it");
        colorPickerBottomSheetFragment.dismiss();
        return Unit.f175455a;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        ViewExtensionsKt.m108799t(view, com.kursx.smartbook.shared.R.id.f117423g, new Function1() { // from class: w0.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorPickerBottomSheetFragment.m107600W(this.f195312b, (View) obj);
            }
        });
        String string = requireArguments().getString("COLOR");
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.m151743i(childFragmentManager, "getChildFragmentManager(...)");
        FragmentTransaction fragmentTransactionM31024q = childFragmentManager.m31024q();
        Intrinsics.m151743i(fragmentTransactionM31024q, "beginTransaction()");
        int i3 = R.id.f115300G;
        ColorsPagerFragment colorsPagerFragment = new ColorsPagerFragment();
        colorsPagerFragment.setArguments(BundleKt.m27422b(TuplesKt.m150704a("TITLE", view.getContext().getString(com.kursx.smartbook.shared.R.string.f117664W6)), TuplesKt.m150704a("KEY", string)));
        Unit unit = Unit.f175455a;
        fragmentTransactionM31024q.m31132b(i3, colorsPagerFragment);
        fragmentTransactionM31024q.mo30758j();
    }
}
