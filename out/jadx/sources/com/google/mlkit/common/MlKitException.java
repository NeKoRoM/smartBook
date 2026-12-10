package com.google.mlkit.common;

import com.google.android.gms.common.internal.Preconditions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
public class MlKitException extends Exception {

    /* JADX INFO: renamed from: b */
    private final int f93268b;

    @Retention(RetentionPolicy.CLASS)
    public @interface ErrorCode {
    }

    public MlKitException(String str, int i3) {
        super(Preconditions.checkNotEmpty(str, "Provided message must not be empty."));
        this.f93268b = i3;
    }

    public MlKitException(String str, int i3, Throwable th) {
        super(Preconditions.checkNotEmpty(str, "Provided message must not be empty."), th);
        this.f93268b = i3;
    }
}
