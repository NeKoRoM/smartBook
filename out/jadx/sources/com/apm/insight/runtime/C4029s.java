package com.apm.insight.runtime;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.apm.insight.C3915c;
import com.apm.insight.C3944i;
import com.apm.insight.entity.Header;
import com.apm.insight.p034l.C3973h;
import com.apm.insight.p034l.C3979n;
import com.apm.insight.p034l.C3981p;
import com.apm.insight.runtime.p035a.C4001b;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.runtime.s */
/* JADX INFO: loaded from: classes9.dex */
public class C4029s {

    /* JADX INFO: renamed from: a */
    private static C4029s f52426a;

    /* JADX INFO: renamed from: b */
    private File f52427b;

    /* JADX INFO: renamed from: c */
    private File f52428c;

    /* JADX INFO: renamed from: d */
    private File f52429d;

    /* JADX INFO: renamed from: e */
    private Context f52430e;

    /* JADX INFO: renamed from: f */
    private a f52431f = null;

    /* JADX INFO: renamed from: com.apm.insight.runtime.s$a */
    /* JADX INFO: loaded from: classes13.dex */
    private static class a {

        /* JADX INFO: renamed from: a */
        private long f52434a;

        /* JADX INFO: renamed from: b */
        private long f52435b;

        /* JADX INFO: renamed from: c */
        private File f52436c;

        /* JADX INFO: renamed from: d */
        private JSONObject f52437d;

        private a(File file) {
            long j3;
            this.f52437d = null;
            this.f52436c = file;
            String[] strArrSplit = file.getName().split("-|\\.");
            if (strArrSplit.length >= 2) {
                this.f52434a = Long.parseLong(strArrSplit[0]);
                j3 = Long.parseLong(strArrSplit[1]);
            } else {
                String name = file.getName();
                if (TextUtils.isEmpty(name) || name.length() < 13) {
                    return;
                }
                String strSubstring = name.substring(0, 13);
                if (!TextUtils.isDigitsOnly(strSubstring)) {
                    return;
                }
                j3 = Long.parseLong(strSubstring);
                this.f52434a = j3;
            }
            this.f52435b = j3;
        }

