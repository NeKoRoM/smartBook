package nl.siegmann.epublib.domain;

import java.io.Serializable;

/* JADX INFO: loaded from: classes13.dex */
public class ResourceReference implements Serializable {

    /* JADX INFO: renamed from: b */
    protected Resource f184252b;

    public ResourceReference(Resource resource) {
        this.f184252b = resource;
    }

    /* JADX INFO: renamed from: a */
    public Resource m161803a() {
        return this.f184252b;
    }

    /* JADX INFO: renamed from: b */
    public String m161804b() {
        Resource resource = this.f184252b;
        if (resource != null) {
            return resource.m161794c();
        }
        return null;
    }
}
