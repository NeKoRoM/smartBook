package androidx.browser.trusted;

import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.util.Log;

/* JADX INFO: loaded from: classes13.dex */
public final class TrustedWebActivityServiceConnectionPool {

    /* JADX INFO: loaded from: classes11.dex */
    static class BindToServiceAsyncTask extends AsyncTask<Void, Void, Exception> {

        /* JADX INFO: renamed from: a */
        private final Context f3819a;

        /* JADX INFO: renamed from: b */
        private final Intent f3820b;

        /* JADX INFO: renamed from: c */
        private final ConnectionHolder f3821c;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Exception doInBackground(Void... voidArr) {
            try {
                if (this.f3819a.bindService(this.f3820b, this.f3821c, 4097)) {
                    return null;
                }
                this.f3819a.unbindService(this.f3821c);
                return new IllegalStateException("Could not bind to the service");
            } catch (SecurityException e3) {
                Log.w("TWAConnectionPool", "SecurityException while binding.", e3);
                return e3;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Exception exc) {
            if (exc != null) {
                this.f3821c.m2073a(exc);
            }
        }
    }
}
