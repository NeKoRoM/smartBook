package com.kursx.smartbook.settings.advanced;

import com.kursx.smartbook.settings.p222vm.event.SettingsUiEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
/* synthetic */ class AdvancedSettingsViewModel$refresh$miniSettings$4 extends FunctionReferenceImpl implements Function1<SettingsUiEvent, Unit> {
    AdvancedSettingsViewModel$refresh$miniSettings$4(Object obj) {
        super(1, obj, AdvancedSettingsViewModel.class, "handleSettingsEvent", "handleSettingsEvent(Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent;)V", 0);
    }

    /* JADX INFO: renamed from: M */
    public final void m107059M(SettingsUiEvent p2) {
        Intrinsics.m151744j(p2, "p0");
        ((AdvancedSettingsViewModel) this.receiver).m108085q(p2);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m107059M((SettingsUiEvent) obj);
        return Unit.f175455a;
    }
}
