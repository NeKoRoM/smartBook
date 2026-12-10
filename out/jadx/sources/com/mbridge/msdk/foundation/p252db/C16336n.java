package com.mbridge.msdk.foundation.p252db;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.applovin.sdk.AppLovinEventTypes;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.C16389m;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.out.Campaign;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.db.n */
/* JADX INFO: loaded from: classes4.dex */
public final class C16336n extends C16321a<Campaign> {

    /* JADX INFO: renamed from: a */
    private static C16336n f122873a;

    private C16336n(AbstractC16328f abstractC16328f) {
        super(abstractC16328f);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C16336n m112223a(AbstractC16328f abstractC16328f) {
        try {
            if (f122873a == null) {
                f122873a = new C16336n(abstractC16328f);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f122873a;
    }

    /* JADX INFO: renamed from: b */
    private synchronized boolean m112224b(String str, String str2) {
        String[] strArr;
        String str3;
        try {
            if (TextUtils.isEmpty(str2)) {
                str3 = "SELECT id FROM video WHERE video_url = ? ";
                strArr = new String[]{str};
            } else {
                strArr = new String[]{str, str2};
                str3 = "SELECT id FROM video WHERE video_url = ? AND id = ? ";
            }
            Cursor cursorRawQuery = getReadableDatabase().rawQuery(str3, strArr);
            if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                try {
                    cursorRawQuery.close();
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("VideoDao", e3.getLocalizedMessage());
                    }
                }
                return true;
            }
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception e4) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("VideoDao", e4.getLocalizedMessage());
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
        throw th;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized long m112225a(CampaignEx campaignEx, long j3, String str, int i3) {
        if (campaignEx == null) {
            return 0L;
        }
        try {
            try {
                if (getWritableDatabase() == null) {
                    return -1L;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("unitid", campaignEx.getCampaignUnitId());
                contentValues.put("id", campaignEx.getId());
                contentValues.put("package_name", campaignEx.getPackageName());
                contentValues.put("app_name", campaignEx.getAppName());
                contentValues.put("app_desc", campaignEx.getAppDesc());
                contentValues.put(CampaignEx.JSON_KEY_APP_SIZE, campaignEx.getSize());
                contentValues.put(CampaignEx.JSON_KEY_IMAGE_SIZE, campaignEx.getImageSize());
                contentValues.put(CampaignEx.JSON_KEY_ICON_URL, campaignEx.getIconUrl());
                contentValues.put(CampaignEx.JSON_KEY_IMAGE_URL, campaignEx.getImageUrl());
                contentValues.put(CampaignEx.JSON_KEY_IMPRESSION_URL, campaignEx.getImpressionURL());
                contentValues.put(CampaignEx.JSON_KEY_NOTICE_URL, campaignEx.getNoticeUrl());
                contentValues.put(DownloadModel.DOWNLOAD_URL, campaignEx.getClickURL());
                contentValues.put("only_impression", campaignEx.getOnlyImpressionURL());
                contentValues.put("ts", Long.valueOf(campaignEx.getTimestamp()));
                contentValues.put("template", Integer.valueOf(campaignEx.getTemplate()));
                contentValues.put(CampaignEx.JSON_KEY_CLICK_MODE, campaignEx.getClick_mode());
                contentValues.put(CampaignEx.JSON_KEY_LANDING_TYPE, campaignEx.getLandingType());
                contentValues.put(CampaignEx.JSON_KEY_LINK_TYPE, Integer.valueOf(campaignEx.getLinkType()));
                contentValues.put("star", Double.valueOf(campaignEx.getRating()));
                contentValues.put("cti", Integer.valueOf(campaignEx.getClickInterval()));
                contentValues.put(AppLovinEventTypes.USER_COMPLETED_LEVEL, Integer.valueOf(campaignEx.getCacheLevel()));
                contentValues.put("adSource", Integer.valueOf(campaignEx.getType()));
                contentValues.put("ad_call", campaignEx.getAdCall());
                contentValues.put("fc_a", Integer.valueOf(campaignEx.getFca()));
                contentValues.put(CampaignEx.JSON_KEY_AD_URL_LIST, campaignEx.getAd_url_list());
                contentValues.put(CampaignEx.JSON_KEY_VIDEO_URL, campaignEx.getVideoUrlEncode());
                contentValues.put("total_size", Long.valueOf(j3));
                contentValues.put("video_state", Integer.valueOf(i3));
                contentValues.put("video_download_start", Long.valueOf(System.currentTimeMillis() / 1000));
                contentValues.put("ad_bid_token", campaignEx.getBidToken());
                if (!TextUtils.isEmpty(str)) {
                    contentValues.put("video_path", str);
                }
                if (m112224b(campaignEx.getVideoUrlEncode(), campaignEx.getId())) {
                    return 0L;
                }
                return getWritableDatabase().insert("video", null, contentValues);
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b("VideoDao", e3.getLocalizedMessage());
                }
                return -1L;
            }
        } catch (Throwable th) {
            throw th;
        }
        throw th;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized long m112226a(String str, long j3, int i3) {
        int iUpdate = -1;
        try {
            if (getWritableDatabase() == null) {
                return -1;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("pregeress_size", Long.valueOf(j3));
            contentValues.put("video_state", Integer.valueOf(i3));
            if (m112224b(str, "")) {
                String[] strArr = {str};
                synchronized (new Object()) {
                    iUpdate = getWritableDatabase().update("video", contentValues, "video_url = ? ", strArr);
                }
            }
            return iUpdate;
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("VideoDao", e3.getLocalizedMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C16389m m112227a(String str) {
        C16389m c16389m;
        Exception e3;
        Cursor cursorRawQuery;
        Cursor cursor = null;
        c16389m = null;
        C16389m c16389m2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            cursorRawQuery = getReadableDatabase().rawQuery("SELECT * FROM video WHERE video_url = ? ", new String[]{str});
            if (cursorRawQuery != null) {
                try {
                    try {
                        if (cursorRawQuery.getCount() > 0) {
                            c16389m = new C16389m();
                            while (cursorRawQuery.moveToNext()) {
                                try {
                                    c16389m.m112406b(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_URL)));
                                    c16389m.m112400a(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("video_state")));
                                    c16389m.m112405b(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("pregeress_size")));
                                    c16389m.m112404b(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("total_size")));
                                    c16389m.m112402a(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("video_path")));
                                    c16389m.m112401a(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("video_download_start")) * 1000);
                                } catch (Exception e4) {
                                    e3 = e4;
                                    if (MBridgeConstans.DEBUG) {
                                        C16489af.m112967b("VideoDao", e3.getLocalizedMessage());
                                    }
                                    if (cursorRawQuery != null) {
                                        try {
                                            cursorRawQuery.close();
                                        } catch (Exception e5) {
                                            if (MBridgeConstans.DEBUG) {
                                                C16489af.m112967b("VideoDao", e5.getLocalizedMessage());
                                            }
                                        }
                                    }
                                    c16389m2 = c16389m;
                                }
                            }
                            c16389m2 = c16389m;
                        }
                    } catch (Exception e6) {
                        e3 = e6;
                        c16389m = null;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorRawQuery;
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Exception e7) {
                            if (MBridgeConstans.DEBUG) {
                                C16489af.m112967b("VideoDao", e7.getLocalizedMessage());
                            }
                        }
                    }
                    throw th;
                }
            }
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception e8) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("VideoDao", e8.getLocalizedMessage());
                    }
                }
            }
        } catch (Exception e9) {
            c16389m = null;
            e3 = e9;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
        }
        return c16389m2;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0095 A[EXC_TOP_SPLITTER, PHI: r0
      0x0095: PHI (r0v3 android.database.Cursor) = (r0v2 android.database.Cursor), (r0v4 android.database.Cursor) binds: [B:29:0x00a8, B:21:0x0093] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final synchronized C16389m m112228a(String str, String str2) {
        Cursor cursorRawQuery = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C16389m c16389m = new C16389m();
        try {
            try {
                cursorRawQuery = getReadableDatabase().rawQuery("SELECT * FROM video WHERE video_url = ? ", new String[]{str});
                if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                    while (cursorRawQuery.moveToNext()) {
                        c16389m.m112406b(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_URL)));
                        c16389m.m112400a(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("video_state")));
                        c16389m.m112405b(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("pregeress_size")));
                        c16389m.m112404b(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("total_size")));
                        c16389m.m112402a(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("video_path")));
                        c16389m.m112401a(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("video_download_start")) * 1000);
                    }
                }
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b("VideoDao", e3.getLocalizedMessage());
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            }
            return c16389m;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m112229a(String str, long j3) {
        if (j3 == 0) {
            return;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("video_download_start", Long.valueOf(j3 / 1000));
            if (m112224b(str, "")) {
                getWritableDatabase().update("video", contentValues, "video_url = ? ", new String[]{str});
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("VideoDao", e3.getLocalizedMessage());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized long m112230b(String str, long j3) {
        int iUpdate = -1;
        try {
            if (getWritableDatabase() == null) {
                return -1;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("total_size", Long.valueOf(j3));
            if (m112224b(str, "")) {
                String[] strArr = {str};
                synchronized (new Object()) {
                    iUpdate = getWritableDatabase().update("video", contentValues, "video_url = ? ", strArr);
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("VideoDao", e3.getLocalizedMessage());
            }
        }
        return iUpdate;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m112231b(String str) {
        try {
            String[] strArr = {str};
            if (getWritableDatabase() == null) {
            } else {
                getWritableDatabase().delete("video", "video_url = ? ", strArr);
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("VideoDao", e3.getLocalizedMessage());
            }
        }
    }
}
