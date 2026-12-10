package nl.siegmann.epublib.domain;

import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public class EpubBook implements Serializable {

    /* JADX INFO: renamed from: b */
    private Resources f183971b = new Resources();

    /* JADX INFO: renamed from: c */
    private Metadata f183972c = new Metadata();

    /* JADX INFO: renamed from: d */
    private Spine f183973d = new Spine();

    /* JADX INFO: renamed from: f */
    private TableOfContents f183974f = new TableOfContents();

    /* JADX INFO: renamed from: g */
    private Guide f183975g = new Guide();

    /* JADX INFO: renamed from: h */
    private Resource f183976h;

    /* JADX INFO: renamed from: i */
    private Resource f183977i;

    /* JADX INFO: renamed from: j */
    private Resource f183978j;

    /* JADX INFO: renamed from: a */
    public Resource m161742a() {
        return this.f183978j;
    }

    /* JADX INFO: renamed from: b */
    public Resource m161743b() {
        Resource resourceM161762c = this.f183975g.m161762c();
        return resourceM161762c == null ? this.f183973d.m161824c(0) : resourceM161762c;
    }

    /* JADX INFO: renamed from: c */
    public Guide m161744c() {
        return this.f183975g;
    }

    /* JADX INFO: renamed from: d */
    public Metadata m161745d() {
        return this.f183972c;
    }

    /* JADX INFO: renamed from: e */
    public Resources m161746e() {
        return this.f183971b;
    }

    /* JADX INFO: renamed from: f */
    public Spine m161747f() {
        return this.f183973d;
    }

    /* JADX INFO: renamed from: g */
    public TableOfContents m161748g() {
        return this.f183974f;
    }

    /* JADX INFO: renamed from: i */
    public String m161749i() {
        return m161745d().m161775b();
    }

    /* JADX INFO: renamed from: j */
    public void m161750j(Resource resource) {
        if (resource == null) {
            return;
        }
        if (!this.f183971b.m161812b(resource.m161793b())) {
            this.f183971b.m161811a(resource);
        }
        this.f183978j = resource;
    }

    /* JADX INFO: renamed from: k */
    public void m161751k(Resource resource) {
        if (resource == null) {
            return;
        }
        if (!this.f183971b.m161812b(resource.m161793b())) {
            this.f183971b.m161811a(resource);
        }
        this.f183975g.m161764f(resource);
    }

    /* JADX INFO: renamed from: m */
    public void m161752m(Metadata metadata) {
        this.f183972c = metadata;
    }

    /* JADX INFO: renamed from: n */
    public void m161753n(Resource resource) {
        this.f183977i = resource;
    }

    /* JADX INFO: renamed from: o */
    public void m161754o(Resource resource) {
        this.f183976h = resource;
    }

    /* JADX INFO: renamed from: p */
    public void m161755p(Resources resources) {
        this.f183971b = resources;
    }

    /* JADX INFO: renamed from: q */
    public void m161756q(Spine spine) {
        this.f183973d = spine;
    }

    /* JADX INFO: renamed from: r */
    public void m161757r(TableOfContents tableOfContents) {
        this.f183974f = tableOfContents;
    }
}
