package com.monetization.ads.exo.drm;

import android.media.DeniedByServerException;
import android.media.NotProvisionedException;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: renamed from: com.monetization.ads.exo.drm.h */
/* JADX INFO: loaded from: classes10.dex */
@RequiresApi
final class C17581h {
    @DoNotInline
    /* JADX INFO: renamed from: a */
    public static boolean m116198a(@Nullable Throwable th) {
        return th instanceof DeniedByServerException;
    }

    @DoNotInline
    /* JADX INFO: renamed from: b */
    public static boolean m116199b(@Nullable Throwable th) {
        return th instanceof NotProvisionedException;
    }
}
