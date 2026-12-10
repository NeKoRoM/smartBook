package com.mbridge.msdk.tracker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.y */
/* JADX INFO: loaded from: classes5.dex */
final class C17195y {
    /* JADX INFO: renamed from: a */
    public static long m114868a(int i3, long j3, long j4) {
        if (i3 <= 0 || j3 == 0 || i3 <= 10) {
            return j4;
        }
        if (i3 <= 20) {
            return ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
        }
        if (i3 <= 30) {
            return UnityAdsConstants.Timeout.INIT_TIMEOUT_MS;
        }
        if (i3 <= 40) {
            return 180000L;
        }
        return i3 <= 50 ? 240000L : 300000L;
    }

    /* JADX INFO: renamed from: a */
    static void m114869a(Cursor cursor) {
        try {
            if (!m114874b((Object) cursor) || cursor.isClosed()) {
                return;
            }
            cursor.close();
        } catch (Exception unused) {
        }
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: a */
    public static boolean m114870a(Context context) {
        ConnectivityManager connectivityManager;
        if (context == null) {
            return true;
        }
        NetworkInfo activeNetworkInfo = null;
        try {
            connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        } catch (Exception unused) {
            connectivityManager = null;
        }
        if (connectivityManager == null) {
            return true;
        }
        try {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Exception unused2) {
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: renamed from: a */
    static boolean m114871a(Object obj) {
        return obj == null;
    }

    /* JADX INFO: renamed from: a */
    static boolean m114872a(List<?> list) {
        return list == null || list.size() == 0;
    }

    /* JADX INFO: renamed from: b */
    static List<C17134i> m114873b(Cursor cursor) {
        int i3;
        int i4;
        ArrayList arrayList = new ArrayList();
        try {
            int columnIndex = cursor.getColumnIndex("name");
            int columnIndex2 = cursor.getColumnIndex("type");
            int columnIndex3 = cursor.getColumnIndex("time_stamp");
            int columnIndex4 = cursor.getColumnIndex("properties");
            int columnIndex5 = cursor.getColumnIndex(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY);
            int columnIndex6 = cursor.getColumnIndex(CommonUrlParts.UUID);
            int columnIndex7 = cursor.getColumnIndex(IronSourceConstants.EVENTS_DURATION);
            int columnIndex8 = cursor.getColumnIndex("state");
            int columnIndex9 = cursor.getColumnIndex("report_count");
            int columnIndex10 = cursor.getColumnIndex("ignore_max_timeout");
            int columnIndex11 = cursor.getColumnIndex("ignore_max_retry_times");
            int columnIndex12 = cursor.getColumnIndex("invalid_time");
            while (cursor.moveToNext()) {
                try {
                    C17130e c17130e = new C17130e(cursor.getString(columnIndex));
                    c17130e.m114568a(cursor.getInt(columnIndex2));
                    i3 = columnIndex;
                    i4 = columnIndex2;
                    try {
                        c17130e.m114569a(cursor.getLong(columnIndex3));
                        c17130e.m114572a(new JSONObject(cursor.getString(columnIndex4)));
                        c17130e.m114575b(cursor.getInt(columnIndex5));
                        c17130e.m114571a(cursor.getString(columnIndex6));
                        c17130e.m114576b(cursor.getLong(columnIndex7));
                        C17134i c17134i = new C17134i(c17130e);
                        c17134i.m114599b(cursor.getInt(columnIndex8));
                        c17134i.m114595a(cursor.getInt(columnIndex9));
                        c17134i.m114597a(cursor.getInt(columnIndex10) == 0);
                        c17134i.m114600b(cursor.getInt(columnIndex11) == 0);
                        c17134i.m114596a(cursor.getLong(columnIndex12));
                        arrayList.add(c17134i);
                    } catch (JSONException e3) {
                        e = e3;
                        if (C17126a.f125474a) {
                            Log.e("TrackManager", "create: ", e);
                        }
                    }
                } catch (JSONException e4) {
                    e = e4;
                    i3 = columnIndex;
                    i4 = columnIndex2;
                }
                columnIndex = i3;
                columnIndex2 = i4;
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    static boolean m114874b(Object obj) {
        return obj != null;
    }

    /* JADX INFO: renamed from: b */
    static boolean m114875b(List<C17134i> list) {
        if (m114872a((List<?>) list)) {
            return false;
        }
        for (C17134i c17134i : list) {
            if (!m114871a(c17134i)) {
                C17130e c17130eM114602c = c17134i.m114602c();
                if (!m114871a(c17130eM114602c) && c17130eM114602c.m114577c() == 1) {
                    return true;
                }
            }
        }
        return false;
    }
}
