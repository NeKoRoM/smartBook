package com.google.firebase.storage.internal;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.appcheck.AppCheckTokenResult;
import com.google.firebase.appcheck.interop.InteropAppCheckTokenProvider;
import com.google.firebase.auth.GetTokenResult;
import com.google.firebase.auth.internal.InternalAuthProvider;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public class Util {
    /* JADX INFO: renamed from: a */
    public static String m87015a(InteropAppCheckTokenProvider interopAppCheckTokenProvider) {
        if (interopAppCheckTokenProvider == null) {
            return null;
        }
        try {
            AppCheckTokenResult appCheckTokenResult = (AppCheckTokenResult) Tasks.await(interopAppCheckTokenProvider.mo82402a(false), 30000L, TimeUnit.MILLISECONDS);
            if (appCheckTokenResult.mo82376a() != null) {
                Log.w("StorageUtil", "Error getting App Check token; using placeholder token instead. Error: " + appCheckTokenResult.mo82376a());
            }
            return appCheckTokenResult.mo82377b();
        } catch (InterruptedException e3) {
            e = e3;
            Log.e("StorageUtil", "Unexpected error getting App Check token: " + e);
            return null;
        } catch (ExecutionException e4) {
            e = e4;
            Log.e("StorageUtil", "Unexpected error getting App Check token: " + e);
            return null;
        } catch (TimeoutException e5) {
            e = e5;
            Log.e("StorageUtil", "Unexpected error getting App Check token: " + e);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m87016b(InternalAuthProvider internalAuthProvider) {
        String strM82437a;
        if (internalAuthProvider != null) {
            try {
                strM82437a = ((GetTokenResult) Tasks.await(internalAuthProvider.m82438a(false), 30000L, TimeUnit.MILLISECONDS)).m82437a();
            } catch (InterruptedException e3) {
                e = e3;
                Log.e("StorageUtil", "error getting token " + e);
            } catch (ExecutionException e4) {
                e = e4;
                Log.e("StorageUtil", "error getting token " + e);
            } catch (TimeoutException e5) {
                e = e5;
                Log.e("StorageUtil", "error getting token " + e);
            }
        } else {
            strM82437a = null;
        }
        if (!TextUtils.isEmpty(strM82437a)) {
            return strM82437a;
        }
        Log.w("StorageUtil", "no auth token for request");
        return null;
    }
}
