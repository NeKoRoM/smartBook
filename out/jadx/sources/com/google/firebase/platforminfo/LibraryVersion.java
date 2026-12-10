package com.google.firebase.platforminfo;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes14.dex */
@AutoValue
abstract class LibraryVersion {
    LibraryVersion() {
    }

    /* JADX INFO: renamed from: a */
    static LibraryVersion m86376a(String str, String str2) {
        return new AutoValue_LibraryVersion(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo86367b();

    /* JADX INFO: renamed from: c */
    public abstract String mo86368c();
}
