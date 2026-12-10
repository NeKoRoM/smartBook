package com.applovin.impl;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import androidx.media3.exoplayer.analytics.AbstractC2665q3;
import com.google.android.gms.games.GamesStatusCodes;

/* JADX INFO: renamed from: com.applovin.impl.c7 */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC4240c7 {

    /* JADX INFO: renamed from: com.applovin.impl.c7$a */
    /* JADX INFO: loaded from: classes10.dex */
    private static final class a {
        /* JADX INFO: renamed from: a */
        public static boolean m46794a(Throwable th) {
            return th instanceof DeniedByServerException;
        }

        /* JADX INFO: renamed from: b */
        public static boolean m46795b(Throwable th) {
            return th instanceof NotProvisionedException;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.c7$b */
    /* JADX INFO: loaded from: classes10.dex */
    private static final class b {
        /* JADX INFO: renamed from: a */
        public static boolean m46796a(Throwable th) {
            return th instanceof MediaDrm.MediaDrmStateException;
        }

        /* JADX INFO: renamed from: b */
        public static int m46797b(Throwable th) {
            return AbstractC5117t2.m52557a(AbstractC5288xp.m53917a(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.c7$c */
    private static final class c {
        /* JADX INFO: renamed from: a */
        public static boolean m46798a(Throwable th) {
            return AbstractC2665q3.m34502a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m46793a(Exception exc, int i3) {
        int i4 = AbstractC5288xp.f60487a;
        if (i4 >= 21 && b.m46796a(exc)) {
            return b.m46797b(exc);
        }
        if (i4 >= 23 && c.m46798a(exc)) {
            return 6006;
        }
        if (i4 >= 18 && a.m46795b(exc)) {
            return 6002;
        }
        if (i4 >= 18 && a.m46794a(exc)) {
            return 6007;
        }
        if (exc instanceof C5103sp) {
            return 6001;
        }
        if (exc instanceof C5268x5.e) {
            return 6003;
        }
        if (exc instanceof C5311yb) {
            return 6008;
        }
        if (i3 == 1) {
            return 6006;
        }
        if (i3 == 2) {
            return GamesStatusCodes.STATUS_MULTIPLAYER_ERROR_INVALID_OPERATION;
        }
        if (i3 == 3) {
            return 6002;
        }
        throw new IllegalArgumentException();
    }
}
