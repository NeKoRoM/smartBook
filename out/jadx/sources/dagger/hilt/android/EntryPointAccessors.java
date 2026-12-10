package dagger.hilt.android;

import android.content.Context;
import com.google.android.gms.ads.RequestConfiguration;
import dagger.hilt.EntryPoints;
import dagger.hilt.android.internal.Contexts;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Ldagger/hilt/android/EntryPointAccessors;", "", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroid/content/Context;", "context", "Ljava/lang/Class;", "entryPoint", "a", "(Landroid/content/Context;Ljava/lang/Class;)Ljava/lang/Object;", "java_dagger_hilt_android-entry_point_accessors_internal_kt"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class EntryPointAccessors {

    /* JADX INFO: renamed from: a */
    public static final EntryPointAccessors f162328a = new EntryPointAccessors();

    private EntryPointAccessors() {
    }

    /* JADX INFO: renamed from: a */
    public static final Object m143729a(Context context, Class entryPoint) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(entryPoint, "entryPoint");
        return EntryPoints.m143727a(Contexts.m143731a(context.getApplicationContext()), entryPoint);
    }
}
