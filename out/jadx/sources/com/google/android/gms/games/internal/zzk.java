package com.google.android.gms.games.internal;

import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.games.video.CaptureState;

/* JADX INFO: loaded from: classes12.dex */
final class zzk extends zzbr {
    zzk(BaseImplementation.ResultHolder resultHolder) {
        super(resultHolder);
    }

    @Override // com.google.android.gms.games.internal.zza, com.google.android.gms.games.internal.zzcb
    public final void zze(int i3, Bundle bundle) {
        zzw(new zzaf(new Status(i3), CaptureState.zza(bundle)));
    }
}
