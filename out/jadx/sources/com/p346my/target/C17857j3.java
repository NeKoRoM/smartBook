package com.p346my.target;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.j3 */
/* JADX INFO: loaded from: classes2.dex */
public class C17857j3 extends AbstractC17985q {

    /* JADX INFO: renamed from: b */
    public final int f128303b;

    /* JADX INFO: renamed from: c */
    public final String f128304c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f128305d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final ArrayList f128306e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final ArrayList f128307f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final ArrayList f128308g = new ArrayList();

    /* JADX INFO: renamed from: h */
    public int f128309h = 10;

    /* JADX INFO: renamed from: i */
    public int f128310i = -1;

    public C17857j3(String str) {
        this.f128304c = str;
        str.hashCode();
        switch (str) {
            case "preroll":
                this.f128303b = 1;
                break;
            case "postroll":
                this.f128303b = 3;
                break;
            case "pauseroll":
                this.f128303b = 4;
                break;
            case "midroll":
                this.f128303b = 2;
                break;
            default:
                this.f128303b = 0;
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C17857j3 m117033a(String str) {
        return new C17857j3(str);
    }

    /* JADX INFO: renamed from: b */
    public static C17857j3 m117034b(String str) {
        return m117033a(str);
    }

    @Override // com.p346my.target.AbstractC17985q
    /* JADX INFO: renamed from: a */
    public int mo116565a() {
        return this.f128305d.size();
    }

    /* JADX INFO: renamed from: a */
    public ArrayList m117035a(float f3) {
        ArrayList arrayList = new ArrayList();
        for (C18018s c18018s : this.f128307f) {
            if (c18018s.m117864y() == f3) {
                arrayList.add(c18018s);
            }
        }
        if (arrayList.size() > 0) {
            this.f128307f.removeAll(arrayList);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public void m117036a(int i3) {
        this.f128309h = i3;
    }

    /* JADX INFO: renamed from: a */
    public void m117037a(AbstractC17786f0 abstractC17786f0) {
        abstractC17786f0.setMediaSectionType(this.f128303b);
        this.f128305d.add(abstractC17786f0);
    }

    /* JADX INFO: renamed from: a */
    public void m117038a(AbstractC17786f0 abstractC17786f0, int i3) {
        int size = this.f128305d.size();
        if (i3 < 0 || i3 > size) {
            AbstractC17864ja.m117087a("InstreamVideoAdSection: can't add banner, wrong position");
            return;
        }
        abstractC17786f0.setMediaSectionType(this.f128303b);
        this.f128305d.add(i3, abstractC17786f0);
        for (C18018s c18018s : this.f128308g) {
            int iM117796A = c18018s.m117796A();
            if (iM117796A >= i3) {
                c18018s.m117830d(iM117796A + 1);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m117039a(C17857j3 c17857j3) {
        Iterator it = c17857j3.f128305d.iterator();
        while (it.hasNext()) {
            m117037a((AbstractC17786f0) it.next());
        }
        this.f128306e.addAll(c17857j3.f128306e);
        this.f128307f.addAll(c17857j3.f128307f);
    }

    /* JADX INFO: renamed from: a */
    public void m117040a(C18018s c18018s) {
        ArrayList arrayList;
        if (c18018s.m117803H()) {
            arrayList = this.f128307f;
        } else {
            arrayList = c18018s.m117801F() ? this.f128306e : this.f128308g;
        }
        arrayList.add(c18018s);
    }

    /* JADX INFO: renamed from: b */
    public void m117041b(int i3) {
        this.f128310i = i3;
    }

    /* JADX INFO: renamed from: c */
    public void m117042c() {
        this.f128308g.clear();
    }

    /* JADX INFO: renamed from: d */
    public List m117043d() {
        return Collections.unmodifiableList(this.f128305d);
    }

    /* JADX INFO: renamed from: e */
    public int m117044e() {
        return this.f128309h;
    }

    /* JADX INFO: renamed from: f */
    public int m117045f() {
        return this.f128310i;
    }

    /* JADX INFO: renamed from: g */
    public List m117046g() {
        return Collections.unmodifiableList(this.f128307f);
    }

    /* JADX INFO: renamed from: h */
    public String m117047h() {
        return this.f128304c;
    }

    /* JADX INFO: renamed from: i */
    public boolean m117048i() {
        return (this.f128307f.isEmpty() && this.f128306e.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public C18018s m117049j() {
        if (this.f128306e.size() > 0) {
            return (C18018s) this.f128306e.remove(0);
        }
        return null;
    }
}
