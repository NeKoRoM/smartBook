package com.google.android.gms.internal.ads;

import android.util.Base64;
import androidx.annotation.Nullable;
import com.json.C14170v8;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public final class zzaed {
    public static int zza(int i3) {
        int i4 = 0;
        while (i3 > 0) {
            i3 >>>= 1;
            i4++;
        }
        return i4;
    }

    @Nullable
    public static zzbd zzb(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            String str = (String) list.get(i3);
            int i4 = zzen.zza;
            String[] strArrSplit = str.split(C14170v8.i.f104242b, 2);
            if (strArrSplit.length != 2) {
                zzdt.zzf("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (strArrSplit[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(zzafr.zzb(new zzed(Base64.decode(strArrSplit[1], 0))));
                } catch (RuntimeException e3) {
                    zzdt.zzg("VorbisUtil", "Failed to parse vorbis picture", e3);
                }
            } else {
                arrayList.add(new zzahi(strArrSplit[0], strArrSplit[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new zzbd(arrayList);
    }

    public static zzaea zzc(zzed zzedVar, boolean z2, boolean z3) throws zzbh {
        if (z2) {
            zzd(3, zzedVar, false);
        }
        String strZzB = zzedVar.zzB((int) zzedVar.zzs(), StandardCharsets.UTF_8);
        int length = strZzB.length();
        long jZzs = zzedVar.zzs();
        String[] strArr = new String[(int) jZzs];
        int length2 = length + 15;
        for (int i3 = 0; i3 < jZzs; i3++) {
            String strZzB2 = zzedVar.zzB((int) zzedVar.zzs(), StandardCharsets.UTF_8);
            strArr[i3] = strZzB2;
            length2 = length2 + 4 + strZzB2.length();
        }
        if (z3 && (zzedVar.zzm() & 1) == 0) {
            throw zzbh.zza("framing bit expected to be set", null);
        }
        return new zzaea(strZzB, strArr, length2 + 1);
    }

    public static boolean zzd(int i3, zzed zzedVar, boolean z2) throws zzbh {
        if (zzedVar.zzb() < 7) {
            if (z2) {
                return false;
            }
            throw zzbh.zza("too short header: " + zzedVar.zzb(), null);
        }
        if (zzedVar.zzm() != i3) {
            if (z2) {
                return false;
            }
            throw zzbh.zza("expected header type ".concat(String.valueOf(Integer.toHexString(i3))), null);
        }
        if (zzedVar.zzm() == 118 && zzedVar.zzm() == 111 && zzedVar.zzm() == 114 && zzedVar.zzm() == 98 && zzedVar.zzm() == 105 && zzedVar.zzm() == 115) {
            return true;
        }
        if (z2) {
            return false;
        }
        throw zzbh.zza("expected characters 'vorbis'", null);
    }
}
