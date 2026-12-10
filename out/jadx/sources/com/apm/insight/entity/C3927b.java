package com.apm.insight.entity;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.C3940h;
import com.apm.insight.CrashType;
import com.apm.insight.p034l.C3973h;
import com.apm.insight.p034l.C3976k;
import com.apm.insight.p034l.C3981p;
import com.apm.insight.p034l.C3986u;
import com.apm.insight.runtime.C3999a;
import com.json.C14107tj;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.entity.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C3927b {

    /* JADX INFO: renamed from: a */
    private static ConcurrentLinkedQueue<C3940h> f52039a = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: b */
    private static ConcurrentHashMap<Integer, C3940h> f52040b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.apm.insight.entity.b$a */
    /* JADX INFO: loaded from: classes5.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo44456a(JSONObject jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public static File m44615a(File file) {
        return new File(file, "all_data.json");
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static JSONArray m44616a() {
        C3940h next;
        JSONArray jSONArray = new JSONArray();
        Iterator<C3940h> it = f52039a.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            jSONArray.put(next.m44715c());
        }
        return jSONArray;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static JSONArray m44617a(Object obj) {
        JSONArray jSONArray = new JSONArray();
        for (C3940h c3940h : f52039a) {
            if (c3940h != null && c3940h.m44712a(obj)) {
                jSONArray.put(c3940h.m44711a(CrashType.JAVA, (JSONArray) null));
                break;
            }
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: a */
    public static JSONArray m44618a(Object obj, Throwable th, StackTraceElement[] stackTraceElementArr) {
        for (C3940h c3940h : f52039a) {
            if (c3940h != null && c3940h.m44712a(obj)) {
                JSONArray jSONArrayM44707a = c3940h.m44707a(stackTraceElementArr, th);
                JSONArray jSONArray = new JSONArray();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C14107tj.SESSION_HISTORY_KEY_AD_ID, c3940h.m44714b());
                    jSONObject.put("lines", jSONArrayM44707a);
                    jSONArray.put(jSONObject);
                } catch (Throwable unused) {
                }
                return jSONArray;
            }
        }
        return null;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static JSONArray m44619a(String str) {
        C3940h next;
        JSONArray jSONArray = new JSONArray();
        String[] strArrSplit = str.split("\n");
        Iterator<C3940h> it = f52039a.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            if (C3999a.m45213b(next.m44714b())) {
                JSONArray jSONArrayM44709a = next.m44709a(strArrSplit);
                if (!C3976k.m44975a(jSONArrayM44709a)) {
                    jSONArray.put(next.m44711a(CrashType.ANR, jSONArrayM44709a));
                }
            }
        }
        return jSONArray;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static JSONArray m44620a(String str, String str2, JSONArray jSONArray) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArray2 = new JSONArray();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i3);
            if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("header")) != null && C3999a.m45215c(String.valueOf(jSONObjectOptJSONObject.opt(C14107tj.SESSION_HISTORY_KEY_AD_ID))) && (TextUtils.isEmpty(jSONObjectOptJSONObject.optString("package")) || m44624a(str, jSONObjectOptJSONObject.optJSONArray("so_list"), str2, jSONObjectOptJSONObject.optJSONArray("so_list")))) {
                jSONArray2.put(jSONObjectOptJSONObject2);
            }
        }
        return jSONArray2;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static JSONArray m44621a(Throwable th, Thread thread, @Nullable File file) {
        C3940h next;
        JSONArray jSONArray = new JSONArray();
        StackTraceElement[] stackTraceElementArrM45092b = C3986u.m45092b(th);
        Iterator<C3940h> it = f52039a.iterator();
        while (true) {
            if (!it.hasNext() || (next = it.next()) == null) {
                break;
            }
            if (C3999a.m45211a(next.m44714b())) {
                JSONArray jSONArrayM44708a = next.m44708a(stackTraceElementArrM45092b, th, thread != null ? thread.getName() : null);
                if (!C3976k.m44975a(jSONArrayM44708a)) {
                    jSONArray.put(next.m44711a(CrashType.JAVA, jSONArrayM44708a));
                }
            } else {
                C3981p.m45041a((Object) ("not enable javaCrash aid: " + next.m44714b()));
            }
        }
        if (C3976k.m44975a(jSONArray)) {
            return null;
        }
        if (file != null) {
            try {
                C3973h.m44943a(new File(file, "all_data.json"), jSONArray, false);
            } catch (IOException unused) {
            }
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: a */
    public static void m44622a(@NonNull C3940h c3940h) {
        f52039a.add(c3940h);
        if (c3940h.m44716d()) {
            f52040b.put(4444, c3940h);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m44623a(JSONObject jSONObject, JSONArray jSONArray, a aVar) {
        JSONObject jSONObjectOptJSONObject;
        C3981p.m45041a((Object) ("uploadFromFile with allData " + jSONArray));
        JSONArray jSONArray2 = new JSONArray();
        for (int i3 = 0; i3 < jSONArray.length() && (jSONObjectOptJSONObject = jSONArray.optJSONObject(i3)) != null; i3++) {
            if (C3976k.m44970a(jSONObjectOptJSONObject, 0, "header", "single_upload") == 1) {
                JSONObject jSONObject2 = new JSONObject();
                C3926a.m44586b(jSONObject2, jSONObject);
                C3926a.m44586b(jSONObject2, jSONObjectOptJSONObject);
                aVar.mo44456a(jSONObject2);
            } else {
                jSONArray2.put(jSONObjectOptJSONObject);
            }
        }
        if (jSONArray2.length() == 0) {
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        C3926a.m44586b(jSONObject3, jSONObject);
        try {
            jSONObject3.put("all_data", jSONArray2);
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
        aVar.mo44456a(jSONObject3);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m44624a(String str, JSONArray jSONArray, String str2, JSONArray jSONArray2) {
        if (!C3976k.m44975a(jSONArray)) {
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                if (str.contains(jSONArray.optString(i3))) {
                    return true;
                }
            }
        }
        if (!C3976k.m44975a(jSONArray2)) {
            for (int i4 = 0; i4 < jSONArray2.length(); i4++) {
                String strOptString = jSONArray2.optString(i4);
                if (strOptString != null && strOptString.contains(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static String m44625b(Object obj) {
        for (C3940h c3940h : f52039a) {
            if (c3940h != null && c3940h.m44712a(obj)) {
                return c3940h.m44714b();
            }
        }
        return null;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static JSONArray m44626b() {
        C3940h next;
        JSONArray jSONArray = new JSONArray();
        Iterator<C3940h> it = f52039a.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            jSONArray.put(next.m44710a((CrashType) null));
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: c */
    public static int m44627c() {
        return f52039a.size();
    }

    /* JADX INFO: renamed from: d */
    public static List<String> m44628d() {
        C3940h next;
        ArrayList arrayList = new ArrayList();
        Iterator<C3940h> it = f52039a.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            arrayList.add(next.m44714b());
        }
        return arrayList;
    }
}
