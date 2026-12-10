package com.monetization.ads.exo.drm;

import android.media.MediaDrm;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.gms.games.GamesStatusCodes;
import com.google.api.Service;
import com.yandex.mobile.ads.impl.u12;

/* JADX INFO: renamed from: com.monetization.ads.exo.drm.i */
/* JADX INFO: loaded from: classes10.dex */
@RequiresApi
final class C17583i {
    @DoNotInline
    /* JADX INFO: renamed from: a */
    public static boolean m116203a(@Nullable Throwable th) {
        return th instanceof MediaDrm.MediaDrmStateException;
    }

    @DoNotInline
    /* JADX INFO: renamed from: b */
    public static int m116204b(Throwable th) {
        int iM141282a = u12.m141282a(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo());
        if (iM141282a != 2 && iM141282a != 4) {
            if (iM141282a != 10) {
                if (iM141282a != 7) {
                    if (iM141282a != 8) {
                        switch (iM141282a) {
                            case 15:
                                break;
                            case 16:
                            case 18:
                                break;
                            case 17:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                                break;
                            default:
                                switch (iM141282a) {
                                    case 24:
                                    case 25:
                                    case 26:
                                    case 27:
                                    case Service.MONITORING_FIELD_NUMBER /* 28 */:
                                        return 6002;
                                    default:
                                        return 6006;
                                }
                        }
                    }
                    return 6003;
                }
            }
            return GamesStatusCodes.STATUS_MULTIPLAYER_ERROR_INVALID_OPERATION;
        }
        return 6005;
    }
}
