package androidx.media3.common;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.util.Util;
import com.facebook.ads.AdError;
import com.google.android.gms.games.GamesStatusCodes;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes8.dex */
public class PlaybackException extends Exception implements Bundleable {

    /* JADX INFO: renamed from: d */
    private static final String f39287d = Util.m33029t0(0);

    /* JADX INFO: renamed from: f */
    private static final String f39288f = Util.m33029t0(1);

    /* JADX INFO: renamed from: g */
    private static final String f39289g = Util.m33029t0(2);

    /* JADX INFO: renamed from: h */
    private static final String f39290h = Util.m33029t0(3);

    /* JADX INFO: renamed from: i */
    private static final String f39291i = Util.m33029t0(4);

    /* JADX INFO: renamed from: j */
    public static final Bundleable.Creator f39292j = new Bundleable.Creator() { // from class: androidx.media3.common.z
        @Override // androidx.media3.common.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return new PlaybackException(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final int f39293b;

    /* JADX INFO: renamed from: c */
    public final long f39294c;

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ErrorCode {
    }

    protected PlaybackException(Bundle bundle) {
        this(bundle.getString(f39289g), m32141c(bundle), bundle.getInt(f39287d, 1000), bundle.getLong(f39288f, SystemClock.elapsedRealtime()));
    }

    protected PlaybackException(String str, Throwable th, int i3, long j3) {
        super(str, th);
        this.f39293b = i3;
        this.f39294c = j3;
    }

    /* JADX INFO: renamed from: a */
    private static RemoteException m32139a(String str) {
        return new RemoteException(str);
    }

    /* JADX INFO: renamed from: b */
    private static Throwable m32140b(Class cls, String str) {
        return (Throwable) cls.getConstructor(String.class).newInstance(str);
    }

    /* JADX INFO: renamed from: c */
    private static Throwable m32141c(Bundle bundle) {
        String string = bundle.getString(f39290h);
        String string2 = bundle.getString(f39291i);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            Class<?> cls = Class.forName(string, true, PlaybackException.class.getClassLoader());
            Throwable thM32140b = Throwable.class.isAssignableFrom(cls) ? m32140b(cls, string2) : null;
            if (thM32140b != null) {
                return thM32140b;
            }
        } catch (Throwable unused) {
        }
        return m32139a(string2);
    }

    /* JADX INFO: renamed from: e */
    public static String m32142e(int i3) {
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
                                            case 5001:
                                                return "ERROR_CODE_AUDIO_TRACK_INIT_FAILED";
                                            case IronSourceConstants.errorCode_isReadyException /* 5002 */:
                                                return "ERROR_CODE_AUDIO_TRACK_WRITE_FAILED";
                                            case IronSourceConstants.errorCode_loadInProgress /* 5003 */:
                                                return "ERROR_CODE_AUDIO_TRACK_OFFLOAD_WRITE_FAILED";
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
    }

    /* JADX INFO: renamed from: d */
    public final String m32143d() {
        return m32142e(this.f39293b);
    }

    @Override // androidx.media3.common.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(f39287d, this.f39293b);
        bundle.putLong(f39288f, this.f39294c);
        bundle.putString(f39289g, getMessage());
        Throwable cause = getCause();
        if (cause != null) {
            bundle.putString(f39290h, cause.getClass().getName());
            bundle.putString(f39291i, cause.getMessage());
        }
        return bundle;
    }
}
