package com.google.firebase.storage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.FirebaseException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes8.dex */
public class StorageException extends FirebaseException {

    /* JADX INFO: renamed from: b */
    private final int f92408b;

    /* JADX INFO: renamed from: c */
    private final int f92409c;

    /* JADX INFO: renamed from: d */
    private Throwable f92410d;

    /* JADX INFO: loaded from: classes9.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface ErrorCode {
    }

    StorageException(int i3, Throwable th, int i4) {
        super(m86871f(i3));
        this.f92410d = th;
        this.f92408b = i3;
        this.f92409c = i4;
        Log.e("StorageException", "StorageException has occurred.\n" + m86871f(i3) + "\n Code: " + i3 + " HttpResult: " + i4);
        Throwable th2 = this.f92410d;
        if (th2 != null) {
            Log.e("StorageException", th2.getMessage(), this.f92410d);
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m86866a(Status status) {
        if (status.isCanceled()) {
            return -13040;
        }
        return status.equals(Status.RESULT_TIMEOUT) ? -13030 : -13000;
    }

    /* JADX INFO: renamed from: b */
    private static int m86867b(Throwable th, int i3) {
        if (th instanceof CancelException) {
            return -13040;
        }
        if (i3 == -2) {
            return -13030;
        }
        if (i3 == 401) {
            return -13020;
        }
        if (i3 == 409) {
            return -13031;
        }
        if (i3 != 403) {
            return i3 != 404 ? -13000 : -13010;
        }
        return -13021;
    }

    /* JADX INFO: renamed from: c */
    public static StorageException m86868c(Status status) {
        Preconditions.checkNotNull(status);
        Preconditions.checkArgument(!status.isSuccess());
        return new StorageException(m86866a(status), null, 0);
    }

    /* JADX INFO: renamed from: d */
    public static StorageException m86869d(Throwable th) {
        return m86870e(th, 0);
    }

    /* JADX INFO: renamed from: e */
    public static StorageException m86870e(Throwable th, int i3) {
        if (th instanceof StorageException) {
            return (StorageException) th;
        }
        if (m86872g(i3) && th == null) {
            return null;
        }
        return new StorageException(m86867b(th, i3), th, i3);
    }

    /* JADX INFO: renamed from: f */
    static String m86871f(int i3) {
        if (i3 == -13040) {
            return "The operation was cancelled.";
        }
        if (i3 == -13031) {
            return "Object has a checksum which does not match. Please retry the operation.";
        }
        if (i3 == -13030) {
            return "The operation retry limit has been exceeded.";
        }
        if (i3 == -13021) {
            return "User does not have permission to access this object.";
        }
        if (i3 == -13020) {
            return "User is not authenticated, please authenticate using Firebase Authentication and try again.";
        }
        switch (i3) {
            case -13013:
                return "Quota for bucket exceeded, please view quota on www.firebase.google.com/storage.";
            case -13012:
                return "Project does not exist.";
            case -13011:
                return "Bucket does not exist.";
            case -13010:
                return "Object does not exist at location.";
            default:
                return "An unknown error occurred, please check the HTTP result code and inner exception for server response.";
        }
    }

    /* JADX INFO: renamed from: g */
    private static boolean m86872g(int i3) {
        return i3 == 0 || (i3 >= 200 && i3 < 300);
    }

    @Override // java.lang.Throwable
    public synchronized Throwable getCause() {
        Throwable th = this.f92410d;
        if (th == this) {
            return null;
        }
        return th;
    }
}
