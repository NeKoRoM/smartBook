package com.google.android.gms.internal.ads;

import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfwk {
    private final String zza;
    private final zzfwj zzb;
    private zzfwj zzc;

    /* synthetic */ zzfwk(String str, zzfwl zzfwlVar) {
        zzfwj zzfwjVar = new zzfwj();
        this.zzb = zzfwjVar;
        this.zzc = zzfwjVar;
        str.getClass();
        this.zza = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.zza);
        sb.append('{');
        zzfwj zzfwjVar = this.zzb.zzb;
        String str = "";
        while (zzfwjVar != null) {
            Object obj = zzfwjVar.zza;
            sb.append(str);
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            zzfwjVar = zzfwjVar.zzb;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }

    public final zzfwk zza(@CheckForNull Object obj) {
        zzfwj zzfwjVar = new zzfwj();
        this.zzc.zzb = zzfwjVar;
        this.zzc = zzfwjVar;
        zzfwjVar.zza = obj;
        return this;
    }
}
