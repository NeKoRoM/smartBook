package com.google.android.gms.games;

import androidx.annotation.NonNull;
import com.facebook.ads.AdError;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.games.zzfp;
import com.unity3d.services.UnityAdsConstants;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
@zzfp
@Deprecated
public final class GamesStatusCodes {

    @zzfp
    public static final int STATUS_ACHIEVEMENT_NOT_INCREMENTAL = 3002;

    @zzfp
    public static final int STATUS_ACHIEVEMENT_UNKNOWN = 3001;

    @zzfp
    public static final int STATUS_ACHIEVEMENT_UNLOCKED = 3003;

    @zzfp
    public static final int STATUS_ACHIEVEMENT_UNLOCK_FAILURE = 3000;

    @zzfp
    public static final int STATUS_APP_MISCONFIGURED = 8;

    @zzfp
    public static final int STATUS_CLIENT_RECONNECT_REQUIRED = 2;

    @zzfp
    public static final int STATUS_GAME_NOT_FOUND = 9;

    @zzfp
    public static final int STATUS_INTERNAL_ERROR = 1;

    @zzfp
    public static final int STATUS_INTERRUPTED = 14;

    @zzfp
    public static final int STATUS_INVALID_REAL_TIME_ROOM_ID = 7002;

    @zzfp
    public static final int STATUS_LICENSE_CHECK_FAILED = 7;

    @zzfp
    public static final int STATUS_MATCH_ERROR_ALREADY_REMATCHED = 6505;

    @zzfp
    public static final int STATUS_MATCH_ERROR_INACTIVE_MATCH = 6501;

    @zzfp
    public static final int STATUS_MATCH_ERROR_INVALID_MATCH_RESULTS = 6504;

    @zzfp
    public static final int STATUS_MATCH_ERROR_INVALID_MATCH_STATE = 6502;

    @zzfp
    public static final int STATUS_MATCH_ERROR_INVALID_PARTICIPANT_STATE = 6500;

    @zzfp
    public static final int STATUS_MATCH_ERROR_LOCALLY_MODIFIED = 6507;

    @zzfp
    public static final int STATUS_MATCH_ERROR_OUT_OF_DATE_VERSION = 6503;

    @zzfp
    public static final int STATUS_MATCH_NOT_FOUND = 6506;

    @zzfp
    public static final int STATUS_MILESTONE_CLAIMED_PREVIOUSLY = 8000;

    @zzfp
    public static final int STATUS_MILESTONE_CLAIM_FAILED = 8001;

    @zzfp
    public static final int STATUS_MULTIPLAYER_DISABLED = 6003;

    @zzfp
    public static final int STATUS_MULTIPLAYER_ERROR_CREATION_NOT_ALLOWED = 6000;

    @zzfp
    public static final int STATUS_MULTIPLAYER_ERROR_INVALID_MULTIPLAYER_TYPE = 6002;

    @zzfp
    public static final int STATUS_MULTIPLAYER_ERROR_INVALID_OPERATION = 6004;

    @zzfp
    public static final int STATUS_MULTIPLAYER_ERROR_NOT_TRUSTED_TESTER = 6001;

    @zzfp
    public static final int STATUS_NETWORK_ERROR_NO_DATA = 4;

    @zzfp
    public static final int STATUS_NETWORK_ERROR_OPERATION_DEFERRED = 5;

    @zzfp
    public static final int STATUS_NETWORK_ERROR_OPERATION_FAILED = 6;

    @zzfp
    public static final int STATUS_NETWORK_ERROR_STALE_DATA = 3;

    @zzfp
    public static final int STATUS_OK = 0;

    @zzfp
    public static final int STATUS_OPERATION_IN_FLIGHT = 7007;

    @zzfp
    public static final int STATUS_PARTICIPANT_NOT_CONNECTED = 7003;

    @zzfp
    public static final int STATUS_QUEST_NOT_STARTED = 8003;

    @zzfp
    public static final int STATUS_QUEST_NO_LONGER_AVAILABLE = 8002;

    @zzfp
    public static final int STATUS_REAL_TIME_CONNECTION_FAILED = 7000;

