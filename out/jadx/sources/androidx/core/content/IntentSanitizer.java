package androidx.core.content;

import android.content.ClipData;
import android.content.Intent;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.core.util.Consumer;

/* JADX INFO: loaded from: classes12.dex */
public class IntentSanitizer {

    /* JADX INFO: loaded from: classes13.dex */
    @RequiresApi
    private static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static String m26916a(Intent intent) {
            return intent.getIdentifier();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static Intent m26917b(Intent intent, String str) {
            return intent.setIdentifier(str);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    private static class Api31Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m26918a(int i3, ClipData.Item item, Consumer<String> consumer) {
            if (item.getHtmlText() == null && item.getIntent() == null && item.getTextLinks() == null) {
                return;
            }
            consumer.accept("ClipData item at position " + i3 + " contains htmlText, textLinks or intent: " + item);
        }
    }

    public static final class Builder {
    }
}
