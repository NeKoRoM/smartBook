package nl.siegmann.epublib.domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import nl.siegmann.epublib.util.StringUtil;

/* JADX INFO: loaded from: classes14.dex */
public class Spine implements Serializable {

    /* JADX INFO: renamed from: b */
    private Resource f184255b;

    /* JADX INFO: renamed from: c */
    private List f184256c;

    public Spine() {
        this(new ArrayList());
    }

    public Spine(List list) {
        this.f184256c = list;
    }

    /* JADX INFO: renamed from: a */
    public SpineReference m161822a(SpineReference spineReference) {
        if (this.f184256c == null) {
            this.f184256c = new ArrayList();
        }
        this.f184256c.add(spineReference);
        return spineReference;
    }

    /* JADX INFO: renamed from: b */
    public int m161823b(String str) {
        if (StringUtil.m161902g(str)) {
            return -1;
        }
        for (int i3 = 0; i3 < this.f184256c.size(); i3++) {
            if (str.equals(((SpineReference) this.f184256c.get(i3)).m161804b())) {
                return i3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public Resource m161824c(int i3) {
        if (i3 < 0 || i3 >= this.f184256c.size()) {
            return null;
        }
        return ((SpineReference) this.f184256c.get(i3)).m161803a();
    }

    /* JADX INFO: renamed from: d */
    public List m161825d() {
        return this.f184256c;
    }

    /* JADX INFO: renamed from: e */
    public Resource m161826e() {
        return this.f184255b;
    }

    /* JADX INFO: renamed from: f */
    public void m161827f(List list) {
        this.f184256c = list;
    }

    /* JADX INFO: renamed from: g */
    public void m161828g(Resource resource) {
        this.f184255b = resource;
    }

    /* JADX INFO: renamed from: i */
    public int m161829i() {
        return this.f184256c.size();
    }
}
