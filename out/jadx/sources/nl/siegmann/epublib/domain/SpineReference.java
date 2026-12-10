package nl.siegmann.epublib.domain;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class SpineReference extends ResourceReference implements Serializable {

    /* JADX INFO: renamed from: c */
    private boolean f184257c;

    public SpineReference(Resource resource) {
        this(resource, true);
    }

    public SpineReference(Resource resource, boolean z2) {
        super(resource);
        this.f184257c = z2;
    }

    /* JADX INFO: renamed from: c */
    public void m161830c(boolean z2) {
        this.f184257c = z2;
    }
}
