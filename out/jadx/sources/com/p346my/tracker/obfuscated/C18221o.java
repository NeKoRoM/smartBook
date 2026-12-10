package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityNr;
import android.telephony.CellIdentityTdscdma;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoTdscdma;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.CellSignalStrengthCdma;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthNr;
import android.telephony.CellSignalStrengthTdscdma;
import android.telephony.CellSignalStrengthWcdma;
import android.telephony.TelephonyManager;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import com.group_ib.sdk.AbstractC12540g2;
import com.group_ib.sdk.AbstractC12581p2;
import com.group_ib.sdk.AbstractC12589r2;
import com.group_ib.sdk.AbstractC12613x2;
import com.group_ib.sdk.AbstractC12621z2;
import com.json.C13977r8;
import com.p346my.target.AbstractC17965od;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.o */
/* JADX INFO: loaded from: classes8.dex */
public final class C18221o {

    /* JADX INFO: renamed from: b */
    public static int f130006b = 5;

    /* JADX INFO: renamed from: a */
    private volatile boolean f130007a = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m118727a(ScanResult scanResult, ScanResult scanResult2) {
        return Integer.compare(scanResult2.level, scanResult.level);
    }

    /* JADX INFO: renamed from: a */
    static void m118728a(C18242s0 c18242s0, Context context) {
        List<CellInfo> allCellInfo;
        if (Build.VERSION.SDK_INT < 29) {
            if (!C18222o0.m118745a("android.permission.ACCESS_COARSE_LOCATION", context)) {
                C18276z0.m119114a("EnvironmentParamsDataProvider: can't access information");
                return;
            }
        } else if (!C18222o0.m118745a("android.permission.ACCESS_FINE_LOCATION", context)) {
            C18276z0.m119114a("EnvironmentParamsDataProvider: can't access information");
            return;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null && (allCellInfo = telephonyManager.getAllCellInfo()) != null && !allCellInfo.isEmpty()) {
                boolean z2 = true;
                for (CellInfo cellInfo : allCellInfo) {
                    if (cellInfo.isRegistered()) {
                        if (cellInfo instanceof CellInfoCdma) {
                            m118729a(c18242s0, (CellInfoCdma) cellInfo);
                        } else if (cellInfo instanceof CellInfoGsm) {
                            m118730a(c18242s0, (CellInfoGsm) cellInfo);
                        } else if (cellInfo instanceof CellInfoLte) {
                            m118731a(c18242s0, (CellInfoLte) cellInfo);
                        } else if (cellInfo instanceof CellInfoWcdma) {
                            m118734a(c18242s0, (CellInfoWcdma) cellInfo);
                        } else {
                            int i3 = Build.VERSION.SDK_INT;
                            if (i3 >= 29 && AbstractC12621z2.m89201a(cellInfo)) {
                                m118733a(c18242s0, AbstractC12589r2.m89140a(cellInfo));
                            } else if (i3 >= 29 && AbstractC12540g2.m89026a(cellInfo)) {
                                m118732a(c18242s0, AbstractC12613x2.m89190a(cellInfo));
                            }
                        }
                        z2 = false;
                    }
                }
                if (z2) {
                    m118735a(c18242s0, telephonyManager);
                }
            }
        } catch (Throwable th) {
            C18276z0.m119115a("EnvironmentParamsDataProvider: exception during collecting c-info", th);
        }
    }

    /* JADX INFO: renamed from: a */
    static void m118729a(C18242s0 c18242s0, CellInfoCdma cellInfoCdma) {
        CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
        CellSignalStrengthCdma cellSignalStrength = cellInfoCdma.getCellSignalStrength();
        c18242s0.m118927a(cellIdentity.getNetworkId(), cellIdentity.getSystemId(), cellIdentity.getBasestationId(), cellIdentity.getLatitude(), cellIdentity.getLongitude(), cellSignalStrength.getCdmaLevel(), cellSignalStrength.getCdmaDbm(), cellSignalStrength.getCdmaEcio(), cellSignalStrength.getEvdoLevel(), cellSignalStrength.getEvdoDbm(), cellSignalStrength.getEvdoEcio(), cellSignalStrength.getEvdoSnr());
    }

    /* JADX INFO: renamed from: a */
    static void m118730a(C18242s0 c18242s0, CellInfoGsm cellInfoGsm) {
        CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
        CellSignalStrengthGsm cellSignalStrength = cellInfoGsm.getCellSignalStrength();
        int i3 = Build.VERSION.SDK_INT;
        c18242s0.m118937a(i3 >= 28 ? cellIdentity.getMccString() : String.valueOf(cellIdentity.getMcc()), i3 >= 28 ? cellIdentity.getMncString() : String.valueOf(cellIdentity.getMnc()), cellIdentity.getCid(), cellIdentity.getLac(), i3 >= 24 ? cellIdentity.getArfcn() : Integer.MAX_VALUE, i3 >= 24 ? cellIdentity.getBsic() : Integer.MAX_VALUE, cellSignalStrength.getLevel(), cellSignalStrength.getDbm(), cellSignalStrength.getAsuLevel(), i3 >= 26 ? cellSignalStrength.getTimingAdvance() : Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: a */
    static void m118731a(C18242s0 c18242s0, CellInfoLte cellInfoLte) {
        CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
        CellSignalStrengthLte cellSignalStrength = cellInfoLte.getCellSignalStrength();
        int i3 = Build.VERSION.SDK_INT;
        c18242s0.m118950b(i3 >= 28 ? cellIdentity.getMccString() : String.valueOf(cellIdentity.getMcc()), i3 >= 28 ? cellIdentity.getMncString() : String.valueOf(cellIdentity.getMnc()), cellIdentity.getCi(), cellIdentity.getTac(), i3 >= 24 ? cellIdentity.getEarfcn() : Integer.MAX_VALUE, i3 >= 24 ? cellIdentity.getPci() : Integer.MAX_VALUE, cellSignalStrength.getLevel(), cellSignalStrength.getDbm(), cellSignalStrength.getAsuLevel(), i3 >= 26 ? cellSignalStrength.getTimingAdvance() : Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: a */
    static void m118732a(C18242s0 c18242s0, CellInfoNr cellInfoNr) {
        CellIdentityNr cellIdentityNrM89122a = AbstractC12581p2.m89122a(cellInfoNr.getCellIdentity());
        CellSignalStrengthNr cellSignalStrengthNrM117563a = AbstractC17965od.m117563a(cellInfoNr.getCellSignalStrength());
        c18242s0.m118938a(cellIdentityNrM89122a.getMccString(), cellIdentityNrM89122a.getMncString(), cellIdentityNrM89122a.getNci(), cellIdentityNrM89122a.getTac(), cellIdentityNrM89122a.getNrarfcn(), cellIdentityNrM89122a.getPci(), cellSignalStrengthNrM117563a.getLevel(), cellSignalStrengthNrM117563a.getDbm(), cellSignalStrengthNrM117563a.getAsuLevel());
    }

    /* JADX INFO: renamed from: a */
    static void m118733a(C18242s0 c18242s0, CellInfoTdscdma cellInfoTdscdma) {
        CellIdentityTdscdma cellIdentity = cellInfoTdscdma.getCellIdentity();
        CellSignalStrengthTdscdma cellSignalStrength = cellInfoTdscdma.getCellSignalStrength();
        c18242s0.m118936a(cellIdentity.getMccString(), cellIdentity.getMncString(), cellIdentity.getCid(), cellIdentity.getLac(), cellIdentity.getUarfcn(), cellIdentity.getCpid(), cellSignalStrength.getLevel(), cellSignalStrength.getDbm(), cellSignalStrength.getAsuLevel());
    }

    /* JADX INFO: renamed from: a */
    static void m118734a(C18242s0 c18242s0, CellInfoWcdma cellInfoWcdma) {
        CellIdentityWcdma cellIdentity = cellInfoWcdma.getCellIdentity();
        CellSignalStrengthWcdma cellSignalStrength = cellInfoWcdma.getCellSignalStrength();
        int i3 = Build.VERSION.SDK_INT;
        c18242s0.m118949b(i3 >= 28 ? cellIdentity.getMccString() : String.valueOf(cellIdentity.getMcc()), i3 >= 28 ? cellIdentity.getMncString() : String.valueOf(cellIdentity.getMnc()), cellIdentity.getCid(), cellIdentity.getLac(), i3 >= 24 ? cellIdentity.getUarfcn() : Integer.MAX_VALUE, i3 >= 24 ? cellIdentity.getPsc() : Integer.MAX_VALUE, cellSignalStrength.getLevel(), cellSignalStrength.getDbm(), cellSignalStrength.getAsuLevel());
    }

    /* JADX INFO: renamed from: a */
    static void m118735a(C18242s0 c18242s0, TelephonyManager telephonyManager) {
        String str;
        String str2;
        String strSubstring;
        CellLocation cellLocation = telephonyManager.getCellLocation();
        if (cellLocation instanceof GsmCellLocation) {
            String networkOperator = telephonyManager.getNetworkOperator();
            String strSubstring2 = null;
            if (TextUtils.isEmpty(networkOperator)) {
                str = null;
                str2 = null;
            } else {
                try {
                    strSubstring = networkOperator.substring(0, 3);
                    try {
                        strSubstring2 = networkOperator.substring(3);
                    } catch (Throwable unused) {
                        C18276z0.m119114a("EnvironmentParamsDataProvider: unable to substring network operator " + networkOperator);
                    }
                } catch (Throwable unused2) {
                    strSubstring = null;
                }
                str = strSubstring;
                str2 = strSubstring2;
            }
            GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
            c18242s0.m118937a(str, str2, gsmCellLocation.getCid(), gsmCellLocation.getLac(), Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m118736a(int i3) {
        return Integer.MAX_VALUE != i3;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m118737a(long j3) {
        return Long.MAX_VALUE != j3;
    }

    /* JADX INFO: renamed from: b */
    static void m118739b(C18242s0 c18242s0, Context context) {
        List<ScanResult> scanResults;
        if (C18222o0.m118745a("android.permission.ACCESS_WIFI_STATE", context)) {
            try {
                WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(C13977r8.f102826b);
                if (wifiManager != null && wifiManager.isWifiEnabled()) {
                    WifiInfo connectionInfo = wifiManager.getConnectionInfo();
                    if (connectionInfo != null) {
                        c18242s0.m118935a(connectionInfo.getSSID(), connectionInfo.getBSSID(), connectionInfo.getRssi(), connectionInfo.getNetworkId(), connectionInfo.getLinkSpeed());
                    }
                    if ((Build.VERSION.SDK_INT < 24 || C18222o0.m118745a("android.permission.ACCESS_FINE_LOCATION", context) || C18222o0.m118745a("android.permission.ACCESS_COARSE_LOCATION", context)) && (scanResults = wifiManager.getScanResults()) != null && !scanResults.isEmpty()) {
                        Collections.sort(scanResults, new Comparator() { // from class: com.my.tracker.obfuscated.b2
                            @Override // java.util.Comparator
                            public final int compare(Object obj, Object obj2) {
                                return C18221o.m118727a((ScanResult) obj, (ScanResult) obj2);
                            }
                        });
                        int iMin = Math.min(scanResults.size(), f130006b);
                        for (int i3 = 0; i3 < iMin; i3++) {
                            ScanResult scanResult = scanResults.get(i3);
                            c18242s0.m118934a(scanResult.SSID, scanResult.BSSID, scanResult.level);
                        }
                    }
                }
            } catch (Throwable th) {
                C18276z0.m119115a("EnvironmentParamsDataProvider: exception during collecting w-info", th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118740a(Context context) {
    }

    /* JADX INFO: renamed from: a */
    public void m118741a(boolean z2) {
        this.f130007a = z2;
    }

    /* JADX INFO: renamed from: b */
    public void m118742b(Context context) {
    }

    /* JADX INFO: renamed from: c */
    public void m118743c(C18242s0 c18242s0, Context context) {
        if (this.f130007a) {
            m118728a(c18242s0, context);
            m118739b(c18242s0, context);
        }
    }
}
