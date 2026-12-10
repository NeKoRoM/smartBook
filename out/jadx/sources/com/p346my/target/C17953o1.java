package com.p346my.target;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.SystemClock;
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
import com.group_ib.sdk.AbstractC12540g2;
import com.group_ib.sdk.AbstractC12581p2;
import com.group_ib.sdk.AbstractC12589r2;
import com.group_ib.sdk.AbstractC12621z2;
import com.json.C13977r8;
import com.p346my.target.common.MyTargetConfig;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.o1 */
/* JADX INFO: loaded from: classes.dex */
public final class C17953o1 extends AbstractC17987q1 {

    /* JADX INFO: renamed from: a */
    public d f128694a = new d(new HashMap(), 0);

    /* JADX INFO: renamed from: com.my.target.o1$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static class a implements b {

        /* JADX INFO: renamed from: a */
        public final String f128695a = "cdma";

        /* JADX INFO: renamed from: b */
        public final int f128696b;

        /* JADX INFO: renamed from: c */
        public final int f128697c;

        /* JADX INFO: renamed from: d */
        public final int f128698d;

        /* JADX INFO: renamed from: e */
        public final int f128699e;

        /* JADX INFO: renamed from: f */
        public final int f128700f;

        /* JADX INFO: renamed from: g */
        public final int f128701g;

        /* JADX INFO: renamed from: h */
        public final int f128702h;

        /* JADX INFO: renamed from: i */
        public final int f128703i;

        /* JADX INFO: renamed from: j */
        public final int f128704j;

        /* JADX INFO: renamed from: k */
        public final int f128705k;

        /* JADX INFO: renamed from: l */
        public final int f128706l;

        /* JADX INFO: renamed from: m */
        public final int f128707m;

        /* JADX INFO: renamed from: n */
        public final int f128708n;

        /* JADX INFO: renamed from: o */
        public final int f128709o;

        /* JADX INFO: renamed from: p */
        public final int f128710p;

        public a(int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f128696b = i3;
            this.f128697c = i4;
            this.f128698d = i5;
            this.f128699e = i6;
            this.f128700f = i7;
            this.f128701g = i8;
            this.f128702h = i9;
            this.f128703i = i10;
            this.f128704j = i11;
            this.f128705k = i12;
            this.f128706l = i13;
            this.f128707m = i14;
            this.f128708n = i15;
            this.f128709o = i16;
            this.f128710p = i17;
        }

