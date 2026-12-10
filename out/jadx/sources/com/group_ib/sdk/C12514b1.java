package com.group_ib.sdk;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.json.C13977r8;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.b1 */
/* JADX INFO: loaded from: classes6.dex */
public final class C12514b1 extends AbstractC12595t0 {
    public C12514b1(MobileSdkService mobileSdkService) {
        super(mobileSdkService, 29, 0L);
    }

    @Override // com.group_ib.sdk.AbstractC12595t0
    /* JADX INFO: renamed from: a */
    public final void mo88982a(C12568m1 c12568m1) {
        WifiManager wifiManager;
        boolean zContains;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f94432a.getSystemService("connectivity");
            if (connectivityManager == null) {
                return;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                c12568m1.remove("WifiSsid");
                c12568m1.remove("WifiMacAddress");
                return;
            }
            if (activeNetworkInfo.getType() != 1 || (wifiManager = (WifiManager) this.f94432a.getApplicationContext().getSystemService(C13977r8.f102826b)) == null) {
                return;
            }
            if (!C12548i0.m89048e(this.f94432a, "android.permission.ACCESS_COARSE_LOCATION") && !C12548i0.m89048e(this.f94432a, "android.permission.ACCESS_FINE_LOCATION")) {
                return;
            }
            if (C12548i0.m89048e(this.f94432a, "android.permission.ACCESS_WIFI_STATE")) {
                WifiInfo connectionInfo = wifiManager.getConnectionInfo();
                c12568m1.put("WifiBssid", connectionInfo.getBSSID());
                String macAddress = connectionInfo.getMacAddress();
                if (macAddress != null && !macAddress.equals("02:00:00:00:00:00")) {
                    c12568m1.put("WifiMacAddress", macAddress);
                }
                C12517c.b bVar = C12517c.b.AccessPointsCollectionCapability;
                synchronized (C12610x.class) {
                    zContains = C12610x.f94498t.contains(bVar);
                }
                if (zContains) {
                    List<ScanResult> scanResults = wifiManager.getScanResults();
                    String ssid = null;
                    if (scanResults != null && !scanResults.isEmpty()) {
                        JSONArray jSONArray = new JSONArray();
                        for (ScanResult scanResult : scanResults) {
                            JSONObject jSONObjectPut = new JSONObject().put("ssid", scanResult.SSID).put("bssid", scanResult.BSSID).put("rssi", scanResult.level);
                            if (scanResult.BSSID.equals(connectionInfo.getBSSID())) {
                                ssid = scanResult.SSID;
                                c12568m1.put("WifiCapabilities", scanResult.capabilities);
                            }
                            jSONArray.put(jSONObjectPut);
                        }
                        if (C12572n1.m89096j(5)) {
                            C12572n1.m89100n("ParamsNetwork", "AccessPoints changed: " + jSONArray.toString());
                        }
                        this.f94432a.m88958A(jSONArray);
                    }
                    if (ssid == null) {
                        ssid = connectionInfo.getSSID();
                    }
                    c12568m1.put("WifiSsid", ssid);
                }
            }
        } catch (Exception e3) {
            C12572n1.m89095i("ParamsNetwork", "failed to get network params", e3);
        }
    }
}
