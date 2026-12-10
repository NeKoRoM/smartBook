package com.p346my.tracker.personalize;

import java.util.List;

/* JADX INFO: renamed from: com.my.tracker.personalize.a */
/* JADX INFO: loaded from: classes3.dex */
final class C18279a {

    /* JADX INFO: renamed from: a */
    final String f130367a;

    /* JADX INFO: renamed from: b */
    final String f130368b;

    C18279a(String str, String str2, List<String> list) {
        this.f130367a = str;
        this.f130368b = (list == null || str2 == null || !list.contains(str2)) ? "https://mlapi.tracker.my.com" : "https://beta.ml.tracker.my.com";
    }
}
