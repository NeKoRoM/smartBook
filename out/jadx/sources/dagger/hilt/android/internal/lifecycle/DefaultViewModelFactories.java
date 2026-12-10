package dagger.hilt.android.internal.lifecycle;

import androidx.fragment.app.Fragment;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.view.ComponentActivity;
import dagger.Module;
import dagger.hilt.EntryPoint;
import dagger.hilt.EntryPoints;
import dagger.hilt.InstallIn;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.internal.Preconditions;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public final class DefaultViewModelFactories {

    @EntryPoint
    @InstallIn
    public interface ActivityEntryPoint {
        /* JADX INFO: renamed from: a */
        InternalFactoryFactory mo99518a();
    }

    /* JADX INFO: loaded from: classes.dex */
    @Module
    @InstallIn
    interface ActivityModule {
    }

    /* JADX INFO: loaded from: classes.dex */
    @EntryPoint
    @InstallIn
    public interface FragmentEntryPoint {
        /* JADX INFO: renamed from: a */
        InternalFactoryFactory mo99679a();
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class InternalFactoryFactory {

        /* JADX INFO: renamed from: a */
        private final Map f162330a;

        /* JADX INFO: renamed from: b */
        private final ViewModelComponentBuilder f162331b;

        InternalFactoryFactory(Map map, ViewModelComponentBuilder viewModelComponentBuilder) {
            this.f162330a = map;
            this.f162331b = viewModelComponentBuilder;
        }

        /* JADX INFO: renamed from: c */
        private ViewModelProvider.Factory m143736c(ViewModelProvider.Factory factory) {
            return new HiltViewModelFactory(this.f162330a, (ViewModelProvider.Factory) Preconditions.m143786a(factory), this.f162331b);
        }

        /* JADX INFO: renamed from: a */
        ViewModelProvider.Factory m143737a(ComponentActivity componentActivity, ViewModelProvider.Factory factory) {
            return m143736c(factory);
        }

        /* JADX INFO: renamed from: b */
        ViewModelProvider.Factory m143738b(Fragment fragment, ViewModelProvider.Factory factory) {
            return m143736c(factory);
        }
    }

    /* JADX INFO: renamed from: a */
    public static ViewModelProvider.Factory m143734a(ComponentActivity componentActivity, ViewModelProvider.Factory factory) {
        return ((ActivityEntryPoint) EntryPoints.m143727a(componentActivity, ActivityEntryPoint.class)).mo99518a().m143737a(componentActivity, factory);
    }

    /* JADX INFO: renamed from: b */
    public static ViewModelProvider.Factory m143735b(Fragment fragment, ViewModelProvider.Factory factory) {
        return ((FragmentEntryPoint) EntryPoints.m143727a(fragment, FragmentEntryPoint.class)).mo99679a().m143738b(fragment, factory);
    }
}
