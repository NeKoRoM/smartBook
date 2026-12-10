package androidx.transition;

import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.Path;
import android.util.Property;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes7.dex */
class ObjectAnimatorUtils {

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static <T, V> ObjectAnimator m40948a(T t2, Property<T, V> property, Path path) {
            return ObjectAnimator.ofObject(t2, property, (TypeConverter) null, path);
        }
    }

    /* JADX INFO: renamed from: a */
    static ObjectAnimator m40947a(Object obj, Property property, Path path) {
        return Api21Impl.m40948a(obj, property, path);
    }
}