        /* JADX INFO: renamed from: a */
        private String m45443a() {
            return this.f52434a + "-" + this.f52435b + ".ctx";
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m45445a(long j3) {
            this.f52435b = j3;
            this.f52436c.renameTo(new File(this.f52436c.getParent(), m45443a()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public JSONObject m45448b() {
            if (this.f52437d == null) {
                try {
                    this.f52437d = new JSONObject(C3973h.m44957c(this.f52436c.getAbsolutePath()));
                } catch (Throwable unused) {
                }
                if (this.f52437d == null) {
                    this.f52437d = new JSONObject();
                }
            }
            return this.f52437d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public boolean m45449b(long j3) {
            long j4 = this.f52434a;
            if (j4 > j3 && j4 - j3 > 604800000) {
                return true;
            }
            long j5 = this.f52435b;
            if (j5 >= j3 || j3 - j5 <= 604800000) {
                return this.f52436c.lastModified() < j3 && j3 - this.f52436c.lastModified() > 604800000;
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public void m45452c() {
            this.f52436c.delete();
        }
    }

    private C4029s(Context context) {
        File fileM45010c = C3979n.m45010c(context);
        if (!fileM45010c.exists() || (!fileM45010c.isDirectory() && fileM45010c.delete())) {
            fileM45010c.mkdirs();
            C4001b.m45233a();
        }
        this.f52427b = fileM45010c;
        this.f52428c = new File(fileM45010c, "did");
        this.f52429d = new File(fileM45010c, "device_uuid");
        this.f52430e = context;
    }

    /* JADX INFO: renamed from: a */
    public static int m45426a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (Header.m44563c(jSONObject)) {
            return 2;
        }
        if (Header.m44563c(jSONObject2)) {
            return 0;
        }
        return (String.valueOf(jSONObject2.opt("update_version_code")).equals(String.valueOf(jSONObject.opt("update_version_code"))) && Header.m44564d(jSONObject)) ? 1 : 2;
    }

    /* JADX INFO: renamed from: a */
    public static C4029s m45427a() {
        if (f52426a == null) {
            f52426a = new C4029s(C3944i.m44756g());
        }
        return f52426a;
    }

    /* JADX INFO: renamed from: a */
    private void m45428a(long j3, long j4, JSONObject jSONObject, JSONArray jSONArray) {
        File file = new File(this.f52427b, "" + j3 + "-" + j4 + ".ctx");
        File file2 = new File(this.f52427b, "" + j3 + "-" + j4 + ".allData");
        try {
            C3973h.m44944a(file, jSONObject, false);
            C3973h.m44943a(file2, jSONArray, false);
            this.f52431f = new a(file);
        } catch (IOException e3) {
            C3915c.m44529a().m44537a("NPTH_CATCH", e3);
        }
    }

    /* JADX INFO: renamed from: c */
    private a m45429c() {
        if (this.f52431f == null) {
            m45432d(".ctx");
        }
        return this.f52431f;
    }

    /* JADX INFO: renamed from: c */
    private void m45430c(long j3) {
        try {
            ArrayList<a> arrayListM45432d = m45432d("");
            if (arrayListM45432d.size() <= 6) {
                return;
            }
            for (a aVar : arrayListM45432d) {
                if (aVar.m45449b(j3)) {
                    aVar.m45452c();
                }
            }
        } catch (Throwable th) {
            C3915c.m44529a().m44537a("NPTH_CATCH", th);
        }
    }

    /* JADX INFO: renamed from: d */
    private File m45431d(long j3) {
        for (a aVar : m45432d(".ctx")) {
            if (j3 >= aVar.f52434a && j3 <= aVar.f52435b) {
                return aVar.f52436c;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private ArrayList<a> m45432d(final String str) {
        File[] fileArrListFiles = this.f52427b.listFiles(new FilenameFilter() { // from class: com.apm.insight.runtime.s.1
            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str2) {
                return str2.endsWith(str) && Pattern.compile("^\\d{1,13}-\\d{1,13}.*").matcher(str2).matches();
            }
        });
        ArrayList<a> arrayList = new ArrayList<>();
        if (fileArrListFiles == null) {
            return arrayList;
        }
        C3981p.m45041a((Object) ("foundRuntimeContextFiles " + fileArrListFiles.length));
        a aVar = null;
        for (File file : fileArrListFiles) {
            try {
                a aVar2 = new a(file);
                arrayList.add(aVar2);
                if (this.f52431f == null && ".ctx".equals(str) && (aVar == null || aVar2.f52435b >= aVar.f52435b)) {
                    aVar = aVar2;
                }
            } catch (Throwable th) {
                C3915c.m44529a().m44537a("NPTH_CATCH", th);
            }
        }
        if (this.f52431f == null && aVar != null) {
            this.f52431f = aVar;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    private File m45433e(long j3) {
        for (a aVar : m45432d(".allData")) {
            if (j3 >= aVar.f52434a && j3 <= aVar.f52435b) {
                return aVar.f52436c;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    private File m45434f(long j3) {
        a aVar = null;
        for (a aVar2 : m45432d(".ctx")) {
            if (aVar == null || Math.abs(aVar.f52435b - j3) > Math.abs(aVar2.f52435b - j3)) {
                aVar = aVar2;
            }
        }
        if (aVar == null) {
            return null;
        }
        return aVar.f52436c;
    }

    /* JADX INFO: renamed from: g */
    private File m45435g(long j3) {
        a aVar = null;
        for (a aVar2 : m45432d(".allData")) {
            if (aVar == null || Math.abs(aVar.f52435b - j3) > Math.abs(aVar2.f52435b - j3)) {
                aVar = aVar2;
            }
        }
        if (aVar == null) {
            return null;
        }
        return aVar.f52436c;
    }

    /* JADX INFO: renamed from: a */
    public String m45436a(String str) {
        try {
            return C3973h.m44957c(this.f52429d.getAbsolutePath());
        } catch (Throwable unused) {
            return str;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public JSONObject m45437a(long j3) {
        boolean z2;
        String strM44957c;
        File fileM45431d = m45431d(j3);
        if (fileM45431d == null) {
            fileM45431d = m45434f(j3);
            z2 = true;
        } else {
            z2 = false;
        }
        JSONObject jSONObject = null;
        if (fileM45431d != null) {
            try {
                strM44957c = C3973h.m44957c(fileM45431d.getAbsolutePath());
                try {
                    jSONObject = new JSONObject(strM44957c);
                } catch (Throwable th) {
                    th = th;
                    C3915c.m44529a().m44537a("NPTH_CATCH", new IOException("content :" + strM44957c, th));
                }
            } catch (Throwable th2) {
                th = th2;
                strM44957c = null;
            }
        }
        if (jSONObject != null && z2) {
            try {
                jSONObject.put("unauthentic_version", 1);
            } catch (JSONException e3) {
                C3915c.m44529a().m44537a("NPTH_CATCH", e3);
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public void m45438a(Map<String, Object> map, JSONArray jSONArray) {
        JSONObject jSONObjectM44573a = Header.m44555a(this.f52430e).m44573a(map);
        if (Header.m44563c(jSONObjectM44573a)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        a aVarM45429c = m45429c();
        if (aVarM45429c == null) {
            m45428a(jCurrentTimeMillis, jCurrentTimeMillis, jSONObjectM44573a, jSONArray);
            return;
        }
        int iM45426a = m45426a(aVarM45429c.m45448b(), jSONObjectM44573a);
        if (iM45426a == 1) {
            m45428a(aVarM45429c.f52434a, jCurrentTimeMillis, jSONObjectM44573a, jSONArray);
            C3973h.m44949a(aVarM45429c.f52436c);
        } else if (iM45426a == 2) {
            m45428a(jCurrentTimeMillis, jCurrentTimeMillis, jSONObjectM44573a, jSONArray);
        } else if (iM45426a == 3) {
            aVarM45429c.m45445a(jCurrentTimeMillis);
        }
        m45430c(jCurrentTimeMillis);
    }

    /* JADX INFO: renamed from: b */
    protected String m45439b() {
        try {
            return C3973h.m44957c(this.f52428c.getAbsolutePath());
        } catch (Throwable unused) {
            return "0";
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public JSONArray m45440b(long j3) {
        String strM44957c;
        File fileM45433e = m45433e(j3);
        if (fileM45433e == null) {
            fileM45433e = m45435g(j3);
        }
        if (fileM45433e == null) {
            return null;
        }
        try {
            strM44957c = C3973h.m44957c(fileM45433e.getAbsolutePath());
            try {
                return new JSONArray(strM44957c);
            } catch (Throwable th) {
                th = th;
                C3915c.m44529a().m44537a("NPTH_CATCH", new IOException("content :" + strM44957c, th));
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            strM44957c = null;
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m45441b(String str) {
        try {
            C3973h.m44941a(this.f52428c, str, false);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public void m45442c(String str) {
        try {
            C3973h.m44941a(this.f52429d, str, false);
        } catch (Throwable unused) {
        }
    }
}
