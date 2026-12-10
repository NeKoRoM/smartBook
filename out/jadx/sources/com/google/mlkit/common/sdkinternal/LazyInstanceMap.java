package com.google.mlkit.common.sdkinternal;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@KeepForSdk
public abstract class LazyInstanceMap<K, V> {

    @GuardedBy
    private final Map zza = new HashMap();

    protected abstract Object create(Object obj);

    @NonNull
    @KeepForSdk
    public V get(@NonNull K k3) {
        synchronized (this.zza) {
            try {
                if (this.zza.containsKey(k3)) {
                    return (V) this.zza.get(k3);
                }
                V v2 = (V) create(k3);
                this.zza.put(k3, v2);
                return v2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
