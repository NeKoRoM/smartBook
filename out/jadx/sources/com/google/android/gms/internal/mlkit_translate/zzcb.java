package com.google.android.gms.internal.mlkit_translate;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes12.dex */
public class zzcb {
    @Deprecated
    public zzcb() {
    }

    public final String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            zzdc zzdcVar = new zzdc(stringWriter);
            zzdcVar.zzj(zzcj.LENIENT);
            zzcy.zza.zzb(zzdcVar, this);
            return stringWriter.toString();
        } catch (IOException e3) {
            throw new AssertionError(e3);
        }
    }

    public final zzce zzb() {
        if (this instanceof zzce) {
            return (zzce) this;
        }
        throw new IllegalStateException("Not a JSON Object: ".concat(toString()));
    }
}
