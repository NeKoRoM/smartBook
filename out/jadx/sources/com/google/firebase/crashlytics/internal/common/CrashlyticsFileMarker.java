package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class CrashlyticsFileMarker {

    /* JADX INFO: renamed from: a */
    private final String f89227a;

    /* JADX INFO: renamed from: b */
    private final FileStore f89228b;

    public CrashlyticsFileMarker(String str, FileStore fileStore) {
        this.f89227a = str;
        this.f89228b = fileStore;
    }

    /* JADX INFO: renamed from: b */
    private File m82881b() {
        return this.f89228b.m83593g(this.f89227a);
    }

    /* JADX INFO: renamed from: a */
    public boolean m82882a() {
        try {
            return m82881b().createNewFile();
        } catch (IOException e3) {
            Logger.m82701f().m82705e("Error creating marker: " + this.f89227a, e3);
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m82883c() {
        return m82881b().exists();
    }

    /* JADX INFO: renamed from: d */
    public boolean m82884d() {
        return m82881b().delete();
    }
}
