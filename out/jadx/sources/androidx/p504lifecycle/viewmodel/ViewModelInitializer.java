package androidx.p504lifecycle.viewmodel;

import androidx.p504lifecycle.ViewModel;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B.\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\b\b¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR+\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\b\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Landroidx/lifecycle/viewmodel/ViewModelInitializer;", "Landroidx/lifecycle/ViewModel;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lkotlin/reflect/KClass;", "clazz", "Lkotlin/Function1;", "Landroidx/lifecycle/viewmodel/CreationExtras;", "Lkotlin/ExtensionFunctionType;", "initializer", "<init>", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;)V", "a", "Lkotlin/reflect/KClass;", "()Lkotlin/reflect/KClass;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "lifecycle-viewmodel_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ViewModelInitializer<T extends ViewModel> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final KClass clazz;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function1 initializer;

    public ViewModelInitializer(KClass clazz, Function1 initializer) {
        Intrinsics.m151744j(clazz, "clazz");
        Intrinsics.m151744j(initializer, "initializer");
        this.clazz = clazz;
        this.initializer = initializer;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final KClass getClazz() {
        return this.clazz;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Function1 getInitializer() {
        return this.initializer;
    }
}
