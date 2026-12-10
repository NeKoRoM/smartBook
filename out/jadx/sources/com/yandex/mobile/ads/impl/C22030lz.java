package com.yandex.mobile.ads.impl;

import com.yandex.div.data.DivParsingEnvironment;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div2.DivData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lz */
/* JADX INFO: loaded from: classes4.dex */
public final class C22030lz {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hj1 f155276a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final n00 f155277b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22100mz f155278c;

    public /* synthetic */ C22030lz(hj1 hj1Var) {
        this(hj1Var, new n00(), new C22100mz());
    }

    public C22030lz(@NotNull hj1 reporter, @NotNull n00 divParsingEnvironmentFactory, @NotNull C22100mz divDataFactory) {
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(divParsingEnvironmentFactory, "divParsingEnvironmentFactory");
        Intrinsics.m151744j(divDataFactory, "divDataFactory");
        this.f155276a = reporter;
        this.f155277b = divParsingEnvironmentFactory;
        this.f155278c = divDataFactory;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final DivData m138682a(@NotNull JSONObject card, @Nullable JSONObject jSONObject) {
        Intrinsics.m151744j(card, "card");
        try {
            n00 n00Var = this.f155277b;
            ParsingErrorLogger logger = ParsingErrorLogger.f136306a;
            Intrinsics.m151743i(logger, "LOG");
            n00Var.getClass();
            Intrinsics.m151744j(logger, "logger");
            DivParsingEnvironment environment = new DivParsingEnvironment(logger, null, 2, null);
            if (jSONObject != null) {
                environment.m124170d(jSONObject);
            }
            this.f155278c.getClass();
            Intrinsics.m151744j(environment, "environment");
            Intrinsics.m151744j(card, "card");
            return DivData.INSTANCE.m125486a(environment, card);
        } catch (Throwable th) {
            this.f155276a.reportError("Failed to create DivData", th);
            return null;
        }
    }
}
