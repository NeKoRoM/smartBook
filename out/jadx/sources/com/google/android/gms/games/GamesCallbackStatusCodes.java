package com.google.android.gms.games;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes8.dex */
public final class GamesCallbackStatusCodes {

    @Deprecated
    public static final int CLIENT_RECONNECT_REQUIRED = 2;
    public static final int INTERNAL_ERROR = 1;

    /* JADX INFO: renamed from: OK */
    public static final int f81149OK = 0;

    private GamesCallbackStatusCodes() {
    }

    @NonNull
    public static String getStatusCodeString(int i3) {
        if (i3 == 0) {
            return "OK";
        }
        if (i3 == 1) {
            return "INTERNAL_ERROR";
        }
        if (i3 == 2) {
            return "CLIENT_RECONNECT_REQUIRED";
        }
        if (i3 == 6003) {
            return "MULTIPLAYER_DISABLED";
        }
        if (i3 == 7004) {
            return "REAL_TIME_ROOM_NOT_JOINED";
        }
        if (i3 == 7000) {
            return "REAL_TIME_CONNECTION_FAILED";
        }
        if (i3 == 7001) {
            return "REAL_TIME_MESSAGE_SEND_FAILED";
        }
        return "unknown games callback status code: " + i3;
    }
}
