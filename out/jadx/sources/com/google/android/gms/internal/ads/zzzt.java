package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
final class zzzt implements zzcf {
    public static final /* synthetic */ int zza = 0;

    static {
        zzfxk.zza(new zzfxg() { // from class: com.google.android.gms.internal.ads.zzzs
            @Override // com.google.android.gms.internal.ads.zzfxg
            public final Object zza() {
                int i3 = zzzt.zza;
                try {
                    Class<?> cls = Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                    Object objInvoke = cls.getMethod("build", null).invoke(cls.getConstructor(null).newInstance(null), null);
                    if (objInvoke != null) {
                        return (zzcf) objInvoke;
                    }
                    throw null;
                } catch (Exception e3) {
                    throw new IllegalStateException(e3);
                }
            }
        });
    }

    private zzzt() {
        throw null;
    }

    /* synthetic */ zzzt(zzzz zzzzVar) {
    }
}
