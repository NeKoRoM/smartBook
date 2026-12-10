package com.kursx.smartbook.settings.booksettings;

import androidx.fragment.app.FragmentActivity;
import androidx.p507navigation.fragment.FragmentKt;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.server.EmphasisM;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.settings.p222vm.effect.BookSettingsEffect;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.routing.Router;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: com.kursx.smartbook.settings.booksettings.BookSettingsFragment$onViewCreated$$inlined$launchAndCollect$default$1 */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$launchAndCollect$2"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.booksettings.BookSettingsFragment$onViewCreated$$inlined$launchAndCollect$default$1", m151441f = "BookSettingsFragment.kt", m151442l = {59}, m151443m = "invokeSuspend")
public final class C15411x2617c3e5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f115920l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f115921m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f115922n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ BookSettingsFragment f115923o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15411x2617c3e5(Flow flow, Continuation continuation, BookSettingsFragment bookSettingsFragment) {
        super(2, continuation);
        this.f115922n = flow;
        this.f115923o = bookSettingsFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C15411x2617c3e5 c15411x2617c3e5 = new C15411x2617c3e5(this.f115922n, continuation, this.f115923o);
        c15411x2617c3e5.f115921m = obj;
        return c15411x2617c3e5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((C15411x2617c3e5) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f115920l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f115921m;
            Flow flow = this.f115922n;
            final BookSettingsFragment bookSettingsFragment = this.f115923o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.settings.booksettings.BookSettingsFragment$onViewCreated$$inlined$launchAndCollect$default$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    BookSettingsEffect bookSettingsEffect = (BookSettingsEffect) obj2;
                    if (bookSettingsEffect instanceof BookSettingsEffect.ItemChanged) {
                        RecyclerView.Adapter adapter = bookSettingsFragment.m107109Y().f116022c.getAdapter();
                        if (adapter != null) {
                            adapter.notifyItemChanged(((BookSettingsEffect.ItemChanged) bookSettingsEffect).getCom.ironsource.v8.h.L java.lang.String());
                        }
                    } else if (bookSettingsEffect instanceof BookSettingsEffect.OpenLink) {
                        Router.DefaultImpls.m108933b(bookSettingsFragment.m107114b0(), ((BookSettingsEffect.OpenLink) bookSettingsEffect).getLink(), null, 2, null);
                    } else if (bookSettingsEffect instanceof BookSettingsEffect.OpenAppSettings) {
                        FragmentKt.m39021a(bookSettingsFragment).m38627Q(R.id.f115313M0);
                    } else if (bookSettingsEffect instanceof BookSettingsEffect.OpenStore) {
                        Router.DefaultImpls.m108934c(bookSettingsFragment.m107114b0(), new DestinationActivity.Store(((BookSettingsEffect.OpenStore) bookSettingsEffect).getCom.applovin.sdk.AppLovinEventTypes.USER_VIEWED_PRODUCT java.lang.String()), null, false, false, null, 30, null);
                    } else if (bookSettingsEffect instanceof BookSettingsEffect.OpenEmphasisManager) {
                        EmphasisM emphasisMM107112Z = bookSettingsFragment.m107112Z();
                        FragmentActivity fragmentActivityRequireActivity = bookSettingsFragment.requireActivity();
                        Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
                        emphasisMM107112Z.mo104212a(fragmentActivityRequireActivity, ((BookSettingsEffect.OpenEmphasisManager) bookSettingsEffect).getBook());
                    } else {
                        if (!(bookSettingsEffect instanceof BookSettingsEffect.ShowOfflineDialog)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        Router.DefaultImpls.m108935d(bookSettingsFragment.m107114b0(), new Router.BottomSheet.Offline(((BookSettingsEffect.ShowOfflineDialog) bookSettingsEffect).getCom.ironsource.fc.c.b java.lang.String()), null, 2, null);
                    }
                    return Unit.f175455a;
                }
            };
            this.f115920l = 1;
            if (flow.collect(flowCollector, this) == objF) {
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
