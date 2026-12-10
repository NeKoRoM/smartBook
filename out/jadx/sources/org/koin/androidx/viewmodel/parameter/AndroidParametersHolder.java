package org.koin.androidx.viewmodel.parameter;

import androidx.p504lifecycle.SavedStateHandle;
import androidx.p504lifecycle.SavedStateHandleSupport;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.koin.core.parameter.ParametersHolder;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B'\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lorg/koin/androidx/viewmodel/parameter/AndroidParametersHolder;", "Lorg/koin/core/parameter/ParametersHolder;", "Lkotlin/Function0;", "Lorg/koin/core/parameter/ParametersDefinition;", "initialValues", "Landroidx/lifecycle/viewmodel/CreationExtras;", "extras", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/lifecycle/viewmodel/CreationExtras;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/reflect/KClass;", "clazz", "block", "j", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "e", "(Lkotlin/reflect/KClass;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/lifecycle/viewmodel/CreationExtras;", "getExtras", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "koin-android_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class AndroidParametersHolder extends ParametersHolder {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final CreationExtras extras;

    /* JADX WARN: Illegal instructions before constructor call */
    public AndroidParametersHolder(Function0 function0, CreationExtras extras) {
        ParametersHolder parametersHolder;
        List list;
        List listR1;
        Intrinsics.m151744j(extras, "extras");
        super((function0 == null || (parametersHolder = (ParametersHolder) function0.invoke()) == null || (list = parametersHolder.get_values()) == null || (listR1 = CollectionsKt.m151143r1(list)) == null) ? new ArrayList() : listR1, null, 2, null);
        this.extras = extras;
    }

    /* JADX INFO: renamed from: j */
    private final Object m164972j(KClass clazz, Function0 block) {
        return Intrinsics.m151739e(clazz, Reflection.m151767b(SavedStateHandle.class)) ? SavedStateHandleSupport.m31443a(this.extras) : block.invoke();
    }

    @Override // org.koin.core.parameter.ParametersHolder
    /* JADX INFO: renamed from: e */
    public Object mo164973e(final KClass clazz) {
        Intrinsics.m151744j(clazz, "clazz");
        return m164972j(clazz, new Function0<Object>() { // from class: org.koin.androidx.viewmodel.parameter.AndroidParametersHolder$getOrNull$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return super/*org.koin.core.parameter.ParametersHolder*/.mo164973e(clazz);
            }
        });
    }
}
