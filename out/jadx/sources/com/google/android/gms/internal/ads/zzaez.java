package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zzaez extends zzafb {
    private long zzb;
    private long[] zzc;
    private long[] zzd;

    public zzaez() {
        super(new zzacm());
        this.zzb = C16907C.TIME_UNSET;
        this.zzc = new long[0];
        this.zzd = new long[0];
    }

    private static Double zzg(zzed zzedVar) {
        return Double.valueOf(Double.longBitsToDouble(zzedVar.zzt()));
    }

    @Nullable
    private static Object zzh(zzed zzedVar, int i3) {
        if (i3 == 0) {
            return zzg(zzedVar);
        }
        if (i3 == 1) {
            return Boolean.valueOf(zzedVar.zzm() == 1);
        }
        if (i3 == 2) {
            return zzi(zzedVar);
        }
        if (i3 != 3) {
            if (i3 == 8) {
                return zzj(zzedVar);
            }
            if (i3 != 10) {
                if (i3 != 11) {
                    return null;
                }
                Date date = new Date((long) zzg(zzedVar).doubleValue());
                zzedVar.zzM(2);
                return date;
            }
            int iZzp = zzedVar.zzp();
            ArrayList arrayList = new ArrayList(iZzp);
            for (int i4 = 0; i4 < iZzp; i4++) {
                Object objZzh = zzh(zzedVar, zzedVar.zzm());
                if (objZzh != null) {
                    arrayList.add(objZzh);
                }
            }
            return arrayList;
        }
        HashMap map = new HashMap();
        while (true) {
            String strZzi = zzi(zzedVar);
            int iZzm = zzedVar.zzm();
            if (iZzm == 9) {
                return map;
            }
            Object objZzh2 = zzh(zzedVar, iZzm);
            if (objZzh2 != null) {
                map.put(strZzi, objZzh2);
            }
        }
    }

    private static String zzi(zzed zzedVar) {
        int iZzq = zzedVar.zzq();
        int iZzd = zzedVar.zzd();
        zzedVar.zzM(iZzq);
        return new String(zzedVar.zzN(), iZzd, iZzq);
    }

    private static HashMap zzj(zzed zzedVar) {
        int iZzp = zzedVar.zzp();
        HashMap map = new HashMap(iZzp);
        for (int i3 = 0; i3 < iZzp; i3++) {
            String strZzi = zzi(zzedVar);
            Object objZzh = zzh(zzedVar, zzedVar.zzm());
            if (objZzh != null) {
                map.put(strZzi, objZzh);
            }
        }
        return map;
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    protected final boolean zza(zzed zzedVar) {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    protected final boolean zzb(zzed zzedVar, long j3) {
        if (zzedVar.zzm() == 2 && "onMetaData".equals(zzi(zzedVar)) && zzedVar.zzb() != 0 && zzedVar.zzm() == 8) {
            HashMap mapZzj = zzj(zzedVar);
            Object obj = mapZzj.get(IronSourceConstants.EVENTS_DURATION);
            if (obj instanceof Double) {
                double dDoubleValue = ((Double) obj).doubleValue();
                if (dDoubleValue > 0.0d) {
                    this.zzb = (long) (dDoubleValue * 1000000.0d);
                }
            }
            Object obj2 = mapZzj.get("keyframes");
            if (obj2 instanceof Map) {
                Map map = (Map) obj2;
                Object obj3 = map.get("filepositions");
                Object obj4 = map.get("times");
                if ((obj3 instanceof List) && (obj4 instanceof List)) {
                    List list = (List) obj3;
                    List list2 = (List) obj4;
                    int size = list2.size();
                    this.zzc = new long[size];
                    this.zzd = new long[size];
                    for (int i3 = 0; i3 < size; i3++) {
                        Object obj5 = list.get(i3);
                        Object obj6 = list2.get(i3);
                        if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                            this.zzc = new long[0];
                            this.zzd = new long[0];
                            break;
                        }
                        this.zzc[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                        this.zzd[i3] = ((Double) obj5).longValue();
                    }
                }
            }
        }
        return false;
    }

    public final long zzc() {
        return this.zzb;
    }

    public final long[] zzd() {
        return this.zzd;
    }

    public final long[] zze() {
        return this.zzc;
    }
}
