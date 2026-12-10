package ru.yoomoney.sdk.auth.about;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Group;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.p504lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.ViewModelStoreOwner;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.p507navigation.fragment.FragmentKt;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.base.BaseFragment;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.CoreFragmentExtensions;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widget.TopBarDefault;
import ru.yoomoney.sdk.gui.widget.button.PrimaryButtonInverseView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_icon.ItemIconView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_tag.ItemImageTagView;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010>\u001a\u00020?H\u0014J\b\u0010@\u001a\u00020?H\u0002J\b\u0010A\u001a\u00020?H\u0002J&\u0010B\u001a\u0004\u0018\u00010\u001c2\u0006\u0010C\u001a\u00020D2\b\u0010E\u001a\u0004\u0018\u00010F2\b\u0010G\u001a\u0004\u0018\u00010HH\u0016J\u001a\u0010I\u001a\u00020?2\u0006\u0010J\u001a\u00020\u001c2\b\u0010G\u001a\u0004\u0018\u00010HH\u0016J\b\u0010K\u001a\u00020?H\u0002J\u0010\u0010L\u001a\u00020?2\u0006\u0010M\u001a\u00020/H\u0002J\u0010\u0010N\u001a\u00020?2\u0006\u0010O\u001a\u00020-H\u0002R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0010\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001b\u0010&\u001a\u00020'8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u0010\u001a\u0004\b(\u0010)R1\u0010+\u001a\u0018\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0,j\u0002`08BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u0010\u001a\u0004\b1\u00102R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u00104\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u0010\u0010\u001a\u0004\b6\u00107R\u001b\u00109\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010\u0010\u001a\u0004\b;\u0010<¨\u0006P"}, m150671d2 = {"Lru/yoomoney/sdk/auth/about/AboutFragment;", "Lru/yoomoney/sdk/auth/base/BaseFragment;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "(Landroidx/lifecycle/ViewModelProvider$Factory;Lru/yoomoney/sdk/auth/router/Router;Lru/yoomoney/sdk/auth/router/ProcessMapper;Lru/yoomoney/sdk/auth/utils/ResourceMapper;)V", "appLinksGroup", "Landroidx/constraintlayout/widget/Group;", "getAppLinksGroup", "()Landroidx/constraintlayout/widget/Group;", "appLinksGroup$delegate", "Lkotlin/Lazy;", "bannerButton", "Lru/yoomoney/sdk/gui/widget/button/PrimaryButtonInverseView;", "getBannerButton", "()Lru/yoomoney/sdk/gui/widget/button/PrimaryButtonInverseView;", "bannerButton$delegate", "bannerCard", "Landroidx/cardview/widget/CardView;", "getBannerCard", "()Landroidx/cardview/widget/CardView;", "bannerCard$delegate", "parent", "Landroid/view/View;", "getParent", "()Landroid/view/View;", "parent$delegate", "getProcessMapper", "()Lru/yoomoney/sdk/auth/router/ProcessMapper;", "getResourceMapper", "()Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "getRouter", "()Lru/yoomoney/sdk/auth/router/Router;", "topBar", "Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "getTopBar", "()Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "topBar$delegate", "viewModel", "Lru/yoomoney/sdk/march/RuntimeViewModel;", "Lru/yoomoney/sdk/auth/about/About$State;", "Lru/yoomoney/sdk/auth/about/About$Action;", "Lru/yoomoney/sdk/auth/about/About$Effect;", "Lru/yoomoney/sdk/auth/about/AboutViewModel;", "getViewModel", "()Lru/yoomoney/sdk/march/RuntimeViewModel;", "viewModel$delegate", "yooMoneyAppLink", "Lru/yoomoney/sdk/gui/widgetV2/list/item_tag/ItemImageTagView;", "getYooMoneyAppLink", "()Lru/yoomoney/sdk/gui/widgetV2/list/item_tag/ItemImageTagView;", "yooMoneyAppLink$delegate", "yooMoneyLink", "Lru/yoomoney/sdk/gui/widgetV2/list/item_icon/ItemIconView;", "getYooMoneyLink", "()Lru/yoomoney/sdk/gui/widgetV2/list/item_icon/ItemIconView;", "yooMoneyLink$delegate", "back", "", C14170v8.g.f104078J, "initToolbar", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "setupViews", "showEffect", "effect", "showState", "state", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AboutFragment extends BaseFragment {

    /* JADX INFO: renamed from: appLinksGroup$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy appLinksGroup;

    /* JADX INFO: renamed from: bannerButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy bannerButton;

    /* JADX INFO: renamed from: bannerCard$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy bannerCard;

    /* JADX INFO: renamed from: parent$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy parent;

    @NotNull
    private final ProcessMapper processMapper;

    @NotNull
    private final ResourceMapper resourceMapper;

    @NotNull
    private final Router router;

    /* JADX INFO: renamed from: topBar$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy topBar;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @NotNull
    private final ViewModelProvider.Factory viewModelFactory;

    /* JADX INFO: renamed from: yooMoneyAppLink$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy yooMoneyAppLink;

    /* JADX INFO: renamed from: yooMoneyLink$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy yooMoneyLink;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.about.AboutFragment$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C26110a extends Lambda implements Function0<Group> {
        public C26110a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = AboutFragment.this.requireView().findViewById(C26106R.id.app_links_group);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type androidx.constraintlayout.widget.Group");
            return (Group) viewFindViewById;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.about.AboutFragment$b */
    public static final class C26111b extends Lambda implements Function0<PrimaryButtonInverseView> {
        public C26111b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = AboutFragment.this.requireView().findViewById(C26106R.id.banner_button);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type ru.yoomoney.sdk.gui.widget.button.PrimaryButtonInverseView");
            return (PrimaryButtonInverseView) viewFindViewById;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.about.AboutFragment$c */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C26112c extends Lambda implements Function0<CardView> {
        public C26112c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = AboutFragment.this.requireView().findViewById(C26106R.id.banner_card);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type androidx.cardview.widget.CardView");
            return (CardView) viewFindViewById;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.about.AboutFragment$d */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class C26113d extends FunctionReferenceImpl implements Function1<About.State, Unit> {
        public C26113d(Object obj) {
            super(1, obj, AboutFragment.class, "showState", "showState(Lru/yoomoney/sdk/auth/about/About$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            About.State p2 = (About.State) obj;
            Intrinsics.m151744j(p2, "p0");
            ((AboutFragment) this.receiver).showState(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.about.AboutFragment$e */
    /* JADX INFO: loaded from: classes13.dex */
    public /* synthetic */ class C26114e extends FunctionReferenceImpl implements Function1<About.Effect, Unit> {
        public C26114e(Object obj) {
            super(1, obj, AboutFragment.class, "showEffect", "showEffect(Lru/yoomoney/sdk/auth/about/About$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            About.Effect p2 = (About.Effect) obj;
            Intrinsics.m151744j(p2, "p0");
            ((AboutFragment) this.receiver).showEffect(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.about.AboutFragment$f */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C26115f extends Lambda implements Function1<Throwable, Unit> {
        public C26115f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.m151744j(it, "it");
            View parent = AboutFragment.this.getParent();
            String string = AboutFragment.this.getString(C26106R.string.auth_default_error);
            Intrinsics.m151743i(string, "getString(R.string.auth_default_error)");
            CoreFragmentExtensions.noticeError(parent, string);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.about.AboutFragment$g */
    public static final class C26116g extends Lambda implements Function0<View> {
        public C26116g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = AboutFragment.this.requireView().findViewById(C26106R.id.parent);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type android.view.View");
            return viewFindViewById;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.about.AboutFragment$h */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C26117h extends Lambda implements Function0<TopBarDefault> {
        public C26117h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = AboutFragment.this.requireView().findViewById(C26106R.id.app_bar);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type ru.yoomoney.sdk.gui.widget.TopBarDefault");
            return (TopBarDefault) viewFindViewById;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.about.AboutFragment$i */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class C26118i extends Lambda implements Function0<ViewModelProvider.Factory> {
        public C26118i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AboutFragment.this.viewModelFactory;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.about.AboutFragment$j */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C26119j extends Lambda implements Function0<ItemImageTagView> {
        public C26119j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = AboutFragment.this.requireView().findViewById(C26106R.id.yoomoney_app_link);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type ru.yoomoney.sdk.gui.widgetV2.list.item_tag.ItemImageTagView");
            return (ItemImageTagView) viewFindViewById;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.about.AboutFragment$k */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C26120k extends Lambda implements Function0<ItemIconView> {
        public C26120k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = AboutFragment.this.requireView().findViewById(C26106R.id.yoomoney_link);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type ru.yoomoney.sdk.gui.widgetV2.list.item_icon.ItemIconView");
            return (ItemIconView) viewFindViewById;
        }
    }

    public AboutFragment(@NotNull ViewModelProvider.Factory viewModelFactory, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper) {
        Intrinsics.m151744j(viewModelFactory, "viewModelFactory");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        this.viewModelFactory = viewModelFactory;
        this.router = router;
        this.processMapper = processMapper;
        this.resourceMapper = resourceMapper;
        C26118i c26118i = new C26118i();
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: ru.yoomoney.sdk.auth.about.AboutFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyA = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<ViewModelStoreOwner>() { // from class: ru.yoomoney.sdk.auth.about.AboutFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(RuntimeViewModel.class), new Function0<ViewModelStore>() { // from class: ru.yoomoney.sdk.auth.about.AboutFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return C26121a.m166004a(lazyA, "owner.viewModelStore");
            }
        }, new Function0<CreationExtras>() { // from class: ru.yoomoney.sdk.auth.about.AboutFragment$special$$inlined$viewModels$default$4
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
        }, c26118i);
        this.topBar = LazyKt.m150666b(new C26117h());
        this.parent = LazyKt.m150666b(new C26116g());
        this.bannerButton = LazyKt.m150666b(new C26111b());
        this.bannerCard = LazyKt.m150666b(new C26112c());
        this.appLinksGroup = LazyKt.m150666b(new C26110a());
        this.yooMoneyAppLink = LazyKt.m150666b(new C26119j());
        this.yooMoneyLink = LazyKt.m150666b(new C26120k());
    }

    private final Group getAppLinksGroup() {
        return (Group) this.appLinksGroup.getValue();
    }

    private final PrimaryButtonInverseView getBannerButton() {
        return (PrimaryButtonInverseView) this.bannerButton.getValue();
    }

    private final CardView getBannerCard() {
        return (CardView) this.bannerCard.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getParent() {
        return (View) this.parent.getValue();
    }

    private final RuntimeViewModel<About.State, About.Action, About.Effect> getViewModel() {
        return (RuntimeViewModel) this.viewModel.getValue();
    }

    private final ItemImageTagView getYooMoneyAppLink() {
        return (ItemImageTagView) this.yooMoneyAppLink.getValue();
    }

    private final ItemIconView getYooMoneyLink() {
        return (ItemIconView) this.yooMoneyLink.getValue();
    }

    private final void initBanner() {
        PrimaryButtonInverseView bannerButton = getBannerButton();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(ContextCompat.getColor(requireContext(), C26106R.color.color_brand_yoomoney));
        Intrinsics.m151743i(colorStateListValueOf, "valueOf(\n               …          )\n            )");
        bannerButton.setTextColor(colorStateListValueOf);
        bannerButton.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.about.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AboutFragment.m168761initBanner$lambda4$lambda3(this.f188170b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initBanner$lambda-4$lambda-3, reason: not valid java name */
    public static final void m168761initBanner$lambda4$lambda3(AboutFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(new About.Action.OpenStore("ru.yoo.money"));
    }

    private final void initToolbar() {
        FragmentActivity activity = getActivity();
        Intrinsics.m151742h(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        ActionBar supportActionBar = ((AppCompatActivity) activity).getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.mo525x("");
            supportActionBar.mo521t(C26106R.drawable.ic_close_m);
        }
    }

    private final void setupViews() {
        initToolbar();
        if (CoreFragmentExtensions.isAppInstalled(this, "ru.yoo.money")) {
            ViewExtensions.m166278h(getBannerCard(), false);
            ViewExtensions.m166278h(getAppLinksGroup(), true);
        } else {
            ViewExtensions.m166278h(getBannerCard(), true);
            ViewExtensions.m166278h(getAppLinksGroup(), false);
            initBanner();
        }
        getYooMoneyLink().setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.about.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AboutFragment.m168762setupViews$lambda1(this.f188171b, view);
            }
        });
        getYooMoneyAppLink().setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.about.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AboutFragment.m168763setupViews$lambda2(this.f188172b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setupViews$lambda-1, reason: not valid java name */
    public static final void m168762setupViews$lambda1(AboutFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(new About.Action.OpenLink("https://yoomoney.ru/"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setupViews$lambda-2, reason: not valid java name */
    public static final void m168763setupViews$lambda2(AboutFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(new About.Action.OpenApp("ru.yoo.money"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(About.Effect effect) {
        Intent launchIntentForPackage;
        if (effect instanceof About.Effect.ShowLink) {
            View viewRequireView = requireView();
            Intrinsics.m151743i(viewRequireView, "requireView()");
            CoreFragmentExtensions.openLinkInBrowser(this, viewRequireView, ((About.Effect.ShowLink) effect).getUrl());
        } else if (effect instanceof About.Effect.ShowStore) {
            CoreFragmentExtensions.goToStore(this, ((About.Effect.ShowStore) effect).getAppPackage());
        } else {
            if (!(effect instanceof About.Effect.ShowApp) || (launchIntentForPackage = requireActivity().getPackageManager().getLaunchIntentForPackage(((About.Effect.ShowApp) effect).getAppPackage())) == null) {
                return;
            }
            startActivity(launchIntentForPackage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showState(About.State state) {
    }

    @Override // ru.yoomoney.sdk.auth.base.BaseFragment
    public void back() {
        FragmentKt.m39021a(this).m38631X();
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

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(inflater, "inflater");
        return inflater.inflate(C26106R.layout.auth_about, container, false);
    }

    @Override // ru.yoomoney.sdk.auth.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupViews();
        RuntimeViewModel<About.State, About.Action, About.Effect> viewModel = getViewModel();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
        CodeKt.m167214j(viewModel, viewLifecycleOwner, new C26113d(this), new C26114e(this), new C26115f());
    }
}
