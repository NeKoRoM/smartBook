package com.group_ib.sdk;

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
import android.telephony.TelephonyManager;
import com.json.C12918ad;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.o0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C12575o0 implements InterfaceC12576o1 {

    /* JADX INFO: renamed from: b */
    public final MobileSdkService f94348b;

    /* JADX INFO: renamed from: c */
    public TelephonyManager f94349c = null;

    /* JADX INFO: renamed from: d */
    public CellInfo f94350d = null;

    /* JADX INFO: renamed from: f */
    public long f94351f = 0;

    /* JADX INFO: renamed from: com.group_ib.sdk.o0$a */
    /* JADX INFO: loaded from: classes13.dex */
    public class a extends TelephonyManager.CellInfoCallback {
        public a() {
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public final void onCellInfo(List list) {
            C12575o0.this.m89109g(list);
        }
    }

    public C12575o0(MobileSdkService mobileSdkService) {
        this.f94348b = mobileSdkService;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m89102a(CellInfo cellInfo, CellInfoCdma cellInfoCdma) {
        CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
        boolean z2 = true;
        boolean z3 = cellInfo == null || cellInfo.getClass() != cellInfoCdma.getClass();
        if (z3) {
            z2 = z3;
        } else {
            CellIdentityCdma cellIdentity2 = ((CellInfoCdma) cellInfo).getCellIdentity();
            if (cellIdentity.getBasestationId() == cellIdentity2.getBasestationId() && cellIdentity.getNetworkId() == cellIdentity2.getNetworkId() && cellIdentity.getSystemId() == cellIdentity2.getSystemId()) {
                z2 = false;
            }
        }
        if (z2) {
            return new JSONObject().put("type", "cdma").put("t", System.currentTimeMillis()).put("bid", cellIdentity.getBasestationId()).put("nid", cellIdentity.getNetworkId()).put(C12918ad.f95408L0, cellIdentity.getSystemId()).put(C12918ad.f95479q, cellIdentity.getLatitude()).put("lon", cellIdentity.getLongitude());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0072 A[PHI: r6
      0x0072: PHI (r6v3 boolean) = (r6v2 boolean), (r6v15 boolean) binds: [B:10:0x0018, B:18:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: b */
    public static JSONObject m89103b(CellInfo cellInfo, CellInfoGsm cellInfoGsm) throws JSONException {
        CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
        boolean z2 = true;
        boolean z3 = cellInfo == null || cellInfo.getClass() != cellInfoGsm.getClass();
        if (z3) {
            z2 = z3;
        } else {
            CellIdentityGsm cellIdentity2 = ((CellInfoGsm) cellInfo).getCellIdentity();
            z3 = (cellIdentity.getCid() == cellIdentity2.getCid() && cellIdentity.getLac() == cellIdentity2.getLac()) ? false : true;
            if (z3) {
                z2 = z3;
            } else if (Build.VERSION.SDK_INT < 28 ? !(cellIdentity.getMcc() != cellIdentity2.getMcc() || cellIdentity.getMnc() != cellIdentity2.getMnc()) : !(m89108h(cellIdentity.getMccString(), cellIdentity2.getMccString()) || m89108h(cellIdentity.getMncString(), cellIdentity2.getMncString()))) {
                z2 = false;
            }
        }
        if (!z2) {
            return null;
        }
        JSONObject jSONObjectPut = new JSONObject().put("type", "gsm").put("t", System.currentTimeMillis()).put(BidResponsedEx.KEY_CID, cellIdentity.getCid()).put("lac", cellIdentity.getLac());
        if (Build.VERSION.SDK_INT >= 28) {
            jSONObjectPut.put("mcc", cellIdentity.getMccString());
            jSONObjectPut.put("mnc", cellIdentity.getMncString());
        } else {
            jSONObjectPut.put("mcc", cellIdentity.getMcc());
            jSONObjectPut.put("mnc", cellIdentity.getMnc());
        }
        return jSONObjectPut;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0072 A[PHI: r6
      0x0072: PHI (r6v3 boolean) = (r6v2 boolean), (r6v15 boolean) binds: [B:10:0x0018, B:18:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: c */
    public static JSONObject m89104c(CellInfo cellInfo, CellInfoLte cellInfoLte) throws JSONException {
        CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
        boolean z2 = true;
        boolean z3 = cellInfo == null || cellInfo.getClass() != cellInfoLte.getClass();
        if (z3) {
            z2 = z3;
        } else {
            CellIdentityLte cellIdentity2 = ((CellInfoLte) cellInfo).getCellIdentity();
            z3 = (cellIdentity.getCi() == cellIdentity2.getCi() && cellIdentity.getTac() == cellIdentity2.getTac()) ? false : true;
            if (z3) {
                z2 = z3;
            } else if (Build.VERSION.SDK_INT < 28 ? !(cellIdentity.getMcc() != cellIdentity2.getMcc() || cellIdentity.getMnc() != cellIdentity2.getMnc()) : !(m89108h(cellIdentity.getMccString(), cellIdentity2.getMccString()) || m89108h(cellIdentity.getMncString(), cellIdentity2.getMncString()))) {
                z2 = false;
            }
        }
        if (!z2) {
            return null;
        }
        JSONObject jSONObjectPut = new JSONObject().put("type", "lte").put("t", System.currentTimeMillis()).put("ci", cellIdentity.getCi()).put("tac", cellIdentity.getTac());
        if (Build.VERSION.SDK_INT >= 28) {
            jSONObjectPut.put("mcc", cellIdentity.getMccString());
            jSONObjectPut.put("mnc", cellIdentity.getMncString());
        } else {
            jSONObjectPut.put("mcc", cellIdentity.getMcc());
            jSONObjectPut.put("mnc", cellIdentity.getMnc());
        }
        return jSONObjectPut;
    }

    /* JADX INFO: renamed from: d */
    public static JSONObject m89105d(CellInfo cellInfo, CellInfoNr cellInfoNr) {
        CellIdentityNr cellIdentityNrM89122a = AbstractC12581p2.m89122a(cellInfoNr.getCellIdentity());
        boolean z2 = true;
        boolean z3 = cellInfo == null || cellInfo.getClass() != cellInfoNr.getClass();
        if (z3) {
            z2 = z3;
        } else {
            CellIdentityNr cellIdentityNrM89122a2 = AbstractC12581p2.m89122a(AbstractC12613x2.m89190a(cellInfo).getCellIdentity());
            if (cellIdentityNrM89122a.getNci() == cellIdentityNrM89122a2.getNci() && cellIdentityNrM89122a.getTac() == cellIdentityNrM89122a2.getTac() && !m89108h(cellIdentityNrM89122a.getMccString(), cellIdentityNrM89122a2.getMccString()) && !m89108h(cellIdentityNrM89122a.getMncString(), cellIdentityNrM89122a2.getMncString())) {
                z2 = false;
            }
        }
        if (z2) {
            return new JSONObject().put("type", "nr").put("t", System.currentTimeMillis()).put("nci", cellIdentityNrM89122a.getNci()).put("tac", cellIdentityNrM89122a.getTac()).put("mcc", cellIdentityNrM89122a.getMccString()).put("mnc", cellIdentityNrM89122a.getMncString());
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static JSONObject m89106e(CellInfo cellInfo, CellInfoTdscdma cellInfoTdscdma) {
        CellIdentityTdscdma cellIdentity = cellInfoTdscdma.getCellIdentity();
        boolean z2 = true;
        boolean z3 = cellInfo == null || cellInfo.getClass() != cellInfoTdscdma.getClass();
        if (z3) {
            z2 = z3;
        } else {
            CellIdentityTdscdma cellIdentity2 = AbstractC12589r2.m89140a(cellInfo).getCellIdentity();
            if (cellIdentity.getCid() == cellIdentity2.getCid() && cellIdentity.getLac() == cellIdentity2.getLac() && !m89108h(cellIdentity.getMccString(), cellIdentity2.getMccString()) && !m89108h(cellIdentity.getMncString(), cellIdentity2.getMncString())) {
                z2 = false;
            }
        }
        if (z2) {
            return new JSONObject().put("type", "tdscdma").put("t", System.currentTimeMillis()).put(BidResponsedEx.KEY_CID, cellIdentity.getCid()).put("lac", cellIdentity.getLac()).put("mcc", cellIdentity.getMccString()).put("mnc", cellIdentity.getMncString());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0072 A[PHI: r6
      0x0072: PHI (r6v3 boolean) = (r6v2 boolean), (r6v15 boolean) binds: [B:10:0x0018, B:18:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: f */
    public static JSONObject m89107f(CellInfo cellInfo, CellInfoWcdma cellInfoWcdma) throws JSONException {
        CellIdentityWcdma cellIdentity = cellInfoWcdma.getCellIdentity();
        boolean z2 = true;
        boolean z3 = cellInfo == null || cellInfo.getClass() != cellInfoWcdma.getClass();
        if (z3) {
            z2 = z3;
        } else {
            CellIdentityWcdma cellIdentity2 = ((CellInfoWcdma) cellInfo).getCellIdentity();
            z3 = (cellIdentity.getCid() == cellIdentity2.getCid() && cellIdentity.getLac() == cellIdentity2.getLac()) ? false : true;
            if (z3) {
                z2 = z3;
            } else if (Build.VERSION.SDK_INT < 28 ? !(cellIdentity.getMcc() != cellIdentity2.getMcc() || cellIdentity.getMnc() != cellIdentity2.getMnc()) : !(m89108h(cellIdentity.getMccString(), cellIdentity2.getMccString()) || m89108h(cellIdentity.getMncString(), cellIdentity2.getMncString()))) {
                z2 = false;
            }
        }
        if (!z2) {
            return null;
        }
        JSONObject jSONObjectPut = new JSONObject().put("type", "wcdma").put("t", System.currentTimeMillis()).put(BidResponsedEx.KEY_CID, cellIdentity.getCid()).put("lac", cellIdentity.getLac());
        if (Build.VERSION.SDK_INT >= 28) {
            jSONObjectPut.put("mcc", cellIdentity.getMccString());
            jSONObjectPut.put("mnc", cellIdentity.getMncString());
        } else {
            jSONObjectPut.put("mcc", cellIdentity.getMcc());
            jSONObjectPut.put("mnc", cellIdentity.getMnc());
        }
        return jSONObjectPut;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m89108h(String str, String str2) {
        return ((str == null) ^ (str2 == null)) || !(str == null || str.equals(str2));
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88987a() {
        this.f94349c = null;
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88988a(int i3) {
        boolean z2;
        if (i3 == 16) {
            this.f94351f = 0L;
        } else if (i3 == 32) {
            this.f94351f = 9223372036854745807L;
            return;
        } else if (i3 != 256) {
            return;
        }
        if (this.f94349c == null || this.f94351f + 30000 > System.currentTimeMillis() || !C12548i0.m89048e(this.f94348b, "android.permission.ACCESS_FINE_LOCATION")) {
            return;
        }
        synchronized (C12610x.class) {
            if (!C12610x.f94493o) {
                Class<?> cls = null;
                if (Build.VERSION.SDK_INT >= 29) {
                    try {
                        cls = Class.forName("android.telephony.TelephonyManager.CellInfoCallback");
                    } catch (ClassNotFoundException unused) {
                    }
                }
                C12610x.f94494p = cls != null;
                C12610x.f94493o = true;
            }
            z2 = C12610x.f94494p;
        }
        if (z2) {
            this.f94349c.requestCellInfoUpdate(this.f94348b.f94144f, new a());
        } else {
            m89109g(this.f94349c.getAllCellInfo());
        }
        this.f94351f = System.currentTimeMillis();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:62:0x0100 A[Catch: all -> 0x0108, TryCatch #1 {all -> 0x0108, blocks: (B:60:0x00fc, B:62:0x0100, B:65:0x010a, B:67:0x0118, B:68:0x011e), top: B:76:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0118 A[Catch: all -> 0x0108, TryCatch #1 {all -> 0x0108, blocks: (B:60:0x00fc, B:62:0x0100, B:65:0x010a, B:67:0x0118, B:68:0x011e), top: B:76:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0125  */
    /* JADX WARN: Code duplicated, block: B:76:0x00fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:71:0x0125, please report this as an issue */
    /* JADX INFO: renamed from: g */
    public final void m89109g(List list) {
        MobileSdkService mobileSdkService;
        JSONObject jSONObjectM89106e;
        int dbm;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        JSONObject jSONObject = null;
        CellInfo cellInfo = null;
        int i3 = Integer.MIN_VALUE;
        while (it.hasNext()) {
            CellInfo cellInfo2 = (CellInfo) it.next();
            if (cellInfo2.isRegistered()) {
                int i4 = Build.VERSION.SDK_INT;
                if (cellInfo2 instanceof CellInfoGsm) {
                    dbm = ((CellInfoGsm) cellInfo2).getCellSignalStrength().getDbm();
                } else if (cellInfo2 instanceof CellInfoLte) {
                    dbm = ((CellInfoLte) cellInfo2).getCellSignalStrength().getDbm();
                } else if (cellInfo2 instanceof CellInfoCdma) {
                    dbm = ((CellInfoCdma) cellInfo2).getCellSignalStrength().getDbm();
                } else if (cellInfo2 instanceof CellInfoWcdma) {
                    dbm = ((CellInfoWcdma) cellInfo2).getCellSignalStrength().getDbm();
                } else if (i4 < 29) {
                    dbm = Integer.MIN_VALUE;
                } else if (AbstractC12540g2.m89026a(cellInfo2)) {
                    dbm = AbstractC12613x2.m89190a(cellInfo2).getCellSignalStrength().getDbm();
                } else if (AbstractC12621z2.m89201a(cellInfo2)) {
                    dbm = AbstractC12589r2.m89140a(cellInfo2).getCellSignalStrength().getDbm();
                } else {
                    dbm = Integer.MIN_VALUE;
                }
                if (dbm > i3) {
                    cellInfo = cellInfo2;
                    i3 = dbm;
                }
            }
        }
        if (cellInfo != null) {
            CellInfo cellInfo3 = this.f94350d;
            try {
                int i5 = Build.VERSION.SDK_INT;
                if (cellInfo instanceof CellInfoGsm) {
                    jSONObjectM89106e = m89103b(cellInfo3, (CellInfoGsm) cellInfo);
                } else if (cellInfo instanceof CellInfoLte) {
                    jSONObjectM89106e = m89104c(cellInfo3, (CellInfoLte) cellInfo);
                } else if (cellInfo instanceof CellInfoCdma) {
                    jSONObjectM89106e = m89102a(cellInfo3, (CellInfoCdma) cellInfo);
                } else {
                    if (!(cellInfo instanceof CellInfoWcdma)) {
                        if (i5 >= 29) {
                            if (AbstractC12540g2.m89026a(cellInfo)) {
                                jSONObjectM89106e = m89105d(cellInfo3, AbstractC12613x2.m89190a(cellInfo3));
                            } else if (AbstractC12621z2.m89201a(cellInfo)) {
                                jSONObjectM89106e = m89106e(cellInfo3, AbstractC12589r2.m89140a(cellInfo));
                            }
                        }
                        if (jSONObject != null) {
                            this.f94350d = cellInfo;
                            mobileSdkService = this.f94348b;
                            synchronized (mobileSdkService.f94154p) {
                                try {
                                    if (mobileSdkService.f94132F == null) {
                                        mobileSdkService.f94132F = new JSONArray();
                                    }
                                    mobileSdkService.f94132F.put(jSONObject);
                                    if (mobileSdkService.f94132F.length() >= 5) {
                                        mobileSdkService.f94155q.m88978b(false);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (C12572n1.m89096j(5)) {
                                C12572n1.m89100n("CellsProvider", "New cell: " + jSONObject.toString());
                            }
                        }
                    }
                    jSONObjectM89106e = m89107f(cellInfo3, (CellInfoWcdma) cellInfo);
                }
                jSONObject = jSONObjectM89106e;
            } catch (Exception unused) {
            }
            if (jSONObject != null) {
                this.f94350d = cellInfo;
                mobileSdkService = this.f94348b;
                synchronized (mobileSdkService.f94154p) {
                    if (mobileSdkService.f94132F == null) {
                        mobileSdkService.f94132F = new JSONArray();
                    }
                    mobileSdkService.f94132F.put(jSONObject);
                    if (mobileSdkService.f94132F.length() >= 5) {
                        mobileSdkService.f94155q.m88978b(false);
                    }
                    if (C12572n1.m89096j(5)) {
                        C12572n1.m89100n("CellsProvider", "New cell: " + jSONObject.toString());
                    }
                }
            }
        }
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    public final void run() {
        this.f94349c = (TelephonyManager) this.f94348b.getSystemService("phone");
    }
}
