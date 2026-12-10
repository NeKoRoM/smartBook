package com.google.android.gms.internal.ads;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.p211db.model.Word;
import java.io.UnsupportedEncodingException;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class zzaqu extends zzapp {
    private final Object zza;

    @Nullable
    @GuardedBy
    private final zzapu zzb;

    public zzaqu(int i3, String str, zzapu zzapuVar, @Nullable zzapt zzaptVar) {
        super(i3, str, zzaptVar);
        this.zza = new Object();
        this.zzb = zzapuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzapp
    protected final zzapv zzh(zzapl zzaplVar) {
        String str;
        String str2;
        try {
            byte[] bArr = zzaplVar.zzb;
            Map map = zzaplVar.zzc;
            String str3 = "ISO-8859-1";
            if (map != null && (str2 = (String) map.get("Content-Type")) != null) {
                String[] strArrSplit = str2.split(Word.TAGS_SPLITTER, 0);
                for (int i3 = 1; i3 < strArrSplit.length; i3++) {
                    String[] strArrSplit2 = strArrSplit[i3].trim().split(C14170v8.i.f104242b, 0);
                    if (strArrSplit2.length == 2 && strArrSplit2[0].equals(C13832nb.f102271M)) {
                        str3 = strArrSplit2[1];
                        break;
                    }
                }
            }
            str = new String(bArr, str3);
        } catch (UnsupportedEncodingException unused) {
            str = new String(zzaplVar.zzb);
        }
        return zzapv.zzb(str, zzaqm.zzb(zzaplVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.ads.zzapp
    /* JADX INFO: renamed from: zzz, reason: merged with bridge method [inline-methods] */
    public void zzo(String str) {
        zzapu zzapuVar;
        synchronized (this.zza) {
            zzapuVar = this.zzb;
        }
        zzapuVar.zza(str);
    }
}
