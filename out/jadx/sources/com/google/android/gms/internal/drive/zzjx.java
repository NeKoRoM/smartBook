package com.google.android.gms.internal.drive;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: classes5.dex */
public class zzjx {
    private static volatile boolean zzol;
    private static volatile zzjx zzon;
    private final Map<zza, zzkk.zzd<?, ?>> zzop;
    private static final Class<?> zzom = zzch();
    static final zzjx zzoo = new zzjx(true);

    /* JADX INFO: loaded from: classes7.dex */
    static final class zza {
        private final int number;
        private final Object object;

        zza(Object obj, int i3) {
            this.object = obj;
            this.number = i3;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) obj;
            return this.object == zzaVar.object && this.number == zzaVar.number;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.object) * Settings.DEFAULT_INITIAL_WINDOW_SIZE) + this.number;
        }
    }

    zzjx() {
        this.zzop = new HashMap();
    }

    private zzjx(boolean z2) {
        this.zzop = Collections.emptyMap();
    }

    static zzjx zzcg() {
        return zzki.zza(zzjx.class);
    }

    private static Class<?> zzch() {
        try {
            return Class.forName("com.google.protobuf.Extension");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static zzjx zzci() {
        return zzjw.zzcf();
    }

    public static zzjx zzcj() {
        zzjx zzjxVarZzcg = zzon;
        if (zzjxVarZzcg == null) {
            synchronized (zzjx.class) {
                try {
                    zzjxVarZzcg = zzon;
                    if (zzjxVarZzcg == null) {
                        zzjxVarZzcg = zzjw.zzcg();
                        zzon = zzjxVarZzcg;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzjxVarZzcg;
    }

    public final <ContainingType extends zzlq> zzkk.zzd<ContainingType, ?> zza(ContainingType containingtype, int i3) {
        return (zzkk.zzd) this.zzop.get(new zza(containingtype, i3));
    }
}
