package com.kursx.smartbook.dictionary.settings;

import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.DatePicker;
import android.widget.LinearLayout;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.kursx.smartbook.dictionary.R;
import com.kursx.smartbook.dictionary.databinding.DialogOrderAndFiltersBinding;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.SharedViewModel;
import com.kursx.smartbook.shared.SynchronizationPossibilities;
import com.kursx.smartbook.shared.extensions.DateExtensionKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.interfaces.OnItemSelectedListener;
import com.kursx.smartbook.shared.view.DropDown;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.hilt.android.AndroidEntryPoint;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J!\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010.\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+\"\u0004\b,\u0010-R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001b\u0010:\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109¨\u0006;"}, m150671d2 = {"Lcom/kursx/smartbook/dictionary/settings/DictionarySettingsFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "", "h0", "Landroid/view/View;", "v", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lcom/kursx/smartbook/db/dao/WordsDao;", "h", "Lcom/kursx/smartbook/db/dao/WordsDao;", "g0", "()Lcom/kursx/smartbook/db/dao/WordsDao;", "setWordsDao", "(Lcom/kursx/smartbook/db/dao/WordsDao;)V", "wordsDao", "Lcom/kursx/smartbook/shared/LanguageStorage;", "i", "Lcom/kursx/smartbook/shared/LanguageStorage;", "getLanguageStorage", "()Lcom/kursx/smartbook/shared/LanguageStorage;", "setLanguageStorage", "(Lcom/kursx/smartbook/shared/LanguageStorage;)V", "languageStorage", "Lcom/kursx/smartbook/dictionary/settings/DictionarySettingsManager;", "j", "Lcom/kursx/smartbook/dictionary/settings/DictionarySettingsManager;", "e0", "()Lcom/kursx/smartbook/dictionary/settings/DictionarySettingsManager;", "setDictionarySettings", "(Lcom/kursx/smartbook/dictionary/settings/DictionarySettingsManager;)V", "dictionarySettings", "Lcom/kursx/smartbook/shared/SynchronizationPossibilities;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/SynchronizationPossibilities;", "()Lcom/kursx/smartbook/shared/SynchronizationPossibilities;", "setSynchronizationPossibilities", "(Lcom/kursx/smartbook/shared/SynchronizationPossibilities;)V", "synchronizationPossibilities", "Lcom/kursx/smartbook/dictionary/databinding/DialogOrderAndFiltersBinding;", "l", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "d0", "()Lcom/kursx/smartbook/dictionary/databinding/DialogOrderAndFiltersBinding;", "binding", "Lcom/kursx/smartbook/shared/SharedViewModel;", "m", "Lkotlin/Lazy;", "f0", "()Lcom/kursx/smartbook/shared/SharedViewModel;", "sharedViewModel", "dictionary_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class DictionarySettingsFragment extends Hilt_DictionarySettingsFragment {

    /* JADX INFO: renamed from: n */
    static final /* synthetic */ KProperty[] f108972n = {Reflection.m151775j(new PropertyReference1Impl(DictionarySettingsFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/dictionary/databinding/DialogOrderAndFiltersBinding;", 0))};

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public WordsDao wordsDao;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public LanguageStorage languageStorage;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public DictionarySettingsManager dictionarySettings;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public SynchronizationPossibilities synchronizationPossibilities;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Lazy sharedViewModel;

    /* JADX INFO: renamed from: com.kursx.smartbook.dictionary.settings.DictionarySettingsFragment$onViewCreated$4 */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.dictionary.settings.DictionarySettingsFragment$onViewCreated$4", m151441f = "DictionarySettingsFragment.kt", m151442l = {98}, m151443m = "invokeSuspend")
    static final class C146554 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f108984l;

        C146554(Continuation continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public static final void m102425k(final Ref.ObjectRef objectRef, final DictionarySettingsFragment dictionarySettingsFragment, View view) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(DateExtensionKt.m108724b((String) objectRef.f175969b));
            new DatePickerDialog(dictionarySettingsFragment.requireContext(), new DatePickerDialog.OnDateSetListener() { // from class: com.kursx.smartbook.dictionary.settings.h
                @Override // android.app.DatePickerDialog.OnDateSetListener
                public final void onDateSet(DatePicker datePicker, int i3, int i4, int i5) throws ParseException {
                    DictionarySettingsFragment.C146554.m102426o(objectRef, dictionarySettingsFragment, datePicker, i3, i4, i5);
                }
            }, calendar.get(1), calendar.get(2), calendar.get(5)).show();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public static final void m102426o(Ref.ObjectRef objectRef, DictionarySettingsFragment dictionarySettingsFragment, DatePicker datePicker, int i3, int i4, int i5) throws ParseException {
            objectRef.f175969b = DateExtensionKt.m108725c(i3, i4 + 1, i5);
            dictionarySettingsFragment.m102412e0().m102443g((String) objectRef.f175969b);
            TextView textView = dictionarySettingsFragment.m102407d0().f108815d;
            DateTime dateTime = DateTime.f117260a;
            Date dateM108210k = dateTime.m108210k((String) objectRef.f175969b);
            Intrinsics.m151743i(dateM108210k, "parse(...)");
            textView.setText(dateTime.m108202b(dateM108210k));
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DictionarySettingsFragment.this.new C146554(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C146554) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws ParseException {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f108984l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                WordsDao wordsDaoM102413g0 = DictionarySettingsFragment.this.m102413g0();
                this.f108984l = 1;
                obj = wordsDaoM102413g0.mo101483j(this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            String str = (String) obj;
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            String dateFrom = DictionarySettingsFragment.this.m102412e0().getSortAndFilters().getDateFrom();
            if (dateFrom != null) {
                str = dateFrom;
            }
            objectRef.f175969b = str;
            TextView textView = DictionarySettingsFragment.this.m102407d0().f108815d;
            DateTime dateTime = DateTime.f117260a;
            Date dateM108210k = dateTime.m108210k((String) objectRef.f175969b);
            Intrinsics.m151743i(dateM108210k, "parse(...)");
            textView.setText(dateTime.m108202b(dateM108210k));
            TextView textView2 = DictionarySettingsFragment.this.m102407d0().f108815d;
            final DictionarySettingsFragment dictionarySettingsFragment = DictionarySettingsFragment.this;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.dictionary.settings.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DictionarySettingsFragment.C146554.m102425k(objectRef, dictionarySettingsFragment, view);
                }
            });
            return Unit.f175455a;
        }
    }

    public DictionarySettingsFragment() {
        super(R.layout.f108679b);
        this.binding = FragmentViewBindings.m42712e(this, new Function1<DictionarySettingsFragment, DialogOrderAndFiltersBinding>() { // from class: com.kursx.smartbook.dictionary.settings.DictionarySettingsFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return DialogOrderAndFiltersBinding.m102309a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
        final Function0 function0 = null;
        this.sharedViewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(SharedViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.dictionary.settings.DictionarySettingsFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.m151743i(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.dictionary.settings.DictionarySettingsFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                if (function1 != null && (creationExtras = (CreationExtras) function1.invoke()) != null) {
                    return creationExtras;
                }
                CreationExtras defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.m151743i(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.dictionary.settings.DictionarySettingsFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = this.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.m151743i(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public final DialogOrderAndFiltersBinding m102407d0() {
        return (DialogOrderAndFiltersBinding) this.binding.getValue(this, f108972n[0]);
    }

    /* JADX INFO: renamed from: f0 */
    private final SharedViewModel m102408f0() {
        return (SharedViewModel) this.sharedViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public final void m102409h0() {
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new DictionarySettingsFragment$initRecycler$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public static final void m102410i0(DictionarySettingsFragment dictionarySettingsFragment, View view) {
        dictionarySettingsFragment.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public static final void m102411j0(DictionarySettingsFragment dictionarySettingsFragment, View view) {
        dictionarySettingsFragment.m102412e0().m102437a();
        dictionarySettingsFragment.m102407d0().f108817f.getSpinner().setSelection(dictionarySettingsFragment.m102412e0().getSortAndFilters().getOrder());
        dictionarySettingsFragment.m102409h0();
    }

    /* JADX INFO: renamed from: e0 */
    public final DictionarySettingsManager m102412e0() {
        DictionarySettingsManager dictionarySettingsManager = this.dictionarySettings;
        if (dictionarySettingsManager != null) {
            return dictionarySettingsManager;
        }
        Intrinsics.m151734B("dictionarySettings");
        return null;
    }

    /* JADX INFO: renamed from: g0 */
    public final WordsDao m102413g0() {
        WordsDao wordsDao = this.wordsDao;
        if (wordsDao != null) {
            return wordsDao;
        }
        Intrinsics.m151734B("wordsDao");
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final SynchronizationPossibilities m102414k() {
        SynchronizationPossibilities synchronizationPossibilities = this.synchronizationPossibilities;
        if (synchronizationPossibilities != null) {
            return synchronizationPossibilities;
        }
        Intrinsics.m151734B("synchronizationPossibilities");
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.m151744j(dialog, "dialog");
        super.onDismiss(dialog);
        m102408f0().m108452h();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View v2, Bundle savedInstanceState) {
        Intrinsics.m151744j(v2, "v");
        if (m102414k().getSearch()) {
            DropDown dropDown = m102407d0().f108817f;
            Intrinsics.m151743i(dropDown, "dropDown");
            ViewExtensionsKt.m108797r(dropDown);
        } else {
            DropDown dropDown2 = m102407d0().f108817f;
            Intrinsics.m151743i(dropDown2, "dropDown");
            ViewExtensionsKt.m108795p(dropDown2);
        }
        m102407d0().f108817f.getSpinner().setAdapter((SpinnerAdapter) new ArrayAdapter(requireContext(), com.kursx.smartbook.shared.R.layout.f117454m, getResources().getStringArray(com.kursx.smartbook.shared.R.array.f117414c)));
        m102407d0().f108817f.getSpinner().setSelection(m102412e0().getSortAndFilters().getOrder());
        m102407d0().f108817f.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.kursx.smartbook.dictionary.settings.DictionarySettingsFragment.onViewCreated.1
            @Override // com.kursx.smartbook.shared.interfaces.OnItemSelectedListener, android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView parent, View view, int position, long id) {
                Intrinsics.m151744j(parent, "parent");
                DictionarySettingsFragment.this.m102412e0().m102447k(position);
            }
        });
        new StaggeredGridLayoutManager(2, 1);
        m102407d0().f108818g.setLayoutManager(new LinearLayoutManager(requireContext()));
        m102407d0().f108813b.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.dictionary.settings.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DictionarySettingsFragment.m102410i0(this.f109005b, view);
            }
        });
        m102407d0().f108814c.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.dictionary.settings.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DictionarySettingsFragment.m102411j0(this.f109006b, view);
            }
        });
        if (m102414k().getDate()) {
            LinearLayout dateLayout = m102407d0().f108816e;
            Intrinsics.m151743i(dateLayout, "dateLayout");
            ViewExtensionsKt.m108797r(dateLayout);
            BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new C146554(null), 3, null);
        }
        m102409h0();
    }
}
