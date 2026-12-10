package com.yandex.mobile.ads.features.debugpanel.p357ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.yandex.mobile.ads.C21220R;
import com.yandex.mobile.ads.features.debugpanel.common.BaseActivity;
import com.yandex.mobile.ads.impl.C21432cu;
import com.yandex.mobile.ads.impl.C22270pu;
import com.yandex.mobile.ads.impl.C22341qv;
import com.yandex.mobile.ads.impl.C22408rv;
import com.yandex.mobile.ads.impl.C22466sv;
import com.yandex.mobile.ads.impl.C22781xu;
import com.yandex.mobile.ads.impl.InterfaceC22211ov;
import com.yandex.mobile.ads.impl.InterfaceC22273pv;
import com.yandex.mobile.ads.impl.h92;
import com.yandex.mobile.ads.impl.j92;
import com.yandex.mobile.ads.impl.rk0;
import com.yandex.mobile.ads.impl.v92;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/yandex/mobile/ads/features/debugpanel/ui/IntegrationInspectorActivity;", "Lcom/yandex/mobile/ads/features/debugpanel/common/BaseActivity;", "Lcom/yandex/mobile/ads/impl/rk0;", "<init>", "()V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class IntegrationInspectorActivity extends BaseActivity<rk0> {

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Lazy f149617d = LazyKt.m150666b(new C21224a());

    /* JADX INFO: renamed from: e */
    @NotNull
    private final Lazy f149618e = LazyKt.m150666b(new C21228e());

    /* JADX INFO: renamed from: f */
    @NotNull
    private final Lazy f149619f = LazyKt.m150666b(new C21227d());

    /* JADX INFO: renamed from: com.yandex.mobile.ads.features.debugpanel.ui.IntegrationInspectorActivity$a */
    static final class C21224a extends Lambda implements Function0<C22270pu> {
        C21224a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Context applicationContext = IntegrationInspectorActivity.this.getApplicationContext();
            Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
            return new C22270pu(applicationContext);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.features.debugpanel.ui.IntegrationInspectorActivity$b */
    /* JADX INFO: loaded from: classes12.dex */
    @DebugMetadata(m151440c = "com.yandex.mobile.ads.features.debugpanel.ui.IntegrationInspectorActivity$setupUiHandlers$1$1", m151441f = "IntegrationInspectorActivity.kt", m151442l = {43}, m151443m = "invokeSuspend")
    static final class C21225b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        int f149621b;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.features.debugpanel.ui.IntegrationInspectorActivity$b$a */
        /* JADX INFO: loaded from: classes9.dex */
        static final class a<T> implements FlowCollector {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ IntegrationInspectorActivity f149623a;

            a(IntegrationInspectorActivity integrationInspectorActivity) {
                this.f149623a = integrationInspectorActivity;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                IntegrationInspectorActivity.m133649b(this.f149623a).m140164a((InterfaceC22273pv) obj);
                return Unit.f175455a;
            }
        }

        C21225b(Continuation<? super C21225b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return IntegrationInspectorActivity.this.new C21225b(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return IntegrationInspectorActivity.this.new C21225b((Continuation) obj2).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f149621b;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Flow<InterfaceC22273pv> flowM140380c = IntegrationInspectorActivity.m133651d(IntegrationInspectorActivity.this).m140380c();
                a aVar = new a(IntegrationInspectorActivity.this);
                this.f149621b = 1;
                if (flowM140380c.collect(aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.features.debugpanel.ui.IntegrationInspectorActivity$c */
    /* JADX INFO: loaded from: classes.dex */
    @DebugMetadata(m151440c = "com.yandex.mobile.ads.features.debugpanel.ui.IntegrationInspectorActivity$setupUiHandlers$1$2", m151441f = "IntegrationInspectorActivity.kt", m151442l = {48}, m151443m = "invokeSuspend")
    static final class C21226c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        int f149624b;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.features.debugpanel.ui.IntegrationInspectorActivity$c$a */
        /* JADX INFO: loaded from: classes11.dex */
        static final class a<T> implements FlowCollector {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ IntegrationInspectorActivity f149626a;

            a(IntegrationInspectorActivity integrationInspectorActivity) {
                this.f149626a = integrationInspectorActivity;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                IntegrationInspectorActivity.m133650c(this.f149626a).m140881a((C22408rv) obj);
                return Unit.f175455a;
            }
        }

        C21226c(Continuation<? super C21226c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return IntegrationInspectorActivity.this.new C21226c(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return IntegrationInspectorActivity.this.new C21226c((Continuation) obj2).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f149624b;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                StateFlow<C22408rv> stateFlowM140381d = IntegrationInspectorActivity.m133651d(IntegrationInspectorActivity.this).m140381d();
                a aVar = new a(IntegrationInspectorActivity.this);
                this.f149624b = 1;
                if (stateFlowM140381d.collect(aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.features.debugpanel.ui.IntegrationInspectorActivity$d */
    static final class C21227d extends Lambda implements Function0<C22341qv> {
        C21227d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new C22341qv(IntegrationInspectorActivity.this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.features.debugpanel.ui.IntegrationInspectorActivity$e */
    /* JADX INFO: loaded from: classes3.dex */
    static final class C21228e extends Lambda implements Function0<C22466sv> {
        C21228e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            IntegrationInspectorActivity integrationInspectorActivity = IntegrationInspectorActivity.this;
            C21229a c21229a = new C21229a(IntegrationInspectorActivity.m133651d(IntegrationInspectorActivity.this));
            C22781xu c22781xuM139894a = IntegrationInspectorActivity.m133647a(IntegrationInspectorActivity.this).m139894a();
            return new C22466sv(integrationInspectorActivity, c21229a, c22781xuM139894a, new LinearLayoutManager(integrationInspectorActivity, 1, false), new C21432cu(c21229a, c22781xuM139894a, new h92(c21229a, c22781xuM139894a), new v92()));
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C22270pu m133647a(IntegrationInspectorActivity integrationInspectorActivity) {
        return (C22270pu) integrationInspectorActivity.f149617d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m133648a(IntegrationInspectorActivity this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m133643b().m140379a(InterfaceC22211ov.g.f156481a);
    }

    /* JADX INFO: renamed from: b */
    public static final C22341qv m133649b(IntegrationInspectorActivity integrationInspectorActivity) {
        return (C22341qv) integrationInspectorActivity.f149619f.getValue();
    }

    /* JADX INFO: renamed from: c */
    public static final C22466sv m133650c(IntegrationInspectorActivity integrationInspectorActivity) {
        return (C22466sv) integrationInspectorActivity.f149618e.getValue();
    }

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ rk0 m133651d(IntegrationInspectorActivity integrationInspectorActivity) {
        return integrationInspectorActivity.m133643b();
    }

    /* JADX INFO: renamed from: d */
    private final void m133652d() {
        ((ImageButton) findViewById(C21220R.id.toolbar_share_button)).setOnClickListener(new View.OnClickListener() { // from class: com.yandex.mobile.ads.features.debugpanel.ui.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IntegrationInspectorActivity.m133648a(this.f149629b, view);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    private final void m133654e() {
        CoroutineScope f149612a = getF149612a();
        BuildersKt__Builders_commonKt.m158294d(f149612a, null, null, new C21225b(null), 3, null);
        BuildersKt__Builders_commonKt.m158294d(f149612a, null, null, new C21226c(null), 3, null);
    }

    @Override // com.yandex.mobile.ads.features.debugpanel.common.BaseActivity
    @NotNull
    /* JADX INFO: renamed from: c */
    public final j92<rk0> mo133644c() {
        return ((C22270pu) this.f149617d.getValue()).m139895b();
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        m133643b().m140379a(InterfaceC22211ov.d.f156478a);
    }

    @Override // com.yandex.mobile.ads.features.debugpanel.common.BaseActivity, android.app.Activity
    protected final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C21220R.layout.activity_debug);
        m133652d();
        m133643b().m140379a(InterfaceC22211ov.a.f156475a);
        m133654e();
    }

    @Override // com.yandex.mobile.ads.features.debugpanel.common.BaseActivity, android.app.Activity
    protected final void onDestroy() {
        ((C22270pu) this.f149617d.getValue()).m139894a().m142832a();
        super.onDestroy();
    }
}
