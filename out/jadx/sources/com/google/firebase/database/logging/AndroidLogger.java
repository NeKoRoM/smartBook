package com.google.firebase.database.logging;

import android.util.Log;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class AndroidLogger extends DefaultLogger {
    public AndroidLogger(Logger.Level level, List list) {
        super(level, list);
    }

    @Override // com.google.firebase.database.logging.DefaultLogger
    /* JADX INFO: renamed from: c */
    protected String mo84749c(Logger.Level level, String str, String str2, long j3) {
        return str2;
    }

    @Override // com.google.firebase.database.logging.DefaultLogger
    /* JADX INFO: renamed from: d */
    protected void mo84750d(String str, String str2) {
        Log.d(str, str2);
    }

    @Override // com.google.firebase.database.logging.DefaultLogger
    /* JADX INFO: renamed from: e */
    protected void mo84751e(String str, String str2) {
        Log.e(str, str2);
    }

    @Override // com.google.firebase.database.logging.DefaultLogger
    /* JADX INFO: renamed from: f */
    protected void mo84752f(String str, String str2) {
        Log.i(str, str2);
    }

    @Override // com.google.firebase.database.logging.DefaultLogger
    /* JADX INFO: renamed from: h */
    protected void mo84753h(String str, String str2) {
        Log.w(str, str2);
    }
}
