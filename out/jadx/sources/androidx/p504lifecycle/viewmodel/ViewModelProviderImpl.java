package androidx.p504lifecycle.viewmodel;

import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.internal.ViewModelProviders;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ1\u0010\u0010\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Landroidx/lifecycle/viewmodel/ViewModelProviderImpl;", "", "Landroidx/lifecycle/ViewModelStore;", "store", "Landroidx/lifecycle/ViewModelProvider$Factory;", "factory", "Landroidx/lifecycle/viewmodel/CreationExtras;", "extras", "<init>", "(Landroidx/lifecycle/ViewModelStore;Landroidx/lifecycle/ViewModelProvider$Factory;Landroidx/lifecycle/viewmodel/CreationExtras;)V", "Landroidx/lifecycle/ViewModel;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/reflect/KClass;", "modelClass", "", C14170v8.h.f104159W, "a", "(Lkotlin/reflect/KClass;Ljava/lang/String;)Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/ViewModelStore;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/lifecycle/ViewModelProvider$Factory;", "c", "Landroidx/lifecycle/viewmodel/CreationExtras;", "lifecycle-viewmodel_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ViewModelProviderImpl {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ViewModelStore store;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ViewModelProvider.Factory factory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final CreationExtras extras;

    public ViewModelProviderImpl(ViewModelStore store, ViewModelProvider.Factory factory, CreationExtras extras) {
        Intrinsics.m151744j(store, "store");
        Intrinsics.m151744j(factory, "factory");
        Intrinsics.m151744j(extras, "extras");
        this.store = store;
        this.factory = factory;
        this.extras = extras;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ ViewModel m31560b(ViewModelProviderImpl viewModelProviderImpl, KClass kClass, String str, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str = ViewModelProviders.f38547a.m31576d(kClass);
        }
        return viewModelProviderImpl.m31561a(kClass, str);
    }

    /* JADX INFO: renamed from: a */
    public final ViewModel m31561a(KClass modelClass, String key) {
        Intrinsics.m151744j(modelClass, "modelClass");
        Intrinsics.m151744j(key, "key");
        ViewModel viewModelM31488b = this.store.m31488b(key);
        if (!modelClass.mo151713G(viewModelM31488b)) {
            MutableCreationExtras mutableCreationExtras = new MutableCreationExtras(this.extras);
            mutableCreationExtras.m31557c(ViewModelProviders.ViewModelKey.f38548a, key);
            ViewModel viewModelM31562a = ViewModelProviderImpl_androidKt.m31562a(this.factory, modelClass, mutableCreationExtras);
            this.store.m31490d(key, viewModelM31562a);
            return viewModelM31562a;
        }
        Object obj = this.factory;
        if (obj instanceof ViewModelProvider.OnRequeryFactory) {
            Intrinsics.m151741g(viewModelM31488b);
            ((ViewModelProvider.OnRequeryFactory) obj).onRequery(viewModelM31488b);
        }
        Intrinsics.m151742h(viewModelM31488b, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
        return viewModelM31488b;
    }
}
