package com.dynatrace.android.compose;

import androidx.compose.p005ui.semantics.Role;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.TimeLineProvider;
import com.dynatrace.android.agent.measurement.MeasurementProviderImpl;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.useraction.UserActionFactoryImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes12.dex */
public class ClickableComposeCallback implements Function0 {

    /* JADX INFO: renamed from: f */
    private static final String f68991f = Global.f68522a + "ClickableCompose";

    /* JADX INFO: renamed from: b */
    private final Role f68992b;

    /* JADX INFO: renamed from: c */
    private final Function0 f68993c;

    /* JADX INFO: renamed from: d */
    private final String f68994d;

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        if (!Global.f68524c.get()) {
            return this.f68993c.invoke();
        }
        MeasurementProviderImpl measurementProviderImpl = new MeasurementProviderImpl(TimeLineProvider.f68531d);
        UserActionFactoryImpl userActionFactoryImpl = new UserActionFactoryImpl();
        Function0 function0 = this.f68993c;
        if (!(function0 instanceof ToggleableDataProvider)) {
            ClickableInfo clickableInfo = new ClickableInfo(this.f68994d, this.f68992b, function0);
            if (Global.f68523b) {
                Utility.m61509r(f68991f, "onUA: " + clickableInfo);
            }
            return new ClickActionRecorder(new ClassBasedActionNameGenerator(clickableInfo), measurementProviderImpl, userActionFactoryImpl, clickableInfo).m61531a(this.f68993c);
        }
        ToggleableDataProvider toggleableDataProvider = (ToggleableDataProvider) function0;
        ToggleableInfo toggleableInfo = new ToggleableInfo(toggleableDataProvider.mo61540c(), this.f68992b, toggleableDataProvider.mo61539b());
        ClassBasedActionNameGenerator classBasedActionNameGenerator = new ClassBasedActionNameGenerator(toggleableInfo);
        if (Global.f68523b) {
            Utility.m61509r(f68991f, "onUA: " + toggleableInfo);
        }
        return new ToggleActionRecorder(classBasedActionNameGenerator, measurementProviderImpl, userActionFactoryImpl, toggleableInfo).m61538a(this.f68993c);
    }
}
