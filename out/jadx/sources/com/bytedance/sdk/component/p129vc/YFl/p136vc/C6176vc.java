package com.bytedance.sdk.component.p129vc.YFl.p136vc;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.C6165tN;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.component.vc.YFl.vc.vc */
/* JADX INFO: loaded from: classes7.dex */
public class C6176vc implements InterfaceC6177wN {
    private Context YFl;

    public C6176vc(Context context) {
        this.YFl = context;
    }

    /* JADX INFO: renamed from: Sg */
    public static String m57688Sg() {
        return "CREATE TABLE IF NOT EXISTS trackurl (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,url TEXT ,replaceholder INTEGER default 0, retry INTEGER default 0)";
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.p136vc.InterfaceC6177wN
    /* JADX INFO: renamed from: Sg */
    public void mo57689Sg(AlY alY) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", alY.YFl());
        contentValues.put("url", alY.m57675Sg());
        contentValues.put("replaceholder", Integer.valueOf(alY.m57681tN() ? 1 : 0));
        contentValues.put("retry", Integer.valueOf(alY.AlY()));
        contentValues.put("error_code", alY.DSW());
        contentValues.put("error_msg", alY.NjR());
        contentValues.put("url_type", Integer.valueOf(alY.m57683wN()));
        contentValues.put("ad_id", alY.m57682vc());
        C6165tN.YFl(this.YFl, "trackurl", contentValues, "id=?", new String[]{alY.YFl()});
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.p136vc.InterfaceC6177wN
    public AlY YFl(String str) {
        Cursor cursorYFl = C6165tN.YFl(this.YFl, "trackurl", null, "id=?", new String[]{str}, null, null, null);
        if (cursorYFl != null && cursorYFl.moveToFirst()) {
            try {
                String string = cursorYFl.getString(cursorYFl.getColumnIndex("id"));
                String string2 = cursorYFl.getString(cursorYFl.getColumnIndex("url"));
                boolean z2 = cursorYFl.getInt(cursorYFl.getColumnIndex("replaceholder")) > 0;
                int i3 = cursorYFl.getInt(cursorYFl.getColumnIndex("retry"));
                int i4 = cursorYFl.getInt(cursorYFl.getColumnIndex("url_type"));
                String string3 = cursorYFl.getString(cursorYFl.getColumnIndex("ad_id"));
                String string4 = cursorYFl.getString(cursorYFl.getColumnIndex("error_code"));
                String string5 = cursorYFl.getString(cursorYFl.getColumnIndex("error_msg"));
                AlY alY = new AlY(string, string2, z2, i4, string3);
                alY.YFl(i3);
                if (!TextUtils.isEmpty(string4)) {
                    alY.YFl(string4);
                }
                if (!TextUtils.isEmpty(string5)) {
                    alY.m57677Sg(string5);
                }
                cursorYFl.close();
                return alY;
            } catch (Throwable th) {
                try {
                    th.getMessage();
                    cursorYFl.close();
                    cursorYFl = null;
                } catch (Throwable th2) {
                    cursorYFl.close();
                    throw th2;
                }
            }
        }
        if (cursorYFl != null) {
            cursorYFl.close();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.p136vc.InterfaceC6177wN
    public List<AlY> YFl() {
        LinkedList linkedList = new LinkedList();
        Cursor cursorYFl = C6165tN.YFl(this.YFl, "trackurl", null, null, null, null, null, null);
        if (cursorYFl != null) {
            while (cursorYFl.moveToNext()) {
                try {
                    try {
                        String string = cursorYFl.getString(cursorYFl.getColumnIndex("id"));
                        String string2 = cursorYFl.getString(cursorYFl.getColumnIndex("url"));
                        boolean z2 = cursorYFl.getInt(cursorYFl.getColumnIndex("replaceholder")) > 0;
                        int i3 = cursorYFl.getInt(cursorYFl.getColumnIndex("retry"));
                        int i4 = cursorYFl.getInt(cursorYFl.getColumnIndex("url_type"));
                        String string3 = cursorYFl.getString(cursorYFl.getColumnIndex("ad_id"));
                        String string4 = cursorYFl.getString(cursorYFl.getColumnIndex("error_code"));
                        String string5 = cursorYFl.getString(cursorYFl.getColumnIndex("error_msg"));
                        AlY alY = new AlY(string, string2, z2, i4, string3);
                        alY.YFl(i3);
                        if (!TextUtils.isEmpty(string4)) {
                            alY.YFl(string4);
                        }
                        if (!TextUtils.isEmpty(string5)) {
                            alY.m57677Sg(string5);
                        }
                        linkedList.add(alY);
                    } catch (Throwable unused) {
                    }
                } finally {
                    cursorYFl.close();
                }
            }
            cursorYFl.close();
        }
        return linkedList;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.p136vc.InterfaceC6177wN
    public void YFl(AlY alY) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", alY.YFl());
        contentValues.put("url", alY.m57675Sg());
        contentValues.put("replaceholder", Integer.valueOf(alY.m57681tN() ? 1 : 0));
        contentValues.put("retry", Integer.valueOf(alY.AlY()));
        contentValues.put("url_type", Integer.valueOf(alY.m57683wN()));
        contentValues.put("ad_id", alY.m57682vc());
        contentValues.put("error_code", alY.DSW());
        contentValues.put("error_msg", alY.NjR());
        C6165tN.YFl(this.YFl, "trackurl", contentValues);
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.p136vc.InterfaceC6177wN
    /* JADX INFO: renamed from: tN */
    public void mo57690tN(AlY alY) {
        C6165tN.YFl(this.YFl, "trackurl", "id=?", new String[]{alY.YFl()});
    }
}
