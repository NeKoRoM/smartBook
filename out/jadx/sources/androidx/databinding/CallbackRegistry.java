package androidx.databinding;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class CallbackRegistry<C, T, A> implements Cloneable {

    /* JADX INFO: renamed from: b */
    private List f36356b;

    /* JADX INFO: renamed from: c */
    private long f36357c;

    /* JADX INFO: renamed from: d */
    private long[] f36358d;

    /* JADX INFO: renamed from: f */
    private int f36359f;

    public static abstract class NotifierCallback<C, T, A> {
    }

    /* JADX INFO: renamed from: b */
    private boolean m28949b(int i3) {
        int i4;
        if (i3 < 64) {
            return ((1 << i3) & this.f36357c) != 0;
        }
        long[] jArr = this.f36358d;
        if (jArr != null && (i4 = (i3 / 64) - 1) < jArr.length) {
            return ((1 << (i3 % 64)) & jArr[i4]) != 0;
        }
        return false;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public synchronized CallbackRegistry clone() {
        CallbackRegistry callbackRegistry;
        CloneNotSupportedException e3;
        try {
            callbackRegistry = (CallbackRegistry) super.clone();
            try {
                callbackRegistry.f36357c = 0L;
                callbackRegistry.f36358d = null;
                callbackRegistry.f36359f = 0;
                callbackRegistry.f36356b = new ArrayList();
                int size = this.f36356b.size();
                for (int i3 = 0; i3 < size; i3++) {
                    if (!m28949b(i3)) {
                        callbackRegistry.f36356b.add(this.f36356b.get(i3));
                    }
                }
            } catch (CloneNotSupportedException e4) {
                e3 = e4;
                e3.printStackTrace();
            }
        } catch (CloneNotSupportedException e5) {
            callbackRegistry = null;
            e3 = e5;
        }
        return callbackRegistry;
    }
}
