package com.google.android.gms.internal.ads;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.provider.CalendarContract;
import android.text.TextUtils;
import com.google.android.gms.ads.impl.C10276R;
import com.google.android.gms.drive.DriveFile;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbsb extends zzbsk {
    private final Map zza;
    private final Context zzb;
    private final String zzc;
    private final long zzd;
    private final long zze;
    private final String zzf;
    private final String zzg;

    public zzbsb(zzcfk zzcfkVar, Map map) {
        super(zzcfkVar, "createCalendarEvent");
        this.zza = map;
        this.zzb = zzcfkVar.zzi();
        this.zzc = zze("description");
        this.zzf = zze("summary");
        this.zzd = zzd("start_ticks");
        this.zze = zzd("end_ticks");
        this.zzg = zze("location");
    }

    private final long zzd(String str) {
        String str2 = (String) this.zza.get(str);
        if (str2 == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str2);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    private final String zze(String str) {
        return TextUtils.isEmpty((CharSequence) this.zza.get(str)) ? "" : (String) this.zza.get(str);
    }

    final Intent zzb() {
        Intent data = new Intent("android.intent.action.EDIT").setData(CalendarContract.Events.CONTENT_URI);
        data.putExtra("title", this.zzc);
        data.putExtra("eventLocation", this.zzg);
        data.putExtra("description", this.zzf);
        long j3 = this.zzd;
        if (j3 > -1) {
            data.putExtra("beginTime", j3);
        }
        long j4 = this.zze;
        if (j4 > -1) {
            data.putExtra("endTime", j4);
        }
        data.setFlags(DriveFile.MODE_READ_ONLY);
        return data;
    }

    public final void zzc() {
        if (this.zzb == null) {
            zzh("Activity context is not available.");
            return;
        }
        com.google.android.gms.ads.internal.zzv.zzq();
        if (!new zzbbv(this.zzb).zzb()) {
            zzh("This feature is not available on the device.");
            return;
        }
        com.google.android.gms.ads.internal.zzv.zzq();
        AlertDialog.Builder builderZzK = com.google.android.gms.ads.internal.util.zzs.zzK(this.zzb);
        Resources resourcesZze = com.google.android.gms.ads.internal.zzv.zzp().zze();
        builderZzK.setTitle(resourcesZze != null ? resourcesZze.getString(C10276R.string.f81142s5) : "Create calendar event");
        builderZzK.setMessage(resourcesZze != null ? resourcesZze.getString(C10276R.string.f81143s6) : "Allow Ad to create a calendar event?");
        builderZzK.setPositiveButton(resourcesZze != null ? resourcesZze.getString(C10276R.string.f81140s3) : "Accept", new zzbrz(this));
        builderZzK.setNegativeButton(resourcesZze != null ? resourcesZze.getString(C10276R.string.f81141s4) : "Decline", new zzbsa(this));
        builderZzK.create().show();
    }
}
