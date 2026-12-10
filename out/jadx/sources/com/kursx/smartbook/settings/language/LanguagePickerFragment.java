package com.kursx.smartbook.settings.language;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.compose.p005ui.platform.ComposeView;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.kursx.smartbook.common.Constants;
import com.kursx.smartbook.p225ui.picker.language.LanguagePickerState;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.LanguageStorage;
import dagger.hilt.android.AndroidEntryPoint;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR!\u0010'\u001a\b\u0012\u0004\u0012\u00020\"0!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006(²\u0006\f\u0010'\u001a\u00020\"8\nX\u008a\u0084\u0002"}, m150671d2 = {"Lcom/kursx/smartbook/settings/language/LanguagePickerFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "", "a0", "()Ljava/util/List;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroidx/compose/ui/platform/ComposeView;", "b0", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroidx/compose/ui/platform/ComposeView;", "Lcom/kursx/smartbook/shared/LanguageStorage;", "h", "Lcom/kursx/smartbook/shared/LanguageStorage;", "X", "()Lcom/kursx/smartbook/shared/LanguageStorage;", "setLanguageStorage", "(Lcom/kursx/smartbook/shared/LanguageStorage;)V", "languageStorage", "Lcom/kursx/smartbook/prefs/Preferences;", "i", "Lcom/kursx/smartbook/prefs/Preferences;", "Y", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/kursx/smartbook/ui/picker/language/LanguagePickerState;", "j", "Lkotlin/Lazy;", "Z", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "state", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class LanguagePickerFragment extends Hilt_LanguagePickerFragment {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public LanguageStorage languageStorage;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Lazy state = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.settings.language.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LanguagePickerFragment.m107277c0(this.f116211b);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public final MutableStateFlow m107275Z() {
        return (MutableStateFlow) this.state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public final List m107276a0() {
        List listO0 = StringsKt.m157995O0(m107279Y().m104947h(SBKey.LANGUAGE_SELECTION_HISTORY.f112607c, CollectionsKt.m151091E0(CollectionsKt.m151109W0(Constants.f107059a.m101028a()), StringUtils.COMMA, null, null, 0, null, null, 62, null)), new String[]{StringUtils.COMMA}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.m151121g1(arrayList, 5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public static final MutableStateFlow m107277c0(LanguagePickerFragment languagePickerFragment) {
        return StateFlowKt.m159308a(new LanguagePickerState(languagePickerFragment.m107276a0(), languagePickerFragment.m107278X().getKeys()));
    }

    /* JADX INFO: renamed from: X */
    public final LanguageStorage m107278X() {
        LanguageStorage languageStorage = this.languageStorage;
        if (languageStorage != null) {
            return languageStorage;
        }
        Intrinsics.m151734B("languageStorage");
        return null;
    }

    /* JADX INFO: renamed from: Y */
    public final Preferences m107279Y() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public ComposeView onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m151744j(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(ComposableLambdaKt.m16514c(-2103400859, true, new LanguagePickerFragment$onCreateView$1$1(this)));
        return composeView;
    }
}
