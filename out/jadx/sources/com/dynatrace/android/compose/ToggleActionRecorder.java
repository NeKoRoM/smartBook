package com.dynatrace.android.compose;

import com.dynatrace.android.agent.measurement.MeasurementProvider;
import com.dynatrace.android.useraction.ActionNameGenerator;
import com.dynatrace.android.useraction.UserAction;
import com.dynatrace.android.useraction.UserActionFactory;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
public class ToggleActionRecorder {

    /* JADX INFO: renamed from: a */
    private final ActionNameGenerator f69002a;

    /* JADX INFO: renamed from: b */
    private final MeasurementProvider f69003b;

    /* JADX INFO: renamed from: c */
    private final UserActionFactory f69004c;

    /* JADX INFO: renamed from: d */
    private final ToggleableInfo f69005d;

    public ToggleActionRecorder(ActionNameGenerator actionNameGenerator, MeasurementProvider measurementProvider, UserActionFactory userActionFactory, ToggleableInfo toggleableInfo) {
        this.f69002a = actionNameGenerator;
        this.f69003b = measurementProvider;
        this.f69004c = userActionFactory;
        this.f69005d = toggleableInfo;
    }

    /* JADX INFO: renamed from: a */
    public Object m61538a(Function0 function0) {
        UserAction userActionMo61656a = this.f69004c.mo61656a(this.f69002a.mo61530a(), this.f69003b.mo61458a());
        userActionMo61656a.mo61649c("role", String.valueOf(this.f69005d.m61541a()));
        userActionMo61656a.mo61649c("function", this.f69005d.m61542b());
        userActionMo61656a.mo61649c("state", this.f69005d.m61543c().name());
        userActionMo61656a.mo61649c("type", "toggle");
        Object objInvoke = function0.invoke();
        userActionMo61656a.mo61648b();
        return objInvoke;
    }
}
