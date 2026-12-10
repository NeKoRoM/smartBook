package androidx.core.os;

import android.os.Message;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes13.dex */
public final class MessageCompat {

    /* JADX INFO: loaded from: classes6.dex */
    @RequiresApi
    static class Api22Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static boolean m27456a(Message message) {
            return message.isAsynchronous();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m27457b(Message message, boolean z2) {
            message.setAsynchronous(z2);
        }
    }
}
