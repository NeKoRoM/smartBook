package com.airbnb.lottie.network;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo
public enum FileExtension {
    JSON(".json"),
    ZIP(".zip");


    /* JADX INFO: renamed from: b */
    public final String f51656b;

    FileExtension(String str) {
        this.f51656b = str;
    }

    /* JADX INFO: renamed from: a */
    public String m44138a() {
        return ".temp" + this.f51656b;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f51656b;
    }
}