    @zzfp
    public static final int STATUS_REAL_TIME_INACTIVE_ROOM = 7005;

    @zzfp
    public static final int STATUS_REAL_TIME_MESSAGE_SEND_FAILED = 7001;

    @zzfp
    public static final int STATUS_REAL_TIME_ROOM_NOT_JOINED = 7004;

    @zzfp
    public static final int STATUS_REQUEST_TOO_MANY_RECIPIENTS = 2002;

    @zzfp
    public static final int STATUS_REQUEST_UPDATE_PARTIAL_SUCCESS = 2000;

    @zzfp
    public static final int STATUS_REQUEST_UPDATE_TOTAL_FAILURE = 2001;

    @zzfp
    public static final int STATUS_SNAPSHOT_COMMIT_FAILED = 4003;

    @zzfp
    public static final int STATUS_SNAPSHOT_CONFLICT = 4004;

    @zzfp
    public static final int STATUS_SNAPSHOT_CONFLICT_MISSING = 4006;

    @zzfp
    public static final int STATUS_SNAPSHOT_CONTENTS_UNAVAILABLE = 4002;

    @zzfp
    public static final int STATUS_SNAPSHOT_CREATION_FAILED = 4001;

    @zzfp
    public static final int STATUS_SNAPSHOT_FOLDER_UNAVAILABLE = 4005;

    @zzfp
    public static final int STATUS_SNAPSHOT_NOT_FOUND = 4000;

    @zzfp
    public static final int STATUS_TIMEOUT = 15;

    @zzfp
    public static final int STATUS_VIDEO_ALREADY_CAPTURING = 9006;

    @zzfp
    public static final int STATUS_VIDEO_NOT_ACTIVE = 9000;

    @zzfp
    public static final int STATUS_VIDEO_OUT_OF_DISK_SPACE = 9009;

    @zzfp
    public static final int STATUS_VIDEO_PERMISSION_ERROR = 9002;

    @zzfp
    public static final int STATUS_VIDEO_STORAGE_ERROR = 9003;

    @zzfp
    public static final int STATUS_VIDEO_UNEXPECTED_CAPTURE_ERROR = 9004;

    @zzfp
    public static final int STATUS_VIDEO_UNSUPPORTED = 9001;

    private GamesStatusCodes() {
    }

