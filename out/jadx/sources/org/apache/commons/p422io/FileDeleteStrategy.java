package org.apache.commons.p422io;

import com.json.C14170v8;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public class FileDeleteStrategy {

    /* JADX INFO: renamed from: b */
    public static final FileDeleteStrategy f184581b = new FileDeleteStrategy("Normal");

    /* JADX INFO: renamed from: c */
    public static final FileDeleteStrategy f184582c = new ForceFileDeleteStrategy();

    /* JADX INFO: renamed from: a */
    private final String f184583a;

    /* JADX INFO: loaded from: classes2.dex */
    static class ForceFileDeleteStrategy extends FileDeleteStrategy {
        ForceFileDeleteStrategy() {
            super("Force");
        }

        @Override // org.apache.commons.p422io.FileDeleteStrategy
        /* JADX INFO: renamed from: b */
        protected boolean mo162193b(File file) {
            FileUtils.m162207f(file);
            return true;
        }
    }

    protected FileDeleteStrategy(String str) {
        this.f184583a = str;
    }

    /* JADX INFO: renamed from: a */
    public boolean m162192a(File file) {
        if (file == null || !file.exists()) {
            return true;
        }
        try {
            return mo162193b(file);
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    protected boolean mo162193b(File file) {
        FileUtils.m162205d(file);
        return true;
    }

    public String toString() {
        return "FileDeleteStrategy[" + this.f184583a + C14170v8.i.f104248e;
    }
}
