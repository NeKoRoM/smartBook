package androidx.core.os;

import androidx.core.util.ObjectsCompat;

/* JADX INFO: loaded from: classes13.dex */
public class OperationCanceledException extends RuntimeException {
    public OperationCanceledException() {
        this(null);
    }

    public OperationCanceledException(String str) {
        super(ObjectsCompat.m27658e(str, "The operation has been canceled."));
    }
}
