package com.kursx.smartbook.settings.advanced;

import com.kursx.smartbook.settings.p222vm.effect.AdvancedSettingsEffect;
import java.io.File;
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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$processBackup$2", m151441f = "AdvancedSettingsViewModel.kt", m151442l = {232}, m151443m = "invokeSuspend")
final class AdvancedSettingsViewModel$processBackup$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f115733l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ AdvancedSettingsViewModel f115734m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ File f115735n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AdvancedSettingsViewModel$processBackup$2(AdvancedSettingsViewModel advancedSettingsViewModel, File file, Continuation continuation) {
        super(2, continuation);
        this.f115734m = advancedSettingsViewModel;
        this.f115735n = file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Unit m107015k(AdvancedSettingsViewModel advancedSettingsViewModel, final AdvancedSettingsEffect advancedSettingsEffect) {
        advancedSettingsViewModel.m108183k(new Function0() { // from class: com.kursx.smartbook.settings.advanced.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdvancedSettingsViewModel$processBackup$2.m107016o(advancedSettingsEffect);
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final AdvancedSettingsEffect m107016o(AdvancedSettingsEffect advancedSettingsEffect) {
        return advancedSettingsEffect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AdvancedSettingsViewModel$processBackup$2(this.f115734m, this.f115735n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AdvancedSettingsViewModel$processBackup$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f115733l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ImportBackupInteractor importBackupInteractor = this.f115734m.importBackupInteractor;
            File file = this.f115735n;
            final AdvancedSettingsViewModel advancedSettingsViewModel = this.f115734m;
            Function1 function1 = new Function1() { // from class: com.kursx.smartbook.settings.advanced.t
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return AdvancedSettingsViewModel$processBackup$2.m107015k(advancedSettingsViewModel, (AdvancedSettingsEffect) obj2);
                }
            };
            this.f115733l = 1;
            if (importBackupInteractor.m107098k(file, function1, this) == objF) {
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
