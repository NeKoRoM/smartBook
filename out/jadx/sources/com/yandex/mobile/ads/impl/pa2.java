package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.net.Uri;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class pa2 {

    /* JADX INFO: renamed from: g */
    @NotNull
    private static final String f156651g = "https://mobile.yandexadexchange.net";

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22816y6 f156652a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ra2 f156653b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final qj1 f156654c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22771xn f156655d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final x10 f156656e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final rq1 f156657f;

    @JvmOverloads
    public pa2(@NotNull C22816y6 adRequestProvider, @NotNull ra2 requestReporter, @NotNull qj1 requestHelper, @NotNull C22771xn cmpRequestConfigurator, @NotNull x10 encryptedQueryConfigurator, @NotNull rq1 sensitiveModeChecker) {
        Intrinsics.m151744j(adRequestProvider, "adRequestProvider");
        Intrinsics.m151744j(requestReporter, "requestReporter");
        Intrinsics.m151744j(requestHelper, "requestHelper");
        Intrinsics.m151744j(cmpRequestConfigurator, "cmpRequestConfigurator");
        Intrinsics.m151744j(encryptedQueryConfigurator, "encryptedQueryConfigurator");
        Intrinsics.m151744j(sensitiveModeChecker, "sensitiveModeChecker");
        this.f156652a = adRequestProvider;
        this.f156653b = requestReporter;
        this.f156654c = requestHelper;
        this.f156655d = cmpRequestConfigurator;
        this.f156656e = encryptedQueryConfigurator;
        this.f156657f = sensitiveModeChecker;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final na2 m139762a(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull oa2 requestConfiguration, @NotNull Object requestTag, @NotNull qa2 requestListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(requestConfiguration, "requestConfiguration");
        Intrinsics.m151744j(requestTag, "requestTag");
        Intrinsics.m151744j(requestListener, "requestListener");
        String strMo136146a = requestConfiguration.mo136146a();
        String strMo136147b = requestConfiguration.mo136147b();
        C22816y6 c22816y6 = this.f156652a;
        Map<String, String> parameters = requestConfiguration.getParameters();
        c22816y6.getClass();
        HashMap mapM143098a = C22816y6.m143098a(parameters);
        b20 b20VarM136567k = adConfiguration.m136567k();
        String strM134166f = b20VarM136567k.m134166f();
        String strM134163d = b20VarM136567k.m134163d();
        String strM134157a = b20VarM136567k.m134157a();
        if (strM134157a == null || strM134157a.length() == 0) {
            strM134157a = f156651g;
        }
        Uri.Builder builderAppendQueryParameter = Uri.parse(strM134157a).buildUpon().appendPath("v2").appendPath("vmap").appendPath(strMo136146a).appendQueryParameter("video-category-id", strMo136147b);
        this.f156657f.getClass();
        Intrinsics.m151744j(context, "context");
        if (!rq1.m140442a(context)) {
            qj1 qj1Var = this.f156654c;
            Intrinsics.m151741g(builderAppendQueryParameter);
            qj1Var.getClass();
            qj1.m140084a(builderAppendQueryParameter, CommonUrlParts.UUID, strM134166f);
            this.f156654c.getClass();
            qj1.m140084a(builderAppendQueryParameter, "mauid", strM134163d);
        }
        C22771xn c22771xn = this.f156655d;
        Intrinsics.m151741g(builderAppendQueryParameter);
        c22771xn.m142800a(context, builderAppendQueryParameter);
        if (mapM143098a != null) {
            for (Map.Entry entry : mapM143098a.entrySet()) {
                builderAppendQueryParameter.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
        }
        new d20(context, adConfiguration).m135203a(context, builderAppendQueryParameter);
        x10 x10Var = this.f156656e;
        String string = builderAppendQueryParameter.build().toString();
        Intrinsics.m151743i(string, "toString(...)");
        na2 na2Var = new na2(context, adConfiguration, x10Var.m142597a(context, string), new za2(requestListener), requestConfiguration, this.f156653b, new ma2(), c71.m134734a());
        na2Var.m138246b(requestTag);
        return na2Var;
    }
}
