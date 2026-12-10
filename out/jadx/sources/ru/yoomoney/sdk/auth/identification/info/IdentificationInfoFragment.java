package ru.yoomoney.sdk.auth.identification.info;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.p507navigation.fragment.FragmentKt;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.base.BaseFragment;
import ru.yoomoney.sdk.auth.p464ui.PrimaryButtonView;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.gui.widget.TopBarDefault;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u001a\u001a\u00020\u001bH\u0014J&\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u001a\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0015\u001a\u00020\u00168VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, m150671d2 = {"Lru/yoomoney/sdk/auth/identification/info/IdentificationInfoFragment;", "Lru/yoomoney/sdk/auth/base/BaseFragment;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "(Lru/yoomoney/sdk/auth/router/Router;Lru/yoomoney/sdk/auth/router/ProcessMapper;Lru/yoomoney/sdk/auth/utils/ResourceMapper;)V", "action", "Lru/yoomoney/sdk/auth/ui/PrimaryButtonView;", "getAction", "()Lru/yoomoney/sdk/auth/ui/PrimaryButtonView;", "action$delegate", "Lkotlin/Lazy;", "getProcessMapper", "()Lru/yoomoney/sdk/auth/router/ProcessMapper;", "getResourceMapper", "()Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "getRouter", "()Lru/yoomoney/sdk/auth/router/Router;", "topBar", "Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "getTopBar", "()Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "topBar$delegate", "back", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class IdentificationInfoFragment extends BaseFragment {

    /* JADX INFO: renamed from: action$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy action;

    @NotNull
    private final ProcessMapper processMapper;

    @NotNull
    private final ResourceMapper resourceMapper;

    @NotNull
    private final Router router;

    /* JADX INFO: renamed from: topBar$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy topBar;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.identification.info.IdentificationInfoFragment$a */
    public static final class C26469a extends Lambda implements Function0<PrimaryButtonView> {
        public C26469a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = IdentificationInfoFragment.this.requireView().findViewById(C26106R.id.action);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type ru.yoomoney.sdk.auth.ui.PrimaryButtonView");
            return (PrimaryButtonView) viewFindViewById;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.identification.info.IdentificationInfoFragment$b */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C26470b extends Lambda implements Function0<TopBarDefault> {
        public C26470b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = IdentificationInfoFragment.this.requireView().findViewById(C26106R.id.top_bar);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type ru.yoomoney.sdk.gui.widget.TopBarDefault");
            return (TopBarDefault) viewFindViewById;
        }
    }

    public IdentificationInfoFragment(@NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper) {
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        this.router = router;
        this.processMapper = processMapper;
        this.resourceMapper = resourceMapper;
        this.topBar = LazyKt.m150666b(new C26470b());
        this.action = LazyKt.m150666b(new C26469a());
    }

    private final PrimaryButtonView getAction() {
        return (PrimaryButtonView) this.action.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewCreated$lambda-0, reason: not valid java name */
    public static final void m168789onViewCreated$lambda0(IdentificationInfoFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.back();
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
        return inflater.inflate(C26106R.layout.auth_identification_info, container, false);
    }

    @Override // ru.yoomoney.sdk.auth.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getAction().setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.identification.info.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                IdentificationInfoFragment.m168789onViewCreated$lambda0(this.f188991b, view2);
            }
        });
    }
}
