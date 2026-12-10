package com.google.firebase.appcheck.internal;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.appcheck.AppCheckToken;
import com.google.firebase.appcheck.internal.util.Logger;
import com.google.firebase.components.Lazy;
import com.google.firebase.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
public class StorageHelper {

    /* JADX INFO: renamed from: b */
    private static final Logger f88883b = new Logger(StorageHelper.class.getSimpleName());

    /* JADX INFO: renamed from: a */
    private Lazy f88884a;

    /* JADX INFO: renamed from: com.google.firebase.appcheck.internal.StorageHelper$1 */
    /* JADX INFO: loaded from: classes7.dex */
    static /* synthetic */ class C117081 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f88885a;

        static {
            int[] iArr = new int[TokenType.values().length];
            f88885a = iArr;
            try {
                iArr[TokenType.DEFAULT_APP_CHECK_TOKEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f88885a[TokenType.UNKNOWN_APP_CHECK_TOKEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @VisibleForTesting
    enum TokenType {
        DEFAULT_APP_CHECK_TOKEN,
        UNKNOWN_APP_CHECK_TOKEN
    }

    public StorageHelper(final Context context, String str) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotEmpty(str);
        final String str2 = String.format("com.google.firebase.appcheck.store.%s", str);
        this.f88884a = new Lazy(new Provider() { // from class: com.google.firebase.appcheck.internal.h
            @Override // com.google.firebase.inject.Provider
            public final Object get() {
                return StorageHelper.m82415c(context, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m82415c(Context context, String str) {
        return context.getSharedPreferences(str, 0);
    }

    /* JADX INFO: renamed from: b */
    void m82416b() {
        ((SharedPreferences) this.f88884a.get()).edit().remove("com.google.firebase.appcheck.APP_CHECK_TOKEN").remove("com.google.firebase.appcheck.TOKEN_TYPE").apply();
    }

    /* JADX INFO: renamed from: d */
    public AppCheckToken m82417d() {
        String string = ((SharedPreferences) this.f88884a.get()).getString("com.google.firebase.appcheck.TOKEN_TYPE", null);
        String string2 = ((SharedPreferences) this.f88884a.get()).getString("com.google.firebase.appcheck.APP_CHECK_TOKEN", null);
        if (string != null && string2 != null) {
            try {
                int i3 = C117081.f88885a[TokenType.valueOf(string).ordinal()];
                if (i3 == 1) {
                    return DefaultAppCheckToken.m82382d(string2);
                }
                if (i3 == 2) {
                    return DefaultAppCheckToken.m82381c(string2);
                }
                f88883b.m82430d("Reached unreachable section in #retrieveAppCheckToken()");
                return null;
            } catch (IllegalArgumentException e3) {
                f88883b.m82430d("Failed to parse TokenType of stored token  with type [" + string + "] with exception: " + e3.getMessage());
                m82416b();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public void m82418e(AppCheckToken appCheckToken) {
        if (appCheckToken instanceof DefaultAppCheckToken) {
            ((SharedPreferences) this.f88884a.get()).edit().putString("com.google.firebase.appcheck.APP_CHECK_TOKEN", ((DefaultAppCheckToken) appCheckToken).m82386h()).putString("com.google.firebase.appcheck.TOKEN_TYPE", TokenType.DEFAULT_APP_CHECK_TOKEN.name()).apply();
        } else {
            ((SharedPreferences) this.f88884a.get()).edit().putString("com.google.firebase.appcheck.APP_CHECK_TOKEN", appCheckToken.mo82375b()).putString("com.google.firebase.appcheck.TOKEN_TYPE", TokenType.UNKNOWN_APP_CHECK_TOKEN.name()).apply();
        }
    }
}
