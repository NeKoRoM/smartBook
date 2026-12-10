package com.dynatrace.android.agent.events.lifecycle;

import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.Core;
import com.dynatrace.android.agent.DTXAutoAction;
import com.dynatrace.android.agent.Dynatrace;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.lifecycle.appstart.AppStartAction;
import com.dynatrace.android.lifecycle.appstart.AppStartActionObserver;
import com.dynatrace.android.useraction.AppStartPlaceholderSegment;
import com.dynatrace.android.useraction.UserAction;

/* JADX INFO: loaded from: classes.dex */
public class AppStartActionObserverImpl implements AppStartActionObserver {

    /* JADX INFO: renamed from: b */
    private static final String f68837b = Global.f68522a + "AppStartActionObserverImpl";

    /* JADX INFO: renamed from: a */
    private final AppStartSegmentFactory f68838a = new AppStartSegmentFactory();

    @Override // com.dynatrace.android.lifecycle.appstart.AppStartActionObserver
    /* JADX INFO: renamed from: a */
    public void mo61381a(AppStartAction appStartAction) {
        DTXAutoAction dTXAutoActionM61021a0;
        UserAction userActionM61595c = appStartAction.m61595c();
        if (userActionM61595c == null || userActionM61595c.mo61647a()) {
            if (Global.f68523b) {
                Utility.m61509r(f68837b, "Parent action is not available anymore, discard action '" + appStartAction.m61594b() + "'");
                return;
            }
            return;
        }
        if (!AdkSettings.m60857e().m60859c().f68593m && (dTXAutoActionM61021a0 = DTXAutoAction.m61021a0()) != null) {
            dTXAutoActionM61021a0.m61029W();
        }
        if (Dynatrace.m61039d()) {
            Core.m60956o(this.f68838a.m61402a(appStartAction, userActionM61595c.mo61653g(), userActionM61595c.mo61654h()));
        }
        AppStartPlaceholderSegment appStartPlaceholderSegmentM61596d = appStartAction.m61596d();
        Core.m60953l(appStartPlaceholderSegmentM61596d);
        appStartPlaceholderSegmentM61596d.mo60995d();
        userActionM61595c.mo61651e();
    }
}
