package nl.siegmann.epublib.domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public class Guide implements Serializable {

    /* JADX INFO: renamed from: d */
    public static final String f183979d = GuideReference.f183982g;

    /* JADX INFO: renamed from: b */
    private List f183980b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private int f183981c = -1;

    /* JADX INFO: renamed from: b */
    private void m161758b() {
        if (this.f183981c == -2) {
            m161759e();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m161759e() {
        int i3 = 0;
        while (i3 < this.f183980b.size()) {
            if (((GuideReference) this.f183980b.get(i3)).m161766e().equals(GuideReference.f183982g)) {
                this.f183981c = i3;
            }
            i3++;
        }
        i3 = -1;
        this.f183981c = i3;
    }

    /* JADX INFO: renamed from: i */
    private void m161760i() {
        this.f183981c = -2;
    }

    /* JADX INFO: renamed from: a */
    public ResourceReference m161761a(GuideReference guideReference) {
        this.f183980b.add(guideReference);
        m161760i();
        return guideReference;
    }

    /* JADX INFO: renamed from: c */
    public Resource m161762c() {
        GuideReference guideReferenceM161763d = m161763d();
        if (guideReferenceM161763d == null) {
            return null;
        }
        return guideReferenceM161763d.m161803a();
    }

    /* JADX INFO: renamed from: d */
    public GuideReference m161763d() {
        m161758b();
        int i3 = this.f183981c;
        if (i3 >= 0) {
            return (GuideReference) this.f183980b.get(i3);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public void m161764f(Resource resource) {
        m161765g(new GuideReference(resource, GuideReference.f183982g, f183979d));
    }

    /* JADX INFO: renamed from: g */
    public int m161765g(GuideReference guideReference) {
        int i3 = this.f183981c;
        if (i3 >= 0) {
            this.f183980b.set(i3, guideReference);
        } else {
            this.f183980b.add(0, guideReference);
            this.f183981c = 0;
        }
        return this.f183981c;
    }
}
