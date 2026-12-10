package com.mbridge.msdk.foundation.p252db;

import android.database.Cursor;
import com.mbridge.msdk.foundation.entity.C16388l;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.db.l */
/* JADX INFO: loaded from: classes10.dex */
public class C16334l extends C16321a {

    /* JADX INFO: renamed from: a */
    private static C16334l f122871a;

    private C16334l(AbstractC16328f abstractC16328f) {
        super(abstractC16328f);
    }

    /* JADX INFO: renamed from: a */
    public static C16334l m112212a(AbstractC16328f abstractC16328f) {
        if (f122871a == null) {
            synchronized (C16334l.class) {
                try {
                    if (f122871a == null) {
                        f122871a = new C16334l(abstractC16328f);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f122871a;
    }

    /* JADX INFO: renamed from: b */
    private synchronized int m112213b(int i3) {
        try {
        } catch (Exception unused) {
            return -1;
        }
        return getWritableDatabase().rawQuery("DELETE FROM reporterror WHERE count >= ?", new String[]{String.valueOf(i3)}).getCount();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized int m112214a() {
        int i3;
        i3 = 0;
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = getReadableDatabase().query("reporterror", new String[]{" count(*) "}, null, null, null, null, null);
                if (cursorQuery != null && cursorQuery.moveToFirst()) {
                    i3 = cursorQuery.getInt(0);
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception e3) {
                e3.printStackTrace();
                if (cursorQuery != null) {
                }
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
        return i3;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized int m112215a(String str) {
        try {
            String[] strArr = {str};
            if (getWritableDatabase() == null) {
                return -1;
            }
            return getWritableDatabase().delete("reporterror", "url=?", strArr);
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ae A[Catch: all -> 0x0099, TRY_ENTER, TryCatch #4 {all -> 0x0099, blocks: (B:31:0x00a6, B:21:0x0095, B:36:0x00ae, B:37:0x00b1), top: B:45:0x0003 }] */
    /* JADX INFO: renamed from: a */
    public final synchronized List<C16388l> m112216a(int i3) {
        ArrayList arrayList;
        Exception e3;
        Cursor cursorQuery;
        ArrayList arrayList2;
        Cursor cursor = null;
        arrayList2 = null;
        arrayList2 = null;
        try {
            try {
                m112213b(5);
                cursorQuery = getReadableDatabase().query("reporterror", null, null, null, null, null, null, i3 + "");
                if (cursorQuery != null) {
                    try {
                        try {
                            if (cursorQuery.getCount() > 0) {
                                arrayList = new ArrayList();
                                while (cursorQuery.moveToNext()) {
                                    try {
                                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("url"));
                                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("data"));
                                        String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("method"));
                                        String string4 = cursorQuery.getString(cursorQuery.getColumnIndex(CampaignEx.JSON_KEY_CAMPAIGN_UNITID));
                                        int i4 = cursorQuery.getInt(cursorQuery.getColumnIndex("count"));
                                        long j3 = cursorQuery.getLong(cursorQuery.getColumnIndex("time_stamp"));
                                        C16388l c16388l = new C16388l(string, string3, string2, string4);
                                        c16388l.m112394a(i4 + 1);
                                        c16388l.m112395a(j3);
                                        arrayList.add(c16388l);
                                    } catch (Exception e4) {
                                        e3 = e4;
                                        e3.printStackTrace();
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        arrayList2 = arrayList;
                                    }
                                }
                                arrayList2 = arrayList;
                            }
                        } catch (Exception e5) {
                            e3 = e5;
                            arrayList = null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        } catch (Exception e6) {
            arrayList = null;
            e3 = e6;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m112217a(String str, String str2, long j3) {
        if (str == null) {
            str = "";
        }
        try {
            if (getWritableDatabase() == null) {
            } else {
                getWritableDatabase().execSQL("DELETE from reporterror where url= ? and data= ? and time_stamp= ? or count > ?", new Object[]{str2, str, String.valueOf(j3), 5});
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized int m112218b() {
        int count;
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = getReadableDatabase().query("reporterror", new String[]{" count(*) "}, null, null, null, null, null, null);
                count = cursorQuery.getCount();
                cursorQuery.close();
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (Exception e3) {
            e3.printStackTrace();
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            count = 0;
        }
        return count;
    }
}