    @NonNull
    @zzfp
    public static String getStatusString(int i3) {
        if (i3 == 0) {
            return "STATUS_OK";
        }
        if (i3 == 1) {
            return "STATUS_INTERNAL_ERROR";
        }
        if (i3 == 2) {
            return "STATUS_CLIENT_RECONNECT_REQUIRED";
        }
        if (i3 == 3) {
            return "STATUS_NETWORK_ERROR_STALE_DATA";
        }
        if (i3 == 4) {
            return "STATUS_NETWORK_ERROR_NO_DATA";
        }
        if (i3 == 5) {
            return "STATUS_NETWORK_ERROR_OPERATION_DEFERRED";
        }
        if (i3 == 6) {
            return "STATUS_NETWORK_ERROR_OPERATION_FAILED";
        }
        if (i3 == 7) {
            return "STATUS_LICENSE_CHECK_FAILED";
        }
        if (i3 == 14) {
            return "STATUS_INTERRUPTED";
        }
        if (i3 == 15) {
            return "STATUS_TIMEOUT";
        }
        if (i3 == 6500) {
            return "STATUS_MATCH_ERROR_INVALID_PARTICIPANT_STATE";
        }
        if (i3 == 6501) {
            return "STATUS_MATCH_ERROR_INACTIVE_MATCH";
        }
        switch (i3) {
            case 7:
                return "STATUS_LICENSE_CHECK_FAILED";
            case 8:
                return "STATUS_APP_MISCONFIGURED";
            case 9:
                return "STATUS_GAME_NOT_FOUND";
            case UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE /* 500 */:
                return "STATUS_RESOLVE_STALE_OR_NO_DATA";
            case 1500:
                return "STATUS_PLAYER_OOB_REQUIRED";
            case STATUS_SNAPSHOT_CONFLICT_MISSING /* 4006 */:
                return "STATUS_SNAPSHOT_CONFLICT_MISSING";
            case 8000:
                return "STATUS_MILESTONE_CLAIMED_PREVIOUSLY";
            case STATUS_MILESTONE_CLAIM_FAILED /* 8001 */:
                return "STATUS_MILESTONE_CLAIM_FAILED";
            case STATUS_QUEST_NO_LONGER_AVAILABLE /* 8002 */:
                return "STATUS_QUEST_NO_LONGER_AVAILABLE";
            case STATUS_QUEST_NOT_STARTED /* 8003 */:
                return "STATUS_QUEST_NOT_STARTED";
            case STATUS_VIDEO_NOT_ACTIVE /* 9000 */:
                return "STATUS_VIDEO_NOT_ACTIVE";
            case 9001:
                return "STATUS_VIDEO_UNSUPPORTED";
            case STATUS_VIDEO_PERMISSION_ERROR /* 9002 */:
                return "STATUS_VIDEO_PERMISSION_ERROR";
            case STATUS_VIDEO_STORAGE_ERROR /* 9003 */:
                return "STATUS_VIDEO_STORAGE_ERROR";
            case STATUS_VIDEO_UNEXPECTED_CAPTURE_ERROR /* 9004 */:
                return "STATUS_VIDEO_UNEXPECTED_CAPTURE_ERROR";
            case STATUS_VIDEO_ALREADY_CAPTURING /* 9006 */:
                return "STATUS_VIDEO_ALREADY_CAPTURING";
            case STATUS_VIDEO_OUT_OF_DISK_SPACE /* 9009 */:
                return "STATUS_VIDEO_OUT_OF_DISK_SPACE";
            case 9010:
                return "STATUS_VIDEO_NO_MIC";
            case 9011:
                return "STATUS_VIDEO_NO_CAMERA";
            case 9012:
                return "STATUS_VIDEO_SCREEN_OFF";
            case 9016:
                return "STATUS_VIDEO_RELEASE_TIMEOUT";
            case 9017:
                return "STATUS_VIDEO_CAPTURE_VIDEO_PERMISSION_REQUIRED";
            case 9200:
                return "STATUS_VIDEO_MISSING_OVERLAY_PERMISSION";
            case 10000:
                return "STATUS_CLIENT_LOADING";
            case GamesActivityResultCodes.RESULT_RECONNECT_REQUIRED /* 10001 */:
                return "STATUS_CLIENT_EMPTY";
            case GamesActivityResultCodes.RESULT_SIGN_IN_FAILED /* 10002 */:
                return "STATUS_CLIENT_HIDDEN";
            case GamesActivityResultCodes.RESULT_LICENSE_FAILED /* 10003 */:
                return "STATUS_CONSENT_REQUIRED";
            default:
                switch (i3) {
                    case 1000:
                        return "STATUS_AUTH_ERROR_HARD";
                    case 1001:
                        return "STATUS_AUTH_ERROR_USER_RECOVERABLE";
                    case 1002:
                        return "STATUS_AUTH_ERROR_UNREGISTERED_CLIENT_ID";
                    case 1003:
                        return "STATUS_AUTH_ERROR_API_ACCESS_DENIED";
                    case 1004:
                        return "STATUS_AUTH_ERROR_ACCOUNT_NOT_USABLE";
                    case 1005:
                        return "STATUS_AUTH_ERROR_ACCOUNT_UNICORN";
                    case 1006:
                        return "STATUS_AUTH_ERROR_SERVICE_CACHE_MISTAKE";
                    default:
                        switch (i3) {
                            case 2000:
                                return "STATUS_REQUEST_UPDATE_PARTIAL_SUCCESS";
                            case 2001:
                                return "STATUS_REQUEST_UPDATE_TOTAL_FAILURE";
                            case 2002:
                                return "STATUS_REQUEST_TOO_MANY_RECIPIENTS";
                            default:
                                switch (i3) {
                                    case 3000:
                                        return "STATUS_ACHIEVEMENT_UNLOCK_FAILURE";
                                    case 3001:
                                        return "STATUS_ACHIEVEMENT_UNKNOWN";
                                    case 3002:
                                        return "STATUS_ACHIEVEMENT_NOT_INCREMENTAL";
                                    case 3003:
                                        return "STATUS_ACHIEVEMENT_UNLOCKED";
                                    default:
                                        switch (i3) {
                                            case 4000:
                                                return "STATUS_SNAPSHOT_NOT_FOUND";
                                            case 4001:
                                                return "STATUS_SNAPSHOT_CREATION_FAILED";
                                            case 4002:
                                                return "STATUS_SNAPSHOT_CONTENTS_UNAVAILABLE";
                                            case STATUS_SNAPSHOT_COMMIT_FAILED /* 4003 */:
                                                return "STATUS_SNAPSHOT_COMMIT_FAILED";
                                            case STATUS_SNAPSHOT_CONFLICT /* 4004 */:
                                                return "STATUS_SNAPSHOT_CONFLICT";
                                            default:
                                                switch (i3) {
                                                    case STATUS_MULTIPLAYER_ERROR_CREATION_NOT_ALLOWED /* 6000 */:
                                                        return "STATUS_MULTIPLAYER_ERROR_CREATION_NOT_ALLOWED";
                                                    case 6001:
                                                        return "STATUS_MULTIPLAYER_ERROR_NOT_TRUSTED_TESTER";
                                                    case 6002:
                                                        return "STATUS_MULTIPLAYER_ERROR_INVALID_MULTIPLAYER_TYPE";
                                                    case 6003:
                                                        return "STATUS_MULTIPLAYER_DISABLED";
                                                    default:
                                                        switch (i3) {
                                                            case STATUS_MATCH_ERROR_OUT_OF_DATE_VERSION /* 6503 */:
                                                                return "STATUS_MATCH_ERROR_OUT_OF_DATE_VERSION";
                                                            case STATUS_MATCH_ERROR_INVALID_MATCH_RESULTS /* 6504 */:
                                                                return "STATUS_MATCH_ERROR_INVALID_MATCH_RESULTS";
                                                            case STATUS_MATCH_ERROR_ALREADY_REMATCHED /* 6505 */:
                                                                return "STATUS_MATCH_ERROR_ALREADY_REMATCHED";
                                                            case STATUS_MATCH_NOT_FOUND /* 6506 */:
                                                                return "STATUS_MATCH_NOT_FOUND";
                                                            case STATUS_MATCH_ERROR_LOCALLY_MODIFIED /* 6507 */:
                                                                return "STATUS_MATCH_ERROR_LOCALLY_MODIFIED";
                                                            default:
                                                                switch (i3) {
                                                                    case STATUS_REAL_TIME_CONNECTION_FAILED /* 7000 */:
                                                                        return "STATUS_REAL_TIME_CONNECTION_FAILED";
                                                                    case 7001:
                                                                        return "STATUS_REAL_TIME_MESSAGE_SEND_FAILED";
                                                                    case 7002:
                                                                        return "STATUS_INVALID_REAL_TIME_ROOM_ID";
                                                                    case 7003:
                                                                        return "STATUS_PARTICIPANT_NOT_CONNECTED";
                                                                    case 7004:
                                                                        return "STATUS_REAL_TIME_ROOM_NOT_JOINED";
                                                                    case 7005:
                                                                        return "STATUS_REAL_TIME_INACTIVE_ROOM";
                                                                    case AdError.API_NOT_SUPPORTED /* 7006 */:
                                                                        return "STATUS_REAL_TIME_SERVICE_NOT_CONNECTED";
                                                                    case 7007:
                                                                        return "STATUS_OPERATION_IN_FLIGHT";
                                                                    default:
                                                                        return String.format(Locale.US, "Status code (%d) not found!", Integer.valueOf(i3));
                                                                }
                                                        }
                                                }
                                        }
                                }
                        }
                }
        }
    }

    @NonNull
    public static Status zza(int i3) {
        return new Status(i3, getStatusString(i3));
    }
}
