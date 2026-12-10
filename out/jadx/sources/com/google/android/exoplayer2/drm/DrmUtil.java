package com.google.android.exoplayer2.drm;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.analytics.AbstractC2665q3;
import com.google.android.exoplayer2.util.Util;
import com.google.android.gms.games.GamesStatusCodes;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class DrmUtil {

    @RequiresApi
    private static final class Api18 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static boolean m69211a(@Nullable Throwable th) {
            return th instanceof DeniedByServerException;
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        public static boolean m69212b(@Nullable Throwable th) {
            return th instanceof NotProvisionedException;
        }
    }

    @RequiresApi
    private static final class Api21 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static boolean m69213a(@Nullable Throwable th) {
            return th instanceof MediaDrm.MediaDrmStateException;
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        public static int m69214b(Throwable th) {
            return Util.m73989Q(Util.m73991R(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    private static final class Api23 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static boolean m69215a(@Nullable Throwable th) {
            return AbstractC2665q3.m34502a(th);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ErrorSource {
    }

    /* JADX INFO: renamed from: a */
    public static int m69210a(Exception exc, int i3) {
        int i4 = Util.f80617a;
        if (i4 >= 21 && Api21.m69213a(exc)) {
            return Api21.m69214b(exc);
        }
        if (i4 >= 23 && Api23.m69215a(exc)) {
            return 6006;
        }
        if (i4 >= 18 && Api18.m69212b(exc)) {
            return 6002;
        }
        if (i4 >= 18 && Api18.m69211a(exc)) {
            return 6007;
        }
        if (exc instanceof UnsupportedDrmException) {
            return 6001;
        }
        if (exc instanceof DefaultDrmSessionManager.MissingSchemeDataException) {
            return 6003;
        }
        if (exc instanceof KeysExpiredException) {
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
