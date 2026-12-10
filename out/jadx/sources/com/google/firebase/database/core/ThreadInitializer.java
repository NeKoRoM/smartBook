package com.google.firebase.database.core;

/* JADX INFO: loaded from: classes5.dex */
public interface ThreadInitializer {

    /* JADX INFO: renamed from: a */
    public static final ThreadInitializer f90535a = new ThreadInitializer() { // from class: com.google.firebase.database.core.ThreadInitializer.1
        @Override // com.google.firebase.database.core.ThreadInitializer
        /* JADX INFO: renamed from: a */
        public void mo84405a(Thread thread, String str) {
            thread.setName(str);
        }

        @Override // com.google.firebase.database.core.ThreadInitializer
        /* JADX INFO: renamed from: b */
        public void mo84406b(Thread thread, boolean z2) {
            thread.setDaemon(z2);
        }

        @Override // com.google.firebase.database.core.ThreadInitializer
        /* JADX INFO: renamed from: c */
        public void mo84407c(Thread thread, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            thread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
        }
    };

    /* JADX INFO: renamed from: a */
    void mo84405a(Thread thread, String str);

    /* JADX INFO: renamed from: b */
    void mo84406b(Thread thread, boolean z2);

    /* JADX INFO: renamed from: c */
    void mo84407c(Thread thread, Thread.UncaughtExceptionHandler uncaughtExceptionHandler);
}
