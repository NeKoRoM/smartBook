package androidx.core.telephony;

import android.telephony.SubscriptionManager;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes8.dex */
@RequiresApi
public class SubscriptionManagerCompat {

    /* JADX INFO: loaded from: classes13.dex */
    @RequiresApi
    private static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m27549a(int i3) {
            return SubscriptionManager.getSlotIndex(i3);
        }
    }
}
