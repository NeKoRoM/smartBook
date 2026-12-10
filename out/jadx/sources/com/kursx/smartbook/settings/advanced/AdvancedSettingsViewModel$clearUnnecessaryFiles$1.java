package com.kursx.smartbook.settings.advanced;

import com.kursx.smartbook.p211db.repository.DividingRepository;
import com.kursx.smartbook.settings.UnnecessaryFilesMigration;
import com.kursx.smartbook.settings.p222vm.effect.AdvancedSettingsEffect;
import com.kursx.smartbook.shared.R;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$clearUnnecessaryFiles$1", m151441f = "AdvancedSettingsViewModel.kt", m151442l = {224, 225}, m151443m = "invokeSuspend")
final class AdvancedSettingsViewModel$clearUnnecessaryFiles$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f115731l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ AdvancedSettingsViewModel f115732m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AdvancedSettingsViewModel$clearUnnecessaryFiles$1(AdvancedSettingsViewModel advancedSettingsViewModel, Continuation continuation) {
        super(2, continuation);
        this.f115732m = advancedSettingsViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final AdvancedSettingsEffect m107012i() {
        return new AdvancedSettingsEffect.ShowToast(R.string.f117711b7);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AdvancedSettingsViewModel$clearUnnecessaryFiles$1(this.f115732m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AdvancedSettingsViewModel$clearUnnecessaryFiles$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f115731l;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            this.f115732m.m108183k(new Function0() { // from class: com.kursx.smartbook.settings.advanced.s
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AdvancedSettingsViewModel$clearUnnecessaryFiles$1.m107012i();
                }
            });
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        UnnecessaryFilesMigration unnecessaryFilesMigration = this.f115732m.unnecessaryFilesMigration;
        this.f115731l = 1;
        if (unnecessaryFilesMigration.m106770d(this) == objF) {
            return objF;
        }
        DividingRepository dividingRepository = this.f115732m.dividingRepository;
        this.f115731l = 2;
        if (dividingRepository.m101573d(this) == objF) {
            return objF;
        }
        this.f115732m.m108183k(new Function0() { // from class: com.kursx.smartbook.settings.advanced.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdvancedSettingsViewModel$clearUnnecessaryFiles$1.m107012i();
            }
        });
        return Unit.f175455a;
    }
}
