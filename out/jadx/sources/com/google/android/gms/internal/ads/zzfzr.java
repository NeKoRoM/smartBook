package com.google.android.gms.internal.ads;

import com.json.C13832nb;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes14.dex */
public abstract class zzfzr implements Map, Serializable {

    @CheckForNull
    private transient zzfzt zza;

    @CheckForNull
    private transient zzfzt zzb;

    @CheckForNull
    private transient zzfzj zzc;

    zzfzr() {
    }

    public static zzfzr zzc(Map map) {
        Set setEntrySet = map.entrySet();
        zzfzq zzfzqVar = new zzfzq(setEntrySet instanceof Collection ? setEntrySet.size() : 4);
        zzfzqVar.zzb(setEntrySet);
        return zzfzqVar.zzc();
    }

    public static zzfzr zzd() {
        return zzgbf.zza;
    }

    public static zzfzr zze(Object obj, Object obj2) {
        zzfyl.zzb("dialog_not_shown_reason", obj2);
        return zzgbf.zzj(1, new Object[]{"dialog_not_shown_reason", obj2}, null);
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
        return zzgal.zzb(this, obj);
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
        return zzgbq.zza(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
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
        zzfyl.zza(size, "size");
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

    abstract zzfzj zza();

    @Override // java.util.Map
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final zzfzj values() {
        zzfzj zzfzjVar = this.zzc;
        if (zzfzjVar != null) {
            return zzfzjVar;
        }
        zzfzj zzfzjVarZza = zza();
        this.zzc = zzfzjVarZza;
        return zzfzjVarZza;
    }

    abstract zzfzt zzf();

    abstract zzfzt zzg();

    @Override // java.util.Map
    /* JADX INFO: renamed from: zzh, reason: merged with bridge method [inline-methods] */
    public final zzfzt entrySet() {
        zzfzt zzfztVar = this.zza;
        if (zzfztVar != null) {
            return zzfztVar;
        }
        zzfzt zzfztVarZzf = zzf();
        this.zza = zzfztVarZzf;
        return zzfztVarZzf;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: zzi, reason: merged with bridge method [inline-methods] */
    public final zzfzt keySet() {
        zzfzt zzfztVar = this.zzb;
        if (zzfztVar != null) {
            return zzfztVar;
        }
        zzfzt zzfztVarZzg = zzg();
        this.zzb = zzfztVarZzg;
        return zzfztVarZzg;
    }
}
