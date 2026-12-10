package com.kursx.smartbook.settings;

import android.widget.TextView;
import com.kursx.smartbook.common.UserDto;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: com.kursx.smartbook.settings.SettingsFragment$onViewCreated$$inlined$launchAndCollect$default$1 */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$launchAndCollect$2"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.SettingsFragment$onViewCreated$$inlined$launchAndCollect$default$1", m151441f = "SettingsFragment.kt", m151442l = {59}, m151443m = "invokeSuspend")
public final class C15363x2c527b1c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f115489l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f115490m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f115491n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ SettingsFragment f115492o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15363x2c527b1c(Flow flow, Continuation continuation, SettingsFragment settingsFragment) {
        super(2, continuation);
        this.f115491n = flow;
        this.f115492o = settingsFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C15363x2c527b1c c15363x2c527b1c = new C15363x2c527b1c(this.f115491n, continuation, this.f115492o);
        c15363x2c527b1c.f115490m = obj;
        return c15363x2c527b1c;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((C15363x2c527b1c) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f115489l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f115490m;
            Flow flow = this.f115491n;
            final SettingsFragment settingsFragment = this.f115492o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.settings.SettingsFragment$onViewCreated$$inlined$launchAndCollect$default$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    UserDto userDto = (UserDto) obj2;
                    if (userDto != null) {
                        if (Intrinsics.m151739e(userDto.getConfirmed(), Boxing.m151433a(false))) {
                            TextView textView = settingsFragment.m106723f0().f116086h;
                            String email = userDto.getEmail();
                            String string = settingsFragment.getString(com.kursx.smartbook.shared.R.string.f117557K7);
                            Intrinsics.m151743i(string, "getString(...)");
                            String lowerCase = string.toLowerCase(Locale.ROOT);
                            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
                            textView.setText(email + " (" + lowerCase + ")");
                        } else {
                            UserDto userDto2 = (UserDto) settingsFragment.m106736i0().getUser().getValue();
                            String email2 = userDto2 != null ? userDto2.getEmail() : null;
                            if (email2 == null || email2.length() == 0) {
                                settingsFragment.m106723f0().f116086h.setText(settingsFragment.getString(com.kursx.smartbook.shared.R.string.f117918y4));
                            } else {
                                settingsFragment.m106723f0().f116086h.setText(userDto.getEmail());
                            }
                        }
                        settingsFragment.m106723f0().f116086h.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                    } else {
                        settingsFragment.m106723f0().f116086h.setText(settingsFragment.getString(com.kursx.smartbook.shared.R.string.f117909x4));
                        settingsFragment.m106723f0().f116086h.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.f115281c, 0);
                    }
                    return Unit.f175455a;
                }
            };
            this.f115489l = 1;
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
