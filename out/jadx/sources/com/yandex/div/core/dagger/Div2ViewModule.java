package com.yandex.div.core.dagger;

import com.yandex.div.core.view2.state.DivStateSwitcher;
import com.yandex.yatagan.Module;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/yandex/div/core/dagger/Div2ViewModule;", "", "<init>", "()V", "", "multipleStateChangeEnabled", "Ljavax/inject/Provider;", "Lcom/yandex/div/core/view2/state/DivJoinedStateSwitcher;", "joinedStateSwitcher", "Lcom/yandex/div/core/view2/state/DivMultipleStateSwitcher;", "multipleStateSwitcher", "Lcom/yandex/div/core/view2/state/DivStateSwitcher;", "a", "(ZLjavax/inject/Provider;Ljavax/inject/Provider;)Lcom/yandex/div/core/view2/state/DivStateSwitcher;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@Module
public final class Div2ViewModule {

    /* JADX INFO: renamed from: a */
    public static final Div2ViewModule f131874a = new Div2ViewModule();

    private Div2ViewModule() {
    }

    /* JADX INFO: renamed from: a */
    public static final DivStateSwitcher m120217a(boolean multipleStateChangeEnabled, Provider joinedStateSwitcher, Provider multipleStateSwitcher) {
        Object obj;
        String str;
        Intrinsics.m151744j(joinedStateSwitcher, "joinedStateSwitcher");
        Intrinsics.m151744j(multipleStateSwitcher, "multipleStateSwitcher");
        if (multipleStateChangeEnabled) {
            obj = multipleStateSwitcher.get();
            str = "multipleStateSwitcher.get()";
        } else {
            obj = joinedStateSwitcher.get();
            str = "joinedStateSwitcher.get()";
        }
        Intrinsics.m151743i(obj, str);
        return (DivStateSwitcher) obj;
    }
}
