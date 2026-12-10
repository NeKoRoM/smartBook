package androidx.appcompat.resources;

import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo
public final class Compatibility {

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    public static class Api15Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m952a(@NonNull Resources resources, int i3, int i4, @NonNull TypedValue typedValue, boolean z2) {
            resources.getValueForDensity(i3, i4, typedValue, z2);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    public static class Api18Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m953a(@NonNull ObjectAnimator objectAnimator, boolean z2) {
            objectAnimator.setAutoCancel(z2);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    public static class Api21Impl {
        @NonNull
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static Drawable m954a(@NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
            return Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        public static int m955b(@NonNull TypedArray typedArray) {
            return typedArray.getChangingConfigurations();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        public static void m956c(@NonNull Drawable drawable, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
        }
    }
}
