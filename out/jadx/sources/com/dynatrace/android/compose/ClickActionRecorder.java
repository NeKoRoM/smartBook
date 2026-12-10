package com.dynatrace.android.compose;

import com.dynatrace.android.agent.measurement.MeasurementProvider;
import com.dynatrace.android.useraction.ActionNameGenerator;
import com.dynatrace.android.useraction.UserAction;
import com.dynatrace.android.useraction.UserActionFactory;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
public class ClickActionRecorder {

    /* JADX INFO: renamed from: a */
    private final ActionNameGenerator f68987a;

    /* JADX INFO: renamed from: b */
    private final MeasurementProvider f68988b;

    /* JADX INFO: renamed from: c */
    private final UserActionFactory f68989c;

    /* JADX INFO: renamed from: d */
    private final ClickableInfo f68990d;

    public ClickActionRecorder(ActionNameGenerator actionNameGenerator, MeasurementProvider measurementProvider, UserActionFactory userActionFactory, ClickableInfo clickableInfo) {
        this.f68987a = actionNameGenerator;
        this.f68988b = measurementProvider;
        this.f68989c = userActionFactory;
        this.f68990d = clickableInfo;
    }

    /* JADX INFO: renamed from: a */
    public Object m61531a(Function0 function0) {
        UserAction userActionMo61656a = this.f68989c.mo61656a(this.f68987a.mo61530a(), this.f68988b.mo61458a());
        userActionMo61656a.mo61649c("role", String.valueOf(this.f68990d.m61534c()));
        userActionMo61656a.mo61649c("function", this.f68990d.m61532a().getClass().getName());
        userActionMo61656a.mo61649c("type", this.f68990d.m61533b());
        Object objInvoke = function0.invoke();
        userActionMo61656a.mo61648b();
        return objInvoke;
    }
}
