package com.google.android.gms.internal.mlkit_translate;

import com.json.C13832nb;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes11.dex */
public abstract class zzw implements Map, Serializable {

    @CheckForNull
    private transient zzy zza;

    @CheckForNull
    private transient zzy zzb;

    @CheckForNull
    private transient zzp zzc;

    zzw() {
    }

    public static zzw zzc() {
        return zzag.zza;
    }

    public static zzw zzd(Object obj, Object obj2) {
        zzl.zza("optional-module-barcode", "com.google.android.gms.vision.barcode");
        return zzag.zzi(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    }

    public static zzw zze(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        zzl.zza("iw", "he");
        zzl.zza(ScarConstants.IN_SIGNAL_KEY, "id");
        zzl.zza("nb", "no");
        return zzag.zzi(3, new Object[]{"iw", "he", ScarConstants.IN_SIGNAL_KEY, "id", "nb", "no"}, null);
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(@CheckForNull Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(@CheckForNull Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    public final boolean equals(@CheckForNull Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    @CheckForNull
    public abstract Object get(@CheckForNull Object obj);

    @Override // java.util.Map
    @CheckForNull
    public final Object getOrDefault(@CheckForNull Object obj, @CheckForNull Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return zzai.zza(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        zzy zzyVar = this.zzb;
        if (zzyVar != null) {
            return zzyVar;
        }
        zzy zzyVarZzg = zzg();
        this.zzb = zzyVarZzg;
        return zzyVarZzg;
    }

    @Override // java.util.Map
    @CheckForNull
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @CheckForNull
    @Deprecated
    public final Object remove(@CheckForNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        if (size < 0) {
            throw new IllegalArgumentException("size cannot be negative but was: " + size);
        }
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb.append('{');
        boolean z2 = true;
        for (Map.Entry entry : entrySet()) {
            if (!z2) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append(C13832nb.f102278T);
            sb.append(entry.getValue());
            z2 = false;
        }
        sb.append('}');
        return sb.toString();
    }

    abstract zzp zza();

    @Override // java.util.Map
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final zzp values() {
        zzp zzpVar = this.zzc;
        if (zzpVar != null) {
            return zzpVar;
        }
        zzp zzpVarZza = zza();
        this.zzc = zzpVarZza;
        return zzpVarZza;
    }

    abstract zzy zzf();

    abstract zzy zzg();

    @Override // java.util.Map
    /* JADX INFO: renamed from: zzh, reason: merged with bridge method [inline-methods] */
    public final zzy entrySet() {
        zzy zzyVar = this.zza;
        if (zzyVar != null) {
            return zzyVar;
        }
        zzy zzyVarZzf = zzf();
        this.zza = zzyVarZzf;
        return zzyVarZzf;
    }
}
