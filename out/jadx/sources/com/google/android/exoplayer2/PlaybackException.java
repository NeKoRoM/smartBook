package com.google.android.exoplayer2;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.facebook.ads.AdError;
import com.google.android.exoplayer2.util.Util;
import com.google.android.gms.games.GamesStatusCodes;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class PlaybackException extends Exception implements Bundleable {

    /* JADX INFO: renamed from: d */
    private static final String f73983d = Util.m74051q0(0);

    /* JADX INFO: renamed from: f */
    private static final String f73984f = Util.m74051q0(1);

    /* JADX INFO: renamed from: g */
    private static final String f73985g = Util.m74051q0(2);

    /* JADX INFO: renamed from: h */
    private static final String f73986h = Util.m74051q0(3);

    /* JADX INFO: renamed from: i */
    private static final String f73987i = Util.m74051q0(4);

    /* JADX INFO: renamed from: j */
    public static final Bundleable.Creator f73988j = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.k1
        @Override // com.google.android.exoplayer2.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return new PlaybackException(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final int f73989b;

    /* JADX INFO: renamed from: c */
    public final long f73990c;

    /* JADX INFO: loaded from: classes10.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ErrorCode {
    }

    protected PlaybackException(Bundle bundle) {
        this(bundle.getString(f73985g), m67983c(bundle), bundle.getInt(f73983d, 1000), bundle.getLong(f73984f, SystemClock.elapsedRealtime()));
    }

    protected PlaybackException(String str, Throwable th, int i3, long j3) {
        super(str, th);
        this.f73989b = i3;
        this.f73990c = j3;
    }

    /* JADX INFO: renamed from: a */
    private static RemoteException m67981a(String str) {
        return new RemoteException(str);
    }

    /* JADX INFO: renamed from: b */
    private static Throwable m67982b(Class cls, String str) {
        return (Throwable) cls.getConstructor(String.class).newInstance(str);
    }

    /* JADX INFO: renamed from: c */
    private static Throwable m67983c(Bundle bundle) {
        String string = bundle.getString(f73986h);
        String string2 = bundle.getString(f73987i);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            Class<?> cls = Class.forName(string, true, PlaybackException.class.getClassLoader());
            Throwable thM67982b = Throwable.class.isAssignableFrom(cls) ? m67982b(cls, string2) : null;
            if (thM67982b != null) {
                return thM67982b;
            }
        } catch (Throwable unused) {
        }
        return m67981a(string2);
    }

    /* JADX INFO: renamed from: e */
    public static String m67984e(int i3) {
        if (i3 == 5001) {
            return "ERROR_CODE_AUDIO_TRACK_INIT_FAILED";
        }
        if (i3 == 5002) {
            return "ERROR_CODE_AUDIO_TRACK_WRITE_FAILED";
        }
        if (i3 == 7000) {
            return "ERROR_CODE_VIDEO_FRAME_PROCESSOR_INIT_FAILED";
        }
        if (i3 == 7001) {
            return "ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED";
        }
        switch (i3) {
            case 1000:
                return "ERROR_CODE_UNSPECIFIED";
            case 1001:
                return "ERROR_CODE_REMOTE_ERROR";
            case 1002:
                return "ERROR_CODE_BEHIND_LIVE_WINDOW";
            case 1003:
                return "ERROR_CODE_TIMEOUT";
            case 1004:
                return "ERROR_CODE_FAILED_RUNTIME_CHECK";
            default:
                switch (i3) {
                    case 2000:
                        return "ERROR_CODE_IO_UNSPECIFIED";
                    case 2001:
                        return "ERROR_CODE_IO_NETWORK_CONNECTION_FAILED";
                    case 2002:
                        return "ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT";
                    case 2003:
                        return "ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE";
                    case 2004:
                        return "ERROR_CODE_IO_BAD_HTTP_STATUS";
                    case 2005:
                        return "ERROR_CODE_IO_FILE_NOT_FOUND";
                    case 2006:
                        return "ERROR_CODE_IO_NO_PERMISSION";
                    case 2007:
                        return "ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED";
                    case AdError.REMOTE_ADS_SERVICE_ERROR /* 2008 */:
                        return "ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE";
                    default:
                        switch (i3) {
                            case 3001:
                                return "ERROR_CODE_PARSING_CONTAINER_MALFORMED";
                            case 3002:
                                return "ERROR_CODE_PARSING_MANIFEST_MALFORMED";
                            case 3003:
                                return "ERROR_CODE_PARSING_CONTAINER_UNSUPPORTED";
                            case 3004:
                                return "ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED";
                            default:
                                switch (i3) {
                                    case 4001:
                                        return "ERROR_CODE_DECODER_INIT_FAILED";
                                    case 4002:
                                        return "ERROR_CODE_DECODER_QUERY_FAILED";
                                    case GamesStatusCodes.STATUS_SNAPSHOT_COMMIT_FAILED /* 4003 */:
                                        return "ERROR_CODE_DECODING_FAILED";
                                    case GamesStatusCodes.STATUS_SNAPSHOT_CONFLICT /* 4004 */:
                                        return "ERROR_CODE_DECODING_FORMAT_EXCEEDS_CAPABILITIES";
                                    case 4005:
                                        return "ERROR_CODE_DECODING_FORMAT_UNSUPPORTED";
                                    default:
                                        switch (i3) {
                                            case GamesStatusCodes.STATUS_MULTIPLAYER_ERROR_CREATION_NOT_ALLOWED /* 6000 */:
                                                return "ERROR_CODE_DRM_UNSPECIFIED";
                                            case 6001:
                                                return "ERROR_CODE_DRM_SCHEME_UNSUPPORTED";
                                            case 6002:
                                                return "ERROR_CODE_DRM_PROVISIONING_FAILED";
                                            case 6003:
                                                return "ERROR_CODE_DRM_CONTENT_ERROR";
                                            case GamesStatusCodes.STATUS_MULTIPLAYER_ERROR_INVALID_OPERATION /* 6004 */:
                                                return "ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED";
                                            case 6005:
                                                return "ERROR_CODE_DRM_DISALLOWED_OPERATION";
                                            case 6006:
                                                return "ERROR_CODE_DRM_SYSTEM_ERROR";
                                            case 6007:
                                                return "ERROR_CODE_DRM_DEVICE_REVOKED";
                                            case 6008:
                                                return "ERROR_CODE_DRM_LICENSE_EXPIRED";
                                            default:
                                                return i3 >= 1000000 ? "custom error code" : "invalid error code";
                                        }
                                }
                        }
                }
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m67985d() {
        return m67984e(this.f73989b);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(f73983d, this.f73989b);
        bundle.putLong(f73984f, this.f73990c);
        bundle.putString(f73985g, getMessage());
        Throwable cause = getCause();
        if (cause != null) {
            bundle.putString(f73986h, cause.getClass().getName());
            bundle.putString(f73987i, cause.getMessage());
        }
        return bundle;
    }
}
