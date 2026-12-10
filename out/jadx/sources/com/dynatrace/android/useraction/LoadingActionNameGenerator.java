package com.dynatrace.android.useraction;

/* JADX INFO: loaded from: classes4.dex */
public class LoadingActionNameGenerator implements ActionNameCustomizer {
    @Override // com.dynatrace.android.useraction.ActionNameCustomizer
    /* JADX INFO: renamed from: a */
    public String mo61554a(String str) {
        int iLastIndexOf = str.lastIndexOf(".");
        if (iLastIndexOf >= 0) {
            str = str.substring(iLastIndexOf + 1);
        }
        return "Loading " + str;
    }
}
