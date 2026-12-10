package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.div.core.DivConfiguration;
import com.yandex.div.core.view2.Div2View;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wz */
/* JADX INFO: loaded from: classes3.dex */
public final class C22722wz {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22596uz f160701a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final p00 f160702b;

    public C22722wz(@NotNull C22596uz actionHandler, @NotNull p00 divViewCreator) {
        Intrinsics.m151744j(actionHandler, "actionHandler");
        Intrinsics.m151744j(divViewCreator, "divViewCreator");
        this.f160701a = actionHandler;
        this.f160702b = divViewCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Div2View m142593a(@NotNull Context context, @NotNull C22531tz action) {
        String lowerCase;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(action, "action");
        DivConfiguration divConfigurationM120006b = new DivConfiguration.Builder(new C22281pz(context)).m120005a(this.f160701a).m120009e(new o00(context)).m120006b();
        Intrinsics.m151743i(divConfigurationM120006b, "build(...)");
        this.f160702b.getClass();
        Div2View div2ViewM139724a = p00.m139724a(context, divConfigurationM120006b);
        div2ViewM139724a.m121000j0(action.m141256c().m135174b(), action.m141256c().m135175c());
        n91 n91VarM143307a = C22853yp.m143307a(context);
        if (n91VarM143307a == n91.f155840e) {
            lowerCase = "PORTRAIT".toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = n91VarM143307a.name().toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
        }
        div2ViewM139724a.m121003m0("orientation", lowerCase);
        return div2ViewM139724a;
    }
}
