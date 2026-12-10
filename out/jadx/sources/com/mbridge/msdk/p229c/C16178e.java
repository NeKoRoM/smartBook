package com.mbridge.msdk.p229c;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.c.e */
/* JADX INFO: loaded from: classes10.dex */
public final class C16178e {

    /* JADX INFO: renamed from: a */
    public int f121880a;

    /* JADX INFO: renamed from: b */
    private HashMap<String, C16179f> f121881b;

    /* JADX INFO: renamed from: com.mbridge.msdk.c.e$a */
    /* JADX INFO: loaded from: classes4.dex */
    static class a {

        /* JADX INFO: renamed from: a */
        private static final C16178e f121882a = new C16178e();
    }

    private C16178e() {
        this.f121880a = 6;
        this.f121881b = new HashMap<>();
    }

    /* JADX INFO: renamed from: a */
    public static C16178e m111471a() {
        return a.f121882a;
    }

    /* JADX INFO: renamed from: a */
    public final int m111472a(String str) {
        HashMap<String, C16179f> map;
        C16179f c16179f;
        int i3;
        if (TextUtils.isEmpty(str) || (map = this.f121881b) == null || !map.containsKey(str) || (c16179f = this.f121881b.get(str)) == null) {
            return 0;
        }
        if (c16179f.m111479b()) {
            i3 = 1;
        } else {
            i3 = c16179f.m111475a() >= this.f121880a ? 2 : 0;
        }
        c16179f.m111477a(false);
        return i3;
    }

    /* JADX INFO: renamed from: b */
    public final void m111473b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (this.f121881b == null) {
                this.f121881b = new HashMap<>();
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String string = jSONObject.getString(next);
                C16179f c16179f = new C16179f();
                c16179f.m111476a(next);
                c16179f.m111478b(string);
                this.f121881b.put(next, c16179f);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }
}
