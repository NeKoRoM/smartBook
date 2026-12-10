package com.google.android.gms.games;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ApiExceptionUtil;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: loaded from: classes8.dex */
@KeepForSdk
public final class GamesStatusUtils {
    private GamesStatusUtils() {
    }

    /* JADX WARN: Code duplicated, block: B:101:0x014c  */
    public static void zza(@NonNull TaskCompletionSource taskCompletionSource, int i3) {
        int i4;
        Status statusZza = GamesStatusCodes.zza(i3);
        int statusCode = statusZza.getStatusCode();
        if (statusCode == 1) {
            i4 = 8;
        } else if (statusCode == 2) {
            i4 = 26502;
        } else if (statusCode == 3) {
            i4 = 26503;
        } else if (statusCode == 4) {
            i4 = GamesClientStatusCodes.NETWORK_ERROR_NO_DATA;
        } else if (statusCode == 5) {
            i4 = 26505;
        } else if (statusCode == 6) {
            i4 = GamesClientStatusCodes.NETWORK_ERROR_OPERATION_FAILED;
        } else if (statusCode == 7) {
            i4 = GamesClientStatusCodes.LICENSE_CHECK_FAILED;
        } else if (statusCode == 1500) {
            i4 = 26540;
        } else if (statusCode != 1501) {
            switch (statusCode) {
                case 7:
                    i4 = GamesClientStatusCodes.LICENSE_CHECK_FAILED;
                    break;
                case 8:
                    i4 = GamesClientStatusCodes.APP_MISCONFIGURED;
                    break;
                case 9:
                    i4 = GamesClientStatusCodes.GAME_NOT_FOUND;
                    break;
                case UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE /* 500 */:
                    i4 = 26520;
                    break;
                case GamesStatusCodes.STATUS_VIDEO_NOT_ACTIVE /* 9000 */:
                    i4 = GamesClientStatusCodes.VIDEO_NOT_ACTIVE;
                    break;
                case 9001:
                    i4 = GamesClientStatusCodes.VIDEO_UNSUPPORTED;
                    break;
                case GamesStatusCodes.STATUS_VIDEO_PERMISSION_ERROR /* 9002 */:
                    i4 = GamesClientStatusCodes.VIDEO_PERMISSION_ERROR;
                    break;
                case GamesStatusCodes.STATUS_VIDEO_STORAGE_ERROR /* 9003 */:
                    i4 = GamesClientStatusCodes.VIDEO_STORAGE_ERROR;
                    break;
                case GamesStatusCodes.STATUS_VIDEO_UNEXPECTED_CAPTURE_ERROR /* 9004 */:
                    i4 = GamesClientStatusCodes.VIDEO_UNEXPECTED_CAPTURE_ERROR;
                    break;
                case GamesStatusCodes.STATUS_VIDEO_ALREADY_CAPTURING /* 9006 */:
                    i4 = GamesClientStatusCodes.VIDEO_ALREADY_CAPTURING;
                    break;
                case GamesStatusCodes.STATUS_VIDEO_OUT_OF_DISK_SPACE /* 9009 */:
                    i4 = GamesClientStatusCodes.VIDEO_OUT_OF_DISK_SPACE;
                    break;
                case 9010:
                    i4 = 26627;
                    break;
                case 9011:
                    i4 = 26628;
                    break;
                case 9012:
                    i4 = 26629;
                    break;
                case 9016:
                    i4 = 26630;
                    break;
                case 9017:
                    i4 = 26631;
                    break;
                case 9018:
                    i4 = 26632;
                    break;
                case 9200:
                    i4 = 26650;
                    break;
                case 9202:
                    i4 = 26652;
                    break;
                case 10000:
                    i4 = 26700;
                    break;
                case GamesActivityResultCodes.RESULT_RECONNECT_REQUIRED /* 10001 */:
                    i4 = 26701;
                    break;
                case GamesActivityResultCodes.RESULT_SIGN_IN_FAILED /* 10002 */:
                    i4 = 26702;
                    break;
                case GamesActivityResultCodes.RESULT_LICENSE_FAILED /* 10003 */:
                    i4 = GamesClientStatusCodes.CONSENT_REQUIRED;
                    break;
                case GamesActivityResultCodes.RESULT_APP_MISCONFIGURED /* 10004 */:
                    i4 = 26704;
                    break;
                default:
                    switch (statusCode) {
                        case 1000:
                            i4 = 26530;
                            break;
                        case 1001:
                            i4 = 26531;
                            break;
                        case 1002:
                            i4 = 26532;
                            break;
                        case 1003:
                            i4 = 26533;
                            break;
                        case 1004:
                            i4 = 26534;
                            break;
                        case 1005:
                            i4 = 26535;
                            break;
                        case 1006:
                            i4 = 26536;
                            break;
                        default:
                            switch (statusCode) {
                                case 2000:
                                    i4 = 26550;
                                    break;
                                case 2001:
                                    i4 = 26551;
                                    break;
                                case 2002:
                                    i4 = 26552;
                                    break;
                                default:
                                    switch (statusCode) {
                                        case 3000:
                                            i4 = GamesClientStatusCodes.ACHIEVEMENT_UNLOCK_FAILURE;
                                            break;
                                        case 3001:
                                            i4 = GamesClientStatusCodes.ACHIEVEMENT_UNKNOWN;
                                            break;
                                        case 3002:
                                            i4 = GamesClientStatusCodes.ACHIEVEMENT_NOT_INCREMENTAL;
                                            break;
                                        case 3003:
                                            i4 = GamesClientStatusCodes.ACHIEVEMENT_UNLOCKED;
                                            break;
                                        default:
                                            switch (statusCode) {
                                                case 4000:
                                                    i4 = GamesClientStatusCodes.SNAPSHOT_NOT_FOUND;
                                                    break;
                                                case 4001:
                                                    i4 = GamesClientStatusCodes.SNAPSHOT_CREATION_FAILED;
                                                    break;
                                                case 4002:
                                                    i4 = GamesClientStatusCodes.SNAPSHOT_CONTENTS_UNAVAILABLE;
                                                    break;
                                                case GamesStatusCodes.STATUS_SNAPSHOT_COMMIT_FAILED /* 4003 */:
                                                    i4 = GamesClientStatusCodes.SNAPSHOT_COMMIT_FAILED;
                                                    break;
                                                case GamesStatusCodes.STATUS_SNAPSHOT_CONFLICT /* 4004 */:
                                                    i4 = 26574;
                                                    break;
                                                case 4005:
                                                    i4 = GamesClientStatusCodes.SNAPSHOT_FOLDER_UNAVAILABLE;
                                                    break;
                                                case GamesStatusCodes.STATUS_SNAPSHOT_CONFLICT_MISSING /* 4006 */:
                                                    i4 = GamesClientStatusCodes.SNAPSHOT_CONFLICT_MISSING;
                                                    break;
                                                default:
                                                    switch (statusCode) {
                                                        case GamesStatusCodes.STATUS_MULTIPLAYER_ERROR_CREATION_NOT_ALLOWED /* 6000 */:
                                                            i4 = 26580;
                                                            break;
                                                        case 6001:
                                                            i4 = 26581;
                                                            break;
                                                        case 6002:
                                                            i4 = 26582;
                                                            break;
                                                        case 6003:
                                                            i4 = 26583;
                                                            break;
                                                        case GamesStatusCodes.STATUS_MULTIPLAYER_ERROR_INVALID_OPERATION /* 6004 */:
                                                            i4 = 26584;
                                                            break;
                                                        default:
                                                            switch (statusCode) {
                                                                case GamesStatusCodes.STATUS_MATCH_ERROR_INVALID_PARTICIPANT_STATE /* 6500 */:
                                                                    i4 = 26590;
                                                                    break;
                                                                case GamesStatusCodes.STATUS_MATCH_ERROR_INACTIVE_MATCH /* 6501 */:
                                                                    i4 = 26591;
                                                                    break;
                                                                case GamesStatusCodes.STATUS_MATCH_ERROR_INVALID_MATCH_STATE /* 6502 */:
                                                                    i4 = 26592;
                                                                    break;
                                                                case GamesStatusCodes.STATUS_MATCH_ERROR_OUT_OF_DATE_VERSION /* 6503 */:
                                                                    i4 = 26593;
                                                                    break;
                                                                case GamesStatusCodes.STATUS_MATCH_ERROR_INVALID_MATCH_RESULTS /* 6504 */:
                                                                    i4 = 26594;
                                                                    break;
                                                                case GamesStatusCodes.STATUS_MATCH_ERROR_ALREADY_REMATCHED /* 6505 */:
                                                                    i4 = 26595;
                                                                    break;
                                                                case GamesStatusCodes.STATUS_MATCH_NOT_FOUND /* 6506 */:
                                                                    i4 = 26596;
                                                                    break;
                                                                case GamesStatusCodes.STATUS_MATCH_ERROR_LOCALLY_MODIFIED /* 6507 */:
                                                                    i4 = 26597;
                                                                    break;
                                                                default:
                                                                    switch (statusCode) {
                                                                        case GamesStatusCodes.STATUS_REAL_TIME_CONNECTION_FAILED /* 7000 */:
                                                                            i4 = 26600;
                                                                            break;
                                                                        case 7001:
                                                                            i4 = 26601;
                                                                            break;
                                                                        case 7002:
                                                                            i4 = 26602;
                                                                            break;
                                                                        case 7003:
                                                                            i4 = 26603;
                                                                            break;
                                                                        case 7004:
                                                                            i4 = 26604;
                                                                            break;
                                                                        case 7005:
                                                                            i4 = 26605;
                                                                            break;
                                                                        case AdError.API_NOT_SUPPORTED /* 7006 */:
                                                                            i4 = 26606;
                                                                            break;
                                                                        case 7007:
                                                                            i4 = GamesClientStatusCodes.OPERATION_IN_FLIGHT;
                                                                            break;
                                                                        default:
                                                                            switch (statusCode) {
                                                                                case 8000:
                                                                                    i4 = 26610;
                                                                                    break;
                                                                                case GamesStatusCodes.STATUS_MILESTONE_CLAIM_FAILED /* 8001 */:
                                                                                    i4 = 26611;
                                                                                    break;
                                                                                case GamesStatusCodes.STATUS_QUEST_NO_LONGER_AVAILABLE /* 8002 */:
                                                                                    i4 = 26612;
                                                                                    break;
                                                                                case GamesStatusCodes.STATUS_QUEST_NOT_STARTED /* 8003 */:
                                                                                    i4 = 26613;
                                                                                    break;
                                                                                default:
                                                                                    i4 = statusCode;
                                                                                    break;
                                                                            }
                                                                            break;
                                                                    }
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            i4 = 26541;
        }
        if (i4 != statusZza.getStatusCode()) {
            if (!GamesStatusCodes.getStatusString(statusZza.getStatusCode()).equals(statusZza.getStatusMessage())) {
                switch (statusCode) {
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                        break;
                    case 9:
                    default:
                        statusZza = new Status(i4, statusZza.getStatusMessage(), statusZza.getResolution());
                        break;
                }
            } else {
                statusZza = GamesClientStatusCodes.zzb(i4, statusZza.getResolution());
            }
        }
        taskCompletionSource.setException(ApiExceptionUtil.fromStatus(statusZza));
    }

    public static void zzb(@Nullable TaskCompletionSource taskCompletionSource, @NonNull SecurityException securityException) {
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetException(new ApiException(GamesClientStatusCodes.zza(4)));
        }
    }
}
