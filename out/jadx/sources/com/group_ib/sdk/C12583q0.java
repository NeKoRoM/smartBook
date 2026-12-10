package com.group_ib.sdk;

import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.q0 */
/* JADX INFO: loaded from: classes10.dex */
public final class C12583q0 {

    /* JADX INFO: renamed from: a */
    public final HashMap f94395a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final HashMap f94396b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final HashMap f94397c = new HashMap();

    /* JADX INFO: renamed from: d */
    public Map f94398d = null;

    /* JADX INFO: renamed from: e */
    public boolean f94399e = false;

    /* JADX INFO: renamed from: f */
    public long f94400f = 0;

    /* JADX INFO: renamed from: a */
    public final C12543h0 m89123a(PackageInfo packageInfo, PackageManager packageManager) {
        C12543h0 c12543h0 = new C12543h0(packageInfo, packageManager);
        this.f94395a.put(c12543h0.f94271a, c12543h0);
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            for (Signature signature : signatureArr) {
                byte[] byteArray = signature.toByteArray();
                String strM89054a = C12553j0.m89054a(byteArray);
                C12553j0 c12553j0 = (C12553j0) this.f94397c.get(strM89054a);
                if (c12553j0 == null) {
                    c12553j0 = new C12553j0(byteArray, strM89054a);
                    this.f94397c.put(strM89054a, c12553j0);
                }
                if (c12553j0.f94295f == null) {
                    c12553j0.f94295f = new HashSet();
                }
                c12553j0.f94295f.add(c12543h0.f94271a);
            }
        }
        return c12543h0;
    }

    /* JADX INFO: renamed from: b */
    public final C12583q0 m89124b() throws Throwable {
        C12583q0 c12583q0 = null;
        if (this.f94398d != null) {
            C12583q0 c12583q1 = new C12583q0();
            c12583q1.f94398d = this.f94398d;
            this.f94398d = null;
            c12583q0 = c12583q1;
        }
        boolean z2 = false;
        for (C12553j0 c12553j0 : this.f94397c.values()) {
            if (c12553j0.f94295f.size() <= 3 || c12553j0.f94294e) {
                Iterator it = c12553j0.f94295f.iterator();
                while (it.hasNext()) {
                    C12543h0 c12543h0 = (C12543h0) this.f94395a.get((String) it.next());
                    if (c12543h0 != null && c12543h0.f94275e) {
                        if (c12583q0 != null) {
                            z2 = c12583q0.f94395a.size() >= 10;
                            if (z2) {
                                break;
                            }
                        }
                        if (c12583q0 == null) {
                            c12583q0 = new C12583q0();
                        }
                        c12543h0.f94275e = false;
                        c12543h0.m89037a();
                        C12543h0 c12543h1 = new C12543h0(c12543h0);
                        C12553j0 c12553j1 = (C12553j0) c12583q0.f94397c.get(c12553j0.f94293d);
                        if (c12553j1 == null) {
                            c12553j1 = new C12553j0(c12553j0);
                            c12583q0.f94397c.put(c12553j1.f94293d, c12553j1);
                        }
                        if (c12553j1.f94295f == null) {
                            c12553j1.f94295f = new HashSet();
                        }
                        c12553j1.f94295f.add(c12543h1.f94271a);
                        c12583q0.f94395a.put(c12543h1.f94271a, c12543h1);
                    }
                }
                if (z2) {
                    break;
                }
            }
        }
        if (!z2) {
            if (c12583q0 == null) {
                c12583q0 = new C12583q0();
            }
            c12583q0.f94399e = true;
        }
        return c12583q0;
    }

    /* JADX INFO: renamed from: c */
    public final void m89125c(C12583q0 c12583q0) {
        for (C12553j0 c12553j0 : c12583q0.f94397c.values()) {
            C12553j0 c12553j1 = (C12553j0) this.f94397c.get(c12553j0.f94293d);
            if (c12553j1 == null) {
                c12553j1 = new C12553j0(c12553j0);
                this.f94397c.put(c12553j1.f94293d, c12553j1);
            }
            Iterator it = c12553j0.f94295f.iterator();
            while (it.hasNext()) {
                C12543h0 c12543h0 = (C12543h0) c12583q0.f94395a.get((String) it.next());
                if (c12543h0 != null) {
                    this.f94395a.put(c12543h0.f94271a, c12543h0);
                    if (c12553j1.f94295f == null) {
                        c12553j1.f94295f = new HashSet();
                    }
                    c12553j1.f94295f.add(c12543h0.f94271a);
                }
            }
        }
        Map map = c12583q0.f94398d;
        if (map != null) {
            Map map2 = this.f94398d;
            if (map2 != null) {
                map2.putAll(map);
            } else {
                this.f94398d = map;
            }
        }
        this.f94399e = c12583q0.f94399e;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m89126d(List list, PackageManager packageManager) {
        PackageInfo packageInfo;
        if (list == null) {
            return false;
        }
        this.f94400f++;
        Iterator it = list.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            String packageName = ((ComponentName) it.next()).getPackageName();
            C12543h0 c12543h0M89123a = (C12543h0) this.f94396b.get(packageName);
            if (c12543h0M89123a == null) {
                try {
                    C12543h0 c12543h0 = (C12543h0) this.f94395a.get(packageName);
                    c12543h0M89123a = (c12543h0 != null || (packageInfo = packageManager.getPackageInfo(packageName, 4290)) == null) ? c12543h0 : m89123a(packageInfo, packageManager);
                } catch (Exception e3) {
                    C12572n1.m89095i("PackageSet", "Failed to get admin active package for " + packageName, e3);
                }
                if (c12543h0M89123a != null) {
                    this.f94396b.put(packageName, c12543h0M89123a);
                }
            }
            if (!c12543h0M89123a.f94277g) {
                c12543h0M89123a.f94277g = true;
                c12543h0M89123a.f94275e = true;
                C12572n1.m89100n("PackageSet", "Fix admin active package: " + packageName);
                z2 = true;
            }
            c12543h0M89123a.f94279i = this.f94400f;
        }
        Iterator it2 = this.f94396b.entrySet().iterator();
        while (it2.hasNext()) {
            C12543h0 c12543h1 = (C12543h0) ((Map.Entry) it2.next()).getValue();
            if (c12543h1.f94279i != this.f94400f && c12543h1.f94277g) {
                c12543h1.f94277g = false;
                c12543h1.f94275e = true;
                C12572n1.m89100n("PackageSet", "Unfix admin active package: " + c12543h1.f94271a);
                z2 = true;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: e */
    public final JSONArray m89127e() {
        Map map = this.f94398d;
        if (map == null || map.isEmpty()) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry entry : this.f94398d.entrySet()) {
                jSONArray.put(new JSONObject().put("name", entry.getKey()).put("removed", entry.getValue()));
            }
            return jSONArray;
        } catch (Exception e3) {
            C12572n1.m89095i("PackageSet", "failed to stringify removed packages", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m89128f(List list, PackageManager packageManager) {
        String str;
        PackageInfo packageInfo;
        if (list == null) {
            return false;
        }
        this.f94400f++;
        Iterator it = list.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            ActivityInfo activityInfo = ((ResolveInfo) it.next()).activityInfo;
            if (activityInfo != null && (str = activityInfo.packageName) != null) {
                C12543h0 c12543h0M89123a = (C12543h0) this.f94396b.get(str);
                if (c12543h0M89123a == null) {
                    try {
                        C12543h0 c12543h0 = (C12543h0) this.f94395a.get(str);
                        c12543h0M89123a = (c12543h0 != null || (packageInfo = packageManager.getPackageInfo(str, 4290)) == null) ? c12543h0 : m89123a(packageInfo, packageManager);
                    } catch (Exception e3) {
                        C12572n1.m89095i("PackageSet", "Failed to get admin enabled package for ".concat(str), e3);
                    }
                    if (c12543h0M89123a != null) {
                        this.f94396b.put(str, c12543h0M89123a);
                    }
                }
                if (!c12543h0M89123a.f94278h) {
                    c12543h0M89123a.f94278h = true;
                    c12543h0M89123a.f94275e = true;
                    C12572n1.m89100n("PackageSet", "Fix admin enabled package: ".concat(str));
                    z2 = true;
                }
                c12543h0M89123a.f94279i = this.f94400f;
            }
        }
        Iterator it2 = this.f94396b.entrySet().iterator();
        while (it2.hasNext()) {
            C12543h0 c12543h1 = (C12543h0) ((Map.Entry) it2.next()).getValue();
            if (c12543h1.f94279i != this.f94400f && c12543h1.f94278h) {
                c12543h1.f94278h = false;
                c12543h1.f94275e = true;
                C12572n1.m89100n("PackageSet", "Unfix admin enabled package: " + c12543h1.f94271a);
                z2 = true;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m89129g() {
        return this.f94399e;
    }

    /* JADX INFO: renamed from: h */
    public final JSONArray m89130h() {
        JSONObject jSONObjectM89038b;
        try {
            HashMap map = this.f94397c;
            if (map == null || map.isEmpty()) {
                return null;
            }
            Iterator it = this.f94397c.entrySet().iterator();
            JSONArray jSONArray = null;
            while (it.hasNext()) {
                C12553j0 c12553j0 = (C12553j0) ((Map.Entry) it.next()).getValue();
                if (c12553j0 != null) {
                    JSONObject jSONObjectM89055b = c12553j0.m89055b();
                    if (jSONObjectM89055b != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        Iterator it2 = c12553j0.f94295f.iterator();
                        while (it2.hasNext()) {
                            C12543h0 c12543h0 = (C12543h0) this.f94395a.get((String) it2.next());
                            if (c12543h0 != null && (jSONObjectM89038b = c12543h0.m89038b()) != null) {
                                jSONArray2.put(jSONObjectM89038b);
                            }
                        }
                        jSONObjectM89055b.put("packages", jSONArray2);
                    }
                    if (jSONArray == null) {
                        jSONArray = new JSONArray();
                    }
                    jSONArray.put(jSONObjectM89055b);
                }
            }
            return jSONArray;
        } catch (Exception e3) {
            C12572n1.m89095i("PackageSet", "Failed to build json", e3);
            return null;
        }
    }
}
