package org.apache.commons.codec.language.p421bm;

import com.json.mediationsdk.IronSourceSegment;

/* JADX INFO: loaded from: classes2.dex */
public enum NameType {
    ASHKENAZI("ash"),
    GENERIC(IronSourceSegment.GENDER),
    SEPHARDIC("sep");


    /* JADX INFO: renamed from: b */
    private final String f184499b;

    NameType(String str) {
        this.f184499b = str;
    }

    public String getName() {
        return this.f184499b;
    }
}
