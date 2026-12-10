package androidx.emoji2.text;

import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
class EmojiExclusions {

    @RequiresApi
    private static class EmojiExclusions_Api34 {
        @NonNull
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Set<int[]> m30457a() {
            return EmojiExclusions_Reflections.m30458a();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static class EmojiExclusions_Reflections {
        /* JADX INFO: renamed from: a */
        static Set m30458a() {
            try {
                Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
                if (objInvoke == null) {
                    return Collections.emptySet();
                }
                Set set = (Set) objInvoke;
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (!(it.next() instanceof int[])) {
                        return Collections.emptySet();
                    }
                }
                return set;
            } catch (Throwable unused) {
                return Collections.emptySet();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    static Set m30456a() {
        return Build.VERSION.SDK_INT >= 34 ? EmojiExclusions_Api34.m30457a() : EmojiExclusions_Reflections.m30458a();
    }
}
