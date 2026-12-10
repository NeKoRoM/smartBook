package com.kursx.smartbook.settings.translators.comparing;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.compose.p005ui.platform.ComposeView;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.customview.DialogCustomViewExtKt;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.DisplayManager;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.interfaces.OnItemSelectedListener;
import com.kursx.smartbook.shared.view.DropDown;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u00062²\u0006\f\u0010/\u001a\u00020.8\nX\u008a\u0084\u0002²\u0006\f\u00101\u001a\u0002008\nX\u008a\u0084\u0002"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/comparing/ComparingFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "c0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroidx/compose/ui/platform/ComposeView;", "b0", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroidx/compose/ui/platform/ComposeView;", "Lcom/kursx/smartbook/shared/LanguageStorage;", "h", "Lcom/kursx/smartbook/shared/LanguageStorage;", "Z", "()Lcom/kursx/smartbook/shared/LanguageStorage;", "setLanguageStorage", "(Lcom/kursx/smartbook/shared/LanguageStorage;)V", "languageStorage", "Lcom/kursx/smartbook/settings/translators/comparing/ComparingViewModel$Factory;", "i", "Lcom/kursx/smartbook/settings/translators/comparing/ComparingViewModel$Factory;", "Y", "()Lcom/kursx/smartbook/settings/translators/comparing/ComparingViewModel$Factory;", "setFactory", "(Lcom/kursx/smartbook/settings/translators/comparing/ComparingViewModel$Factory;)V", "factory", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "j", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "X", "()Lcom/kursx/smartbook/shared/AnalyticsImpl;", "setAnalytics", "(Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "analytics", "Lcom/kursx/smartbook/settings/translators/comparing/ComparingViewModel;", CampaignEx.JSON_KEY_AD_K, "Lkotlin/Lazy;", "a0", "()Lcom/kursx/smartbook/settings/translators/comparing/ComparingViewModel;", "viewModel", "Lcom/kursx/smartbook/settings/translators/comparing/ComparingState;", "state", "", "language", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class ComparingFragment extends Hilt_ComparingFragment {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public LanguageStorage languageStorage;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public ComparingViewModel.Factory factory;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public AnalyticsImpl analytics;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.settings.translators.comparing.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ComparingFragment.m107803d0(this.f116779b);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public final ComparingViewModel m107801a0() {
        return (ComparingViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: c0 */
    public final Object m107802c0(Continuation continuation) {
        ComparingFragment$showDropDown$1 comparingFragment$showDropDown$1;
        TextView name;
        ComparingFragment comparingFragment;
        DropDown dropDown;
        MaterialDialog materialDialog;
        final ComparingFragment comparingFragment2;
        DropDown dropDown2;
        if (continuation instanceof ComparingFragment$showDropDown$1) {
            comparingFragment$showDropDown$1 = (ComparingFragment$showDropDown$1) continuation;
            int i3 = comparingFragment$showDropDown$1.f116705q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                comparingFragment$showDropDown$1.f116705q = i3 - Integer.MIN_VALUE;
            } else {
                comparingFragment$showDropDown$1 = new ComparingFragment$showDropDown$1(this, continuation);
            }
        } else {
            comparingFragment$showDropDown$1 = new ComparingFragment$showDropDown$1(this, continuation);
        }
        Object obj = comparingFragment$showDropDown$1.f116703o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = comparingFragment$showDropDown$1.f116705q;
        if (i4 != 0) {
            if (i4 == 1) {
                name = (TextView) comparingFragment$showDropDown$1.f116702n;
                dropDown = (DropDown) comparingFragment$showDropDown$1.f116701m;
                comparingFragment = (ComparingFragment) comparingFragment$showDropDown$1.f116700l;
                ResultKt.m150695b(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                materialDialog = (MaterialDialog) comparingFragment$showDropDown$1.f116702n;
                DropDown dropDown3 = (DropDown) comparingFragment$showDropDown$1.f116701m;
                comparingFragment2 = (ComparingFragment) comparingFragment$showDropDown$1.f116700l;
                ResultKt.m150695b(obj);
                dropDown2 = dropDown3;
            }
            final MaterialDialog materialDialogM43403v = MaterialDialog.m43403v(materialDialog, null, (CharSequence) obj, null, 5, null);
            materialDialogM43403v.show();
            dropDown2.getSpinner().setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.kursx.smartbook.settings.translators.comparing.ComparingFragment$showDropDown$3
                @Override // com.kursx.smartbook.shared.interfaces.OnItemSelectedListener, android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView parent, View view, int position, long id) {
                    Intrinsics.m151744j(parent, "parent");
                    if (Intrinsics.m151739e(this.f116706b.m107801a0().getLanguages().get(position), this.f116706b.m107801a0().getLanguage().getValue())) {
                        return;
                    }
                    this.f116706b.m107801a0().getLanguage().setValue(this.f116706b.m107801a0().getLanguages().get(position));
                    materialDialogM43403v.dismiss();
                }
            });
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        DropDown dropDown4 = new DropDown(contextRequireContext);
        name = dropDown4.getName();
        comparingFragment$showDropDown$1.f116700l = this;
        comparingFragment$showDropDown$1.f116701m = dropDown4;
        comparingFragment$showDropDown$1.f116702n = name;
        comparingFragment$showDropDown$1.f116705q = 1;
        Object objM109983a = StringResKt.m109983a(StringRes.language, new Object[0], comparingFragment$showDropDown$1);
        if (objM109983a == objF) {
            return objF;
        }
        comparingFragment = this;
        dropDown = dropDown4;
        obj = objM109983a;
        name.setText((CharSequence) obj);
        Spinner spinner = dropDown.getSpinner();
        Context contextRequireContext2 = comparingFragment.requireContext();
        int i5 = R.layout.f117453l;
        List languages = comparingFragment.m107801a0().getLanguages();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(languages, 10));
        Iterator it = languages.iterator();
        while (it.hasNext()) {
            arrayList.add(comparingFragment.m107806Z().mo104507a((String) it.next()));
        }
        spinner.setAdapter((SpinnerAdapter) new ArrayAdapter(contextRequireContext2, i5, arrayList));
        dropDown.getSpinner().setSelection(comparingFragment.m107801a0().getLanguages().indexOf(comparingFragment.m107801a0().getLanguage().getValue()));
        int iM108240b = DisplayManager.f117298a.m108240b(16);
        dropDown.setPadding(iM108240b, iM108240b, iM108240b, 0);
        DialogBuilder dialogBuilder = DialogBuilder.f117290a;
        Context contextRequireContext3 = comparingFragment.requireContext();
        Intrinsics.m151743i(contextRequireContext3, "requireContext(...)");
        MaterialDialog materialDialogM43438b = DialogCustomViewExtKt.m43438b(dialogBuilder.m108233d(contextRequireContext3), null, dropDown, false, false, false, false, 61, null);
        comparingFragment$showDropDown$1.f116700l = comparingFragment;
        comparingFragment$showDropDown$1.f116701m = dropDown;
        comparingFragment$showDropDown$1.f116702n = materialDialogM43438b;
        comparingFragment$showDropDown$1.f116705q = 2;
        Object objM109983a2 = StringResKt.m109983a(StringRes.cancel, new Object[0], comparingFragment$showDropDown$1);
        if (objM109983a2 == objF) {
            return objF;
        }
        materialDialog = materialDialogM43438b;
        obj = objM109983a2;
        comparingFragment2 = comparingFragment;
        dropDown2 = dropDown;
        final MaterialDialog materialDialogM43403v2 = MaterialDialog.m43403v(materialDialog, null, (CharSequence) obj, null, 5, null);
        materialDialogM43403v2.show();
        dropDown2.getSpinner().setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.kursx.smartbook.settings.translators.comparing.ComparingFragment$showDropDown$3
            @Override // com.kursx.smartbook.shared.interfaces.OnItemSelectedListener, android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView parent, View view, int position, long id) {
                Intrinsics.m151744j(parent, "parent");
                if (Intrinsics.m151739e(this.f116706b.m107801a0().getLanguages().get(position), this.f116706b.m107801a0().getLanguage().getValue())) {
                    return;
                }
                this.f116706b.m107801a0().getLanguage().setValue(this.f116706b.m107801a0().getLanguages().get(position));
                materialDialogM43403v2.dismiss();
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public static final ComparingViewModel m107803d0(ComparingFragment comparingFragment) {
        return comparingFragment.m107805Y().mo99715a();
    }

    /* JADX INFO: renamed from: X */
    public final AnalyticsImpl m107804X() {
        AnalyticsImpl analyticsImpl = this.analytics;
        if (analyticsImpl != null) {
            return analyticsImpl;
        }
        Intrinsics.m151734B("analytics");
        return null;
    }

    /* JADX INFO: renamed from: Y */
    public final ComparingViewModel.Factory m107805Y() {
        ComparingViewModel.Factory factory = this.factory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("factory");
        return null;
    }

    /* JADX INFO: renamed from: Z */
    public final LanguageStorage m107806Z() {
        LanguageStorage languageStorage = this.languageStorage;
        if (languageStorage != null) {
            return languageStorage;
        }
        Intrinsics.m151734B("languageStorage");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public ComposeView onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m151744j(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        m107804X().mo101015b("ComparingFragment");
        composeView.setContent(ComposableLambdaKt.m16514c(1086864492, true, new ComparingFragment$onCreateView$1$1(this)));
        return composeView;
    }
}
