package com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN;
import com.bytedance.sdk.component.p129vc.YFl.YFl.InterfaceC6170wN;
import com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.C6165tN;
import com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY;
import com.bytedance.sdk.component.p129vc.YFl.p135tN.C6172Sg;
import com.bytedance.sdk.component.p129vc.YFl.qsH;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class YFl extends AbstractC6162tN {
    private com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl AlY;
    protected List<String> YFl;

    /* JADX INFO: renamed from: tN */
    private final Context f64750tN;

    public YFl(Context context, com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl yFl) {
        super(context);
        this.YFl = new ArrayList();
        this.f64750tN = context;
        this.AlY = yFl;
        if (yFl == null) {
            this.AlY = com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl.m57536tN();
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static String m57639Sg(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    /* JADX INFO: renamed from: Sg */
    private void m57640Sg(int i3, long j3) {
        if (j3 > 0 || i3 > 0) {
            C6165tN.YFl(m57643wN(), mo57632Sg(), "gen_time <? OR retry >?", new String[]{String.valueOf(System.currentTimeMillis() - j3), String.valueOf(i3)});
            mo57632Sg();
        }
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

    public byte AlY() {
        return (byte) 0;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl.AbstractC6162tN
    /* JADX INFO: renamed from: Sg */
    public String mo57632Sg() {
        InterfaceC6170wN interfaceC6170wNAlY = qsH.DSW().AlY();
        if (interfaceC6170wNAlY != null) {
            return interfaceC6170wNAlY.mo57645Sg();
        }
        return null;
    }

    /* JADX INFO: renamed from: Sg */
    public void m57641Sg(List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> list) {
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

    /* JADX WARN: Code duplicated, block: B:21:0x0029 A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r0 r1
      0x0029: PHI (r0v3 android.database.Cursor) = (r0v2 android.database.Cursor), (r0v4 android.database.Cursor) binds: [B:16:0x0033, B:10:0x0027] A[DONT_GENERATE, DONT_INLINE]
      0x0029: PHI (r1v3 int) = (r1v0 int), (r1v5 int) binds: [B:16:0x0033, B:10:0x0027] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public int YFl() {
        Cursor cursorYFl = null;
        int i3 = 0;
        try {
            cursorYFl = C6165tN.YFl(m57643wN(), mo57632Sg(), new String[]{"count(1)"}, null, null, null, null, null);
            if (cursorYFl != null) {
                cursorYFl.moveToFirst();
                i3 = cursorYFl.getInt(0);
            }
        } catch (Exception unused) {
        } finally {
            if (cursorYFl != null) {
                try {
                    cursorYFl.close();
                } catch (Exception unused2) {
                }
            }
        }
        return i3;
    }

    public List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> YFl(int i3, String str) {
        String str2;
        String[] strArr;
        String str3;
        byte b3;
        Cursor cursorYFl;
        long jYFl = com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.YFl(i3, m57643wN());
        mo57632Sg();
        if (jYFl <= 0) {
            jYFl = 1;
        } else if (jYFl > 100) {
            jYFl = 100;
        }
        String str4 = str + " DESC limit " + jYFl;
        ArrayList arrayList = new ArrayList();
        this.YFl.clear();
        long jM57657lG = qsH.DSW().m57657lG();
        if (jM57657lG > 0) {
            strArr = new String[]{String.valueOf(System.currentTimeMillis() - jM57657lG)};
            str2 = "gen_time>?";
        } else {
            str2 = null;
            strArr = null;
        }
        if (com.bytedance.sdk.component.p129vc.YFl.p135tN.YFl.AlY() && AlY() == 3) {
            b3 = 3;
            str3 = "id";
            cursorYFl = C6165tN.YFl(m57643wN(), mo57632Sg(), new String[]{"id", "value", "encrypt", "channel"}, str2, strArr, null, null, str4);
        } else {
            str3 = "id";
            b3 = 3;
            cursorYFl = C6165tN.YFl(m57643wN(), mo57632Sg(), new String[]{str3, "value", "encrypt"}, str2, strArr, null, null, str4);
        }
        Cursor cursor = cursorYFl;
        if (cursor != null) {
            try {
                InterfaceC6178wN interfaceC6178wNRkt = qsH.DSW().rkt();
                while (cursor.moveToNext()) {
                    try {
                        String string = cursor.getString(cursor.getColumnIndex(str3));
                        String string2 = cursor.getString(cursor.getColumnIndex("value"));
                        int i4 = cursor.getInt(cursor.getColumnIndex("encrypt"));
                        int i5 = (com.bytedance.sdk.component.p129vc.YFl.p135tN.YFl.AlY() && AlY() == b3) ? cursor.getInt(cursor.getColumnIndex("channel")) : 0;
                        if (i4 == 1) {
                            try {
                                string2 = interfaceC6178wNRkt.YFl(string2);
                            } catch (Throwable th) {
                                th = th;
                                th.getMessage();
                            }
                        }
                        if (TextUtils.isEmpty(string2)) {
                            this.YFl.add(string);
                        } else {
                            if (arrayList.size() > 100) {
                                break;
                            }
                            JSONObject jSONObject = new JSONObject(string2);
                            com.bytedance.sdk.component.p129vc.YFl.AlY.YFl.YFl yFl = new com.bytedance.sdk.component.p129vc.YFl.AlY.YFl.YFl(string, jSONObject);
                            yFl.YFl(AlY());
                            yFl.mo57526Sg(mo57633tN());
                            if (com.bytedance.sdk.component.p129vc.YFl.p135tN.YFl.AlY() && AlY() == b3) {
                                yFl.YFl(i5);
                            }
                            com.bytedance.sdk.component.p129vc.YFl.p135tN.YFl.YFl(jSONObject, yFl);
                            arrayList.add(yFl);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                try {
                    cursor.close();
                    if (!this.YFl.isEmpty()) {
                        YFl(this.YFl);
                        this.YFl.clear();
                    }
                } catch (Exception unused) {
                }
            } catch (Throwable th3) {
                try {
                    cursor.close();
                    if (!this.YFl.isEmpty()) {
                        YFl(this.YFl);
                        this.YFl.clear();
                    }
                } catch (Exception unused2) {
                }
                throw th3;
            }
        }
        mo57632Sg();
        arrayList.size();
        return arrayList;
    }

    public List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> YFl(String str) {
        com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl yFl = this.AlY;
        return yFl == null ? new ArrayList() : YFl(yFl.m57538Sg(), str);
    }

    public void YFl(int i3, long j3) {
        m57640Sg(i3, j3);
    }

    protected void YFl(List<String> list) {
        mo57632Sg();
        list.size();
        C6165tN.YFl(m57643wN(), "DELETE FROM " + mo57632Sg() + " WHERE " + YFl("id", list, 1000, true));
        C6172Sg.YFl(AlY.AlY.m57570RX(), list.size());
        m57642tN(list);
    }

    public boolean YFl(int i3) {
        if (this.AlY == null) {
            return false;
        }
        int iYFl = YFl();
        int iYFl2 = this.AlY.YFl();
        mo57632Sg();
        if (com.bytedance.sdk.component.p129vc.YFl.p135tN.YFl.m57670tN() && (i3 == 1 || i3 == 2)) {
            return iYFl > 0;
        }
        return iYFl >= iYFl2;
    }

    /* JADX INFO: renamed from: tN */
    public byte mo57633tN() {
        return (byte) 2;
    }
}
