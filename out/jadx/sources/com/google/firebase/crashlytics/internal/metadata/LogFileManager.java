package com.google.firebase.crashlytics.internal.metadata;

import com.google.firebase.crashlytics.internal.persistence.FileStore;
import java.io.File;

/* JADX INFO: loaded from: classes13.dex */
public class LogFileManager {

    /* JADX INFO: renamed from: c */
    private static final NoopLogStore f89346c = new NoopLogStore();

    /* JADX INFO: renamed from: a */
    private final FileStore f89347a;

    /* JADX INFO: renamed from: b */
    private FileLogStore f89348b;

    /* JADX INFO: loaded from: classes4.dex */
    private static final class NoopLogStore implements FileLogStore {
        private NoopLogStore() {
        }

        @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
        /* JADX INFO: renamed from: a */
        public byte[] mo83041a() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
        /* JADX INFO: renamed from: b */
        public void mo83042b() {
        }

        @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
        /* JADX INFO: renamed from: c */
        public void mo83043c(long j3, String str) {
        }

        @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
        /* JADX INFO: renamed from: d */
        public void mo83044d() {
        }

        @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
        /* JADX INFO: renamed from: e */
        public String mo83045e() {
            return null;
        }
    }

    public LogFileManager(FileStore fileStore) {
        this.f89347a = fileStore;
        this.f89348b = f89346c;
    }

    public LogFileManager(FileStore fileStore, String str) {
        this(fileStore);
        m83055e(str);
    }

    /* JADX INFO: renamed from: d */
    private File m83051d(String str) {
        return this.f89347a.m83602q(str, "userlog");
    }

    /* JADX INFO: renamed from: a */
    public void m83052a() {
        this.f89348b.mo83042b();
    }

    /* JADX INFO: renamed from: b */
    public byte[] m83053b() {
        return this.f89348b.mo83041a();
    }

    /* JADX INFO: renamed from: c */
    public String m83054c() {
        return this.f89348b.mo83045e();
    }

    /* JADX INFO: renamed from: e */
    public final void m83055e(String str) {
        this.f89348b.mo83044d();
        this.f89348b = f89346c;
        if (str == null) {
            return;
        }
        m83056f(m83051d(str), 65536);
    }

    /* JADX INFO: renamed from: f */
    void m83056f(File file, int i3) {
        this.f89348b = new QueueFileLogStore(file, i3);
    }

    /* JADX INFO: renamed from: g */
    public void m83057g(long j3, String str) {
        this.f89348b.mo83043c(j3, str);
    }
}
