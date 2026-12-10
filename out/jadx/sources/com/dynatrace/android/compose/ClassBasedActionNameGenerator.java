package com.dynatrace.android.compose;

import com.dynatrace.android.useraction.ActionNameGenerator;

/* JADX INFO: loaded from: classes9.dex */
public class ClassBasedActionNameGenerator implements ActionNameGenerator {

    /* JADX INFO: renamed from: a */
    private final String f68986a;

    public ClassBasedActionNameGenerator(ClickableInfo clickableInfo) {
        this.f68986a = "Touch on " + (clickableInfo.m61534c() == null ? "component" : clickableInfo.m61534c().toString()) + " with function " + m61529b(clickableInfo.m61532a().getClass().getName());
    }

    public ClassBasedActionNameGenerator(ToggleableInfo toggleableInfo) {
        this.f68986a = "Touch on " + (toggleableInfo.m61541a() == null ? "component" : toggleableInfo.m61541a().toString()) + " with function " + m61529b(toggleableInfo.m61542b());
    }

    /* JADX INFO: renamed from: b */
    private String m61529b(String str) {
        return str.substring(str.lastIndexOf(46) + 1);
    }

    @Override // com.dynatrace.android.useraction.ActionNameGenerator
    /* JADX INFO: renamed from: a */
    public String mo61530a() {
        return this.f68986a;
    }
}
