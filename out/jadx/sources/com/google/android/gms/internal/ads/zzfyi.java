package com.google.android.gms.internal.ads;

import com.json.C14170v8;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes10.dex */
abstract class zzfyi implements Map.Entry {
    zzfyi() {
    }

    @Override // java.util.Map.Entry
    public final boolean equals(@CheckForNull Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (zzfwn.zza(getKey(), entry.getKey()) && zzfwn.zza(getValue(), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public abstract Object getKey();

    @Override // java.util.Map.Entry
    public abstract Object getValue();

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        Object value = getValue();
        return (key == null ? 0 : key.hashCode()) ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        return String.valueOf(getKey()) + C14170v8.i.f104242b + String.valueOf(getValue());
    }
}
