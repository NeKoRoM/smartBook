package com.bytedance.sdk.openadsdk.rkt;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.bytedance.sdk.openadsdk.BusMonitorDependWrapper;
import com.kursx.smartbook.p211db.model.BaseEntity;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class YFl {
    private static Context AlY;

    /* JADX INFO: renamed from: wN */
    private static final long f67375wN = System.currentTimeMillis();

    /* JADX INFO: renamed from: Sg */
    private com.bytedance.sdk.openadsdk.rkt.p187tN.YFl f67376Sg;
    private InterfaceC6925Sg YFl;

    /* JADX INFO: renamed from: tN */
    private Boolean f67377tN;

    /* JADX INFO: renamed from: vc */
    private int f67378vc = 0;
    private Runnable DSW = new Runnable() { // from class: com.bytedance.sdk.openadsdk.rkt.YFl.3
        @Override // java.lang.Runnable
        public void run() {
            String str = "is_init";
            String str2 = "mediation";
            try {
                SQLiteDatabase sQLiteDatabaseM60007Sg = com.bytedance.sdk.openadsdk.rkt.YFl.YFl.m60007Sg();
                if (sQLiteDatabaseM60007Sg == null) {
                    return;
                }
                String[] strArr = {BaseEntity.f107935ID, "sdk_version", "scene", "start_count", "success_count", "fail_count", "rit", "tag", "label", "timestamp", "mediation", "is_init", "extra"};
                String[] strArr2 = {String.valueOf(YFl.f67375wN)};
                try {
                    int iMax = Math.max(10, YFl.this.YFl.getOnceLogCount());
                    int i3 = iMax > 100 ? 10 : iMax;
                    Cursor cursorQuery = sQLiteDatabaseM60007Sg.query("monitor_table", strArr, "timestamp <= ?", strArr2, null, null, null, String.valueOf(i3));
                    if (cursorQuery != null) {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        while (cursorQuery.moveToNext()) {
                            int i4 = i3;
                            com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl yFl = new com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl();
                            if (cursorQuery.getColumnIndex(BaseEntity.f107935ID) >= 0) {
                                long j3 = cursorQuery.getLong(cursorQuery.getColumnIndex(BaseEntity.f107935ID));
                                yFl.YFl(j3);
                                arrayList2.add(String.valueOf(j3));
                            }
                            if (cursorQuery.getColumnIndex("sdk_version") >= 0) {
                                yFl.YFl(cursorQuery.getString(cursorQuery.getColumnIndex("sdk_version")));
                            }
                            if (cursorQuery.getColumnIndex("scene") >= 0) {
                                yFl.m59991Sg(cursorQuery.getString(cursorQuery.getColumnIndex("scene")));
                            }
                            if (cursorQuery.getColumnIndex("start_count") >= 0) {
                                yFl.YFl(cursorQuery.getInt(cursorQuery.getColumnIndex("start_count")));
                            }
                            if (cursorQuery.getColumnIndex("success_count") >= 0) {
                                yFl.m59989Sg(cursorQuery.getInt(cursorQuery.getColumnIndex("success_count")));
                            }
                            if (cursorQuery.getColumnIndex("fail_count") >= 0) {
                                yFl.m59995tN(cursorQuery.getInt(cursorQuery.getColumnIndex("fail_count")));
                            }
                            if (cursorQuery.getColumnIndex("rit") >= 0) {
                                yFl.m59996tN(cursorQuery.getString(cursorQuery.getColumnIndex("rit")));
                            }
                            if (cursorQuery.getColumnIndex("tag") >= 0) {
                                yFl.AlY(cursorQuery.getString(cursorQuery.getColumnIndex("tag")));
                            }
                            if (cursorQuery.getColumnIndex("label") >= 0) {
                                yFl.m60000wN(cursorQuery.getString(cursorQuery.getColumnIndex("label")));
                            }
                            String str3 = str2;
                            if (cursorQuery.getColumnIndex(str3) >= 0) {
                                yFl.m59998vc(cursorQuery.getString(cursorQuery.getColumnIndex(str3)));
                            }
                            String str4 = str;
                            if (cursorQuery.getColumnIndex(str4) >= 0) {
                                yFl.AlY(cursorQuery.getInt(cursorQuery.getColumnIndex(str4)));
                            }
                            if (cursorQuery.getColumnIndex("extra") >= 0) {
                                yFl.DSW(cursorQuery.getString(cursorQuery.getColumnIndex("extra")));
                            }
                            arrayList = arrayList;
                            arrayList.add(yFl);
                            i3 = i4;
                            str2 = str3;
                            str = str4;
                        }
                        int i5 = i3;
                        cursorQuery.close();
                        if (!arrayList.isEmpty()) {
                            YFl.this.YFl.onMonitorUpload(arrayList);
                            SQLiteDatabase sQLiteDatabaseYFl = com.bytedance.sdk.openadsdk.rkt.YFl.YFl.YFl();
                            if (sQLiteDatabaseYFl != null && sQLiteDatabaseYFl.isOpen()) {
                                StringBuilder sb = new StringBuilder();
                                sb.append("_id IN (");
                                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                    sb.append("?");
                                    if (i6 < arrayList2.size() - 1) {
                                        sb.append(StringUtils.COMMA);
                                    }
                                }
                                sb.append(")");
                                sQLiteDatabaseYFl.delete("monitor_table", sb.toString(), (String[]) arrayList2.toArray(new String[0]));
                                if (YFl.this.f67376Sg != null) {
                                    YFl.this.f67376Sg.YFl(YFl.f67375wN);
                                }
                            }
                            if (arrayList.size() < i5 || YFl.this.f67378vc > 1000) {
                                return;
                            }
                            YFl.this.YFl(false);
                            return;
                        }
                    }
                    return;
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            Log.e("BusMonitorCenter", th.getMessage());
        }
    };

    private YFl(InterfaceC6925Sg interfaceC6925Sg) {
        try {
            this.YFl = new BusMonitorDependWrapper(interfaceC6925Sg);
            this.f67376Sg = new com.bytedance.sdk.openadsdk.rkt.p187tN.YFl(interfaceC6925Sg.getContext());
            AlY = interfaceC6925Sg.getContext();
        } catch (Throwable th) {
            Log.e("BusMonitorCenter", th.getMessage());
        }
    }

    public static Context YFl() {
        Context context = AlY;
        return context != null ? context : BusMonitorDependWrapper.getReflectContext();
    }

    public static YFl YFl(InterfaceC6925Sg interfaceC6925Sg) {
        return new YFl(interfaceC6925Sg);
    }

    /* JADX INFO: renamed from: tN */
    static /* synthetic */ int m60003tN(YFl yFl) {
        int i3 = yFl.f67378vc;
        yFl.f67378vc = i3 + 1;
        return i3;
    }

    /* JADX INFO: renamed from: tN */
    private boolean m60004tN() {
        if (this.f67377tN == null) {
            InterfaceC6925Sg interfaceC6925Sg = this.YFl;
            if (interfaceC6925Sg == null || interfaceC6925Sg.getContext() == null || this.YFl.getExecutorService() == null) {
                return false;
            }
        } else {
            InterfaceC6925Sg interfaceC6925Sg2 = this.YFl;
            if (interfaceC6925Sg2 == null || interfaceC6925Sg2.getContext() == null || !this.YFl.isMonitorOpen() || this.YFl.getExecutorService() == null) {
                return false;
            }
        }
        return true;
    }

    public void YFl(final AlY alY) {
        alY.generatorModel().m59994tN();
        if (m60004tN()) {
            alY.generatorModel().m59994tN();
            this.YFl.getExecutorService().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.rkt.YFl.1
                @Override // java.lang.Runnable
                public void run() {
                    YFl yFl = YFl.this;
                    yFl.f67377tN = Boolean.valueOf(yFl.YFl.isMonitorOpen());
                    if (!YFl.this.f67377tN.booleanValue()) {
                        return;
                    }
                    alY.generatorModel().m59994tN();
                    SQLiteDatabase sQLiteDatabase = null;
                    try {
                        try {
                            com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl yFlGeneratorModel = alY.generatorModel();
                            if (yFlGeneratorModel != null) {
                                SQLiteDatabase sQLiteDatabaseYFl = com.bytedance.sdk.openadsdk.rkt.YFl.YFl.YFl();
                                if (sQLiteDatabaseYFl != null) {
                                    try {
                                        sQLiteDatabaseYFl.beginTransaction();
                                        Cursor cursorQuery = sQLiteDatabaseYFl.query("monitor_table", new String[]{BaseEntity.f107935ID, "sdk_version", "scene", "start_count", "success_count", "fail_count", "rit", "tag", "label", "timestamp", "mediation", "is_init", "extra"}, new StringBuilder("sdk_version = ? AND scene = ? AND rit = ? AND tag = ? AND label = ? AND mediation = ? AND is_init = ? AND extra = ?").toString(), new String[]{yFlGeneratorModel.m59988Sg(), yFlGeneratorModel.m59994tN(), yFlGeneratorModel.DSW(), yFlGeneratorModel.qsH(), yFlGeneratorModel.NjR(), yFlGeneratorModel.m59992eT(), String.valueOf(yFlGeneratorModel.YoT()), yFlGeneratorModel.m59987GA()}, null, null, null);
                                        if (cursorQuery != null) {
                                            if (cursorQuery.moveToNext()) {
                                                if (cursorQuery.getColumnIndex(BaseEntity.f107935ID) >= 0) {
                                                    yFlGeneratorModel.YFl(cursorQuery.getLong(cursorQuery.getColumnIndex(BaseEntity.f107935ID)));
                                                }
                                                if (cursorQuery.getColumnIndex("start_count") >= 0) {
                                                    yFlGeneratorModel.YFl(cursorQuery.getInt(cursorQuery.getColumnIndex("start_count")) + yFlGeneratorModel.AlY());
                                                }
                                                if (cursorQuery.getColumnIndex("success_count") >= 0) {
                                                    yFlGeneratorModel.m59989Sg(cursorQuery.getInt(cursorQuery.getColumnIndex("success_count")) + yFlGeneratorModel.m59999wN());
                                                }
                                                if (cursorQuery.getColumnIndex("fail_count") >= 0) {
                                                    yFlGeneratorModel.m59995tN(cursorQuery.getInt(cursorQuery.getColumnIndex("fail_count")) + yFlGeneratorModel.m59997vc());
                                                }
                                                if (cursorQuery.getColumnIndex("timestamp") >= 0) {
                                                    yFlGeneratorModel.m59990Sg(Math.min(cursorQuery.getLong(cursorQuery.getColumnIndex("timestamp")), yFlGeneratorModel.m59993nc()));
                                                }
                                            }
                                            cursorQuery.close();
                                        }
                                        ContentValues contentValues = new ContentValues();
                                        if (yFlGeneratorModel.YFl() > 0) {
                                            contentValues.put(BaseEntity.f107935ID, Long.valueOf(yFlGeneratorModel.YFl()));
                                        }
                                        contentValues.put("sdk_version", yFlGeneratorModel.m59988Sg());
                                        contentValues.put("scene", yFlGeneratorModel.m59994tN());
                                        contentValues.put("start_count", Integer.valueOf(yFlGeneratorModel.AlY()));
                                        contentValues.put("success_count", Integer.valueOf(yFlGeneratorModel.m59999wN()));
                                        contentValues.put("fail_count", Integer.valueOf(yFlGeneratorModel.m59997vc()));
                                        contentValues.put("rit", yFlGeneratorModel.DSW());
                                        contentValues.put("tag", yFlGeneratorModel.qsH());
                                        contentValues.put("label", yFlGeneratorModel.NjR());
                                        contentValues.put("timestamp", Long.valueOf(yFlGeneratorModel.m59993nc()));
                                        contentValues.put("mediation", yFlGeneratorModel.m59992eT());
                                        contentValues.put("is_init", Integer.valueOf(yFlGeneratorModel.YoT()));
                                        contentValues.put("extra", yFlGeneratorModel.m59987GA());
                                        sQLiteDatabaseYFl.insertWithOnConflict("monitor_table", null, contentValues, 5);
                                        sQLiteDatabaseYFl.setTransactionSuccessful();
                                    } catch (Throwable th) {
                                        th = th;
                                        sQLiteDatabase = sQLiteDatabaseYFl;
                                        try {
                                            Log.e("BusMonitorCenter", th.getMessage());
                                            if (sQLiteDatabase != null) {
                                                sQLiteDatabase.endTransaction();
                                                return;
                                            }
                                            return;
                                        } catch (Throwable th2) {
                                            if (sQLiteDatabase == null) {
                                                throw th2;
                                            }
                                            try {
                                                sQLiteDatabase.endTransaction();
                                                throw th2;
                                            } catch (Throwable th3) {
                                                Log.e("BusMonitorCenter", th3.getMessage());
                                                throw th2;
                                            }
                                        }
                                    }
                                }
                                sQLiteDatabase = sQLiteDatabaseYFl;
                            }
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.endTransaction();
                            }
                        } catch (Throwable th4) {
                            Log.e("BusMonitorCenter", th4.getMessage());
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
            });
        }
    }

    public void YFl(final boolean z2) {
        InterfaceC6925Sg interfaceC6925Sg = this.YFl;
        if (interfaceC6925Sg == null || interfaceC6925Sg.getHandler() == null || this.YFl.getContext() == null || this.f67376Sg == null || !this.YFl.isMonitorOpen()) {
            return;
        }
        this.YFl.getHandler().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.rkt.YFl.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    YFl.m60003tN(YFl.this);
                    if (z2) {
                        long jYFl = YFl.this.f67376Sg.YFl();
                        if (jYFl == 0) {
                            YFl.this.f67376Sg.YFl(System.currentTimeMillis());
                            return;
                        } else if (YFl.f67375wN - jYFl < YFl.this.YFl.getUploadIntervalTime()) {
                            return;
                        }
                    }
                    if (YFl.this.YFl.getExecutorService() != null) {
                        YFl.this.YFl.getExecutorService().execute(YFl.this.DSW);
                    }
                } catch (Throwable th) {
                    Log.e("BusMonitorCenter", th.getMessage());
                }
            }
        }, Math.max(this.YFl.getOnceLogInterval(), 10000));
    }
}
