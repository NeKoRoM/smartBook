package com.google.mlkit.common.sdkinternal.model;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.mlkit.common.model.RemoteModel;
import java.io.File;

/* JADX INFO: loaded from: classes12.dex */
@KeepForSdk
public interface ModelValidator {

    /* JADX INFO: loaded from: classes11.dex */
    @KeepForSdk
    public static class ValidationResult {

        /* JADX INFO: renamed from: c */
        public static final ValidationResult f93397c = new ValidationResult(ErrorCode.OK, null);

        /* JADX INFO: renamed from: a */
        private final ErrorCode f93398a;

        /* JADX INFO: renamed from: b */
        private final String f93399b;

        /* JADX INFO: loaded from: classes5.dex */
        @KeepForSdk
        public enum ErrorCode {
            OK,
            TFLITE_VERSION_INCOMPATIBLE,
            MODEL_FORMAT_INVALID
        }

        public ValidationResult(ErrorCode errorCode, String str) {
            this.f93398a = errorCode;
            this.f93399b = str;
        }

        /* JADX INFO: renamed from: a */
        public ErrorCode m87820a() {
            return this.f93398a;
        }

        /* JADX INFO: renamed from: b */
        public boolean m87821b() {
            return this.f93398a == ErrorCode.OK;
        }
    }

    /* JADX INFO: renamed from: a */
    ValidationResult m87819a(File file, RemoteModel remoteModel);
}
