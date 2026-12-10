package com.pgl.ssdk;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.sdk.AppLovinEventTypes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.pgl.ssdk.C */
/* JADX INFO: loaded from: classes12.dex */
public class C18292C {

    /* JADX INFO: renamed from: c */
    private static C18292C f130428c;

    /* JADX INFO: renamed from: a */
    private Context f130429a;

    /* JADX INFO: renamed from: b */
    private List<Integer> f130430b = new ArrayList();

    private C18292C(Context context) {
        this.f130429a = null;
        this.f130429a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C18292C m119199a(Context context) {
        if (f130428c == null) {
            synchronized (C18292C.class) {
                try {
                    if (f130428c == null) {
                        f130428c = new C18292C(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f130428c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0048, code lost:
    
        r1 = (r1 * 10000) + r0;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m119200a() {
        Throwable th;
        int intExtra;
        int iRound = 0;
        try {
            synchronized (this) {
                try {
                    Intent intentRegisterReceiver = this.f130429a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                    intExtra = intentRegisterReceiver == null ? 0 : intentRegisterReceiver.getIntExtra("plugged", 0);
                    try {
                        Intent intentRegisterReceiver2 = this.f130429a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                        if (intentRegisterReceiver2 != null) {
                            iRound = Math.round(((intentRegisterReceiver2.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, 0) / intentRegisterReceiver2.getIntExtra("scale", 0)) * 100.0f) * 10.0f) / 10;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    intExtra = 0;
                }
            }
            try {
                throw th;
            } catch (Exception unused) {
                iRound = intExtra;
                int i3 = iRound * 10000;
                if (i3 == -1) {
                    return;
                }
                this.f130430b.add(Integer.valueOf(i3));
                try {
                    int size = this.f130430b.size();
                    if (size > 20) {
                        ArrayList arrayList = new ArrayList(this.f130430b.subList(size - 10, size));
                        this.f130430b.clear();
                        this.f130430b = arrayList;
                    }
                } catch (Throwable unused2) {
                }
            }
        } catch (Exception unused3) {
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized String m119201b() {
        if (this.f130430b.size() <= 0) {
            return "-1";
        }
        List<Integer> list = this.f130430b;
        return String.valueOf(list.get(list.size() - 1).intValue() % 10000);
    }

    /* JADX INFO: renamed from: c */
    public synchronized String m119202c() {
        return new JSONArray((Collection) this.f130430b).toString();
    }
}
