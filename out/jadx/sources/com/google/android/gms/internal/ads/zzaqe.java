package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes6.dex */
public class zzaqe implements zzapi {
    protected final zzaqg zza;
    private final zzaqd zzb;

    public zzaqe(zzaqd zzaqdVar) {
        zzaqg zzaqgVar = new zzaqg(4096);
        this.zzb = zzaqdVar;
        this.zza = zzaqgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzapi
    public zzapl zza(zzapp zzappVar) throws Throwable {
        zzaqn zzaqnVarZza;
        byte[] bArr;
        zzaqr zzaqrVar;
        Map mapEmptyMap;
        byte[] byteArray;
        byte[] bArrZzb;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            Collections.emptyList();
            try {
                zzaoy zzaoyVarZzd = zzappVar.zzd();
                if (zzaoyVarZzd == null) {
                    mapEmptyMap = Collections.emptyMap();
                } else {
                    HashMap map = new HashMap();
                    String str = zzaoyVarZzd.zzb;
                    if (str != null) {
                        map.put("If-None-Match", str);
                    }
                    long j3 = zzaoyVarZzd.zzd;
                    if (j3 > 0) {
                        map.put("If-Modified-Since", zzaqm.zzc(j3));
                    }
                    mapEmptyMap = map;
                }
                zzaqnVarZza = this.zzb.zza(zzappVar, mapEmptyMap);
                try {
                    int iZzb = zzaqnVarZza.zzb();
                    List listZzd = zzaqnVarZza.zzd();
                    if (iZzb == 304) {
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        zzaoy zzaoyVarZzd2 = zzappVar.zzd();
                        if (zzaoyVarZzd2 == null) {
                            return new zzapl(304, (byte[]) null, true, jElapsedRealtime2, listZzd);
                        }
                        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                        if (!listZzd.isEmpty()) {
                            Iterator it = listZzd.iterator();
                            while (it.hasNext()) {
                                treeSet.add(((zzaph) it.next()).zza());
                            }
                        }
                        ArrayList arrayList = new ArrayList(listZzd);
                        List list = zzaoyVarZzd2.zzh;
                        if (list != null) {
                            if (!list.isEmpty()) {
                                for (zzaph zzaphVar : zzaoyVarZzd2.zzh) {
                                    if (!treeSet.contains(zzaphVar.zza())) {
                                        arrayList.add(zzaphVar);
                                    }
                                }
                            }
                        } else if (!zzaoyVarZzd2.zzg.isEmpty()) {
                            for (Map.Entry entry : zzaoyVarZzd2.zzg.entrySet()) {
                                if (!treeSet.contains(entry.getKey())) {
                                    arrayList.add(new zzaph((String) entry.getKey(), (String) entry.getValue()));
                                }
                            }
                        }
                        return new zzapl(304, zzaoyVarZzd2.zza, true, jElapsedRealtime2, (List) arrayList);
                    }
                    InputStream inputStreamZzc = zzaqnVarZza.zzc();
                    if (inputStreamZzc != null) {
                        int iZza = zzaqnVarZza.zza();
                        zzaqg zzaqgVar = this.zza;
                        zzaqt zzaqtVar = new zzaqt(zzaqgVar, iZza);
                        try {
                            bArrZzb = zzaqgVar.zzb(1024);
                            while (true) {
                                try {
                                    int i3 = inputStreamZzc.read(bArrZzb);
                                    if (i3 == -1) {
                                        break;
                                    }
                                    zzaqtVar.write(bArrZzb, 0, i3);
                                } catch (Throwable th) {
                                    th = th;
                                    try {
                                        inputStreamZzc.close();
                                    } catch (IOException unused) {
                                        zzaqb.zzd("Error occurred when closing InputStream", new Object[0]);
                                    }
                                    zzaqgVar.zza(bArrZzb);
                                    zzaqtVar.close();
                                    throw th;
                                }
                            }
                            byteArray = zzaqtVar.toByteArray();
                            try {
                                inputStreamZzc.close();
                            } catch (IOException unused2) {
                                zzaqb.zzd("Error occurred when closing InputStream", new Object[0]);
                            }
                            zzaqgVar.zza(bArrZzb);
                            zzaqtVar.close();
                        } catch (Throwable th2) {
                            th = th2;
                            bArrZzb = null;
                        }
                    } else {
                        byteArray = new byte[0];
                    }
                    try {
                        long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        if (zzaqb.zzb || jElapsedRealtime3 > 3000) {
                            zzaqb.zza("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", zzappVar, Long.valueOf(jElapsedRealtime3), byteArray != null ? Integer.valueOf(byteArray.length) : "null", Integer.valueOf(iZzb), Integer.valueOf(zzappVar.zzy().zza()));
                        }
                        if (iZzb < 200 || iZzb > 299) {
                            throw new IOException();
                        }
                        return new zzapl(iZzb, byteArray, false, SystemClock.elapsedRealtime() - jElapsedRealtime, listZzd);
                    } catch (IOException e3) {
                        e = e3;
                        bArr = byteArray;
                    }
                } catch (IOException e4) {
                    e = e4;
                    bArr = null;
                }
            } catch (IOException e5) {
                e = e5;
                zzaqnVarZza = null;
            }
            if (e instanceof SocketTimeoutException) {
                zzaqrVar = new zzaqr("socket", new zzapx(), null);
            } else {
                if (e instanceof MalformedURLException) {
                    throw new RuntimeException("Bad URL ".concat(String.valueOf(zzappVar.zzk())), e);
                }
                if (zzaqnVarZza == null) {
                    throw new zzapm(e);
                }
                int iZzb2 = zzaqnVarZza.zzb();
                zzaqb.zzb("Unexpected response code %d for %s", Integer.valueOf(iZzb2), zzappVar.zzk());
                if (bArr != null) {
                    zzapl zzaplVar = new zzapl(iZzb2, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, zzaqnVarZza.zzd());
                    if (iZzb2 != 401 && iZzb2 != 403) {
                        if (iZzb2 < 400 || iZzb2 > 499) {
                            throw new zzapw(zzaplVar);
                        }
                        throw new zzapc(zzaplVar);
                    }
                    zzaqrVar = new zzaqr("auth", new zzaox(zzaplVar), null);
                } else {
                    zzaqrVar = new zzaqr("network", new zzapk(), null);
                }
            }
            zzaqr zzaqrVar2 = zzaqrVar;
            zzapd zzapdVarZzy = zzappVar.zzy();
            int iZzb3 = zzappVar.zzb();
            try {
                zzapdVarZzy.zzc(zzaqrVar2.zzb);
                zzappVar.zzm(String.format("%s-retry [timeout=%s]", zzaqrVar2.zza, Integer.valueOf(iZzb3)));
            } catch (zzapy e6) {
                zzappVar.zzm(String.format("%s-timeout-giveup [timeout=%s]", zzaqrVar2.zza, Integer.valueOf(iZzb3)));
                throw e6;
            }
        }
    }
}
