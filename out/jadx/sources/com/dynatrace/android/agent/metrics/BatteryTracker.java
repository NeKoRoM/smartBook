package com.dynatrace.android.agent.metrics;

import android.content.Context;
import android.os.BatteryManager;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.Utility;

/* JADX INFO: loaded from: classes2.dex */
public class BatteryTracker {

    /* JADX INFO: renamed from: a */
    private final BatteryManager f68911a;

    BatteryTracker(BatteryManager batteryManager) {
        this.f68911a = batteryManager;
    }

    /* JADX INFO: renamed from: b */
    public static BatteryTracker m61485b(Context context) {
        try {
            BatteryManager batteryManager = (BatteryManager) context.getSystemService("batterymanager");
            if (batteryManager != null) {
                return new BatteryTracker(batteryManager);
            }
            if (Global.f68523b) {
                Utility.m61509r("BatteryTracker", "unable to track the battery service");
            }
            return null;
        } catch (Exception e3) {
            if (Global.f68523b) {
                Utility.m61510s("BatteryTracker", "unable to track the battery service", e3);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m61486a() {
        try {
            int intProperty = this.f68911a.getIntProperty(4);
            if (intProperty >= 0 && intProperty <= 100) {
                return intProperty;
            }
            if (Global.f68523b) {
                Utility.m61509r("BatteryTracker", "invalid battery level '" + intProperty + "' detected");
            }
            return Integer.MIN_VALUE;
        } catch (Exception e3) {
            if (Global.f68523b) {
                Utility.m61510s("BatteryTracker", "unable to determine the battery level", e3);
            }
            return Integer.MIN_VALUE;
        }
    }
}
