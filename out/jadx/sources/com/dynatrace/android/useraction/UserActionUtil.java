package com.dynatrace.android.useraction;

import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.DTXAutoAction;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.TimeLineProvider;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.measurement.MeasurementPoint;
import com.dynatrace.android.agent.util.Utility;

/* JADX INFO: loaded from: classes.dex */
public final class UserActionUtil {

    /* JADX INFO: renamed from: a */
    private static final String f69136a = Global.f68522a + "UserActionSupplier";

    /* JADX INFO: renamed from: a */
    public static DTXAutoAction m61657a(String str, MeasurementPoint measurementPoint) {
        DTXAutoAction dTXAutoActionM61020Z = DTXAutoAction.m61020Z(str, Session.m61318d(false, measurementPoint.m61457b()), AdkSettings.m60857e().f68353c);
        dTXAutoActionM61020Z.m60993z(measurementPoint.m61457b() - dTXAutoActionM61020Z.m60982o().m61328i());
        dTXAutoActionM61020Z.m60990w(measurementPoint.m61456a());
        return dTXAutoActionM61020Z;
    }

    /* JADX INFO: renamed from: b */
    public static DTXAutoAction m61658b(String str, MeasurementPoint measurementPoint) {
        DTXAutoAction dTXAutoActionM61021a0 = DTXAutoAction.m61021a0();
        if (dTXAutoActionM61021a0 != null && dTXAutoActionM61021a0.m61006J() >= 9) {
            if (Global.f68523b) {
                Utility.m61509r(f69136a, "Maximum depth of actions reached (10). Do not attach lifecycle action to user action '" + dTXAutoActionM61021a0.m60978k() + "'");
            }
            dTXAutoActionM61021a0 = null;
        }
        if (dTXAutoActionM61021a0 == null) {
            dTXAutoActionM61021a0 = DTXAutoAction.m61020Z(str, Session.m61318d(false, measurementPoint.m61457b()), AdkSettings.m60857e().f68353c);
            dTXAutoActionM61021a0.m60993z(measurementPoint.m61457b() - dTXAutoActionM61021a0.m60982o().m61328i());
            dTXAutoActionM61021a0.m60990w(measurementPoint.m61456a());
        }
        dTXAutoActionM61021a0.m61029W();
        dTXAutoActionM61021a0.m60982o().m61336u(TimeLineProvider.m61057a());
        return dTXAutoActionM61021a0;
    }
}
