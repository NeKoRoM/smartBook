package androidx.p504lifecycle.viewmodel.internal;

import androidx.p504lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStoreOwner;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.p504lifecycle.viewmodel.InitializerViewModelFactory;
import androidx.p504lifecycle.viewmodel.ViewModelInitializer;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u001dB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0010\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\u000eH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0017\u0010\u0018JK\u0010\u001b\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u0019\u001a\u00020\u00162\u001a\u0010\u0010\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u000f0\u001a\"\u0006\u0012\u0002\b\u00030\u000fH\u0000¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m150671d2 = {"Landroidx/lifecycle/viewmodel/internal/ViewModelProviders;", "", "<init>", "()V", "Landroidx/lifecycle/ViewModel;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/reflect/KClass;", "modelClass", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/reflect/KClass;)Ljava/lang/String;", "VM", "e", "()Landroidx/lifecycle/ViewModel;", "", "Landroidx/lifecycle/viewmodel/ViewModelInitializer;", "initializers", "Landroidx/lifecycle/ViewModelProvider$Factory;", "a", "(Ljava/util/Collection;)Landroidx/lifecycle/ViewModelProvider$Factory;", "Landroidx/lifecycle/ViewModelStoreOwner;", "owner", "Landroidx/lifecycle/viewmodel/CreationExtras;", "c", "(Landroidx/lifecycle/ViewModelStoreOwner;)Landroidx/lifecycle/viewmodel/CreationExtras;", "extras", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/reflect/KClass;Landroidx/lifecycle/viewmodel/CreationExtras;[Landroidx/lifecycle/viewmodel/ViewModelInitializer;)Landroidx/lifecycle/ViewModel;", "ViewModelKey", "lifecycle-viewmodel_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ViewModelProviders {

    /* JADX INFO: renamed from: a */
    public static final ViewModelProviders f38547a = new ViewModelProviders();

    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Landroidx/lifecycle/viewmodel/internal/ViewModelProviders$ViewModelKey;", "Landroidx/lifecycle/viewmodel/CreationExtras$Key;", "", "()V", "lifecycle-viewmodel_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class ViewModelKey implements CreationExtras.Key<String> {

        /* JADX INFO: renamed from: a */
        public static final ViewModelKey f38548a = new ViewModelKey();

        private ViewModelKey() {
        }
    }

    private ViewModelProviders() {
    }

    /* JADX INFO: renamed from: a */
    public final ViewModelProvider.Factory m31573a(Collection initializers) {
        Intrinsics.m151744j(initializers, "initializers");
        ViewModelInitializer[] viewModelInitializerArr = (ViewModelInitializer[]) initializers.toArray(new ViewModelInitializer[0]);
        return new InitializerViewModelFactory((ViewModelInitializer[]) Arrays.copyOf(viewModelInitializerArr, viewModelInitializerArr.length));
    }

    /* JADX INFO: renamed from: b */
    public final ViewModel m31574b(KClass modelClass, CreationExtras extras, ViewModelInitializer... initializers) {
        ViewModel viewModel;
        ViewModelInitializer viewModelInitializer;
        Function1 initializer;
        Intrinsics.m151744j(modelClass, "modelClass");
        Intrinsics.m151744j(extras, "extras");
        Intrinsics.m151744j(initializers, "initializers");
        int length = initializers.length;
        int i3 = 0;
        while (true) {
            viewModel = null;
            if (i3 >= length) {
                viewModelInitializer = null;
                break;
            }
            viewModelInitializer = initializers[i3];
            if (Intrinsics.m151739e(viewModelInitializer.getClazz(), modelClass)) {
                break;
            }
            i3++;
        }
        if (viewModelInitializer != null && (initializer = viewModelInitializer.getInitializer()) != null) {
            viewModel = (ViewModel) initializer.invoke(extras);
        }
        if (viewModel != null) {
            return viewModel;
        }
        throw new IllegalArgumentException(("No initializer set for given class " + ViewModelProviders_jvmKt.m31578a(modelClass)).toString());
    }

    /* JADX INFO: renamed from: c */
    public final CreationExtras m31575c(ViewModelStoreOwner owner) {
        Intrinsics.m151744j(owner, "owner");
        return owner instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) owner).getDefaultViewModelCreationExtras() : CreationExtras.Empty.f38531b;
    }

    /* JADX INFO: renamed from: d */
    public final String m31576d(KClass modelClass) {
        Intrinsics.m151744j(modelClass, "modelClass");
        String strM31578a = ViewModelProviders_jvmKt.m31578a(modelClass);
        if (strM31578a == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return "androidx.lifecycle.ViewModelProvider.DefaultKey:" + strM31578a;
    }

    /* JADX INFO: renamed from: e */
    public final ViewModel m31577e() {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }
}
