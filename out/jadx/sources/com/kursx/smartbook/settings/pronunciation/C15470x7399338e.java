package com.kursx.smartbook.settings.pronunciation;

import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.drive.DriveFile;
import com.kursx.smartbook.settings.p222vm.effect.PronunciationSettingsEffect;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: com.kursx.smartbook.settings.pronunciation.PronunciationFragment$onViewCreated$$inlined$launchAndCollect$default$1 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$launchAndCollect$2"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.pronunciation.PronunciationFragment$onViewCreated$$inlined$launchAndCollect$default$1", m151441f = "PronunciationFragment.kt", m151442l = {59}, m151443m = "invokeSuspend")
public final class C15470x7399338e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f116256l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f116257m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f116258n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ PronunciationFragment f116259o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15470x7399338e(Flow flow, Continuation continuation, PronunciationFragment pronunciationFragment) {
        super(2, continuation);
        this.f116258n = flow;
        this.f116259o = pronunciationFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C15470x7399338e c15470x7399338e = new C15470x7399338e(this.f116258n, continuation, this.f116259o);
        c15470x7399338e.f116257m = obj;
        return c15470x7399338e;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((C15470x7399338e) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f116256l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f116257m;
            Flow flow = this.f116258n;
            final PronunciationFragment pronunciationFragment = this.f116259o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.settings.pronunciation.PronunciationFragment$onViewCreated$$inlined$launchAndCollect$default$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    PronunciationSettingsEffect pronunciationSettingsEffect = (PronunciationSettingsEffect) obj2;
                    if (pronunciationSettingsEffect instanceof PronunciationSettingsEffect.ItemChanged) {
                        RecyclerView.Adapter adapter = pronunciationFragment.m107333V().f116066b.getAdapter();
                        if (adapter != null) {
                            adapter.notifyItemChanged(((PronunciationSettingsEffect.ItemChanged) pronunciationSettingsEffect).getCom.ironsource.v8.h.L java.lang.String());
                        }
                    } else if (pronunciationSettingsEffect instanceof PronunciationSettingsEffect.ShowStore) {
                        Router.DefaultImpls.m108934c(pronunciationFragment.m107336X(), new DestinationActivity.Store(((PronunciationSettingsEffect.ShowStore) pronunciationSettingsEffect).getCom.applovin.sdk.AppLovinEventTypes.USER_VIEWED_PRODUCT java.lang.String()), null, false, false, null, 30, null);
                    } else if (pronunciationSettingsEffect instanceof PronunciationSettingsEffect.AdvancedSettingsActivity) {
                        Intent intent = new Intent();
                        intent.setAction("com.android.settings.TTS_SETTINGS");
                        intent.setFlags(DriveFile.MODE_READ_ONLY);
                        pronunciationFragment.startActivity(intent);
                    } else if (pronunciationSettingsEffect instanceof PronunciationSettingsEffect.ShowVoicesActivity) {
                        pronunciationFragment.startActivity(new Intent(pronunciationFragment.requireContext(), (Class<?>) VoicesActivity.class));
                    } else {
                        if (!(pronunciationSettingsEffect instanceof PronunciationSettingsEffect.OpenLink)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        Router.DefaultImpls.m108933b(pronunciationFragment.m107336X(), ((PronunciationSettingsEffect.OpenLink) pronunciationSettingsEffect).getLink(), null, 2, null);
                    }
                    return Unit.f175455a;
                }
            };
            this.f116256l = 1;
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
