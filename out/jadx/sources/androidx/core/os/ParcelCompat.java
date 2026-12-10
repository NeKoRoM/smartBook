package androidx.core.os;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class ParcelCompat {

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static <T extends Parcelable> List<T> m27459a(@NonNull Parcel parcel, @NonNull List<T> list, @Nullable ClassLoader classLoader) {
            return parcel.readParcelableList(list, classLoader);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    static class Api30Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Parcelable.Creator<?> m27460a(@NonNull Parcel parcel, @Nullable ClassLoader classLoader) {
            return parcel.readParcelableCreator(classLoader);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @RequiresApi
    static class Api33Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static <T> T[] m27461a(Parcel parcel, ClassLoader classLoader, Class<T> cls) {
            return (T[]) parcel.readArray(classLoader, cls);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static <T> ArrayList<T> m27462b(Parcel parcel, ClassLoader classLoader, Class<? extends T> cls) {
            return parcel.readArrayList(classLoader, cls);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static <V, K> HashMap<K, V> m27463c(Parcel parcel, ClassLoader classLoader, Class<? extends K> cls, Class<? extends V> cls2) {
            return parcel.readHashMap(classLoader, cls, cls2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static <T> void m27464d(@NonNull Parcel parcel, @NonNull List<? super T> list, @Nullable ClassLoader classLoader, @NonNull Class<T> cls) {
            parcel.readList(list, classLoader, cls);
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static <K, V> void m27465e(Parcel parcel, Map<? super K, ? super V> map, ClassLoader classLoader, Class<K> cls, Class<V> cls2) {
            parcel.readMap(map, classLoader, cls, cls2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static <T extends Parcelable> T m27466f(@NonNull Parcel parcel, @Nullable ClassLoader classLoader, @NonNull Class<T> cls) {
            return (T) parcel.readParcelable(classLoader, cls);
        }

        @DoNotInline
        /* JADX INFO: renamed from: g */
        static <T> T[] m27467g(@NonNull Parcel parcel, @Nullable ClassLoader classLoader, @NonNull Class<T> cls) {
            return (T[]) parcel.readParcelableArray(classLoader, cls);
        }

        @DoNotInline
        /* JADX INFO: renamed from: h */
        static <T> Parcelable.Creator<T> m27468h(Parcel parcel, ClassLoader classLoader, Class<T> cls) {
            return parcel.readParcelableCreator(classLoader, cls);
        }

        @DoNotInline
        /* JADX INFO: renamed from: i */
        static <T> List<T> m27469i(@NonNull Parcel parcel, @NonNull List<T> list, @Nullable ClassLoader classLoader, @NonNull Class<T> cls) {
            return parcel.readParcelableList(list, classLoader, cls);
        }

        @DoNotInline
        /* JADX INFO: renamed from: j */
        static <T extends Serializable> T m27470j(@NonNull Parcel parcel, @Nullable ClassLoader classLoader, @NonNull Class<T> cls) {
            return (T) parcel.readSerializable(classLoader, cls);
        }

        @DoNotInline
        /* JADX INFO: renamed from: k */
        static <T> SparseArray<T> m27471k(Parcel parcel, ClassLoader classLoader, Class<? extends T> cls) {
            return parcel.readSparseArray(classLoader, cls);
        }
    }
}
