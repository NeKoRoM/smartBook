package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class zzebx implements zzfiv {
    private static final Pattern zza = Pattern.compile("([^;]+=[^;]+)(;\\s|$)", 2);
    private final String zzb;
    private final zzfka zzc;
    private final zzfkl zzd;

    public zzebx(String str, zzfkl zzfklVar, zzfka zzfkaVar) {
        this.zzb = str;
        this.zzd = zzfklVar;
        this.zzc = zzfkaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfiv
    public final /* bridge */ /* synthetic */ Object zza(Object obj) throws Exception {
        zzdwn zzdwnVar;
        String strConcat;
        zzebw zzebwVar = (zzebw) obj;
        int iOptInt = zzebwVar.zza.optInt("http_timeout_millis", MBridgeCommon.DEFAULT_LOAD_TIMEOUT);
        zzbvz zzbvzVar = zzebwVar.zzb;
        String strJoin = "";
        if (zzbvzVar.zza() != -2) {
            if (zzbvzVar.zza() == 1) {
                if (zzbvzVar.zzh() != null) {
                    strJoin = TextUtils.join(", ", zzbvzVar.zzh());
                    com.google.android.gms.ads.internal.util.client.zzm.zzg(strJoin);
                }
                zzdwnVar = new zzdwn(2, "Error building request URL: ".concat(String.valueOf(strJoin)));
            } else {
                zzdwnVar = new zzdwn(1);
            }
            zzfkl zzfklVar = this.zzd;
            zzfka zzfkaVar = this.zzc;
            zzfkaVar.zzh(zzdwnVar);
            zzfkaVar.zzg(false);
            zzfklVar.zza(zzfkaVar);
            throw zzdwnVar;
        }
        HashMap map = new HashMap();
        if (zzebwVar.zzb.zzj() && !TextUtils.isEmpty(this.zzb)) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzaW)).booleanValue()) {
                String str = this.zzb;
                if (TextUtils.isEmpty(str)) {
                    strConcat = "";
                } else {
                    Matcher matcher = zza.matcher(str);
                    strConcat = "";
                    while (matcher.find()) {
                        String strGroup = matcher.group(1);
                        if (strGroup != null) {
                            Locale locale = Locale.ROOT;
                            if (strGroup.toLowerCase(locale).startsWith("id=") || strGroup.toLowerCase(locale).startsWith("ide=")) {
                                if (!TextUtils.isEmpty(strConcat)) {
                                    strConcat = strConcat.concat("; ");
                                }
                                strConcat = strConcat.concat(strGroup);
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(strConcat)) {
                    map.put("Cookie", strConcat);
                }
            } else {
                map.put("Cookie", this.zzb);
            }
        }
        if (zzebwVar.zzb.zzk()) {
            zzeby.zza(map, zzebwVar.zza);
        }
        if (zzebwVar.zzb != null && !TextUtils.isEmpty(zzebwVar.zzb.zzf())) {
            strJoin = zzebwVar.zzb.zzf();
        }
        zzfkl zzfklVar2 = this.zzd;
        zzfka zzfkaVar2 = this.zzc;
        zzfkaVar2.zzg(true);
        zzfklVar2.zza(zzfkaVar2);
        return new zzebs(zzebwVar.zzb.zzg(), iOptInt, map, strJoin.getBytes(StandardCharsets.UTF_8), "", zzebwVar.zzb.zzk());
    }
}
