package ru.yoomoney.sdk.auth.qrAuth.p459di;

import android.content.Context;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.p507navigation.fragment.NavHostFragment;
import dagger.Module;
import dagger.Provides;
import java.util.Map;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.p437di.ActivityFragmentFactory;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J+\u0010\u0007\u001a\u00020\b2!\u0010\t\u001a\u001d\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e0\nH\u0007¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/qrAuth/di/QrAuthModule;", "", "()V", "provideFailureMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "context", "Landroid/content/Context;", "providesQrAuthActivityFragmentFactory", "Lru/yoomoney/sdk/auth/api/di/ActivityFragmentFactory;", "fragments", "", "Ljava/lang/Class;", "Ljavax/inject/Provider;", "Landroidx/fragment/app/Fragment;", "Lkotlin/jvm/JvmSuppressWildcards;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@Module
public final class QrAuthModule {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.di.QrAuthModule$a */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C26755a extends Lambda implements Function3<String, String, Throwable, Unit> {

        /* JADX INFO: renamed from: a */
        public static final C26755a f189471a = new C26755a();

        public C26755a() {
            super(3);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            String tag = (String) obj;
            String message = (String) obj2;
            Intrinsics.m151744j(tag, "tag");
            Intrinsics.m151744j(message, "message");
            Log.w(tag, message, (Throwable) obj3);
            return Unit.f175455a;
        }
    }

    @Provides
    @NotNull
    public final ResourceMapper provideFailureMapper(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return new ResourceMapper(context);
    }

    @Provides
    @NotNull
    public final ActivityFragmentFactory providesQrAuthActivityFragmentFactory(@NotNull Map<Class<?>, Provider<Fragment>> fragments) {
        Intrinsics.m151744j(fragments, "fragments");
        return new ActivityFragmentFactory(fragments, SetsKt.m151241d(NavHostFragment.class), C26755a.f189471a);
    }
}
