package com.p346my.target;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.g5 */
/* JADX INFO: loaded from: classes2.dex */
public class C17808g5 extends AbstractC17985q {

    /* JADX INFO: renamed from: b */
    public final int f128134b;

    /* JADX INFO: renamed from: c */
    public final String f128135c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f128136d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final ArrayList f128137e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final ArrayList f128138f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final ArrayList f128139g = new ArrayList();

    /* JADX INFO: renamed from: h */
    public int f128140h = 10;

    /* JADX INFO: renamed from: i */
    public int f128141i = -1;

    public C17808g5(String str) {
        this.f128135c = str;
        str.hashCode();
        switch (str) {
            case "preroll":
                this.f128134b = 1;
                break;
            case "postroll":
                this.f128134b = 3;
                break;
            case "pauseroll":
                this.f128134b = 4;
                break;
            case "midroll":
                this.f128134b = 2;
                break;
            default:
                this.f128134b = 0;
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C17808g5 m116833a(String str) {
        return m116834b(str);
    }

    /* JADX INFO: renamed from: b */
    public static C17808g5 m116834b(String str) {
        return new C17808g5(str);
    }

    @Override // com.p346my.target.AbstractC17985q
    /* JADX INFO: renamed from: a */
    public int mo116565a() {
        return this.f128136d.size();
    }

    /* JADX INFO: renamed from: a */
    public ArrayList m116835a(float f3) {
        ArrayList arrayList = new ArrayList();
        for (C18018s c18018s : this.f128138f) {
            if (c18018s.m117864y() == f3) {
                arrayList.add(c18018s);
            }
        }
        if (arrayList.size() > 0) {
            this.f128138f.removeAll(arrayList);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public void m116836a(int i3) {
        this.f128140h = i3;
    }

    /* JADX INFO: renamed from: a */
    public void m116837a(C17757d5 c17757d5) {
        c17757d5.setMediaSectionType(this.f128134b);
        this.f128136d.add(c17757d5);
    }

    /* JADX INFO: renamed from: a */
    public void m116838a(C17757d5 c17757d5, int i3) {
        int size = this.f128136d.size();
        if (i3 < 0 || i3 > size) {
            return;
        }
        c17757d5.setMediaSectionType(this.f128134b);
        this.f128136d.add(i3, c17757d5);
        for (C18018s c18018s : this.f128139g) {
            int iM117796A = c18018s.m117796A();
            if (iM117796A >= i3) {
                c18018s.m117830d(iM117796A + 1);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m116839a(C17808g5 c17808g5) {
        Iterator it = c17808g5.f128136d.iterator();
        while (it.hasNext()) {
            m116837a((C17757d5) it.next());
        }
        this.f128137e.addAll(c17808g5.f128137e);
        this.f128138f.addAll(c17808g5.f128138f);
    }

    /* JADX INFO: renamed from: a */
    public void m116840a(C18018s c18018s) {
        ArrayList arrayList;
        if (c18018s.m117803H()) {
            arrayList = this.f128138f;
        } else {
            arrayList = c18018s.m117801F() ? this.f128137e : this.f128139g;
        }
        arrayList.add(c18018s);
    }

    /* JADX INFO: renamed from: b */
    public void m116841b(int i3) {
        this.f128141i = i3;
    }

    /* JADX INFO: renamed from: c */
    public void m116842c() {
        this.f128139g.clear();
    }

    /* JADX INFO: renamed from: d */
    public List m116843d() {
        return new ArrayList(this.f128136d);
    }

    /* JADX INFO: renamed from: e */
    public int m116844e() {
        return this.f128140h;
    }

    /* JADX INFO: renamed from: f */
    public int m116845f() {
        return this.f128141i;
    }

    /* JADX INFO: renamed from: g */
    public ArrayList m116846g() {
        return new ArrayList(this.f128138f);
    }

    /* JADX INFO: renamed from: h */
    public String m116847h() {
        return this.f128135c;
    }

    /* JADX INFO: renamed from: i */
    public boolean m116848i() {
        return (this.f128138f.isEmpty() && this.f128137e.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public C18018s m116849j() {
        if (this.f128137e.size() > 0) {
            return (C18018s) this.f128137e.remove(0);
        }
        return null;
    }
}
