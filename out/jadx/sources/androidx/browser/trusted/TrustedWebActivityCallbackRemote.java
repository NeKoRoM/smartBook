package androidx.browser.trusted;

import android.os.IBinder;
import android.support.customtabs.trusted.ITrustedWebActivityCallback;

/* JADX INFO: loaded from: classes.dex */
public class TrustedWebActivityCallbackRemote {

    /* JADX INFO: renamed from: a */
    private final ITrustedWebActivityCallback f3802a;

    private TrustedWebActivityCallbackRemote(ITrustedWebActivityCallback iTrustedWebActivityCallback) {
        this.f3802a = iTrustedWebActivityCallback;
    }

    /* JADX INFO: renamed from: a */
    static TrustedWebActivityCallbackRemote m2093a(IBinder iBinder) {
        ITrustedWebActivityCallback iTrustedWebActivityCallbackM215h0 = iBinder == null ? null : ITrustedWebActivityCallback.Stub.m215h0(iBinder);
        if (iTrustedWebActivityCallbackM215h0 == null) {
            return null;
        }
        return new TrustedWebActivityCallbackRemote(iTrustedWebActivityCallbackM215h0);
    }
}
