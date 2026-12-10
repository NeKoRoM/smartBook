package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes2.dex */
public class FunctionReferenceImpl extends FunctionReference {
    public FunctionReferenceImpl(int i3, Class cls, String str, String str2, int i4) {
        super(i3, CallableReference.NO_RECEIVER, cls, str, str2, i4);
    }

    public FunctionReferenceImpl(int i3, Object obj, Class cls, String str, String str2, int i4) {
        super(i3, obj, cls, str, str2, i4);
    }
}
