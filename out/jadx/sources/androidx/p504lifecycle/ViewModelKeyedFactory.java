package androidx.p504lifecycle;

import androidx.p504lifecycle.viewmodel.CreationExtras;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import java.util.Map;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B$\u0012\u001d\u0010\u0002\u001a\u0019\u0012\u0004\u0012\u00020\u0004\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u00070\u0003¢\u0006\u0002\u0010\bJ/\u0010\t\u001a\u0002H\n\"\n\b\u0000\u0010\n*\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\n0\rH\u0016¢\u0006\u0002\u0010\u000eR%\u0010\u0002\u001a\u0019\u0012\u0004\u0012\u00020\u0004\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u00070\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m150671d2 = {"Landroidx/lifecycle/ViewModelKeyedFactory;", "Landroidx/lifecycle/YooKassaKeyedFactory;", "creators", "", "", "Ljavax/inject/Provider;", "Landroidx/lifecycle/ViewModel;", "Lkotlin/jvm/JvmSuppressWildcards;", "(Ljava/util/Map;)V", "create", RequestConfiguration.MAX_AD_CONTENT_RATING_T, C14170v8.h.f104159W, "modelClass", "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ViewModelKeyedFactory extends YooKassaKeyedFactory {

    @NotNull
    private final Map<String, Provider<ViewModel>> creators;

    public ViewModelKeyedFactory(@NotNull Map<String, Provider<ViewModel>> creators) {
        Intrinsics.m151744j(creators, "creators");
        this.creators = creators;
    }

    @Override // androidx.p504lifecycle.YooKassaKeyedFactory, androidx.lifecycle.ViewModelProvider.Factory
    @NotNull
    public /* bridge */ /* synthetic */ ViewModel create(@NotNull Class cls, @NotNull CreationExtras creationExtras) {
        return AbstractC2395i.m31551b(this, cls, creationExtras);
    }

    @Override // androidx.p504lifecycle.YooKassaKeyedFactory
    public <T extends ViewModel> T create(@NotNull String key, @NotNull Class<T> modelClass) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(modelClass, "modelClass");
        Provider<ViewModel> provider = this.creators.get(key);
        if (provider != null) {
            return (T) provider.get();
        }
        throw new IllegalStateException(("unknown model class " + modelClass).toString());
    }

    @Override // androidx.p504lifecycle.YooKassaKeyedFactory, androidx.lifecycle.ViewModelProvider.Factory
    @NotNull
    public /* bridge */ /* synthetic */ ViewModel create(@NotNull KClass kClass, @NotNull CreationExtras creationExtras) {
        return AbstractC2395i.m31552c(this, kClass, creationExtras);
    }
}
