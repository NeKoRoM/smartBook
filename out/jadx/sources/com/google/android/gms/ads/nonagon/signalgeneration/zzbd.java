package com.google.android.gms.ads.nonagon.signalgeneration;

import android.os.Bundle;
import android.util.JsonReader;
import com.google.android.gms.internal.ads.zzbcn;
import com.google.android.gms.internal.ads.zzbvx;
import com.google.android.gms.internal.ads.zzdrv;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbd {
    public final String zza;
    public String zzb;
    public zzbvx zzc;
    public Bundle zzd = new Bundle();
    private long zze;
    private long zzf;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x005d  */
    public zzbd(JsonReader jsonReader, zzbvx zzbvxVar) throws IOException {
        zzbvx zzbvxVar2;
        Bundle bundle;
        byte b3;
        this.zze = -1L;
        this.zzf = -1L;
        this.zzc = zzbvxVar;
        HashMap map = new HashMap();
        jsonReader.beginObject();
        String strNextString = "";
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            switch (strNextName == null ? "" : strNextName) {
                case "start_time":
                    b3 = 2;
                    break;
                case "params":
                    b3 = 0;
                    break;
                case "signal_dictionary":
                    b3 = 1;
                    break;
                case "end_time":
                    b3 = 3;
                    break;
                default:
                    b3 = -1;
                    break;
            }
            if (b3 == 0) {
                strNextString = jsonReader.nextString();
            } else if (b3 == 1) {
                map = new HashMap();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    map.put(jsonReader.nextName(), jsonReader.nextString());
                }
                jsonReader.endObject();
            } else if (b3 == 2) {
                this.zze = jsonReader.nextLong();
            } else if (b3 != 3) {
                jsonReader.skipValue();
            } else {
                this.zzf = jsonReader.nextLong();
            }
        }
        this.zza = strNextString;
        jsonReader.endObject();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                this.zzd.putString((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzci)).booleanValue() || (zzbvxVar2 = this.zzc) == null || (bundle = zzbvxVar2.zzm) == null) {
            return;
        }
        bundle.putLong(zzdrv.GET_SIGNALS_SDKCORE_START.zza(), this.zze);
        this.zzc.zzm.putLong(zzdrv.GET_SIGNALS_SDKCORE_END.zza(), this.zzf);
    }
}
