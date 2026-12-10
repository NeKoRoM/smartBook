package androidx.p507navigation;

import android.os.Bundle;
import androidx.p507navigation.NavArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0012\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"Landroidx/navigation/NavArgsLazy;", "Landroidx/navigation/NavArgs;", "Args", "Lkotlin/Lazy;", "", "isInitialized", "()Z", "Lkotlin/reflect/KClass;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/reflect/KClass;", "navArgsClass", "Lkotlin/Function0;", "Landroid/os/Bundle;", "c", "Lkotlin/jvm/functions/Function0;", "argumentProducer", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/navigation/NavArgs;", "cached", "a", "()Landroidx/navigation/NavArgs;", "value", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class NavArgsLazy<Args extends NavArgs> implements Lazy<Args> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final KClass navArgsClass;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function0 argumentProducer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private NavArgs cached;

    @Override // kotlin.Lazy
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public NavArgs getValue() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        NavArgs navArgs = this.cached;
        if (navArgs != null) {
            return navArgs;
        }
        Bundle bundle = (Bundle) this.argumentProducer.invoke();
        Method method = (Method) NavArgsLazyKt.m38536a().get(this.navArgsClass);
        if (method == null) {
            Class clsM151690b = JvmClassMappingKt.m151690b(this.navArgsClass);
            Class[] clsArrM38537b = NavArgsLazyKt.m38537b();
            method = clsM151690b.getMethod("fromBundle", (Class[]) Arrays.copyOf(clsArrM38537b, clsArrM38537b.length));
            NavArgsLazyKt.m38536a().put(this.navArgsClass, method);
            Intrinsics.m151743i(method, "navArgsClass.java.getMet…                        }");
        }
        Object objInvoke = method.invoke(null, bundle);
        Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type Args of androidx.navigation.NavArgsLazy");
        NavArgs navArgs2 = (NavArgs) objInvoke;
        this.cached = navArgs2;
        return navArgs2;
    }

    @Override // kotlin.Lazy
    public boolean isInitialized() {
        return this.cached != null;
    }
}
