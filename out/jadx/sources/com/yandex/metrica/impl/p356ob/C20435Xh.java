package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Xh */
/* JADX INFO: loaded from: classes6.dex */
public class C20435Xh {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20270R2 f146774a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20410Wh f146775b;

    public C20435Xh(@NonNull C20410Wh c20410Wh) {
        this(c20410Wh, new C20270R2());
    }

    @VisibleForTesting
    C20435Xh(@NonNull C20410Wh c20410Wh, @NonNull C20270R2 c20270r2) {
        this.f146775b = c20410Wh;
        this.f146774a = c20270r2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private JSONObject m131598a() {
        JSONObject jSONObject = new JSONObject();
        String strM131567a = this.f146775b.m131567a();
        if (TextUtils.isEmpty(strM131567a)) {
            return jSONObject;
        }
        try {
            return new JSONObject(strM131567a);
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: a */
    public long m131599a(int i3) {
        return m131598a().optLong(String.valueOf(i3));
    }

    /* JADX INFO: renamed from: a */
    public void m131600a(int i3, long j3) {
        JSONObject jSONObjectM131598a = m131598a();
        try {
            jSONObjectM131598a.put(String.valueOf(i3), j3);
        } catch (Throwable unused) {
        }
        this.f146775b.m131568a(jSONObjectM131598a.toString());
    }

    /* JADX INFO: renamed from: a */
    public void m131601a(long j3) {
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObjectM131598a = m131598a();
        Iterator<String> itKeys = jSONObjectM131598a.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            long jOptLong = jSONObjectM131598a.optLong(next);
            if (this.f146774a.m131144b(jOptLong, j3, "last socket open on " + next)) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jSONObjectM131598a.remove((String) it.next());
        }
        this.f146775b.m131568a(jSONObjectM131598a.toString());
    }
}
