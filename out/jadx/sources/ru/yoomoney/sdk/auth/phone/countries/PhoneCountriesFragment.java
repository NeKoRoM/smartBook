package ru.yoomoney.sdk.auth.phone.countries;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.ViewModel;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.result.ActivityResultCaller;
import com.json.C13467f5;
import com.mbridge.msdk.MBridgeConstans;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.api.model.CountryCallingCode;
import ru.yoomoney.sdk.auth.databinding.AuthPhoneCountriesBinding;
import ru.yoomoney.sdk.auth.phone.countries.adapter.PhoneCountriesAdapter;
import ru.yoomoney.sdk.auth.phone.countries.impl.PhoneCountriesBusinessLogic;
import ru.yoomoney.sdk.auth.phone.countries.impl.PhoneCountriesCommandProcessor;
import ru.yoomoney.sdk.auth.utils.CoreFragmentExtensions;
import ru.yoomoney.sdk.auth.utils.PaddingItemDecoration;
import ru.yoomoney.sdk.gui.widgetV2.dialog.YmBaseBottomSheetDialogFragment;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 52\u00020\u0001:\u00015B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u0010,\u001a\u00020(2\u0006\u0010\u0014\u001a\u00020\u0010H\u0002J\u001a\u0010-\u001a\u00020(2\u0006\u0010.\u001a\u00020\"2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u0010\u00101\u001a\u00020(2\u0006\u00102\u001a\u00020\u001cH\u0002J\u0010\u00103\u001a\u00020(2\u0006\u00104\u001a\u00020\u001aH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR!\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\n\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0015\u0010\u0016R1\u0010\u0018\u001a\u0018\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u0019j\u0002`\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\n\u001a\u0004\b\u001e\u0010\u001f¨\u00066"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/countries/PhoneCountriesFragment;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBaseBottomSheetDialogFragment;", "()V", "_binding", "Lru/yoomoney/sdk/auth/databinding/AuthPhoneCountriesBinding;", "adapter", "Lru/yoomoney/sdk/auth/phone/countries/adapter/PhoneCountriesAdapter;", "getAdapter", "()Lru/yoomoney/sdk/auth/phone/countries/adapter/PhoneCountriesAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "binding", "getBinding", "()Lru/yoomoney/sdk/auth/databinding/AuthPhoneCountriesBinding;", "data", "", "Lru/yoomoney/sdk/auth/api/model/CountryCallingCode;", "getData", "()Ljava/util/List;", "data$delegate", PhoneCountriesFragment.KEY_SELECTED, "getSelected", "()Lru/yoomoney/sdk/auth/api/model/CountryCallingCode;", "selected$delegate", "viewModel", "Lru/yoomoney/sdk/march/RuntimeViewModel;", "Lru/yoomoney/sdk/auth/phone/countries/PhoneCountries$State;", "Lru/yoomoney/sdk/auth/phone/countries/PhoneCountries$Action;", "Lru/yoomoney/sdk/auth/phone/countries/PhoneCountries$Effect;", "Lru/yoomoney/sdk/auth/phone/countries/PhoneCountriesViewModel;", "getViewModel", "()Lru/yoomoney/sdk/march/RuntimeViewModel;", "viewModel$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroyView", "", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "onItemSelect", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "savedInstanceState", "Landroid/os/Bundle;", "showEffect", "effect", "showState", "state", "Companion", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PhoneCountriesFragment extends YmBaseBottomSheetDialogFragment {

    @NotNull
    private static final String KEY_DATA = "data";

    @NotNull
    private static final String KEY_SELECTED = "selected";

    @Nullable
    private AuthPhoneCountriesBinding _binding;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = PhoneCountriesFragment.class.getName();

    /* JADX INFO: renamed from: data$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy data = LazyKt.m150666b(new C26701b());

    /* JADX INFO: renamed from: selected$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy selected = LazyKt.m150666b(new C26705f());

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.m150666b(new C26706g());

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy adapter = LazyKt.m150666b(new C26700a());

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/countries/PhoneCountriesFragment$Companion;", "", "()V", "KEY_DATA", "", "KEY_SELECTED", "TAG", "kotlin.jvm.PlatformType", C13467f5.f100134u, "", "manager", "Landroidx/fragment/app/FragmentManager;", "data", "", "Lru/yoomoney/sdk/auth/api/model/CountryCallingCode;", PhoneCountriesFragment.KEY_SELECTED, "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void show(@NotNull FragmentManager manager, @NotNull List<CountryCallingCode> data, @NotNull CountryCallingCode selected) {
            Intrinsics.m151744j(manager, "manager");
            Intrinsics.m151744j(data, "data");
            Intrinsics.m151744j(selected, "selected");
            Fragment fragmentM31016m0 = manager.m31016m0(PhoneCountriesFragment.TAG);
            PhoneCountriesFragment phoneCountriesFragment = fragmentM31016m0 instanceof PhoneCountriesFragment ? (PhoneCountriesFragment) fragmentM31016m0 : null;
            if (phoneCountriesFragment == null) {
                phoneCountriesFragment = new PhoneCountriesFragment();
            }
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("data", new ArrayList<>(data));
            bundle.putParcelable(PhoneCountriesFragment.KEY_SELECTED, selected);
            phoneCountriesFragment.setArguments(bundle);
            phoneCountriesFragment.show(manager, PhoneCountriesFragment.TAG);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.countries.PhoneCountriesFragment$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C26700a extends Lambda implements Function0<PhoneCountriesAdapter> {
        public C26700a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new PhoneCountriesAdapter(PhoneCountriesFragment.this.getSelected(), new C26707a(PhoneCountriesFragment.this));
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.countries.PhoneCountriesFragment$b */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C26701b extends Lambda implements Function0<List<? extends CountryCallingCode>> {
        public C26701b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ArrayList arrayList;
            ArrayList parcelableArrayList;
            Bundle arguments = PhoneCountriesFragment.this.getArguments();
            if (arguments == null || (parcelableArrayList = arguments.getParcelableArrayList("data")) == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(CollectionsKt.m151055y(parcelableArrayList, 10));
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    arrayList.add((CountryCallingCode) it.next());
                }
            }
            if (arrayList != null) {
                return arrayList;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.countries.PhoneCountriesFragment$c */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class C26702c extends FunctionReferenceImpl implements Function1<PhoneCountries.State, Unit> {
        public C26702c(Object obj) {
            super(1, obj, PhoneCountriesFragment.class, "showState", "showState(Lru/yoomoney/sdk/auth/phone/countries/PhoneCountries$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            PhoneCountries.State p2 = (PhoneCountries.State) obj;
            Intrinsics.m151744j(p2, "p0");
            ((PhoneCountriesFragment) this.receiver).showState(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.countries.PhoneCountriesFragment$d */
    public /* synthetic */ class C26703d extends FunctionReferenceImpl implements Function1<PhoneCountries.Effect, Unit> {
        public C26703d(Object obj) {
            super(1, obj, PhoneCountriesFragment.class, "showEffect", "showEffect(Lru/yoomoney/sdk/auth/phone/countries/PhoneCountries$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            PhoneCountries.Effect p2 = (PhoneCountries.Effect) obj;
            Intrinsics.m151744j(p2, "p0");
            ((PhoneCountriesFragment) this.receiver).showEffect(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.countries.PhoneCountriesFragment$e */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class C26704e extends Lambda implements Function1<Throwable, Unit> {
        public C26704e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.m151744j(it, "it");
            LinearLayout linearLayout = PhoneCountriesFragment.this.getBinding().parent;
            Intrinsics.m151743i(linearLayout, "binding.parent");
            String string = PhoneCountriesFragment.this.getString(C26106R.string.auth_default_error);
            Intrinsics.m151743i(string, "getString(R.string.auth_default_error)");
            CoreFragmentExtensions.noticeError(linearLayout, string);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.countries.PhoneCountriesFragment$f */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C26705f extends Lambda implements Function0<CountryCallingCode> {
        public C26705f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = PhoneCountriesFragment.this.getArguments();
            CountryCallingCode countryCallingCode = arguments != null ? (CountryCallingCode) arguments.getParcelable(PhoneCountriesFragment.KEY_SELECTED) : null;
            return countryCallingCode == null ? (CountryCallingCode) CollectionsKt.m151148u0(PhoneCountriesFragment.this.getData()) : countryCallingCode;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.countries.PhoneCountriesFragment$g */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C26706g extends Lambda implements Function0<RuntimeViewModel<PhoneCountries.State, PhoneCountries.Action, PhoneCountries.Effect>> {
        public C26706g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            PhoneCountriesFragment phoneCountriesFragment = PhoneCountriesFragment.this;
            ViewModel viewModel = CodeKt.m167211g(phoneCountriesFragment, "phoneEnter", TripleBuildersKt.m167276a(new PhoneCountries.State.Content(phoneCountriesFragment.getData())), new PhoneCountriesBusinessLogic(), new C26709b(new PhoneCountriesCommandProcessor())).get((Class<ViewModel>) RuntimeViewModel.class);
            Intrinsics.m151742h(viewModel, "null cannot be cast to non-null type ru.yoomoney.sdk.march.RuntimeViewModel<ru.yoomoney.sdk.auth.phone.countries.PhoneCountries.State, ru.yoomoney.sdk.auth.phone.countries.PhoneCountries.Action, ru.yoomoney.sdk.auth.phone.countries.PhoneCountries.Effect>{ ru.yoomoney.sdk.auth.phone.countries.PhoneCountriesFragmentKt.PhoneCountriesViewModel }");
            return (RuntimeViewModel) viewModel;
        }
    }

    private final PhoneCountriesAdapter getAdapter() {
        return (PhoneCountriesAdapter) this.adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AuthPhoneCountriesBinding getBinding() {
        AuthPhoneCountriesBinding authPhoneCountriesBinding = this._binding;
        Intrinsics.m151741g(authPhoneCountriesBinding);
        return authPhoneCountriesBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<CountryCallingCode> getData() {
        return (List) this.data.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CountryCallingCode getSelected() {
        return (CountryCallingCode) this.selected.getValue();
    }

    private final RuntimeViewModel<PhoneCountries.State, PhoneCountries.Action, PhoneCountries.Effect> getViewModel() {
        return (RuntimeViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onItemSelect(CountryCallingCode selected) {
        getViewModel().m167267j(new PhoneCountries.Action.PhoneCountrySelected(selected));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(PhoneCountries.Effect effect) {
        if (effect instanceof PhoneCountries.Effect.CloseScreen) {
            ActivityResultCaller parentFragment = getParentFragment();
            PhoneCountriesListener phoneCountriesListener = parentFragment instanceof PhoneCountriesListener ? (PhoneCountriesListener) parentFragment : null;
            if (phoneCountriesListener != null) {
                phoneCountriesListener.onCountrySelected(((PhoneCountries.Effect.CloseScreen) effect).getSelected());
            }
            dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showState(PhoneCountries.State state) {
        if (state instanceof PhoneCountries.State.Content) {
            getAdapter().submitList(((PhoneCountries.State.Content) state).getList());
        }
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBaseBottomSheetDialogFragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container) {
        Intrinsics.m151744j(inflater, "inflater");
        this._binding = AuthPhoneCountriesBinding.inflate(inflater, container, false);
        LinearLayout root = getBinding().getRoot();
        Intrinsics.m151743i(root, "binding.root");
        return root;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBaseBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.m151744j(dialog, "dialog");
        super.onDismiss(dialog);
        ActivityResultCaller parentFragment = getParentFragment();
        PhoneCountriesListener phoneCountriesListener = parentFragment instanceof PhoneCountriesListener ? (PhoneCountriesListener) parentFragment : null;
        if (phoneCountriesListener != null) {
            phoneCountriesListener.dismiss();
        }
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getBinding().list.setAdapter(getAdapter());
        RecyclerView recyclerView = getBinding().list;
        int dimensionPixelSize = getResources().getDimensionPixelSize(C26106R.dimen.ym_spaceM);
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext()");
        recyclerView.addItemDecoration(new PaddingItemDecoration(contextRequireContext, dimensionPixelSize, 0, 4, null));
        RuntimeViewModel<PhoneCountries.State, PhoneCountries.Action, PhoneCountries.Effect> viewModel = getViewModel();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
        CodeKt.m167214j(viewModel, viewLifecycleOwner, new C26702c(this), new C26703d(this), new C26704e());
    }
}
