package androidx.p504lifecycle;

import android.annotation.SuppressLint;
import android.util.Log;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J.\u0010\u0007\u001a\u0002H\b\"\b\b\u0000\u0010\b*\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\b0\rH\u0096\u0002¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m150671d2 = {"Landroidx/lifecycle/YooKassaViewModelProvider;", "Landroidx/lifecycle/ViewModelProvider;", "store", "Landroidx/lifecycle/ViewModelStore;", "factory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "(Landroidx/lifecycle/ViewModelStore;Landroidx/lifecycle/ViewModelProvider$Factory;)V", "get", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/lifecycle/ViewModel;", C14170v8.h.f104159W, "", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SuppressLint({"RestrictedApi"})
public final class YooKassaViewModelProvider extends ViewModelProvider {

    @NotNull
    private final ViewModelProvider.Factory factory;

    @NotNull
    private final ViewModelStore store;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YooKassaViewModelProvider(@NotNull ViewModelStore store, @NotNull ViewModelProvider.Factory factory) {
        super(store, factory, null, 4, null);
        Intrinsics.m151744j(store, "store");
        Intrinsics.m151744j(factory, "factory");
        this.store = store;
        this.factory = factory;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.p504lifecycle.ViewModelProvider
    @NotNull
    public <T extends ViewModel> T get(@NotNull String key, @NotNull Class<T> modelClass) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(modelClass, "modelClass");
        T t2 = (T) this.store.m31488b(key);
        if (modelClass.isInstance(t2) && t2 != null) {
            Object obj = this.factory;
            ViewModelProvider.OnRequeryFactory onRequeryFactory = obj instanceof ViewModelProvider.OnRequeryFactory ? (ViewModelProvider.OnRequeryFactory) obj : null;
            if (onRequeryFactory != null) {
                onRequeryFactory.onRequery(t2);
            }
            return t2;
        }
        if (t2 != null) {
            Log.d(Reflection.m151767b(YooKassaViewModelProvider.class).toString(), "ViewModel already exists: " + t2 + ", but does not conform class: " + modelClass);
        }
        ViewModelProvider.Factory factory = this.factory;
        T t3 = factory instanceof YooKassaKeyedFactory ? (T) ((YooKassaKeyedFactory) factory).create(key, modelClass) : (T) factory.create(modelClass);
        this.store.m31490d(key, t3);
        T viewModel = t3;
        Intrinsics.m151743i(viewModel, "viewModel");
        return t3;
    }
}
