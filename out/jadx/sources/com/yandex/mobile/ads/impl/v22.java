package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.net.Uri;
import com.json.C13832nb;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.Map;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class v22 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final yg1 f159701a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final qj1 f159702b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22771xn f159703c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final rq1 f159704d;

    public v22(@NotNull yg1 randomGenerator, @NotNull qj1 requestHelper, @NotNull C22771xn cmpRequestConfigurator, @NotNull rq1 sensitiveModeChecker) {
        Intrinsics.m151744j(randomGenerator, "randomGenerator");
        Intrinsics.m151744j(requestHelper, "requestHelper");
        Intrinsics.m151744j(cmpRequestConfigurator, "cmpRequestConfigurator");
        Intrinsics.m151744j(sensitiveModeChecker, "sensitiveModeChecker");
        this.f159701a = randomGenerator;
        this.f159702b = requestHelper;
        this.f159703c = cmpRequestConfigurator;
        this.f159704d = sensitiveModeChecker;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final j22 m141867a(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull u22 requestConfiguration, @NotNull Object requestTag, @NotNull n22 requestListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(requestConfiguration, "requestConfiguration");
        Intrinsics.m151744j(requestTag, "requestTag");
        Intrinsics.m151744j(requestListener, "requestListener");
        C22732x6 c22732x6 = new C22732x6(requestConfiguration.m141338a());
        x22 x22Var = new x22(c22732x6);
        Uri.Builder builderAppendQueryParameter = Uri.parse(c22732x6.m142664a().m139989a()).buildUpon().appendQueryParameter(C13832nb.f102271M, C16907C.UTF8_NAME);
        this.f159701a.getClass();
        Uri.Builder builder = builderAppendQueryParameter.appendQueryParameter("rnd", String.valueOf(new Random().nextInt(89999999) + 10000000));
        b20 b20VarM136567k = adConfiguration.m136567k();
        qj1 qj1Var = this.f159702b;
        Intrinsics.m151741g(builder);
        Map<String, String> mapM141339b = requestConfiguration.m141339b();
        qj1Var.getClass();
        Intrinsics.m151744j(builder, "builder");
        if (mapM141339b != null) {
            for (Map.Entry<String, String> entry : mapM141339b.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null && key.length() != 0) {
                    qj1.m140084a(builder, key, value);
                }
            }
        }
        qj1 qj1Var2 = this.f159702b;
        String strM142668e = c22732x6.m142668e();
        qj1Var2.getClass();
        qj1.m140084a(builder, "video-session-id", strM142668e);
        this.f159704d.getClass();
        Intrinsics.m151744j(context, "context");
        if (!rq1.m140442a(context)) {
            qj1 qj1Var3 = this.f159702b;
            String strM134166f = b20VarM136567k.m134166f();
            qj1Var3.getClass();
            qj1.m140084a(builder, CommonUrlParts.UUID, strM134166f);
            qj1 qj1Var4 = this.f159702b;
            String strM134163d = b20VarM136567k.m134163d();
            qj1Var4.getClass();
            qj1.m140084a(builder, "mauid", strM134163d);
        }
        this.f159703c.m142800a(context, builder);
        new d20(context, adConfiguration).m135203a(context, builder);
        String string = builder.build().toString();
        Intrinsics.m151743i(string, "toString(...)");
        j22 j22Var = new j22(context, adConfiguration, string, new za2(requestListener), requestConfiguration, x22Var, new p22(context, adConfiguration.m136573q().mo138625b()));
        j22Var.m138246b(requestTag);
        return j22Var;
    }
}
