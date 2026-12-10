package nl.siegmann.epublib.domain;

import java.io.Serializable;
import nl.siegmann.epublib.util.StringUtil;

/* JADX INFO: loaded from: classes12.dex */
public class GuideReference extends TitledResourceReference implements Serializable {

    /* JADX INFO: renamed from: g */
    public static String f183982g = "cover";

    /* JADX INFO: renamed from: f */
    private String f183983f;

    public GuideReference(Resource resource, String str, String str2) {
        this(resource, str, str2, null);
    }

    public GuideReference(Resource resource, String str, String str2, String str3) {
        super(resource, str2, str3);
        this.f183983f = StringUtil.m161904i(str) ? str.toLowerCase() : null;
    }

    /* JADX INFO: renamed from: e */
    public String m161766e() {
        return this.f183983f;
    }
}
