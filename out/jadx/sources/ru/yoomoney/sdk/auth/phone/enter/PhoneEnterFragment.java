package ru.yoomoney.sdk.auth.phone.enter;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.p504lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.ViewModelStoreOwner;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.p507navigation.NavController;
import androidx.p507navigation.fragment.FragmentKt;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.threeten.p424bp.OffsetDateTime;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.Config;
import ru.yoomoney.sdk.auth.OauthResult;
import ru.yoomoney.sdk.auth.PhoneIdentifier;
import ru.yoomoney.sdk.auth.PrefilledData;
import ru.yoomoney.sdk.auth.ResultData;
import ru.yoomoney.sdk.auth.about.C26121a;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.api.model.CountryCallingCode;
import ru.yoomoney.sdk.auth.base.BaseFragment;
import ru.yoomoney.sdk.auth.p464ui.AlertDialog;
import ru.yoomoney.sdk.auth.p464ui.ColorScheme;
import ru.yoomoney.sdk.auth.p464ui.PrimaryButtonView;
import ru.yoomoney.sdk.auth.p464ui.SecondaryButtonView;
import ru.yoomoney.sdk.auth.p464ui.TextInputView;
import ru.yoomoney.sdk.auth.phone.countries.PhoneCountriesFragment;
import ru.yoomoney.sdk.auth.phone.countries.PhoneCountriesListener;
import ru.yoomoney.sdk.auth.phone.enter.utils.PhoneNumberInputFilter;
import ru.yoomoney.sdk.auth.phone.enter.utils.PhoneNumberWatcher;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.support.EmailTechnicalSupportDialog;
import ru.yoomoney.sdk.auth.utils.CoreFragmentExtensions;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.auth.utils.StringExtensionsKt;
import ru.yoomoney.sdk.gui.dialog.YmAlertDialog;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.utils.text.SimpleTextWatcher;
import ru.yoomoney.sdk.gui.widget.TopBarDefault;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.gui.widget.text.TextCaption1View;
import ru.yoomoney.sdk.gui.widget.text.TextTitle1View;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\b\u0010N\u001a\u00020OH\u0016J\b\u0010P\u001a\u00020OH\u0002J\u0010\u0010Q\u001a\u00020O2\u0006\u0010R\u001a\u00020$H\u0016J\u0018\u0010S\u001a\u00020O2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020WH\u0016J&\u0010X\u001a\u0004\u0018\u00010Y2\u0006\u0010V\u001a\u00020Z2\b\u0010[\u001a\u0004\u0018\u00010\\2\b\u0010]\u001a\u0004\u0018\u00010^H\u0016J\u0010\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020bH\u0016J\u001a\u0010c\u001a\u00020O2\u0006\u0010d\u001a\u00020Y2\b\u0010]\u001a\u0004\u0018\u00010^H\u0016J \u0010e\u001a\u00020O2\u0006\u0010f\u001a\u00020,2\u0006\u0010g\u001a\u00020,2\u0006\u0010>\u001a\u00020,H\u0002J\u0010\u0010h\u001a\u00020O2\u0006\u0010i\u001a\u00020IH\u0002J\u0010\u0010j\u001a\u00020O2\u0006\u0010k\u001a\u00020GH\u0002R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R)\u0010\"\u001a\u0010\u0012\f\u0012\n %*\u0004\u0018\u00010$0$0#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u001b\u001a\u0004\b&\u0010'R\u000e\u0010)\u001a\u00020*X\u0082.¢\u0006\u0002\n\u0000R\u001d\u0010+\u001a\u0004\u0018\u00010,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u001b\u001a\u0004\b-\u0010.R\u001b\u00100\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010\u001b\u001a\u0004\b1\u0010.R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u001b\u00105\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\u001b\u001a\u0004\b7\u00108R\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u000e\u0010>\u001a\u00020?X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010@\u001a\u00020A8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bD\u0010\u001b\u001a\u0004\bB\u0010CR1\u0010E\u001a\u0018\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020I0Fj\u0002`J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010\u001b\u001a\u0004\bK\u0010LR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006l"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnterFragment;", "Lru/yoomoney/sdk/auth/base/BaseFragment;", "Lru/yoomoney/sdk/auth/phone/countries/PhoneCountriesListener;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", "config", "Lru/yoomoney/sdk/auth/Config;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "(Landroidx/lifecycle/ViewModelProvider$Factory;Lru/yoomoney/sdk/auth/ResultData;Lru/yoomoney/sdk/auth/Config;Lru/yoomoney/sdk/auth/router/Router;Lru/yoomoney/sdk/auth/router/ProcessMapper;Lru/yoomoney/sdk/auth/utils/ResourceMapper;)V", "action", "Lru/yoomoney/sdk/auth/ui/PrimaryButtonView;", "countries", "Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", "currentTextChangeListener", "Landroid/text/TextWatcher;", "expireAt", "Lorg/threeten/bp/OffsetDateTime;", "getExpireAt", "()Lorg/threeten/bp/OffsetDateTime;", "expireAt$delegate", "Lkotlin/Lazy;", "identificationInformer", "Lru/yoomoney/sdk/gui/widget/text/TextCaption1View;", "parent", "Landroidx/constraintlayout/widget/ConstraintLayout;", "phone", "Lru/yoomoney/sdk/auth/ui/TextInputView;", "phoneCountries", "", "Lru/yoomoney/sdk/auth/api/model/CountryCallingCode;", "kotlin.jvm.PlatformType", "getPhoneCountries", "()Ljava/util/List;", "phoneCountries$delegate", "phoneDisabled", "Lru/yoomoney/sdk/auth/ui/SecondaryButtonView;", "prefilledPhone", "", "getPrefilledPhone", "()Ljava/lang/String;", "prefilledPhone$delegate", QrAuthDeclineWorkerKt.KEY_PROCESS_ID, "getProcessId", "processId$delegate", "getProcessMapper", "()Lru/yoomoney/sdk/auth/router/ProcessMapper;", "processType", "Lru/yoomoney/sdk/auth/api/ProcessType;", "getProcessType", "()Lru/yoomoney/sdk/auth/api/ProcessType;", "processType$delegate", "getResourceMapper", "()Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "getRouter", "()Lru/yoomoney/sdk/auth/router/Router;", "title", "Lru/yoomoney/sdk/gui/widget/text/TextTitle1View;", "topBar", "Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "getTopBar", "()Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "topBar$delegate", "viewModel", "Lru/yoomoney/sdk/march/RuntimeViewModel;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$State;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnterViewModel;", "getViewModel", "()Lru/yoomoney/sdk/march/RuntimeViewModel;", "viewModel$delegate", "dismiss", "", "initViews", "onCountrySelected", "selected", "onCreateOptionsMenu", "menu", "Landroid/view/Menu;", "inflater", "Landroid/view/MenuInflater;", "onCreateView", "Landroid/view/View;", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onOptionsItemSelected", "", "item", "Landroid/view/MenuItem;", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "setupPhone", "phonePrefix", "countryCode", "showEffect", "effect", "showState", "state", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PhoneEnterFragment extends BaseFragment implements PhoneCountriesListener {
    private PrimaryButtonView action;

    @NotNull
    private final Config config;
    private TextBodyView countries;

    @Nullable
    private TextWatcher currentTextChangeListener;

    /* JADX INFO: renamed from: expireAt$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy expireAt;
    private TextCaption1View identificationInformer;
    private ConstraintLayout parent;
    private TextInputView phone;

    /* JADX INFO: renamed from: phoneCountries$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy phoneCountries;
    private SecondaryButtonView phoneDisabled;

    /* JADX INFO: renamed from: prefilledPhone$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy prefilledPhone;

    /* JADX INFO: renamed from: processId$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy processId;

    @NotNull
    private final ProcessMapper processMapper;

    /* JADX INFO: renamed from: processType$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy processType;

    @NotNull
    private final ResourceMapper resourceMapper;

    @NotNull
    private final ResultData resultData;

    @NotNull
    private final Router router;
    private TextTitle1View title;

    /* JADX INFO: renamed from: topBar$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy topBar;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @NotNull
    private final ViewModelProvider.Factory viewModelFactory;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.enter.PhoneEnterFragment$a */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C26710a extends Lambda implements Function0<OffsetDateTime> {
        public C26710a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            OffsetDateTime expireAt = PhoneEnterFragmentArgs.fromBundle(PhoneEnterFragment.this.requireArguments()).getExpireAt();
            Intrinsics.m151743i(expireAt, "fromBundle(requireArguments()).expireAt");
            return expireAt;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.enter.PhoneEnterFragment$b */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class C26711b extends FunctionReferenceImpl implements Function1<PhoneEnter.State, Unit> {
        public C26711b(Object obj) {
            super(1, obj, PhoneEnterFragment.class, "showState", "showState(Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            PhoneEnter.State p2 = (PhoneEnter.State) obj;
            Intrinsics.m151744j(p2, "p0");
            ((PhoneEnterFragment) this.receiver).showState(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.enter.PhoneEnterFragment$c */
    /* JADX INFO: loaded from: classes13.dex */
    public /* synthetic */ class C26712c extends FunctionReferenceImpl implements Function1<PhoneEnter.Effect, Unit> {
        public C26712c(Object obj) {
            super(1, obj, PhoneEnterFragment.class, "showEffect", "showEffect(Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            PhoneEnter.Effect p2 = (PhoneEnter.Effect) obj;
            Intrinsics.m151744j(p2, "p0");
            ((PhoneEnterFragment) this.receiver).showEffect(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.enter.PhoneEnterFragment$d */
    public static final class C26713d extends Lambda implements Function1<Throwable, Unit> {
        public C26713d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.m151744j(it, "it");
            ConstraintLayout constraintLayout = PhoneEnterFragment.this.parent;
            if (constraintLayout == null) {
                Intrinsics.m151734B("parent");
                constraintLayout = null;
            }
            String string = PhoneEnterFragment.this.getString(C26106R.string.auth_default_error);
            Intrinsics.m151743i(string, "getString(R.string.auth_default_error)");
            CoreFragmentExtensions.noticeError(constraintLayout, string);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.enter.PhoneEnterFragment$e */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C26714e extends Lambda implements Function0<List<? extends CountryCallingCode>> {
        public C26714e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            CountryCallingCode[] countryCodes = PhoneEnterFragmentArgs.fromBundle(PhoneEnterFragment.this.requireArguments()).getCountryCodes();
            Intrinsics.m151743i(countryCodes, "fromBundle(requireArguments()).countryCodes");
            return ArraysKt.m151013y1(countryCodes);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.enter.PhoneEnterFragment$f */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C26715f extends Lambda implements Function0<String> {
        public C26715f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhoneEnterFragmentArgs.fromBundle(PhoneEnterFragment.this.requireArguments()).getPrefilledPhone();
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.enter.PhoneEnterFragment$g */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C26716g extends Lambda implements Function0<String> {
        public C26716g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            String processId = PhoneEnterFragmentArgs.fromBundle(PhoneEnterFragment.this.requireArguments()).getProcessId();
            Intrinsics.m151743i(processId, "fromBundle(requireArguments()).processId");
            return processId;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.enter.PhoneEnterFragment$h */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C26717h extends Lambda implements Function0<ProcessType> {
        public C26717h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ProcessType processType = PhoneEnterFragmentArgs.fromBundle(PhoneEnterFragment.this.requireArguments()).getProcessType();
            Intrinsics.m151743i(processType, "fromBundle(requireArguments()).processType");
            return processType;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.enter.PhoneEnterFragment$i */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C26718i extends Lambda implements Function1<Boolean, Unit> {
        public C26718i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            PhoneEnterFragment.this.getViewModel().m167267j(new PhoneEnter.Action.PhoneValidated(((Boolean) obj).booleanValue()));
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.enter.PhoneEnterFragment$j */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C26719j extends Lambda implements Function0<TopBarDefault> {
        public C26719j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = PhoneEnterFragment.this.requireView().findViewById(C26106R.id.appBar);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type ru.yoomoney.sdk.gui.widget.TopBarDefault");
            return (TopBarDefault) viewFindViewById;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.enter.PhoneEnterFragment$k */
    public static final class C26720k extends Lambda implements Function0<ViewModelProvider.Factory> {
        public C26720k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhoneEnterFragment.this.viewModelFactory;
        }
    }

    public PhoneEnterFragment(@NotNull ViewModelProvider.Factory viewModelFactory, @NotNull ResultData resultData, @NotNull Config config, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper) {
        Intrinsics.m151744j(viewModelFactory, "viewModelFactory");
        Intrinsics.m151744j(resultData, "resultData");
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        this.viewModelFactory = viewModelFactory;
        this.resultData = resultData;
        this.config = config;
        this.router = router;
        this.processMapper = processMapper;
        this.resourceMapper = resourceMapper;
        this.topBar = LazyKt.m150666b(new C26719j());
        C26720k c26720k = new C26720k();
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: ru.yoomoney.sdk.auth.phone.enter.PhoneEnterFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyA = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<ViewModelStoreOwner>() { // from class: ru.yoomoney.sdk.auth.phone.enter.PhoneEnterFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.viewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(RuntimeViewModel.class), new Function0<ViewModelStore>() { // from class: ru.yoomoney.sdk.auth.phone.enter.PhoneEnterFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return C26121a.m166004a(lazyA, "owner.viewModelStore");
            }
        }, new Function0<CreationExtras>() { // from class: ru.yoomoney.sdk.auth.phone.enter.PhoneEnterFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function2 = function1;
                if (function2 != null && (creationExtras = (CreationExtras) function2.invoke()) != null) {
                    return creationExtras;
                }
                ViewModelStoreOwner viewModelStoreOwnerM31184e = FragmentViewModelLazyKt.m31184e(lazyA);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM31184e instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM31184e : null;
                CreationExtras defaultViewModelCreationExtras = hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : null;
                return defaultViewModelCreationExtras == null ? CreationExtras.Empty.f38531b : defaultViewModelCreationExtras;
            }
        }, c26720k);
        this.phoneCountries = LazyKt.m150666b(new C26714e());
        this.processId = LazyKt.m150666b(new C26716g());
        this.expireAt = LazyKt.m150666b(new C26710a());
        this.processType = LazyKt.m150666b(new C26717h());
        this.prefilledPhone = LazyKt.m150666b(new C26715f());
    }

    private final OffsetDateTime getExpireAt() {
        return (OffsetDateTime) this.expireAt.getValue();
    }

    private final List<CountryCallingCode> getPhoneCountries() {
        return (List) this.phoneCountries.getValue();
    }

    private final String getPrefilledPhone() {
        return (String) this.prefilledPhone.getValue();
    }

    private final String getProcessId() {
        return (String) this.processId.getValue();
    }

    private final ProcessType getProcessType() {
        return (ProcessType) this.processType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RuntimeViewModel<PhoneEnter.State, PhoneEnter.Action, PhoneEnter.Effect> getViewModel() {
        return (RuntimeViewModel) this.viewModel.getValue();
    }

    private final void initViews() {
        View viewFindViewById = requireView().findViewById(C26106R.id.action);
        Intrinsics.m151743i(viewFindViewById, "requireView().findViewById(R.id.action)");
        this.action = (PrimaryButtonView) viewFindViewById;
        View viewFindViewById2 = requireView().findViewById(C26106R.id.countries);
        Intrinsics.m151743i(viewFindViewById2, "requireView().findViewById(R.id.countries)");
        this.countries = (TextBodyView) viewFindViewById2;
        View viewFindViewById3 = requireView().findViewById(C26106R.id.parent);
        Intrinsics.m151743i(viewFindViewById3, "requireView().findViewById(R.id.parent)");
        this.parent = (ConstraintLayout) viewFindViewById3;
        View viewFindViewById4 = requireView().findViewById(C26106R.id.phone);
        Intrinsics.m151743i(viewFindViewById4, "requireView().findViewById(R.id.phone)");
        this.phone = (TextInputView) viewFindViewById4;
        View viewFindViewById5 = requireView().findViewById(C26106R.id.phoneDisabled);
        Intrinsics.m151743i(viewFindViewById5, "requireView().findViewById(R.id.phoneDisabled)");
        this.phoneDisabled = (SecondaryButtonView) viewFindViewById5;
        View viewFindViewById6 = requireView().findViewById(C26106R.id.title);
        Intrinsics.m151743i(viewFindViewById6, "requireView().findViewById(R.id.title)");
        this.title = (TextTitle1View) viewFindViewById6;
        View viewFindViewById7 = requireView().findViewById(C26106R.id.identification_informer);
        Intrinsics.m151743i(viewFindViewById7, "requireView().findViewBy….identification_informer)");
        this.identificationInformer = (TextCaption1View) viewFindViewById7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewCreated$lambda-2, reason: not valid java name */
    public static final void m168813onViewCreated$lambda2(PhoneEnterFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(PhoneEnter.Action.ShowCountries.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewCreated$lambda-5, reason: not valid java name */
    public static final void m168814onViewCreated$lambda5(PhoneEnterFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        TextInputView textInputView = this$0.phone;
        if (textInputView == null) {
            Intrinsics.m151734B("phone");
            textInputView = null;
        }
        CharSequence text = textInputView.getText();
        if (text != null) {
            this$0.getViewModel().m167267j(new PhoneEnter.Action.ConfirmPhone(this$0.getProcessType(), this$0.getProcessId(), this$0.getExpireAt(), text.toString()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewCreated$lambda-7$lambda-6, reason: not valid java name */
    public static final void m168815onViewCreated$lambda7$lambda6(PhoneEnterFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        EmailTechnicalSupportDialog.Companion companion = EmailTechnicalSupportDialog.INSTANCE;
        FragmentManager childFragmentManager = this$0.getChildFragmentManager();
        Intrinsics.m151743i(childFragmentManager, "childFragmentManager");
        String string = this$0.getString(C26106R.string.auth_password_recovery_dialog_title);
        Intrinsics.m151743i(string, "getString(R.string.auth_…rd_recovery_dialog_title)");
        companion.show(childFragmentManager, string, this$0.config.getSupportEmail());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewCreated$lambda-9$lambda-8, reason: not valid java name */
    public static final void m168816onViewCreated$lambda9$lambda8(PhoneEnterFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(PhoneEnter.Action.OpenIdentificationInfo.INSTANCE);
    }

    private final void setupPhone(String phonePrefix, String countryCode, String title) {
        TextInputView textInputView = this.phone;
        TextInputView textInputView2 = null;
        if (textInputView == null) {
            Intrinsics.m151734B("phone");
            textInputView = null;
        }
        AppCompatEditText editText = textInputView.getEditText();
        editText.removeTextChangedListener(this.currentTextChangeListener);
        PhoneNumberWatcher phoneNumberWatcher = new PhoneNumberWatcher(editText, new C26718i(), phonePrefix, countryCode);
        this.currentTextChangeListener = phoneNumberWatcher;
        editText.addTextChangedListener(phoneNumberWatcher);
        editText.setFilters(new InputFilter[]{new PhoneNumberInputFilter(phonePrefix)});
        editText.setText(phonePrefix);
        editText.setSelection(phonePrefix.length());
        TextInputView textInputView3 = this.phone;
        if (textInputView3 == null) {
            Intrinsics.m151734B("phone");
        } else {
            textInputView2 = textInputView3;
        }
        textInputView2.setLabel(getString(C26106R.string.auth_phone_enter_label, title));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(PhoneEnter.Effect effect) {
        NavController navControllerM39021a;
        int i3;
        if (effect instanceof PhoneEnter.Effect.ShowCountries) {
            PhoneCountriesFragment.Companion companion = PhoneCountriesFragment.INSTANCE;
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.m151743i(childFragmentManager, "childFragmentManager");
            companion.show(childFragmentManager, getPhoneCountries(), ((PhoneEnter.Effect.ShowCountries) effect).getSelectedCountry());
            return;
        }
        TextInputView textInputView = null;
        ConstraintLayout constraintLayout = null;
        if (effect instanceof PhoneEnter.Effect.ShowNextStep) {
            ResultData resultData = this.resultData;
            TextInputView textInputView2 = this.phone;
            if (textInputView2 == null) {
                Intrinsics.m151734B("phone");
                textInputView2 = null;
            }
            resultData.setPhone(String.valueOf(textInputView2.getText()));
            BaseFragment.navigate$auth_release$default(this, ((PhoneEnter.Effect.ShowNextStep) effect).getProcess(), null, 2, null);
            return;
        }
        if (effect instanceof PhoneEnter.Effect.ShowError) {
            FragmentManager childFragmentManager2 = getChildFragmentManager();
            Intrinsics.m151743i(childFragmentManager2, "childFragmentManager");
            ConstraintLayout constraintLayout2 = this.parent;
            if (constraintLayout2 == null) {
                Intrinsics.m151734B("parent");
            } else {
                constraintLayout = constraintLayout2;
            }
            CoreFragmentExtensions.handleFailure(this, childFragmentManager2, constraintLayout, ((PhoneEnter.Effect.ShowError) effect).getFailure(), getResourceMapper());
            return;
        }
        if (effect instanceof PhoneEnter.Effect.ShowExpireDialog) {
            YmAlertDialog.DialogContent dialogContent = new YmAlertDialog.DialogContent(getString(C26106R.string.auth_reset_process_dialog_title), getResourceMapper().resetProcessDialog(getProcessType()), getString(C26106R.string.auth_reset_process_dialog_action), null, false, false, 56, null);
            AlertDialog.Companion companion2 = AlertDialog.INSTANCE;
            FragmentManager childFragmentManager3 = getChildFragmentManager();
            Intrinsics.m151743i(childFragmentManager3, "childFragmentManager");
            AlertDialog alertDialogCreate = companion2.create(childFragmentManager3, dialogContent);
            alertDialogCreate.attachListener(new YmAlertDialog.DialogListener() { // from class: ru.yoomoney.sdk.auth.phone.enter.PhoneEnterFragment$showEffect$1$1
                @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
                public void onDismiss() {
                    YmAlertDialog.DialogListener.DefaultImpls.m166174a(this);
                }

                @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
                public void onNegativeClick() {
                    YmAlertDialog.DialogListener.DefaultImpls.m166175b(this);
                }

                @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
                public void onPositiveClick() {
                    this.this$0.getViewModel().m167267j(PhoneEnter.Action.RestartProcess.INSTANCE);
                }
            });
            FragmentManager childFragmentManager4 = getChildFragmentManager();
            Intrinsics.m151743i(childFragmentManager4, "childFragmentManager");
            alertDialogCreate.show(childFragmentManager4);
            return;
        }
        if (effect instanceof PhoneEnter.Effect.ResetProcess) {
            FragmentKt.m39021a(this).m38627Q(getRouter().reset());
            return;
        }
        if (Intrinsics.m151739e(effect, PhoneEnter.Effect.ShowAbout.INSTANCE)) {
            navControllerM39021a = FragmentKt.m39021a(this);
            i3 = C26106R.id.aboutFragment;
        } else {
            if (effect instanceof PhoneEnter.Effect.FillEditText) {
                TextInputView textInputView3 = this.phone;
                if (textInputView3 == null) {
                    Intrinsics.m151734B("phone");
                } else {
                    textInputView = textInputView3;
                }
                textInputView.getEditText().setText(((PhoneEnter.Effect.FillEditText) effect).getData());
                return;
            }
            if (!(effect instanceof PhoneEnter.Effect.ShowIdentificationInfo)) {
                return;
            }
            navControllerM39021a = FragmentKt.m39021a(this);
            i3 = C26106R.id.identificationInfoFragment;
        }
        navControllerM39021a.m38629S(i3, BundleKt.m27421a(), getNavOptions());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showState(PhoneEnter.State state) {
        PrimaryButtonView primaryButtonView = null;
        if (!(state instanceof PhoneEnter.State.Content)) {
            if (state instanceof PhoneEnter.State.ConfirmPhone) {
                TextInputView textInputView = this.phone;
                if (textInputView == null) {
                    Intrinsics.m151734B("phone");
                    textInputView = null;
                }
                textInputView.setEnabled(false);
                TextBodyView textBodyView = this.countries;
                if (textBodyView == null) {
                    Intrinsics.m151734B("countries");
                    textBodyView = null;
                }
                textBodyView.setEnabled(false);
                PrimaryButtonView primaryButtonView2 = this.action;
                if (primaryButtonView2 == null) {
                    Intrinsics.m151734B("action");
                } else {
                    primaryButtonView = primaryButtonView2;
                }
                primaryButtonView.showProgress(true);
                return;
            }
            return;
        }
        PrimaryButtonView primaryButtonView3 = this.action;
        if (primaryButtonView3 == null) {
            Intrinsics.m151734B("action");
            primaryButtonView3 = null;
        }
        primaryButtonView3.setEnabled(((PhoneEnter.State.Content) state).getPhoneIsValid());
        TextInputView textInputView2 = this.phone;
        if (textInputView2 == null) {
            Intrinsics.m151734B("phone");
            textInputView2 = null;
        }
        textInputView2.setEnabled(true);
        TextBodyView textBodyView2 = this.countries;
        if (textBodyView2 == null) {
            Intrinsics.m151734B("countries");
            textBodyView2 = null;
        }
        textBodyView2.setEnabled(true);
        PrimaryButtonView primaryButtonView4 = this.action;
        if (primaryButtonView4 == null) {
            Intrinsics.m151734B("action");
        } else {
            primaryButtonView = primaryButtonView4;
        }
        primaryButtonView.showProgress(false);
    }

    @Override // ru.yoomoney.sdk.auth.phone.countries.PhoneCountriesListener
    public void dismiss() {
        getViewModel().m167267j(PhoneEnter.Action.CloseDialog.INSTANCE);
    }

    @Override // ru.yoomoney.sdk.auth.base.BaseFragment
    @NotNull
    public ProcessMapper getProcessMapper() {
        return this.processMapper;
    }

    @Override // ru.yoomoney.sdk.auth.base.BaseFragment
    @NotNull
    public ResourceMapper getResourceMapper() {
        return this.resourceMapper;
    }

    @Override // ru.yoomoney.sdk.auth.base.BaseFragment
    @NotNull
    public Router getRouter() {
        return this.router;
    }

    @Override // ru.yoomoney.sdk.auth.base.BaseFragment
    @NotNull
    public TopBarDefault getTopBar() {
        return (TopBarDefault) this.topBar.getValue();
    }

    @Override // ru.yoomoney.sdk.auth.phone.countries.PhoneCountriesListener
    public void onCountrySelected(@NotNull CountryCallingCode selected) {
        Intrinsics.m151744j(selected, "selected");
        setupPhone(selected.getPhonePrefix(), selected.getCountryCode(), selected.getTitle());
        getViewModel().m167267j(new PhoneEnter.Action.SelectCountry(selected));
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater inflater) {
        Intrinsics.m151744j(menu, "menu");
        Intrinsics.m151744j(inflater, "inflater");
        if (!this.config.getShowYooMoneyInfo() || getProcessType() == ProcessType.CHANGE_PHONE) {
            return;
        }
        inflater.inflate(C26106R.menu.phone_enter_menu, menu);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(inflater, "inflater");
        return inflater.inflate(C26106R.layout.auth_phone_enter, container, false);
    }

    @Override // ru.yoomoney.sdk.auth.base.BaseFragment, androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.m151744j(item, "item");
        if (item.getItemId() == C26106R.id.about) {
            getViewModel().m167267j(PhoneEnter.Action.OpenAbout.INSTANCE);
        }
        return super.onOptionsItemSelected(item);
    }

    /* JADX WARN: Code duplicated, block: B:89:0x01f2  */
    @Override // ru.yoomoney.sdk.auth.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        RuntimeViewModel<PhoneEnter.State, PhoneEnter.Action, PhoneEnter.Effect> viewModel;
        PhoneEnter.Action.LoadData loadData;
        int i3;
        Object next;
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initViews();
        getTopBar().setTitle("");
        TextBodyView textBodyView = this.countries;
        TextTitle1View textTitle1View = null;
        if (textBodyView == null) {
            Intrinsics.m151734B("countries");
            textBodyView = null;
        }
        ColorScheme colorScheme = ColorScheme.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext()");
        textBodyView.setTextColor(colorScheme.typeColorStateList(contextRequireContext));
        PrefilledData prefilledData = this.config.getPrefilledData();
        PhoneIdentifier phone = prefilledData != null ? prefilledData.getPhone() : null;
        String countryCode = phone != null ? phone.getCountryCode() : null;
        String prefilledPhone = getPrefilledPhone();
        if (prefilledPhone == null) {
            prefilledPhone = phone != null ? phone.getPhone() : null;
        }
        if (getPhoneCountries().isEmpty()) {
            TextInputView textInputView = this.phone;
            if (textInputView == null) {
                Intrinsics.m151734B("phone");
                textInputView = null;
            }
            textInputView.setLabel(getString(C26106R.string.auth_password_recovery_phone));
            TextInputView textInputView2 = this.phone;
            if (textInputView2 == null) {
                Intrinsics.m151734B("phone");
                textInputView2 = null;
            }
            AppCompatEditText editText = textInputView2.getEditText();
            editText.removeTextChangedListener(this.currentTextChangeListener);
            SimpleTextWatcher simpleTextWatcher = new SimpleTextWatcher() { // from class: ru.yoomoney.sdk.auth.phone.enter.PhoneEnterFragment$onViewCreated$3$1
                @Override // ru.yoomoney.sdk.gui.utils.text.SimpleTextWatcher, android.text.TextWatcher
                public void afterTextChanged(@Nullable Editable s2) {
                    this.this$0.getViewModel().m167267j(new PhoneEnter.Action.PhoneValidated(s2 != null && s2.length() > 0));
                }
            };
            this.currentTextChangeListener = simpleTextWatcher;
            editText.addTextChangedListener(simpleTextWatcher);
            viewModel = getViewModel();
            loadData = new PhoneEnter.Action.LoadData(new CountryCallingCode("", "", ""), getProcessType(), prefilledPhone, this.resultData.getPhone());
        } else {
            Iterator<T> it = getPhoneCountries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.m151739e(((CountryCallingCode) next).getCountryCode(), countryCode));
            CountryCallingCode countryCallingCode = (CountryCallingCode) next;
            if (countryCallingCode == null) {
                countryCallingCode = (CountryCallingCode) CollectionsKt.m151148u0(getPhoneCountries());
            }
            setupPhone(countryCallingCode.getPhonePrefix(), countryCallingCode.getCountryCode(), countryCallingCode.getTitle());
            TextInputView textInputView3 = this.phone;
            if (textInputView3 == null) {
                Intrinsics.m151734B("phone");
                textInputView3 = null;
            }
            textInputView3.setLabel(getString(C26106R.string.auth_phone_enter_label, countryCallingCode.getTitle()));
            TextBodyView textBodyView2 = this.countries;
            if (textBodyView2 == null) {
                Intrinsics.m151734B("countries");
                textBodyView2 = null;
            }
            textBodyView2.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.phone.enter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    PhoneEnterFragment.m168813onViewCreated$lambda2(this.f189404b, view2);
                }
            });
            viewModel = getViewModel();
            Intrinsics.m151743i(countryCallingCode, "countryCallingCode");
            loadData = new PhoneEnter.Action.LoadData(countryCallingCode, getProcessType(), prefilledPhone, this.resultData.getPhone());
        }
        viewModel.m167267j(loadData);
        PrimaryButtonView primaryButtonView = this.action;
        if (primaryButtonView == null) {
            Intrinsics.m151734B("action");
            primaryButtonView = null;
        }
        primaryButtonView.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.phone.enter.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PhoneEnterFragment.m168814onViewCreated$lambda5(this.f189405b, view2);
            }
        });
        SecondaryButtonView secondaryButtonView = this.phoneDisabled;
        if (secondaryButtonView == null) {
            Intrinsics.m151734B("phoneDisabled");
            secondaryButtonView = null;
        }
        ProcessType processType = getProcessType();
        ProcessType processType2 = ProcessType.PASSWORD_RECOVERY;
        ViewExtensions.m166278h(secondaryButtonView, processType == processType2);
        secondaryButtonView.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.phone.enter.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PhoneEnterFragment.m168815onViewCreated$lambda7$lambda6(this.f189406b, view2);
            }
        });
        TextBodyView textBodyView3 = this.countries;
        if (textBodyView3 == null) {
            Intrinsics.m151734B("countries");
            textBodyView3 = null;
        }
        ViewExtensions.m166278h(textBodyView3, getProcessType() != processType2);
        TextCaption1View textCaption1View = this.identificationInformer;
        if (textCaption1View == null) {
            Intrinsics.m151734B("identificationInformer");
            textCaption1View = null;
        }
        textCaption1View.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.phone.enter.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PhoneEnterFragment.m168816onViewCreated$lambda9$lambda8(this.f189435b, view2);
            }
        });
        String string = getString(C26106R.string.auth_enter_phone_identification_informer_text);
        Intrinsics.m151743i(string, "getString(R.string.auth_…tification_informer_text)");
        textCaption1View.setText(StringExtensionsKt.parseHtml(string));
        textCaption1View.setVisibility((this.config.getIdentificationAccessible() && this.config.getProcessType() == Config.ProcessType.LOGIN_SBER && this.resultData.getOauthLinkStatus() == OauthResult.OauthLinkStatus.ACCOUNT_CREATED) ? 0 : 8);
        if (getProcessType() != ProcessType.CHANGE_PHONE) {
            if (this.config.getShowYooMoneyInfo()) {
                TextTitle1View textTitle1View2 = this.title;
                if (textTitle1View2 == null) {
                    Intrinsics.m151734B("title");
                } else {
                    textTitle1View = textTitle1View2;
                }
                i3 = C26106R.string.auth_phone_enter_yoomoney_title;
            }
            if (!getPhoneCountries().isEmpty()) {
                RuntimeViewModel<PhoneEnter.State, PhoneEnter.Action, PhoneEnter.Effect> viewModel2 = getViewModel();
                Object objU0 = CollectionsKt.m151148u0(getPhoneCountries());
                Intrinsics.m151743i(objU0, "phoneCountries.first()");
                viewModel2.m167267j(new PhoneEnter.Action.LoadData((CountryCallingCode) objU0, getProcessType(), null, null, 12, null));
            }
            RuntimeViewModel<PhoneEnter.State, PhoneEnter.Action, PhoneEnter.Effect> viewModel3 = getViewModel();
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
            CodeKt.m167214j(viewModel3, viewLifecycleOwner, new C26711b(this), new C26712c(this), new C26713d());
        }
        TextTitle1View textTitle1View3 = this.title;
        if (textTitle1View3 == null) {
            Intrinsics.m151734B("title");
        } else {
            textTitle1View = textTitle1View3;
        }
        i3 = C26106R.string.auth_phone_change_screen_title;
        textTitle1View.setText(getString(i3));
        if (!getPhoneCountries().isEmpty()) {
            RuntimeViewModel<PhoneEnter.State, PhoneEnter.Action, PhoneEnter.Effect> viewModel4 = getViewModel();
            Object objU1 = CollectionsKt.m151148u0(getPhoneCountries());
            Intrinsics.m151743i(objU1, "phoneCountries.first()");
            viewModel4.m167267j(new PhoneEnter.Action.LoadData((CountryCallingCode) objU1, getProcessType(), null, null, 12, null));
        }
        RuntimeViewModel<PhoneEnter.State, PhoneEnter.Action, PhoneEnter.Effect> viewModel5 = getViewModel();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner2, "viewLifecycleOwner");
        CodeKt.m167214j(viewModel5, viewLifecycleOwner2, new C26711b(this), new C26712c(this), new C26713d());
    }
}
