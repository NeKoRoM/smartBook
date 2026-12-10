package org.apache.commons.codec.language.p421bm;

/* JADX INFO: loaded from: classes.dex */
public enum RuleType {
    APPROX("approx"),
    EXACT("exact"),
    RULES("rules");


    /* JADX INFO: renamed from: b */
    private final String f184546b;

    RuleType(String str) {
        this.f184546b = str;
    }

    public String getName() {
        return this.f184546b;
    }
}
