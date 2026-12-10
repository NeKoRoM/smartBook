package ru.yoomoney.sdk.kassa.payments.p472ui;

import android.widget.CompoundButton;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0004H\u0000¨\u0006\u0006"}, m150671d2 = {"onCheckedChangedListener", "", "Lru/yoomoney/sdk/kassa/payments/ui/SwitchWithDescriptionView;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lkotlin/Function1;", "", "library_metricaRealRelease"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SwitchWithDescriptionViewKt {
    public static final void onCheckedChangedListener(@NotNull SwitchWithDescriptionView switchWithDescriptionView, @Nullable final Function1<? super Boolean, Unit> function1) {
        Unit unit;
        Intrinsics.m151744j(switchWithDescriptionView, "<this>");
        if (function1 != null) {
            switchWithDescriptionView.getSwitchView().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: ru.yoomoney.sdk.kassa.payments.ui.h
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                    SwitchWithDescriptionViewKt.onCheckedChangedListener$lambda$1$lambda$0(function1, compoundButton, z2);
                }
            });
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            switchWithDescriptionView.getSwitchView().setOnCheckedChangeListener(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCheckedChangedListener$lambda$1$lambda$0(Function1 function1, CompoundButton compoundButton, boolean z2) {
        function1.invoke(Boolean.valueOf(z2));
    }
}
