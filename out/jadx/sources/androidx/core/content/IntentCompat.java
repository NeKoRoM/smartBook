package androidx.core.content;

import android.content.Intent;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes13.dex */
public final class IntentCompat {

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    static class Api33Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static <T> T[] m26912a(@NonNull Intent intent, @Nullable String str, @NonNull Class<T> cls) {
            return (T[]) intent.getParcelableArrayExtra(str, cls);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static <T> ArrayList<T> m26913b(@NonNull Intent intent, @Nullable String str, @NonNull Class<? extends T> cls) {
            return intent.getParcelableArrayListExtra(str, cls);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static <T> T m26914c(@NonNull Intent intent, @Nullable String str, @NonNull Class<T> cls) {
            return (T) intent.getParcelableExtra(str, cls);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static <T extends Serializable> T m26915d(@NonNull Intent intent, @Nullable String str, @NonNull Class<T> cls) {
            return (T) intent.getSerializableExtra(str, cls);
        }
    }
}