        @Override // com.p346my.target.C17953o1.b
        /* JADX INFO: renamed from: a */
        public String mo117501a() {
            return this.f128695a + StringUtils.COMMA + this.f128696b + StringUtils.COMMA + this.f128697c + StringUtils.COMMA + this.f128698d + StringUtils.COMMA + this.f128699e + StringUtils.COMMA + this.f128700f + StringUtils.COMMA + this.f128701g + StringUtils.COMMA + this.f128702h + StringUtils.COMMA + this.f128703i + StringUtils.COMMA + this.f128704j + StringUtils.COMMA + this.f128705k + StringUtils.COMMA + this.f128706l + StringUtils.COMMA + this.f128707m + StringUtils.COMMA + this.f128708n + StringUtils.COMMA + this.f128709o + StringUtils.COMMA + this.f128710p;
        }
    }

    /* JADX INFO: renamed from: com.my.target.o1$b */
    /* JADX INFO: loaded from: classes5.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        String mo117501a();
    }

    /* JADX INFO: renamed from: com.my.target.o1$c */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public List f128711a;

        public c(Context context) {
            b bVarM117503b;
            this.f128711a = null;
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return;
            }
            try {
                boolean z2 = Build.VERSION.SDK_INT < 29 && AbstractC17987q1.m117617a("android.permission.ACCESS_COARSE_LOCATION", context);
                boolean zM117617a = AbstractC17987q1.m117617a("android.permission.ACCESS_FINE_LOCATION", context);
                if (z2 || zM117617a) {
                    List listM117502a = m117502a(telephonyManager);
                    this.f128711a = listM117502a;
                    if ((listM117502a == null || listM117502a.isEmpty()) && (bVarM117503b = m117503b(telephonyManager)) != null) {
                        ArrayList arrayList = new ArrayList();
                        this.f128711a = arrayList;
                        arrayList.add(bVarM117503b);
                    }
                }
            } catch (Throwable th) {
                AbstractC17864ja.m117087a("EnvironmentParamsDataProvider$CellEnvironment: Environment provider error - " + th.getMessage());
            }
        }

        /* JADX INFO: renamed from: a */
        public static List m117502a(TelephonyManager telephonyManager) {
            b eVar;
            List<CellInfo> allCellInfo = telephonyManager.getAllCellInfo();
            if (allCellInfo == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (CellInfo cellInfo : allCellInfo) {
                if (cellInfo.isRegistered()) {
                    if (cellInfo instanceof CellInfoLte) {
                        CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                        CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
                        CellSignalStrengthLte cellSignalStrength = cellInfoLte.getCellSignalStrength();
                        long ci = cellIdentity.getCi();
                        int i3 = Build.VERSION.SDK_INT;
                        eVar = new e("lte", ci, Integer.MAX_VALUE, i3 >= 28 ? cellIdentity.getMccString() : String.valueOf(cellIdentity.getMcc()), i3 >= 28 ? cellIdentity.getMncString() : String.valueOf(cellIdentity.getMnc()), cellSignalStrength.getLevel(), cellSignalStrength.getDbm(), cellSignalStrength.getAsuLevel(), cellSignalStrength.getTimingAdvance(), i3 >= 24 ? cellIdentity.getEarfcn() : Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, cellIdentity.getTac());
                    } else if (cellInfo instanceof CellInfoGsm) {
                        CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
                        CellIdentityGsm cellIdentity2 = cellInfoGsm.getCellIdentity();
                        CellSignalStrengthGsm cellSignalStrength2 = cellInfoGsm.getCellSignalStrength();
                        long cid = cellIdentity2.getCid();
                        int lac = cellIdentity2.getLac();
                        int i4 = Build.VERSION.SDK_INT;
                        eVar = new e("gsm", cid, lac, i4 >= 28 ? cellIdentity2.getMccString() : String.valueOf(cellIdentity2.getMcc()), i4 >= 28 ? cellIdentity2.getMncString() : String.valueOf(cellIdentity2.getMnc()), cellSignalStrength2.getLevel(), cellSignalStrength2.getDbm(), cellSignalStrength2.getAsuLevel(), i4 >= 26 ? cellSignalStrength2.getTimingAdvance() : Integer.MAX_VALUE, Integer.MAX_VALUE, i4 >= 24 ? cellIdentity2.getBsic() : Integer.MAX_VALUE, cellIdentity2.getPsc(), Integer.MAX_VALUE);
                    } else if (cellInfo instanceof CellInfoWcdma) {
                        CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
                        CellIdentityWcdma cellIdentity3 = cellInfoWcdma.getCellIdentity();
                        CellSignalStrengthWcdma cellSignalStrength3 = cellInfoWcdma.getCellSignalStrength();
                        long cid2 = cellIdentity3.getCid();
                        int lac2 = cellIdentity3.getLac();
                        int i5 = Build.VERSION.SDK_INT;
                        eVar = new e("wcdma", cid2, lac2, i5 >= 28 ? cellIdentity3.getMccString() : String.valueOf(cellIdentity3.getMcc()), i5 >= 28 ? cellIdentity3.getMncString() : String.valueOf(cellIdentity3.getMnc()), cellSignalStrength3.getLevel(), cellSignalStrength3.getDbm(), cellSignalStrength3.getAsuLevel(), Integer.MAX_VALUE, i5 >= 24 ? cellIdentity3.getUarfcn() : Integer.MAX_VALUE, Integer.MAX_VALUE, cellIdentity3.getPsc(), Integer.MAX_VALUE);
                    } else if (cellInfo instanceof CellInfoCdma) {
                        CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                        CellIdentityCdma cellIdentity4 = cellInfoCdma.getCellIdentity();
                        CellSignalStrengthCdma cellSignalStrength4 = cellInfoCdma.getCellSignalStrength();
                        eVar = new a(cellIdentity4.getNetworkId(), cellIdentity4.getSystemId(), cellIdentity4.getBasestationId(), cellIdentity4.getLatitude(), cellIdentity4.getLongitude(), cellSignalStrength4.getCdmaLevel(), cellSignalStrength4.getLevel(), cellSignalStrength4.getEvdoLevel(), cellSignalStrength4.getAsuLevel(), cellSignalStrength4.getCdmaDbm(), cellSignalStrength4.getDbm(), cellSignalStrength4.getEvdoDbm(), cellSignalStrength4.getEvdoEcio(), cellSignalStrength4.getCdmaEcio(), cellSignalStrength4.getEvdoSnr());
                    } else {
                        int i6 = Build.VERSION.SDK_INT;
                        if (i6 >= 29 && AbstractC12540g2.m89026a(cellInfo)) {
                            CellIdentityNr cellIdentityNrM89122a = AbstractC12581p2.m89122a(cellInfo.getCellIdentity());
                            CellSignalStrengthNr cellSignalStrengthNrM117563a = AbstractC17965od.m117563a(cellInfo.getCellSignalStrength());
                            eVar = new e("nr", cellIdentityNrM89122a.getNci(), Integer.MAX_VALUE, cellIdentityNrM89122a.getMccString(), cellIdentityNrM89122a.getMncString(), cellSignalStrengthNrM117563a.getLevel(), cellSignalStrengthNrM117563a.getDbm(), cellSignalStrengthNrM117563a.getAsuLevel(), Integer.MAX_VALUE, cellIdentityNrM89122a.getNrarfcn(), Integer.MAX_VALUE, Integer.MAX_VALUE, cellIdentityNrM89122a.getTac());
                        } else if (i6 >= 30 && AbstractC12621z2.m89201a(cellInfo)) {
                            CellIdentityTdscdma cellIdentity5 = AbstractC12589r2.m89140a(cellInfo).getCellIdentity();
                            CellSignalStrengthTdscdma cellSignalStrengthTdscdmaM117991a = AbstractC18049td.m117991a(cellInfo.getCellSignalStrength());
                            eVar = new e("tdscdma", cellIdentity5.getCid(), cellIdentity5.getLac(), cellIdentity5.getMccString(), cellIdentity5.getMncString(), cellSignalStrengthTdscdmaM117991a.getLevel(), cellSignalStrengthTdscdmaM117991a.getDbm(), cellSignalStrengthTdscdmaM117991a.getAsuLevel(), Integer.MAX_VALUE, cellIdentity5.getUarfcn(), Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
                        }
                    }
                    arrayList.add(eVar);
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: b */
        public static b m117503b(TelephonyManager telephonyManager) {
            String str;
            String str2;
            String strSubstring;
            CellLocation cellLocation = telephonyManager.getCellLocation();
            String strSubstring2 = null;
            if (!(cellLocation instanceof GsmCellLocation)) {
                return null;
            }
            GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
            String networkOperator = telephonyManager.getNetworkOperator();
            if (networkOperator == null || networkOperator.length() == 0) {
                str = null;
                str2 = null;
            } else {
                try {
                    strSubstring = networkOperator.substring(0, 3);
                    try {
                        strSubstring2 = networkOperator.substring(3);
                    } catch (Throwable unused) {
                        AbstractC17864ja.m117087a("EnvironmentParamsDataProvider$CellEnvironment: Unable to substring network operator " + networkOperator);
                    }
                } catch (Throwable unused2) {
                    strSubstring = null;
                }
                str2 = strSubstring2;
                str = strSubstring;
            }
            return new e("gsm", gsmCellLocation.getCid(), gsmCellLocation.getLac(), str, str2, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
        }
    }

    /* JADX INFO: renamed from: com.my.target.o1$d */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final Map f128712a;

        /* JADX INFO: renamed from: b */
        public final long f128713b;

        public d(Map map, long j3) {
            this.f128712a = map;
            this.f128713b = j3;
        }

        /* JADX INFO: renamed from: a */
        public long m117504a() {
            return this.f128713b;
        }

        /* JADX INFO: renamed from: b */
        public Map m117505b() {
            return new HashMap(this.f128712a);
        }
    }

    /* JADX INFO: renamed from: com.my.target.o1$e */
    /* JADX INFO: loaded from: classes5.dex */
    public static class e implements b {

        /* JADX INFO: renamed from: a */
        public final String f128714a;

        /* JADX INFO: renamed from: b */
        public final String f128715b;

        /* JADX INFO: renamed from: c */
        public final String f128716c;

        /* JADX INFO: renamed from: d */
        public final long f128717d;

        /* JADX INFO: renamed from: e */
        public final int f128718e;

        /* JADX INFO: renamed from: f */
        public final int f128719f;

        /* JADX INFO: renamed from: g */
        public final int f128720g;

        /* JADX INFO: renamed from: h */
        public final int f128721h;

        /* JADX INFO: renamed from: i */
        public final int f128722i;

        /* JADX INFO: renamed from: j */
        public final int f128723j;

        /* JADX INFO: renamed from: k */
        public final int f128724k;

        /* JADX INFO: renamed from: l */
        public final int f128725l;

        /* JADX INFO: renamed from: m */
        public final int f128726m;

        public e(String str, long j3, int i3, String str2, String str3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
            this.f128714a = str;
            this.f128717d = j3;
            this.f128718e = i3;
            this.f128715b = str2 == null ? String.valueOf(Integer.MAX_VALUE) : str2;
            this.f128716c = str3 == null ? String.valueOf(Integer.MAX_VALUE) : str3;
            this.f128719f = i4;
            this.f128720g = i5;
            this.f128721h = i6;
            this.f128722i = i7;
            this.f128723j = i8;
            this.f128724k = i9;
            this.f128725l = i10;
            this.f128726m = i11;
        }

        @Override // com.p346my.target.C17953o1.b
        /* JADX INFO: renamed from: a */
        public String mo117501a() {
            return this.f128714a + StringUtils.COMMA + this.f128717d + StringUtils.COMMA + this.f128718e + StringUtils.COMMA + this.f128715b + StringUtils.COMMA + this.f128716c + StringUtils.COMMA + this.f128719f + StringUtils.COMMA + this.f128720g + StringUtils.COMMA + this.f128721h + StringUtils.COMMA + this.f128722i + StringUtils.COMMA + this.f128723j + StringUtils.COMMA + this.f128724k + StringUtils.COMMA + this.f128725l + StringUtils.COMMA + this.f128726m;
        }
    }

    /* JADX INFO: renamed from: com.my.target.o1$f */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class f {

        /* JADX INFO: renamed from: a */
        public WifiInfo f128727a;

        /* JADX INFO: renamed from: b */
        public List f128728b;

        public f(Context context) {
            try {
                WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(C13977r8.f102826b);
                if (wifiManager != null && wifiManager.isWifiEnabled()) {
                    this.f128727a = wifiManager.getConnectionInfo();
                    if (Build.VERSION.SDK_INT < 24 || C17953o1.m117493a(context)) {
                        this.f128728b = wifiManager.getScanResults();
                    }
                    List list = this.f128728b;
                    if (list == null) {
                        return;
                    }
                    Collections.sort(list, new Comparator() { // from class: com.my.target.wd
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            return C17953o1.f.m117506a((ScanResult) obj, (ScanResult) obj2);
                        }
                    });
                }
            } catch (Throwable unused) {
                AbstractC17864ja.m117087a("EnvironmentParamsDataProvider$WiFiEnvironment: No permissions for access to wifi state");
            }
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ int m117506a(ScanResult scanResult, ScanResult scanResult2) {
            return scanResult2.level - scanResult.level;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m117493a(Context context) {
        return AbstractC17987q1.m117617a("android.permission.ACCESS_FINE_LOCATION", context) || AbstractC17987q1.m117617a("android.permission.ACCESS_COARSE_LOCATION", context);
    }

    /* JADX INFO: renamed from: b */
    public static void m117494b(Map map, Context context) {
        LocationManager locationManager;
        if (m117493a(context) && (locationManager = (LocationManager) context.getSystemService("location")) != null) {
            Location location = null;
            String str = null;
            long j3 = 0;
            float f3 = Float.MAX_VALUE;
            for (String str2 : locationManager.getAllProviders()) {
                try {
                    Location lastKnownLocation = locationManager.getLastKnownLocation(str2);
                    if (lastKnownLocation != null) {
                        AbstractC17864ja.m117087a("EnvironmentParamsDataProvider: LocationProvider - " + str2);
                        float accuracy = lastKnownLocation.getAccuracy();
                        long time = lastKnownLocation.getTime();
                        if (location == null || (time > j3 && accuracy < f3)) {
                            str = str2;
                            location = lastKnownLocation;
                            f3 = accuracy;
                            j3 = time;
                        }
                    }
                } catch (Throwable unused) {
                    AbstractC17864ja.m117087a("EnvironmentParamsDataProvider: No permissions for get geo data");
                }
            }
            if (location == null) {
                return;
            }
            String str3 = location.getLatitude() + StringUtils.COMMA + location.getLongitude() + StringUtils.COMMA + location.getAccuracy() + StringUtils.COMMA + location.getSpeed() + StringUtils.COMMA + (j3 / 1000);
            map.put("location", str3);
            AbstractC17864ja.m117087a("EnvironmentParamsDataProvider: Location - " + str3);
            map.put("location_provider", str);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized d m117495a() {
        return this.f128694a;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void m117499c(MyTargetConfig myTargetConfig, Context context) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (!myTargetConfig.isTrackingLocationEnabled) {
            synchronized (this) {
                this.f128694a = new d(new HashMap(), SystemClock.uptimeMillis() - jUptimeMillis);
            }
            return;
        }
        HashMap map = new HashMap();
        m117494b(map, context);
        if (myTargetConfig.isTrackingEnvironmentEnabled) {
            m117500c(map, context);
            m117497a(map, context);
        }
        synchronized (this) {
            this.f128694a = new d(map, SystemClock.uptimeMillis() - jUptimeMillis);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117497a(Map map, Context context) {
        List list;
        if (AbstractC17987q1.m117617a("android.permission.ACCESS_COARSE_LOCATION", context) && (list = new c(context).f128711a) != null) {
            int i3 = 0;
            while (i3 < list.size()) {
                StringBuilder sb = new StringBuilder();
                sb.append("cell");
                sb.append(i3 != 0 ? Integer.valueOf(i3) : "");
                map.put(sb.toString(), ((b) list.get(i3)).mo117501a());
                i3++;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized Map m117498b(final MyTargetConfig myTargetConfig, final Context context) {
        d dVarM117495a;
        dVarM117495a = m117495a();
        AbstractC17733c0.m116552d(new Runnable() { // from class: com.my.target.gd
            @Override // java.lang.Runnable
            public final void run() {
                this.f128178b.m117499c(myTargetConfig, context);
            }
        });
        return dVarM117495a.m117505b();
    }

    /* JADX INFO: renamed from: c */
    public final void m117500c(Map map, Context context) {
        if (AbstractC17987q1.m117617a("android.permission.ACCESS_WIFI_STATE", context)) {
            f fVar = new f(context);
            WifiInfo wifiInfo = fVar.f128727a;
            if (wifiInfo != null) {
                String bssid = wifiInfo.getBSSID();
                if (bssid == null) {
                    bssid = "";
                }
                int linkSpeed = wifiInfo.getLinkSpeed();
                int networkId = wifiInfo.getNetworkId();
                int rssi = wifiInfo.getRssi();
                String ssid = wifiInfo.getSSID();
                if (ssid == null) {
                    ssid = "";
                }
                String str = bssid + StringUtils.COMMA + ssid + StringUtils.COMMA + rssi + StringUtils.COMMA + networkId + StringUtils.COMMA + linkSpeed;
                map.put(C13977r8.f102826b, str);
                AbstractC17864ja.m117087a("EnvironmentParamsDataProvider: ip - " + wifiInfo.getIpAddress());
                AbstractC17864ja.m117087a("EnvironmentParamsDataProvider: wifi - " + str);
            }
            List list = fVar.f128728b;
            if (list == null) {
                return;
            }
            int iMin = Math.min(list.size(), 5);
            int i3 = 0;
            while (i3 < iMin) {
                ScanResult scanResult = (ScanResult) list.get(i3);
                AbstractC17864ja.m117087a(scanResult.level + "");
                String str2 = scanResult.BSSID;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = scanResult.SSID;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = str2 + StringUtils.COMMA + str3 + StringUtils.COMMA + scanResult.level;
                StringBuilder sb = new StringBuilder();
                sb.append(C13977r8.f102826b);
                i3++;
                sb.append(i3);
                map.put(sb.toString(), str4);
                AbstractC17864ja.m117087a("EnvironmentParamsDataProvider: wifi" + i3 + " - " + str4);
            }
        }
    }
}
