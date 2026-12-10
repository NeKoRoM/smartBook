package com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl;
import com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.C6165tN;
import com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY;
import com.bytedance.sdk.component.p129vc.YFl.p135tN.C6172Sg;
import com.bytedance.sdk.component.p129vc.YFl.qsH;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class DSW extends AbstractC6162tN {
    protected List<String> YFl;

    /* JADX INFO: renamed from: tN */
    private YFl f64749tN;

    public DSW(Context context, YFl yFl) {
        super(context);
        this.YFl = new ArrayList();
        this.f64749tN = yFl;
        if (yFl == null) {
            this.f64749tN = YFl.m57536tN();
        }
    }

    /* JADX INFO: renamed from: Sg */
    private void m57634Sg(int i3, long j3) {
        C6165tN.YFl(m57643wN(), mo57632Sg(), "gen_time <? AND retry >?", new String[]{String.valueOf(System.currentTimeMillis() - j3), String.valueOf(i3)});
    }

    private static String YFl(String str, String str2) {
        return !TextUtils.isEmpty(str) ? str : str2;
    }

    private static String YFl(String str, List<?> list, int i3, boolean z2) {
        String str2 = z2 ? " IN " : " NOT IN ";
        String str3 = z2 ? " OR " : " AND ";
        int iMin = Math.min(i3, 1000);
        int size = list.size();
        int i4 = size % iMin == 0 ? size / iMin : (size / iMin) + 1;
        StringBuilder sb = new StringBuilder();
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = i5 * iMin;
            String strYFl = YFl(TextUtils.join("','", list.subList(i6, Math.min(i6 + iMin, size))), "");
            if (i5 != 0) {
                sb.append(str3);
            }
            sb.append(str);
            sb.append(str2);
            sb.append("('");
            sb.append(strYFl);
            sb.append("')");
        }
        return YFl(sb.toString(), str + str2 + "('')");
    }

    /* JADX INFO: renamed from: tN */
    public static String m57635tN(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0026 A[EXC_TOP_SPLITTER, PHI: r0 r1
      0x0026: PHI (r0v2 int) = (r0v0 int), (r0v6 int) binds: [B:12:0x002b, B:8:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x0026: PHI (r1v2 android.database.Cursor) = (r1v1 android.database.Cursor), (r1v4 android.database.Cursor) binds: [B:12:0x002b, B:8:0x0024] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public int AlY() {
        Cursor cursorYFl;
        int i3 = 0;
        try {
            cursorYFl = C6165tN.YFl(m57643wN(), mo57632Sg(), new String[]{"count(1)"}, null, null, null, null, null);
            if (cursorYFl != null) {
                try {
                    cursorYFl.moveToFirst();
                    i3 = cursorYFl.getInt(0);
                } catch (Throwable unused) {
                    if (cursorYFl != null) {
                        try {
                            cursorYFl.close();
                        } catch (Exception unused2) {
                        }
                    }
                }
            }
            if (cursorYFl != null) {
                cursorYFl.close();
            }
        } catch (Throwable unused3) {
            cursorYFl = null;
        }
        return i3;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl.AbstractC6162tN
    /* JADX INFO: renamed from: Sg */
    public String mo57632Sg() {
        return qsH.DSW().AlY().AlY();
    }

    /* JADX INFO: renamed from: Sg */
    public List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> m57636Sg(String str) {
        YFl yFl = this.f64749tN;
        return yFl == null ? new ArrayList() : YFl(yFl.m57538Sg(), str);
    }

    /* JADX INFO: renamed from: Sg */
    public void m57637Sg(List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        for (com.bytedance.sdk.component.p129vc.YFl.AlY.YFl yFl : list) {
            linkedList.add(yFl.mo57532tN());
            com.bytedance.sdk.component.p129vc.YFl.p135tN.YFl.m57667nc(yFl);
        }
        mo57632Sg();
        linkedList.size();
        C6165tN.YFl(m57643wN(), "DELETE FROM " + mo57632Sg() + " WHERE " + YFl("id", linkedList, 1000, true));
        m57642tN(linkedList);
    }

    public byte YFl() {
        return (byte) 1;
    }

    public List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> YFl(int i3, String str) {
        long jYFl = com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.YFl(i3, m57643wN());
        if (jYFl <= 0) {
            jYFl = 1;
        } else if (jYFl > 100) {
            jYFl = 100;
        }
        ArrayList arrayList = new ArrayList();
        this.YFl.clear();
        Cursor cursorYFl = C6165tN.YFl(m57643wN(), mo57632Sg(), new String[]{"id", "value", "encrypt"}, null, null, null, null, str + " DESC limit " + jYFl);
        if (cursorYFl != null) {
            while (cursorYFl.moveToNext()) {
                try {
                    try {
                        String string = cursorYFl.getString(cursorYFl.getColumnIndex("id"));
                        String string2 = cursorYFl.getString(cursorYFl.getColumnIndex("value"));
                        if (cursorYFl.getInt(cursorYFl.getColumnIndex("encrypt")) == 1) {
                            string2 = qsH.DSW().rkt().YFl(string2);
                        }
                        if (TextUtils.isEmpty(string2)) {
                            this.YFl.add(string);
                        } else {
                            if (arrayList.size() > 100) {
                                break;
                            }
                            com.bytedance.sdk.component.p129vc.YFl.AlY.YFl.YFl yFl = new com.bytedance.sdk.component.p129vc.YFl.AlY.YFl.YFl(string, new JSONObject(string2));
                            yFl.mo57526Sg(mo57638tN());
                            yFl.YFl(YFl());
                            arrayList.add(yFl);
                        }
                    } catch (Throwable unused) {
                    }
                } finally {
                    try {
                        cursorYFl.close();
                        if (!this.YFl.isEmpty()) {
                            YFl(this.YFl);
                            this.YFl.clear();
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
        }
        return arrayList;
    }

    public void YFl(int i3, long j3) {
        m57634Sg(i3, j3);
    }

    protected void YFl(List<String> list) {
        mo57632Sg();
        list.size();
        C6165tN.YFl(m57643wN(), "DELETE FROM " + mo57632Sg() + " WHERE " + YFl("id", list, 1000, true));
        C6172Sg.YFl(AlY.AlY.m57570RX(), list.size());
        m57642tN(list);
    }

    public boolean YFl(int i3) {
        return this.f64749tN != null && AlY() >= this.f64749tN.YFl();
    }

    /* JADX INFO: renamed from: tN */
    public byte mo57638tN() {
        return (byte) 2;
    }
}
