package com.google.android.ump;

import androidx.annotation.RecentlyNonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes11.dex */
public class FormError {

    /* JADX INFO: renamed from: a */
    private final int f85737a;

    /* JADX INFO: renamed from: b */
    private final String f85738b;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ErrorCode {
        public static final int INTERNAL_ERROR = 1;
        public static final int INTERNET_ERROR = 2;
        public static final int INVALID_OPERATION = 3;
        public static final int TIME_OUT = 4;
    }

    public FormError(int i3, @RecentlyNonNull String str) {
        this.f85737a = i3;
        this.f85738b = str;
    }

    public int getErrorCode() {
        return this.f85737a;
    }

    @RecentlyNonNull
    public String getMessage() {
        return this.f85738b;
    }
}
