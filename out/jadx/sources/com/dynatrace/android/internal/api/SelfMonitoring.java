package com.dynatrace.android.internal.api;

import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.Core;
import com.dynatrace.android.agent.Dynatrace;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.SelfMonitoringSegment;
import com.dynatrace.android.agent.conf.AgentMode;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;

/* JADX INFO: loaded from: classes14.dex */
public class SelfMonitoring {

    /* JADX INFO: renamed from: a */
    private static final String f69014a = Global.f68522a + "SelfMonitoring";

    /* JADX INFO: renamed from: a */
    public static void m61546a(String str, String str2) {
        if (str == null || str.isEmpty() || !Dynatrace.m61039d()) {
            return;
        }
        AdkSettings adkSettingsM60857e = AdkSettings.m60857e();
        if (adkSettingsM60857e.m60861f().m61197D() && adkSettingsM60857e.m60859c().f68584d != AgentMode.APP_MON) {
            Session sessionM61319e = Session.m61319e();
            if (sessionM61319e.m61334o()) {
                return;
            }
            int i3 = adkSettingsM60857e.f68353c;
            if (Global.f68523b) {
                Utility.m61509r(f69014a, "Handle self monitoring event name=\"" + str + "\" payload=\"" + str2 + "\"");
            }
            SelfMonitoringSegment selfMonitoringSegment = new SelfMonitoringSegment(str, str2, sessionM61319e, i3);
            Core.m60946e().m60884b();
            Core.m60956o(selfMonitoringSegment);
            sessionM61319e.m61324a();
        }
    }
}
