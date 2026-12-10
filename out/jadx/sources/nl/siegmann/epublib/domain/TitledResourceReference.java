package nl.siegmann.epublib.domain;

import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
public class TitledResourceReference extends ResourceReference implements Serializable {

    /* JADX INFO: renamed from: c */
    private String f184261c;

    /* JADX INFO: renamed from: d */
    private String f184262d;

    public TitledResourceReference(Resource resource, String str, String str2) {
        super(resource);
        this.f184262d = str;
        this.f184261c = str2;
    }

    /* JADX INFO: renamed from: c */
    public String m161837c() {
        return this.f184261c;
    }

    /* JADX INFO: renamed from: d */
    public String m161838d() {
        return this.f184262d;
    }
}
