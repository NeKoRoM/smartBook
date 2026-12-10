package com.p346my.target;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.f7 */
/* JADX INFO: loaded from: classes9.dex */
public class C17793f7 extends AbstractC17985q {

    /* JADX INFO: renamed from: b */
    public final String f128097b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f128098c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final ArrayList f128099d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public JSONObject f128100e;

    /* JADX INFO: renamed from: f */
    public boolean f128101f;

    /* JADX INFO: renamed from: g */
    public String f128102g;

    /* JADX INFO: renamed from: h */
    public String f128103h;

    /* JADX INFO: renamed from: i */
    public String f128104i;

    /* JADX INFO: renamed from: j */
    public String f128105j;

    /* JADX INFO: renamed from: k */
    public String f128106k;

    /* JADX INFO: renamed from: l */
    public String f128107l;

    public C17793f7(String str) {
        this.f128097b = str;
    }

    /* JADX INFO: renamed from: b */
    public static C17793f7 m116766b(String str) {
        return new C17793f7(str);
    }

    @Override // com.p346my.target.AbstractC17985q
    /* JADX INFO: renamed from: a */
    public int mo116565a() {
        return this.f128098c.size();
    }

    /* JADX INFO: renamed from: a */
    public String m116767a(String str) {
        for (Pair pair : this.f128099d) {
            if (str.equals(pair.first)) {
                return (String) pair.second;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m116768a(C18138z6 c18138z6) {
        this.f128098c.add(c18138z6);
    }

    /* JADX INFO: renamed from: a */
    public void m116769a(JSONObject jSONObject) {
        this.f128100e = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public void m116770a(boolean z2) {
        this.f128101f = z2;
    }

    /* JADX INFO: renamed from: c */
    public List m116771c() {
        return new ArrayList(this.f128098c);
    }

    /* JADX INFO: renamed from: c */
    public void m116772c(String str) {
        this.f128104i = str;
    }

    /* JADX INFO: renamed from: d */
    public String m116773d() {
        return this.f128104i;
    }

    /* JADX INFO: renamed from: d */
    public void m116774d(String str) {
        this.f128106k = str;
    }

    /* JADX INFO: renamed from: e */
    public String m116775e() {
        return this.f128106k;
    }

    /* JADX INFO: renamed from: e */
    public void m116776e(String str) {
        this.f128103h = str;
    }

    /* JADX INFO: renamed from: f */
    public String m116777f() {
        return this.f128103h;
    }

    /* JADX INFO: renamed from: f */
    public void m116778f(String str) {
        this.f128107l = str;
    }

    /* JADX INFO: renamed from: g */
    public String m116779g() {
        return this.f128107l;
    }

    /* JADX INFO: renamed from: g */
    public void m116780g(String str) {
        this.f128105j = str;
    }

    /* JADX INFO: renamed from: h */
    public String m116781h() {
        return this.f128105j;
    }

    /* JADX INFO: renamed from: h */
    public void m116782h(String str) {
        this.f128102g = str;
    }

    /* JADX INFO: renamed from: i */
    public String m116783i() {
        return this.f128097b;
    }

    /* JADX INFO: renamed from: j */
    public JSONObject m116784j() {
        return this.f128100e;
    }

    /* JADX INFO: renamed from: k */
    public ArrayList m116785k() {
        return this.f128099d;
    }

    /* JADX INFO: renamed from: l */
    public String m116786l() {
        return this.f128102g;
    }

    /* JADX INFO: renamed from: m */
    public boolean m116787m() {
        return this.f128101f;
    }
}
